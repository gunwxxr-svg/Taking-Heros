package com.google.android.gms.tagmanager;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzei extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.RANDOM.toString();
    private static final String zzbdy = com.google.android.gms.internal.measurement.zzb.MIN.toString();
    private static final String zzbdz = com.google.android.gms.internal.measurement.zzb.MAX.toString();

    public zzei() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        double dDoubleValue;
        double dDoubleValue2;
        com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzbdy);
        com.google.android.gms.internal.measurement.zzp zzpVar2 = map.get(zzbdz);
        if (zzpVar == null || zzpVar == zzgj.zzqg() || zzpVar2 == null || zzpVar2 == zzgj.zzqg()) {
            dDoubleValue = 2.147483647E9d;
            dDoubleValue2 = 0.0d;
        } else {
            zzgi zzgiVarZzd = zzgj.zzd(zzpVar);
            zzgi zzgiVarZzd2 = zzgj.zzd(zzpVar2);
            if (zzgiVarZzd == zzgj.zzqe() || zzgiVarZzd2 == zzgj.zzqe()) {
                dDoubleValue = 2.147483647E9d;
                dDoubleValue2 = 0.0d;
            } else {
                dDoubleValue2 = zzgiVarZzd.doubleValue();
                dDoubleValue = zzgiVarZzd2.doubleValue();
                if (dDoubleValue2 > dDoubleValue) {
                    dDoubleValue = 2.147483647E9d;
                    dDoubleValue2 = 0.0d;
                }
            }
        }
        return zzgj.zzj(Long.valueOf(Math.round(((dDoubleValue - dDoubleValue2) * Math.random()) + dDoubleValue2)));
    }
}
