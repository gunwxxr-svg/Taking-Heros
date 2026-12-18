package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.measurement.zzrq;

/* JADX INFO: loaded from: classes.dex */
final class zzez implements Runnable {
    private final /* synthetic */ zzex zzben;
    private final /* synthetic */ zzrq zzbeo;

    zzez(zzex zzexVar, zzrq zzrqVar) {
        this.zzben = zzexVar;
        this.zzbeo = zzrqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzben.zzb(this.zzbeo);
    }
}
