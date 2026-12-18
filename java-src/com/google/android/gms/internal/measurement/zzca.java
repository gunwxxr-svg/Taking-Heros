package com.google.android.gms.internal.measurement;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
final class zzca implements Runnable {
    private final /* synthetic */ zzbz zzyq;

    zzca(zzbz zzbzVar) {
        this.zzyq = zzbzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.zzyq.zzvy.zzca().zza(this);
            return;
        }
        boolean zZzej = this.zzyq.zzej();
        zzbz.zza(this.zzyq, 0L);
        if (zZzej) {
            this.zzyq.run();
        }
    }
}
