package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzh extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.ADWORDS_CLICK_REFERRER.toString();
    private static final String zzayx = com.google.android.gms.internal.measurement.zzb.COMPONENT.toString();
    private static final String zzayy = com.google.android.gms.internal.measurement.zzb.CONVERSION_ID.toString();
    private final Context zzri;

    public zzh(Context context) {
        super(ID, zzayy);
        this.zzri = context;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzayy);
        if (zzpVar == null) {
            return zzgj.zzqg();
        }
        String strZzc = zzgj.zzc(zzpVar);
        com.google.android.gms.internal.measurement.zzp zzpVar2 = map.get(zzayx);
        String strZzc2 = zzpVar2 != null ? zzgj.zzc(zzpVar2) : null;
        Context context = this.zzri;
        String string = zzcw.zzbcl.get(strZzc);
        if (string == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_click_referrers", 0);
            if (sharedPreferences != null) {
                string = sharedPreferences.getString(strZzc, "");
            } else {
                string = "";
            }
            zzcw.zzbcl.put(strZzc, string);
        }
        String strZzv = zzcw.zzv(string, strZzc2);
        return strZzv != null ? zzgj.zzj(strZzv) : zzgj.zzqg();
    }
}
