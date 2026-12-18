package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzar implements Runnable {
    private final /* synthetic */ zzal zzvs;
    private final /* synthetic */ zzcd zzvx;

    zzar(zzal zzalVar, zzcd zzcdVar) {
        this.zzvs = zzalVar;
        this.zzvx = zzcdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzvs.zzvq.zzb(this.zzvx);
    }
}
