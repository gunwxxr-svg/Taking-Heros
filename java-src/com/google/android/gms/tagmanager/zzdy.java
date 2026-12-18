package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzdy extends zzef {
    public zzdy(String str) {
        super(str);
    }

    protected abstract boolean zza(zzgi zzgiVar, zzgi zzgiVar2, Map<String, com.google.android.gms.internal.measurement.zzp> map);

    @Override // com.google.android.gms.tagmanager.zzef
    protected final boolean zza(com.google.android.gms.internal.measurement.zzp zzpVar, com.google.android.gms.internal.measurement.zzp zzpVar2, Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        zzgi zzgiVarZzd = zzgj.zzd(zzpVar);
        zzgi zzgiVarZzd2 = zzgj.zzd(zzpVar2);
        if (zzgiVarZzd == zzgj.zzqe() || zzgiVarZzd2 == zzgj.zzqe()) {
            return false;
        }
        return zza(zzgiVarZzd, zzgiVarZzd2, map);
    }
}
