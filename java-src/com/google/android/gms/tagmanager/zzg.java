package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.Uri;
import com.tapjoy.TapjoyConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzg implements DataLayer.zzb {
    private final Context zzri;

    public zzg(Context context) {
        this.zzri = context;
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzb
    public final void zzf(Map<String, Object> map) {
        String queryParameter;
        Object obj;
        Object obj2 = map.get("gtm.url");
        Object obj3 = (obj2 == null && (obj = map.get("gtm")) != null && (obj instanceof Map)) ? ((Map) obj).get("url") : obj2;
        if (obj3 != null && (obj3 instanceof String) && (queryParameter = Uri.parse((String) obj3).getQueryParameter(TapjoyConstants.TJC_REFERRER)) != null) {
            zzcw.zzh(this.zzri, queryParameter);
        }
    }
}
