package com.google.firebase.messaging;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.gcm.GoogleCloudMessaging;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.iid.zzab;
import com.google.firebase.iid.zzav;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseMessagingService extends com.google.firebase.iid.zzb {
    private static final Queue<String> zzdr = null;

    static {
        Logger.d("FirebaseCloudMessaging|SafeDK: Execution> Lcom/google/firebase/messaging/FirebaseMessagingService;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/google/firebase/messaging/FirebaseMessagingService;-><clinit>()V");
            safedk_FirebaseMessagingService_clinit_47067ad1f96da55cea11a4d2920ce9b7();
            startTimeStats.stopMeasure("Lcom/google/firebase/messaging/FirebaseMessagingService;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FirebaseMessagingService() {
        Logger.d("FirebaseCloudMessaging|SafeDK: Execution> Lcom/google/firebase/messaging/FirebaseMessagingService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/firebase/messaging/FirebaseMessagingService;-><init>()V");
    }

    private FirebaseMessagingService(StartTimeStats p1) {
        Logger.d("FirebaseCloudMessaging|SafeDK: Execution> Lcom/google/firebase/messaging/FirebaseMessagingService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.firebase.messaging|Lcom/google/firebase/messaging/FirebaseMessagingService;-><init>()V")) {
        }
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Parcelable safedk_Intent_getParcelableExtra_328ad686c76ed7a6cef00c70db320cfe(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;");
        return p0 == null ? (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;") : p0.getParcelableExtra(p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @WorkerThread
    public void onMessageReceived(RemoteMessage remoteMessage) {
    }

    @WorkerThread
    public void onDeletedMessages() {
    }

    @WorkerThread
    public void onMessageSent(String str) {
    }

    @WorkerThread
    public void onSendError(String str, Exception exc) {
    }

    @WorkerThread
    public void onNewToken(String str) {
    }

    @Override // com.google.firebase.iid.zzb
    protected final Intent zzb(Intent intent) {
        return zzav.zzai().zzaj();
    }

    @Override // com.google.firebase.iid.zzb
    public final boolean zzc(Intent intent) {
        if ("com.google.firebase.messaging.NOTIFICATION_OPEN".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent))) {
            PendingIntent pendingIntent = (PendingIntent) safedk_Intent_getParcelableExtra_328ad686c76ed7a6cef00c70db320cfe(intent, "pending_intent");
            if (pendingIntent != null) {
                try {
                    pendingIntent.send();
                } catch (PendingIntent.CanceledException e) {
                    Log.e("FirebaseMessaging", "Notification pending intent canceled");
                }
            }
            if (MessagingAnalytics.shouldUploadMetrics(intent)) {
                MessagingAnalytics.logNotificationOpen(intent);
            }
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.iid.zzb
    public final void zzd(Intent intent) {
        Task<Void> taskZza;
        boolean z;
        byte b = 0;
        String strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0 = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent);
        if ("com.google.android.c2dm.intent.RECEIVE".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0) || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.message_id");
            if (TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412)) {
                taskZza = Tasks.forResult(null);
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("google.message_id", strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                taskZza = zzab.zzc(this).zza(2, bundle);
            }
            if (TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412)) {
                z = false;
            } else if (zzdr.contains(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    String strValueOf = String.valueOf(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                    Log.d("FirebaseMessaging", strValueOf.length() != 0 ? "Received duplicate message: ".concat(strValueOf) : new String("Received duplicate message: "));
                }
                z = true;
            } else {
                if (zzdr.size() >= 10) {
                    zzdr.remove();
                }
                zzdr.add(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                z = false;
            }
            if (!z) {
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "message_type");
                if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 == null) {
                    strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = GoogleCloudMessaging.MESSAGE_TYPE_MESSAGE;
                }
                switch (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413.hashCode()) {
                    case -2062414158:
                        b = !strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413.equals(GoogleCloudMessaging.MESSAGE_TYPE_DELETED) ? (byte) -1 : (byte) 1;
                        break;
                    case 102161:
                        if (!strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413.equals(GoogleCloudMessaging.MESSAGE_TYPE_MESSAGE)) {
                            b = -1;
                        }
                        break;
                    case 814694033:
                        b = !strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413.equals(GoogleCloudMessaging.MESSAGE_TYPE_SEND_ERROR) ? (byte) -1 : (byte) 3;
                        break;
                    case 814800675:
                        b = !strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413.equals(GoogleCloudMessaging.MESSAGE_TYPE_SEND_EVENT) ? (byte) -1 : (byte) 2;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        if (MessagingAnalytics.shouldUploadMetrics(intent)) {
                            MessagingAnalytics.logNotificationReceived(intent);
                        }
                        Bundle bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent);
                        if (bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f == null) {
                            bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f = new Bundle();
                        }
                        bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.remove("android.support.content.wakelockid");
                        if (zza.zzf(bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f)) {
                            if (!new zza(this).zzh(bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f)) {
                                if (MessagingAnalytics.shouldUploadMetrics(intent)) {
                                    MessagingAnalytics.logNotificationForeground(intent);
                                }
                                onMessageReceived(new RemoteMessage(bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f));
                            }
                        } else {
                            onMessageReceived(new RemoteMessage(bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f));
                        }
                        break;
                    case 1:
                        onDeletedMessages();
                        break;
                    case 2:
                        onMessageSent(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.message_id"));
                        break;
                    case 3:
                        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.message_id");
                        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 == null) {
                            strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "message_id");
                        }
                        onSendError(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414, new SendException(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "error")));
                        break;
                    default:
                        String strValueOf2 = String.valueOf(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413);
                        Log.w("FirebaseMessaging", strValueOf2.length() != 0 ? "Received message with unknown type: ".concat(strValueOf2) : new String("Received message with unknown type: "));
                        break;
                }
            }
            try {
                Tasks.await(taskZza, 1L, TimeUnit.SECONDS);
                return;
            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                String strValueOf3 = String.valueOf(e);
                Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strValueOf3).length() + 20).append("Message ack failed: ").append(strValueOf3).toString());
                return;
            }
        }
        if ("com.google.firebase.messaging.NOTIFICATION_DISMISS".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            if (MessagingAnalytics.shouldUploadMetrics(intent)) {
                MessagingAnalytics.logNotificationDismiss(intent);
            }
        } else if ("com.google.firebase.messaging.NEW_TOKEN".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            onNewToken(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, SchemaSymbols.ATTVAL_TOKEN));
        } else {
            String strValueOf4 = String.valueOf(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent));
            Log.d("FirebaseMessaging", strValueOf4.length() != 0 ? "Unknown intent action: ".concat(strValueOf4) : new String("Unknown intent action: "));
        }
    }

    static void zzj(Bundle bundle) {
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next != null && next.startsWith("google.c.")) {
                it.remove();
            }
        }
    }

    static void safedk_FirebaseMessagingService_clinit_47067ad1f96da55cea11a4d2920ce9b7() {
        zzdr = new ArrayDeque(10);
    }
}
