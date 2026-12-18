package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
class zzm extends zzgh {
    private static final String ID = com.google.android.gms.internal.measurement.zza.ARBITRARY_PIXEL.toString();
    private static final String URL = com.google.android.gms.internal.measurement.zzb.URL.toString();
    private static final String zzayz = com.google.android.gms.internal.measurement.zzb.ADDITIONAL_PARAMS.toString();
    private static final String zzaza = com.google.android.gms.internal.measurement.zzb.UNREPEATABLE.toString();
    private static final String zzazb;
    private static final Set<String> zzazc;
    private final zza zzazd;
    private final Context zzri;

    /* JADX INFO: loaded from: classes3.dex */
    public interface zza {
        zzbx zznc();
    }

    public zzm(Context context) {
        this(context, new zzn(context));
    }

    @VisibleForTesting
    private zzm(Context context, zza zzaVar) {
        super(ID, URL);
        this.zzazd = zzaVar;
        this.zzri = context;
    }

    @Override // com.google.android.gms.tagmanager.zzgh
    public final void zzg(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        String str;
        String str2;
        String strZzc = map.get(zzaza) != null ? zzgj.zzc(map.get(zzaza)) : null;
        if (strZzc == null || !zzcx(strZzc)) {
            Uri.Builder builderBuildUpon = Uri.parse(zzgj.zzc(map.get(URL))).buildUpon();
            com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzayz);
            if (zzpVar != null) {
                Object objZzh = zzgj.zzh(zzpVar);
                if (!(objZzh instanceof List)) {
                    String strValueOf = String.valueOf(builderBuildUpon.build().toString());
                    if (strValueOf.length() != 0) {
                        str2 = "ArbitraryPixel: additional params not a list: not sending partial hit: ".concat(strValueOf);
                    } else {
                        str2 = new String("ArbitraryPixel: additional params not a list: not sending partial hit: ");
                    }
                    zzdi.e(str2);
                    return;
                }
                for (Object obj : (List) objZzh) {
                    if (!(obj instanceof Map)) {
                        String strValueOf2 = String.valueOf(builderBuildUpon.build().toString());
                        if (strValueOf2.length() != 0) {
                            str = "ArbitraryPixel: additional params contains non-map: not sending partial hit: ".concat(strValueOf2);
                        } else {
                            str = new String("ArbitraryPixel: additional params contains non-map: not sending partial hit: ");
                        }
                        zzdi.e(str);
                        return;
                    }
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        builderBuildUpon.appendQueryParameter(entry.getKey().toString(), entry.getValue().toString());
                    }
                }
            }
            String string = builderBuildUpon.build().toString();
            this.zzazd.zznc().zzdk(string);
            String strValueOf3 = String.valueOf(string);
            zzdi.v(strValueOf3.length() != 0 ? "ArbitraryPixel: url = ".concat(strValueOf3) : new String("ArbitraryPixel: url = "));
            if (strZzc != null) {
                synchronized (zzm.class) {
                    zzazc.add(strZzc);
                    zzft.zza(this.zzri, zzazb, strZzc, "true");
                }
            }
        }
    }

    private final synchronized boolean zzcx(String str) {
        boolean z = true;
        synchronized (this) {
            if (!zzazc.contains(str)) {
                if (this.zzri.getSharedPreferences(zzazb, 0).contains(str)) {
                    zzazc.add(str);
                } else {
                    z = false;
                }
            }
        }
        return z;
    }

    static {
        String str = ID;
        zzazb = new StringBuilder(String.valueOf(str).length() + 17).append("gtm_").append(str).append("_unrepeatable").toString();
        zzazc = new HashSet();
    }
}
