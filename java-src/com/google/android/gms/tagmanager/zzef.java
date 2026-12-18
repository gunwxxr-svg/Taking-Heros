package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public abstract class zzef extends zzbq {
    private static final String zzbbt = com.google.android.gms.internal.measurement.zzb.ARG0.toString();
    private static final String zzbdp = com.google.android.gms.internal.measurement.zzb.ARG1.toString();

    public zzef(String str) {
        super(str, zzbbt, zzbdp);
    }

    protected abstract boolean zza(com.google.android.gms.internal.measurement.zzp zzpVar, com.google.android.gms.internal.measurement.zzp zzpVar2, Map<String, com.google.android.gms.internal.measurement.zzp> map);

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        Iterator<com.google.android.gms.internal.measurement.zzp> it = map.values().iterator();
        while (it.hasNext()) {
            if (it.next() == zzgj.zzqg()) {
                return zzgj.zzj(false);
            }
        }
        com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzbbt);
        com.google.android.gms.internal.measurement.zzp zzpVar2 = map.get(zzbdp);
        return zzgj.zzj(Boolean.valueOf((zzpVar == null || zzpVar2 == null) ? false : zza(zzpVar, zzpVar2, map)));
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final /* bridge */ /* synthetic */ Set zzol() {
        return super.zzol();
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final /* bridge */ /* synthetic */ String zzok() {
        return super.zzok();
    }
}
