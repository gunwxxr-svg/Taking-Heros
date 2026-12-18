package com.google.android.gms.tagmanager;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
final class zzae implements zzdh<com.google.android.gms.internal.measurement.zzo> {
    private final /* synthetic */ zzy zzbai;

    private zzae(zzy zzyVar) {
        this.zzbai = zzyVar;
    }

    @Override // com.google.android.gms.tagmanager.zzdh
    public final void zzt(int i) {
        if (i == zzcz.zzbcx) {
            this.zzbai.zzazz.zzns();
        }
        synchronized (this.zzbai) {
            if (!this.zzbai.isReady()) {
                if (this.zzbai.zzbac != null) {
                    this.zzbai.setResult(this.zzbai.zzbac);
                } else {
                    this.zzbai.setResult(this.zzbai.createFailedResult(Status.RESULT_TIMEOUT));
                }
            }
        }
        this.zzbai.zzap(this.zzbai.zzazz.zznr());
    }

    @Override // com.google.android.gms.tagmanager.zzdh
    public final void zzno() {
    }

    @Override // com.google.android.gms.tagmanager.zzdh
    public final /* synthetic */ void onSuccess(com.google.android.gms.internal.measurement.zzo zzoVar) {
        com.google.android.gms.internal.measurement.zzo zzoVar2 = zzoVar;
        this.zzbai.zzazz.zznt();
        synchronized (this.zzbai) {
            if (zzoVar2.zzqg == null) {
                if (this.zzbai.zzbae.zzqg == null) {
                    zzdi.e("Current resource is null; network resource is also null");
                    this.zzbai.zzap(this.zzbai.zzazz.zznr());
                    return;
                }
                zzoVar2.zzqg = this.zzbai.zzbae.zzqg;
            }
            this.zzbai.zza(zzoVar2, this.zzbai.zzrz.currentTimeMillis(), false);
            zzdi.v(new StringBuilder(58).append("setting refresh time to current time: ").append(this.zzbai.zzazk).toString());
            if (!this.zzbai.zznn()) {
                this.zzbai.zza(zzoVar2);
            }
        }
    }

    /* synthetic */ zzae(zzy zzyVar, zzz zzzVar) {
        this(zzyVar);
    }
}
