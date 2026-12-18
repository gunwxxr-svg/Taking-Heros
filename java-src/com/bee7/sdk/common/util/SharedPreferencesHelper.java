package com.bee7.sdk.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bee7.sdk.common.NonObfuscatable;
import com.ironsource.sdk.constants.Constants;
import com.my.target.be;
import com.safedk.android.analytics.events.UserDataEvent;
import java.net.URI;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SharedPreferencesHelper implements NonObfuscatable {
    private static final String PREF_APP_SESSION_DATA = "bee7AppSessionData";
    private static final String PREF_CLIENT_SERVICE_EARN_EVENT_TIMESTAMP_CONF_KEY = "url_client_service_earn_event_timestamp";
    private static final String PREF_CLIENT_SERVICE_PROC_FAILED_TIMESTAMP_CONF_KEY = "url_client_service_proc_failed_timestamp";
    private static final String PREF_COM_CONF = "bee7CommunicationConf";
    private static final String PREF_CONNECTED_OFFERS_REPORTED_IDS_CONF_KEY = "connected_offers_reported_ids";
    private static final String PREF_CONN_STATS = "bee7ConnStats";
    private static final String PREF_CUSTOM_NOTIFICATIONS = "bee7CustomNotifications";
    private static final String PREF_CUSTOM_NOTIFICATIONS_DATA = "bee7CustomNotificationsData";
    private static final String PREF_CUSTOM_NOTIFICATIONS_TS = "bee7CustomNotificationsTs";
    private static final String PREF_DEFAULT_HTTP_RETRY_INTERVAL_TIMESTAMP_CONF_KEY = "url_http_retry_interval_timestamp";
    private static final String PREF_DISCONNECTED_OFFERS_REPORTED_IDS_CONF_KEY = "disconnected_offers_reported_ids";
    private static final String PREF_HTTP_FALLBACK_URL_ENABLED_CONF_KEY = "url_http_fallback_enabled";
    private static final String PREF_PROC_CONNECT_FAIL_DATA = "bee7ProcConnectFailData";
    private static final String PREF_PROC_CONNECT_SUCCESS_DATA = "bee7ProcConnectSuccessData";
    private static final String PREF_PROC_CONNECT_SWITCH_DATA = "bee7ProcConnectSwitchData";
    private static final String PREF_PROC_CONNECT_TRY_DATA = "bee7ProcConnectTryData";
    private static final String PREF_PROC_EARN_DATA = "bee7ProcEarnData";
    private static final String PREF_PROC_EVENT_CONF = "bee7ProcEventConf";
    private static final String PREF_PROC_FAIL_DATA = "bee7ProcFailData";
    private static final String PREF_PROC_NOTIFICATION_DATA = "bee7ProcNotificationData";
    private static final String PREF_PROC_PUBLISHER_SESSION_DATA = "bee7ProcPublisherSessionData";
    private static final String PREF_PROC_REWARD_DATA = "bee7ProcRewardData";
    private static final String PREF_PROC_RE_ENABLED_DATA = "bee7ProcReEnabledData";
    private static final String PREF_PROC_SESSION_DATA = "bee7ProcSessionData";
    private static final String PREF_PROC_WHITELIST_DATA = "bee7ProcWhiteListData";
    private static final String PREF_REENGAGE_NOTIFICATIONS = "bee7ReengageNotifications";
    private static final String PREF_REENGAGE_NOTIFICATIONS_DATA = "bee7ReengageNotificationsData";
    private static final String PREF_REENGAGE_NOTIFICATIONS_TS = "bee7ReengageNotificationsTs";
    private static final String PREF_SESSION_END = "bee7SessionEnd";
    private static final String PREF_SESSION_START = "bee7SessionStart";
    private static final String PREF_VIDEO_ENABLED_CONF_KEY = "video_enabled";

    public static void setHttpFallbackUrlEnabled(Context context, boolean enable) {
        context.getSharedPreferences(PREF_COM_CONF, Utils.getMultiProcessPrefMode()).edit().putBoolean(PREF_HTTP_FALLBACK_URL_ENABLED_CONF_KEY, enable).commit();
    }

    public static boolean isHttpFallbackUrlEnabled(Context context) {
        return context.getSharedPreferences(PREF_COM_CONF, Utils.getMultiProcessPrefMode()).getBoolean(PREF_HTTP_FALLBACK_URL_ENABLED_CONF_KEY, false);
    }

    public static void saveDefaultHttpRetryIntervalTimestamp(Context context) {
        context.getSharedPreferences(PREF_COM_CONF, Utils.getMultiProcessPrefMode()).edit().putLong(PREF_DEFAULT_HTTP_RETRY_INTERVAL_TIMESTAMP_CONF_KEY, System.currentTimeMillis()).commit();
    }

    public static long getDefaultHttpRetryIntervalTimestamp(Context context) {
        return context.getSharedPreferences(PREF_COM_CONF, Utils.getMultiProcessPrefMode()).getLong(PREF_DEFAULT_HTTP_RETRY_INTERVAL_TIMESTAMP_CONF_KEY, 0L);
    }

    public static String getConnectedOfferReportedId(Context context, String id, String defValue) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_COM_CONF, 0);
        Set<String> idsSet = getStringSet(sharedPreferences, PREF_CONNECTED_OFFERS_REPORTED_IDS_CONF_KEY, new HashSet());
        return idsSet.contains(id) ? id : defValue;
    }

    public static String getDisconnectedOfferReportedId(Context context, String id, String defValue) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_COM_CONF, 0);
        Set<String> idsSet = getStringSet(sharedPreferences, PREF_DISCONNECTED_OFFERS_REPORTED_IDS_CONF_KEY, new HashSet());
        return idsSet.contains(id) ? id : defValue;
    }

    public static void saveConnectedOfferReportedId(Context context, String id) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_COM_CONF, 0);
        Set<String> idsSet = getStringSet(sharedPreferences, PREF_CONNECTED_OFFERS_REPORTED_IDS_CONF_KEY, new HashSet());
        if (!idsSet.contains(id)) {
            idsSet.add(id);
            putStringSet(sharedPreferences.edit(), PREF_CONNECTED_OFFERS_REPORTED_IDS_CONF_KEY, idsSet);
        }
    }

    public static void saveDisconnectedOfferReportedId(Context context, String id) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_COM_CONF, 0);
        Set<String> idsSet = getStringSet(sharedPreferences, PREF_DISCONNECTED_OFFERS_REPORTED_IDS_CONF_KEY, new HashSet());
        if (!idsSet.contains(id)) {
            idsSet.add(id);
            putStringSet(sharedPreferences.edit(), PREF_DISCONNECTED_OFFERS_REPORTED_IDS_CONF_KEY, idsSet);
        }
    }

    private static Set<String> getStringSet(SharedPreferences sharedPreferences, String key, Set<String> defValue) {
        String jsonString = sharedPreferences.getString(key, null);
        if (jsonString != null) {
            try {
                JSONArray jsonArray = new JSONArray(jsonString);
                Set<String> result = new HashSet<>();
                for (int i = 0; i < jsonArray.length(); i++) {
                    result.add(jsonArray.getString(i));
                }
                return result;
            } catch (Exception e) {
                Logger.debug("SharedPreferencesHelper", e, "Exception getting string set: {0}", e.getMessage());
                sharedPreferences.edit().remove(key).apply();
                return defValue;
            }
        }
        return defValue;
    }

    private static void putStringSet(SharedPreferences.Editor editor, String key, Collection<String> value) {
        if (value == null) {
            editor.remove(key).apply();
        } else {
            editor.putString(key, new JSONArray((Collection) value).toString()).apply();
        }
    }

    public static boolean isVideoDisabled(Context context) {
        return context.getSharedPreferences(PREF_COM_CONF, 0).getBoolean(PREF_VIDEO_ENABLED_CONF_KEY, false);
    }

    public static void setVideoDisabled(Context context, boolean videoDisabled) {
        context.getSharedPreferences(PREF_COM_CONF, 0).edit().putBoolean(PREF_VIDEO_ENABLED_CONF_KEY, videoDisabled).commit();
    }

    public static void addProcFailEvent(Context context, String reason) {
        if (context != null && Utils.hasText(reason)) {
            long seqNum = System.currentTimeMillis();
            context.getSharedPreferences(PREF_PROC_FAIL_DATA, 0).edit().putString(String.valueOf(seqNum), reason).commit();
        }
    }

    public static Map<String, ?> getProcFailEventData(Context context) {
        return context.getSharedPreferences(PREF_PROC_FAIL_DATA, 0).getAll();
    }

    public static void clearProcFailEventData(Context context) {
        context.getSharedPreferences(PREF_PROC_FAIL_DATA, 0).edit().clear().commit();
    }

    public static void addProcEarnData(Context context, String data) {
        context.getSharedPreferences(PREF_PROC_EARN_DATA, 0).edit().putString(String.valueOf(System.currentTimeMillis()), data).commit();
    }

    public static Map<String, ?> getProcEarnEventData(Context context) {
        return context.getSharedPreferences(PREF_PROC_EARN_DATA, 0).getAll();
    }

    public static void clearProcEarnEventData(Context context) {
        context.getSharedPreferences(PREF_PROC_EARN_DATA, 0).edit().clear().commit();
    }

    public static void addProcSessionEventData(Context context, String data) {
        context.getSharedPreferences(PREF_PROC_SESSION_DATA, 0).edit().putString(String.valueOf(System.currentTimeMillis()), data).commit();
    }

    public static Map<String, ?> getProcSessionEventData(Context context) {
        return context.getSharedPreferences(PREF_PROC_SESSION_DATA, 0).getAll();
    }

    public static void clearProcSessionEventData(Context context) {
        context.getSharedPreferences(PREF_PROC_SESSION_DATA, 0).edit().clear().commit();
    }

    public static void saveProcEventSeqNum(Context context, long seqNum) {
        if (context != null) {
            context.getSharedPreferences(PREF_PROC_EVENT_CONF, 0).edit().putLong("seqNum", seqNum).commit();
        }
    }

    public static void addProcPublisherSessionEvent(Context context, String data) {
        context.getSharedPreferences(PREF_PROC_PUBLISHER_SESSION_DATA, 0).edit().putString(String.valueOf(System.currentTimeMillis()), data).commit();
    }

    public static Map<String, ?> getProcPublisherSessionEventData(Context context) {
        return context.getSharedPreferences(PREF_PROC_PUBLISHER_SESSION_DATA, 0).getAll();
    }

    public static void clearProcPublisherSessionEventData(Context context) {
        context.getSharedPreferences(PREF_PROC_PUBLISHER_SESSION_DATA, 0).edit().clear().commit();
    }

    public static long getProcEventSeqNum(Context context) {
        return context == null ? System.currentTimeMillis() : context.getSharedPreferences(PREF_PROC_EVENT_CONF, 0).getLong("seqNum", System.currentTimeMillis());
    }

    public static long getClientServiceSendEventTimestamp(Context context) {
        return context.getSharedPreferences(PREF_COM_CONF, 0).getLong(PREF_CLIENT_SERVICE_EARN_EVENT_TIMESTAMP_CONF_KEY, 0L);
    }

    public static void saveClientServiceSendEventTimestamp(Context context) {
        context.getSharedPreferences(PREF_COM_CONF, 0).edit().putLong(PREF_CLIENT_SERVICE_EARN_EVENT_TIMESTAMP_CONF_KEY, System.currentTimeMillis()).commit();
    }

    public static void addProcConnectFailData(Context context, String data) {
        context.getSharedPreferences(PREF_PROC_CONNECT_FAIL_DATA, 0).edit().putString(String.valueOf(System.currentTimeMillis()), data).commit();
    }

    public static Map<String, ?> getProcConnectFailData(Context context) {
        return context.getSharedPreferences(PREF_PROC_CONNECT_FAIL_DATA, 0).getAll();
    }

    public static void clearProcConnectFailData(Context context) {
        context.getSharedPreferences(PREF_PROC_CONNECT_FAIL_DATA, 0).edit().clear().commit();
    }

    public static void addProcConnectTryData(Context context, String data) {
        context.getSharedPreferences(PREF_PROC_CONNECT_TRY_DATA, 0).edit().putString(String.valueOf(System.currentTimeMillis()), data).commit();
    }

    public static Map<String, ?> getProcConnectTryData(Context context) {
        return context.getSharedPreferences(PREF_PROC_CONNECT_TRY_DATA, 0).getAll();
    }

    public static void clearProcConnectTryData(Context context) {
        context.getSharedPreferences(PREF_PROC_CONNECT_TRY_DATA, 0).edit().clear().commit();
    }

    public static void addProcConnectSuccessData(Context context, String data) {
        context.getSharedPreferences(PREF_PROC_CONNECT_SUCCESS_DATA, 0).edit().putString(String.valueOf(System.currentTimeMillis()), data).commit();
    }

    public static Map<String, ?> getProcConnectSuccessData(Context context) {
        return context.getSharedPreferences(PREF_PROC_CONNECT_SUCCESS_DATA, 0).getAll();
    }

    public static void clearProcConnectSuccessData(Context context) {
        context.getSharedPreferences(PREF_PROC_CONNECT_SUCCESS_DATA, 0).edit().clear().commit();
    }

    public static void addProcConnectSwitchData(Context context, String data) {
        context.getSharedPreferences(PREF_PROC_CONNECT_SWITCH_DATA, 0).edit().putString(String.valueOf(System.currentTimeMillis()), data).commit();
    }

    public static Map<String, ?> getProcConnectSwitchData(Context context) {
        return context.getSharedPreferences(PREF_PROC_CONNECT_SWITCH_DATA, 0).getAll();
    }

    public static void clearProcConnectSwitchData(Context context) {
        context.getSharedPreferences(PREF_PROC_CONNECT_SWITCH_DATA, 0).edit().clear().commit();
    }

    public static void addProcReEnabledData(Context context, boolean enabled) {
        context.getSharedPreferences(PREF_PROC_RE_ENABLED_DATA, 0).edit().putBoolean(String.valueOf(System.currentTimeMillis()), enabled).commit();
    }

    public static Map<String, ?> getProcReEnabledData(Context context) {
        return context.getSharedPreferences(PREF_PROC_RE_ENABLED_DATA, 0).getAll();
    }

    public static void clearProcReEnabledData(Context context) {
        context.getSharedPreferences(PREF_PROC_RE_ENABLED_DATA, 0).edit().clear().commit();
    }

    public static void addProcWhiteListData(Context context, String data) {
        context.getSharedPreferences(PREF_PROC_WHITELIST_DATA, 0).edit().putString(String.valueOf(System.currentTimeMillis()), data).commit();
    }

    public static Map<String, ?> getProcWhiteListData(Context context) {
        return context.getSharedPreferences(PREF_PROC_WHITELIST_DATA, 0).getAll();
    }

    public static void clearProcWhiteListData(Context context) {
        context.getSharedPreferences(PREF_PROC_WHITELIST_DATA, 0).edit().clear().commit();
    }

    public static void addProcNotificationEventData(Context context, String data) {
        context.getSharedPreferences(PREF_PROC_NOTIFICATION_DATA, 0).edit().putString(String.valueOf(System.currentTimeMillis()), data).commit();
    }

    public static Map<String, ?> getProcNotificationEventData(Context context) {
        return context.getSharedPreferences(PREF_PROC_NOTIFICATION_DATA, 0).getAll();
    }

    public static void clearProcNotificationEventData(Context context) {
        context.getSharedPreferences(PREF_PROC_NOTIFICATION_DATA, 0).edit().clear().commit();
    }

    public static void addProcRewardData(Context context, String data, long ts) {
        context.getSharedPreferences(PREF_PROC_REWARD_DATA, 0).edit().putString(String.valueOf(ts), data).commit();
    }

    public static Map<String, ?> getProcRewardData(Context context) {
        return context.getSharedPreferences(PREF_PROC_REWARD_DATA, 0).getAll();
    }

    public static void removeProcRewardData(Context context, String key) {
        context.getSharedPreferences(PREF_PROC_REWARD_DATA, 0).edit().remove(key).commit();
    }

    public static void clearProcRewardData(Context context) {
        Map<String, ?> data = context.getSharedPreferences(PREF_PROC_REWARD_DATA, 0).getAll();
        if (data != null && !data.isEmpty() && data.size() > 1000) {
            context.getSharedPreferences(PREF_PROC_REWARD_DATA, 0).edit().clear().commit();
        }
    }

    public static void saveConnStat(Context context, URI uri, boolean connected, boolean timeout) {
        JSONObject data;
        if (uri != null) {
            String key = uri.getHost() + "/" + uri.getPath();
            if (context.getSharedPreferences(PREF_CONN_STATS, Utils.getMultiProcessPrefMode()).contains(key)) {
                try {
                    data = new JSONObject(context.getSharedPreferences(PREF_CONN_STATS, Utils.getMultiProcessPrefMode()).getString(key, ""));
                } catch (JSONException e) {
                    data = new JSONObject();
                }
            } else {
                data = new JSONObject();
            }
            int okCnt = data.optInt("connected", 0);
            int timeCnt = data.optInt(be.a.eD, 0);
            int failCnt = data.optInt(Constants.ParametersKeys.FAILED, 0);
            if (connected) {
                okCnt++;
            } else if (timeout) {
                timeCnt++;
            } else {
                failCnt++;
            }
            try {
                data.put("connected", okCnt);
                data.put(be.a.eD, timeCnt);
                data.put(Constants.ParametersKeys.FAILED, failCnt);
                context.getSharedPreferences(PREF_CONN_STATS, Utils.getMultiProcessPrefMode()).edit().putString(key, data.toString()).apply();
            } catch (JSONException e2) {
            }
        }
    }

    public static JSONArray getConnStats(Context context) {
        JSONArray res = new JSONArray();
        Map<String, ?> data = context.getSharedPreferences(PREF_CONN_STATS, Utils.getMultiProcessPrefMode()).getAll();
        if (data != null) {
            for (Map.Entry<String, ?> item : data.entrySet()) {
                try {
                    JSONObject dataJ = new JSONObject((String) item.getValue());
                    dataJ.put(UserDataEvent.a, item.getKey());
                    res.put(dataJ);
                } catch (JSONException e) {
                }
            }
        }
        return res;
    }

    public static long getSessionStopTimestamp(Context context) {
        return context.getSharedPreferences(PREF_APP_SESSION_DATA, 0).getLong(PREF_SESSION_END, 0L);
    }

    public static void saveSessionStopTimestamp(Context context) {
        context.getSharedPreferences(PREF_APP_SESSION_DATA, 0).edit().putLong(PREF_SESSION_END, System.currentTimeMillis()).commit();
    }

    public static void saveSessionStartTimestamp(Context context) {
        context.getSharedPreferences(PREF_APP_SESSION_DATA, 0).edit().putLong(PREF_SESSION_START, System.currentTimeMillis()).commit();
    }

    public static long getSessionStartTimestamp(Context context) {
        return context.getSharedPreferences(PREF_APP_SESSION_DATA, 0).getLong(PREF_SESSION_START, 0L);
    }

    public static JSONArray getPendingIntentAlarmsRequestCodes(Context context) {
        String notificationsString = context.getSharedPreferences(PREF_REENGAGE_NOTIFICATIONS, Utils.getMultiProcessPrefMode()).getString(PREF_REENGAGE_NOTIFICATIONS_DATA, null);
        if (!TextUtils.isEmpty(notificationsString)) {
            try {
                return new JSONArray(notificationsString);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static boolean clearPendingIntentAlarmsRequestCodes(Context context) {
        return context.getSharedPreferences(PREF_REENGAGE_NOTIFICATIONS, Utils.getMultiProcessPrefMode()).edit().remove(PREF_REENGAGE_NOTIFICATIONS_DATA).commit();
    }

    public static boolean savePendingIntentAlarmsRequestCodes(Context context, JSONArray notifications) {
        if (notifications == null) {
            return false;
        }
        context.getSharedPreferences(PREF_REENGAGE_NOTIFICATIONS, Utils.getMultiProcessPrefMode()).edit().putLong(PREF_REENGAGE_NOTIFICATIONS_TS, SystemClock.elapsedRealtime()).commit();
        return context.getSharedPreferences(PREF_REENGAGE_NOTIFICATIONS, Utils.getMultiProcessPrefMode()).edit().putString(PREF_REENGAGE_NOTIFICATIONS_DATA, notifications.toString()).commit();
    }

    public static long getPendingIntentAlarmsRequestTs(Context context) {
        return context.getSharedPreferences(PREF_REENGAGE_NOTIFICATIONS, Utils.getMultiProcessPrefMode()).getLong(PREF_REENGAGE_NOTIFICATIONS_TS, 0L);
    }

    public static JSONArray getPendingCustomNotificationRequests(Context context) {
        String notificationsString = context.getSharedPreferences(PREF_CUSTOM_NOTIFICATIONS, Utils.getMultiProcessPrefMode()).getString(PREF_CUSTOM_NOTIFICATIONS_DATA, null);
        if (!TextUtils.isEmpty(notificationsString)) {
            try {
                return new JSONArray(notificationsString);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static boolean clearPendingCustomNotificationRequests(Context context) {
        return context.getSharedPreferences(PREF_CUSTOM_NOTIFICATIONS, Utils.getMultiProcessPrefMode()).edit().remove(PREF_CUSTOM_NOTIFICATIONS_DATA).commit();
    }

    public static boolean savePendingCustomNotificationRequests(Context context, JSONArray notifications) {
        if (notifications == null) {
            return false;
        }
        context.getSharedPreferences(PREF_CUSTOM_NOTIFICATIONS, Utils.getMultiProcessPrefMode()).edit().putLong(PREF_CUSTOM_NOTIFICATIONS_TS, SystemClock.elapsedRealtime()).commit();
        return context.getSharedPreferences(PREF_CUSTOM_NOTIFICATIONS, Utils.getMultiProcessPrefMode()).edit().putString(PREF_CUSTOM_NOTIFICATIONS_DATA, notifications.toString()).commit();
    }

    public static long getPendingCustomNotificationRequestsTs(Context context) {
        return context.getSharedPreferences(PREF_CUSTOM_NOTIFICATIONS, Utils.getMultiProcessPrefMode()).getLong(PREF_CUSTOM_NOTIFICATIONS_TS, 0L);
    }
}
