package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes2.dex */
final class zzav implements Runnable {
    private final /* synthetic */ zzat zzbbf;
    private final /* synthetic */ zzaq zzbbg;

    zzav(zzat zzatVar, zzaq zzaqVar) {
        this.zzbbf = zzatVar;
        this.zzbbg = zzaqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzbbg.zzd(this.zzbbf.zzny());
    }
}
