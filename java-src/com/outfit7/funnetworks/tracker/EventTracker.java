package com.outfit7.funnetworks.tracker;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Pair;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.backup.TalkingBackupAgent;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class EventTracker implements NonObfuscatable, EventListener {
    public static final String PREFS_EVENT_TRACKER_KEY = "prefsEventTrackerKey";
    private static final String PREFS_SESSION_END_CALLED_KEY = "prefsSessionEndCallKey";
    private static final String PREFS_SESSION_END_KEY = "prefsSessionEndKey";
    public static final String PREFS_SESSION_ID_KEY = "prefsSessionIdKey";
    private static final String PREFS_SESSION_START_KEY = "prefsSessionStartKey";
    private static final long SESSION_TIMEOUT = 180000;
    public static final String SHARED_PREF_NEW_SESSION_DEVEL = "prefsEventTrackerDevel";
    private static final String TAG = EventTracker.class.getSimpleName();
    private static final String[] permanentEvents = {BigQueryCommonEventParams.GroupId.Session, "gc", "bee7", BigQueryCommonEventParams.GroupId.AgeGate, "button-click", "purchase", "minigame-start"};
    private final Activity activity;
    private boolean logPurchaseReceipt;
    private final BigQueryTracker tracker;

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridResponse implements NonObfuscatable {
        public List<String> activeEventGroups;
        public String reportingId;

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("(\n").append("  reportingId = " + this.reportingId).append("\n)");
            return sb.toString();
        }
    }

    public EventTracker(Activity activity) {
        this(activity, new BigQueryTracker(activity));
    }

    public EventTracker(Activity activity, BigQueryTracker tracker) {
        this.logPurchaseReceipt = true;
        this.activity = activity;
        this.tracker = tracker;
        Preconditions.checkNotNull(activity, "activity is null");
        Preconditions.checkNotNull(tracker, "tracker is null");
        EventBus.getInstance().addListener(CommonEvents.BILLING_VERIFY_IAP_RESULT, this);
        EventBus.getInstance().addListener(CommonEvents.BILLING_RECEIPT_DATA, this);
        tracker.init();
    }

    public void logEvent(String[] eventKeys, String... params) {
        logEvent(eventKeys[0], eventKeys[1], params);
    }

    public void logEvent(String eventId, String groupId, String... params) {
        logEvent(eventId, groupId, false, params);
    }

    public void logEvent(String eventId, String groupId, boolean force, String... params) {
        BigQueryEvent.Builder builder = new BigQueryEvent.Builder(groupId, eventId);
        if (params != null && params.length % 2 == 0) {
            for (int i = 0; i < params.length / 2; i++) {
                if (params[i * 2].equals("res")) {
                    builder.setElapsedTime(Long.valueOf(params[(i * 2) + 1]));
                }
            }
        }
        if (params != null && params.length % 2 == 0) {
            for (int i2 = 0; i2 < params.length / 2; i2++) {
                if (params[i2 * 2].equals("p1")) {
                    builder.setP1(params[(i2 * 2) + 1]);
                } else if (params[i2 * 2].equals("p2")) {
                    builder.setP2(params[(i2 * 2) + 1]);
                } else if (params[i2 * 2].equals("p3")) {
                    builder.setP3(Long.valueOf(Long.parseLong(params[(i2 * 2) + 1])));
                } else if (params[i2 * 2].equals("p4")) {
                    builder.setP4(Long.valueOf(Long.parseLong(params[(i2 * 2) + 1])));
                } else if (params[i2 * 2].equals("p5")) {
                    builder.setP5(params[(i2 * 2) + 1]);
                } else if (params[i2 * 2].equals("data")) {
                    builder.setCustomData(params[(i2 * 2) + 1]);
                }
            }
        }
        logEvent(builder.build(this.activity), force);
    }

    public void logEvent(BigQueryEvent bqe) {
        logEvent(bqe, false);
    }

    public void logEvent(BigQueryEvent bqe, boolean force) {
        String groupId = bqe.getGroupID();
        this.tracker.addEvent(bqe, force || isGroupIdEnabled(groupId));
        if (groupId.equals(BigQueryCommonEventParams.GroupId.Session) || groupId.equals("purchase")) {
            publishEvents(true, true);
        }
    }

    public void startSession() {
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences(PREFS_EVENT_TRACKER_KEY, 0);
        try {
            sharedPreferences.getLong(PREFS_SESSION_START_KEY, -1L);
        } catch (ClassCastException e) {
            sharedPreferences.edit().remove(PREFS_SESSION_START_KEY).apply();
        }
        try {
            sharedPreferences.getLong(PREFS_SESSION_END_KEY, -1L);
        } catch (ClassCastException e2) {
            sharedPreferences.edit().remove(PREFS_SESSION_END_KEY).apply();
        }
        long startTimestamp = sharedPreferences.getLong(PREFS_SESSION_START_KEY, -1L);
        long endTimestamp = sharedPreferences.getLong(PREFS_SESSION_END_KEY, -1L);
        long currentTimestamp = System.currentTimeMillis();
        if (startTimestamp != -1 && endTimestamp != -1 && currentTimestamp > SESSION_TIMEOUT + endTimestamp && endTimestamp > startTimestamp) {
            long duration = endTimestamp - startTimestamp;
            logEvent(EventTrackerCommonEvents.eventNewSession[0], EventTrackerCommonEvents.eventNewSession[1], "res", String.valueOf(duration));
            int sessionId = sharedPreferences.getInt(PREFS_SESSION_ID_KEY, 0);
            sharedPreferences.edit().putLong(PREFS_SESSION_START_KEY, currentTimestamp).putInt(PREFS_SESSION_ID_KEY, sessionId + 1).apply();
            EventBus.getInstance().fireEvent(-22);
        } else if (startTimestamp == -1 && endTimestamp == -1) {
            logEvent(EventTrackerCommonEvents.eventNewSession[0], EventTrackerCommonEvents.eventNewSession[1], new String[0]);
            EventBus.getInstance().fireEvent(-22);
        }
        if (startTimestamp == -1) {
            sharedPreferences.edit().putLong(PREFS_SESSION_START_KEY, currentTimestamp).apply();
        }
    }

    public void endSession() {
        this.activity.getSharedPreferences(PREFS_EVENT_TRACKER_KEY, 0).edit().putLong(PREFS_SESSION_END_KEY, System.currentTimeMillis()).apply();
    }

    @SuppressLint({"DefaultLocale"})
    public void startSessionDevel(BigQueryTracker bigQueryTracker) {
        Logger.debug(TAG, "startSessionDevel");
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences(SHARED_PREF_NEW_SESSION_DEVEL, 0);
        long startTimestamp = sharedPreferences.getLong(PREFS_SESSION_START_KEY, -1L);
        long endTimestamp = sharedPreferences.getLong(PREFS_SESSION_END_KEY, -1L);
        long currentTimestamp = System.currentTimeMillis();
        Logger.debug(TAG, "startSessionDevel - start: %d, end: %d, curr: %d", Long.valueOf(startTimestamp), Long.valueOf(endTimestamp), Long.valueOf(currentTimestamp));
        if (startTimestamp == -1) {
            newSession(0L, -1L, bigQueryTracker);
        } else if (endTimestamp > startTimestamp && currentTimestamp - endTimestamp > SESSION_TIMEOUT) {
            newSession(endTimestamp - startTimestamp, TimeUnit.MILLISECONDS.toDays(currentTimestamp - endTimestamp), bigQueryTracker);
        }
    }

    @SuppressLint({"DefaultLocale"})
    void newSession(long sessionDuration, long daysSinceLastSession, BigQueryTracker bigQueryTracker) {
        Logger.debug(TAG, "newSession");
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences(SHARED_PREF_NEW_SESSION_DEVEL, 0);
        long sessionId = sharedPreferences.getLong(PREFS_SESSION_ID_KEY, 0L);
        Logger.debug(TAG, "newSessionDevelEvent - duration: %d, sessionId: %d, daysSinceLastSession: %d", Long.valueOf(sessionDuration), Long.valueOf(sessionId), Long.valueOf(daysSinceLastSession));
        BigQueryEvent.Builder builder = BigQueryEvent.Builder.createBuilder(EventTrackerCommonEvents.eventNewSessionDevel[1], EventTrackerCommonEvents.eventNewSessionDevel[0]).setP3(Long.valueOf(daysSinceLastSession));
        if (sessionDuration != 0) {
            builder.setElapsedTime(Long.valueOf(sessionDuration));
        }
        this.activity.getApplicationContext();
        BigQueryEvent bigQueryEvent = builder.build(this.activity.getApplicationContext());
        bigQueryTracker.addEvent(bigQueryEvent, true);
        bigQueryTracker.sendEventsToBackend(true, true);
        sharedPreferences.edit().putLong(PREFS_SESSION_ID_KEY, 1 + sessionId).putLong(PREFS_SESSION_START_KEY, System.currentTimeMillis()).apply();
        EventBus.getInstance().fireEvent(CommonEvents.NEW_SESSION_DEVEL, Long.valueOf(sessionId));
    }

    public void endSessionDevel() {
        endSessionDevel(this.activity.getApplicationContext());
    }

    public static void endSessionDevel(Context context) {
        Logger.debug(TAG, "endSessionDevel");
        context.getSharedPreferences(SHARED_PREF_NEW_SESSION_DEVEL, 0).edit().putLong(PREFS_SESSION_END_KEY, System.currentTimeMillis()).apply();
    }

    @Deprecated
    public static void sessionEndFailSafe(Context context) {
        endSessionDevel(context);
    }

    public void checkAndLogRestoreEvent() {
        SharedPreferences sharedPreferences = this.activity.getApplicationContext().getSharedPreferences("prefs", 0);
        boolean storeBackup = sharedPreferences.getBoolean(TalkingBackupAgent.STORE_BACKUP_PREFERENCE_KEY, false);
        if (storeBackup) {
            logEvent("restore", "ruid", true, new String[0]);
            sharedPreferences.edit().remove(TalkingBackupAgent.STORE_BACKUP_PREFERENCE_KEY).apply();
            Logger.debug(TAG, "Restore - removing \"storeBackup\" key from shared preferences");
        }
    }

    public void publishEvents() {
        publishEvents(false, true);
    }

    public void publishEvents(boolean forceNotEnough, boolean forceNoGrid) {
        this.tracker.sendEventsToBackend(forceNotEnough, forceNoGrid);
    }

    private boolean isGroupIdEnabled(String groupId) {
        ApplicationInfo applicationInfo = this.activity.getApplicationInfo();
        int i = applicationInfo.flags & 2;
        applicationInfo.flags = i;
        if (i == 0 && !Arrays.asList(permanentEvents).contains(groupId)) {
            try {
                GridResponse gridResponse = (GridResponse) Util.JSONToObj(this.activity, GridManager.FILE_JSON_RESPONSE, GridResponse.class);
                if (gridResponse != null && gridResponse.activeEventGroups != null && gridResponse.activeEventGroups.contains(groupId)) {
                    return true;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return false;
        }
        return true;
    }

    public void setLogPurchaseReceipt(boolean logPurchaseReceipt) {
        this.logPurchaseReceipt = logPurchaseReceipt;
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        if (eventId == -203) {
            String[] strArr = EventTrackerCommonEvents.eventVerification;
            String[] strArr2 = new String[2];
            strArr2[0] = "p1";
            strArr2[1] = ((Boolean) eventData).booleanValue() ? "yes" : "no";
            logEvent(strArr, strArr2);
            return;
        }
        if (eventId == -205 && this.logPurchaseReceipt) {
            Pair<String, String> pair = (Pair) eventData;
            logEvent(EventTrackerCommonEvents.eventReceipt, "p2", (String) pair.first, "data", (String) pair.second);
        }
    }

    public BigQueryTracker getBQTracker() {
        return this.tracker;
    }
}
