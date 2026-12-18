package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzan implements Runnable {
    private final /* synthetic */ zzal zzvs;
    private final /* synthetic */ boolean zzvt;

    zzan(zzal zzalVar, boolean z) {
        this.zzvs = zzalVar;
        this.zzvt = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzvs.zzvq.zzdm();
    }
}
