package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzbp extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.EVENT.toString();
    private final zzfb zzazh;

    public zzbp(zzfb zzfbVar) {
        super(ID, new String[0]);
        this.zzazh = zzfbVar;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        String strZzpj = this.zzazh.zzpj();
        if (strZzpj == null) {
            return zzgj.zzqg();
        }
        return zzgj.zzj(strZzpj);
    }
}
