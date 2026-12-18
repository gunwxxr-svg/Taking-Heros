package com.bee7.sdk.common.event;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.bee7.sdk.common.AbstractBackendCommunication;
import com.bee7.sdk.common.AbstractConfiguration;
import com.bee7.sdk.common.AbstractDatabase;
import com.bee7.sdk.common.AbstractStateStore;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.common.db.DatabaseExecuteCallback;
import com.bee7.sdk.common.util.Utils;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TrackingEventHelper {
    private static final int EVENTS_MAX_SIZE = 100;
    private static final String PREF_EVENT_CONF = "bee7EventPref";
    private static final String PREF_EVENT_PT_KEY = "bee7EventPrefPtKey";
    private static final String TAG = null;
    private Set<AbstractConfiguration.EventsGroup> activeGroupIds;
    private String advertiserId;
    private final String advertisingId;
    private String appId;
    private String appVersion;
    private final AbstractBackendCommunication backendCommunication;
    private final Context context;
    private final AbstractDatabase database;
    private boolean eventsEnabled;
    private int eventsIntervalSeconds;
    private String publisherId;
    private String reportingId;
    private String sdkVersion;
    private final AbstractStateStore stateStore;
    private int eventsBatchSize = 100;
    private AppType appType = AppType.NONE;
    private final boolean rooted = Utils.isRooted();

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/event/TrackingEventHelper;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/event/TrackingEventHelper;-><clinit>()V");
            safedk_TrackingEventHelper_clinit_db748d412a815e3d593959e0b53def57();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/event/TrackingEventHelper;-><clinit>()V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class AppType {
        private static final /* synthetic */ AppType[] $VALUES = null;
        public static final AppType ADVERTISER = null;
        public static final AppType NONE = null;
        public static final AppType PUBLISHER = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/event/TrackingEventHelper$AppType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/event/TrackingEventHelper$AppType;-><clinit>()V");
            safedk_TrackingEventHelper$AppType_clinit_a1536ea35d92bfa0e33e5eed582b17e2();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/event/TrackingEventHelper$AppType;-><clinit>()V");
        }

        private AppType(String str, int i) {
            super(str, i);
        }

        public static AppType valueOf(String name) {
            return (AppType) Enum.valueOf(AppType.class, name);
        }

        public static AppType[] values() {
            return (AppType[]) $VALUES.clone();
        }

        static void safedk_TrackingEventHelper$AppType_clinit_a1536ea35d92bfa0e33e5eed582b17e2() {
            NONE = new AppType(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0);
            ADVERTISER = new AppType("ADVERTISER", 1);
            PUBLISHER = new AppType("PUBLISHER", 2);
            $VALUES = new AppType[]{NONE, ADVERTISER, PUBLISHER};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class EventType {
        private static final /* synthetic */ EventType[] $VALUES = null;
        public static final EventType BANNER_NOTIFICATION_ACTION = null;
        public static final EventType CLICK_EXTERNAL = null;
        public static final EventType CLICK_URL_FAILED = null;
        public static final EventType CLIENT_ADVERTISER_SESSION = null;
        public static final EventType CLIENT_CLAIM = null;
        public static final EventType CLIENT_CLAIM_FAILED = null;
        public static final EventType CLIENT_EARN = null;
        public static final EventType CLIENT_EARN_FAILED = null;
        public static final EventType CLIENT_GMS_FAILED = null;
        public static final EventType CLIENT_PUBLISHER_SESSION = null;
        public static final EventType CLIENT_SERVICE_CREATE_FAILED = null;
        public static final EventType CLIENT_SERVICE_EARN = null;
        public static final EventType CLIENT_SERVICE_FAILED = null;
        public static final EventType CLIENT_SERVICE_NOTIFICATION = null;
        public static final EventType CLIENT_SERVICE_PROC_FAILED = null;
        public static final EventType IMPRESSION = null;
        public static final EventType IMPRESSION_APP = null;
        public static final EventType IMPRESSION_EXTERNAL = null;
        public static final EventType IMPRESSION_GW = null;
        public static final EventType IMPRESSION_GW_BUTTON = null;
        public static final EventType IMPRESSION_GW_CLOSE = null;
        public static final EventType OPEN = null;
        public static final EventType REENGAGEMENT_CONNECT_FAILED = null;
        public static final EventType REENGAGEMENT_CONNECT_SUCCEEDED = null;
        public static final EventType REENGAGEMENT_CONNECT_SWITCH = null;
        public static final EventType REENGAGEMENT_CONNECT_TRY = null;
        public static final EventType REENGAGEMENT_DISABLED = null;
        public static final EventType REENGAGEMENT_ENABLED = null;
        public static final EventType REENGAGEMENT_WHITELIST_FILE = null;
        public static final EventType VIDEO_AD_LOAD_REQUESTED = null;
        public static final EventType VIDEO_AD_PART_VIEW_COMPLETED = null;
        public static final EventType VIDEO_AD_VIEW_COMPLETED = null;
        public static final EventType VIDEO_PREQUALIFICATION_CLOSED = null;
        public static final EventType VIDEO_PREQUALIFICATION_FAILED = null;
        public static final EventType VIDEO_PREQUALIFICATION_FULLSCREEN = null;
        public static final EventType VIDEO_PREQUALIFICATION_MUTE = null;
        public static final EventType VIDEO_PREQUALIFICATION_PAUSED = null;
        public static final EventType VIDEO_PREQUALIFICATION_REPLAY = null;
        public static final EventType VIDEO_PREQUALIFICATION_START = null;
        public static final EventType VIDEO_PREQUALIFICATION_WATCHED = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/event/TrackingEventHelper$EventType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/event/TrackingEventHelper$EventType;-><clinit>()V");
            safedk_TrackingEventHelper$EventType_clinit_95ffaca7506d5ee1e82dfdf9de203f26();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/event/TrackingEventHelper$EventType;-><clinit>()V");
        }

        private EventType(String str, int i) {
            super(str, i);
        }

        public static EventType valueOf(String name) {
            return (EventType) Enum.valueOf(EventType.class, name);
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static void safedk_TrackingEventHelper$EventType_clinit_95ffaca7506d5ee1e82dfdf9de203f26() {
            CLIENT_EARN = new EventType("CLIENT_EARN", 0);
            CLIENT_EARN_FAILED = new EventType("CLIENT_EARN_FAILED", 1);
            CLIENT_CLAIM = new EventType("CLIENT_CLAIM", 2);
            CLIENT_CLAIM_FAILED = new EventType("CLIENT_CLAIM_FAILED", 3);
            CLIENT_SERVICE_CREATE_FAILED = new EventType("CLIENT_SERVICE_CREATE_FAILED", 4);
            CLIENT_SERVICE_FAILED = new EventType("CLIENT_SERVICE_FAILED", 5);
            IMPRESSION = new EventType("IMPRESSION", 6);
            IMPRESSION_GW = new EventType("IMPRESSION_GW", 7);
            IMPRESSION_GW_CLOSE = new EventType("IMPRESSION_GW_CLOSE", 8);
            IMPRESSION_GW_BUTTON = new EventType("IMPRESSION_GW_BUTTON", 9);
            IMPRESSION_APP = new EventType("IMPRESSION_APP", 10);
            OPEN = new EventType("OPEN", 11);
            CLICK_URL_FAILED = new EventType("CLICK_URL_FAILED", 12);
            CLIENT_GMS_FAILED = new EventType("CLIENT_GMS_FAILED", 13);
            CLIENT_ADVERTISER_SESSION = new EventType("CLIENT_ADVERTISER_SESSION", 14);
            CLIENT_PUBLISHER_SESSION = new EventType("CLIENT_PUBLISHER_SESSION", 15);
            VIDEO_PREQUALIFICATION_WATCHED = new EventType("VIDEO_PREQUALIFICATION_WATCHED", 16);
            VIDEO_PREQUALIFICATION_START = new EventType("VIDEO_PREQUALIFICATION_START", 17);
            VIDEO_PREQUALIFICATION_FAILED = new EventType("VIDEO_PREQUALIFICATION_FAILED", 18);
            VIDEO_PREQUALIFICATION_MUTE = new EventType("VIDEO_PREQUALIFICATION_MUTE", 19);
            VIDEO_PREQUALIFICATION_FULLSCREEN = new EventType("VIDEO_PREQUALIFICATION_FULLSCREEN", 20);
            VIDEO_PREQUALIFICATION_REPLAY = new EventType("VIDEO_PREQUALIFICATION_REPLAY", 21);
            BANNER_NOTIFICATION_ACTION = new EventType("BANNER_NOTIFICATION_ACTION", 22);
            CLIENT_SERVICE_EARN = new EventType("CLIENT_SERVICE_EARN", 23);
            REENGAGEMENT_CONNECT_FAILED = new EventType("REENGAGEMENT_CONNECT_FAILED", 24);
            CLIENT_SERVICE_NOTIFICATION = new EventType("CLIENT_SERVICE_NOTIFICATION", 25);
            REENGAGEMENT_CONNECT_TRY = new EventType("REENGAGEMENT_CONNECT_TRY", 26);
            REENGAGEMENT_CONNECT_SUCCEEDED = new EventType("REENGAGEMENT_CONNECT_SUCCEEDED", 27);
            REENGAGEMENT_CONNECT_SWITCH = new EventType("REENGAGEMENT_CONNECT_SWITCH", 28);
            CLIENT_SERVICE_PROC_FAILED = new EventType("CLIENT_SERVICE_PROC_FAILED", 29);
            REENGAGEMENT_ENABLED = new EventType("REENGAGEMENT_ENABLED", 30);
            REENGAGEMENT_DISABLED = new EventType("REENGAGEMENT_DISABLED", 31);
            REENGAGEMENT_WHITELIST_FILE = new EventType("REENGAGEMENT_WHITELIST_FILE", 32);
            VIDEO_PREQUALIFICATION_CLOSED = new EventType("VIDEO_PREQUALIFICATION_CLOSED", 33);
            VIDEO_PREQUALIFICATION_PAUSED = new EventType("VIDEO_PREQUALIFICATION_PAUSED", 34);
            VIDEO_AD_LOAD_REQUESTED = new EventType("VIDEO_AD_LOAD_REQUESTED", 35);
            VIDEO_AD_VIEW_COMPLETED = new EventType("VIDEO_AD_VIEW_COMPLETED", 36);
            VIDEO_AD_PART_VIEW_COMPLETED = new EventType("VIDEO_AD_PART_VIEW_COMPLETED", 37);
            IMPRESSION_EXTERNAL = new EventType("IMPRESSION_EXTERNAL", 38);
            CLICK_EXTERNAL = new EventType("CLICK_EXTERNAL", 39);
            $VALUES = new EventType[]{CLIENT_EARN, CLIENT_EARN_FAILED, CLIENT_CLAIM, CLIENT_CLAIM_FAILED, CLIENT_SERVICE_CREATE_FAILED, CLIENT_SERVICE_FAILED, IMPRESSION, IMPRESSION_GW, IMPRESSION_GW_CLOSE, IMPRESSION_GW_BUTTON, IMPRESSION_APP, OPEN, CLICK_URL_FAILED, CLIENT_GMS_FAILED, CLIENT_ADVERTISER_SESSION, CLIENT_PUBLISHER_SESSION, VIDEO_PREQUALIFICATION_WATCHED, VIDEO_PREQUALIFICATION_START, VIDEO_PREQUALIFICATION_FAILED, VIDEO_PREQUALIFICATION_MUTE, VIDEO_PREQUALIFICATION_FULLSCREEN, VIDEO_PREQUALIFICATION_REPLAY, BANNER_NOTIFICATION_ACTION, CLIENT_SERVICE_EARN, REENGAGEMENT_CONNECT_FAILED, CLIENT_SERVICE_NOTIFICATION, REENGAGEMENT_CONNECT_TRY, REENGAGEMENT_CONNECT_SUCCEEDED, REENGAGEMENT_CONNECT_SWITCH, CLIENT_SERVICE_PROC_FAILED, REENGAGEMENT_ENABLED, REENGAGEMENT_DISABLED, REENGAGEMENT_WHITELIST_FILE, VIDEO_PREQUALIFICATION_CLOSED, VIDEO_PREQUALIFICATION_PAUSED, VIDEO_AD_LOAD_REQUESTED, VIDEO_AD_VIEW_COMPLETED, VIDEO_AD_PART_VIEW_COMPLETED, IMPRESSION_EXTERNAL, CLICK_EXTERNAL};
        }
    }

    static void safedk_TrackingEventHelper_clinit_db748d412a815e3d593959e0b53def57() {
        TAG = TrackingEventHelper.class.getName();
    }

    public TrackingEventHelper(Context context, AbstractDatabase database, AbstractBackendCommunication backendCommunication, AbstractStateStore stateStore, String advertisingId) {
        this.context = context;
        this.database = database;
        this.backendCommunication = backendCommunication;
        this.stateStore = stateStore;
        this.advertisingId = advertisingId;
        try {
            this.appVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "Failed to get app version" + e.getMessage(), new Object[0]);
        }
        this.sdkVersion = "5.0.4";
    }

    public void setActiveGroupIds(Set<AbstractConfiguration.EventsGroup> activeGroupIds) {
        this.activeGroupIds = activeGroupIds;
    }

    public void setEventsIntervalSeconds(int eventsIntervalSeconds) {
        this.eventsIntervalSeconds = eventsIntervalSeconds;
    }

    public void setEventsEnabled(boolean eventsEnabled) {
        this.eventsEnabled = eventsEnabled;
    }

    public void setEventsBatchSize(int eventsBatchSize) {
        this.eventsBatchSize = eventsBatchSize;
    }

    public void setReportingId(String reportingId) {
        this.reportingId = reportingId;
    }

    public void setAdvertiserId(String advertiserId) {
        this.advertiserId = advertiserId;
        this.appType = AppType.ADVERTISER;
        this.appId = advertiserId;
    }

    public void setPublisherId(String publisherId) {
        this.publisherId = publisherId;
        this.appType = AppType.PUBLISHER;
        this.appId = publisherId;
    }

    public void addAdvertiserRewardEarn(Reward reward, long campaignId) {
        addEvent(EventType.CLIENT_EARN.toString(), AbstractConfiguration.EventsGroup.REWARD, reward.getAppId(), this.advertiserId, 0L, reward.getBee7Points(), "", 0L, "", campaignId, "", "", -1, -1, -1, -1, "", "");
    }

    public void addAdvertiserRewardEarnFail(Reward reward, String reason, long campaignId) {
        addEvent(EventType.CLIENT_EARN_FAILED.toString(), AbstractConfiguration.EventsGroup.REWARD, reward.getAppId(), this.advertiserId, 0L, reward.getBee7Points(), reason, 0L, "", campaignId, "", "", -1, -1, -1, -1, "", "");
    }

    public void addAdvertiserAppSession(String pubAppId, long startTime, long endTime) {
        addEvent(EventType.CLIENT_ADVERTISER_SESSION.toString(), AbstractConfiguration.EventsGroup.ADVERTISER_SESSION, pubAppId, this.advertiserId, endTime, 0, "", startTime, "", 0L, "", "", -1, -1, -1, -1, "", "");
    }

    public void addPublisherRewardClaimed(Reward reward, boolean isFallback) {
        addEvent(EventType.CLIENT_CLAIM.toString(), AbstractConfiguration.EventsGroup.REWARD, this.publisherId, reward.getAppId(), 0L, reward.getBee7Points(), String.valueOf(isFallback), reward.isHidden() ? 1 : 0, "", reward.getCampaignId(), "", "", -1, -1, -1, -1, "", "");
    }

    public void addPublisherRewardClaimedFail(Reward reward, String reason) {
        addEvent(EventType.CLIENT_CLAIM_FAILED.toString(), AbstractConfiguration.EventsGroup.REWARD, this.publisherId, reward != null ? reward.getAppId() : "", 0L, reward != null ? reward.getBee7Points() : 0, reason, 0L, "", reward != null ? reward.getCampaignId() : 0L, "", "", -1, -1, -1, -1, "", "");
    }

    public void addPublisherImpression(String advertiserId, long position, long res, String servingId, long campaignId, String videoButtonImpression) {
        addEvent(EventType.IMPRESSION.toString(), AbstractConfiguration.EventsGroup.OFFERING, this.publisherId, advertiserId, res, 0, videoButtonImpression, position, servingId, campaignId, "", "", -1, -1, -1, -1, "", "");
    }

    public void addPublisherImpression(String advertiserId, int positionX, int positionY, long res, String servingId, long campaignId, String videoButtonImpression, int lo, int lu, double score, double adjScore, String data, String adUnitId) {
        addEvent(EventType.IMPRESSION.toString(), AbstractConfiguration.EventsGroup.OFFERING, this.publisherId, advertiserId, res, 0, videoButtonImpression, 0L, servingId, campaignId, String.valueOf(score), String.valueOf(adjScore), lo, lu, positionX, positionY, data, adUnitId);
    }

    public void addVideoWatchedEvent(String advertiserId, int watchedProgress, long rewardGiven, String adUnitId, String servingId, long campaignId) {
        addEvent(EventType.VIDEO_PREQUALIFICATION_WATCHED.toString(), AbstractConfiguration.EventsGroup.VIDEO_PREQUALIFICATION, this.publisherId, advertiserId, rewardGiven, 0, "", watchedProgress, servingId, campaignId, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addVideoStartEvent(String appId, String adUnitId, String servingId, long campaignId) {
        addEvent(EventType.VIDEO_PREQUALIFICATION_START.toString(), AbstractConfiguration.EventsGroup.VIDEO_PREQUALIFICATION_EXTRAS, this.publisherId, appId, 0L, 0, "", 0L, servingId, campaignId, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addVideoFailedEvent(String appId, String error, String adUnitId, boolean disabled, String servingId, long campaignId) {
        addEvent(EventType.VIDEO_PREQUALIFICATION_FAILED.toString(), AbstractConfiguration.EventsGroup.VIDEO_PREQUALIFICATION_EXTRAS, this.publisherId, appId, 0L, disabled ? 1 : 0, error, 0L, servingId, campaignId, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addVideoMuteEvent(String appId, boolean mute, String adUnitId, String servingId, long campaignId) {
        addEvent(EventType.VIDEO_PREQUALIFICATION_MUTE.toString(), AbstractConfiguration.EventsGroup.VIDEO_PREQUALIFICATION_EXTRAS, this.publisherId, appId, 0L, 0, "", mute ? 1L : 0L, servingId, campaignId, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addVideoFullscreenEvent(String appId, String adUnitId, String servingId, long campaignId) {
        addEvent(EventType.VIDEO_PREQUALIFICATION_FULLSCREEN.toString(), AbstractConfiguration.EventsGroup.VIDEO_PREQUALIFICATION_EXTRAS, this.publisherId, appId, 0L, 0, "", 0L, servingId, campaignId, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addVideoReplayEvent(String appId, String adUnitId, String servingId, long campaignId) {
        addEvent(EventType.VIDEO_PREQUALIFICATION_REPLAY.toString(), AbstractConfiguration.EventsGroup.VIDEO_PREQUALIFICATION_EXTRAS, this.publisherId, appId, 0L, 0, "", 0L, servingId, campaignId, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addVideoPausedEvent(String appId, String adUnitId, String servingId, long campaignId, int watchedProgress) {
        addEvent(EventType.VIDEO_PREQUALIFICATION_PAUSED.toString(), AbstractConfiguration.EventsGroup.VIDEO_PREQUALIFICATION_EXTRAS, this.publisherId, appId, 0L, 0, "", watchedProgress, servingId, campaignId, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addVideoClosedEvent(String appId, String adUnitId, String servingId, long campaignId) {
        addEvent(EventType.VIDEO_PREQUALIFICATION_CLOSED.toString(), AbstractConfiguration.EventsGroup.VIDEO_PREQUALIFICATION_EXTRAS, this.publisherId, appId, 0L, 0, "", 0L, servingId, campaignId, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addPublisherGWImpression(String data, String adUnitId) {
        addEvent(EventType.IMPRESSION_GW.toString(), AbstractConfiguration.EventsGroup.OFFERING_EXTRAS_1, this.publisherId, this.advertiserId, 0L, 0, "", 0L, "", 0L, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addPublisherGWCloseImpression(String adUnitId) {
        addEvent(EventType.IMPRESSION_GW_CLOSE.toString(), AbstractConfiguration.EventsGroup.OFFERING_EXTRAS_2, this.publisherId, this.advertiserId, 0L, 0, "", 0L, "", 0L, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addPublisherGWButtonImpression(String adUnitId) {
        addEvent(EventType.IMPRESSION_GW_BUTTON.toString(), AbstractConfiguration.EventsGroup.OFFERING_EXTRAS_2, this.publisherId, this.advertiserId, 0L, 0, "", 0L, "", 0L, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addPublisherAppImpression() {
        addEvent(EventType.IMPRESSION_APP.toString(), AbstractConfiguration.EventsGroup.OFFERING_EXTRAS_2, this.publisherId, this.advertiserId, 0L, 0, "", 0L, "", 0L, "", "", -1, -1, -1, -1, "", "");
    }

    public void addPublisherGWOpen(String appId, String adUnitId) {
        addEvent(EventType.OPEN.toString(), AbstractConfiguration.EventsGroup.OFFERING_EXTRAS_2, this.publisherId, appId, 0L, 0, "", 0L, "", 0L, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addPublisherGWOpenFromHtml(String appId, String adUnitId) {
        addEvent(EventType.OPEN.toString(), AbstractConfiguration.EventsGroup.OFFERING_EXTRAS_2, this.publisherId, appId, 1L, 0, "", 0L, "", 0L, "", "", -1, -1, -1, -1, "", adUnitId);
    }

    public void addPublisherServiceCreateFail(String reason) {
        addEvent(EventType.CLIENT_SERVICE_CREATE_FAILED.toString(), AbstractConfiguration.EventsGroup.CLIENT_SERVICE, this.publisherId, "", 0L, 0, reason, 0L, "", 0L, "", "", -1, -1, -1, -1, "", "");
    }

    public void addPublisherServiceFail(String reason) {
        addEvent(EventType.CLIENT_SERVICE_FAILED.toString(), AbstractConfiguration.EventsGroup.CLIENT_SERVICE, this.publisherId, "", 0L, 0, reason, 0L, "", 0L, "", "", -1, -1, -1, -1, "", "");
    }

    public void addPublisherClickUrlFail(String appId, String servingId, long campaignId, String reason, int errorCode, String errorMsg, String clickUrl, String adUnitId) {
        addEvent(EventType.CLICK_URL_FAILED.toString(), AbstractConfiguration.EventsGroup.CLICK_URL, this.publisherId, appId, 0L, errorCode, reason, 0L, servingId, campaignId, errorMsg, clickUrl, -1, -1, -1, -1, "", adUnitId);
    }

    public void addPublisherAppSession(long startTime, long endTime, int sessionDurationSec) {
        addEvent(EventType.CLIENT_PUBLISHER_SESSION.toString(), AbstractConfiguration.EventsGroup.PUBLISHER_SESSION, this.publisherId, "", endTime, 0, String.valueOf(sessionDurationSec), startTime, "", 0L, "", "", -1, -1, -1, -1, "", "");
    }

    public void addPublisherAdvertiserAppSession(String advAppId, long startTime, long endTime) {
        addEvent(EventType.CLIENT_ADVERTISER_SESSION.toString(), AbstractConfiguration.EventsGroup.PUBLISHER_SESSION, this.publisherId, advAppId, endTime, 0, "", startTime, "", 0L, "", "", -1, -1, -1, -1, "", "");
    }

    public void addBannerNotificationEvent(int bannerType, int layoutType, int action) {
        addEvent(EventType.BANNER_NOTIFICATION_ACTION.toString(), AbstractConfiguration.EventsGroup.BANNER_NOTIFICATION, this.publisherId, "", 0L, bannerType, String.valueOf(layoutType), action, "", 0L, "", "", -1, -1, -1, -1, "", "");
    }

    public void addVideoAdUnitLoadRequest(String adUnitId) {
        addEvent(EventType.VIDEO_AD_LOAD_REQUESTED.toString(), AbstractConfiguration.EventsGroup.VIDEO_AD_UNIT, this.publisherId, "", 0L, 0, "", 0L, "", 0L, "", "", 0, 0, 0, 0, "", adUnitId);
    }

    public void addVideoAdUnitViewCompleted(String appId, String adUnitId, String servingId, long campaignId) {
        addEvent(EventType.VIDEO_AD_VIEW_COMPLETED.toString(), AbstractConfiguration.EventsGroup.VIDEO_AD_UNIT, this.publisherId, appId, 0L, 0, "", 0L, servingId, campaignId, "", "", 0, 0, 0, 0, "", adUnitId);
    }

    public void addVideoAdUnitPartViewCompleted(String appId, String adUnitId, int mark, String servingId, long campaignId) {
        addEvent(EventType.VIDEO_AD_PART_VIEW_COMPLETED.toString(), AbstractConfiguration.EventsGroup.VIDEO_AD_UNIT, this.publisherId, appId, 0L, mark, "", 0L, servingId, campaignId, "", "", 0, 0, 0, 0, "", adUnitId);
    }

    public void addPublisherExternalImpression(String offerId, int positionX, int positionY, int lo, int lu, String adUnitId) {
        addEvent(EventType.IMPRESSION_EXTERNAL.toString(), AbstractConfiguration.EventsGroup.OFFERING, this.publisherId, "", 0L, 0, offerId, 0L, "", 0L, "", "", lo, lu, positionX, positionY, "", adUnitId);
    }

    public void addPublisherExternalClick(String offerId, int positionX, int positionY, int lo, int lu, String adUnitId) {
        addEvent(EventType.CLICK_EXTERNAL.toString(), AbstractConfiguration.EventsGroup.OFFERING, this.publisherId, "", 0L, 0, offerId, 0L, "", 0L, "", "", lo, lu, positionX, positionY, "", adUnitId);
    }

    private void addEvent(String type, AbstractConfiguration.EventsGroup group, String publisherId, String advertiserId, long p4, int p1, String p2, long p3, String servingId, long campaignId, String p5, String p6, int lo, int lu, int lx, int ly, String data, String adUnitId) {
        if (this.eventsEnabled) {
            if (this.activeGroupIds == null || !this.activeGroupIds.contains(group)) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "Skipping non active event: " + group + ", " + type, new Object[0]);
                return;
            }
            int network = 0;
            if (Utils.isOnline(this.context)) {
                network = Utils.isBroadbandNetwork(this.context) ? 2 : 1;
            }
            try {
                TrackingEvent te = new TrackingEvent(network, this.rooted, System.currentTimeMillis(), group.toString(), type, this.backendCommunication.getPlatform(), this.advertisingId, publisherId, advertiserId, p5, data, this.reportingId, this.appId, this.appVersion, this.sdkVersion, Build.VERSION.RELEASE, Build.MODEL, String.valueOf(p1), p2, p3, p4, p6, servingId, campaignId, lo, lu, lx, ly, adUnitId, getPT(this.context, this.appType != AppType.ADVERTISER, type));
                addEvent(te);
            } catch (Exception e) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "Failed to add event: " + e.getMessage(), new Object[0]);
            }
        }
    }

    private void addEvent(final TrackingEvent te) {
        this.database.executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.bee7.sdk.common.event.TrackingEventHelper.1
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                TrackingEventHelper.this.database.getTrackingEventTable().add(db, te);
                return null;
            }
        });
        com.bee7.sdk.common.util.Logger.debug(TAG, "Added event {0}", te);
    }

    public boolean sendEventsToBackend(boolean force) {
        List<TrackingEvent> list = (List) this.database.executeInTransaction(new DatabaseExecuteCallback<List>() { // from class: com.bee7.sdk.common.event.TrackingEventHelper.2
            @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
            public List doInDatabase(SQLiteDatabase db) {
                return TrackingEventHelper.this.database.getTrackingEventTable().loadAll(db, TrackingEventHelper.this.eventsBatchSize + 1);
            }
        });
        if (list == null) {
            return false;
        }
        int interval = this.eventsIntervalSeconds * 1000;
        if (Utils.isDevBackendEnabled(this.context)) {
            interval = 60000;
        }
        long eventsSendTimestamp = this.stateStore.loadTrackingEventsSendTimestamp();
        if (list.size() >= this.eventsBatchSize || ((long) interval) + eventsSendTimestamp <= System.currentTimeMillis() || force) {
            return sendEvents(list);
        }
        return false;
    }

    private boolean sendEvents(final List<TrackingEvent> events) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Sending events to backend...", new Object[0]);
        if (events.size() == 0) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "Not sending events; no new events", new Object[0]);
            return false;
        }
        final List<TrackingEvent> eventsBatch = events.size() > this.eventsBatchSize ? events.subList(0, this.eventsBatchSize) : events;
        if (com.bee7.sdk.common.util.Logger.isDebugLevel()) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "* Got {0} new events", Integer.valueOf(eventsBatch.size()));
            for (TrackingEvent te : eventsBatch) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "* {0}", te);
            }
        }
        try {
            this.backendCommunication.sendTrackingEvents(eventsBatch, this.advertisingId, this.appType.toString(), false, Utils.getStoreId(this.context));
            boolean zBooleanValue = ((Boolean) this.database.executeInTransaction(new DatabaseExecuteCallback<Boolean>() { // from class: com.bee7.sdk.common.event.TrackingEventHelper.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bee7.sdk.common.db.DatabaseExecuteCallback
                public Boolean doInDatabase(SQLiteDatabase db) {
                    TrackingEventHelper.this.database.getTrackingEventTable().deleteEvents(db, eventsBatch);
                    TrackingEventHelper.this.stateStore.saveTrackingEventsSendTimestamp(System.currentTimeMillis());
                    return events.size() > eventsBatch.size();
                }
            })).booleanValue();
            com.bee7.sdk.common.util.Logger.debug(TAG, "* New events deleted", new Object[0]);
            com.bee7.sdk.common.util.Logger.debug(TAG, "Events sent successfully", new Object[0]);
            return zBooleanValue;
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(TAG, e, "Did not send events to backend", new Object[0]);
            return false;
        }
    }

    public static void storePT(Context ctx, String pt, boolean isPublisher) {
        SharedPreferences.Editor editorEdit = ctx.getSharedPreferences(PREF_EVENT_CONF + (isPublisher ? "_PUB" : "_ADV"), Utils.getMultiProcessPrefMode()).edit();
        if (pt == null) {
            pt = "";
        }
        editorEdit.putString(PREF_EVENT_PT_KEY, pt).commit();
    }

    public static String getPT(Context ctx, String type) {
        return getPT(ctx, true, type);
    }

    public static String getPT(Context ctx, boolean isPublisher, String type) {
        String ptS = ctx.getSharedPreferences(PREF_EVENT_CONF + (isPublisher ? "_PUB" : "_ADV"), Utils.getMultiProcessPrefMode()).getString(PREF_EVENT_PT_KEY, "");
        if (Utils.hasText(ptS)) {
            try {
                JSONObject ptJ = new JSONObject(ptS);
                return ptJ.optString(type, "");
            } catch (JSONException e) {
            }
        }
        return "";
    }
}
