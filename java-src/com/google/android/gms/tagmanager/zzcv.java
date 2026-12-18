package com.google.android.gms.tagmanager;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzcv extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.INSTALL_REFERRER.toString();
    private static final String zzayx = com.google.android.gms.internal.measurement.zzb.COMPONENT.toString();
    private final Context zzri;

    public zzcv(Context context) {
        super(ID, new String[0]);
        this.zzri = context;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        String strZzg = zzcw.zzg(this.zzri, map.get(zzayx) != null ? zzgj.zzc(map.get(zzayx)) : null);
        return strZzg != null ? zzgj.zzj(strZzg) : zzgj.zzqg();
    }
}
