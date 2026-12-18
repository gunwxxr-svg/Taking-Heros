package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes.dex */
final class zzfp implements Runnable {
    private final /* synthetic */ zzfn zzbfz;

    zzfp(zzfn zzfnVar) {
        this.zzbfz = zzfnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzbfz.zzbfp.dispatch();
    }
}
