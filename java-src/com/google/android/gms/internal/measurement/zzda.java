package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
final class zzda implements zzcd {
    private final /* synthetic */ Runnable zzacf;
    private final /* synthetic */ zzcx zzacg;

    zzda(zzcx zzcxVar, Runnable runnable) {
        this.zzacg = zzcxVar;
        this.zzacf = runnable;
    }

    @Override // com.google.android.gms.internal.measurement.zzcd
    public final void zza(Throwable th) {
        this.zzacg.handler.post(this.zzacf);
    }
}
