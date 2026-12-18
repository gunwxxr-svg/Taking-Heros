package com.bee7.sdk.advertiser;

import android.content.ActivityNotFoundException;
import android.os.Build;
import android.util.Pair;
import com.bee7.sdk.common.AbstractConfiguration;
import com.bee7.sdk.common.AbstractWorker;
import com.bee7.sdk.common.ClaimData;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.common.event.TrackingEvent;
import com.bee7.sdk.common.event.TrackingEventHelper;
import com.bee7.sdk.common.task.HandlerTaskFeedbackWrapper;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.PromoHelper;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.ui.dialog.RateThisAppNowDialog;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class AdvertiserWorker extends AbstractWorker<AdvertiserConfiguration> {
    private static final String PREF_GMS_EVENT = "bee7gmsevent";
    private static final String THREAD_NAME = "AdvertiserWorker";
    private AdvertiserBackendCommunication backendCommunication;
    private boolean rejected;
    private AdvertiserStateStore stateStore;

    AdvertiserWorker() {
    }

    public void init() {
        Logger.debug(this.TAG, "Init...", new Object[0]);
        AdvertiserDatabase db = new AdvertiserDatabase(getContext(), getApiKey());
        this.stateStore = new AdvertiserStateStore(db);
        setDatabase(db);
        setStateStore(this.stateStore);
        super.init(THREAD_NAME);
    }

    @Override // com.bee7.sdk.common.AbstractWorker
    public void start() {
        Logger.debug(this.TAG, "Starting...", new Object[0]);
        this.backendCommunication = new AdvertiserBackendCommunication(getContext(), getApiKey(), getUserAgent(), isAdvertisingOptOut());
        this.backendCommunication.setTestVendorId(getTestVendorId());
        this.backendCommunication.setPlatform(this.platform);
        this.backendCommunication.setProxyEnabled(isProxyEnabled());
        setBackendCommunication(this.backendCommunication);
        super.start();
        this.trackingEventHelper.setAdvertiserId(getContext().getPackageName());
        Logger.debug(this.TAG, "Started", new Object[0]);
    }

    public void postLoadState(TaskFeedback<Pair<RewardedSession, AdvertiserConfiguration>> feedback) {
        final HandlerTaskFeedbackWrapper<Pair<RewardedSession, AdvertiserConfiguration>> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        int delay = 1;
        if (!PromoHelper.hasRequestedPromoData(getContext())) {
            delay = 1500;
        }
        this.executor.postDelayed(new Runnable() { // from class: com.bee7.sdk.advertiser.AdvertiserWorker.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(AdvertiserWorker.this.TAG, "Loading state...", new Object[0]);
                feedbackWrapper.onStart();
                PromoHelper.setRequestedPromoData(AdvertiserWorker.this.getContext());
                try {
                    AdvertiserWorker.this.rejected = AdvertiserWorker.this.stateStore.loadRejectedStatus();
                    if (AdvertiserWorker.this.rejected) {
                        Logger.debug(AdvertiserWorker.this.TAG, "Loading state canceled: rejected", new Object[0]);
                        feedbackWrapper.onCancel();
                        return;
                    }
                    try {
                        RewardedSession session = AdvertiserWorker.this.stateStore.loadSession();
                        AdvertiserConfiguration config = (AdvertiserConfiguration) AdvertiserWorker.this.loadConfig();
                        Logger.debug(AdvertiserWorker.this.TAG, "Loaded state: session={0}, config={1}", session, config);
                        if (config != null) {
                            AdvertiserWorker.this.trackingEventHelper.setActiveGroupIds(config.getActiveEventGroups());
                            AdvertiserWorker.this.trackingEventHelper.setEventsEnabled(config.isEventsEnabled());
                            AdvertiserWorker.this.trackingEventHelper.setEventsIntervalSeconds(config.getEventsIntervalSeconds());
                            AdvertiserWorker.this.trackingEventHelper.setReportingId(config.getReportingId());
                            AdvertiserWorker.this.trackingEventHelper.setEventsBatchSize(config.getEventsBatchSize());
                            AdvertiserWorker.this.backendCommunication.setEventBaseUrl(config.getEventsBaseUrl());
                            feedbackWrapper.onFinish(new Pair(session, config));
                            return;
                        }
                        feedbackWrapper.onFinish(null);
                    } catch (Exception e) {
                        Logger.debug(AdvertiserWorker.this.TAG, e, "Error loading state", new Object[0]);
                        feedbackWrapper.onError(e);
                    }
                } catch (Exception e2) {
                    Logger.debug(AdvertiserWorker.this.TAG, e2, "Error loading rejected status", new Object[0]);
                    feedbackWrapper.onError(e2);
                }
            }
        }, delay);
    }

    public void postSaveSession(RewardedSession rewardedSession) {
        postSaveSession(rewardedSession, null, 0L);
    }

    public void postSaveSession(RewardedSession rewardedSession, final Reward reward, final long campaignId) {
        final RewardedSession session = new RewardedSession(rewardedSession);
        final Reward sessionReward = reward != null ? new Reward(reward.getBee7Points(), reward.getAppId(), campaignId) : null;
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.advertiser.AdvertiserWorker.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(AdvertiserWorker.this.TAG, "Saving session {0}...", session);
                try {
                    AdvertiserWorker.this.stateStore.saveSession(session);
                    Logger.debug(AdvertiserWorker.this.TAG, "Saved session", new Object[0]);
                } catch (Exception e) {
                    if (reward != null) {
                        AdvertiserWorker.this.postRewardEarnFailEvent(sessionReward, "Failed to save session: ", campaignId);
                    }
                    Logger.debug(AdvertiserWorker.this.TAG, e, "{0}", "Failed to save session: ");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bee7.sdk.common.AbstractWorker
    public AdvertiserConfiguration fetchNewConfig(AdvertiserConfiguration oldConfig) throws Exception {
        try {
            return (AdvertiserConfiguration) super.fetchNewConfig(oldConfig);
        } catch (AdvertiserBackendCommunication.RejectedException e) {
            Logger.debug(this.TAG, "Rejected by backend", new Object[0]);
            this.stateStore.saveRejectedStatus(true);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bee7.sdk.common.AbstractWorker
    public JSONObject fetchConfig(AdvertiserConfiguration oldConfig) throws Exception {
        long lastConfigTimestamp = oldConfig == null ? 0L : oldConfig.getConfigurationTimestamp();
        String storeId = Utils.getStoreId(getContext());
        return this.backendCommunication.fetchConfig(getAdvertisingId(), lastConfigTimestamp, false, storeId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bee7.sdk.common.AbstractWorker
    public AdvertiserConfiguration createConfig(JSONObject configJ, long fetchTimestamp) throws Exception {
        return new AdvertiserConfiguration(getContext(), configJ, fetchTimestamp);
    }

    @Override // com.bee7.sdk.common.AbstractWorker
    public String getAdvertisingId() {
        return super.getAdvertisingId();
    }

    public void postClaimReward(final int points, final String publisherId, final String publisherStartUrl, TaskFeedback<Void> feedback) {
        final HandlerTaskFeedbackWrapper<Void> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.advertiser.AdvertiserWorker.3
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(AdvertiserWorker.this.TAG, "Claiming reward in publisher {0} with points {1}...", publisherId, Integer.valueOf(points));
                feedbackWrapper.onStart();
                try {
                    AdvertiserWorker.this.claimReward(points, publisherId, publisherStartUrl);
                    Logger.debug(AdvertiserWorker.this.TAG, "Claimed reward", new Object[0]);
                    feedbackWrapper.onFinish(null);
                } catch (Exception e) {
                    Logger.debug(AdvertiserWorker.this.TAG, e, "Error claiming reward", new Object[0]);
                    feedbackWrapper.onError(e);
                }
            }
        });
    }

    protected void claimReward(int points, String publisherId, String publisherStartUrl) throws ActivityNotFoundException {
        ClaimData data = prepareClaimData(points, publisherId);
        String dataS = data.toJson().toString();
        String dataE = Utils.encodeToBase64(dataS);
        String url = publisherStartUrl + "?" + ClaimData.URI_QUERY_FIELD + Constants.RequestParameters.EQUAL + dataE;
        try {
            Utils.openApp(getContext(), publisherId, url);
        } catch (Exception e) {
            Logger.debug(this.TAG, e, "Failed to open url.", new Object[0]);
        }
    }

    protected ClaimData prepareClaimData(int points, String publisherId) {
        String appId = getContext().getPackageName();
        ClaimData data = new ClaimData(appId, publisherId, points);
        return data;
    }

    public void postRewardEarnFailEvent(final Reward reward, final String reason, final long campaignId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.advertiser.AdvertiserWorker.4
            @Override // java.lang.Runnable
            public void run() {
                AdvertiserWorker.this.trackingEventHelper.addAdvertiserRewardEarnFail(reward, reason, campaignId);
            }
        });
    }

    public void postRewardEarnEvent(final Reward reward, final long campaignId) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.advertiser.AdvertiserWorker.5
            @Override // java.lang.Runnable
            public void run() {
                AdvertiserWorker.this.trackingEventHelper.addAdvertiserRewardEarn(reward, campaignId);
            }
        });
    }

    public void postAppSessionEvent(final String pubAppId, final long startTime, final long endTime) {
        if (startTime == 0) {
            Logger.debug(this.TAG, "Failed to fire app session event because start was not marked.", new Object[0]);
        } else {
            this.executor.post(new Runnable() { // from class: com.bee7.sdk.advertiser.AdvertiserWorker.6
                @Override // java.lang.Runnable
                public void run() {
                    AdvertiserWorker.this.trackingEventHelper.addAdvertiserAppSession(pubAppId, startTime, endTime);
                }
            });
        }
    }

    public boolean isRejected() {
        return this.rejected;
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
                TrackingEvent te = new TrackingEvent(network, Utils.isRooted(), System.currentTimeMillis(), AbstractConfiguration.EventsGroup.GMS.toString(), TrackingEventHelper.EventType.CLIENT_GMS_FAILED.toString(), Utils.getPlatform(), "unknown", "", getContext().getPackageName(), "", "", "", getContext().getPackageName(), appV, "5.0.4", Build.VERSION.RELEASE, Build.MODEL, String.valueOf(errorCode), "", 0L, 0L, "", "", 0L, -1, -1, -1, -1, "", "");
                te.setSequenceNumber(Long.valueOf(System.currentTimeMillis()));
                ArrayList<TrackingEvent> tes = new ArrayList<>(1);
                tes.add(te);
                AdvertiserBackendCommunication abc = new AdvertiserBackendCommunication(getContext(), getApiKey(), getUserAgent(), false);
                try {
                    abc.sendTrackingEvents(tes, "unknown", TrackingEventHelper.AppType.ADVERTISER.toString(), false, Utils.getStoreId(getContext()));
                    getContext().getSharedPreferences(PREF_GMS_EVENT, 0).edit().putLong("LAST_EVENT_TS", System.currentTimeMillis()).commit();
                } catch (Exception e2) {
                    Logger.debug(this.TAG, e2, "Failed to send gms failed event", new Object[0]);
                }
            }
        }
    }

    @Override // com.bee7.sdk.common.AbstractWorker
    public String getUserAgent() {
        return this.USER_AGENT + " Bee7Advertiser/5.0.4";
    }
}
