package com.outfit7.funnetworks.push;

import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.widget.ProgressBar;
import com.amazon.device.messaging.ADM;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.signature.Signature;
import com.outfit7.funnetworks.signature.SignatureType;
import com.outfit7.funnetworks.ui.dialog.ImmersiveDialog;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.repackaged.com.google.gson.JsonObject;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.InputStream;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.GZIPInputStream;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class PushHandler {
    public static final String DEFAULT_CHANNEL = "default";
    public static final String EXPANDED_NOTIFICATIONS = "expandedNotifications";
    public static final int NOTIFICATION_ID = 1232;
    private static final String SP_REQUEST_ACCOUNT_ID = "spRequestAccountId";
    private static final String SP_REQUEST_GRID_URL_PLATFORM = "spRequestGridUrlPlatform";
    private static final String SP_REQUEST_GRID_URL_PREFIX = "spRequestGridUrlPrefix";
    private static final String SP_REQUEST_PACKAGE_NAME_OVERRIDE = "spRequestPackageNameOverride";
    private static final String SP_REQUEST_UID = "spRequestUid";
    private static final String SP_REQUEST_USER_AGENT = "spRequestUserAgent";
    private static Dialog progress;
    private static PushRegistrationObserver pushObserver;
    private static PushRegistrationOverride pushRegOverride;
    public static final String TAG = PushHandler.class.getName();
    public static String channelId = "";
    public static String channelSound = null;
    public static O7FirebaseMessagingService o7FirebaseMessagingService = safedk_O7FirebaseMessagingService_init_d42657c2d89eb96ffad9ec2da484e893();
    private static String mPackageNameOverride = null;

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtras_0f8aaff0467087bf7ff6aa58283e560e(Intent p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtras(Landroid/content/Intent;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtras(p1);
    }

    public static Intent safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(Intent p0, Bundle p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtras(p1);
    }

    public static String safedk_O7FirebaseMessagingService_getToken_14f44c0dd81bafce8f54062da3e093ff(O7FirebaseMessagingService p0, Context p1) {
        Logger.d("FirebaseCloudMessaging|SafeDK: Call> Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->getToken(Landroid/content/Context;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->getToken(Landroid/content/Context;)Ljava/lang/String;");
        String token = p0.getToken(p1);
        startTimeStats.stopMeasure("Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->getToken(Landroid/content/Context;)Ljava/lang/String;");
        return token;
    }

    public static boolean safedk_O7FirebaseMessagingService_getUserSubscribeStatus_61f2fbea8dfdd5e396f925c3eba0be28(O7FirebaseMessagingService p0, Context p1) {
        Logger.d("FirebaseCloudMessaging|SafeDK: Call> Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->getUserSubscribeStatus(Landroid/content/Context;)Z");
        if (!DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->getUserSubscribeStatus(Landroid/content/Context;)Z");
        boolean userSubscribeStatus = p0.getUserSubscribeStatus(p1);
        startTimeStats.stopMeasure("Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->getUserSubscribeStatus(Landroid/content/Context;)Z");
        return userSubscribeStatus;
    }

    public static O7FirebaseMessagingService safedk_O7FirebaseMessagingService_init_d42657c2d89eb96ffad9ec2da484e893() {
        Logger.d("FirebaseCloudMessaging|SafeDK: Call> Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;-><init>()V");
        O7FirebaseMessagingService o7FirebaseMessagingService2 = new O7FirebaseMessagingService();
        startTimeStats.stopMeasure("Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;-><init>()V");
        return o7FirebaseMessagingService2;
    }

    public static void safedk_O7FirebaseMessagingService_setUserSubscribeStatus_9f8a5adeb3354a05e0094cea283465c5(O7FirebaseMessagingService p0, Context p1, boolean p2) {
        Logger.d("FirebaseCloudMessaging|SafeDK: Call> Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->setUserSubscribeStatus(Landroid/content/Context;Z)V");
        if (DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->setUserSubscribeStatus(Landroid/content/Context;Z)V");
            p0.setUserSubscribeStatus(p1, p2);
            startTimeStats.stopMeasure("Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->setUserSubscribeStatus(Landroid/content/Context;Z)V");
        }
    }

    public static String safedk_StringUtils_capitalize_cbbd6baa71edf28cc92619359c15b67f(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->capitalize(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->capitalize(Ljava/lang/String;)Ljava/lang/String;");
        String strCapitalize = StringUtils.capitalize(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->capitalize(Ljava/lang/String;)Ljava/lang/String;");
        return strCapitalize;
    }

    public static void setPackageNameOverride(String newValue) {
        mPackageNameOverride = newValue;
    }

    private static String getPackageName(Context context) {
        return mPackageNameOverride != null ? mPackageNameOverride : context.getPackageName();
    }

    public static void registerObserver(PushRegistrationObserver observer) {
        pushObserver = observer;
    }

    public static void unregisterObserver() {
        pushObserver = null;
    }

    public static void setPushRegOverride(PushRegistrationOverride pushRegOverride2) {
        pushRegOverride = pushRegOverride2;
    }

    public static void register(Activity context) {
        register(context, false);
    }

    public static void unregister(Activity context) {
        unregister(context, false);
    }

    public static void register(Activity context, boolean showProgressBar) {
        String token = safedk_O7FirebaseMessagingService_getToken_14f44c0dd81bafce8f54062da3e093ff(o7FirebaseMessagingService, context);
        if (pushRegOverride != null) {
            if (showProgressBar) {
                try {
                    showProgressBar(context);
                } catch (Exception e) {
                    e.printStackTrace();
                    if (showProgressBar) {
                        hideProgressBar();
                        return;
                    }
                    return;
                }
            }
            pushRegOverride.register(context);
            return;
        }
        saveRequestParametersToSharedPreferences(context);
        if (!isADMAvailable()) {
            if (token != null) {
                if (showProgressBar) {
                    try {
                        showProgressBar(context);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        if (showProgressBar) {
                            hideProgressBar();
                            return;
                        }
                        return;
                    }
                }
                onRegistered(context, "FCM|" + token);
                return;
            }
            return;
        }
        if (showProgressBar) {
            try {
                showProgressBar(context);
            } catch (Exception e3) {
                e3.printStackTrace();
                if (showProgressBar) {
                    hideProgressBar();
                    return;
                }
                return;
            }
        }
        new ADM(context).startRegister();
    }

    public static void unregister(Activity context, boolean showProgressBar) {
        String token = safedk_O7FirebaseMessagingService_getToken_14f44c0dd81bafce8f54062da3e093ff(o7FirebaseMessagingService, context);
        if (pushRegOverride != null) {
            if (showProgressBar) {
                try {
                    showProgressBar(context);
                } catch (Exception e) {
                    e.printStackTrace();
                    if (showProgressBar) {
                        hideProgressBar();
                        return;
                    }
                    return;
                }
            }
            pushRegOverride.unregister(context);
            return;
        }
        if (!isADMAvailable()) {
            if (showProgressBar) {
                try {
                    showProgressBar(context);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    if (showProgressBar) {
                        hideProgressBar();
                        return;
                    }
                    return;
                }
            }
            onUnregistered(context, "FCM|" + token);
            return;
        }
        if (showProgressBar) {
            try {
                showProgressBar(context);
            } catch (Exception e3) {
                e3.printStackTrace();
                if (showProgressBar) {
                    hideProgressBar();
                    return;
                }
                return;
            }
        }
        new ADM(context).startUnregister();
    }

    public static boolean isADMAvailable() {
        try {
            Class.forName("com.amazon.device.messaging.ADM");
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.outfit7.funnetworks.push.PushHandler$1] */
    public static void onRegistered(final Context context, final String registrationId) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Push registration!");
        safedk_O7FirebaseMessagingService_setUserSubscribeStatus_9f8a5adeb3354a05e0094cea283465c5(o7FirebaseMessagingService, context, true);
        applyRequestParametersFromSharedPreferencesMaybe(context);
        String body = null;
        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("pushToken", registrationId);
            body = jsonObject.toString();
        } catch (JSONException e) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Cannot create JSONObject", (Throwable) e);
        }
        final String finalBody = body;
        new Thread() { // from class: com.outfit7.funnetworks.push.PushHandler.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                boolean success = PushHandler.sendPushRequest(context, finalBody, RESTClient.RequestType.POST);
                if (success) {
                    com.outfit7.funnetworks.util.Logger.debug(PushHandler.TAG, "Push successfully registered on backend");
                    Util.postOnMainThread(new Runnable() { // from class: com.outfit7.funnetworks.push.PushHandler.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            EventBus.getInstance().fireEvent(-900);
                        }
                    });
                    FunNetworks.setIsSubscribedToPush(context, true);
                    if (PushHandler.pushObserver != null) {
                        PushHandler.pushObserver.onRegistered(registrationId);
                    }
                }
                Util.postOnMainThread(new Runnable() { // from class: com.outfit7.funnetworks.push.PushHandler.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        PushHandler.hideProgressBar();
                    }
                });
            }
        }.start();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.outfit7.funnetworks.push.PushHandler$2] */
    public static void onUnregistered(final Context context, String registrationId) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Push unregistration!");
        safedk_O7FirebaseMessagingService_setUserSubscribeStatus_9f8a5adeb3354a05e0094cea283465c5(o7FirebaseMessagingService, context, false);
        new Thread() { // from class: com.outfit7.funnetworks.push.PushHandler.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                boolean success = PushHandler.sendPushRequest(context, null, RESTClient.RequestType.DELETE);
                if (success) {
                    com.outfit7.funnetworks.util.Logger.debug(PushHandler.TAG, "Push successfully unregistered on backend");
                    Util.postOnMainThread(new Runnable() { // from class: com.outfit7.funnetworks.push.PushHandler.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            EventBus.getInstance().fireEvent(CommonEvents.UNSUBSCRIBED_TO_PUSH);
                        }
                    });
                    FunNetworks.setIsSubscribedToPush(context, false);
                    if (PushHandler.pushObserver != null) {
                        PushHandler.pushObserver.onUnregistered();
                    }
                }
                Util.postOnMainThread(new Runnable() { // from class: com.outfit7.funnetworks.push.PushHandler.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        PushHandler.hideProgressBar();
                    }
                });
            }
        }.start();
    }

    public static void onError(Context context, String errorId) {
        com.outfit7.funnetworks.util.Logger.warning(TAG, "Push registration error, unable to Register: %s", (Object) errorId);
        if (pushObserver != null) {
            pushObserver.onError(errorId);
        }
        hideProgressBar();
    }

    public static void onMessage(Context context, Intent intent) {
        Intent notificationIntent;
        NotificationCompat.Builder mBuilder;
        BigQueryEvent.Builder bqEvent;
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Push message!");
        O7FirebaseMessagingService o7FirebaseMessagingService2 = safedk_O7FirebaseMessagingService_init_d42657c2d89eb96ffad9ec2da484e893();
        if (safedk_O7FirebaseMessagingService_getUserSubscribeStatus_61f2fbea8dfdd5e396f925c3eba0be28(o7FirebaseMessagingService2, context) || FunNetworks.getIsSubscribedToPush(context).booleanValue()) {
            Bundle extras = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent);
            if (extras == null) {
                com.outfit7.funnetworks.util.Logger.warning(TAG, "No extras");
                return;
            }
            CharSequence tickerText = extras.getString(SchemaSymbols.ATTVAL_SHORT);
            if (tickerText == null) {
                com.outfit7.funnetworks.util.Logger.warning(TAG, "No 'short' string");
                return;
            }
            CharSequence contentTitle = extras.getString("title");
            if (contentTitle == null || contentTitle.equals("")) {
                contentTitle = context.getString(R.string.app_name);
            }
            String contentUrl = extras.getString("url");
            CharSequence contentText = extras.getString(SchemaSymbols.ATTVAL_LONG);
            if (contentText == null) {
                com.outfit7.funnetworks.util.Logger.warning(TAG, "No 'long' string");
                return;
            }
            int group = 0;
            if (extras.containsKey("group")) {
                try {
                    group = Integer.parseInt(extras.getString("group"));
                } catch (Exception e) {
                }
            }
            long when = System.currentTimeMillis();
            if (contentUrl == null) {
                notificationIntent = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                if (notificationIntent == null) {
                    com.outfit7.funnetworks.util.Logger.error(TAG, "Cannot find launcher activity class");
                    return;
                }
                safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(notificationIntent, "launchedViaNotification", when);
                if (extras.containsKey("pnd")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "pnd", extras.getString("pnd"));
                }
                if (extras.containsKey("action")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "action", extras.getString("action"));
                    safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(notificationIntent, "actionTs", when);
                }
                if (extras.containsKey("socialId")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "socialId", extras.getString("socialId"));
                }
                if (extras.containsKey("pushType")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "pushType", extras.getString("pushType"));
                }
                if (extras.containsKey("social")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "social", "true");
                }
                if (extras.containsKey("messages")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "messages", "true");
                }
                if (extras.containsKey(NotificationCompat.CATEGORY_REMINDER)) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, NotificationCompat.CATEGORY_REMINDER, "true");
                }
                if (extras.containsKey("altId")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "altId", extras.getString("altId"));
                }
                if (extras.containsKey("button1")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "button1", extras.getString("button1"));
                }
                if (extras.containsKey("button2")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "button2", extras.getString("button2"));
                }
                if (extras.containsKey("channelID")) {
                    channelId = extras.getString("channelID");
                } else {
                    channelId = "default";
                }
                if (extras.containsKey("sound")) {
                    channelSound = extras.getString("sound");
                } else {
                    channelSound = null;
                }
                if (extras.containsKey("fE")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "fE", extras.getString("fE"));
                }
                if (extras.containsKey("mID")) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(notificationIntent, "mID", extras.getString("mID"));
                }
                safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(notificationIntent, extras);
            } else {
                notificationIntent = new Intent("android.intent.action.VIEW", Uri.parse(contentUrl));
            }
            int targetSDK = context.getApplicationInfo().targetSdkVersion;
            int nicon = R.mipmap.icon;
            int icon = R.mipmap.icon;
            if (extras.containsKey("icon") && extras.getString("icon") != null) {
                int res = context.getResources().getIdentifier(extras.getString("icon"), "drawable", context.getPackageName());
                if (res != 0) {
                    nicon = res;
                    icon = res;
                }
                int nres = context.getResources().getIdentifier(extras.getString("icon") + "_n", "drawable", context.getPackageName());
                if (nres != 0) {
                    nicon = nres;
                }
            }
            NotificationManager mNotificationManager = (NotificationManager) context.getSystemService("notification");
            PendingIntent contentIntent = PendingIntent.getActivity(context, (int) (System.currentTimeMillis() & 268435455), notificationIntent, 1073741824);
            if (targetSDK >= 26) {
                try {
                    checkNewNotificationChannel(mNotificationManager, context);
                    mBuilder = new NotificationCompat.Builder(context, channelId);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            } else {
                mBuilder = new NotificationCompat.Builder(context);
            }
            if (Build.VERSION.SDK_INT >= 21) {
                nicon = icon;
            }
            mBuilder.setSmallIcon(nicon);
            mBuilder.setTicker(tickerText);
            mBuilder.setWhen(when);
            mBuilder.setDefaults(4);
            mBuilder.setAutoCancel(true);
            mBuilder.setVisibility(1);
            if (context.getResources().getColor(R.color.lollipop_notification_color) != Color.parseColor("#000000")) {
                mBuilder.setColor(context.getResources().getColor(R.color.lollipop_notification_color));
            }
            if (extras.containsKey("sound")) {
                if (extras.getString("sound") == null || extras.getString("sound").equals("true")) {
                    mBuilder.setDefaults(5);
                } else {
                    mBuilder.setSound(Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + extras.getString("sound").replace(".wav", "")));
                }
            }
            mBuilder.setContentIntent(contentIntent);
            mBuilder.setContentTitle(contentTitle);
            mBuilder.setContentText(contentText);
            if (Build.VERSION.SDK_INT < 21) {
                mBuilder.setLargeIcon(BitmapFactory.decodeResource(context.getResources(), icon));
            }
            mBuilder.setStyle(new NotificationCompat.BigTextStyle().bigText(storeExpandedNotification(context, contentText, group)));
            for (int i = 1; i <= 2; i++) {
                if (extras.getString("button" + i) != null) {
                    int iconres = 0;
                    int iconares = 0;
                    if (extras.getString("icon" + i) != null) {
                        iconres = context.getResources().getIdentifier(extras.getString("icon" + i), "drawable", context.getPackageName());
                        iconares = context.getResources().getIdentifier(extras.getString("icon" + i), "drawable", "android");
                    }
                    Intent innerIntent = new Intent(notificationIntent);
                    if (extras.getString("action" + i) != null) {
                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(innerIntent, "notification_action", extras.getString("action" + i));
                    }
                    int actionIcon = iconres != 0 ? iconres : iconares;
                    CharSequence actionTitle = extras.getString("button" + i);
                    PendingIntent pendingIntent = PendingIntent.getActivity(context, (int) (System.currentTimeMillis() & 268435455), innerIntent, 1073741824);
                    if (Build.VERSION.SDK_INT < 20) {
                        mBuilder.addAction(actionIcon, actionTitle, pendingIntent);
                    } else {
                        mBuilder.addAction(new NotificationCompat.Action.Builder(actionIcon, actionTitle, pendingIntent).build());
                    }
                }
            }
            Notification notification = mBuilder.build();
            notification.flags |= 1;
            if (!extras.containsKey(BigQueryCommonEventParams.EventId.Like)) {
                mNotificationManager.notify(group + NOTIFICATION_ID, notification);
            } else {
                mNotificationManager.notify((int) System.currentTimeMillis(), notification);
            }
            if (!extras.containsKey("reward") || extras.containsKey("brush") || extras.containsKey(BigQueryCommonEventParams.EventId.Like) || extras.containsKey("swamp")) {
                if (extras.containsKey("brush")) {
                    storeNotification(context, "gotBrushNotification");
                } else if (extras.containsKey(BigQueryCommonEventParams.EventId.Like)) {
                    storeNotification(context, "gotLikeNotification");
                } else if (extras.containsKey("swamp")) {
                    storeNotification(context, "swamp", extras.getString("swamp"));
                }
                Intent callback = new Intent(context.getPackageName() + ".PUSH");
                safedk_Intent_putExtras_0f8aaff0467087bf7ff6aa58283e560e(callback, intent);
                safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(context, callback);
                com.outfit7.funnetworks.util.Logger.debug(TAG, "Sending broadcast %s.PUSH", (Object) context.getPackageName());
            } else {
                storeNotification(context, "gotNotification");
                Intent callback2 = new Intent(context.getPackageName() + ".REWARDEDPUSH");
                safedk_Intent_putExtras_0f8aaff0467087bf7ff6aa58283e560e(callback2, intent);
                safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(context, callback2);
                com.outfit7.funnetworks.util.Logger.debug(TAG, "Sending broadcast %s.REWARDEDPUSH", (Object) context.getPackageName());
            }
            boolean activeShow = false;
            boolean forceEvent = false;
            if (extras.containsKey(NotificationCompat.CATEGORY_REMINDER)) {
                bqEvent = new BigQueryEvent.Builder("notification", "send");
                bqEvent.setP1("ordinary");
                bqEvent.setP2(extras.getString("altId"));
                if (!extras.containsKey(NotificationCompat.CATEGORY_REMINDER)) {
                    bqEvent.setP4(1L);
                }
            } else {
                bqEvent = new BigQueryEvent.Builder("notification-remote", "show");
                if (extras.containsKey("pnd")) {
                    bqEvent.setP1(extras.getString("pnd"));
                }
                if (extras.containsKey("mID")) {
                    bqEvent.setP2(extras.getString("mID"));
                }
                if (Util.isAppInForeground(context)) {
                    bqEvent.setP5("app-active");
                    activeShow = true;
                }
                if (extras.containsKey("fE")) {
                    forceEvent = Boolean.parseBoolean(extras.getString("fE"));
                }
                JsonObject payloadJ = new JsonObject();
                for (String key : extras.keySet()) {
                    Object value = extras.get(key);
                    if (value != null) {
                        payloadJ.addProperty(key, value.toString());
                    }
                }
                bqEvent.setCustomData(payloadJ.toString());
            }
            if (extras.containsKey("button1") || extras.containsKey("button2")) {
                bqEvent.setP3(1L);
            }
            if (activeShow && forceEvent) {
                final BigQueryEvent.Builder bqEventSend = bqEvent;
                Util.postOnMainThread(new Runnable() { // from class: com.outfit7.funnetworks.push.PushHandler.3
                    @Override // java.lang.Runnable
                    public void run() {
                        EventBus.getInstance().fireEvent(CommonEvents.PUSH_NOTIFICATION_SHOW, bqEventSend);
                    }
                });
            } else {
                BQEventQueue.logEvent(context, bqEvent.build(context));
            }
        }
    }

    private static void storeNotification(Context context, String key) {
        storeNotification(context, key, null);
    }

    private static void storeNotification(Context context, String key, String value) {
        SharedPreferences settings = context.getSharedPreferences("prefs", 0);
        SharedPreferences.Editor editor = settings.edit();
        editor.putBoolean(key, true);
        if (key.equals("gotBrushNotification")) {
            editor.putLong("gotBrushNotificationTS", System.currentTimeMillis());
        } else if (key.equals("swamp")) {
            editor.putString(key, value);
        }
        editor.apply();
    }

    private static String storeExpandedNotification(Context context, CharSequence text, int group) {
        String store = ((Object) text) + "";
        if (group == 0) {
            return store;
        }
        SharedPreferences settings = context.getSharedPreferences(EXPANDED_NOTIFICATIONS, 0);
        SharedPreferences.Editor editor = settings.edit();
        String key = group + "";
        if (settings.contains(key)) {
            store = ((Object) text) + "\n" + settings.getString(key, "");
        }
        editor.putString(key, store);
        editor.apply();
        String[] split = store.split("\n");
        if (split.length > 10) {
            String store2 = "";
            for (int i = 0; i < 10; i++) {
                store2 = store2 + split[i] + "\n";
            }
            store = store2.substring(0, store2.length() - 1);
        }
        return store;
    }

    public static void clearExpandedNotifications(Context context) {
        SharedPreferences settings = context.getSharedPreferences(EXPANDED_NOTIFICATIONS, 0);
        SharedPreferences.Editor editor = settings.edit();
        editor.clear();
        editor.apply();
    }

    private static void showProgressBar(Activity context) {
        if (Util.isOnline(context)) {
            progress = new ImmersiveDialog(context);
            progress.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            ProgressBar progressBar = new ProgressBar(context, null, android.R.attr.progressBarStyleLarge);
            progress.requestWindowFeature(1);
            progress.setContentView(progressBar);
            progress.setOwnerActivity(context);
            try {
                progress.show();
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void hideProgressBar() {
        if (progress != null) {
            try {
                progress.dismiss();
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean sendPushRequest(Context context, String body, RESTClient.RequestType requestType) {
        if (TextUtils.isEmpty(Util.getUID())) {
            com.outfit7.funnetworks.util.Logger.warning("PushHandler", "UID is null, not sending push subscribe request at the moment");
            return false;
        }
        SharedPreferences prefs = context.getSharedPreferences("prefs", 0);
        String url = prefs.getString("pnp", "");
        if (FunNetworks.useDevelServer()) {
            url = FunNetworks.devMarkerReplaceUrl(url);
        }
        String url2 = FunNetworks.replaceApps2Maybe(url, context) + RESTClient.getCommonQueryParams(context, Signature.getSignatureMagic(SignatureType.PUSH_NOTIFICATION, context), getPackageName(context));
        com.outfit7.funnetworks.util.Logger.debug(TAG, "push request url = %s", (Object) url2);
        Map<String, String> headers = new TreeMap<>();
        headers.put("Content-Type", "application/json");
        int responseCodeBody = -1;
        MyHttpResponse response = null;
        try {
            try {
                response = RESTClient.getResponse(url2, body, requestType, FunNetworks.getUserAgent(), new StringBuilder(), null, headers);
                InputStream is = response.getResponse();
                String contentEncoding = response.getHeaderContentEncoding();
                if (contentEncoding != null && contentEncoding.equalsIgnoreCase(RESTClient.GZIP)) {
                    is = new GZIPInputStream(is);
                }
                JSONObject jsonObjectResponse = new JSONObject(Util.textStreamAsString(is));
                if (jsonObjectResponse.has("responseCode")) {
                    responseCodeBody = jsonObjectResponse.getInt("responseCode");
                }
                if (response != null) {
                    response.closeConnection();
                }
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.error(TAG, "Cannot register/unregister Push on backend", (Throwable) e);
                com.outfit7.funnetworks.util.Logger.error(TAG, "Check signature magic (file 'assets/signature.json')", (Throwable) e);
                if (response != null) {
                    response.closeConnection();
                }
            }
            return response != null && response.getResponseCode() == 200 && responseCodeBody == 204;
        } catch (Throwable th) {
            if (response != null) {
                response.closeConnection();
            }
            throw th;
        }
    }

    private static void checkNewNotificationChannel(NotificationManager mNotificationManager, Context context) {
        if (Build.VERSION.SDK_INT >= 26 && mNotificationManager.getNotificationChannel(channelId) == null) {
            NotificationChannel channel = createNotificationChannel(context);
            mNotificationManager.createNotificationChannel(channel);
        }
    }

    private static NotificationChannel createNotificationChannel(Context context) {
        String channelName = safedk_StringUtils_capitalize_cbbd6baa71edf28cc92619359c15b67f(channelId.replaceAll("_", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
        NotificationChannel channel = null;
        if (Build.VERSION.SDK_INT >= 26) {
            if (channelSound != null) {
                channel = new NotificationChannel(channelId, channelName, 3);
            } else {
                channelSound = "tf_notification";
                channel = new NotificationChannel(channelId, channelName, 2);
            }
            Uri uri = Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + channelSound.replace(".wav", ""));
            AudioAttributes att = new AudioAttributes.Builder().setUsage(5).setContentType(1).build();
            channel.setSound(uri, att);
            channel.enableLights(true);
            channel.setLightColor(context.getResources().getColor(R.color.lollipop_notification_color));
            channel.enableVibration(false);
        }
        return channel;
    }

    private static void saveRequestParametersToSharedPreferences(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("prefs", 0);
        prefs.edit().putString(SP_REQUEST_USER_AGENT, FunNetworks.getUserAgent()).putString(SP_REQUEST_UID, FunNetworks.getUDID()).putString(SP_REQUEST_GRID_URL_PREFIX, FunNetworks.getGridBaseUrlPath()).putString(SP_REQUEST_GRID_URL_PLATFORM, FunNetworks.getMarketSpecificPlatformUrlPath()).putString(SP_REQUEST_ACCOUNT_ID, FunNetworks.getAccountId()).putString(SP_REQUEST_PACKAGE_NAME_OVERRIDE, mPackageNameOverride).apply();
    }

    private static void applyRequestParametersFromSharedPreferencesMaybe(Context context) {
        if (FunNetworks.getUserAgent() != null || FunNetworks.getUDID() != null || FunNetworks.getMarketSpecificPlatformUrlPath() != null || FunNetworks.getGridBaseUrlPath() != null) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "App was not killed, not restoring the FunNetworks info");
            return;
        }
        SharedPreferences prefs = context.getSharedPreferences("prefs", 0);
        FunNetworks.setUserAgent(prefs.getString(SP_REQUEST_USER_AGENT, ""));
        FunNetworks.setUID(context, prefs.getString(SP_REQUEST_UID, ""));
        FunNetworks.setMarketSpecificPlatformUrlPath(prefs.getString(SP_REQUEST_GRID_URL_PLATFORM, ""));
        FunNetworks.setGridBaseUrlPath(prefs.getString(SP_REQUEST_GRID_URL_PREFIX, ""));
        FunNetworks.setAccountId(prefs.getString(SP_REQUEST_ACCOUNT_ID, ""));
        mPackageNameOverride = prefs.getString(SP_REQUEST_PACKAGE_NAME_OVERRIDE, null);
    }
}
