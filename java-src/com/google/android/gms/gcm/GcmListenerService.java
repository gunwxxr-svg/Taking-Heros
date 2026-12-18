package com.google.android.gms.gcm;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GcmListenerService extends com.google.android.gms.iid.zze {
    /* JADX WARN: Illegal instructions before constructor call */
    public GcmListenerService() {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmListenerService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/GcmListenerService;-><init>()V");
    }

    private GcmListenerService(StartTimeStats p1) {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/GcmListenerService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.gcm|Lcom/google/android/gms/gcm/GcmListenerService;-><init>()V")) {
        }
    }

    static void zzd(Bundle bundle) {
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next != null && next.startsWith("google.c.")) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00f4  */
    @Override // com.google.android.gms.iid.zze
    public void handleIntent(Intent intent) {
        boolean z;
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction())) {
            String strValueOf = String.valueOf(intent.getAction());
            Log.w("GcmListenerService", strValueOf.length() != 0 ? "Unknown intent action: ".concat(strValueOf) : new String("Unknown intent action: "));
        }
        String stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = GoogleCloudMessaging.MESSAGE_TYPE_MESSAGE;
        }
        switch (stringExtra) {
            case "gcm":
                Bundle extras = intent.getExtras();
                extras.remove("message_type");
                extras.remove("android.support.content.wakelockid");
                if ("1".equals(zzd.zzd(extras, "gcm.n.e")) || zzd.zzd(extras, "gcm.n.icon") != null) {
                    if (((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
                        z = false;
                    } else {
                        int iMyPid = Process.myPid();
                        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) getSystemService("activity")).getRunningAppProcesses();
                        if (runningAppProcesses != null) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    ActivityManager.RunningAppProcessInfo next = it.next();
                                    if (next.pid == iMyPid) {
                                        z = next.importance == 100;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        } else {
                            z = false;
                        }
                    }
                    if (!z) {
                        zzd.zzd(this).zze(extras);
                    } else {
                        Bundle bundle = new Bundle();
                        Iterator<String> it2 = extras.keySet().iterator();
                        while (it2.hasNext()) {
                            String next2 = it2.next();
                            String string = extras.getString(next2);
                            if (next2.startsWith("gcm.notification.")) {
                                next2 = next2.replace("gcm.notification.", "gcm.n.");
                            }
                            if (next2.startsWith("gcm.n.")) {
                                if (!"gcm.n.e".equals(next2)) {
                                    bundle.putString(next2.substring(6), string);
                                }
                                it2.remove();
                            }
                        }
                        String string2 = bundle.getString("sound2");
                        if (string2 != null) {
                            bundle.remove("sound2");
                            bundle.putString("sound", string2);
                        }
                        if (!bundle.isEmpty()) {
                            extras.putBundle("notification", bundle);
                        }
                    }
                    break;
                }
                String string3 = extras.getString("from");
                extras.remove("from");
                zzd(extras);
                onMessageReceived(string3, extras);
                break;
            case "deleted_messages":
                onDeletedMessages();
                break;
            case "send_event":
                onMessageSent(intent.getStringExtra("google.message_id"));
                break;
            case "send_error":
                String stringExtra2 = intent.getStringExtra("google.message_id");
                if (stringExtra2 == null) {
                    stringExtra2 = intent.getStringExtra("message_id");
                }
                onSendError(stringExtra2, intent.getStringExtra("error"));
                break;
            default:
                String strValueOf2 = String.valueOf(stringExtra);
                Log.w("GcmListenerService", strValueOf2.length() != 0 ? "Received message with unknown type: ".concat(strValueOf2) : new String("Received message with unknown type: "));
                break;
        }
    }

    public void onDeletedMessages() {
    }

    public void onMessageReceived(String str, Bundle bundle) {
    }

    public void onMessageSent(String str) {
    }

    public void onSendError(String str, String str2) {
    }
}
