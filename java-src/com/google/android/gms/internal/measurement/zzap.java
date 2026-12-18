package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzap implements Runnable {
    private final /* synthetic */ zzal zzvs;
    private final /* synthetic */ zzck zzvw;

    zzap(zzal zzalVar, zzck zzckVar) {
        this.zzvs = zzalVar;
        this.zzvw = zzckVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.zzvs.zzvq.zza(this.zzvw);
    }
}
