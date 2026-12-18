package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class zzbh extends zzau {
    private final zzx zzsq;

    zzbh(zzaw zzawVar) {
        super(zzawVar);
        this.zzsq = new zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
        zzca().zzad().zzb(this.zzsq);
        zzdh zzdhVarZzce = zzce();
        String strZzaj = zzdhVarZzce.zzaj();
        if (strZzaj != null) {
            this.zzsq.setAppName(strZzaj);
        }
        String strZzak = zzdhVarZzce.zzak();
        if (strZzak != null) {
            this.zzsq.setAppVersion(strZzak);
        }
    }

    public final zzx zzdf() {
        zzcl();
        return this.zzsq;
    }
}
