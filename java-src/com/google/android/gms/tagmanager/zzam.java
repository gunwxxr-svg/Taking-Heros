package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzam extends zzbq {
    private final zzan zzbao;
    private static final String ID = com.google.android.gms.internal.measurement.zza.FUNCTION_CALL.toString();
    private static final String zzban = com.google.android.gms.internal.measurement.zzb.FUNCTION_CALL_NAME.toString();
    private static final String zzayz = com.google.android.gms.internal.measurement.zzb.ADDITIONAL_PARAMS.toString();

    public zzam(zzan zzanVar) {
        super(ID, zzban);
        this.zzbao = zzanVar;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return false;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        String strZzc = zzgj.zzc(map.get(zzban));
        HashMap map2 = new HashMap();
        com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzayz);
        if (zzpVar != null) {
            Object objZzh = zzgj.zzh(zzpVar);
            if (!(objZzh instanceof Map)) {
                zzdi.zzab("FunctionCallMacro: expected ADDITIONAL_PARAMS to be a map.");
                return zzgj.zzqg();
            }
            for (Map.Entry entry : ((Map) objZzh).entrySet()) {
                map2.put(entry.getKey().toString(), entry.getValue());
            }
        }
        try {
            return zzgj.zzj(this.zzbao.zza(strZzc, map2));
        } catch (Exception e) {
            String message = e.getMessage();
            zzdi.zzab(new StringBuilder(String.valueOf(strZzc).length() + 34 + String.valueOf(message).length()).append("Custom macro/tag ").append(strZzc).append(" threw exception ").append(message).toString());
            return zzgj.zzqg();
        }
    }
}
