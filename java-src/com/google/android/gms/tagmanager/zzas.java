package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzas extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.CUSTOM_VAR.toString();
    private static final String NAME = com.google.android.gms.internal.measurement.zzb.NAME.toString();
    private static final String zzbay = com.google.android.gms.internal.measurement.zzb.DEFAULT_VALUE.toString();
    private final DataLayer zzazg;

    public zzas(DataLayer dataLayer) {
        super(ID, NAME);
        this.zzazg = dataLayer;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        Object obj = this.zzazg.get(zzgj.zzc(map.get(NAME)));
        if (obj == null) {
            com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzbay);
            if (zzpVar == null) {
                return zzgj.zzqg();
            }
            return zzpVar;
        }
        return zzgj.zzj(obj);
    }
}
