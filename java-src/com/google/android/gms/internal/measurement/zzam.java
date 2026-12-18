package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzam implements Runnable {
    private final /* synthetic */ int zzvr;
    private final /* synthetic */ zzal zzvs;

    zzam(zzal zzalVar, int i) {
        this.zzvs = zzalVar;
        this.zzvr = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzvs.zzvq.zzg(((long) this.zzvr) * 1000);
    }
}
