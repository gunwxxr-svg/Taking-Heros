package com.bee7.sdk.advertiser;

import android.util.Pair;
import com.bee7.sdk.common.AbstractBee7;
import com.bee7.sdk.common.AbstractConfiguration;
import com.bee7.sdk.common.ClaimRewardException;
import com.bee7.sdk.common.NotEnabledException;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.common.assets.AssetsManager;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.PromoHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultAdvertiser extends AbstractBee7<AdvertiserConfiguration, AdvertiserWorker> implements Advertiser {
    private boolean claimingInProgress;
    private boolean promoEnabled;
    private float publisherExchangeRate;
    private String publisherIcon;
    private String publisherId;
    private String publisherStartUri;
    private String publisherVcIcon;
    private RewardedSession rewardedSession;
    private long sessionStartTime = 0;

    @Override // com.bee7.sdk.common.AbstractBee7, com.bee7.sdk.common.Bee7
    public void start(final TaskFeedback<Boolean> feedback) throws IllegalArgumentException {
        Utils.ensureMainThread();
        ensureNotStarted();
        if (Utils.isDevBackendEnabled(getContext())) {
            Logger.setLevel(Logger.Level.DEBUG);
        }
        this.sessionStartTime = System.currentTimeMillis();
        setState(AbstractBee7.State.INIT);
        if (feedback != null) {
            feedback.onStart();
        }
        this.worker = new AdvertiserWorker();
        ((AdvertiserWorker) this.worker).setContext(getContext());
        ((AdvertiserWorker) this.worker).setApiKey(getApiKey());
        ((AdvertiserWorker) this.worker).setProxyEnabled(isProxyEnabled());
        ((AdvertiserWorker) this.worker).init();
        if (!Utils.hasText(getAdvertisingId())) {
            retrieveAdvertisingInfo(false, new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.advertiser.DefaultAdvertiser.1
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                    Logger.debug(DefaultAdvertiser.this.TAG, "No advertising ID", new Object[0]);
                    DefaultAdvertiser.this.startImpl(feedback);
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(Boolean result) {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(Boolean result) {
                    if (result.booleanValue()) {
                        ((AdvertiserWorker) DefaultAdvertiser.this.worker).setAdvertisingId(DefaultAdvertiser.this.getAdvertisingId());
                        ((AdvertiserWorker) DefaultAdvertiser.this.worker).setAdvertisingOptOut(DefaultAdvertiser.this.getAdvertisingOptOut());
                    } else {
                        Logger.debug(DefaultAdvertiser.this.TAG, "Empty advertising ID", new Object[0]);
                    }
                    DefaultAdvertiser.this.startImpl(feedback);
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e) {
                    Logger.debug(DefaultAdvertiser.this.TAG, "No advertising ID, error {0}", e);
                    DefaultAdvertiser.this.startImpl(feedback);
                }
            });
            return;
        }
        ((AdvertiserWorker) this.worker).setAdvertisingId(getAdvertisingId());
        ((AdvertiserWorker) this.worker).setAdvertisingOptOut(getAdvertisingOptOut());
        startImpl(feedback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startImpl(final TaskFeedback<Boolean> feedback) throws IllegalArgumentException {
        setState(AbstractBee7.State.START);
        super.start(feedback);
        ((AdvertiserWorker) this.worker).setTestVendorId(getTestVendorId());
        ((AdvertiserWorker) this.worker).setPlatform(getPlatform());
        ((AdvertiserWorker) this.worker).start();
        ((AdvertiserWorker) this.worker).postLoadState(new TaskFeedback<Pair<RewardedSession, AdvertiserConfiguration>>() { // from class: com.bee7.sdk.advertiser.DefaultAdvertiser.2
            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                DefaultAdvertiser.this.promoEnabled = DefaultAdvertiser.this.checkPromoConfigurationAndStart();
                if (DefaultAdvertiser.this.promoEnabled) {
                    DefaultAdvertiser.this.setState(AbstractBee7.State.STARTED);
                    DefaultAdvertiser.this.checkIfEnabled();
                    if (feedback != null) {
                        feedback.onFinish(Boolean.valueOf(DefaultAdvertiser.this.isEnabled()));
                    }
                    DefaultAdvertiser.this.fireOnEnableChange();
                    return;
                }
                DefaultAdvertiser.this.setState(AbstractBee7.State.START_FAILED);
                if (feedback != null) {
                    feedback.onCancel();
                }
                PromoHelper.markOfferRejected(DefaultAdvertiser.this.getContext());
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(Pair<RewardedSession, AdvertiserConfiguration> result) {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(Pair<RewardedSession, AdvertiserConfiguration> result) {
                DefaultAdvertiser.this.promoEnabled = DefaultAdvertiser.this.checkPromoConfigurationAndStart();
                if (DefaultAdvertiser.this.promoEnabled) {
                    DefaultAdvertiser.this.setState(AbstractBee7.State.STARTED);
                    DefaultAdvertiser.this.checkIfEnabled();
                    if (feedback != null) {
                        feedback.onFinish(Boolean.valueOf(DefaultAdvertiser.this.isEnabled()));
                    }
                    DefaultAdvertiser.this.fireOnEnableChange();
                    return;
                }
                if (result == null) {
                    DefaultAdvertiser.this.setState(AbstractBee7.State.START_PENDING);
                    DefaultAdvertiser.this.rewardedSession = new RewardedSession();
                    DefaultAdvertiser.this.rewardedSession.startForFirstRun();
                    DefaultAdvertiser.this.checkAndFetchNewConfig(feedback);
                    return;
                }
                DefaultAdvertiser.this.setState(AbstractBee7.State.STARTED);
                DefaultAdvertiser.this.rewardedSession = (RewardedSession) result.first;
                if (DefaultAdvertiser.this.rewardedSession == null) {
                    DefaultAdvertiser.this.rewardedSession = new RewardedSession();
                    DefaultAdvertiser.this.rewardedSession.startForFirstRun();
                }
                DefaultAdvertiser.this.setConfiguration((AbstractConfiguration) result.second);
                boolean changed = DefaultAdvertiser.this.checkIfEnabled();
                if (feedback != null) {
                    feedback.onFinish(Boolean.valueOf(DefaultAdvertiser.this.isEnabled()));
                }
                if (changed) {
                    DefaultAdvertiser.this.fireOnEnableChange();
                }
                ((AdvertiserWorker) DefaultAdvertiser.this.worker).postPingRequest(DefaultAdvertiser.this.getConfiguration());
                DefaultAdvertiser.this.checkAndFetchNewConfig(null);
                ((AdvertiserWorker) DefaultAdvertiser.this.worker).postSendEventsToBackEnd();
                if (DefaultAdvertiser.this.isEnabled() && DefaultAdvertiser.this.getConfiguration() != null && ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher() != null && ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets() != null) {
                    AssetsManager.getInstance().cachedBitmaps(DefaultAdvertiser.this.getContext(), ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets().getSizeIconUrls(), ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets().getSizeVirtualCurrencyIconUrls());
                }
                if (DefaultAdvertiser.this.isEnabled() && DefaultAdvertiser.this.getConfiguration() != null && ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher() != null) {
                    String pubId = ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getId();
                    String pubName = ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getName();
                    if (((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets() != null && ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets().getL10nNames() != null && ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets().getL10nNames().containsKey(Utils.getLanguageCode())) {
                        pubName = ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets().getL10nNames().get(Utils.getLanguageCode());
                    }
                    float er = ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getExchangeRate();
                    PromoHelper.markOfferConnected(DefaultAdvertiser.this.getContext(), pubId, pubName, er);
                    return;
                }
                PromoHelper.markOfferRejected(DefaultAdvertiser.this.getContext());
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception e) {
                DefaultAdvertiser.this.setState(AbstractBee7.State.START_PENDING);
                DefaultAdvertiser.this.rewardedSession = new RewardedSession();
                DefaultAdvertiser.this.checkAndFetchNewConfig(feedback);
            }
        });
    }

    @Override // com.bee7.sdk.common.AbstractBee7, com.bee7.sdk.common.Bee7
    public void stop() {
        super.stop();
        if (this.worker == 0) {
            Logger.debug(this.TAG, "No worker", new Object[0]);
        } else {
            pauseRewardedSession();
            ((AdvertiserWorker) this.worker).stop();
        }
    }

    @Override // com.bee7.sdk.common.AbstractBee7, com.bee7.sdk.common.Bee7
    public void resume() {
        super.resume();
        this.sessionStartTime = System.currentTimeMillis();
        if (!this.promoEnabled && getConfiguration() == null) {
            Logger.debug(this.TAG, "No configuration", new Object[0]);
            switch (AnonymousClass6.$SwitchMap$com$bee7$sdk$common$AbstractBee7$State[getState().ordinal()]) {
                case 1:
                    Logger.debug(this.TAG, "Not legal state NONE on resume", new Object[0]);
                    break;
                case 2:
                    Logger.debug(this.TAG, "INIT state in resume", new Object[0]);
                    break;
                case 3:
                    Logger.debug(this.TAG, "INIT_FAILED state in resume", new Object[0]);
                    break;
                case 4:
                    Logger.debug(this.TAG, "START state in resume", new Object[0]);
                    break;
                case 5:
                    Logger.debug(this.TAG, "START_FAILED state in resume", new Object[0]);
                    if (this.rewardedSession == null) {
                        this.rewardedSession = new RewardedSession();
                    }
                    if (this.worker == 0 || !((AdvertiserWorker) this.worker).isRejected()) {
                        checkAndFetchNewConfig(new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.advertiser.DefaultAdvertiser.3
                            @Override // com.bee7.sdk.common.task.TaskFeedback
                            public void onStart() {
                                DefaultAdvertiser.this.setState(AbstractBee7.State.START_PENDING);
                            }

                            @Override // com.bee7.sdk.common.task.TaskFeedback
                            public void onCancel() {
                                Logger.debug(DefaultAdvertiser.this.TAG, "No configuration available", new Object[0]);
                            }

                            @Override // com.bee7.sdk.common.task.TaskFeedback
                            public void onResults(Boolean result) {
                            }

                            @Override // com.bee7.sdk.common.task.TaskFeedback
                            public void onFinish(Boolean result) {
                                Logger.debug(DefaultAdvertiser.this.TAG, "Fetched configuration after resume", new Object[0]);
                            }

                            @Override // com.bee7.sdk.common.task.TaskFeedback
                            public void onError(Exception e) {
                                Logger.debug(DefaultAdvertiser.this.TAG, e, "Failed to get configuration", new Object[0]);
                            }
                        });
                    }
                    break;
                case 6:
                    Logger.debug(this.TAG, "START_PENDING state in resume", new Object[0]);
                    break;
                case 7:
                    Logger.debug(this.TAG, "Not legal state STARTED on resume without configuration", new Object[0]);
                    break;
            }
            return;
        }
        boolean changed = checkIfEnabled();
        if (changed) {
            fireOnEnableChange();
        }
        if (!this.promoEnabled) {
            ((AdvertiserWorker) this.worker).postPingRequest(getConfiguration());
            checkAndFetchNewConfig(null);
            ((AdvertiserWorker) this.worker).postSendEventsToBackEnd();
        }
    }

    /* JADX INFO: renamed from: com.bee7.sdk.advertiser.DefaultAdvertiser$6, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$common$AbstractBee7$State = null;

        static {
            com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/advertiser/DefaultAdvertiser$6;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/advertiser/DefaultAdvertiser$6;-><clinit>()V");
                safedk_DefaultAdvertiser$6_clinit_e5bd3c186ddbdcb1f0a564e18a963175();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/advertiser/DefaultAdvertiser$6;-><clinit>()V");
            }
        }

        static void safedk_DefaultAdvertiser$6_clinit_e5bd3c186ddbdcb1f0a564e18a963175() {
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

    @Override // com.bee7.sdk.common.AbstractBee7, com.bee7.sdk.common.Bee7
    public void pause() {
        super.pause();
        pauseRewardedSession();
        if (!this.promoEnabled && this.worker != 0 && getConfiguration() != null && getConfiguration().isEnabled()) {
            ((AdvertiserWorker) this.worker).postAppSessionEvent(getConfiguration().getPublisher().getId(), this.sessionStartTime, System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndFetchNewConfig(final TaskFeedback<Boolean> feedback) {
        Logger.debug(this.TAG, "checkAndFetchNewConfig()", new Object[0]);
        if (this.promoEnabled || !isRefreshTime()) {
            Logger.debug(this.TAG, "No refresh time", new Object[0]);
        } else {
            ((AdvertiserWorker) this.worker).postFetchNewConfig(getConfiguration(), new TaskFeedback<AdvertiserConfiguration>() { // from class: com.bee7.sdk.advertiser.DefaultAdvertiser.4
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                    if (DefaultAdvertiser.this.getState() == AbstractBee7.State.START_PENDING) {
                        DefaultAdvertiser.this.setState(AbstractBee7.State.START_FAILED);
                    }
                    if (feedback != null) {
                        feedback.onCancel();
                    }
                    PromoHelper.markOfferRejected(DefaultAdvertiser.this.getContext());
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(AdvertiserConfiguration result) {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(AdvertiserConfiguration result) {
                    if (DefaultAdvertiser.this.getState() == AbstractBee7.State.START_PENDING) {
                        DefaultAdvertiser.this.setState(AbstractBee7.State.STARTED);
                    }
                    DefaultAdvertiser.this.setConfiguration(result);
                    boolean changed = DefaultAdvertiser.this.checkIfEnabled();
                    if (feedback != null) {
                        feedback.onFinish(Boolean.valueOf(DefaultAdvertiser.this.isEnabled()));
                    }
                    if (changed) {
                        DefaultAdvertiser.this.fireOnEnableChange();
                    }
                    if (DefaultAdvertiser.this.isEnabled() && DefaultAdvertiser.this.getConfiguration() != null && ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher() != null && ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets() != null) {
                        AssetsManager.getInstance().cachedBitmaps(DefaultAdvertiser.this.getContext(), result.getPublisher().getAssets().getSizeIconUrls(), result.getPublisher().getAssets().getSizeVirtualCurrencyIconUrls());
                    }
                    if (DefaultAdvertiser.this.isEnabled() && DefaultAdvertiser.this.getConfiguration() != null && ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher() != null) {
                        String pubId = ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getId();
                        String pubName = ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getName();
                        if (((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets() != null && ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets().getL10nNames() != null && ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets().getL10nNames().containsKey(Utils.getLanguageCode())) {
                            pubName = ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getAssets().getL10nNames().get(Utils.getLanguageCode());
                        }
                        float er = ((AdvertiserConfiguration) DefaultAdvertiser.this.getConfiguration()).getPublisher().getExchangeRate();
                        PromoHelper.markOfferConnected(DefaultAdvertiser.this.getContext(), pubId, pubName, er);
                        return;
                    }
                    PromoHelper.markOfferRejected(DefaultAdvertiser.this.getContext());
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e) {
                    if (DefaultAdvertiser.this.getState() == AbstractBee7.State.START_PENDING) {
                        DefaultAdvertiser.this.setState(AbstractBee7.State.START_FAILED);
                    }
                    if (feedback != null) {
                        feedback.onError(e);
                    }
                }
            });
        }
    }

    @Override // com.bee7.sdk.advertiser.Advertiser
    public boolean startOrResumeRewardedSession() throws RewardedSessionException, NotEnabledException {
        Utils.ensureMainThread();
        ensureEnabled();
        if (this.claimingInProgress) {
            throw new RewardedSessionException("Claiming in progress");
        }
        Logger.debug(this.TAG, "startOrResumeRewardedSession()", new Object[0]);
        return this.rewardedSession.startOrResume();
    }

    @Override // com.bee7.sdk.advertiser.Advertiser
    public boolean pauseRewardedSession() {
        boolean changed = false;
        Utils.ensureMainThread();
        Logger.debug(this.TAG, "pauseRewardedSession()", new Object[0]);
        if (this.rewardedSession == null) {
            Logger.debug(this.TAG, "No session", new Object[0]);
        } else {
            changed = this.rewardedSession.pause();
            if (changed) {
                ((AdvertiserWorker) this.worker).postSaveSession(this.rewardedSession);
            }
        }
        return changed;
    }

    @Override // com.bee7.sdk.advertiser.Advertiser
    public Reward endRewardedSession(int points) throws RewardedSessionException, NotEnabledException {
        Utils.ensureMainThread();
        ensureEnabled();
        Logger.debug(this.TAG, "endRewardedSession({0})", Integer.valueOf(points));
        if (this.rewardedSession.inFirstRun()) {
            Logger.debug(this.TAG, "NOTICE: rewarded session not initialized after advertiser was enabled", new Object[0]);
        }
        this.rewardedSession.pause();
        Reward sessionReward = getVirtualReward(points);
        if (!this.promoEnabled) {
            ((AdvertiserWorker) this.worker).postRewardEarnEvent(sessionReward, getConfiguration().getCampaignId());
        }
        try {
            this.rewardedSession.end(points);
            long campaignId = 0;
            if (getConfiguration() != null) {
                campaignId = getConfiguration().getCampaignId();
            }
            ((AdvertiserWorker) this.worker).postSaveSession(this.rewardedSession, sessionReward, campaignId);
            Reward reward = getAccumulatedReward();
            return reward;
        } catch (RewardedSessionException e) {
            String errorMsg = this.rewardedSession.getSessionTime() == 0 ? "Invalid session state: 1" : "Invalid session state: 2";
            Logger.debug(this.TAG, e, "{0}", errorMsg);
            if (!this.promoEnabled) {
                ((AdvertiserWorker) this.worker).postRewardEarnFailEvent(sessionReward, errorMsg, getConfiguration().getCampaignId());
            }
            throw new RewardedSessionException(errorMsg);
        }
    }

    @Override // com.bee7.sdk.advertiser.Advertiser
    public Reward getAccumulatedReward() throws NotEnabledException {
        Utils.ensureMainThread();
        ensureEnabled();
        int totalPoints = this.rewardedSession.getTotalPoints();
        Reward reward = getVirtualReward(totalPoints);
        Logger.debug(this.TAG, "{0}", reward);
        return reward;
    }

    @Override // com.bee7.sdk.advertiser.Advertiser
    public Reward getVirtualReward(int bee7Points) throws NotEnabledException {
        Utils.ensureMainThread();
        if (this.promoEnabled) {
            int vcAmount = (int) (bee7Points * this.publisherExchangeRate);
            Map<String, URL> sizeIconUrls = new HashMap<>(2);
            Map<String, URL> sizeVcIconUrls = new HashMap<>(2);
            try {
                sizeIconUrls.put("small", new URL(this.publisherIcon));
                sizeIconUrls.put("large", new URL(this.publisherIcon));
                sizeVcIconUrls.put("small", new URL(this.publisherVcIcon));
                sizeVcIconUrls.put("large", new URL(this.publisherVcIcon));
            } catch (Exception e) {
                Logger.debug(this.TAG, e, "Failed to prepare reward icons", new Object[0]);
            }
            Reward reward = new Reward(bee7Points, vcAmount, this.publisherId, "", null, "", null, "", null, sizeIconUrls, "", null, sizeVcIconUrls, false, 0L);
            Logger.debug(this.TAG, "{0}", reward);
            return reward;
        }
        ensureEnabled();
        AdvertiserConfiguration.Publisher publisher = getConfiguration().getPublisher();
        int points = (int) (getConfiguration().getAdjustFactor() * bee7Points);
        int maxPoints = publisher.getMaxPointsPerReward();
        boolean isCapped = false;
        if (points > maxPoints) {
            Logger.debug(this.TAG, "Capping reward {0} to {1}", Integer.valueOf(points), Integer.valueOf(maxPoints));
            points = maxPoints;
            isCapped = true;
        }
        int vcAmount2 = (int) (points * publisher.getExchangeRate());
        Reward reward2 = new Reward(points, vcAmount2, publisher.getId(), publisher.getName(), publisher.getAssets().getL10nNames(), publisher.getShortName(), publisher.getAssets().getL10nShortNames(), publisher.getDescription(), publisher.getAssets().getL10nDescriptions(), publisher.getAssets().getSizeIconUrls(), publisher.getVirtualCurrencyName(), publisher.getAssets().getL10nVirtualCurrencyNames(), publisher.getAssets().getSizeVirtualCurrencyIconUrls(), isCapped, getConfiguration().getCampaignId());
        reward2.setCachedIconUrl(AssetsManager.getInstance().getCachedBitmapUrl(getContext(), reward2.getIconUrl(Reward.IconUrlSize.LARGE)));
        reward2.setCachedVcIconUrl(AssetsManager.getInstance().getCachedBitmapUrl(getContext(), reward2.getVirtualCurrencyIconUrl(Reward.IconUrlSize.LARGE)));
        Logger.debug(this.TAG, "{0}", reward2);
        return reward2;
    }

    @Override // com.bee7.sdk.advertiser.Advertiser
    public void clearReward() throws NotEnabledException {
        Utils.ensureMainThread();
        Assert.state(this.worker != 0, "Not started");
        Logger.debug(this.TAG, "clearReward()", new Object[0]);
        this.rewardedSession = new RewardedSession();
        ((AdvertiserWorker) this.worker).postSaveSession(this.rewardedSession);
    }

    @Override // com.bee7.sdk.advertiser.Advertiser
    public Reward claimReward(final TaskFeedback<Reward> feedback) throws NotEnabledException, ClaimRewardException {
        String pId;
        String pUrl;
        Utils.ensureMainThread();
        ensureEnabled();
        Logger.debug(this.TAG, "claimReward()", new Object[0]);
        if (this.rewardedSession.isInProgress()) {
            throw new ClaimRewardException("Rewarded session in progress. Must be ended");
        }
        if (this.claimingInProgress) {
            throw new ClaimRewardException("Claiming already in progress");
        }
        final Reward reward = getAccumulatedReward();
        int points = reward.getBee7Points();
        if (points == 0) {
            throw new ClaimRewardException("Empty reward");
        }
        if (this.promoEnabled) {
            pId = this.publisherId;
            pUrl = this.publisherStartUri;
        } else {
            pId = getConfiguration().getPublisher().getId();
            if (getConfiguration().getPublisher().getStartUri() != null) {
                pUrl = getConfiguration().getPublisher().getStartUri().toString();
            } else {
                pUrl = getConfiguration().getPublisher().getId() + "://publisher";
            }
        }
        this.claimingInProgress = true;
        ((AdvertiserWorker) this.worker).postClaimReward(points, pId, pUrl, new TaskFeedback<Void>() { // from class: com.bee7.sdk.advertiser.DefaultAdvertiser.5
            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
                if (feedback != null) {
                    feedback.onStart();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                DefaultAdvertiser.this.claimingInProgress = false;
                if (feedback != null) {
                    feedback.onCancel();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(Void result) {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(Void result) {
                DefaultAdvertiser.this.clearReward();
                DefaultAdvertiser.this.claimingInProgress = false;
                if (feedback != null) {
                    feedback.onFinish(reward);
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception e) {
                DefaultAdvertiser.this.claimingInProgress = false;
                if (feedback != null) {
                    feedback.onError(e);
                }
            }
        });
        return reward;
    }

    protected boolean checkIfEnabled() {
        if (this.promoEnabled) {
            boolean pubInstalled = Utils.isAppInstalled(getContext(), this.publisherId);
            if (!changeEnabled(pubInstalled)) {
                return false;
            }
            if (!pubInstalled) {
                clearReward();
            }
            return true;
        }
        boolean enabled = getConfiguration() == null ? false : getConfiguration().isEnabled();
        if (enabled && !isPublisherInstalled()) {
            Logger.debug(this.TAG, "Publisher is not installed", new Object[0]);
            enabled = false;
        }
        boolean changed = changeEnabled(enabled);
        if (!changed) {
            return false;
        }
        if (!isEnabled()) {
            clearReward();
        }
        return changed;
    }

    private void ensureEnabled() {
        if (!isEnabled()) {
            throw new NotEnabledException("Advertiser must be enabled");
        }
    }

    protected boolean isPublisherInstalled() {
        String publisherId;
        if (getConfiguration() != null && getConfiguration().getPublisher() != null && (publisherId = getConfiguration().getPublisher().getId()) != null) {
            return Utils.isAppInstalled(getContext(), publisherId);
        }
        return false;
    }

    @Override // com.bee7.sdk.common.AbstractBee7, com.bee7.sdk.common.Bee7
    public void setTestVendorId(String testVendorId) {
        super.setTestVendorId(testVendorId);
        if (this.worker != 0) {
            ((AdvertiserWorker) this.worker).setTestVendorId(super.getTestVendorId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkPromoConfigurationAndStart() {
        this.publisherId = PromoHelper.getConnectionAppId(getContext(), getContext().getPackageName());
        if (!Utils.hasText(this.publisherId)) {
            return false;
        }
        this.publisherStartUri = this.publisherId + "://publisher";
        this.publisherIcon = PromoHelper.getIconUrl(this.publisherId);
        this.publisherVcIcon = PromoHelper.getVcIconUrl(this.publisherId);
        this.publisherExchangeRate = (float) PromoHelper.getExchangeRate(getContext(), getContext().getPackageName());
        if (this.rewardedSession == null) {
            this.rewardedSession = new RewardedSession();
            this.rewardedSession.startForFirstRun();
        }
        Map<String, URL> sizeIconUrls = new HashMap<>(2);
        Map<String, URL> sizeVcIconUrls = new HashMap<>(2);
        try {
            sizeIconUrls.put("small", new URL(this.publisherIcon));
            sizeIconUrls.put("large", new URL(this.publisherIcon));
            sizeVcIconUrls.put("small", new URL(this.publisherVcIcon));
            sizeVcIconUrls.put("large", new URL(this.publisherVcIcon));
        } catch (Exception e) {
            Logger.debug(this.TAG, e, "Failed to prepare reward icons", new Object[0]);
        }
        AssetsManager.getInstance().cachedBitmaps(getContext(), sizeIconUrls, sizeVcIconUrls);
        changeEnabled(true);
        return true;
    }
}
