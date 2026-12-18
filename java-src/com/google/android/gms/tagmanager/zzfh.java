package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes.dex */
final class zzfh {
    private zzdz<com.google.android.gms.internal.measurement.zzp> zzbff;
    private com.google.android.gms.internal.measurement.zzp zzbfg;

    public zzfh(zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVar, com.google.android.gms.internal.measurement.zzp zzpVar) {
        this.zzbff = zzdzVar;
        this.zzbfg = zzpVar;
    }

    public final zzdz<com.google.android.gms.internal.measurement.zzp> zzpl() {
        return this.zzbff;
    }

    public final com.google.android.gms.internal.measurement.zzp zzpm() {
        return this.zzbfg;
    }

    public final int getSize() {
        return (this.zzbfg == null ? 0 : this.zzbfg.zzza()) + this.zzbff.getObject().zzza();
    }
}
