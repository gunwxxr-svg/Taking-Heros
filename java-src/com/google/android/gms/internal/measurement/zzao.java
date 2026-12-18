package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzao implements Runnable {
    private final /* synthetic */ zzal zzvs;
    private final /* synthetic */ String zzvu;
    private final /* synthetic */ Runnable zzvv;

    zzao(zzal zzalVar, String str, Runnable runnable) {
        this.zzvs = zzalVar;
        this.zzvu = str;
        this.zzvv = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzvs.zzvq.zzy(this.zzvu);
        if (this.zzvv != null) {
            this.zzvv.run();
        }
    }
}
