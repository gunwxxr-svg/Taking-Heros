package com.google.android.gms.tagmanager;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzaz extends zzgh {
    private static final String ID = com.google.android.gms.internal.measurement.zza.DATA_LAYER_WRITE.toString();
    private static final String VALUE = com.google.android.gms.internal.measurement.zzb.VALUE.toString();
    private static final String zzbbj = com.google.android.gms.internal.measurement.zzb.CLEAR_PERSISTENT_DATA_LAYER_PREFIX.toString();
    private final DataLayer zzazg;

    public zzaz(DataLayer dataLayer) {
        super(ID, VALUE);
        this.zzazg = dataLayer;
    }

    @Override // com.google.android.gms.tagmanager.zzgh
    public final void zzg(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        String strZzc;
        com.google.android.gms.internal.measurement.zzp zzpVar = map.get(VALUE);
        if (zzpVar != null && zzpVar != zzgj.zzqa()) {
            Object objZzh = zzgj.zzh(zzpVar);
            if (objZzh instanceof List) {
                for (Object obj : (List) objZzh) {
                    if (obj instanceof Map) {
                        this.zzazg.push((Map) obj);
                    }
                }
            }
        }
        com.google.android.gms.internal.measurement.zzp zzpVar2 = map.get(zzbbj);
        if (zzpVar2 != null && zzpVar2 != zzgj.zzqa() && (strZzc = zzgj.zzc(zzpVar2)) != zzgj.zzqf()) {
            this.zzazg.zzdd(strZzc);
        }
    }
}
