package com.bee7.sdk.publisher;

import android.content.ActivityNotFoundException;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.bee7.sdk.common.AbstractConfiguration;
import com.bee7.sdk.common.AbstractWorker;
import com.bee7.sdk.common.ClaimData;
import com.bee7.sdk.common.ClaimRewardException;
import com.bee7.sdk.common.ClaimRewardNotInstalledException;
import com.bee7.sdk.common.ClaimRewardStrategyMismatchException;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.common.RewardCollection;
import com.bee7.sdk.common.assets.AssetsManager;
import com.bee7.sdk.common.event.TrackingEvent;
import com.bee7.sdk.common.event.TrackingEventHelper;
import com.bee7.sdk.common.task.HandlerTaskFeedbackWrapper;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.Triplet;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.appoffer.AppOfferImpl;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.PromoAppOffer;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.ui.dialog.RateThisAppNowDialog;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.security.SignatureException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class PublisherWorker extends AbstractWorker<PublisherConfiguration> {
    public static final String PREF_AGE_GATE = "bee7AgeGate";
    public static final String PREF_AGE_GATE_GENDER_KEY = "gender";
    public static final String PREF_AGE_GATE_KEY = "hasPassed";
    public static final String PREF_AGE_GATE_YEAR_KEY = "birthYear";
    private static final String PREF_CLAIMED_REWARDS = "claimedRewards";
    private static final String PREF_GMS_EVENT = "bee7gmsevent";
    public static final String PREF_OFFERS_TYPE = "bee7OffersType";
    public static final String PREF_OFFERS_TYPE_KEY = "offerType";
    public static final String PREF_SESSION_TRACKING_CONF = "bee7StateTrackingConf";
    public static final String PREF_TEST_VAR = "bee7TestVar";
    public static final String PREF_TEST_VAR_KEY = "variantId";
    private static final String THREAD_NAME = "PublisherWorker";
    private AppMetricsHelper appMetricsHelper;
    private PublisherBackendCommunication backendCommunication;
    private Set<String> installedAdvertiserIds;
    private Runnable startAppOfferRunnable;
    private PublisherStateStore stateStore;
    private final Set<String> pendingInstallAdvertiserIds = new HashSet();
    private boolean stopAppOfferRunnable = false;

    PublisherWorker() {
    }

    public void init() {
        Logger.debug(this.TAG, "Init...", new Object[0]);
        PublisherDatabase db = new PublisherDatabase(getContext(), getApiKey());
        this.stateStore = new PublisherStateStore(db);
        setDatabase(db);
        setStateStore(this.stateStore);
        this.appMetricsHelper = new AppMetricsHelper(getContext(), false);
        super.init(THREAD_NAME);
    }

    @Override // com.bee7.sdk.common.AbstractWorker
    public void start() {
        Logger.debug(this.TAG, "Starting...", new Object[0]);
        this.backendCommunication = new PublisherBackendCommunication(getContext(), getApiKey(), getAdvertisingId(), this.USER_AGENT, isAdvertisingOptOut());
        this.backendCommunication.setTestVendorId(getTestVendorId());
        this.backendCommunication.setPlatform(this.platform);
        this.backendCommunication.setProxyEnabled(isProxyEnabled());
        setBackendCommunication(this.backendCommunication);
        super.start();
        this.trackingEventHelper.setPublisherId(getContext().getPackageName());
        Logger.debug(this.TAG, "Started", new Object[0]);
    }

    public void postLoadState(TaskFeedback<Triplet<PublisherConfiguration, Set<String>, PromoConfiguration>> feedback) {
        final HandlerTaskFeedbackWrapper<Triplet<PublisherConfiguration, Set<String>, PromoConfiguration>> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        int delay = 1;
        if (!PromoHelper.hasRequestedPromoData(getContext())) {
            delay = 2500;
        }
        this.executor.postDelayed(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(PublisherWorker.this.TAG, "Loading state...", new Object[0]);
                feedbackWrapper.onStart();
                PromoHelper.setRequestedPromoData(PublisherWorker.this.getContext());
                try {
                    PublisherConfiguration config = (PublisherConfiguration) PublisherWorker.this.loadConfig();
                    List<String> ids = PublisherWorker.this.stateStore.loadPendingInstallAppIds();
                    if (config == null) {
                        feedbackWrapper.onFinish(null);
                        return;
                    }
                    PromoConfiguration promoConfiguration = null;
                    try {
                        PromoConfiguration promoConfiguration2 = new PromoConfiguration(PublisherWorker.this.stateStore.loadPromoConfiguration());
                        promoConfiguration = promoConfiguration2;
                    } catch (Exception e) {
                        Logger.debug(PublisherWorker.this.TAG, e, "Failed to load promo configuration", new Object[0]);
                    }
                    if (ids != null) {
                        PublisherWorker.this.pendingInstallAdvertiserIds.addAll(ids);
                    }
                    Logger.debug(PublisherWorker.this.TAG, "Loaded state: config={0}, pendingInstallAdvertiserIds={1}", config, PublisherWorker.this.pendingInstallAdvertiserIds);
                    PublisherWorker.this.trackingEventHelper.setActiveGroupIds(config.getActiveEventGroups());
                    PublisherWorker.this.trackingEventHelper.setEventsEnabled(config.isEventsEnabled());
                    PublisherWorker.this.trackingEventHelper.setEventsIntervalSeconds(config.getEventsIntervalSeconds());
                    PublisherWorker.this.trackingEventHelper.setReportingId(config.getReportingId());
                    PublisherWorker.this.trackingEventHelper.setEventsBatchSize(config.getEventsBatchSize());
                    PublisherWorker.this.backendCommunication.setEventBaseUrl(config.getEventsBaseUrl());
                    PublisherWorker.this.appMetricsHelper.setConfig(config.getAppMetricsConfig());
                    feedbackWrapper.onFinish(new Triplet(config, new HashSet(PublisherWorker.this.pendingInstallAdvertiserIds), promoConfiguration));
                } catch (Exception e2) {
                    Logger.debug(PublisherWorker.this.TAG, e2, "Error loading state", new Object[0]);
                    feedbackWrapper.onError(e2);
                }
            }
        }, delay);
    }

    public void postSaveState(final PublisherConfiguration conf) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(PublisherWorker.this.TAG, "Saving state...", new Object[0]);
                try {
                    if (conf.getConfigJOr() != null) {
                        PublisherWorker.this.stateStore.saveConfiguration(conf.getConfigJOr());
                    }
                } catch (Exception e) {
                    Logger.debug(PublisherWorker.this.TAG, e, "Error saving state", new Object[0]);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bee7.sdk.common.AbstractWorker
    public PublisherConfiguration fetchNewConfig(PublisherConfiguration oldConfig) throws Exception {
        if (oldConfig != null) {
            checkAdvertisers(oldConfig);
        }
        PublisherConfiguration config = (PublisherConfiguration) super.fetchNewConfig(oldConfig);
        if (config.isEnabled()) {
            boolean mismatch = checkAdvertisers(config);
            if (mismatch) {
                config = (PublisherConfiguration) super.fetchNewConfig(config);
            }
        }
        if (!this.pendingInstallAdvertiserIds.isEmpty()) {
            this.pendingInstallAdvertiserIds.clear();
            this.stateStore.clearPendingInstallAppIds();
        }
        return config;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bee7.sdk.common.AbstractWorker
    public JSONObject fetchConfig(PublisherConfiguration oldConfig) throws Exception {
        long lastConfigTimestamp = oldConfig == null ? 0L : oldConfig.getConfigurationTimestamp();
        Boolean ageGate = null;
        if (getContext().getSharedPreferences(PREF_AGE_GATE, 0).contains(PREF_AGE_GATE_KEY)) {
            ageGate = Boolean.valueOf(getContext().getSharedPreferences(PREF_AGE_GATE, 0).getBoolean(PREF_AGE_GATE_KEY, false));
        }
        Integer birthYear = null;
        if (ageGate != null && ageGate.booleanValue() && getContext().getSharedPreferences(PREF_AGE_GATE, 0).contains(PREF_AGE_GATE_YEAR_KEY)) {
            birthYear = new Integer(getContext().getSharedPreferences(PREF_AGE_GATE, 0).getInt(PREF_AGE_GATE_YEAR_KEY, 0));
        }
        Integer gender = null;
        if (ageGate != null && ageGate.booleanValue() && getContext().getSharedPreferences(PREF_AGE_GATE, 0).contains(PREF_AGE_GATE_GENDER_KEY)) {
            gender = Integer.valueOf(getContext().getSharedPreferences(PREF_AGE_GATE, 0).getInt(PREF_AGE_GATE_GENDER_KEY, 0));
        }
        String testVar = null;
        if (getContext().getSharedPreferences(PREF_TEST_VAR, 0).contains(PREF_TEST_VAR_KEY)) {
            testVar = getContext().getSharedPreferences(PREF_TEST_VAR, 0).getString(PREF_TEST_VAR_KEY, "");
        }
        String storeId = Utils.getStoreId(getContext());
        Publisher.AppOffersType offerType = null;
        if (getContext().getSharedPreferences(PREF_OFFERS_TYPE, 0).contains(PREF_OFFERS_TYPE_KEY)) {
            offerType = Publisher.AppOffersType.valueOf(getContext().getSharedPreferences(PREF_OFFERS_TYPE, 0).getString(PREF_OFFERS_TYPE_KEY, Publisher.AppOffersType.ANY.toString()));
        }
        return this.backendCommunication.fetchConfig(this.installedAdvertiserIds, lastConfigTimestamp, false, ageGate, birthYear, testVar, offerType, storeId, gender);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bee7.sdk.common.AbstractWorker
    public PublisherConfiguration createConfig(JSONObject configJ, long fetchTimestamp) throws Exception {
        return new PublisherConfiguration(getContext(), configJ, fetchTimestamp);
    }

    public void postCheckAdvertisers(final PublisherConfiguration config, TaskFeedback<Pair<Boolean, Set<String>>> feedback) {
        final HandlerTaskFeedbackWrapper<Pair<Boolean, Set<String>>> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.3
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(PublisherWorker.this.TAG, "Checking advertisers...", new Object[0]);
                feedbackWrapper.onStart();
                try {
                    boolean mismatch = PublisherWorker.this.checkAdvertisers(config);
                    Logger.debug(PublisherWorker.this.TAG, "Checked advertisers. Found mismatch? {0}", Boolean.valueOf(mismatch));
                    feedbackWrapper.onFinish(new Pair(Boolean.valueOf(mismatch), new HashSet(PublisherWorker.this.pendingInstallAdvertiserIds)));
                } catch (Exception e) {
                    Logger.debug(PublisherWorker.this.TAG, e, "Error checking advertisers", new Object[0]);
                    feedbackWrapper.onError(e);
                }
            }
        });
    }

    protected boolean checkAdvertisers(PublisherConfiguration configuration) {
        Logger.debug(this.TAG, "Updating advertisers from config: {0}...", configuration);
        List<PublisherConfiguration.Advertiser> advs = new ArrayList<>(15);
        for (String key : configuration.getAdUnitsConfig().keySet()) {
            List<PublisherConfiguration.Advertiser> offers = configuration.getAdUnitsConfig().get(key).getOffers();
            if (offers != null && !offers.isEmpty()) {
                advs.addAll(offers);
            }
        }
        List<PublisherConfiguration.Advertiser> expAdvs = configuration.getExpiredAdvertisers();
        List<PublisherConfiguration.Advertiser> instAdvs = configuration.getInstalledAdvertisers();
        boolean mismatch = false;
        Set<String> newIds = new HashSet<>(advs.size() + instAdvs.size());
        for (PublisherConfiguration.Advertiser a : advs) {
            if (Utils.isAppInstalled(getContext(), a.getId()) && !newIds.contains(a.getId())) {
                newIds.add(a.getId());
                mismatch = true;
            }
        }
        for (PublisherConfiguration.Advertiser a2 : expAdvs) {
            if (Utils.isAppInstalled(getContext(), a2.getId())) {
                newIds.add(a2.getId());
                mismatch = true;
            }
        }
        for (PublisherConfiguration.Advertiser a3 : instAdvs) {
            if (Utils.isAppInstalled(getContext(), a3.getId())) {
                newIds.add(a3.getId());
            } else {
                mismatch = true;
            }
        }
        Logger.debug(this.TAG, "Updated advertisers old={0} to new={1}. Found config mismatch? {2}", this.installedAdvertiserIds, newIds, Boolean.valueOf(mismatch));
        this.installedAdvertiserIds = newIds;
        return mismatch;
    }

    public void postStartPromoOffer(final PromoAppOffer appOffer, final AppOfferWithResult appOfferWithResult, final PublisherConfiguration config, long startAppOfferTimestamp, TaskFeedback<Boolean> feedback) {
        GameWallConfiguration gwConfig;
        Logger.debug(this.TAG, "Starting promo offer {0}...", appOffer.getId());
        this.stopAppOfferRunnable = false;
        feedback.onStart();
        if (Utils.isAppInstalled(getContext(), appOffer.getId())) {
            try {
                Utils.openApp(getContext(), appOffer.getId(), "");
                feedback.onFinish(false);
                return;
            } catch (ActivityNotFoundException e) {
                Logger.debug(this.TAG, "Cannot open presumingly installed advertiser {0}", appOffer.getId());
            }
        }
        final HandlerTaskFeedbackWrapper<Boolean> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        long delay = 0;
        if (config.getAdUnitsConfig().containsKey(DefaultPublisher.gwUnitId) && (gwConfig = (GameWallConfiguration) config.getAdUnitsConfig().get(DefaultPublisher.gwUnitId).getConfig()) != null) {
            delay = ((long) gwConfig.getRedirectingTimeout()) - (System.currentTimeMillis() - startAppOfferTimestamp);
            if (delay < 0 || !gwConfig.isTutorialEnabledRedirecting()) {
                delay = 0;
            }
        }
        this.startAppOfferRunnable = new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.4
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(PublisherWorker.this.TAG, "Starting server promo offer {0}...", appOffer.getId());
                try {
                    PromoHelper.markOfferClick(PublisherWorker.this.getContext(), appOffer.getId(), appOffer.getLocalizedName(), config.getExchangeRate());
                    boolean resolveEnabled = true;
                    if (Utils.hasText(appOffer.getActionUrl())) {
                        resolveEnabled = false;
                        try {
                            Utils.openUrl(PublisherWorker.this.getContext(), appOffer.getActionUrl());
                        } catch (Exception e2) {
                            Logger.debug(PublisherWorker.this.TAG, e2, "Failed to open promo action url {0}", appOffer.getActionUrl());
                        }
                    }
                    StringBuilder sb = new StringBuilder(appOffer.getClickUrl());
                    if (appOfferWithResult != null) {
                        if (appOfferWithResult.getClickOrigin() != null) {
                            sb.append("&cor=").append(appOfferWithResult.getClickOrigin().ordinal());
                        }
                        if (appOfferWithResult.isVideoOffered() != null) {
                            sb.append("&cvo=").append(appOfferWithResult.isVideoOffered().booleanValue());
                        }
                        if (appOfferWithResult.getGameWallPosition() != null) {
                            sb.append("&lx=").append(((Integer) appOfferWithResult.getGameWallPosition().first).intValue());
                            sb.append("&ly=").append(((Integer) appOfferWithResult.getGameWallPosition().second).intValue());
                        }
                        if (appOfferWithResult.getLayoutType() != null) {
                            sb.append("&lo=").append(appOfferWithResult.getLayoutType().ordinal());
                        }
                        if (appOfferWithResult.getUnitType() != null) {
                            sb.append("&lu=").append(appOfferWithResult.getUnitType().ordinal());
                        }
                    }
                    String resolvedUrl = PublisherWorker.this.backendCommunication.resolveDeepLink(sb.toString(), true, resolveEnabled);
                    if (resolveEnabled && Utils.hasText(resolvedUrl)) {
                        Utils.openUrl(PublisherWorker.this.getContext(), resolvedUrl);
                    }
                    feedbackWrapper.onFinish(true);
                } catch (Exception e3) {
                    Logger.debug(PublisherWorker.this.TAG, e3, "Error starting promo offer {0}", appOffer.getId());
                    feedbackWrapper.onError(e3);
                }
            }
        };
        this.executor.postDelayed(this.startAppOfferRunnable, delay);
    }

    public void postStartAppOffer(final String appId, PublisherConfiguration.Advertiser configuration, final AppOfferWithResult appOfferWithResult, final PublisherConfiguration config, long startAppOfferTimestamp, final String adUnitId, TaskFeedback<Boolean> feedback) {
        GameWallConfiguration gwConfig;
        Logger.debug(this.TAG, "Starting local app-offer {0}...", appId);
        this.stopAppOfferRunnable = false;
        feedback.onStart();
        PublisherConfiguration.Advertiser advertiser = configuration;
        boolean installed = false;
        if (advertiser == null) {
            try {
                if (config.getDisabledAdvertisers().contains(appId)) {
                    throw new AppOfferStartException("App offer " + appId + " not allowed");
                }
                advertiser = getAdvertiserConfiguration(appId, config);
                installed = false;
                if (advertiser == null) {
                    throw new AppOfferStartException("App offer " + appId + " not active");
                }
            } catch (AppOfferStartException e) {
                Logger.debug(this.TAG, e, "Error starting local app-offer {0}", appId);
                feedback.onError(e);
                return;
            }
        }
        if (config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK_SVC) && advertiser.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK_SVC)) {
            try {
                this.stateStore.saveRewardingClickApp(appId, PublisherStateStore.RewardingClickSource.SVC);
            } catch (Exception e2) {
                Logger.debug(this.TAG, e2, "Failed to save rewarding click for {0}", appId);
            }
        } else if (config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK) && advertiser.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK)) {
            try {
                this.stateStore.saveRewardingClickApp(appId, PublisherStateStore.RewardingClickSource.COMMON);
            } catch (Exception e3) {
                Logger.debug(this.TAG, e3, "Failed to save rewarding click for {0}", appId);
            }
        }
        if (installed || Utils.isAppInstalled(getContext(), appId)) {
            try {
                Uri startUri = advertiser.getStartUri();
                if (startUri == null) {
                    Logger.debug(this.TAG, "Prepared advertiser start with package and data: {0}", advertiser.getCustomData());
                    Utils.openApp(getContext(), appId, "customData=" + advertiser.getCustomData());
                } else {
                    String url = startUri + "?customData=" + advertiser.getCustomData();
                    Logger.debug(this.TAG, "Prepared advertiser start URL: {0}", url);
                    try {
                        Utils.openUrl(getContext(), url);
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                fireGwOpenEvent(appId, adUnitId);
                feedback.onFinish(false);
                return;
            } catch (ActivityNotFoundException e5) {
                Logger.debug(this.TAG, "Cannot open presumingly installed advertiser {0}", appId);
            }
        }
        final HandlerTaskFeedbackWrapper<Boolean> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        final PublisherConfiguration.Advertiser finalAdvertiser = advertiser;
        long delay = 0;
        if (config.getAdUnitsConfig().containsKey(DefaultPublisher.gwUnitId) && (gwConfig = (GameWallConfiguration) config.getAdUnitsConfig().get(DefaultPublisher.gwUnitId).getConfig()) != null) {
            delay = ((long) gwConfig.getRedirectingTimeout()) - (System.currentTimeMillis() - startAppOfferTimestamp);
            if (delay < 0 || !gwConfig.isTutorialEnabledRedirecting()) {
                delay = 0;
            }
        }
        this.startAppOfferRunnable = new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.5
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(PublisherWorker.this.TAG, "Starting server app-offer {0}...", appId);
                try {
                    boolean changedToPendingInstall = PublisherWorker.this.startAppOffer(finalAdvertiser, appId, appOfferWithResult, config, adUnitId);
                    Logger.debug(PublisherWorker.this.TAG, "Started app-offer: {0}, to pending install: {1}", appId, Boolean.valueOf(changedToPendingInstall));
                    feedbackWrapper.onFinish(Boolean.valueOf(changedToPendingInstall));
                } catch (AppOfferStartException e6) {
                    PublisherWorker.this.trackingEventHelper.addPublisherClickUrlFail(finalAdvertiser.getId(), finalAdvertiser.getServingId(), finalAdvertiser.getCampaignId(), e6.reason, e6.errorCode, e6.getMessage(), e6.clickUrl, adUnitId);
                    PublisherWorker.this.postSendEventsToBackEnd(true);
                    Logger.debug(PublisherWorker.this.TAG, e6, "Error starting app-offer {0}", appId);
                    feedbackWrapper.onError(e6);
                } catch (Exception e7) {
                    PublisherWorker.this.trackingEventHelper.addPublisherClickUrlFail(finalAdvertiser.getId(), finalAdvertiser.getServingId(), finalAdvertiser.getCampaignId(), "Failed to start app offer", 500, e7.getMessage(), "", adUnitId);
                    PublisherWorker.this.postSendEventsToBackEnd(true);
                    Logger.debug(PublisherWorker.this.TAG, e7, "Error starting app-offer {0}", appId);
                    feedbackWrapper.onError(e7);
                }
            }
        };
        this.executor.postDelayed(this.startAppOfferRunnable, delay);
    }

    public void postStartAppOffer(final PublisherConfiguration.Advertiser app, final PublisherConfiguration config, final String adUnitId, TaskFeedback<Boolean> feedback) {
        Logger.debug(this.TAG, "Starting html app-offer {0}...", app.getId());
        feedback.onStart();
        boolean installed = false;
        if (app.getPriority() < 0) {
            installed = true;
        }
        if (config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK_SVC) && app.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK_SVC)) {
            try {
                this.stateStore.saveRewardingClickApp(app.getId(), PublisherStateStore.RewardingClickSource.SVC);
            } catch (Exception e) {
                Logger.debug(this.TAG, e, "Failed to save rewarding click for {0}", app.getId());
            }
        } else if (config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK) && app.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK)) {
            try {
                this.stateStore.saveRewardingClickApp(app.getId(), PublisherStateStore.RewardingClickSource.COMMON);
            } catch (Exception e2) {
                Logger.debug(this.TAG, e2, "Failed to save rewarding click for {0}", app.getId());
            }
        }
        if (installed || Utils.isAppInstalled(getContext(), app.getId())) {
            try {
                Uri startUri = app.getStartUri();
                if (startUri == null) {
                    Logger.debug(this.TAG, "Prepared advertiser start with package and data: {0}", app.getCustomData());
                    Utils.openApp(getContext(), app.getId(), "customData=" + app.getCustomData());
                } else {
                    String url = startUri + "?customData=" + app.getCustomData();
                    Logger.debug(this.TAG, "Prepared advertiser start URL: {0}", url);
                    try {
                        Utils.openUrl(getContext(), url);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                fireGwOpenFromHtmlEvent(app.getId(), adUnitId);
                feedback.onFinish(false);
                return;
            } catch (ActivityNotFoundException e4) {
                Logger.debug(this.TAG, "Cannot open presumingly installed advertiser {0}", app.getId());
            }
        }
        final HandlerTaskFeedbackWrapper<Boolean> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.6
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(PublisherWorker.this.TAG, "Starting server app-offer {0}...", app.getId());
                try {
                    boolean changedToPendingInstall = PublisherWorker.this.startAppOffer(app, app.getId(), config, adUnitId);
                    Logger.debug(PublisherWorker.this.TAG, "Started app-offer: {0}, to pending install: {1}", app.getId(), Boolean.valueOf(changedToPendingInstall));
                    feedbackWrapper.onFinish(Boolean.valueOf(changedToPendingInstall));
                } catch (AppOfferStartException e5) {
                    PublisherWorker.this.trackingEventHelper.addPublisherClickUrlFail(app.getId(), app.getServingId(), app.getCampaignId(), e5.reason, e5.errorCode, e5.getMessage(), e5.clickUrl, adUnitId);
                    PublisherWorker.this.postSendEventsToBackEnd(true);
                    Logger.debug(PublisherWorker.this.TAG, e5, "Error starting app-offer {0}", app.getId());
                    feedbackWrapper.onError(e5);
                } catch (Exception e6) {
                    Logger.debug(PublisherWorker.this.TAG, e6, "Error starting app-offer {0}", app.getId());
                    feedbackWrapper.onError(e6);
                }
            }
        });
    }

    protected boolean startAppOffer(PublisherConfiguration.Advertiser advertiser, String appId, PublisherConfiguration config, String adUnitId) throws AppOfferStartException, IOException {
        return startAppOffer(advertiser, appId, null, config, adUnitId);
    }

    protected boolean startAppOffer(PublisherConfiguration.Advertiser advertiser, String appId, AppOfferWithResult appOfferWithResult, PublisherConfiguration config, String adUnitId) throws AppOfferStartException, IOException {
        String finalUrl;
        URL clickUrl = advertiser.getClickUrl();
        Publisher.AppOfferStartOrigin origin = Publisher.AppOfferStartOrigin.DEFAULT_BTN;
        Pair<Integer, Integer> position = null;
        Boolean videoOffered = null;
        GameWallConfiguration.LayoutType layoutType = null;
        GameWallConfiguration.UnitType unitType = null;
        String storeId = Utils.getStoreId(getContext());
        if (appOfferWithResult != null) {
            if (appOfferWithResult.getClickOrigin() != null) {
                origin = appOfferWithResult.getClickOrigin();
            }
            position = appOfferWithResult.getGameWallPosition();
            videoOffered = appOfferWithResult.isVideoOffered();
            layoutType = appOfferWithResult.getLayoutType();
            unitType = appOfferWithResult.getUnitType();
        }
        try {
            finalUrl = this.backendCommunication.resolveClickUrl(clickUrl, origin.getValue(), config.isAllowApkMarketUri(), videoOffered, position, layoutType, unitType, config.isClickResolveEnabled(), false, storeId, adUnitId);
        } catch (AppOfferStartException ex) {
            Logger.debug(this.TAG, ex, "Failed to resolve click url", new Object[0]);
            if (config.isClickResolveEnabled() && ex.errorCode > 0 && ex.errorCode < 400) {
                this.trackingEventHelper.addPublisherClickUrlFail(appId, advertiser.getServingId(), advertiser.getCampaignId(), ex.reason, ex.errorCode, ex.getMessage(), ex.clickUrl, adUnitId);
                finalUrl = this.backendCommunication.resolveClickUrl(clickUrl, origin.getValue(), config.isAllowApkMarketUri(), videoOffered, position, layoutType, unitType, false, true, storeId, adUnitId);
            } else {
                throw ex;
            }
        }
        if (this.stopAppOfferRunnable) {
            this.stopAppOfferRunnable = false;
            return false;
        }
        openResolvedUrl(finalUrl, appId, advertiser, adUnitId);
        boolean changed = this.pendingInstallAdvertiserIds.add(appId);
        if (changed) {
            this.stateStore.savePendingInstallAppIds(this.pendingInstallAdvertiserIds);
        }
        String query = null;
        boolean verifyUrl = false;
        try {
            verifyUrl = finalUrl.startsWith("market://") || "play.google.com".equals(new URL(finalUrl).getHost());
        } catch (Exception e) {
        }
        try {
            verifyUrl = finalUrl.startsWith("amzn://") || "www.amazon.com".equals(new URL(finalUrl).getHost());
        } catch (Exception e2) {
        }
        try {
            try {
                URI url = new URI(finalUrl);
                query = url.getQuery();
            } catch (Exception e3) {
                Logger.debug(this.TAG, e3, "Failed to parse final click url: {0}", finalUrl);
                verifyUrl = false;
            }
            if (verifyUrl && query != null && !query.endsWith(appId) && !query.contains(appId + Constants.RequestParameters.AMPERSAND) && !query.contains(appId)) {
                Logger.debug(this.TAG, "Missing package id in url {0} for {1}", finalUrl, appId);
                this.trackingEventHelper.addPublisherClickUrlFail(appId, advertiser.getServingId(), advertiser.getCampaignId(), "Missing package id in url", 500, "Error in final click url", finalUrl, adUnitId);
                postSendEventsToBackEnd(true);
                return changed;
            }
            return changed;
        } catch (Exception e4) {
            Logger.debug(this.TAG, e4, "Failed to verify final url {0}", finalUrl);
            return changed;
        }
    }

    private void openResolvedUrl(String finalUrl, String appId, PublisherConfiguration.Advertiser advertiser, String adUnitId) {
        try {
            Logger.debug(this.TAG, "Opening resolved url " + finalUrl, new Object[0]);
            Utils.openUrl(getContext(), finalUrl);
        } catch (Exception exception) {
            Logger.debug(this.TAG, exception, "Failed to open url " + finalUrl, new Object[0]);
            if (finalUrl.startsWith("market://")) {
                openResolvedUrl(GooglePlayServicesUtilLight.GOOGLE_PLAY_STORE_URI_STRING + finalUrl.substring("market://".length(), finalUrl.length()), appId, advertiser, adUnitId);
            } else {
                this.trackingEventHelper.addPublisherClickUrlFail(appId, advertiser.getServingId(), advertiser.getCampaignId(), exception.getLocalizedMessage(), 0, exception.getMessage(), finalUrl, adUnitId);
            }
        }
    }

    public void resolveAdClick(String adId, final PublisherConfiguration configuration, TaskFeedback<String> taskFeedback) {
        try {
            if (configuration.getDisabledAdvertisers().contains(adId)) {
                if (taskFeedback != null) {
                    taskFeedback.onCancel();
                }
            } else {
                final PublisherConfiguration.Advertiser advertiser = getAdvertiserConfiguration(adId, configuration);
                if (advertiser == null) {
                    if (taskFeedback != null) {
                        taskFeedback.onCancel();
                    }
                } else if (advertiser.getClickUrl() == null) {
                    if (taskFeedback != null) {
                        taskFeedback.onCancel();
                    }
                } else if (Utils.isAppInstalled(getContext(), adId)) {
                    if (taskFeedback != null) {
                        taskFeedback.onCancel();
                    }
                } else {
                    final HandlerTaskFeedbackWrapper<String> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(taskFeedback);
                    this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.7
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Publisher.AppOfferStartOrigin origin = Publisher.AppOfferStartOrigin.DEFAULT_BTN;
                                String storeId = Utils.getStoreId(PublisherWorker.this.getContext());
                                String finalUrl = PublisherWorker.this.backendCommunication.resolveClickUrl(advertiser.getClickUrl(), origin.getValue(), configuration.isAllowApkMarketUri(), null, null, null, null, configuration.isClickResolveEnabled(), false, storeId, DefaultPublisher.gwUnitId);
                                if (feedbackWrapper != null) {
                                    feedbackWrapper.onFinish(finalUrl);
                                }
                            } catch (Exception ex) {
                                Logger.debug(PublisherWorker.this.TAG, ex, "Failed to resolve click url", new Object[0]);
                                if (feedbackWrapper != null) {
                                    feedbackWrapper.onError(ex);
                                }
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            Logger.debug(this.TAG, e, "Error starting local app-offer {0}", adId);
            taskFeedback.onError(e);
        }
    }

    public void postClaimReward(Uri claimData, PublisherConfiguration config, TaskFeedback<Reward> feedback) {
        Logger.debug(this.TAG, "Claiming reward from URI {0}...", claimData);
        feedback.onStart();
        if (!config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_SYNC)) {
            Logger.debug(this.TAG, "Local sync claiming reward not enabled ...", new Object[0]);
            feedback.onCancel();
        }
        SharedPreferences prefs = getContext().getSharedPreferences(PREF_CLAIMED_REWARDS, 0);
        Map<String, ?> claimedMap = prefs.getAll();
        Map<String, Long> newClaimedMap = new HashMap<>();
        try {
            Reward reward = claimReward(claimData, config, false, claimedMap, newClaimedMap, AbstractConfiguration.RewardStrategy.LOCAL_SYNC);
            fireRewardClaimedEvent(reward, false);
            for (Map.Entry<String, Long> entry : newClaimedMap.entrySet()) {
                prefs.edit().putLong(entry.getKey(), entry.getValue().longValue()).commit();
            }
            Logger.debug(this.TAG, "Claimed reward: {0}", reward);
            feedback.onFinish(reward);
        } catch (ClaimRewardException e) {
            Logger.debug(this.TAG, e, "Error claiming reward", new Object[0]);
            fireRewardClaimedFailEvent(e);
            feedback.onError(e);
        } catch (JSONException e2) {
            Logger.debug(this.TAG, "Invalid claim data", new Object[0]);
            fireRewardClaimedFailEvent(new ClaimRewardException("Invalid claim data"));
            feedback.onCancel();
        } catch (Exception e3) {
            String errorMsg = "Unknown error for claim reward " + e3.getMessage();
            Logger.debug(this.TAG, e3, errorMsg, new Object[0]);
            fireRewardClaimedFailEvent(new ClaimRewardException(errorMsg));
            feedback.onError(e3);
        }
    }

    protected Reward claimReward(Uri claimData, PublisherConfiguration config, boolean allowEmpty, Map<String, ?> claimedMap, Map<String, Long> newClaimedMap, AbstractConfiguration.RewardStrategy rewardStrategy) throws JSONException, SignatureException, ClaimRewardException {
        List<AbstractConfiguration.RewardStrategy> strategies = new ArrayList<>();
        strategies.add(rewardStrategy);
        return claimReward(claimData, config, allowEmpty, claimedMap, newClaimedMap, strategies);
    }

    protected Reward claimReward(Uri claimData, PublisherConfiguration config, boolean allowEmpty, Map<String, ?> claimedMap, Map<String, Long> newClaimedMap, List<AbstractConfiguration.RewardStrategy> rewardStrategies) throws JSONException, SignatureException, ClaimRewardException {
        String dataS = claimData.getQueryParameter(ClaimData.URI_QUERY_FIELD);
        if (!Utils.hasText(dataS)) {
            if (allowEmpty) {
                return null;
            }
            throw new ClaimRewardException("No claim data", (Reward) null);
        }
        String dataD = Utils.decodeFromBase64(dataS);
        ClaimData data = parseClaimData(dataD);
        Logger.debug(this.TAG, "{0}", data);
        int points = data.getPoints();
        String appId = data.getAppId();
        boolean filterByMax = data.isFilterByMax();
        String signature = data.getSignature();
        if (claimedMap.containsKey(signature)) {
            throw new ClaimRewardException("Already claimed data", new Reward(points, appId, 0L));
        }
        if (newClaimedMap.containsKey(signature)) {
            Logger.debug(this.TAG, "Already claimed in this session", new Object[0]);
            return null;
        }
        boolean hidden = data.isHidden();
        Reward rewardClaimReward = claimReward(points, appId, config, rewardStrategies, 0L, hidden, filterByMax);
        newClaimedMap.put(data.getSignature(), new Long(data.getTimestamp()));
        return rewardClaimReward;
    }

    protected Reward claimReward(int points, String appId, PublisherConfiguration config, AbstractConfiguration.RewardStrategy rewardStrategy, long rewardingClickTs) throws ClaimRewardException {
        List<AbstractConfiguration.RewardStrategy> strategies = new ArrayList<>();
        strategies.add(rewardStrategy);
        return claimReward(points, appId, config, strategies, rewardingClickTs, false, false);
    }

    protected Reward claimReward(int points, String appId, PublisherConfiguration config, List<AbstractConfiguration.RewardStrategy> rewardStrategies, long rewardingClickTs, boolean hidden, boolean filterByMax) throws ClaimRewardException {
        if (points <= 0) {
            throw new ClaimRewardException("Invalid claim data", new Reward(points, appId, 0L));
        }
        if (config.getDisabledAdvertisers().contains(appId)) {
            throw new ClaimRewardException("Advertiser disabled", new Reward(points, appId, 0L));
        }
        if (hidden && "com.bee7.dummy.random".equals(appId)) {
            Logger.debug(this.TAG, "received reward from dummy app", new Object[0]);
        } else if (!Utils.isAppInstalled(getContext(), appId)) {
            throw new ClaimRewardNotInstalledException("Advertiser not installed", new Reward(points, appId, 0L));
        }
        PublisherConfiguration.Advertiser advertiser = null;
        for (PublisherConfiguration.Advertiser a : config.getInstalledAdvertisers()) {
            if (a.getId().equals(appId)) {
                advertiser = a;
                break;
            }
        }
        if (advertiser == null) {
            for (String key : config.getAdUnitsConfig().keySet()) {
                for (PublisherConfiguration.Advertiser a2 : config.getAdUnitsConfig().get(key).getOffers()) {
                    if (a2.getId().equals(appId)) {
                        if (a2.isPendingInstall()) {
                            advertiser = a2;
                            break;
                        }
                        if (this.pendingInstallAdvertiserIds != null && this.pendingInstallAdvertiserIds.contains(appId)) {
                            advertiser = a2;
                            break;
                        }
                        if (this.installedAdvertiserIds != null && this.installedAdvertiserIds.contains(appId)) {
                            advertiser = a2;
                            break;
                        }
                        break;
                    }
                }
            }
        }
        if (advertiser == null) {
            for (PublisherConfiguration.Advertiser a3 : config.getExpiredAdvertisers()) {
                if (a3.getId().equals(appId)) {
                    advertiser = a3;
                    break;
                }
            }
        }
        if (advertiser == null && !hidden) {
            Logger.debug(this.TAG, "Claiming advertiser not found", new Object[0]);
            throw new ClaimRewardException("Advertiser not configured", new Reward(points, appId, 0L));
        }
        if (advertiser == null && hidden) {
            Logger.debug(this.TAG, "Generated first reward for silent connect", new Object[0]);
            int maxPointsPerReward = config.getMaxPointsPerReward();
            if (!filterByMax && points > maxPointsPerReward) {
                Logger.debug(this.TAG, "Capping reward {0} to {1}", Integer.valueOf(points), Integer.valueOf(maxPointsPerReward));
                points = maxPointsPerReward;
            }
            int vcAmount = (int) (points * config.getExchangeRate());
            if (!filterByMax) {
                if (vcAmount < 1) {
                    vcAmount = 1;
                    points = (int) Math.ceil(1 / config.getExchangeRate());
                }
            } else {
                vcAmount = points;
                points = (int) Math.ceil(vcAmount / config.getExchangeRate());
                if (points < 1) {
                    points = 1;
                }
            }
            Reward r = new Reward(points, appId, 0L);
            r.setVirtualCurrencyAmount(vcAmount);
            r.setHidden(hidden);
            r.setFilterByMax(filterByMax);
            return r;
        }
        if (!advertiser.isAnyRewardStrategySupported(rewardStrategies)) {
            Logger.debug(this.TAG, "Claiming advertiser reward strategy mismatch.", new Object[0]);
            throw new ClaimRewardStrategyMismatchException("Advertiser reward strategy", new Reward(points, appId, advertiser.getCampaignId()));
        }
        boolean isCapped = false;
        if (rewardStrategies.contains(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK)) {
            points = calculateRewardingClickReward(advertiser, rewardingClickTs);
            if (points == 0) {
                Logger.debug("No rewarding click points returned for {0}", appId, new Object[0]);
                return null;
            }
        } else {
            int maxPointsPerReward2 = config.getMaxPointsPerReward();
            if (points > maxPointsPerReward2) {
                isCapped = true;
                Logger.debug(this.TAG, "Capping reward {0} to {1}", Integer.valueOf(points), Integer.valueOf(maxPointsPerReward2));
                points = maxPointsPerReward2;
            }
        }
        int vcAmount2 = (int) (points * config.getExchangeRate());
        if ((rewardStrategies.contains(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK) || rewardStrategies.contains(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK_SVC)) && vcAmount2 < 1) {
            vcAmount2 = 1;
            points = (int) Math.ceil(1 / config.getExchangeRate());
        }
        String name = advertiser == null ? null : advertiser.getName();
        Map<String, String> l10nNames = advertiser == null ? null : advertiser.getAssets().getL10nNames();
        String shortName = advertiser == null ? null : advertiser.getShortName();
        Map<String, String> l10nShortNames = advertiser == null ? null : advertiser.getAssets().getL10nShortNames();
        String description = advertiser == null ? null : advertiser.getDescription();
        Map<String, String> l10nDescriptions = advertiser == null ? null : advertiser.getAssets().getL10nDescriptions();
        Map<String, URL> sizeIconUrls = advertiser == null ? null : advertiser.getAssets().getSizeIconUrls();
        Reward reward = new Reward(points, vcAmount2, appId, name, l10nNames, shortName, l10nShortNames, description, l10nDescriptions, sizeIconUrls, isCapped, advertiser.getCampaignId());
        reward.setCachedIconUrl(AssetsManager.getInstance().getCachedBitmapUrl(getContext(), reward.getIconUrl(Reward.IconUrlSize.LARGE)));
        return reward;
    }

    private int calculateRewardingClickReward(PublisherConfiguration.Advertiser advertiser, long ts) {
        long currentTs = System.currentTimeMillis();
        int res = 0;
        if (ts > 0 && ts < currentTs && advertiser.getClickRewardMaxTime() > 0) {
            long diff = currentTs - ts;
            if (diff < advertiser.getClickRewardMinTime()) {
                return 0;
            }
            if (diff > advertiser.getClickRewardMaxTime()) {
                return advertiser.getClickRewardMaxValue();
            }
            float factor = (1.0f * (diff - ((long) advertiser.getClickRewardMinTime()))) / advertiser.getClickRewardMaxTime();
            res = (int) (((advertiser.getClickRewardMaxValue() - advertiser.getClickRewardMinValue()) * factor) + advertiser.getClickRewardMinValue());
            Logger.debug(this.TAG, "Returning {0} points for rewarding click for {1}", Integer.valueOf(res), advertiser.getId());
        }
        return res;
    }

    protected ClaimData parseClaimData(String dataS) throws JSONException, SignatureException {
        String appId = getContext().getPackageName();
        ClaimData data = new ClaimData(dataS, appId);
        return data;
    }

    public void postClaimAllRewards(Uri claimData, PublisherConfiguration config, boolean useRewardingSvcOnly, TaskFeedback<RewardCollection> feedback, PromoConfiguration promoConfiguration) {
        Reward reward;
        feedback.onStart();
        boolean resultsSent = false;
        SharedPreferences prefs = getContext().getSharedPreferences(PREF_CLAIMED_REWARDS, 0);
        Map<String, ?> claimedMap = prefs.getAll();
        Map<String, Long> newClaimedMap = new HashMap<>();
        ArrayList<Reward> rewardsByStrategy = new ArrayList<>(3);
        ArrayList<Reward> rewardsAll = new ArrayList<>(3);
        boolean dataClaimed = false;
        if (config.isExtCrossPromoEnabled() && promoConfiguration != null && claimData != null && config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_SYNC) && (reward = claimPromoReward(claimData, promoConfiguration, config.getExchangeRate(), claimedMap, newClaimedMap)) != null) {
            dataClaimed = true;
            rewardsByStrategy.clear();
            rewardsByStrategy.add(reward);
            rewardsAll.addAll(rewardsByStrategy);
            feedback.onResults(new RewardCollection(rewardsByStrategy));
            resultsSent = true;
            Logger.debug(this.TAG, "Claimed promo reward: {0}", reward);
        }
        Exception claimError = null;
        if (claimData != null && !dataClaimed && config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_SYNC)) {
            Logger.debug(this.TAG, "Claiming reward from URI {0}...", claimData);
            try {
                Reward reward2 = claimReward(claimData, config, true, claimedMap, newClaimedMap, AbstractConfiguration.RewardStrategy.LOCAL_SYNC);
                if (reward2 != null) {
                    fireRewardClaimedEvent(reward2, false);
                    rewardsByStrategy.clear();
                    rewardsByStrategy.add(reward2);
                    rewardsAll.addAll(rewardsByStrategy);
                    feedback.onResults(new RewardCollection(rewardsByStrategy));
                    resultsSent = true;
                    Logger.debug(this.TAG, "Claimed reward: {0}", reward2);
                }
            } catch (ClaimRewardException e) {
                Logger.debug(this.TAG, e, "Error claiming reward", new Object[0]);
                fireRewardClaimedFailEvent(e);
            } catch (JSONException e2) {
                Logger.debug(this.TAG, "Invalid claim data", new Object[0]);
                fireRewardClaimedFailEvent(new ClaimRewardException("Invalid claim data"));
                claimError = e2;
            } catch (Exception e3) {
                String errorMsg = "Unknown error for claim reward " + e3.getMessage();
                Logger.debug(this.TAG, e3, errorMsg, new Object[0]);
                fireRewardClaimedFailEvent(new ClaimRewardException(errorMsg));
                claimError = e3;
            }
        }
        if (claimError != null) {
            feedback.onError(claimError);
            return;
        }
        try {
            Collection<Reward> serviceRewards = parseClaimDataFromService(config, claimedMap, newClaimedMap);
            if (serviceRewards != null && !serviceRewards.isEmpty()) {
                rewardsByStrategy.clear();
                rewardsByStrategy.addAll(serviceRewards);
                rewardsAll.addAll(rewardsByStrategy);
                feedback.onResults(new RewardCollection(accumulateRewardsPerApp(rewardsByStrategy)));
                resultsSent = true;
            }
        } catch (ClaimRewardException e4) {
            claimError = e4;
        }
        if (claimError != null) {
            feedback.onError(claimError);
            return;
        }
        try {
            Collection<Reward> sharedRewards = parseClaimDataFromSharedStorage(config, claimedMap, newClaimedMap);
            if (sharedRewards != null && !sharedRewards.isEmpty()) {
                rewardsByStrategy.clear();
                rewardsByStrategy.addAll(sharedRewards);
                rewardsAll.addAll(rewardsByStrategy);
                feedback.onResults(new RewardCollection(accumulateRewardsPerApp(rewardsByStrategy)));
                resultsSent = true;
            }
        } catch (ClaimRewardException e5) {
            claimError = e5;
        }
        if (claimError != null) {
            feedback.onError(claimError);
            return;
        }
        try {
            Collection<Reward> rewardingClickRewards = prepareRewardingClickRewards(config, PublisherStateStore.RewardingClickSource.COMMON);
            if (rewardingClickRewards != null && !rewardingClickRewards.isEmpty()) {
                rewardsByStrategy.clear();
                rewardsByStrategy.addAll(rewardingClickRewards);
                rewardsAll.addAll(rewardsByStrategy);
                feedback.onResults(new RewardCollection(accumulateRewardsPerApp(rewardsByStrategy)));
                resultsSent = true;
            }
        } catch (ClaimRewardException e6) {
            claimError = e6;
        }
        if (claimError != null) {
            feedback.onError(claimError);
            return;
        }
        if (!newClaimedMap.isEmpty()) {
            for (Map.Entry<String, Long> entry : newClaimedMap.entrySet()) {
                prefs.edit().putLong(entry.getKey(), entry.getValue().longValue()).commit();
            }
        }
        if (!resultsSent) {
            feedback.onResults(new RewardCollection(new ArrayList()));
        }
        postDelayedClaimAllRewards(config, prefs, claimedMap, newClaimedMap, rewardsAll, useRewardingSvcOnly, feedback, true);
    }

    protected Collection<Reward> parseClaimDataFromSharedStorage(PublisherConfiguration config, Map<String, ?> claimedMap, Map<String, Long> newClaimedMap) throws ClaimRewardException {
        if (!config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_ASYNC) || !config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_SYNC)) {
            return null;
        }
        ArrayList<Reward> rewards = new ArrayList<>(3);
        SharedPreferences prefs = getContext().getSharedPreferences(RewardReceiver.PREF_PENDING_REWARDS, 0);
        Map<String, ?> map = prefs.getAll();
        Set<String> signsToRemove = new HashSet<>();
        Logger.debug(this.TAG, "Parsing shared storage for pending rewards: {0}", map);
        if (map != null && map.size() > 0) {
            for (String dataUri : map.keySet()) {
                signsToRemove.add(dataUri);
                Uri uri = Uri.parse(dataUri);
                try {
                    List<AbstractConfiguration.RewardStrategy> strategies = new ArrayList<>();
                    strategies.add(AbstractConfiguration.RewardStrategy.LOCAL_ASYNC);
                    strategies.add(AbstractConfiguration.RewardStrategy.LOCAL_SYNC);
                    Reward reward = claimReward(uri, config, true, claimedMap, newClaimedMap, strategies);
                    if (reward != null) {
                        fireRewardClaimedEvent(reward, false);
                        rewards.add(reward);
                        Logger.debug(this.TAG, "Claimed reward: {0}", reward);
                    } else {
                        Logger.debug(this.TAG, "Already claimed", new Object[0]);
                    }
                } catch (ClaimRewardStrategyMismatchException e) {
                    Logger.debug(this.TAG, "Reverted from this list because it will be claimed for reward svc", new Object[0]);
                    signsToRemove.remove(dataUri);
                } catch (ClaimRewardException e2) {
                    Logger.debug(this.TAG, "Canceled claiming reward - claim error", new Object[0]);
                    fireRewardClaimedFailEvent(e2);
                } catch (JSONException e3) {
                    Logger.debug(this.TAG, "Invalid claim data", new Object[0]);
                    fireRewardClaimedFailEvent(new ClaimRewardException("Invalid claim data"));
                } catch (Exception e4) {
                    String errorMsg = "Unknown error for claim reward " + e4.getMessage();
                    Logger.debug(this.TAG, e4, errorMsg, new Object[0]);
                    fireRewardClaimedFailEvent(new ClaimRewardException(errorMsg));
                }
            }
            SharedPreferences.Editor editor = prefs.edit();
            for (String key : signsToRemove) {
                editor.remove(key);
            }
            editor.commit();
            if (0 != 0) {
                throw null;
            }
            return rewards;
        }
        return rewards;
    }

    protected Collection<Reward> getServerRewards(PublisherConfiguration config) throws ClaimRewardException {
        if (!config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.SERVER_ASYNC)) {
            return null;
        }
        try {
            String storeId = Utils.getStoreId(getContext());
            Map<String, Integer> rewards = this.backendCommunication.fetchServerRewards(false, storeId);
            if (rewards != null && !rewards.isEmpty()) {
                Collection<Reward> resultRewards = new ArrayList<>();
                for (Map.Entry<String, Integer> entry : rewards.entrySet()) {
                    try {
                        Reward reward = claimReward(entry.getValue().intValue(), entry.getKey(), config, AbstractConfiguration.RewardStrategy.SERVER_ASYNC, 0L);
                        fireRewardClaimedEvent(reward, false);
                        resultRewards.add(reward);
                    } catch (ClaimRewardException e) {
                        Logger.debug(this.TAG, e, "Failed to claim server reward", new Object[0]);
                        fireRewardClaimedFailEvent(e);
                    }
                }
                return resultRewards;
            }
        } catch (Exception e2) {
            Logger.debug(this.TAG, "Failed to fetch server rewards: {0}", e2.getMessage());
        }
        return null;
    }

    protected Collection<Reward> prepareRewardingClickRewards(PublisherConfiguration config, PublisherStateStore.RewardingClickSource source) throws ClaimRewardException {
        if (!config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK)) {
            return null;
        }
        try {
            Map<String, String> apps = this.stateStore.loadRewardingClickApps(source);
            if (apps != null && !apps.isEmpty()) {
                Collection<Reward> resultRewards = new ArrayList<>();
                for (Map.Entry<String, String> entry : apps.entrySet()) {
                    long ts = Long.parseLong(entry.getValue());
                    try {
                        Reward reward = claimReward(1, entry.getKey(), config, AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK, ts);
                        if (reward != null) {
                            if (source == PublisherStateStore.RewardingClickSource.SVC) {
                                fireRewardClaimedEvent(reward, true);
                            } else {
                                fireRewardClaimedEvent(reward, false);
                            }
                            resultRewards.add(reward);
                        }
                    } catch (ClaimRewardNotInstalledException e) {
                        Logger.debug(this.TAG, "Failed to claim click reward because advertiser is not installed.", new Object[0]);
                    } catch (ClaimRewardException e2) {
                        Logger.debug(this.TAG, "Failed to claim click reward: " + e2.toString(), new Object[0]);
                        fireRewardClaimedFailEvent(e2);
                    }
                }
                this.stateStore.removeRewardingClickApps(apps.keySet(), source);
                return resultRewards;
            }
        } catch (Exception e3) {
            Logger.debug(this.TAG, "Failed to prepare rewarding click rewards: {0}", e3.getMessage());
        }
        return null;
    }

    protected Collection<Reward> parseClaimDataFromService(PublisherConfiguration config, Map<String, ?> claimedMap, Map<String, Long> newClaimedMap) throws ClaimRewardException {
        if (!config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK_SVC)) {
            return null;
        }
        ArrayList<Reward> rewards = new ArrayList<>(3);
        SharedPreferences prefs = getContext().getSharedPreferences(RewardReceiver.PREF_PENDING_REWARDS, 0);
        Map<String, ?> map = prefs.getAll();
        Set<String> signsToRemove = new HashSet<>();
        Set<String> appsToRemove = new HashSet<>();
        Logger.debug(this.TAG, "Parsing shared storage for pending rewards: {0}", map);
        if (map != null && map.size() > 0) {
            for (String dataUri : map.keySet()) {
                Uri uri = Uri.parse(dataUri);
                signsToRemove.add(dataUri);
                try {
                    Reward reward = claimReward(uri, config, true, claimedMap, newClaimedMap, AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK_SVC);
                    if (reward != null) {
                        fireRewardClaimedEvent(reward, false);
                        rewards.add(reward);
                        Logger.debug(this.TAG, "Claimed reward: {0}", reward);
                        appsToRemove.add(reward.getAppId());
                    } else {
                        Logger.debug(this.TAG, "Already claimed", new Object[0]);
                    }
                } catch (ClaimRewardNotInstalledException e) {
                    Logger.debug(this.TAG, "Canceled claiming reward - app not installed", new Object[0]);
                    fireRewardClaimedFailEvent(e);
                } catch (ClaimRewardStrategyMismatchException e2) {
                    Logger.debug(this.TAG, "Reverted from this list because it will be claimed for local_async", new Object[0]);
                    signsToRemove.remove(dataUri);
                } catch (ClaimRewardException e3) {
                    Logger.debug(this.TAG, "Canceled claiming reward - claim error", new Object[0]);
                    fireRewardClaimedFailEvent(e3);
                } catch (JSONException e4) {
                    Logger.debug(this.TAG, "Invalid claim data", new Object[0]);
                    fireRewardClaimedFailEvent(new ClaimRewardException("Invalid claim data"));
                } catch (Exception e5) {
                    String errorMsg = "Unknown error for claim reward " + e5.getMessage();
                    Logger.debug(this.TAG, e5, errorMsg, new Object[0]);
                    fireRewardClaimedFailEvent(new ClaimRewardException(errorMsg));
                }
            }
            SharedPreferences.Editor editor = prefs.edit();
            for (String key : signsToRemove) {
                editor.remove(key);
            }
            editor.commit();
            this.stateStore.removeRewardingClickApps(appsToRemove, PublisherStateStore.RewardingClickSource.SVC);
            if (0 != 0) {
                throw null;
            }
        }
        if (rewards == null || rewards.isEmpty()) {
            return rewards;
        }
        ArrayList<Reward> resRewards = new ArrayList<>(3);
        Reward filtered = null;
        for (Reward r : rewards) {
            if (r.isFilterByMax()) {
                if (filtered != null) {
                    if (filtered.getBee7Points() < r.getBee7Points()) {
                        filtered = r;
                    }
                } else {
                    filtered = r;
                }
            } else {
                resRewards.add(r);
            }
        }
        if (filtered != null) {
            resRewards.add(filtered);
            return resRewards;
        }
        return resRewards;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Collection<Reward> accumulateRewardsPerApp(Collection<Reward> rewards) {
        HashMap<String, Reward> rewardMap = new HashMap<>(5);
        String hiddenRewardAppId = null;
        for (Reward reward : rewards) {
            if (reward.isHidden()) {
                if (Utils.hasText(hiddenRewardAppId)) {
                    Reward oldReward = rewardMap.get(hiddenRewardAppId);
                    oldReward.addRewardAmount(reward.getBee7Points(), reward.getVirtualCurrencyAmount());
                } else {
                    hiddenRewardAppId = reward.getAppId();
                    rewardMap.put(reward.getAppId(), reward);
                }
            } else if (rewardMap.containsKey(reward.getAppId())) {
                Reward oldReward2 = rewardMap.get(reward.getAppId());
                oldReward2.addRewardAmount(reward.getBee7Points(), reward.getVirtualCurrencyAmount());
            } else {
                rewardMap.put(reward.getAppId(), reward);
            }
        }
        return rewardMap.values();
    }

    public void postClearDeviceState(final String bee7VendorKey, final String bee7VendorId, TaskFeedback<String> feedback) {
        final HandlerTaskFeedbackWrapper<String> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        feedback.onStart();
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String storeId = Utils.getStoreId(PublisherWorker.this.getContext());
                    PublisherWorker.this.backendCommunication.clearDeviceState(bee7VendorKey, bee7VendorId, false, storeId);
                    feedbackWrapper.onFinish("");
                } catch (IOException e) {
                    feedbackWrapper.onError(e);
                }
            }
        });
    }

    public void postDelayedClaimAllRewards(final PublisherConfiguration config, final SharedPreferences prefs, final Map<String, ?> claimedMap, final Map<String, Long> newClaimedMap, final ArrayList<Reward> rewardsAll, final boolean useRewardingSvcOnly, final TaskFeedback<RewardCollection> feedback, final boolean delayNext) {
        long delay = 100;
        if (config.isRewardStrategySupported(AbstractConfiguration.RewardStrategy.LOCAL_REWARDING_CLICK_SVC)) {
            delay = (config.getRewardingSvcTimeout() + 1) * 1000;
            Logger.debug(this.TAG, "Delayed claim all rewards: " + delay, new Object[0]);
        }
        final ArrayList<Reward> rewardsByStrategy = new ArrayList<>(3);
        final HandlerTaskFeedbackWrapper<RewardCollection> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback, new Handler(Looper.getMainLooper()));
        this.executor.postDelayed(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.9
            @Override // java.lang.Runnable
            public void run() {
                Exception claimError = null;
                try {
                    Collection<Reward> serviceRewards = PublisherWorker.this.parseClaimDataFromService(config, claimedMap, newClaimedMap);
                    if (serviceRewards != null && !serviceRewards.isEmpty()) {
                        rewardsByStrategy.clear();
                        rewardsByStrategy.addAll(serviceRewards);
                        rewardsAll.addAll(rewardsByStrategy);
                        feedbackWrapper.onResults(new RewardCollection(PublisherWorker.this.accumulateRewardsPerApp(rewardsByStrategy)));
                    }
                } catch (ClaimRewardException e) {
                    claimError = e;
                }
                if (claimError != null) {
                    feedbackWrapper.onError(claimError);
                    return;
                }
                if (useRewardingSvcOnly) {
                    Logger.debug(PublisherWorker.this.TAG, "No fallback for rewarding svc claim", new Object[0]);
                    try {
                        Map<String, String> apps = PublisherWorker.this.stateStore.loadRewardingClickApps(PublisherStateStore.RewardingClickSource.SVC);
                        PublisherWorker.this.stateStore.removeRewardingClickApps(apps.keySet(), PublisherStateStore.RewardingClickSource.SVC);
                    } catch (Exception ex) {
                        Logger.debug(PublisherWorker.this.TAG, ex, "Failed to clean up rewarding click svc apps", new Object[0]);
                    }
                } else {
                    Logger.debug(PublisherWorker.this.TAG, "Fallback for rewarding svc claim", new Object[0]);
                    try {
                        Collection<Reward> rewardingClickRewards = PublisherWorker.this.prepareRewardingClickRewards(config, PublisherStateStore.RewardingClickSource.SVC);
                        if (rewardingClickRewards != null && !rewardingClickRewards.isEmpty()) {
                            rewardsByStrategy.clear();
                            rewardsByStrategy.addAll(rewardingClickRewards);
                            rewardsAll.addAll(rewardsByStrategy);
                            feedbackWrapper.onResults(new RewardCollection(PublisherWorker.this.accumulateRewardsPerApp(rewardsByStrategy)));
                        }
                    } catch (ClaimRewardException e2) {
                        claimError = e2;
                    }
                    if (claimError != null) {
                        feedbackWrapper.onError(claimError);
                        return;
                    }
                }
                try {
                    Collection<Reward> serverRewards = PublisherWorker.this.getServerRewards(config);
                    if (serverRewards != null && !serverRewards.isEmpty()) {
                        rewardsByStrategy.clear();
                        rewardsByStrategy.addAll(serverRewards);
                        rewardsAll.addAll(rewardsByStrategy);
                        feedbackWrapper.onResults(new RewardCollection(rewardsByStrategy));
                    }
                } catch (ClaimRewardException e3) {
                    claimError = e3;
                }
                if (claimError != null) {
                    feedbackWrapper.onError(claimError);
                    return;
                }
                if (!newClaimedMap.isEmpty()) {
                    for (Map.Entry<String, Long> entry : newClaimedMap.entrySet()) {
                        prefs.edit().putLong(entry.getKey(), entry.getValue().longValue()).commit();
                    }
                }
                long timestamp = System.currentTimeMillis();
                long timestamp2 = timestamp - ((long) ((config.getRefreshIntervalSeconds() * 1000) * 10));
                if (!claimedMap.isEmpty()) {
                    for (Map.Entry<String, ?> entry2 : claimedMap.entrySet()) {
                        Long ts = (Long) entry2.getValue();
                        if (timestamp2 > ts.longValue()) {
                            prefs.edit().remove(entry2.getKey()).commit();
                        }
                    }
                }
                if (rewardsAll == null || rewardsAll.isEmpty()) {
                    feedbackWrapper.onCancel();
                } else if (delayNext) {
                    PublisherWorker.this.postDelayedClaimAllRewards(config, prefs, claimedMap, newClaimedMap, rewardsAll, useRewardingSvcOnly, feedback, false);
                } else {
                    RewardCollection accumulatedRewards = new RewardCollection(PublisherWorker.this.accumulateRewardsPerApp(rewardsAll));
                    feedbackWrapper.onFinish(accumulatedRewards);
                }
            }
        }, delay);
    }

    public void postQueryAdvertisers(final PublisherConfiguration config) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.10
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(PublisherWorker.this.TAG, "Query advertisers ...", new Object[0]);
                if (config == null || !config.isEnabled()) {
                    Logger.debug(PublisherWorker.this.TAG, "Query advertisers aborted", new Object[0]);
                    return;
                }
                if (config.getAdvertisersQuery() == null || !config.getAdvertisersQuery().isEnabled() || config.getAdvertisersQuery().getAdvertisers() == null || config.getAdvertisersQuery().getAdvertisers().isEmpty()) {
                    Logger.debug(PublisherWorker.this.TAG, "Query advertisers aborted, no entries", new Object[0]);
                    return;
                }
                HashMap<String, Map<PublisherConfiguration.AdvertisersQuery.QueryAdvertiserFields, String>> results = new HashMap<>();
                try {
                    List<String> apps = config.getAdvertisersQuery().getAdvertisers();
                    List<PublisherConfiguration.AdvertisersQuery.QueryAdvertiserFields> fields = config.getAdvertisersQuery().getDetails();
                    for (String appId : apps) {
                        for (PublisherConfiguration.AdvertisersQuery.QueryAdvertiserFields field : fields) {
                            switch (AnonymousClass44.$SwitchMap$com$bee7$sdk$publisher$PublisherConfiguration$AdvertisersQuery$QueryAdvertiserFields[field.ordinal()]) {
                                case 1:
                                    if (Utils.isAppInstalled(PublisherWorker.this.getContext(), appId)) {
                                        Logger.debug(PublisherWorker.this.TAG, "Found installed advertiser " + appId, new Object[0]);
                                        if (results.containsKey(appId)) {
                                            results.get(appId).put(field, TapjoyConstants.TJC_INSTALLED);
                                        } else {
                                            Map<PublisherConfiguration.AdvertisersQuery.QueryAdvertiserFields, String> fieldMap = new HashMap<>();
                                            fieldMap.put(field, TapjoyConstants.TJC_INSTALLED);
                                            results.put(appId, fieldMap);
                                        }
                                    }
                                    break;
                            }
                        }
                    }
                    String storeId = Utils.getStoreId(PublisherWorker.this.getContext());
                    PublisherWorker.this.backendCommunication.sendQueriedAdvertisers(results, config.getConfigurationTimestamp(), false, storeId);
                    Logger.debug(PublisherWorker.this.TAG, "Query advertisers done", new Object[0]);
                } catch (Exception e) {
                    Logger.debug(PublisherWorker.this.TAG, e, "Error querying advertisers", new Object[0]);
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.bee7.sdk.publisher.PublisherWorker$44, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass44 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$publisher$PublisherConfiguration$AdvertisersQuery$QueryAdvertiserFields = null;

        static {
            com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/PublisherWorker$44;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/PublisherWorker$44;-><clinit>()V");
                safedk_PublisherWorker$44_clinit_98fcf7a30ebaad49c392495cbf20a0dd();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/PublisherWorker$44;-><clinit>()V");
            }
        }

        static void safedk_PublisherWorker$44_clinit_98fcf7a30ebaad49c392495cbf20a0dd() {
            $SwitchMap$com$bee7$sdk$publisher$PublisherConfiguration$AdvertisersQuery$QueryAdvertiserFields = new int[PublisherConfiguration.AdvertisersQuery.QueryAdvertiserFields.values().length];
            try {
                $SwitchMap$com$bee7$sdk$publisher$PublisherConfiguration$AdvertisersQuery$QueryAdvertiserFields[PublisherConfiguration.AdvertisersQuery.QueryAdvertiserFields.STATE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    public void postAppMetrics(final PublisherConfiguration config) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.11
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(PublisherWorker.this.TAG, "postAppMetrics", new Object[0]);
                if (config == null || !config.isEnabled()) {
                    Logger.debug(PublisherWorker.this.TAG, "postAppMetrics: publisher not enabled", new Object[0]);
                    return;
                }
                PublisherConfiguration.AppMetricsConfig cfg = config.getAppMetricsConfig();
                if (cfg == null || !cfg.getMonitorState().equals(PublisherConfiguration.AppMetricsConfig.MonitorState.CONTEXT_ENABLED)) {
                    Logger.debug(PublisherWorker.this.TAG, "postAppMetrics: disabled", new Object[0]);
                    return;
                }
                try {
                    PublisherWorker.this.appMetricsHelper.setConfig(cfg);
                    PublisherWorker.this.appMetricsHelper.checkAppList(PublisherWorker.this.backendCommunication);
                    long lastSentTS = PublisherWorker.this.getContext().getSharedPreferences(PublisherWorker.PREF_SESSION_TRACKING_CONF, 0).contains("lastSentTS") ? PublisherWorker.this.getContext().getSharedPreferences(PublisherWorker.PREF_SESSION_TRACKING_CONF, 0).getLong("lastSentTS", 0L) : 0L;
                    Map<String, AppMetricsHelper.Result> data = PublisherWorker.this.appMetricsHelper.prepareContextData(lastSentTS);
                    if (data != null && !data.isEmpty()) {
                        PublisherWorker.this.backendCommunication.sendAppMetricsResults(data, false, Utils.getStoreId(PublisherWorker.this.getContext()));
                        PublisherWorker.this.getContext().getSharedPreferences(PublisherWorker.PREF_SESSION_TRACKING_CONF, 0).edit().putLong("lastSentTS", System.currentTimeMillis()).commit();
                    }
                } catch (Exception ex) {
                    Logger.debug(PublisherWorker.this.TAG, ex, "Failed to process postAppMetrics", new Object[0]);
                }
            }
        });
    }

    public void postTrackConversions() {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.12
            @Override // java.lang.Runnable
            public void run() {
                if (!PublisherWorker.this.pendingInstallAdvertiserIds.isEmpty()) {
                    Set<String> installed = new HashSet<>();
                    Set<String> tracked = new HashSet<>();
                    Map<String, ?> trackedM = PublisherWorker.this.getContext().getSharedPreferences("bee7TrackingServiceConf", 0).getAll();
                    if (trackedM != null && !trackedM.isEmpty()) {
                        tracked = trackedM.keySet();
                    }
                    for (String appId : PublisherWorker.this.pendingInstallAdvertiserIds) {
                        if (Utils.isAppInstalled(PublisherWorker.this.getContext(), appId) && !tracked.contains(appId)) {
                            installed.add(appId);
                        }
                    }
                    if (!installed.isEmpty()) {
                        try {
                            PublisherWorker.this.backendCommunication.sendConversionsInfo(installed, "", false, Utils.getStoreId(PublisherWorker.this.getContext()));
                            for (String appId2 : installed) {
                                PublisherWorker.this.getContext().getSharedPreferences("bee7TrackingServiceConf", 0).edit().putBoolean(appId2, true).commit();
                                Logger.debug(PublisherWorker.this.TAG, "Tracked conversion for: " + appId2, new Object[0]);
                            }
                        } catch (Exception e) {
                            Logger.debug(PublisherWorker.this.TAG, e, "Failed to send tracked conversions", new Object[0]);
                        }
                    }
                }
            }
        });
    }

    public void postAppOffersImpression(final List<AppOfferWithResult> offers, final String adUnitId, final PublisherConfiguration config, String promoImpsUrl) {
        if (offers != null && offers.size() > 0) {
            this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.13
                @Override // java.lang.Runnable
                public void run() {
                    String videoButtonImpression;
                    List<AppOfferWithResult> promos = new ArrayList<>(0);
                    Map<String, List<AppOfferWithResult>> promosByImpsUrl = new HashMap<>(1);
                    for (AppOfferWithResult offerWithResult : offers) {
                        if (offerWithResult != null && offerWithResult.getAppOffer() != null) {
                            if (offerWithResult.getAppOffer() instanceof PromoAppOffer) {
                                if (DefaultPublisher.gwUnitId.equals(adUnitId)) {
                                    String impsUrl = ((PromoAppOffer) offerWithResult.getAppOffer()).getImpressionsUrl();
                                    if (Utils.hasText(impsUrl)) {
                                        if (promosByImpsUrl.containsKey(impsUrl)) {
                                            List<AppOfferWithResult> tmpPromos = promosByImpsUrl.get(impsUrl);
                                            tmpPromos.add(offerWithResult);
                                        } else {
                                            List<AppOfferWithResult> tmpPromos2 = new ArrayList<>(1);
                                            tmpPromos2.add(offerWithResult);
                                            promosByImpsUrl.put(impsUrl, tmpPromos2);
                                        }
                                    } else {
                                        promos.add(offerWithResult);
                                    }
                                }
                            } else {
                                String appId = offerWithResult.getAppOffer().getId();
                                int positionX = ((Integer) offerWithResult.getGameWallPosition().first).intValue();
                                int positionY = ((Integer) offerWithResult.getGameWallPosition().second).intValue();
                                if (offerWithResult.isVideoOffered().booleanValue()) {
                                    videoButtonImpression = "video";
                                } else {
                                    videoButtonImpression = "";
                                }
                                long res = System.currentTimeMillis() - config.getConfigurationTimestamp();
                                if (offerWithResult.getAppOffer() instanceof AppOfferImpl) {
                                    PublisherConfiguration.Advertiser advertiser = ((AppOfferImpl) offerWithResult.getAppOffer()).getConfiguration();
                                    if (advertiser == null) {
                                        advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                                    }
                                    if (advertiser == null) {
                                        Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                                    } else {
                                        PublisherWorker.this.fireImpressionEvent(appId, positionX, positionY, res, advertiser.getServingId(), advertiser.getCampaignId(), videoButtonImpression, offerWithResult.getLayoutType().ordinal(), offerWithResult.getUnitType().ordinal(), offerWithResult.getAppOffer().getScore(), offerWithResult.getAppOffer().getAdjScore(), offerWithResult.getAppOffer().getImpCnt(), offerWithResult.getAppOffer().getImpProb(), adUnitId);
                                    }
                                }
                            }
                        }
                    }
                    if (promosByImpsUrl.size() > 0 && Utils.isOnline(PublisherWorker.this.getContext())) {
                        for (String impsUrl2 : promosByImpsUrl.keySet()) {
                            List<AppOfferWithResult> tmpPromos3 = promosByImpsUrl.get(impsUrl2);
                            try {
                                JSONArray payload = new JSONArray();
                                for (AppOfferWithResult offerWithResult2 : tmpPromos3) {
                                    JSONObject params = new JSONObject();
                                    if (Utils.hasText(((PromoAppOffer) offerWithResult2.getAppOffer()).getSignature())) {
                                        params.put("s", ((PromoAppOffer) offerWithResult2.getAppOffer()).getSignature());
                                    }
                                    params.put("id", offerWithResult2.getAppOffer().getCampaignId());
                                    params.put("lo", offerWithResult2.getLayoutType().ordinal());
                                    params.put("lu", offerWithResult2.getUnitType().ordinal());
                                    params.put("lx", offerWithResult2.getGameWallPosition().first);
                                    params.put("ly", offerWithResult2.getGameWallPosition().second);
                                    payload.put(params);
                                }
                                PublisherWorker.this.backendCommunication.sendPromoImpressions(impsUrl2, payload);
                            } catch (JSONException e) {
                                Logger.debug(PublisherWorker.this.TAG, e, "Failed to prepare impression params", new Object[0]);
                            }
                        }
                    }
                    if (promos.size() > 0 && Utils.isOnline(PublisherWorker.this.getContext())) {
                        for (AppOfferWithResult offerWithResult3 : promos) {
                            String impUrl = ((PromoAppOffer) offerWithResult3.getAppOffer()).getImpressionUrl();
                            if (Utils.hasText(impUrl)) {
                                StringBuilder url = new StringBuilder(impUrl);
                                url.append("&lo=").append(offerWithResult3.getLayoutType().ordinal());
                                url.append("&lu=").append(offerWithResult3.getUnitType().ordinal());
                                url.append("&lx=").append(offerWithResult3.getGameWallPosition().first);
                                url.append("&ly=").append(offerWithResult3.getGameWallPosition().second);
                                PublisherWorker.this.backendCommunication.sendPromoImpressions(url.toString(), null);
                            }
                        }
                    }
                }
            });
        } else {
            Logger.debug(this.TAG, "Impressions data not provided", new Object[0]);
        }
    }

    public void postVideoWatchedEvent(final String appId, final int watchedProgress, final long rewardGiven, final PublisherConfiguration config, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.14
            @Override // java.lang.Runnable
            public void run() {
                PublisherConfiguration.Advertiser advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                if (advertiser == null) {
                    Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                } else {
                    PublisherWorker.this.fireVideoWatchedEvent(appId, watchedProgress, rewardGiven, advertiser.getServingId(), advertiser.getCampaignId(), adUnitId);
                }
            }
        });
    }

    public PublisherConfiguration.Advertiser getAdvertiserConfiguration(String appId, PublisherConfiguration config) {
        PublisherConfiguration.Advertiser advertiser = null;
        for (String key : config.getAdUnitsConfig().keySet()) {
            for (PublisherConfiguration.Advertiser a : config.getAdUnitsConfig().get(key).getOffers()) {
                if (appId.equals(a.getId())) {
                    advertiser = a;
                    break;
                }
            }
        }
        if (advertiser == null) {
            for (PublisherConfiguration.Advertiser a2 : config.getInstalledAdvertisers()) {
                if (appId.equals(a2.getId())) {
                    return a2;
                }
            }
            return advertiser;
        }
        return advertiser;
    }

    public void fireVideoWatchedEvent(final String appId, final int watchedProgress, final long rewardGiven, final String servingId, final long campaignId, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.15
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addVideoWatchedEvent(appId, watchedProgress, rewardGiven, adUnitId, servingId, campaignId);
            }
        });
    }

    public void fireVideoStartEvent(final String appId, final PublisherConfiguration config, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.16
            @Override // java.lang.Runnable
            public void run() {
                PublisherConfiguration.Advertiser advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                if (advertiser == null) {
                    Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                } else {
                    PublisherWorker.this.trackingEventHelper.addVideoStartEvent(appId, adUnitId, advertiser.getServingId(), advertiser.getCampaignId());
                }
            }
        });
    }

    public void fireRewardClaimedEvent(final Reward reward, final boolean isFallback) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.17
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherRewardClaimed(reward, isFallback);
            }
        });
    }

    public void fireRewardClaimedFailEvent(final ClaimRewardException ex) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.18
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherRewardClaimedFail(ex.getReward(), ex.getMessage());
            }
        });
    }

    public void fireRewardingServiceFailEvent(final String errorMsg) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.19
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherServiceFail(errorMsg);
            }
        });
    }

    public void fireRewardingServiceCreateFailEvent(final String errorMsg) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.20
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherServiceCreateFail(errorMsg);
            }
        });
    }

    public void fireImpressionEvent(final String advertiserId, final long position, final long res, final String servingId, final long campaignId, final String videoButtonImpression) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.21
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherImpression(advertiserId, position, res, servingId, campaignId, videoButtonImpression);
            }
        });
    }

    public void fireImpressionEvent(final String advertiserId, final int positionX, final int positionY, final long res, final String servingId, final long campaignId, final String videoButtonImpression, final int lo, final int lu, final double score, final double adjScore, final int impCnt, final double impProb, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.22
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject dataDetailsJ = new JSONObject();
                    JSONObject probJ = new JSONObject();
                    probJ.put("impression", impProb);
                    JSONArray probsJ = new JSONArray();
                    probsJ.put(probJ);
                    dataDetailsJ.put("probabilities", probsJ);
                    JSONObject cntJ = new JSONObject();
                    cntJ.put("impression", impCnt);
                    JSONArray cntsJ = new JSONArray();
                    cntsJ.put(cntJ);
                    dataDetailsJ.put("counts", cntsJ);
                    jSONObject.put(advertiserId, dataDetailsJ);
                    String data = jSONObject.toString();
                    PublisherWorker.this.trackingEventHelper.addPublisherImpression(advertiserId, positionX, positionY, res, servingId, campaignId, videoButtonImpression, lo, lu, score, adjScore, data, adUnitId);
                } catch (Exception e) {
                    Logger.debug(PublisherWorker.this.TAG, e, "Failed to add publisher impression", new Object[0]);
                }
            }
        });
    }

    public void fireGwButtonImpressionEvent(final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.23
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherGWButtonImpression(adUnitId);
            }
        });
    }

    public void fireGwImpressionEvent(final String data, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.24
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherGWImpression(data, adUnitId);
            }
        });
    }

    public void fireGwCloseImpressionEvent(final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.25
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherGWCloseImpression(adUnitId);
            }
        });
    }

    public void fireAppImpressionEvent() {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.26
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherAppImpression();
            }
        });
    }

    public void fireGwOpenEvent(final String appId, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.27
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherGWOpen(appId, adUnitId);
            }
        });
    }

    public void fireGwOpenFromHtmlEvent(final String appId, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.28
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherGWOpenFromHtml(appId, adUnitId);
            }
        });
    }

    public void fireAppSessionEvent(final long startTime, final long endTime, final int sessionDurationSec) {
        if (startTime == 0) {
            Logger.debug(this.TAG, "Failed to fire app session event because start was not marked.", new Object[0]);
        } else {
            this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.29
                @Override // java.lang.Runnable
                public void run() {
                    PublisherWorker.this.trackingEventHelper.addPublisherAppSession(startTime, endTime, sessionDurationSec);
                }
            });
        }
    }

    public void fireAdvertiserAppSessionEvent(final String appId, final long startTime, final long endTime) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.30
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherAdvertiserAppSession(appId, startTime, endTime);
            }
        });
    }

    @Override // com.bee7.sdk.common.AbstractWorker
    protected void reportGMSFailure(int errorCode) {
        long lastTs = getContext().getSharedPreferences(PREF_GMS_EVENT, 0).getLong("LAST_EVENT_TS", 0L);
        if (lastTs <= 0 || System.currentTimeMillis() - lastTs >= RateThisAppNowDialog.RATE_DIALOG_DISPLAY_INTERVAL) {
            String appV = "";
            try {
                appV = getContext().getPackageManager().getPackageInfo(getContext().getPackageName(), 0).versionName;
            } catch (Exception e) {
                Logger.debug(this.TAG, "Failed to get app version" + e.getMessage(), new Object[0]);
            }
            if (Utils.isOnline(getContext())) {
                int network = Utils.isBroadbandNetwork(getContext()) ? 2 : 1;
                TrackingEvent te = new TrackingEvent(network, Utils.isRooted(), System.currentTimeMillis(), AbstractConfiguration.EventsGroup.GMS.toString(), TrackingEventHelper.EventType.CLIENT_GMS_FAILED.toString(), Utils.getPlatform(), "unknown", getContext().getPackageName(), "", "", "", "", getContext().getPackageName(), appV, "5.0.4", Build.VERSION.RELEASE, Build.MODEL, String.valueOf(errorCode), "", 0L, 0L, "", "", 0L, -1, -1, -1, -1, "", "");
                te.setSequenceNumber(Long.valueOf(System.currentTimeMillis()));
                ArrayList<TrackingEvent> tes = new ArrayList<>(1);
                tes.add(te);
                PublisherBackendCommunication pbc = new PublisherBackendCommunication(getContext(), getApiKey(), "unknown", this.USER_AGENT, false);
                pbc.setPlatform(this.platform);
                pbc.setProxyEnabled(isProxyEnabled());
                pbc.setTestVendorId(getTestVendorId());
                try {
                    pbc.sendTrackingEvents(tes, "unknown", TrackingEventHelper.AppType.PUBLISHER.toString(), false, Utils.getStoreId(getContext()));
                    getContext().getSharedPreferences(PREF_GMS_EVENT, 0).edit().putLong("LAST_EVENT_TS", System.currentTimeMillis()).commit();
                } catch (Exception e2) {
                    Logger.debug(this.TAG, e2, "Failed to send gms failed event", new Object[0]);
                }
            }
        }
    }

    @Override // com.bee7.sdk.common.AbstractWorker
    public String getUserAgent() {
        return this.USER_AGENT + " Bee7Publisher/5.0.4";
    }

    public void cancelAppOffer() {
        if (this.startAppOfferRunnable != null) {
            this.stopAppOfferRunnable = true;
            this.executor.removeCallbacks(this.startAppOfferRunnable);
        }
    }

    public void fireVideoFailedEvent(final String appId, final String error, final PublisherConfiguration config, final String adUnitId, final boolean disabled) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.31
            @Override // java.lang.Runnable
            public void run() {
                PublisherConfiguration.Advertiser advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                if (advertiser == null) {
                    Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                } else {
                    PublisherWorker.this.trackingEventHelper.addVideoFailedEvent(appId, error, adUnitId, disabled, advertiser.getServingId(), advertiser.getCampaignId());
                }
            }
        });
    }

    public void fireVideoMuteEvent(final String appId, final boolean mute, final PublisherConfiguration config, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.32
            @Override // java.lang.Runnable
            public void run() {
                PublisherConfiguration.Advertiser advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                if (advertiser == null) {
                    Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                } else {
                    PublisherWorker.this.trackingEventHelper.addVideoMuteEvent(appId, mute, adUnitId, advertiser.getServingId(), advertiser.getCampaignId());
                }
            }
        });
    }

    public void fireVideoFullscreenEvent(final String appId, final PublisherConfiguration config, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.33
            @Override // java.lang.Runnable
            public void run() {
                PublisherConfiguration.Advertiser advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                if (advertiser == null) {
                    Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                } else {
                    PublisherWorker.this.trackingEventHelper.addVideoFullscreenEvent(appId, adUnitId, advertiser.getServingId(), advertiser.getCampaignId());
                }
            }
        });
    }

    public void fireVideoReplayEvent(final String appId, final String adUnitId, final PublisherConfiguration config) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.34
            @Override // java.lang.Runnable
            public void run() {
                PublisherConfiguration.Advertiser advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                if (advertiser == null) {
                    Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                } else {
                    PublisherWorker.this.trackingEventHelper.addVideoReplayEvent(appId, adUnitId, advertiser.getServingId(), advertiser.getCampaignId());
                }
            }
        });
    }

    public void fireBannerNotificationEvent(final int bannerType, final int layoutType, final int action) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.35
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addBannerNotificationEvent(bannerType, layoutType, action);
            }
        });
    }

    public void fireVideoClosedEvent(final String appId, final String adUnitId, final PublisherConfiguration config) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.36
            @Override // java.lang.Runnable
            public void run() {
                PublisherConfiguration.Advertiser advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                if (advertiser == null) {
                    Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                } else {
                    PublisherWorker.this.trackingEventHelper.addVideoClosedEvent(appId, adUnitId, advertiser.getServingId(), advertiser.getCampaignId());
                }
            }
        });
    }

    public void fireVideoPausedEvent(final String appId, final String adUnitId, final PublisherConfiguration config, final int watchedProgress) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.37
            @Override // java.lang.Runnable
            public void run() {
                PublisherConfiguration.Advertiser advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                if (advertiser == null) {
                    Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                } else {
                    PublisherWorker.this.trackingEventHelper.addVideoPausedEvent(appId, adUnitId, advertiser.getServingId(), advertiser.getCampaignId(), watchedProgress);
                }
            }
        });
    }

    public void fireVideoAdUnitLoadRequest(final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.38
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addVideoAdUnitLoadRequest(adUnitId);
            }
        });
    }

    public void fireVideoAdViewCompleted(final String appId, final String adUnitId, final PublisherConfiguration config) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.39
            @Override // java.lang.Runnable
            public void run() {
                PublisherConfiguration.Advertiser advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                if (advertiser == null) {
                    Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                } else {
                    PublisherWorker.this.trackingEventHelper.addVideoAdUnitViewCompleted(appId, adUnitId, advertiser.getServingId(), advertiser.getCampaignId());
                }
            }
        });
    }

    public void fireVideoAdVPartViewCompleted(final String appId, final String adUnitId, final int mark, final PublisherConfiguration config) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.40
            @Override // java.lang.Runnable
            public void run() {
                PublisherConfiguration.Advertiser advertiser = PublisherWorker.this.getAdvertiserConfiguration(appId, config);
                if (advertiser == null) {
                    Logger.debug(PublisherWorker.this.TAG, "Failed to find advertiser configuration:" + appId, new Object[0]);
                } else {
                    PublisherWorker.this.trackingEventHelper.addVideoAdUnitPartViewCompleted(appId, adUnitId, mark, advertiser.getServingId(), advertiser.getCampaignId());
                }
            }
        });
    }

    public void postExternalOfferImpression(final AppOfferWithResult offerWithResults, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.41
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherExternalImpression(offerWithResults.getAppOffer().getId(), ((Integer) offerWithResults.getGameWallPosition().first).intValue(), ((Integer) offerWithResults.getGameWallPosition().first).intValue(), offerWithResults.getLayoutType().ordinal(), offerWithResults.getUnitType().ordinal(), adUnitId);
            }
        });
    }

    public void postExternalOfferClick(final AppOfferWithResult offerWithResults, final String adUnitId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.42
            @Override // java.lang.Runnable
            public void run() {
                PublisherWorker.this.trackingEventHelper.addPublisherExternalClick(offerWithResults.getAppOffer().getId(), ((Integer) offerWithResults.getGameWallPosition().first).intValue(), ((Integer) offerWithResults.getGameWallPosition().first).intValue(), offerWithResults.getLayoutType().ordinal(), offerWithResults.getUnitType().ordinal(), adUnitId);
            }
        });
    }

    public void forceRefresheUrls() {
        this.backendCommunication.forceRefresheUrls();
    }

    public void postProcessPromoConfiguration(final String promoConfigurationJ, TaskFeedback<PromoConfiguration> feedback) {
        final HandlerTaskFeedbackWrapper<PromoConfiguration> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        feedbackWrapper.onStart();
        if (!Utils.hasText(promoConfigurationJ)) {
            feedbackWrapper.onCancel();
        }
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.PublisherWorker.43
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.debug(PublisherWorker.this.TAG, "Processing promo configuration", new Object[0]);
                    JSONObject configurationJ = new JSONObject(promoConfigurationJ);
                    PromoConfiguration configuration = new PromoConfiguration(configurationJ);
                    PublisherWorker.this.stateStore.savePromoConfiguration(configurationJ);
                    feedbackWrapper.onFinish(configuration);
                } catch (JSONException e) {
                    Logger.debug(PublisherWorker.this.TAG, e, "Failed to parse promo configuration", new Object[0]);
                    feedbackWrapper.onError(e);
                }
            }
        });
    }

    private Reward claimPromoReward(Uri claimData, PromoConfiguration promoConfiguration, float exchangeRate, Map<String, ?> claimedMap, Map<String, Long> newClaimedMap) {
        try {
            String dataS = claimData.getQueryParameter(ClaimData.URI_QUERY_FIELD);
            if (!Utils.hasText(dataS)) {
                return null;
            }
            String dataD = Utils.decodeFromBase64(dataS);
            ClaimData data = parseClaimData(dataD);
            Logger.debug(this.TAG, "Promo reward {0}", data);
            int points = data.getPoints();
            String appId = data.getAppId();
            String signature = data.getSignature();
            if (claimedMap.containsKey(signature)) {
                Logger.debug(this.TAG, "Already claimed", new Object[0]);
                return null;
            }
            if (newClaimedMap.containsKey(signature)) {
                Logger.debug(this.TAG, "Already claimed in this session", new Object[0]);
                return null;
            }
            if (points <= 0) {
                return null;
            }
            int vcAmount = (int) (points * exchangeRate);
            if (vcAmount < 1) {
                vcAmount = 1;
            }
            boolean foundApp = false;
            if (promoConfiguration.containsApp(appId) || promoConfiguration.containsOffer(appId) || PromoHelper.isAppConnected(getContext(), appId, "", false, exchangeRate)) {
                foundApp = true;
            }
            if (!foundApp) {
                return null;
            }
            Map<String, URL> sizeIconUrls = new HashMap<>();
            sizeIconUrls.put("small", new URL(PromoHelper.getIconUrl(appId)));
            sizeIconUrls.put("large", new URL(PromoHelper.getIconUrl(appId)));
            Reward reward = new Reward(points, vcAmount, appId, "", null, "", null, "", null, sizeIconUrls, false, 0L);
            newClaimedMap.put(data.getSignature(), new Long(data.getTimestamp()));
            return reward;
        } catch (Exception e) {
            Logger.debug(this.TAG, e, "Failed to claim promo reward", new Object[0]);
            return null;
        }
    }
}
