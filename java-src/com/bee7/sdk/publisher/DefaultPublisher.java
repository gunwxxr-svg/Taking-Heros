package com.bee7.sdk.publisher;

import android.R;
import android.app.Dialog;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.util.Pair;
import android.widget.ProgressBar;
import com.bee7.sdk.adunit.AdUnitManager;
import com.bee7.sdk.common.AbstractBee7;
import com.bee7.sdk.common.NotEnabledException;
import com.bee7.sdk.common.OnReportingIdChangeListener;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.common.RewardCollection;
import com.bee7.sdk.common.assets.AssetsManager;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.SharedPreferencesHelper;
import com.bee7.sdk.common.util.SharedPreferencesNotificationsHelper;
import com.bee7.sdk.common.util.Triplet;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferImpl;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResultImpl;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.bee7.sdk.publisher.appoffer.AppOffersModelEvent;
import com.bee7.sdk.publisher.appoffer.AppOffersModelImpl;
import com.bee7.sdk.publisher.appoffer.PromoAppOffer;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultPublisher extends AbstractBee7<PublisherConfiguration, PublisherWorker> implements Publisher, AppInfoReceiverController {
    public static final String gwUnitId = "GAMEWALL_AD";
    private static DefaultPublisher instance;
    private boolean mAgeGatePassed;
    private Dialog mDialog;
    private OnOfferListener onOfferListener;
    private OnReportingIdChangeListener onReportingIdChangeListener;
    private PromoConfiguration promoConfiguration;
    private String promoConfigurationJ;
    long startAppOfferTimestamp;
    private final AppOffersModelImpl appOffersModel = new AppOffersModelImpl();
    private boolean mDisableProgressIndicator = true;
    private boolean mRewardingServiceActiveOnStart = true;
    private AppInfoReceiver mAppInfoReceiver = null;
    private boolean mPendingInitForce = false;
    private boolean firstClaimReward = true;
    long startAppOfferCallTime = -1;

    public static void safedk_IntentFilter_addDataScheme_523d517a6a6f6172388e6155cfb3239c(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addDataScheme(p1);
    }

    private DefaultPublisher() {
        instance = this;
    }

    public static DefaultPublisher getInstance() {
        DefaultPublisher defaultPublisher;
        synchronized (DefaultPublisher.class) {
            if (instance == null) {
                instance = new DefaultPublisher();
            }
            defaultPublisher = instance;
        }
        return defaultPublisher;
    }

    @Override // com.bee7.sdk.common.AbstractBee7, com.bee7.sdk.common.Bee7
    public void start(final TaskFeedback<Boolean> feedback) throws IllegalArgumentException {
        Utils.ensureMainThread();
        synchronized (DefaultPublisher.class) {
            if (getState() != AbstractBee7.State.NONE) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Publisher already started {0}", getState());
                if (feedback != null) {
                    feedback.onFinish(Boolean.valueOf(isEnabled()));
                    fireOnEnableChange();
                }
                return;
            }
            setState(AbstractBee7.State.INIT);
            if (Utils.isDevBackendEnabled(getContext())) {
                com.bee7.sdk.common.util.Logger.setLevel(com.bee7.sdk.common.util.Logger.Level.DEBUG);
            }
            if (feedback != null) {
                feedback.onStart();
            }
            this.worker = new PublisherWorker();
            ((PublisherWorker) this.worker).setContext(getContext());
            ((PublisherWorker) this.worker).setApiKey(getApiKey());
            ((PublisherWorker) this.worker).setProxyEnabled(isProxyEnabled());
            ((PublisherWorker) this.worker).init();
            if (!Utils.hasText(getAdvertisingId())) {
                retrieveAdvertisingInfo(true, new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.1
                    @Override // com.bee7.sdk.common.task.TaskFeedback
                    public void onStart() {
                    }

                    @Override // com.bee7.sdk.common.task.TaskFeedback
                    public void onCancel() {
                        com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "No advertising ID", new Object[0]);
                        DefaultPublisher.this.startImpl(feedback);
                    }

                    @Override // com.bee7.sdk.common.task.TaskFeedback
                    public void onResults(Boolean result) {
                    }

                    @Override // com.bee7.sdk.common.task.TaskFeedback
                    public void onFinish(Boolean result) {
                        if (result.booleanValue()) {
                            ((PublisherWorker) DefaultPublisher.this.worker).setAdvertisingId(DefaultPublisher.this.getAdvertisingId());
                            ((PublisherWorker) DefaultPublisher.this.worker).setAdvertisingOptOut(DefaultPublisher.this.getAdvertisingOptOut());
                        } else {
                            com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "Empty advertising ID", new Object[0]);
                        }
                        DefaultPublisher.this.startImpl(feedback);
                    }

                    @Override // com.bee7.sdk.common.task.TaskFeedback
                    public void onError(Exception e) {
                        com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "No advertising ID, error {0}", e);
                        DefaultPublisher.this.startImpl(feedback);
                    }
                });
                return;
            }
            ((PublisherWorker) this.worker).setAdvertisingId(getAdvertisingId());
            ((PublisherWorker) this.worker).setAdvertisingOptOut(getAdvertisingOptOut());
            startImpl(feedback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startImpl(final TaskFeedback<Boolean> feedback) throws IllegalArgumentException {
        setState(AbstractBee7.State.START);
        super.start(feedback);
        this.appOffersModel.setContext(getContext());
        ((PublisherWorker) this.worker).setTestVendorId(getTestVendorId());
        ((PublisherWorker) this.worker).setPlatform(getPlatform());
        ((PublisherWorker) this.worker).start();
        this.mAppInfoReceiver = new AppInfoReceiver(this);
        try {
            IntentFilter iFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
            safedk_IntentFilter_addDataScheme_523d517a6a6f6172388e6155cfb3239c(iFilter, "package");
            getContext().registerReceiver(this.mAppInfoReceiver, iFilter);
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to register app info receiver", new Object[0]);
        }
        ((PublisherWorker) this.worker).postLoadState(new TaskFeedback<Triplet<PublisherConfiguration, Set<String>, PromoConfiguration>>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.2
            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                DefaultPublisher.this.setState(AbstractBee7.State.START_FAILED);
                if (feedback != null) {
                    feedback.onCancel();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(Triplet<PublisherConfiguration, Set<String>, PromoConfiguration> result) {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(Triplet<PublisherConfiguration, Set<String>, PromoConfiguration> result) {
                if (result == null) {
                    DefaultPublisher.this.setState(AbstractBee7.State.START_PENDING);
                    DefaultPublisher.this.checkAndFetchNewConfig(true, new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.2.1
                        @Override // com.bee7.sdk.common.task.TaskFeedback
                        public void onStart() {
                            feedback.onStart();
                        }

                        @Override // com.bee7.sdk.common.task.TaskFeedback
                        public void onCancel() {
                            com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "First fetch config canceled", new Object[0]);
                            feedback.onCancel();
                        }

                        @Override // com.bee7.sdk.common.task.TaskFeedback
                        public void onResults(Boolean result2) {
                        }

                        @Override // com.bee7.sdk.common.task.TaskFeedback
                        public void onFinish(Boolean result2) {
                            com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "First fetch config finished {0}", result2);
                            feedback.onFinish(result2);
                            ReengageNotificationManager.getIt().scheduleNewNotifications(DefaultPublisher.this.getContext(), (PublisherConfiguration) DefaultPublisher.this.getConfiguration());
                        }

                        @Override // com.bee7.sdk.common.task.TaskFeedback
                        public void onError(Exception e2) {
                            com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "First fetch config failed {0}", e2);
                            feedback.onError(e2);
                        }
                    });
                    com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "session: saveSessionStartTimestamp", new Object[0]);
                    SharedPreferencesHelper.saveSessionStartTimestamp(DefaultPublisher.this.getContext());
                    ReengageNotificationManager.getIt().updatePublisherSessionCnt(DefaultPublisher.this.getContext());
                    return;
                }
                DefaultPublisher.this.setState(AbstractBee7.State.STARTED);
                DefaultPublisher.this.setConfiguration(result.first);
                boolean changed = DefaultPublisher.this.changeEnabled(((PublisherConfiguration) DefaultPublisher.this.getConfiguration()).isEnabled());
                DefaultPublisher.this.promoConfiguration = result.third;
                AppOffersModelEvent event = DefaultPublisher.this.appOffersModel.updateConfiguration((PublisherConfiguration) DefaultPublisher.this.getConfiguration(), result.second, DefaultPublisher.this.onOfferListener, DefaultPublisher.this.promoConfiguration);
                com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "session: calculateSessionDuration 1", new Object[0]);
                DefaultPublisher.this.calculateSessionDuration();
                ReengageNotificationManager.getIt().scheduleNewNotifications(DefaultPublisher.this.getContext(), (PublisherConfiguration) DefaultPublisher.this.getConfiguration());
                ((PublisherWorker) DefaultPublisher.this.worker).fireAppImpressionEvent();
                if (feedback != null) {
                    feedback.onFinish(Boolean.valueOf(DefaultPublisher.this.isEnabled()));
                }
                if (changed) {
                    DefaultPublisher.this.fireOnEnableChange();
                }
                DefaultPublisher.this.appOffersModel.fireAppOffersModelEvent(event);
                ((PublisherWorker) DefaultPublisher.this.worker).postPingRequest(DefaultPublisher.this.getConfiguration());
                DefaultPublisher.this.checkAndFetchNewConfig(false, null);
                boolean shouldForce = false;
                if (DefaultPublisher.this.getConfiguration() != null && ((PublisherConfiguration) DefaultPublisher.this.getConfiguration()).getAdUnitsConfig() != null) {
                    shouldForce = ((PublisherConfiguration) DefaultPublisher.this.getConfiguration()).getAdUnitsConfig().size() > 1;
                }
                ((PublisherWorker) DefaultPublisher.this.worker).postSendEventsToBackEnd(shouldForce);
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception e2) {
                DefaultPublisher.this.setState(AbstractBee7.State.START_PENDING);
                DefaultPublisher.this.checkAndFetchNewConfig(true, feedback);
            }
        });
        clearAllServiceNotifications();
        ReengageNotificationManager.getIt().clearReengageNotification(getContext());
    }

    @Override // com.bee7.sdk.common.AbstractBee7, com.bee7.sdk.common.Bee7
    public void pause() {
        if (!AdUnitManager.getInstance().hasVisibleActivity()) {
            saveAppCLoseTimestamp();
            super.pause();
        }
    }

    @Override // com.bee7.sdk.common.AbstractBee7, com.bee7.sdk.common.Bee7
    public void stop() {
        super.stop();
        if (this.worker == 0) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "No worker", new Object[0]);
            return;
        }
        try {
            if (this.mAppInfoReceiver != null) {
                getContext().unregisterReceiver(this.mAppInfoReceiver);
            }
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to unregister app info receiver", e);
        }
        ((PublisherWorker) this.worker).stop();
    }

    @Override // com.bee7.sdk.common.AbstractBee7, com.bee7.sdk.common.Bee7
    public void resume() {
        super.resume();
        if (getConfiguration() == null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "No configuration", new Object[0]);
            switch (AnonymousClass13.$SwitchMap$com$bee7$sdk$common$AbstractBee7$State[getState().ordinal()]) {
                case 1:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Not legal state NONE on resume", new Object[0]);
                    break;
                case 2:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "INIT state in resume", new Object[0]);
                    break;
                case 3:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "INIT_FAILED state in resume", new Object[0]);
                    break;
                case 4:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "START state in resume", new Object[0]);
                    break;
                case 5:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "START_FAILED state in resume", new Object[0]);
                    checkAndFetchNewConfig(true, new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.3
                        @Override // com.bee7.sdk.common.task.TaskFeedback
                        public void onStart() {
                            DefaultPublisher.this.setState(AbstractBee7.State.START_PENDING);
                        }

                        @Override // com.bee7.sdk.common.task.TaskFeedback
                        public void onCancel() {
                            com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "No configuration available", new Object[0]);
                        }

                        @Override // com.bee7.sdk.common.task.TaskFeedback
                        public void onResults(Boolean result) {
                        }

                        @Override // com.bee7.sdk.common.task.TaskFeedback
                        public void onFinish(Boolean result) {
                            com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "Fetched configuration after resume", new Object[0]);
                            ReengageNotificationManager.getIt().scheduleNewNotifications(DefaultPublisher.this.getContext(), (PublisherConfiguration) DefaultPublisher.this.getConfiguration());
                        }

                        @Override // com.bee7.sdk.common.task.TaskFeedback
                        public void onError(Exception e) {
                            com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, e, "Failed to get configuration", new Object[0]);
                        }
                    });
                    break;
                case 6:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "START_PENDING state in resume", new Object[0]);
                    break;
                case 7:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Not legal state STARTED on resume without configuration", new Object[0]);
                    break;
            }
            return;
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "session: calculateSessionDuration 2", new Object[0]);
        calculateSessionDuration();
        ReengageNotificationManager.getIt().scheduleNewNotifications(getContext(), getConfiguration());
        ((PublisherWorker) this.worker).fireAppImpressionEvent();
        this.appOffersModel.checkOffersState();
        ((PublisherWorker) this.worker).postPingRequest(getConfiguration());
        checkAndFetchNewConfig(false, null);
        clearAllServiceNotifications();
        ReengageNotificationManager.getIt().clearReengageNotification(getContext());
        boolean shouldForce = false;
        if (getConfiguration() != null && getConfiguration().getAdUnitsConfig() != null) {
            shouldForce = getConfiguration().getAdUnitsConfig().size() > 1;
        }
        ((PublisherWorker) this.worker).postSendEventsToBackEnd(shouldForce);
    }

    /* JADX INFO: renamed from: com.bee7.sdk.publisher.DefaultPublisher$13, reason: invalid class name */
    static /* synthetic */ class AnonymousClass13 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$common$AbstractBee7$State = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/DefaultPublisher$13;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/DefaultPublisher$13;-><clinit>()V");
                safedk_DefaultPublisher$13_clinit_1b251d571b7db8c121d3082e9a792c45();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/DefaultPublisher$13;-><clinit>()V");
            }
        }

        static void safedk_DefaultPublisher$13_clinit_1b251d571b7db8c121d3082e9a792c45() {
            $SwitchMap$com$bee7$sdk$common$AbstractBee7$State = new int[AbstractBee7.State.values().length];
            try {
                $SwitchMap$com$bee7$sdk$common$AbstractBee7$State[AbstractBee7.State.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$bee7$sdk$common$AbstractBee7$State[AbstractBee7.State.INIT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$bee7$sdk$common$AbstractBee7$State[AbstractBee7.State.INIT_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$bee7$sdk$common$AbstractBee7$State[AbstractBee7.State.START.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$bee7$sdk$common$AbstractBee7$State[AbstractBee7.State.START_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$bee7$sdk$common$AbstractBee7$State[AbstractBee7.State.START_PENDING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$bee7$sdk$common$AbstractBee7$State[AbstractBee7.State.STARTED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculateSessionDuration() {
        if (getConfiguration() != null) {
            long oldSessionEnd = SharedPreferencesHelper.getSessionStopTimestamp(getContext());
            long difference = System.currentTimeMillis() - oldSessionEnd;
            if (Math.abs(difference) > getConfiguration().getSessionMinTimeoutSeconds() * 1000) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "session: new session, oldSessionEnd " + oldSessionEnd + ", difference " + difference, new Object[0]);
                if (this.worker != 0 && isEnabled() && oldSessionEnd != 0) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "session: fireAppSessionEvent: session time: " + ((int) ((SharedPreferencesHelper.getSessionStopTimestamp(getContext()) - SharedPreferencesHelper.getSessionStartTimestamp(getContext())) / 1000)) + CampaignEx.JSON_AD_IMP_KEY, new Object[0]);
                    ((PublisherWorker) this.worker).fireAppSessionEvent(SharedPreferencesHelper.getSessionStartTimestamp(getContext()), oldSessionEnd, (int) ((oldSessionEnd - SharedPreferencesHelper.getSessionStartTimestamp(getContext())) / 1000));
                }
                SharedPreferencesHelper.saveSessionStartTimestamp(getContext());
                ReengageNotificationManager.getIt().updatePublisherSessionCnt(getContext());
                return;
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "session: old session, session time: " + ((int) ((SharedPreferencesHelper.getSessionStopTimestamp(getContext()) - SharedPreferencesHelper.getSessionStartTimestamp(getContext())) / 1000)) + CampaignEx.JSON_AD_IMP_KEY, new Object[0]);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void setOnReportingIdChangeListener(OnReportingIdChangeListener listener) {
        this.onReportingIdChangeListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndFetchNewConfig(boolean force, final TaskFeedback<Boolean> feedback) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "checkAndFetchNewConfig(force={0}, pending={1}", Boolean.valueOf(force), Boolean.valueOf(this.mPendingInitForce));
        if (!force && !this.mPendingInitForce) {
            checkAdvertisers(isRefreshTime());
        } else {
            this.mPendingInitForce = false;
            ((PublisherWorker) this.worker).postFetchNewConfig(getConfiguration(), new TaskFeedback<PublisherConfiguration>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.4
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                    if (feedback != null) {
                        feedback.onStart();
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                    if (feedback != null) {
                        feedback.onCancel();
                    }
                    if (DefaultPublisher.this.getState() == AbstractBee7.State.START_PENDING) {
                        DefaultPublisher.this.setState(AbstractBee7.State.START_FAILED);
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(PublisherConfiguration result) {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(PublisherConfiguration result) {
                    if (DefaultPublisher.this.getState() == AbstractBee7.State.START_PENDING) {
                        DefaultPublisher.this.setState(AbstractBee7.State.STARTED);
                    }
                    DefaultPublisher.this.setConfiguration(result);
                    boolean changed = DefaultPublisher.this.changeEnabled(((PublisherConfiguration) DefaultPublisher.this.getConfiguration()).isEnabled());
                    if (Utils.hasText(DefaultPublisher.this.promoConfigurationJ)) {
                        DefaultPublisher.this.processPromoConfiguration();
                    }
                    AppOffersModelEvent event = DefaultPublisher.this.appOffersModel.updateConfiguration((PublisherConfiguration) DefaultPublisher.this.getConfiguration(), null, DefaultPublisher.this.onOfferListener, DefaultPublisher.this.promoConfiguration);
                    if (feedback != null) {
                        feedback.onFinish(Boolean.valueOf(DefaultPublisher.this.isEnabled()));
                    }
                    if (changed) {
                        DefaultPublisher.this.fireOnEnableChange();
                    }
                    DefaultPublisher.this.appOffersModel.fireAppOffersModelEvent(event);
                    ((PublisherWorker) DefaultPublisher.this.worker).postQueryAdvertisers((PublisherConfiguration) DefaultPublisher.this.getConfiguration());
                    ((PublisherWorker) DefaultPublisher.this.worker).postAppMetrics((PublisherConfiguration) DefaultPublisher.this.getConfiguration());
                    if (DefaultPublisher.this.onReportingIdChangeListener != null && ((PublisherConfiguration) DefaultPublisher.this.getConfiguration()).isReportingIdChanged() && ((PublisherConfiguration) DefaultPublisher.this.getConfiguration()).getReportingIdTs() > 0) {
                        DefaultPublisher.this.onReportingIdChangeListener.onReportingIdChange(((PublisherConfiguration) DefaultPublisher.this.getConfiguration()).getReportingId(), ((PublisherConfiguration) DefaultPublisher.this.getConfiguration()).getReportingIdTs());
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e) {
                    if (DefaultPublisher.this.getState() == AbstractBee7.State.START_PENDING) {
                        DefaultPublisher.this.setState(AbstractBee7.State.START_FAILED);
                    }
                    if (feedback != null) {
                        feedback.onError(e);
                    }
                }
            });
        }
    }

    private void checkAdvertisers(final boolean fetchNewConfig) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "checkAdvertisers()", new Object[0]);
        if (getConfiguration() == null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "No configuration", new Object[0]);
        } else {
            ((PublisherWorker) this.worker).postCheckAdvertisers(getConfiguration(), new TaskFeedback<Pair<Boolean, Set<String>>>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.5
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(Pair<Boolean, Set<String>> result) {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(Pair<Boolean, Set<String>> result) {
                    if (((Boolean) result.first).booleanValue() || fetchNewConfig) {
                        if (((Boolean) result.first).booleanValue()) {
                            AppOffersModelEvent event = DefaultPublisher.this.appOffersModel.updateConfiguration((PublisherConfiguration) DefaultPublisher.this.getConfiguration(), (Set) result.second, DefaultPublisher.this.onOfferListener, DefaultPublisher.this.promoConfiguration);
                            DefaultPublisher.this.appOffersModel.fireAppOffersModelEvent(event);
                        }
                        DefaultPublisher.this.checkAndFetchNewConfig(true, null);
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e) {
                }
            });
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public AppOffersModel getAppOffersModel() {
        return this.appOffersModel;
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void cancelAppOffer() {
        ((PublisherWorker) this.worker).cancelAppOffer();
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void startAppOffer(AppOffer appOffer, TaskFeedback<Void> feedback) throws NotEnabledException {
        if (appOffer == null) {
            if (feedback != null) {
                feedback.onStart();
                feedback.onCancel();
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Missing appOffer", new Object[0]);
            return;
        }
        startAppOffer(appOffer, null, feedback);
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void startAppOffer(String appOfferId, TaskFeedback<Void> feedback) throws NotEnabledException {
        startAppOffer(appOfferId, null, null, "", feedback);
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void startAppOffer(AppOffer appOffer, AppOfferWithResult appOfferWithResult, TaskFeedback<Void> feedback, long startAppOfferTimestamp) throws NotEnabledException {
        this.startAppOfferTimestamp = startAppOfferTimestamp;
        if (appOffer == null) {
            if (feedback != null) {
                feedback.onStart();
                feedback.onCancel();
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Missing appOffer", new Object[0]);
            return;
        }
        startAppOffer(appOffer, appOfferWithResult, feedback);
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void startAppOffer(AppOffer appOffer, AppOfferWithResult appOfferWithResult, TaskFeedback<Void> feedback) throws NotEnabledException {
        startAppOffer(appOffer, appOfferWithResult, gwUnitId, feedback);
    }

    public void startAppOffer(AppOffer appOffer, AppOfferWithResult appOfferWithResult, String adUnitId, TaskFeedback<Void> feedback) throws NotEnabledException {
        if (appOffer == null) {
            if (feedback != null) {
                feedback.onStart();
                feedback.onCancel();
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Missing appOffer", new Object[0]);
            return;
        }
        startAppOffer(appOffer.getId(), appOffer, appOfferWithResult, adUnitId, feedback);
    }

    protected void startAppOffer(final String appOfferId, AppOffer appOffer, AppOfferWithResult appOfferWithResult, final String adUnitId, final TaskFeedback<Void> feedback) throws NotEnabledException {
        long currentTime = System.currentTimeMillis();
        if (this.startAppOfferCallTime > currentTime - 500) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Preventing clicks within 500ms timeframe", new Object[0]);
            if (feedback != null) {
                feedback.onCancel();
                return;
            }
            return;
        }
        this.startAppOfferCallTime = System.currentTimeMillis();
        try {
            Utils.ensureMainThread();
            ensureEnabled();
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to start app offer {0}", appOfferId);
            if (feedback != null) {
                feedback.onError(e);
            }
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "startAppOffer({0})", appOfferId);
        if (!this.mDisableProgressIndicator) {
            showProgressDialog();
        }
        if (appOffer != null && (appOffer instanceof PromoAppOffer)) {
            ((PublisherWorker) this.worker).postStartPromoOffer((PromoAppOffer) appOffer, appOfferWithResult, getConfiguration(), this.startAppOfferTimestamp, new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.6
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                    if (feedback != null) {
                        feedback.onStart();
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                    DefaultPublisher.this.hideProgressDialog();
                    if (feedback != null) {
                        feedback.onCancel();
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(Boolean result) {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(Boolean result) {
                    DefaultPublisher.this.hideProgressDialog();
                    if (feedback != null) {
                        feedback.onFinish(null);
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e2) {
                    DefaultPublisher.this.hideProgressDialog();
                    if (feedback != null) {
                        feedback.onError(e2);
                    }
                }
            });
        } else {
            AppOfferImpl offerImpl = (appOffer == null || !(appOffer instanceof AppOfferImpl)) ? null : (AppOfferImpl) appOffer;
            ((PublisherWorker) this.worker).postStartAppOffer(appOfferId, offerImpl != null ? offerImpl.getConfiguration() : null, appOfferWithResult, getConfiguration(), this.startAppOfferTimestamp, adUnitId, new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.7
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                    if (feedback != null) {
                        feedback.onStart();
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                    DefaultPublisher.this.hideProgressDialog();
                    if (feedback != null) {
                        feedback.onCancel();
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(Boolean result) {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(Boolean result) {
                    DefaultPublisher.this.hideProgressDialog();
                    AppOffersModelEvent event = null;
                    if (result.booleanValue()) {
                        event = DefaultPublisher.this.appOffersModel.changeAppOfferToPendingInstall(appOfferId, adUnitId);
                    }
                    if (feedback != null) {
                        feedback.onFinish(null);
                    }
                    if (event != null) {
                        DefaultPublisher.this.appOffersModel.fireAppOffersModelEvent(event);
                    }
                    ((PublisherWorker) DefaultPublisher.this.worker).postSendEventsToBackEnd(true);
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e2) {
                    DefaultPublisher.this.hideProgressDialog();
                    if (feedback != null) {
                        feedback.onError(e2);
                    }
                }
            });
        }
    }

    public void resolveAdClick(String adId, TaskFeedback<String> taskFeedback) {
        if (!isEnabled()) {
            if (taskFeedback != null) {
                taskFeedback.onCancel();
                return;
            }
            return;
        }
        ((PublisherWorker) this.worker).resolveAdClick(adId, getConfiguration(), taskFeedback);
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public float getExchangeRate() {
        if (getConfiguration() != null) {
            return getConfiguration().getExchangeRate();
        }
        return 1.0f;
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void claimReward(Uri claimData, final TaskFeedback<RewardCollection> feedback) throws NotEnabledException {
        try {
            Utils.ensureMainThread();
            ensureEnabled();
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to claim reward", new Object[0]);
            if (feedback != null) {
                feedback.onError(e);
            }
        }
        ((PublisherWorker) this.worker).postClaimAllRewards(claimData, getConfiguration(), this.mRewardingServiceActiveOnStart, new TaskFeedback<RewardCollection>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.8
            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
                if (feedback != null) {
                    feedback.onStart();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                if (feedback != null) {
                    feedback.onCancel();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(RewardCollection result) {
                RewardCollection joinedRes = new RewardCollection(new ArrayList());
                if (DefaultPublisher.this.firstClaimReward) {
                    DefaultPublisher.this.firstClaimReward = false;
                    RewardCollection pending = DefaultPublisher.this.loadPendingRewards();
                    if (pending != null) {
                        joinedRes.addAll(pending);
                    }
                }
                if (result != null && !result.isEmpty()) {
                    DefaultPublisher.this.storePendingRewards(result);
                    joinedRes.addAll(result);
                }
                if (feedback != null) {
                    feedback.onResults(joinedRes);
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(RewardCollection result) {
                if (feedback != null) {
                    feedback.onFinish(result);
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception e2) {
                if (feedback != null) {
                    feedback.onError(e2);
                }
            }
        }, this.promoConfiguration);
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void claimLocalReward(Uri claimData, final TaskFeedback<Reward> feedback) throws NotEnabledException {
        try {
            Utils.ensureMainThread();
            ensureEnabled();
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to claim local reward", new Object[0]);
            if (feedback != null) {
                feedback.onError(e);
            }
        }
        Assert.notNull(claimData, "claimData must not be null");
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "claimLocalReward({0})", claimData);
        ((PublisherWorker) this.worker).postClaimReward(claimData, getConfiguration(), new TaskFeedback<Reward>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.9
            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
                if (feedback != null) {
                    feedback.onStart();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                if (feedback != null) {
                    feedback.onCancel();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(Reward result) {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(Reward result) {
                if (feedback != null) {
                    feedback.onFinish(result);
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception e2) {
                if (feedback != null) {
                    feedback.onError(e2);
                }
            }
        });
    }

    @Override // com.bee7.sdk.publisher.AppInfoReceiverController
    public void packageAdded() {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received notification packageAdded", new Object[0]);
        if (isEnabled() && this.worker != 0 && getConfiguration().isConversionTrackingEnabled()) {
            ((PublisherWorker) this.worker).postTrackConversions();
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void clearDeviceState(String bee7VendorKey, String bee7VendorId, final TaskFeedback<String> feedback) {
        try {
            Utils.ensureMainThread();
            ensureEnabled();
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to clear device state", new Object[0]);
            if (feedback != null) {
                feedback.onError(e);
            }
        }
        showProgressDialog();
        ((PublisherWorker) this.worker).postClearDeviceState(bee7VendorKey, bee7VendorId, new TaskFeedback<String>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.10
            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
                if (feedback != null) {
                    feedback.onStart();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                DefaultPublisher.this.hideProgressDialog();
                if (feedback != null) {
                    feedback.onCancel();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(String result) {
                DefaultPublisher.this.hideProgressDialog();
                if (feedback != null) {
                    feedback.onResults(result);
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(String result) {
                DefaultPublisher.this.hideProgressDialog();
                if (feedback != null) {
                    feedback.onFinish(result);
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception e2) {
                DefaultPublisher.this.hideProgressDialog();
                if (feedback != null) {
                    feedback.onError(e2);
                }
            }
        });
    }

    private void ensureEnabled() {
        if (!isEnabled()) {
            throw new NotEnabledException("Publisher must be enabled");
        }
    }

    @Override // com.bee7.sdk.common.AbstractBee7, com.bee7.sdk.common.Bee7
    public void setTestVendorId(String testVendorId) {
        super.setTestVendorId(testVendorId);
        if (this.worker != 0) {
            ((PublisherWorker) this.worker).setTestVendorId(testVendorId);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void requestAppOffersOfType(Publisher.AppOffersType type) {
        Utils.ensureMainThread();
        if (type != null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Request app offers of type: {0}", type);
            boolean changed = true;
            if (getContext().getSharedPreferences(PublisherWorker.PREF_OFFERS_TYPE, 0).contains(PublisherWorker.PREF_OFFERS_TYPE_KEY)) {
                Publisher.AppOffersType oldType = Publisher.AppOffersType.valueOf(getContext().getSharedPreferences(PublisherWorker.PREF_OFFERS_TYPE, 0).getString(PublisherWorker.PREF_OFFERS_TYPE_KEY, Publisher.AppOffersType.ANY.toString()));
                if (type.equals(oldType)) {
                    changed = false;
                }
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Request app offers of type previous: {0}", oldType);
            } else if (type.equals(Publisher.AppOffersType.ANY)) {
                changed = false;
            }
            if (changed) {
                getContext().getSharedPreferences(PublisherWorker.PREF_OFFERS_TYPE, 0).edit().putString(PublisherWorker.PREF_OFFERS_TYPE_KEY, type.toString()).commit();
                if (isEnabled()) {
                    checkAndFetchNewConfig(true, null);
                } else {
                    this.mPendingInitForce = true;
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Request app offers of type pending", new Object[0]);
                }
            }
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void disableProgressIndicator() {
        this.mDisableProgressIndicator = true;
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onVideoPrequalificationWatched(String appId, int watchedProgress, long rewardGiven, String adUnitId) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app video watched event progress: " + watchedProgress + ", rewardGiven: " + rewardGiven, new Object[0]);
            ((PublisherWorker) this.worker).postVideoWatchedEvent(appId, watchedProgress, rewardGiven, getConfiguration(), adUnitId);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onVideoStartEvent(String appId) {
        onVideoStartEvent(appId, gwUnitId);
    }

    public void onVideoStartEvent(String appId, String adUnitId) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app video start event", new Object[0]);
            ((PublisherWorker) this.worker).fireVideoStartEvent(appId, getConfiguration(), adUnitId);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onVideoFailedEvent(String appId, String error, boolean disabled) {
        onVideoFailedEvent(appId, error, gwUnitId, disabled);
    }

    public void onVideoFailedEvent(String appId, String error, String adUnitId, boolean disabled) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app video failed event: " + error, new Object[0]);
            ((PublisherWorker) this.worker).fireVideoFailedEvent(appId, error, getConfiguration(), adUnitId, disabled);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onVideoMuteEvent(String appId, boolean mute) {
        onVideoMuteEvent(appId, mute, gwUnitId);
    }

    public void onVideoMuteEvent(String appId, boolean mute, String adUnitId) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app video mute event: " + mute, new Object[0]);
            ((PublisherWorker) this.worker).fireVideoMuteEvent(appId, mute, getConfiguration(), adUnitId);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onVideoFullscreenEvent(String appId) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app video fullscreen event", new Object[0]);
            ((PublisherWorker) this.worker).fireVideoFullscreenEvent(appId, getConfiguration(), gwUnitId);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onVideoReplayEvent(String appId) {
        onVideoReplayEvent(appId, gwUnitId);
    }

    public void onVideoReplayEvent(String appId, String adUnitId) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app video fullscreen event", new Object[0]);
            ((PublisherWorker) this.worker).fireVideoReplayEvent(appId, adUnitId, getConfiguration());
        }
    }

    public void onVideoClosed(String appId, String adUnitId) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app ad unit closed event", new Object[0]);
            ((PublisherWorker) this.worker).fireVideoClosedEvent(appId, adUnitId, getConfiguration());
        }
    }

    public void onVideoPaused(String appId, String adUnitId, int watchedProgress) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app ad unit paused event", new Object[0]);
            ((PublisherWorker) this.worker).fireVideoPausedEvent(appId, adUnitId, getConfiguration(), watchedProgress);
        }
    }

    public void onVideoAdLoadRequest(String adUnitId) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app ad unit load request event", new Object[0]);
            ((PublisherWorker) this.worker).fireVideoAdUnitLoadRequest(adUnitId);
        }
    }

    public void onVideoAdViewCompleted(String appId, String adUnitId) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app ad unit view completed event", new Object[0]);
            ((PublisherWorker) this.worker).fireVideoAdViewCompleted(appId, adUnitId, getConfiguration());
        }
    }

    public void onVideoAdPartViewCompleted(String appId, String adUnitId, int mark) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app ad unit part view completed event", new Object[0]);
            ((PublisherWorker) this.worker).fireVideoAdVPartViewCompleted(appId, adUnitId, mark, getConfiguration());
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onAppOffersImpression(String offers) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onAppOffersImpression", offers);
        AppOffer offer = getAppOffersModel().getCurrentAppOffer(offers);
        if (offer != null) {
            AppOfferWithResult appOfferWithResultImpl = new AppOfferWithResultImpl(offer);
            appOfferWithResultImpl.setClickOrigin(Publisher.AppOfferStartOrigin.DEFAULT_BTN);
            appOfferWithResultImpl.setVideoOffered(false);
            appOfferWithResultImpl.setLayoutType(GameWallConfiguration.LayoutType.PORTRAIT);
            appOfferWithResultImpl.setUnitType(GameWallConfiguration.UnitType.OFFER_LIST);
            appOfferWithResultImpl.setGameWallPosition(new Pair<>(Integer.valueOf(offer.getPriority()), 0));
            List<AppOfferWithResult> res = new ArrayList<>(1);
            res.add(appOfferWithResultImpl);
            onAppOffersImpression(res);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onAppOffersImpression(List<AppOfferWithResult> offerWithResults) {
        onAppOffersImpression(offerWithResults, gwUnitId);
    }

    public void onAppOffersImpression(List<AppOfferWithResult> offerWithResults, String adUnitId) {
        if (isEnabled() && offerWithResults != null) {
            List<AppOfferWithResult> tmpOffers = new ArrayList<>(offerWithResults);
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received app offers impression notice size: " + tmpOffers.size(), new Object[0]);
            ((PublisherWorker) this.worker).postAppOffersImpression(tmpOffers, adUnitId, getConfiguration(), this.promoConfiguration != null ? this.promoConfiguration.getImpressionUrl() : "");
            FrequencyCapHelper.saveAppOffersImpressions(getContext(), tmpOffers);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onExternalOfferImpression(AppOfferWithResult offerWithResults) {
        if (isEnabled() && offerWithResults != null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received external offer impression {0}: ", offerWithResults.getAppOffer().getId());
            ((PublisherWorker) this.worker).postExternalOfferImpression(offerWithResults, gwUnitId);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onExternalOfferClick(AppOfferWithResult offerWithResults) {
        if (isEnabled() && offerWithResults != null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received external offer click {0}: ", offerWithResults.getAppOffer().getId());
            ((PublisherWorker) this.worker).postExternalOfferClick(offerWithResults, gwUnitId);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void setAgeGate(boolean hasPassed) {
        Utils.ensureMainThread();
        this.mAgeGatePassed = hasPassed;
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting age gate: {0}", Boolean.valueOf(hasPassed));
        boolean changed = true;
        if (getContext().getSharedPreferences(PublisherWorker.PREF_AGE_GATE, 0).contains(PublisherWorker.PREF_AGE_GATE_KEY)) {
            boolean passed = getContext().getSharedPreferences(PublisherWorker.PREF_AGE_GATE, 0).getBoolean(PublisherWorker.PREF_AGE_GATE_KEY, false);
            if (passed == hasPassed) {
                changed = false;
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting age gate previous: {0}", Boolean.valueOf(passed));
        }
        syncAgeGateInfo(hasPassed, -1);
        if (changed) {
            if (isEnabled()) {
                checkAndFetchNewConfig(true, null);
            } else {
                this.mPendingInitForce = true;
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting age gate pending", new Object[0]);
            }
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void setAgeGate(boolean hasPassed, int birthYear) {
        int prevYear;
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting age gate: {0} {1}", Boolean.valueOf(hasPassed), Integer.valueOf(birthYear));
        this.mAgeGatePassed = hasPassed;
        boolean changed = true;
        if (getContext().getSharedPreferences(PublisherWorker.PREF_AGE_GATE, 0).contains(PublisherWorker.PREF_AGE_GATE_KEY)) {
            boolean passed = getContext().getSharedPreferences(PublisherWorker.PREF_AGE_GATE, 0).getBoolean(PublisherWorker.PREF_AGE_GATE_KEY, false);
            if (passed == hasPassed) {
                changed = false;
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting age gate previous: {0}", Boolean.valueOf(passed));
            if (!changed && (prevYear = getContext().getSharedPreferences(PublisherWorker.PREF_AGE_GATE, 0).getInt(PublisherWorker.PREF_AGE_GATE_YEAR_KEY, -1)) > -1) {
                if (prevYear != birthYear) {
                    changed = true;
                }
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting age gate year previous: {0}", Integer.valueOf(prevYear));
            }
        }
        syncAgeGateInfo(hasPassed, birthYear);
        if (changed) {
            if (isEnabled()) {
                checkAndFetchNewConfig(true, null);
            } else {
                this.mPendingInitForce = true;
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting age gate pending", new Object[0]);
            }
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void setUserGender(int gender) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting user gender: {0}", Integer.valueOf(gender));
        if (!this.mAgeGatePassed) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting user gender ignored", new Object[0]);
            return;
        }
        boolean changed = true;
        if (getContext().getSharedPreferences(PublisherWorker.PREF_AGE_GATE, 0).contains(PublisherWorker.PREF_AGE_GATE_GENDER_KEY)) {
            int prevGender = getContext().getSharedPreferences(PublisherWorker.PREF_AGE_GATE, 0).getInt(PublisherWorker.PREF_AGE_GATE_GENDER_KEY, -1);
            if (gender == prevGender) {
                changed = false;
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting user gender previous: {0}", Integer.valueOf(prevGender));
        } else if (gender == 0) {
            changed = false;
        }
        if (changed) {
            getContext().getSharedPreferences(PublisherWorker.PREF_AGE_GATE, 0).edit().putInt(PublisherWorker.PREF_AGE_GATE_GENDER_KEY, gender).commit();
            if (isEnabled()) {
                checkAndFetchNewConfig(true, null);
            } else {
                this.mPendingInitForce = true;
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting user gender pending", new Object[0]);
            }
        }
    }

    private void syncAgeGateInfo(boolean hasPassed, int birthYear) {
        SharedPreferences.Editor spe = getContext().getSharedPreferences(PublisherWorker.PREF_AGE_GATE, 0).edit();
        spe.putBoolean(PublisherWorker.PREF_AGE_GATE_KEY, hasPassed);
        if (!hasPassed) {
            spe.remove(PublisherWorker.PREF_AGE_GATE_YEAR_KEY);
            spe.remove(PublisherWorker.PREF_AGE_GATE_GENDER_KEY);
        } else {
            spe.putInt(PublisherWorker.PREF_AGE_GATE_YEAR_KEY, birthYear);
        }
        spe.commit();
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void setTestVariant(String variant) {
        Utils.ensureMainThread();
        if (variant != null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting test variant: {0}", variant);
            boolean changed = true;
            if (getContext().getSharedPreferences(PublisherWorker.PREF_TEST_VAR, 0).contains(PublisherWorker.PREF_TEST_VAR_KEY)) {
                String id = getContext().getSharedPreferences(PublisherWorker.PREF_TEST_VAR, 0).getString(PublisherWorker.PREF_TEST_VAR_KEY, "");
                if (variant.equals(id)) {
                    changed = false;
                }
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting test variant previous: {0}", id);
            }
            if (changed) {
                getContext().getSharedPreferences(PublisherWorker.PREF_TEST_VAR, 0).edit().putString(PublisherWorker.PREF_TEST_VAR_KEY, variant).commit();
                if (isEnabled()) {
                    checkAndFetchNewConfig(true, null);
                } else {
                    this.mPendingInitForce = true;
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting test variant pending", new Object[0]);
                }
            }
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void setStoreId(String storeId) {
        Utils.ensureMainThread();
        if (Utils.hasText(storeId)) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting store id: {0}", storeId);
            boolean changed = true;
            if (Utils.getStoreId(getContext()) != null) {
                String id = Utils.getStoreId(getContext());
                if (storeId.equals(id)) {
                    changed = false;
                }
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting store id previous: {0}", id);
            }
            if (changed) {
                Utils.setStoreId(getContext(), storeId);
                if (isEnabled()) {
                    checkAndFetchNewConfig(true, null);
                } else {
                    this.mPendingInitForce = true;
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Setting store id pending", new Object[0]);
                }
            }
        }
    }

    public void updateCustomNotifications(String notificationsJ, long gwOpenTs) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "update custom notifications {0}, {1}", notificationsJ, Long.valueOf(gwOpenTs));
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onGameWallButtonImpression() {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received GW button impression notice", new Object[0]);
            ((PublisherWorker) this.worker).fireGwButtonImpressionEvent(gwUnitId);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onGameWallImpression() {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received GW impression notice", new Object[0]);
            List<AppOffer> offers = this.appOffersModel.getCurrentOrderedAppOffers(AppOffersModel.AppOffersState.NOT_CONNECTED_AND_PENDING_INSTALL);
            String data = "";
            if (offers != null) {
                try {
                    if (!offers.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        for (AppOffer offer : offers) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("new_score", offer.getAdjScore());
                            JSONArray countsJ = new JSONArray();
                            JSONObject impsJ = new JSONObject();
                            impsJ.put("impression", offer.getImpCnt());
                            countsJ.put(impsJ);
                            jSONObject.put("counts", countsJ);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(offer.getId(), jSONObject);
                            jSONArray.put(jSONObject2);
                        }
                        data = jSONArray.toString();
                    }
                } catch (Exception ex) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, ex, "Failed to prepare data for gw impression event", new Object[0]);
                }
            }
            ((PublisherWorker) this.worker).fireGwImpressionEvent(data, gwUnitId);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onGameWallCloseImpression() {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received GW close impression notice", new Object[0]);
            ((PublisherWorker) this.worker).fireGwCloseImpressionEvent(gwUnitId);
            ((PublisherWorker) this.worker).postSendEventsToBackEnd(true);
            this.appOffersModel.onGameWallSession();
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public Reward generateVideoReward(AppOffer offer) {
        return generateVideoReward(offer, gwUnitId);
    }

    public Reward generateVideoReward(AppOffer offer, String adUnitId) {
        Utils.ensureMainThread();
        if (!isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to prepare video reward, not enabled", new Object[0]);
            return null;
        }
        if (offer == null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to prepare video reward, no offer", new Object[0]);
            return null;
        }
        try {
            AppOffer currOffer = this.appOffersModel.getCurrentAppOffer(offer.getId(), adUnitId);
            if (currOffer == null) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to find offer for video reward: {0}", offer.getId());
                return null;
            }
            int maxPointsPerReward = getConfiguration().getMaxPointsPerReward();
            int points = currOffer.getVideoReward();
            if (points > maxPointsPerReward) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Capping reward {0} to {1}", Integer.valueOf(points), Integer.valueOf(maxPointsPerReward));
                points = maxPointsPerReward;
            }
            int vcAmount = (int) (getConfiguration().getExchangeRate() * points);
            if (vcAmount < 1) {
                vcAmount = 1;
                points = (int) Math.ceil(1 / getConfiguration().getExchangeRate());
            }
            PublisherConfiguration.Advertiser advertiser = ((PublisherWorker) this.worker).getAdvertiserConfiguration(offer.getId(), getConfiguration());
            if (advertiser == null) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Video reward from offer: {0}", offer.getId());
                Map<String, URL> sizeIconUrls = new HashMap<>();
                sizeIconUrls.put("small", offer.getIconUrl(AppOffer.IconUrlSize.SMALL));
                sizeIconUrls.put("large", offer.getIconUrl(AppOffer.IconUrlSize.LARGE));
                Reward reward = new Reward(points, vcAmount, offer.getId(), offer.getLocalizedName(), null, offer.getLocalizedShortName(), null, "", null, sizeIconUrls, false, 0L);
                reward.setVideoReward(true);
                return reward;
            }
            Reward reward2 = new Reward(points, vcAmount, advertiser.getId(), advertiser.getName(), advertiser.getAssets().getL10nNames(), advertiser.getShortName(), advertiser.getAssets().getL10nShortNames(), advertiser.getDescription(), advertiser.getAssets().getL10nDescriptions(), advertiser.getAssets().getSizeIconUrls(), false, advertiser.getCampaignId());
            reward2.setCachedIconUrl(AssetsManager.getInstance().getCachedBitmapUrl(getContext(), reward2.getIconUrl(Reward.IconUrlSize.LARGE)));
            reward2.setVideoReward(true);
            return reward2;
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to generate video reward {0}", offer.getId());
            return null;
        }
    }

    protected void showProgressDialog() {
        try {
            Dialog dialog = new Dialog(getContext());
            this.mDialog = dialog;
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleLarge);
            dialog.requestWindowFeature(1);
            dialog.setContentView(progressBar);
            dialog.setCancelable(false);
            dialog.show();
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "bee7 show progress dialog", new Object[0]);
        }
    }

    protected void hideProgressDialog() {
        try {
            if (this.mDialog != null) {
                this.mDialog.dismiss();
                this.mDialog = null;
            }
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "bee7 hide progress dialog", new Object[0]);
        }
    }

    private void clearAllServiceNotifications() {
    }

    public void setOnOfferListener(OnOfferListener onOfferListener) {
        this.onOfferListener = onOfferListener;
        if (this.appOffersModel != null) {
            this.appOffersModel.setOnOfferListener(onOfferListener);
        }
    }

    public PublisherConfiguration.BannerNotificationConfig getBannerNotificationConfig() {
        if (getConfiguration() != null) {
            return getConfiguration().getBannerNotificationConfig();
        }
        return null;
    }

    public GameWallConfiguration.VideoPrequalGlobalConfig getVideoPrequalGlobalConfig() {
        if (isEnabled()) {
            return this.appOffersModel.getVideoPrequalGlobalConfig();
        }
        return null;
    }

    public PublisherConfiguration.AdUnitConfig getAdUnitConfig(String adUnitId) {
        if (getConfiguration() == null || getConfiguration().getAdUnitsConfig() == null) {
            return null;
        }
        return getConfiguration().getAdUnitsConfig().get(adUnitId);
    }

    public void saveGameWallOpenTimestamp() {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "saveGameWallOpenTimestamp", new Object[0]);
        SharedPreferencesNotificationsHelper helper = new SharedPreferencesNotificationsHelper(getContext(), this);
        helper.saveGameWallOpenTimestamp();
    }

    public boolean saveAppStartTimestamp() {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "saveAppStartTimestamp", new Object[0]);
        SharedPreferencesNotificationsHelper helper = new SharedPreferencesNotificationsHelper(getContext(), this);
        return helper.saveAppStartTimestamp();
    }

    public void saveGameWallCloseTimestamp() {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "saveGameWallCloseTimestamp", new Object[0]);
        if (getConfiguration() != null) {
            SharedPreferencesNotificationsHelper helper = new SharedPreferencesNotificationsHelper(getContext(), this);
            helper.saveGameWallCloseTimestamp();
        }
    }

    public void saveAppCLoseTimestamp() {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "saveAppCLoseTimestamp", new Object[0]);
        if (getConfiguration() != null) {
            SharedPreferencesNotificationsHelper helper = new SharedPreferencesNotificationsHelper(getContext(), this);
            helper.saveAppCLoseTimestamp();
        }
        if (getConfiguration() != null) {
            SharedPreferencesHelper.saveSessionStopTimestamp(getContext());
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "session: saveSessionStopTimestamp, session time: " + ((int) ((SharedPreferencesHelper.getSessionStopTimestamp(getContext()) - SharedPreferencesHelper.getSessionStartTimestamp(getContext())) / 1000)) + CampaignEx.JSON_AD_IMP_KEY, new Object[0]);
        }
    }

    public List<AppOffer> getNextOffersForBannerNotification(int numberOfOffersInBannerNotification, boolean videoBannerNotification, int numberOfItemsInGwUnitListHolder, boolean isPortrate) {
        List<AppOffer> offers = getAppOffersModel().getCurrentOrderedAppOffers(AppOffersModel.AppOffersState.NOT_CONNECTED_AND_PENDING_INSTALL);
        filterNotShownOffers(offers, numberOfItemsInGwUnitListHolder, isPortrate);
        List<AppOffer> nextOffers = new ArrayList<>();
        SharedPreferencesNotificationsHelper helper = new SharedPreferencesNotificationsHelper(getContext(), this);
        List<AppOffer> offers2 = helper.getOrderedOffers(offers);
        for (int i = 0; i < offers2.size(); i++) {
            AppOffer appOffer = offers2.get(i);
            if (videoBannerNotification) {
                if (Utils.canVideoBePlayed(getContext(), appOffer, getAppOffersModel().getVideoPrequaificationlType())) {
                    nextOffers.add(offers2.get(i));
                }
            } else {
                nextOffers.add(appOffer);
            }
            if (nextOffers.size() >= numberOfOffersInBannerNotification) {
                break;
            }
        }
        return nextOffers;
    }

    private List<AppOffer> filterNotShownOffers(List<AppOffer> offers, int numberOfItemsInGwUnitListHolder, boolean isPortrate) {
        Map<GameWallConfiguration.LayoutType, List<GameWallConfiguration.UnitType>> layoutTypeListMap = getAppOffersModel().getLayoutUnitTypeMap();
        int numberOfShownOffers = 0;
        if (isPortrate && layoutTypeListMap != null && layoutTypeListMap.get(GameWallConfiguration.LayoutType.PORTRAIT) != null) {
            List<GameWallConfiguration.UnitType> unitTypes = layoutTypeListMap.get(GameWallConfiguration.LayoutType.PORTRAIT);
            for (GameWallConfiguration.UnitType offerType : unitTypes) {
                if (offerType == GameWallConfiguration.UnitType.OFFER_BANNER) {
                    numberOfShownOffers++;
                } else if (offerType == GameWallConfiguration.UnitType.OFFER_LIST) {
                    numberOfShownOffers += numberOfItemsInGwUnitListHolder;
                } else if (offerType == GameWallConfiguration.UnitType.OFFER_VIDEO) {
                    numberOfShownOffers++;
                }
            }
        } else if (!isPortrate && layoutTypeListMap != null && layoutTypeListMap.containsKey(GameWallConfiguration.LayoutType.LANDSCAPE_LEFT)) {
            List<GameWallConfiguration.UnitType> unitTypes2 = layoutTypeListMap.get(GameWallConfiguration.LayoutType.LANDSCAPE_LEFT);
            for (GameWallConfiguration.UnitType offerType2 : unitTypes2) {
                if (offerType2 == GameWallConfiguration.UnitType.OFFER_BANNER) {
                    numberOfShownOffers++;
                } else if (offerType2 == GameWallConfiguration.UnitType.OFFER_LIST) {
                    numberOfShownOffers += numberOfItemsInGwUnitListHolder;
                } else if (offerType2 == GameWallConfiguration.UnitType.OFFER_VIDEO) {
                    numberOfShownOffers++;
                }
            }
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "numberOfShownOffers " + numberOfShownOffers + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + offers.size(), new Object[0]);
        if (offers.size() > numberOfShownOffers) {
            offers.subList(numberOfShownOffers, offers.size());
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "numberOfShownOffers " + numberOfShownOffers + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + offers.size(), new Object[0]);
        return offers;
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void onBannerNotificationEvent(int bannerType, int layoutType, int action) {
        if (isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received banner notification event", new Object[0]);
            switch (action) {
                case 0:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "BannerNotification Show    : " + bannerType + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + layoutType, new Object[0]);
                    break;
                case 1:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "BannerNotification Click   : " + bannerType + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + layoutType, new Object[0]);
                    break;
                case 2:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "BannerNotification Close   : " + bannerType + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + layoutType, new Object[0]);
                    break;
                case 3:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "BannerNotification Dismiss : " + bannerType + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + layoutType, new Object[0]);
                    break;
                case 4:
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "BannerNotificationTimeout : " + bannerType + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + layoutType, new Object[0]);
                    break;
            }
            ((PublisherWorker) this.worker).fireBannerNotificationEvent(bannerType, layoutType, action);
        }
    }

    @Override // com.bee7.sdk.publisher.Publisher
    public void forceRefresheConfiguration(final TaskFeedback<Boolean> feedback) {
        ((PublisherWorker) this.worker).forceRefresheUrls();
        checkAndFetchNewConfig(true, new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.11
            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
                if (feedback != null) {
                    feedback.onStart();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                if (feedback != null) {
                    feedback.onCancel();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(Boolean result) {
                if (feedback != null) {
                    feedback.onResults(result);
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(Boolean result) {
                DefaultPublisher.this.fireOnEnableChange();
                if (feedback != null) {
                    feedback.onFinish(result);
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception e) {
                DefaultPublisher.this.fireOnEnableChange();
                if (feedback != null) {
                    feedback.onError(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storePendingRewards(RewardCollection rewards) {
        if (getConfiguration() != null && getConfiguration().isPendingNBREnabled() && rewards != null && !rewards.isEmpty()) {
            try {
                for (Reward reward : rewards) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "store pending {0}", reward.getPending());
                    String encoded = encodePending(reward);
                    if (Utils.hasText(encoded)) {
                        getContext().getSharedPreferences("bee7PendingNBR", 0).edit().putString(reward.getPending(), encoded).commit();
                    }
                }
            } catch (Exception ex) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, ex, "storePendingRewards", new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RewardCollection loadPendingRewards() {
        Map<String, ?> rewardsData = getContext().getSharedPreferences("bee7PendingNBR", 0).getAll();
        if (rewardsData == null || rewardsData.isEmpty()) {
            return null;
        }
        ArrayList<Reward> rewards = new ArrayList<>();
        for (Map.Entry<String, ?> data : rewardsData.entrySet()) {
            try {
                String rewardStr = (String) data.getValue();
                Reward reward = decodePending(rewardStr);
                if (reward != null && !getContext().getSharedPreferences("bee7NotifiedNBR", 0).contains(reward.getPending())) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Loaded pending {0}", reward.getPending());
                    rewards.add(reward);
                }
            } catch (Exception ex) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, ex, "Failed to load pending reward", new Object[0]);
            }
        }
        return new RewardCollection(rewards);
    }

    public void removePendingReward(String pendingId) {
        if (Utils.hasText(pendingId)) {
            getContext().getSharedPreferences("bee7PendingNBR", 0).edit().remove(pendingId).commit();
            getContext().getSharedPreferences("bee7NotifiedNBR", 0).edit().putBoolean(pendingId, true).commit();
        }
    }

    String encodePending(Reward reward) {
        try {
            JSONObject rewardJ = reward.toJson();
            String signature = Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.SHA1, reward.getAppId() + getApiKey() + reward.getPending() + reward.getBee7Points() + reward.getVirtualCurrencyAmount());
            rewardJ.put("signature", signature);
            String rewardStr = rewardJ.toString();
            return Utils.encodeToBase64(rewardStr);
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, ex, "Failed to encode pending", new Object[0]);
            return "";
        }
    }

    Reward decodePending(String rewardData) {
        try {
            String rewardStr = Utils.decodeFromBase64(rewardData);
            JSONObject rewardJ = new JSONObject(rewardStr);
            String signature = Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.SHA1, rewardJ.optString("appId") + getApiKey() + rewardJ.optString("pendingId") + rewardJ.optInt("bee7Points", 0) + rewardJ.optInt("virtualCurrencyAmount", 0));
            if (signature.equals(rewardJ.optString("signature", ""))) {
                return new Reward(rewardJ.toString());
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, ex, "Failed to decode pending", new Object[0]);
        }
        return null;
    }

    public void postLoadVideoAdUnit(String adUnitId, int dailyCap, Map<String, Integer> offerCaps, boolean testMode, TaskFeedback<List<AppOffer>> feedback) {
        if (!isEnabled()) {
            if (feedback != null) {
                feedback.onCancel();
                return;
            }
            return;
        }
        if (feedback != null) {
            feedback.onStart();
        }
        if (!Utils.isHardwareVideoCapable() || SharedPreferencesHelper.isVideoDisabled(getContext())) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Hardware not video capable", new Object[0]);
            if (feedback != null) {
                feedback.onCancel();
                return;
            }
            return;
        }
        if (getConfiguration().getAdUnitsConfig() == null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Configurations not available", new Object[0]);
            if (feedback != null) {
                feedback.onCancel();
                return;
            }
            return;
        }
        PublisherConfiguration.AdUnitConfig adUnitConfig = getConfiguration().getAdUnitsConfig().get(adUnitId);
        if (adUnitConfig == null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Configuration not available", new Object[0]);
            if (feedback != null) {
                feedback.onCancel();
                return;
            }
            return;
        }
        PublisherConfiguration.VideoAdUnitConfig videoAdUnitConfig = (PublisherConfiguration.VideoAdUnitConfig) adUnitConfig.getConfig();
        if (dailyCap >= videoAdUnitConfig.getTotalDailyCap() && !testMode) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Total daily cap reached {0}", Integer.valueOf(dailyCap));
            if (feedback != null) {
                feedback.onCancel();
                return;
            }
            return;
        }
        List<AppOffer> offers = this.appOffersModel.getCurrentOrderedAppOffers(AppOffersModel.AppOffersState.NOT_CONNECTED_AND_PENDING_INSTALL, adUnitId);
        if (offers == null || offers.isEmpty()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Offers not available", new Object[0]);
            if (feedback != null) {
                feedback.onCancel();
                return;
            }
            return;
        }
        ArrayList<AppOffer> resOffers = new ArrayList<>(offers.size());
        int loop = 0;
        boolean doFilter = true;
        while (true) {
            for (AppOffer offer : offers) {
                if (!Utils.hasText(offer.getVideoUrl())) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Not video offer {0}", offer.getId());
                } else if (offerCaps != null && !offerCaps.isEmpty() && offerCaps.containsKey(offer.getId()) && doFilter && offerCaps.get(offer.getId()).intValue() >= videoAdUnitConfig.getOfferDailyCap()) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Reached daily cap for {0} {1}", offer.getId(), offerCaps.get(offer.getId()));
                } else {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Added valid video offer {0}", offer.getId());
                    resOffers.add(offer);
                }
            }
            if (!resOffers.isEmpty() || !testMode || loop > 0) {
                break;
            }
            doFilter = false;
            loop++;
        }
        if (feedback != null) {
            feedback.onFinish(resOffers);
        }
    }

    public void forceSendEvents() {
        if (isEnabled() || this.worker == 0) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Force send events to BE", new Object[0]);
            ((PublisherWorker) this.worker).postSendEventsToBackEnd(true);
        }
    }

    public void updatePromoConfiguration(String configJ) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Update promo configuration", new Object[0]);
        this.promoConfigurationJ = configJ;
        processPromoConfiguration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processPromoConfiguration() {
        if (isEnabled() && this.worker != 0) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Process promo configuration", new Object[0]);
            this.appOffersModel.resetGameWallSession();
            ((PublisherWorker) this.worker).postProcessPromoConfiguration(this.promoConfigurationJ, new TaskFeedback<PromoConfiguration>() { // from class: com.bee7.sdk.publisher.DefaultPublisher.12
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                    DefaultPublisher.this.promoConfigurationJ = "";
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(PromoConfiguration result) {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(PromoConfiguration result) {
                    com.bee7.sdk.common.util.Logger.debug(DefaultPublisher.this.TAG, "Process promo configuration finished {0}", result);
                    DefaultPublisher.this.promoConfiguration = result;
                    DefaultPublisher.this.promoConfigurationJ = "";
                    DefaultPublisher.this.appOffersModel.updateConfiguration((PublisherConfiguration) DefaultPublisher.this.getConfiguration(), null, DefaultPublisher.this.onOfferListener, DefaultPublisher.this.promoConfiguration);
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e) {
                    DefaultPublisher.this.promoConfigurationJ = "";
                }
            });
        }
    }
}
