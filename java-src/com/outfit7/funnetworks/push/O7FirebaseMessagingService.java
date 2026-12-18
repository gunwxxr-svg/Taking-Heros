package com.outfit7.funnetworks.push;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.outfit7.funnetworks.FunNetworks;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class O7FirebaseMessagingService extends FirebaseMessagingService {
    private static final String FB_STATE = "fb_state";
    private static final String FB_TOKEN = "fb_token";
    private static final String TAG = "PushHandler";

    /* JADX WARN: Illegal instructions before constructor call */
    public O7FirebaseMessagingService() {
        Logger.d("FirebaseCloudMessaging|SafeDK: Execution> Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;-><init>()V");
    }

    public static void safedk_FirebaseMessagingService_onMessageReceived_499896d70ef1fc5b5b135de4107aca72(FirebaseMessagingService p0, RemoteMessage p1) {
        Logger.d("FirebaseCloudMessaging|SafeDK: Call> Lcom/google/firebase/messaging/FirebaseMessagingService;->onMessageReceived(Lcom/google/firebase/messaging/RemoteMessage;)V");
        if (DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/google/firebase/messaging/FirebaseMessagingService;->onMessageReceived(Lcom/google/firebase/messaging/RemoteMessage;)V");
            super.onMessageReceived(p1);
            startTimeStats.stopMeasure("Lcom/google/firebase/messaging/FirebaseMessagingService;->onMessageReceived(Lcom/google/firebase/messaging/RemoteMessage;)V");
        }
    }

    public static void safedk_FirebaseMessagingService_onNewToken_af6f76e878c310de398844af6503dbc0(FirebaseMessagingService p0, String p1) {
        Logger.d("FirebaseCloudMessaging|SafeDK: Call> Lcom/google/firebase/messaging/FirebaseMessagingService;->onNewToken(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/google/firebase/messaging/FirebaseMessagingService;->onNewToken(Ljava/lang/String;)V");
            super.onNewToken(p1);
            startTimeStats.stopMeasure("Lcom/google/firebase/messaging/FirebaseMessagingService;->onNewToken(Ljava/lang/String;)V");
        }
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Map safedk_RemoteMessage_getData_9d251b7910efb1204077739c0aa86d5d(RemoteMessage p0) {
        Logger.d("FirebaseCloudMessaging|SafeDK: Call> Lcom/google/firebase/messaging/RemoteMessage;->getData()Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/google/firebase/messaging/RemoteMessage;->getData()Ljava/util/Map;");
        Map<String, String> data = p0.getData();
        startTimeStats.stopMeasure("Lcom/google/firebase/messaging/RemoteMessage;->getData()Ljava/util/Map;");
        return data;
    }

    public static Task safedk_Task_addOnSuccessListener_dc02df8a6582eee8f1dd7cb689f88009(Task p0, OnSuccessListener p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/tasks/Task;->addOnSuccessListener(Lcom/google/android/gms/tasks/OnSuccessListener;)Lcom/google/android/gms/tasks/Task;");
        if (p0 == null) {
            return null;
        }
        return p0.addOnSuccessListener(p1);
    }

    private O7FirebaseMessagingService(StartTimeStats p1) {
        Logger.d("FirebaseCloudMessaging|SafeDK: Execution> Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.firebase.messaging|Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;-><init>()V")) {
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String s) {
        safedk_FirebaseMessagingService_onNewToken_af6f76e878c310de398844af6503dbc0(this, s);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Refreshed token: %s", (Object) s);
        setToken(getBaseContext(), s);
        sendRegistrationToServer(getBaseContext(), s);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onMessageReceived");
        safedk_FirebaseMessagingService_onMessageReceived_499896d70ef1fc5b5b135de4107aca72(this, remoteMessage);
        Intent intent = payloadToIntent(remoteMessage);
        PushHandler.onMessage(getApplicationContext(), intent);
    }

    private Intent payloadToIntent(RemoteMessage remoteMessage) {
        Intent data = new Intent();
        Map<String, String> extras = safedk_RemoteMessage_getData_9d251b7910efb1204077739c0aa86d5d(remoteMessage);
        for (Map.Entry<String, String> entry : extras.entrySet()) {
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(data, entry.getKey(), entry.getValue());
        }
        return data;
    }

    private void sendRegistrationToServer(Context context, String token) {
        if (getUserSubscribeStatus(context) || FunNetworks.getIsSubscribedToPush(context).booleanValue()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Refreshed token sent to BE: %s", (Object) token);
            PushHandler.onRegistered(getBaseContext(), "FCM|" + token);
        }
    }

    public void checkToken(final Context context) {
        safedk_Task_addOnSuccessListener_dc02df8a6582eee8f1dd7cb689f88009(FirebaseInstanceId.getInstance().getInstanceId(), new OnSuccessListener<InstanceIdResult>() { // from class: com.outfit7.funnetworks.push.O7FirebaseMessagingService.1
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

            public static void safedk_O7FirebaseMessagingService_setToken_b5f8e6b989e1e42007e52671a1581903(O7FirebaseMessagingService p0, Context p1, String p2) {
                Logger.d("FirebaseCloudMessaging|SafeDK: Call> Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->setToken(Landroid/content/Context;Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->setToken(Landroid/content/Context;Ljava/lang/String;)V");
                    p0.setToken(p1, p2);
                    startTimeStats.stopMeasure("Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->setToken(Landroid/content/Context;Ljava/lang/String;)V");
                }
            }

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public void onSuccess(InstanceIdResult instanceIdResult) {
                if (!instanceIdResult.getToken().equals(safedk_O7FirebaseMessagingService_getToken_14f44c0dd81bafce8f54062da3e093ff(O7FirebaseMessagingService.this, context))) {
                    safedk_O7FirebaseMessagingService_setToken_b5f8e6b989e1e42007e52671a1581903(O7FirebaseMessagingService.this, context, instanceIdResult.getToken());
                }
            }
        });
    }

    public String getToken(Context context) {
        return context.getSharedPreferences("prefs", 0).getString(FB_TOKEN, null);
    }

    public void setToken(Context context, String token) {
        context.getSharedPreferences("prefs", 0).edit().putString(FB_TOKEN, token).apply();
    }

    public boolean getUserSubscribeStatus(Context context) {
        return context.getSharedPreferences("prefs", 0).getBoolean(FB_STATE, false);
    }

    public void setUserSubscribeStatus(Context context, boolean status) {
        context.getSharedPreferences("prefs", 0).edit().putBoolean(FB_STATE, status).apply();
    }
}
