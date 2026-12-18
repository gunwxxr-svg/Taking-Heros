package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.util.Log;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class zzd {
    final Intent intent;
    private final BroadcastReceiver.PendingResult zzp;
    private boolean zzq = false;
    private final ScheduledFuture<?> zzr;

    zzd(final Intent intent, BroadcastReceiver.PendingResult pendingResult, ScheduledExecutorService scheduledExecutorService) {
        this.intent = intent;
        this.zzp = pendingResult;
        this.zzr = scheduledExecutorService.schedule(new Runnable(this, intent) { // from class: com.google.firebase.iid.zze
            private final zzd zzs;
            private final Intent zzt;

            {
                this.zzs = this;
                this.zzt = intent;
            }

            public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
                return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzd zzdVar = this.zzs;
                String strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0 = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(this.zzt);
                Log.w("EnhancedIntentService", new StringBuilder(String.valueOf(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0).length() + 61).append("Service took too long to process intent: ").append(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0).append(" App may get closed.").toString());
                zzdVar.finish();
            }
        }, 9000L, TimeUnit.MILLISECONDS);
    }

    final synchronized void finish() {
        if (!this.zzq) {
            this.zzp.finish();
            this.zzr.cancel(false);
            this.zzq = true;
        }
    }
}
