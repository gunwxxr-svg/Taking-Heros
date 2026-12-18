package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzdk extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.LOWERCASE_STRING.toString();
    private static final String zzbbt = com.google.android.gms.internal.measurement.zzb.ARG0.toString();

    public zzdk() {
        super(ID, zzbbt);
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        return zzgj.zzj(zzgj.zzc(map.get(zzbbt)).toLowerCase());
    }
}
