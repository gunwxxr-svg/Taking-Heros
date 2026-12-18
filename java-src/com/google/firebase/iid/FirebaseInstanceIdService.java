package com.google.firebase.iid;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FirebaseInstanceIdService extends zzb {
    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // com.google.firebase.iid.zzb
    protected final Intent zzb(Intent intent) {
        return zzav.zzai().zzda.poll();
    }

    @Override // com.google.firebase.iid.zzb
    public final void zzd(Intent intent) {
        if ("com.google.firebase.iid.TOKEN_REFRESH".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent))) {
            onTokenRefresh();
            return;
        }
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "CMD");
        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent));
                Log.d("FirebaseInstanceId", new StringBuilder(String.valueOf(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412).length() + 21 + String.valueOf(strValueOf).length()).append("Received command: ").append(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412).append(" - ").append(strValueOf).toString());
            }
            if ("RST".equals(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412) || "RST_FULL".equals(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412)) {
                FirebaseInstanceId.getInstance().zzm();
            } else if ("SYNC".equals(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412)) {
                FirebaseInstanceId.getInstance().zzq();
            }
        }
    }

    @WorkerThread
    @Deprecated
    public void onTokenRefresh() {
    }
}
