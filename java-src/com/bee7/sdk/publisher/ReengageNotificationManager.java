package com.bee7.sdk.publisher;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.bee7.sdk.common.util.SharedPreferencesHelper;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.service.RewardingServiceReceiver;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.my.target.aa;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.Bee7NotificationsBridge;
import com.safedk.android.internal.partials.Bee7ThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ReengageNotificationManager {
    public static final String ACTION_REENGAGE_NOTIFICATION = "bee7.intent.action.ACTION_REENGAGE_NOTIFICATION";
    private static final String KEY_AMOUNT = "com.bee7.sdk.publisher.keyAmount";
    private static final String KEY_APPID = "com.bee7.sdk.publisher.appId";
    private static final String KEY_COLOR = "com.bee7.sdk.publisher.color";
    private static final String KEY_DATA = "com.bee7.sdk.publisher.data";
    private static final String KEY_ICON = "com.bee7.sdk.publisher.icon";
    private static final String KEY_RANDOM_TXT = "com.bee7.sdk.publisher.randomTxt";
    private static final String KEY_RECEIVER = "com.bee7.sdk.publisher.receiver";
    private static final String KEY_REQUEST_CODE = "com.bee7.sdk.publisher.requestCode";
    private static final String KEY_SMALL_ICON = "com.bee7.sdk.publisher.smallIcon";
    private static final String KEY_SOUND = "com.bee7.sdk.publisher.sound";
    private static final String KEY_TIMESTAMP = "com.bee7.sdk.publisher.timestamp";
    private static final String KEY_WITH_AMOUNT = "com.bee7.sdk.publisher.withAmount";
    private static final int NOTIFICATION_ID = 43221;
    public static final String PREF_RE_NOTIFICATIONS_MANAGER = "bee7ReengageNotificationManager";
    private static ReengageNotificationManager instance;
    private Handler executor;
    private Map<String, Integer> sessionsMap;
    private final String TAG = getClass().getName();
    public final int oneMinute = 60000;
    public final String DUMMY_APP = "com.bee7.dummy.random";

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/ReengageNotificationManager;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/ReengageNotificationManager;-><clinit>()V");
            safedk_ReengageNotificationManager_clinit_1cfc8b5da3bd0e3fb67601d525890f75();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/ReengageNotificationManager;-><clinit>()V");
        }
    }

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    static void safedk_ReengageNotificationManager_clinit_1cfc8b5da3bd0e3fb67601d525890f75() {
        instance = null;
    }

    private ReengageNotificationManager() {
        try {
            HandlerThread handlerThread = new HandlerThread("re_notifications", 10);
            Bee7ThreadBridge.threadStart(handlerThread);
            Looper looper = handlerThread.getLooper();
            this.executor = new Handler(looper);
        } catch (Throwable e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to init executor", new Object[0]);
        }
    }

    public static ReengageNotificationManager getIt() {
        ReengageNotificationManager reengageNotificationManager;
        synchronized (ReengageNotificationManager.class) {
            if (instance == null) {
                instance = new ReengageNotificationManager();
            }
            reengageNotificationManager = instance;
        }
        return reengageNotificationManager;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015 A[Catch: all -> 0x00f9, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x000b, B:12:0x0021, B:13:0x0094, B:15:0x0098, B:17:0x00a3, B:19:0x00b1, B:23:0x00c3, B:24:0x00dc, B:21:0x00bd, B:25:0x00df, B:30:0x00fc, B:9:0x0015), top: B:32:0x0005 }] */
    public synchronized void scheduleNewNotifications(Context context, PublisherConfiguration configuration) {
        if (context == null || configuration == null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "RNM: disabled", new Object[0]);
        } else if (configuration.getReengageConfig() == null || !configuration.getReengageConfig().isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "RNM: disabled", new Object[0]);
        } else {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "scheduleNewNotifications", new Object[0]);
            removeOldAlarms(context);
            List<GregorianCalendar> alarmsTsList = new ArrayList<>(configuration.getReengageConfig().getNotificationsLimitDays() + 1);
            GregorianCalendar next24 = new GregorianCalendar();
            next24.add(12, getMinuteAdjustment());
            GregorianCalendar next25 = getNextSuitableTime(next24, true, configuration.getReengageConfig());
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "added next24 {0}", calendarToString(next25));
            alarmsTsList.add(next25);
            int peekHour = getPeekHour(context, configuration.getReengageConfig());
            GregorianCalendar startDate = (GregorianCalendar) next25.clone();
            startDate.set(11, peekHour);
            startDate.set(12, getMinuteAdjustment());
            startDate.set(13, 0);
            int limit = configuration.getReengageConfig().getNotificationsLimitDays();
            for (int i = 0; i < limit - 1; i++) {
                GregorianCalendar nextDate = getNextSuitableTime(startDate, false, configuration.getReengageConfig());
                if (i == 0 && ((nextDate.get(11) == next25.get(11) && nextDate.get(6) == next25.get(6)) || nextDate.before(next25))) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "skipped first next {0}", calendarToString(nextDate));
                    limit++;
                    startDate.add(6, 1);
                } else {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "added nextDate {0}", calendarToString(nextDate));
                    alarmsTsList.add(nextDate);
                    startDate.add(6, 1);
                }
            }
            JSONArray alarmData = getAlarmData(context, alarmsTsList, configuration);
            setNewAlarms(context, alarmData);
        }
    }

    public synchronized void reScheduleNotifications(Context context) {
        long prevTs = SharedPreferencesHelper.getPendingIntentAlarmsRequestTs(context);
        if (prevTs != 0) {
            long currentTs = SystemClock.elapsedRealtime();
            if (currentTs < prevTs || currentTs - prevTs > 21600000) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "reScheduleNotifications {0} {1}", Long.valueOf(prevTs), Long.valueOf(currentTs));
                JSONArray notifications = removeOldAlarms(context);
                setNewAlarms(context, notifications);
            }
        }
    }

    private synchronized void setNewAlarms(final Context context, final JSONArray notificationsArray) {
        if (notificationsArray != null) {
            if (notificationsArray.length() > 0 && this.executor != null) {
                try {
                    this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.ReengageNotificationManager.1
                        public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                        }

                        public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                                for (int i = 0; i < notificationsArray.length(); i++) {
                                    try {
                                        JSONObject jsonObject = notificationsArray.getJSONObject(i);
                                        long ts = jsonObject.getLong(ReengageNotificationManager.KEY_TIMESTAMP);
                                        if (ts >= System.currentTimeMillis()) {
                                            Intent intent = new Intent(context, (Class<?>) RewardReceiver.class);
                                            safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, ReengageNotificationManager.ACTION_REENGAGE_NOTIFICATION);
                                            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, ReengageNotificationManager.KEY_DATA, jsonObject.toString());
                                            PendingIntent pendingIntent = PendingIntent.getBroadcast(context, jsonObject.getInt(ReengageNotificationManager.KEY_REQUEST_CODE), intent, C.SAMPLE_FLAG_DECODE_ONLY);
                                            alarmManager.set(0, ts, pendingIntent);
                                            com.bee7.sdk.common.util.Logger.debug(ReengageNotificationManager.this.TAG, "setNewAlarm {0} {1} {2}", Integer.valueOf(jsonObject.getInt(ReengageNotificationManager.KEY_REQUEST_CODE)), Long.valueOf(ts), Integer.valueOf(jsonObject.getInt(ReengageNotificationManager.KEY_AMOUNT)));
                                        }
                                    } catch (JSONException e) {
                                        com.bee7.sdk.common.util.Logger.debug(ReengageNotificationManager.this.TAG, e, "Can't set alarm.", new Object[0]);
                                    }
                                }
                                SharedPreferencesHelper.savePendingIntentAlarmsRequestCodes(context, notificationsArray);
                            } catch (Throwable e2) {
                                com.bee7.sdk.common.util.Logger.debug(ReengageNotificationManager.this.TAG, e2, "Can't set alarm.", new Object[0]);
                            }
                        }
                    });
                } catch (Throwable e) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Can't post alarm.", new Object[0]);
                }
            }
        }
    }

    private synchronized JSONArray removeOldAlarms(final Context context) {
        final JSONArray jsonArray;
        jsonArray = SharedPreferencesHelper.getPendingIntentAlarmsRequestCodes(context);
        if (jsonArray != null && jsonArray.length() > 0 && this.executor != null) {
            try {
                this.executor.post(new Runnable() { // from class: com.bee7.sdk.publisher.ReengageNotificationManager.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                        for (int i = 0; i < jsonArray.length(); i++) {
                            try {
                                JSONObject jsonObject = jsonArray.getJSONObject(i);
                                long requestCode = jsonObject.getLong(ReengageNotificationManager.KEY_REQUEST_CODE);
                                boolean receiver = jsonObject.optBoolean(ReengageNotificationManager.KEY_RECEIVER, false);
                                Intent intent_remove = new Intent(context, (Class<?>) (receiver ? RewardReceiver.class : RewardingServiceReceiver.class));
                                PendingIntent pendingIntent_remove = PendingIntent.getBroadcast(context, (int) requestCode, intent_remove, 1073741824);
                                alarmManager.cancel(pendingIntent_remove);
                                com.bee7.sdk.common.util.Logger.debug(ReengageNotificationManager.this.TAG, "removeOldAlarms {0}", Long.valueOf(requestCode));
                            } catch (JSONException e) {
                                com.bee7.sdk.common.util.Logger.debug(ReengageNotificationManager.this.TAG, e, "Can't remove alarm.", new Object[0]);
                            }
                        }
                        SharedPreferencesHelper.clearPendingIntentAlarmsRequestCodes(context);
                    }
                });
            } catch (Throwable e) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Can't remove alarms.", new Object[0]);
            }
        }
        return jsonArray;
    }

    private JSONArray getAlarmData(Context ctx, List<GregorianCalendar> schedules, PublisherConfiguration configuration) {
        JSONArray res = new JSONArray();
        if (schedules != null && configuration != null && configuration.getReengageConfig() != null && configuration.getNotificationAssets() != null) {
            int cnt = 0;
            int dayIdx = 0;
            GregorianCalendar prevSch = null;
            for (GregorianCalendar schedule : schedules) {
                if (prevSch != null && dayIdx < 2) {
                    try {
                        if (prevSch.get(6) == schedule.get(6)) {
                            dayIdx--;
                        }
                        int vcAmount = getRewardAmount(dayIdx, configuration.getExchangeRate(), configuration.getReengageConfig());
                        String rewardText = getRandomMessageText(configuration.getReengageConfig());
                        JSONObject jExtras = new JSONObject();
                        jExtras.put(KEY_REQUEST_CODE, cnt + 5000);
                        jExtras.put(KEY_APPID, ctx.getPackageName());
                        jExtras.put(KEY_ICON, configuration.getNotificationAssets().getIcon());
                        jExtras.put(KEY_SMALL_ICON, configuration.getNotificationAssets().getSmallIcon());
                        jExtras.put(KEY_SOUND, configuration.getNotificationAssets().getSound());
                        jExtras.put(KEY_COLOR, configuration.getNotificationAssets().getColor());
                        jExtras.put(KEY_RANDOM_TXT, rewardText);
                        jExtras.put(KEY_WITH_AMOUNT, true);
                        jExtras.put(KEY_AMOUNT, vcAmount);
                        jExtras.put(KEY_TIMESTAMP, schedule.getTimeInMillis());
                        jExtras.put(KEY_RECEIVER, true);
                        res.put(jExtras);
                        prevSch = schedule;
                    } catch (JSONException e) {
                    }
                } else {
                    int vcAmount2 = getRewardAmount(dayIdx, configuration.getExchangeRate(), configuration.getReengageConfig());
                    String rewardText2 = getRandomMessageText(configuration.getReengageConfig());
                    JSONObject jExtras2 = new JSONObject();
                    jExtras2.put(KEY_REQUEST_CODE, cnt + 5000);
                    jExtras2.put(KEY_APPID, ctx.getPackageName());
                    jExtras2.put(KEY_ICON, configuration.getNotificationAssets().getIcon());
                    jExtras2.put(KEY_SMALL_ICON, configuration.getNotificationAssets().getSmallIcon());
                    jExtras2.put(KEY_SOUND, configuration.getNotificationAssets().getSound());
                    jExtras2.put(KEY_COLOR, configuration.getNotificationAssets().getColor());
                    jExtras2.put(KEY_RANDOM_TXT, rewardText2);
                    jExtras2.put(KEY_WITH_AMOUNT, true);
                    jExtras2.put(KEY_AMOUNT, vcAmount2);
                    jExtras2.put(KEY_TIMESTAMP, schedule.getTimeInMillis());
                    jExtras2.put(KEY_RECEIVER, true);
                    res.put(jExtras2);
                    prevSch = schedule;
                }
                cnt++;
                if (dayIdx < 9) {
                    dayIdx++;
                }
            }
        }
        return res;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011 A[Catch: all -> 0x00ab, TRY_LEAVE, TryCatch #3 {, blocks: (B:5:0x0005, B:10:0x0026, B:12:0x007b, B:23:0x00b7, B:25:0x00c9, B:27:0x00de, B:28:0x00e8, B:30:0x00f2, B:31:0x010a, B:33:0x0114, B:36:0x0132, B:38:0x013c, B:41:0x0158, B:43:0x0162, B:45:0x017c, B:47:0x018a, B:52:0x01d6, B:56:0x01e0, B:81:0x0322, B:57:0x020b, B:59:0x0238, B:61:0x0244, B:62:0x024b, B:64:0x0254, B:66:0x025b, B:68:0x0260, B:69:0x0265, B:72:0x0284, B:73:0x029c, B:75:0x02a7, B:76:0x02aa, B:78:0x02b9, B:79:0x02c8, B:88:0x0373, B:87:0x0358, B:84:0x0345, B:85:0x034e, B:51:0x01bc, B:49:0x01a0, B:15:0x0090, B:7:0x0011), top: B:96:0x0005, inners: #4 }] */
    public synchronized void createAndFireNotification(Context context, Bundle extras) {
        int res;
        int res2;
        int res3;
        if (context == null || extras == null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to create notification, no data", new Object[0]);
        } else if (!extras.containsKey(KEY_DATA)) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to create notification, no data", new Object[0]);
        } else {
            try {
                JSONObject jsonDataObject = new JSONObject(extras.getString(KEY_DATA));
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "createAndFireNotification intent: " + jsonDataObject.getString(KEY_REQUEST_CODE), new Object[0]);
                String appId = jsonDataObject.getString(KEY_APPID);
                long when = System.currentTimeMillis();
                Intent notificationIntent = context.getPackageManager().getLaunchIntentForPackage(appId);
                if (notificationIntent == null) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Cannot find launcher activity class", new Object[0]);
                } else {
                    int soundId = 0;
                    String appName = "";
                    int color = 0;
                    try {
                        ApplicationInfo ai = context.getPackageManager().getApplicationInfo(appId, 128);
                        int icon = ai.icon;
                        int smallIcon = icon;
                        try {
                            int appNameId = context.getResources().getIdentifier("app_name", SchemaSymbols.ATTVAL_STRING, appId);
                            if (appNameId != 0) {
                                appName = context.getResources().getString(appNameId);
                            }
                            if (jsonDataObject.getString(KEY_SOUND) != null) {
                                soundId = context.getResources().getIdentifier(jsonDataObject.getString(KEY_SOUND), "raw", appId);
                            }
                            if (jsonDataObject.getString(KEY_ICON) != null && (res3 = context.getResources().getIdentifier(jsonDataObject.getString(KEY_ICON), "drawable", appId)) != 0) {
                                icon = res3;
                                smallIcon = icon;
                            }
                            if (jsonDataObject.getString(KEY_SMALL_ICON) != null && (res2 = context.getResources().getIdentifier(jsonDataObject.getString(KEY_SMALL_ICON), "drawable", appId)) != 0) {
                                smallIcon = res2;
                            }
                            if (jsonDataObject.getString(KEY_COLOR) != null && (res = context.getResources().getIdentifier(jsonDataObject.getString(KEY_COLOR), "color", appId)) != 0) {
                                color = context.getResources().getColor(res);
                            }
                        } catch (Exception ex) {
                            com.bee7.sdk.common.util.Logger.debug(this.TAG, ex, "Failed to get resources", new Object[0]);
                        }
                        if (icon == 0) {
                            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Can't find icon", new Object[0]);
                        } else {
                            boolean soundEnabled = getRemindersSoundEnabled(context);
                            Uri sound = null;
                            if (soundEnabled && soundId > 0) {
                                try {
                                    sound = Uri.parse("android.resource://" + appId + "/raw/" + jsonDataObject.getString(KEY_SOUND));
                                } catch (Exception ex2) {
                                    com.bee7.sdk.common.util.Logger.debug(this.TAG, ex2, "Failed to get custom notification sound", new Object[0]);
                                    soundId = 0;
                                }
                            }
                            PendingIntent contentIntent = PendingIntent.getActivity(context, (int) (System.currentTimeMillis() & 268435455), notificationIntent, 1073741824);
                            NotificationCompat.Builder mBuilder = new NotificationCompat.Builder(context);
                            if (Build.VERSION.SDK_INT >= 21) {
                                smallIcon = icon;
                            }
                            mBuilder.setSmallIcon(smallIcon);
                            mBuilder.setWhen(when);
                            if (soundId == 0 && soundEnabled) {
                                mBuilder.setDefaults(5);
                            } else {
                                mBuilder.setDefaults(4);
                            }
                            mBuilder.setAutoCancel(true);
                            try {
                                mBuilder.setVisibility(1);
                            } catch (NoSuchMethodError ex3) {
                                com.bee7.sdk.common.util.Logger.debug(this.TAG, ex3, "Failed call to setVisibility", new Object[0]);
                            }
                            if (color != 0) {
                                mBuilder.setColor(color);
                            }
                            if (sound != null) {
                                mBuilder.setSound(sound);
                            }
                            mBuilder.setContentIntent(contentIntent);
                            String randomTxt = jsonDataObject.getString(KEY_RANDOM_TXT);
                            boolean withAmount = jsonDataObject.getBoolean(KEY_WITH_AMOUNT);
                            int amount = jsonDataObject.getInt(KEY_AMOUNT);
                            if (withAmount && amount > 0) {
                                randomTxt = MessageFormat.format(randomTxt, Integer.valueOf(amount));
                            }
                            mBuilder.setTicker(randomTxt);
                            if (Utils.hasText(appName)) {
                                mBuilder.setContentTitle(appName);
                            } else {
                                mBuilder.setContentTitle(randomTxt);
                            }
                            mBuilder.setContentText(randomTxt);
                            if (Build.VERSION.SDK_INT < 21) {
                                mBuilder.setLargeIcon(BitmapFactory.decodeResource(context.getResources(), icon));
                            }
                            NotificationManager mNotificationManager = (NotificationManager) context.getSystemService("notification");
                            Notification notification = mBuilder.build();
                            notification.flags |= 1;
                            Bee7NotificationsBridge.notificationManagerCancel(mNotificationManager, NOTIFICATION_ID);
                            com.bee7.sdk.common.util.Logger.debug(this.TAG, "createAndFireNotification notify", new Object[0]);
                            Bee7NotificationsBridge.notificationManagerNotify(mNotificationManager, "com.bee7.dummy.random", NOTIFICATION_ID, notification);
                            sendBackgroundReward(context, appId, amount);
                        }
                    } catch (PackageManager.NameNotFoundException ex4) {
                        com.bee7.sdk.common.util.Logger.debug(this.TAG, ex4, "Can't load icon", new Object[0]);
                    }
                }
            } catch (JSONException e) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Can't remove alarm.", new Object[0]);
            }
        }
    }

    public void clearReengageNotification(Context context) {
        try {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Clear notification", new Object[0]);
            NotificationManager mNotificationManager = (NotificationManager) context.getSystemService("notification");
            Bee7NotificationsBridge.notificationManagerCancel(mNotificationManager, "com.bee7.dummy.random", NOTIFICATION_ID);
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, ex, "Failed to clear notification", new Object[0]);
        }
    }

    public void setRemindersSoundEnabled(Context context, boolean enabled) {
        context.getSharedPreferences(PREF_RE_NOTIFICATIONS_MANAGER, 0).edit().putBoolean("soundEnabled", enabled).apply();
    }

    public boolean getRemindersSoundEnabled(Context context) {
        return context.getSharedPreferences(PREF_RE_NOTIFICATIONS_MANAGER, 0).getBoolean("soundEnabled", true);
    }

    private int getRewardAmount(int dayIdx, float exchangeRate, PublisherConfiguration.ReengageConfig config) {
        double amount = config.getBaseAmount() + (((double) dayIdx) * config.getAdjustmentFactor() * config.getBaseAmount());
        return (int) (((double) exchangeRate) * amount);
    }

    private String getRandomMessageText(PublisherConfiguration.ReengageConfig config) {
        int max = config.getL10Messages().size();
        if (max == 0) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Missing re notification texts", new Object[0]);
            return "";
        }
        int rnd = (int) (1.0d + (Math.random() * ((double) max)));
        if (config.getL10Messages() != null && config.getL10Messages().containsKey("notification" + rnd)) {
            Map<String, String> locs = config.getL10Messages().get("notification" + rnd);
            if (locs.containsKey(Locale.getDefault().getLanguage())) {
                return locs.get(Locale.getDefault().getLanguage());
            }
            if (locs.containsKey(Values.LANGUAGE)) {
                return locs.get(Values.LANGUAGE);
            }
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to find notification text", new Object[0]);
        return "";
    }

    private void sendBackgroundReward(Context context, String appId, long points) {
        if (context != null && !TextUtils.isEmpty(appId)) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "sending background reward points: " + points, new Object[0]);
            try {
                long timestamp = System.currentTimeMillis();
                String signature = Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.SHA1, "com.bee7.dummy.random" + appId + timestamp + points);
                JSONObject dataJ = new JSONObject();
                dataJ.put("source", "com.bee7.dummy.random");
                dataJ.put("timestamp", timestamp);
                dataJ.put("amount", points);
                dataJ.put("signature", signature);
                dataJ.put(aa.e.bk, true);
                dataJ.put("filterByMax", true);
                String data = Utils.encodeToBase64(dataJ.toString());
                String url = "?bee7claimdata=" + data;
                Intent intent = new Intent();
                safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, appId);
                safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, "com.bee7.action.REWARD");
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "claimData", appId + "://publisher" + url);
                safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(context, intent);
            } catch (Exception e) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to send background reward", new Object[0]);
            }
        }
    }

    private void initSessionsMap(Context ctx) {
        if (ctx != null && this.sessionsMap == null) {
            parseSessions(ctx.getSharedPreferences(PREF_RE_NOTIFICATIONS_MANAGER, Utils.getMultiProcessPrefMode()).getString("sessions", ""));
        }
    }

    private void parseSessions(String json) {
        this.sessionsMap = new HashMap(24);
        if (Utils.hasText(json)) {
            try {
                JSONObject sessionsJ = new JSONObject(json);
                Iterator<String> i = sessionsJ.keys();
                while (i.hasNext()) {
                    String key = i.next();
                    this.sessionsMap.put(key, Integer.valueOf(sessionsJ.getInt(key)));
                }
            } catch (Exception e) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to parse sessions json", new Object[0]);
            }
        }
    }

    public void updatePublisherSessionCnt(Context ctx) {
        if (ctx != null) {
            initSessionsMap(ctx);
            GregorianCalendar cal = new GregorianCalendar();
            int hour = cal.get(11);
            int cnt = 1;
            if (this.sessionsMap.containsKey(String.valueOf(hour))) {
                cnt = this.sessionsMap.get(String.valueOf(hour)).intValue() + 1;
            }
            this.sessionsMap.put(String.valueOf(hour), Integer.valueOf(cnt));
            try {
                JSONObject sessionsJ = new JSONObject(this.sessionsMap);
                ctx.getSharedPreferences(PREF_RE_NOTIFICATIONS_MANAGER, Utils.getMultiProcessPrefMode()).edit().putString("sessions", sessionsJ.toString()).commit();
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "updatePublisherSessionCnt dump {0}", sessionsJ.toString());
            } catch (Exception e) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to store sessions", new Object[0]);
            }
        }
    }

    private int getPeekHour(Context ctx, PublisherConfiguration.ReengageConfig config) {
        int otherHour;
        initSessionsMap(ctx);
        int defaultPeekHour = config.getPeekHour();
        if (!this.sessionsMap.isEmpty()) {
            int sessionCnt = 0;
            int peekHour = -1;
            for (Map.Entry<String, Integer> entry : this.sessionsMap.entrySet()) {
                if (entry.getValue().intValue() > sessionCnt) {
                    sessionCnt = entry.getValue().intValue();
                    peekHour = Integer.valueOf(entry.getKey()).intValue();
                } else if (entry.getValue().intValue() == sessionCnt && (otherHour = Integer.valueOf(entry.getKey()).intValue()) < peekHour) {
                    peekHour = otherHour;
                }
            }
            if (peekHour == -1 || peekHour < config.getNightEndHour() || peekHour >= config.getNightStartHour()) {
                peekHour = defaultPeekHour;
            }
            return peekHour;
        }
        return defaultPeekHour;
    }

    private int getHour() {
        GregorianCalendar cal = new GregorianCalendar();
        return cal.get(11);
    }

    private int getMinuteAdjustment() {
        return (int) (1.0d + (Math.random() * 30.0d));
    }

    private GregorianCalendar getNextSuitableTime(GregorianCalendar date, boolean adjust, PublisherConfiguration.ReengageConfig config) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "getNextSuitableTime {0} {1}", calendarToString(date), Boolean.valueOf(adjust));
        if (adjust) {
            GregorianCalendar adjustedDate = (GregorianCalendar) date.clone();
            adjustedDate.add(11, config.getFirstNotificationIntervalHours());
            int adjustedHour = adjustedDate.get(11);
            return (adjustedHour < config.getNightEndHour() || adjustedHour >= config.getNightStartHour()) ? resolveNightTimeDate(adjustedDate, config) : adjustedDate;
        }
        GregorianCalendar adjustedDate2 = (GregorianCalendar) date.clone();
        int hour = adjustedDate2.get(11);
        return (hour < config.getNightEndHour() || hour >= config.getNightStartHour()) ? resolveNightTimeDate(adjustedDate2, config) : adjustedDate2;
    }

    private GregorianCalendar resolveNightTimeDate(GregorianCalendar date, PublisherConfiguration.ReengageConfig config) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "resolveNightTimeDate {0}", calendarToString(date));
        int hour = date.get(11);
        int increaseToPeakHour = config.getPeekHour() - hour;
        if (increaseToPeakHour > 0) {
            if (increaseToPeakHour < config.getPeekHourInterval()) {
                increaseToPeakHour = (((24 - config.getPeekHour()) + hour) * (-1)) + 24;
            } else {
                increaseToPeakHour = ((24 - config.getPeekHour()) + hour) * (-1);
            }
        }
        GregorianCalendar adjustedDate = (GregorianCalendar) date.clone();
        adjustedDate.add(11, increaseToPeakHour);
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "resolveNightTimeDate returns {0}", calendarToString(adjustedDate));
        return adjustedDate;
    }

    private String calendarToString(GregorianCalendar c) {
        return c != null ? String.format("%d-%d-%d:%d-%d", Integer.valueOf(c.get(1)), Integer.valueOf(c.get(2) + 1), Integer.valueOf(c.get(5)), Integer.valueOf(c.get(11)), Integer.valueOf(c.get(12))) : "";
    }
}
