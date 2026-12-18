package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzru;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.android.gms.internal.measurement.zzrx;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzda {
    public static zzrw zzdr(String str) throws JSONException {
        com.google.android.gms.internal.measurement.zzp zzpVarZzj = zzgj.zzj(zzh(new JSONObject(str)));
        zzrx zzrxVarZzsr = zzrw.zzsr();
        for (int i = 0; i < zzpVarZzj.zzqk.length; i++) {
            zzrxVarZzsr.zzc(zzru.zzsp().zzb(com.google.android.gms.internal.measurement.zzb.INSTANCE_NAME.toString(), zzpVarZzj.zzqk[i]).zzb(com.google.android.gms.internal.measurement.zzb.FUNCTION.toString(), zzgj.zzeb(zzt.zznd())).zzb(zzt.zzne(), zzpVarZzj.zzql[i]).zzsq());
        }
        return zzrxVarZzsr.zzst();
    }

    @VisibleForTesting
    private static Object zzh(Object obj) throws JSONException {
        if (obj instanceof JSONArray) {
            throw new RuntimeException("JSONArrays are not supported");
        }
        if (JSONObject.NULL.equals(obj)) {
            throw new RuntimeException("JSON nulls are not supported");
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, zzh(jSONObject.get(next)));
            }
            return map;
        }
        return obj;
    }
}
