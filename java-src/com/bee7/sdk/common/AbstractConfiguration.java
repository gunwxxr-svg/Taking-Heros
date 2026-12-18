package com.bee7.sdk.common;

import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractConfiguration {
    protected static final String HOST_ICON_URL_CDN = "https://cdn.bee7.com";
    protected static final String HOST_ICON_URL_CDN_FALLBACK = "http://cdn.bee7.com";
    protected static final String HOST_ICON_URL_STORAGE = "https://storage.googleapis.com";
    protected static final String HOST_ICON_URL_STORAGE_FALLBACK = "http://stg-proxy.bee7.com";
    private static final String KEY_ACTIVE_EVENT_GROUPS = "activeEventGroups";
    private static final String KEY_CONFIG_TIMESTAMP = "lastResponseTs";
    private static final String KEY_DEFAULT_HTTP_RETRY_INTERVAL_SECONDS = "defaultHttpRetryIntervalSecs";
    private static final String KEY_DISABLED_REASON = "disabledReason";
    private static final String KEY_ENABLED = "enabled";
    private static final String KEY_EVENTS_BATCH_SIZE = "eventsBatchSize";
    private static final String KEY_EVENTS_ENABLED = "eventsEnabled";
    private static final String KEY_EVENTS_INTERVAL_SECONDS = "eventsIntervalSeconds";
    private static final String KEY_EVENTS_URL = "eventsBaseUrl";
    private static final String KEY_LIB_VERSION = "bee7LibVersion";
    private static final String KEY_PASS_THROUGH = "passThrough";
    private static final String KEY_REFRESH_INTERVAL = "refreshInterval";
    private static final String KEY_REFRESH_INTERVAL_DAYS = "refreshIntervalOverrideDays";
    private static final String KEY_REPORTING_ID = "reportingId";
    private final Set<EventsGroup> activeEventGroups;
    private final long configurationTimestamp;
    private final int defaultHttpRetryIntervalSecs;
    private final String disabledReason;
    private final boolean enabled;
    private final String eventsBaseUrl;
    private final int eventsBatchSize;
    private final boolean eventsEnabled;
    private final int eventsIntervalSeconds;
    private final long fetchTimestamp;
    private final String libVersion;
    private final String passThrough;
    private final int refreshIntervalDays;
    private final int refreshIntervalSeconds;
    private final String reportingId;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class RewardStrategy {
        private static final /* synthetic */ RewardStrategy[] $VALUES = null;
        public static final RewardStrategy LOCAL_ASYNC = null;
        public static final RewardStrategy LOCAL_REWARDING_CLICK = null;
        public static final RewardStrategy LOCAL_REWARDING_CLICK_SVC = null;
        public static final RewardStrategy LOCAL_SYNC = null;
        public static final RewardStrategy SERVER_ASYNC = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/AbstractConfiguration$RewardStrategy;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/AbstractConfiguration$RewardStrategy;-><clinit>()V");
            safedk_AbstractConfiguration$RewardStrategy_clinit_b963705f5435a6aea62a84acd04b5a2e();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/AbstractConfiguration$RewardStrategy;-><clinit>()V");
        }

        private RewardStrategy(String str, int i) {
            super(str, i);
        }

        public static RewardStrategy valueOf(String name) {
            return (RewardStrategy) Enum.valueOf(RewardStrategy.class, name);
        }

        public static RewardStrategy[] values() {
            return (RewardStrategy[]) $VALUES.clone();
        }

        static void safedk_AbstractConfiguration$RewardStrategy_clinit_b963705f5435a6aea62a84acd04b5a2e() {
            LOCAL_SYNC = new RewardStrategy("LOCAL_SYNC", 0);
            LOCAL_ASYNC = new RewardStrategy("LOCAL_ASYNC", 1);
            SERVER_ASYNC = new RewardStrategy("SERVER_ASYNC", 2);
            LOCAL_REWARDING_CLICK = new RewardStrategy("LOCAL_REWARDING_CLICK", 3);
            LOCAL_REWARDING_CLICK_SVC = new RewardStrategy("LOCAL_REWARDING_CLICK_SVC", 4);
            $VALUES = new RewardStrategy[]{LOCAL_SYNC, LOCAL_ASYNC, SERVER_ASYNC, LOCAL_REWARDING_CLICK, LOCAL_REWARDING_CLICK_SVC};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class EventsGroup {
        private static final /* synthetic */ EventsGroup[] $VALUES = null;
        public static final EventsGroup ADVERTISER_SESSION = null;
        public static final EventsGroup BANNER_NOTIFICATION = null;
        public static final EventsGroup CLICK_URL = null;
        public static final EventsGroup CLIENT_SERVICE = null;
        public static final EventsGroup GMS = null;
        public static final EventsGroup OFFERING = null;
        public static final EventsGroup OFFERING_EXTRAS_1 = null;
        public static final EventsGroup OFFERING_EXTRAS_2 = null;
        public static final EventsGroup PUBLISHER_SESSION = null;
        public static final EventsGroup REENGAGEMENT = null;
        public static final EventsGroup REENGAGEMENT_EXTRAS = null;
        public static final EventsGroup REWARD = null;
        public static final EventsGroup VIDEO_AD_UNIT = null;
        public static final EventsGroup VIDEO_PREQUALIFICATION = null;
        public static final EventsGroup VIDEO_PREQUALIFICATION_EXTRAS = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/AbstractConfiguration$EventsGroup;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/AbstractConfiguration$EventsGroup;-><clinit>()V");
            safedk_AbstractConfiguration$EventsGroup_clinit_5acc54950e2321c99cfdeadfac088218();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/AbstractConfiguration$EventsGroup;-><clinit>()V");
        }

        private EventsGroup(String str, int i) {
            super(str, i);
        }

        public static EventsGroup valueOf(String name) {
            return (EventsGroup) Enum.valueOf(EventsGroup.class, name);
        }

        public static EventsGroup[] values() {
            return (EventsGroup[]) $VALUES.clone();
        }

        static void safedk_AbstractConfiguration$EventsGroup_clinit_5acc54950e2321c99cfdeadfac088218() {
            REWARD = new EventsGroup("REWARD", 0);
            CLIENT_SERVICE = new EventsGroup("CLIENT_SERVICE", 1);
            OFFERING = new EventsGroup("OFFERING", 2);
            CLICK_URL = new EventsGroup("CLICK_URL", 3);
            GMS = new EventsGroup("GMS", 4);
            PUBLISHER_SESSION = new EventsGroup("PUBLISHER_SESSION", 5);
            ADVERTISER_SESSION = new EventsGroup("ADVERTISER_SESSION", 6);
            VIDEO_PREQUALIFICATION = new EventsGroup("VIDEO_PREQUALIFICATION", 7);
            VIDEO_PREQUALIFICATION_EXTRAS = new EventsGroup("VIDEO_PREQUALIFICATION_EXTRAS", 8);
            BANNER_NOTIFICATION = new EventsGroup("BANNER_NOTIFICATION", 9);
            OFFERING_EXTRAS_1 = new EventsGroup("OFFERING_EXTRAS_1", 10);
            OFFERING_EXTRAS_2 = new EventsGroup("OFFERING_EXTRAS_2", 11);
            REENGAGEMENT = new EventsGroup("REENGAGEMENT", 12);
            REENGAGEMENT_EXTRAS = new EventsGroup("REENGAGEMENT_EXTRAS", 13);
            VIDEO_AD_UNIT = new EventsGroup("VIDEO_AD_UNIT", 14);
            $VALUES = new EventsGroup[]{REWARD, CLIENT_SERVICE, OFFERING, CLICK_URL, GMS, PUBLISHER_SESSION, ADVERTISER_SESSION, VIDEO_PREQUALIFICATION, VIDEO_PREQUALIFICATION_EXTRAS, BANNER_NOTIFICATION, OFFERING_EXTRAS_1, OFFERING_EXTRAS_2, REENGAGEMENT, REENGAGEMENT_EXTRAS, VIDEO_AD_UNIT};
        }
    }

    public AbstractConfiguration(JSONObject configJ, long fetchTimestamp) throws JSONException {
        this.fetchTimestamp = fetchTimestamp;
        this.enabled = configJ.getBoolean("enabled");
        this.configurationTimestamp = configJ.getLong(KEY_CONFIG_TIMESTAMP);
        this.refreshIntervalSeconds = configJ.getInt(KEY_REFRESH_INTERVAL);
        this.refreshIntervalDays = configJ.optInt(KEY_REFRESH_INTERVAL_DAYS, 0);
        this.eventsIntervalSeconds = configJ.optInt(KEY_EVENTS_INTERVAL_SECONDS, 60);
        this.eventsEnabled = configJ.optBoolean(KEY_EVENTS_ENABLED, false);
        this.eventsBatchSize = configJ.optInt(KEY_EVENTS_BATCH_SIZE, 100);
        this.defaultHttpRetryIntervalSecs = configJ.optInt(KEY_DEFAULT_HTTP_RETRY_INTERVAL_SECONDS, 86400);
        this.eventsBaseUrl = configJ.optString(KEY_EVENTS_URL, "");
        this.libVersion = configJ.optString(KEY_LIB_VERSION, "");
        Collection<EventsGroup> aeg = new ArrayList<>(1);
        if (this.enabled) {
            List<String> aegS = Utils.convertToStrings(configJ, "activeEventGroups");
            if (aegS != null && !aegS.isEmpty()) {
                for (String eg : aegS) {
                    try {
                        aeg.add(EventsGroup.valueOf(eg));
                    } catch (Exception e) {
                        com.bee7.sdk.common.util.Logger.debug("AbstractConfiguration", "Failed to parse event group:" + eg, new Object[0]);
                    }
                }
            } else if (aeg == null) {
                aeg = new ArrayList<>();
            }
            this.disabledReason = "";
        } else {
            this.disabledReason = configJ.optString(KEY_DISABLED_REASON, "");
        }
        this.activeEventGroups = new HashSet(aeg);
        this.reportingId = configJ.optString("reportingId", "");
        if (configJ.has(KEY_PASS_THROUGH)) {
            JSONObject ptJ = configJ.optJSONObject(KEY_PASS_THROUGH);
            if (ptJ != null) {
                this.passThrough = ptJ.toString();
                return;
            } else {
                this.passThrough = "";
                return;
            }
        }
        this.passThrough = "";
    }

    public long getFetchTimestamp() {
        return this.fetchTimestamp;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public long getConfigurationTimestamp() {
        return this.configurationTimestamp;
    }

    public int getRefreshIntervalSeconds() {
        return this.refreshIntervalSeconds;
    }

    public int getRefreshIntervalDays() {
        return this.refreshIntervalDays;
    }

    public int getEventsIntervalSeconds() {
        return this.eventsIntervalSeconds;
    }

    public boolean isEventsEnabled() {
        return this.eventsEnabled;
    }

    public Set<EventsGroup> getActiveEventGroups() {
        return this.activeEventGroups;
    }

    public int getEventsBatchSize() {
        return this.eventsBatchSize;
    }

    public String getReportingId() {
        return this.reportingId;
    }

    public int getDefaultHttpRetryIntervalSecs() {
        return this.defaultHttpRetryIntervalSecs;
    }

    public String getDisabledReason() {
        return this.disabledReason;
    }

    public String getPassThrough() {
        return this.passThrough;
    }

    public String getEventsBaseUrl() {
        return this.eventsBaseUrl;
    }

    public String getLibVersion() {
        return this.libVersion;
    }

    public static void correctIconsHostUrl(Map<String, URL> iconUrls, boolean isHttpFallbackUrlEnabled) throws MalformedURLException {
        if (iconUrls != null) {
            Set<String> keys = iconUrls.keySet();
            for (String key : keys) {
                String url = iconUrls.get(key).toString();
                boolean changed = false;
                if (url.startsWith(HOST_ICON_URL_STORAGE)) {
                    if (isHttpFallbackUrlEnabled) {
                        url = HOST_ICON_URL_STORAGE_FALLBACK + url.substring(HOST_ICON_URL_STORAGE.length());
                        changed = true;
                    }
                } else if (url.startsWith(HOST_ICON_URL_STORAGE_FALLBACK)) {
                    if (!isHttpFallbackUrlEnabled) {
                        url = HOST_ICON_URL_STORAGE + url.substring(HOST_ICON_URL_STORAGE_FALLBACK.length());
                        changed = true;
                    }
                } else if (url.startsWith(HOST_ICON_URL_CDN) && isHttpFallbackUrlEnabled) {
                    url = HOST_ICON_URL_CDN_FALLBACK + url.substring(HOST_ICON_URL_CDN.length());
                    changed = true;
                }
                if (changed) {
                    iconUrls.put(key, new URL(url));
                }
            }
        }
    }
}
