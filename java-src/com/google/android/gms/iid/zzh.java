package com.google.android.gms.iid;

import android.content.Intent;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
final class zzh implements Runnable {
    private final /* synthetic */ Intent zzbb;
    private final /* synthetic */ zzg zzbh;

    zzh(zzg zzgVar, Intent intent) {
        this.zzbh = zzgVar;
        this.zzbb = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String action = this.zzbb.getAction();
        Log.w("EnhancedIntentService", new StringBuilder(String.valueOf(action).length() + 61).append("Service took too long to process intent: ").append(action).append(" App may get closed.").toString());
        this.zzbh.finish();
    }
}
