package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes2.dex */
final class zzaw implements Runnable {
    private final /* synthetic */ zzat zzbbf;
    private final /* synthetic */ String zzbbh;

    zzaw(zzat zzatVar, String str) {
        this.zzbbf = zzatVar;
        this.zzbbh = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzbbf.zzdg(this.zzbbh);
    }
}
