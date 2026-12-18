package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class zzfz extends zzef {
    public zzfz(String str) {
        super(str);
    }

    protected abstract boolean zza(String str, String str2, Map<String, com.google.android.gms.internal.measurement.zzp> map);

    @Override // com.google.android.gms.tagmanager.zzef
    protected final boolean zza(com.google.android.gms.internal.measurement.zzp zzpVar, com.google.android.gms.internal.measurement.zzp zzpVar2, Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        String strZzc = zzgj.zzc(zzpVar);
        String strZzc2 = zzgj.zzc(zzpVar2);
        if (strZzc == zzgj.zzqf() || strZzc2 == zzgj.zzqf()) {
            return false;
        }
        return zza(strZzc, strZzc2, map);
    }
}
