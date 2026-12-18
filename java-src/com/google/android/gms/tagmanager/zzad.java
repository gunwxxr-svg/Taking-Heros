package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.measurement.zzrq;

/* JADX INFO: loaded from: classes2.dex */
final class zzad implements zzdh<zzrq> {
    private final /* synthetic */ zzy zzbai;

    private zzad(zzy zzyVar) {
        this.zzbai = zzyVar;
    }

    @Override // com.google.android.gms.tagmanager.zzdh
    public final void zzt(int i) {
        if (this.zzbai.zzbad) {
            return;
        }
        this.zzbai.zzap(0L);
    }

    @Override // com.google.android.gms.tagmanager.zzdh
    public final void zzno() {
    }

    @Override // com.google.android.gms.tagmanager.zzdh
    public final /* synthetic */ void onSuccess(zzrq zzrqVar) {
        com.google.android.gms.internal.measurement.zzo zzoVar;
        zzrq zzrqVar2 = zzrqVar;
        if (zzrqVar2.zzbpt != null) {
            zzoVar = zzrqVar2.zzbpt;
        } else {
            com.google.android.gms.internal.measurement.zzl zzlVar = zzrqVar2.zzqg;
            zzoVar = new com.google.android.gms.internal.measurement.zzo();
            zzoVar.zzqg = zzlVar;
            zzoVar.zzqf = null;
            zzoVar.zzqh = zzlVar.version;
        }
        this.zzbai.zza(zzoVar, zzrqVar2.zzbps, true);
    }

    /* synthetic */ zzad(zzy zzyVar, zzz zzzVar) {
        this(zzyVar);
    }
}
