package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzaa;
import com.google.android.gms.internal.measurement.zzab;
import com.google.android.gms.internal.measurement.zzac;
import com.google.android.gms.internal.measurement.zzad;
import com.google.android.gms.internal.measurement.zzae;
import com.google.android.gms.internal.measurement.zzaf;
import com.google.android.gms.internal.measurement.zzag;
import com.google.android.gms.internal.measurement.zzah;
import com.google.android.gms.internal.measurement.zzai;
import com.google.android.gms.internal.measurement.zzaj;
import com.google.android.gms.internal.measurement.zzat;
import com.google.android.gms.internal.measurement.zzav;
import com.google.android.gms.internal.measurement.zzaw;
import com.google.android.gms.internal.measurement.zzaz;
import com.google.android.gms.internal.measurement.zzck;
import com.google.android.gms.internal.measurement.zzdg;
import com.google.android.gms.internal.measurement.zzx;
import com.google.android.gms.internal.measurement.zzy;
import com.google.android.gms.internal.measurement.zzz;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
import com.my.target.i;
import com.safedk.android.analytics.events.UserDataEvent;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class zzb extends zzat implements zzo {
    private static DecimalFormat zzrb;
    private final zzaw zzqx;
    private final String zzrc;
    private final Uri zzrd;

    public zzb(zzaw zzawVar, String str) {
        this(zzawVar, str, true, false);
    }

    private zzb(zzaw zzawVar, String str, boolean z, boolean z2) {
        super(zzawVar);
        Preconditions.checkNotEmpty(str);
        this.zzqx = zzawVar;
        this.zzrc = str;
        this.zzrd = zzb(this.zzrc);
    }

    static Uri zzb(String str) {
        Preconditions.checkNotEmpty(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(UserDataEvent.a);
        builder.authority("google-analytics.com");
        builder.path(str);
        return builder.build();
    }

    @Override // com.google.android.gms.analytics.zzo
    public final Uri zzo() {
        return this.zzrd;
    }

    @Override // com.google.android.gms.analytics.zzo
    public final void zzb(zzg zzgVar) {
        Preconditions.checkNotNull(zzgVar);
        Preconditions.checkArgument(zzgVar.zzx(), "Can't deliver not submitted measurement");
        Preconditions.checkNotMainThread("deliver should be called on worker thread");
        zzg zzgVarZzs = zzgVar.zzs();
        zzag zzagVar = (zzag) zzgVarZzs.zzb(zzag.class);
        if (TextUtils.isEmpty(zzagVar.zzbc())) {
            zzby().zza(zzc(zzgVarZzs), "Ignoring measurement without type");
            return;
        }
        if (TextUtils.isEmpty(zzagVar.zzbd())) {
            zzby().zza(zzc(zzgVarZzs), "Ignoring measurement without client id");
            return;
        }
        if (!this.zzqx.zzco().getAppOptOut()) {
            double dZzbj = zzagVar.zzbj();
            if (zzdg.zza(dZzbj, zzagVar.zzbd())) {
                zzb("Sampling enabled. Hit sampled out. sampling rate", Double.valueOf(dZzbj));
                return;
            }
            Map<String, String> mapZzc = zzc(zzgVarZzs);
            mapZzc.put("v", "1");
            mapZzc.put("_v", zzav.zzwa);
            mapZzc.put("tid", this.zzrc);
            if (this.zzqx.zzco().isDryRunEnabled()) {
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<String, String> entry : mapZzc.entrySet()) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append(Constants.RequestParameters.EQUAL);
                    sb.append(entry.getValue());
                }
                zzc("Dry run is enabled. GoogleAnalytics would have sent", sb.toString());
                return;
            }
            HashMap map = new HashMap();
            zzdg.zzb(map, ApiHelperImpl.PARAM_UID, zzagVar.zzbe());
            zzx zzxVar = (zzx) zzgVar.zza(zzx.class);
            if (zzxVar != null) {
                zzdg.zzb(map, "an", zzxVar.zzaj());
                zzdg.zzb(map, "aid", zzxVar.zzal());
                zzdg.zzb(map, "av", zzxVar.zzak());
                zzdg.zzb(map, "aiid", zzxVar.zzam());
            }
            mapZzc.put("_s", String.valueOf(zzcc().zza(new zzaz(0L, zzagVar.zzbd(), this.zzrc, !TextUtils.isEmpty(zzagVar.zzbf()), 0L, map))));
            zzcc().zza(new zzck(zzby(), mapZzc, zzgVar.zzv(), true));
        }
    }

    @VisibleForTesting
    private static Map<String, String> zzc(zzg zzgVar) {
        String strValueOf;
        HashMap map = new HashMap();
        zzab zzabVar = (zzab) zzgVar.zza(zzab.class);
        if (zzabVar != null) {
            for (Map.Entry<String, Object> entry : zzabVar.zzaw().entrySet()) {
                Object value = entry.getValue();
                if (value == null) {
                    strValueOf = null;
                } else if (value instanceof String) {
                    strValueOf = (String) value;
                    if (TextUtils.isEmpty(strValueOf)) {
                        strValueOf = null;
                    }
                } else if (value instanceof Double) {
                    Double d = (Double) value;
                    strValueOf = d.doubleValue() != 0.0d ? zza(d.doubleValue()) : null;
                } else if (value instanceof Boolean) {
                    strValueOf = value != Boolean.FALSE ? "1" : null;
                } else {
                    strValueOf = String.valueOf(value);
                }
                if (strValueOf != null) {
                    map.put(entry.getKey(), strValueOf);
                }
            }
        }
        zzag zzagVar = (zzag) zzgVar.zza(zzag.class);
        if (zzagVar != null) {
            zza(map, "t", zzagVar.zzbc());
            zza(map, "cid", zzagVar.zzbd());
            zza(map, ApiHelperImpl.PARAM_UID, zzagVar.zzbe());
            zza(map, "sc", zzagVar.zzbh());
            zza(map, "sf", zzagVar.zzbj());
            zza(map, "ni", zzagVar.zzbi());
            zza(map, "adid", zzagVar.zzbf());
            zza(map, "ate", zzagVar.zzbg());
        }
        zzah zzahVar = (zzah) zzgVar.zza(zzah.class);
        if (zzahVar != null) {
            zza(map, "cd", zzahVar.zzbk());
            zza(map, i.N, zzahVar.zzbl());
            zza(map, "dr", zzahVar.zzbm());
        }
        zzae zzaeVar = (zzae) zzgVar.zza(zzae.class);
        if (zzaeVar != null) {
            zza(map, "ec", zzaeVar.zzbb());
            zza(map, "ea", zzaeVar.getAction());
            zza(map, "el", zzaeVar.getLabel());
            zza(map, "ev", zzaeVar.getValue());
        }
        zzy zzyVar = (zzy) zzgVar.zza(zzy.class);
        if (zzyVar != null) {
            zza(map, "cn", zzyVar.getName());
            zza(map, "cs", zzyVar.getSource());
            zza(map, "cm", zzyVar.zzan());
            zza(map, "ck", zzyVar.zzao());
            zza(map, "cc", zzyVar.zzap());
            zza(map, "ci", zzyVar.getId());
            zza(map, "anid", zzyVar.zzaq());
            zza(map, "gclid", zzyVar.zzar());
            zza(map, "dclid", zzyVar.zzas());
            zza(map, "aclid", zzyVar.zzat());
        }
        zzaf zzafVar = (zzaf) zzgVar.zza(zzaf.class);
        if (zzafVar != null) {
            zza(map, "exd", zzafVar.zzum);
            zza(map, "exf", zzafVar.zzun);
        }
        zzai zzaiVar = (zzai) zzgVar.zza(zzai.class);
        if (zzaiVar != null) {
            zza(map, "sn", zzaiVar.zzvd);
            zza(map, "sa", zzaiVar.zzve);
            zza(map, "st", zzaiVar.zzvf);
        }
        zzaj zzajVar = (zzaj) zzgVar.zza(zzaj.class);
        if (zzajVar != null) {
            zza(map, "utv", zzajVar.zzvg);
            zza(map, "utt", zzajVar.zzvh);
            zza(map, "utc", zzajVar.mCategory);
            zza(map, "utl", zzajVar.zzvi);
        }
        zzz zzzVar = (zzz) zzgVar.zza(zzz.class);
        if (zzzVar != null) {
            for (Map.Entry<Integer, String> entry2 : zzzVar.zzau().entrySet()) {
                String strZze = zzd.zze(entry2.getKey().intValue());
                if (!TextUtils.isEmpty(strZze)) {
                    map.put(strZze, entry2.getValue());
                }
            }
        }
        zzaa zzaaVar = (zzaa) zzgVar.zza(zzaa.class);
        if (zzaaVar != null) {
            for (Map.Entry<Integer, Double> entry3 : zzaaVar.zzav().entrySet()) {
                String strZzg = zzd.zzg(entry3.getKey().intValue());
                if (!TextUtils.isEmpty(strZzg)) {
                    map.put(strZzg, zza(entry3.getValue().doubleValue()));
                }
            }
        }
        zzad zzadVar = (zzad) zzgVar.zza(zzad.class);
        if (zzadVar != null) {
            ProductAction productActionZzax = zzadVar.zzax();
            if (productActionZzax != null) {
                for (Map.Entry<String, String> entry4 : productActionZzax.build().entrySet()) {
                    if (entry4.getKey().startsWith(Constants.RequestParameters.AMPERSAND)) {
                        map.put(entry4.getKey().substring(1), entry4.getValue());
                    } else {
                        map.put(entry4.getKey(), entry4.getValue());
                    }
                }
            }
            Iterator<Promotion> it = zzadVar.zzba().iterator();
            int i = 1;
            while (it.hasNext()) {
                map.putAll(it.next().zzn(zzd.zzk(i)));
                i++;
            }
            Iterator<Product> it2 = zzadVar.zzay().iterator();
            int i2 = 1;
            while (it2.hasNext()) {
                map.putAll(it2.next().zzn(zzd.zzi(i2)));
                i2++;
            }
            int i3 = 1;
            for (Map.Entry<String, List<Product>> entry5 : zzadVar.zzaz().entrySet()) {
                List<Product> value2 = entry5.getValue();
                String strZzn = zzd.zzn(i3);
                int i4 = 1;
                for (Product product : value2) {
                    String strValueOf2 = String.valueOf(strZzn);
                    String strValueOf3 = String.valueOf(zzd.zzl(i4));
                    map.putAll(product.zzn(strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2)));
                    i4++;
                }
                if (!TextUtils.isEmpty(entry5.getKey())) {
                    String strValueOf4 = String.valueOf(strZzn);
                    String strValueOf5 = String.valueOf("nm");
                    map.put(strValueOf5.length() != 0 ? strValueOf4.concat(strValueOf5) : new String(strValueOf4), entry5.getKey());
                }
                i3++;
            }
        }
        zzac zzacVar = (zzac) zzgVar.zza(zzac.class);
        if (zzacVar != null) {
            zza(map, "ul", zzacVar.getLanguage());
            zza(map, "sd", zzacVar.zzug);
            zza(map, "sr", zzacVar.zzuh, zzacVar.zzui);
            zza(map, "vp", zzacVar.zzuj, zzacVar.zzuk);
        }
        zzx zzxVar = (zzx) zzgVar.zza(zzx.class);
        if (zzxVar != null) {
            zza(map, "an", zzxVar.zzaj());
            zza(map, "aid", zzxVar.zzal());
            zza(map, "aiid", zzxVar.zzam());
            zza(map, "av", zzxVar.zzak());
        }
        return map;
    }

    private static void zza(Map<String, String> map, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            map.put(str, str2);
        }
    }

    private static String zza(double d) {
        if (zzrb == null) {
            zzrb = new DecimalFormat("0.######");
        }
        return zzrb.format(d);
    }

    private static void zza(Map<String, String> map, String str, double d) {
        if (d != 0.0d) {
            map.put(str, zza(d));
        }
    }

    private static void zza(Map<String, String> map, String str, boolean z) {
        if (z) {
            map.put(str, "1");
        }
    }

    private static void zza(Map<String, String> map, String str, int i, int i2) {
        if (i > 0 && i2 > 0) {
            map.put(str, new StringBuilder(23).append(i).append("x").append(i2).toString());
        }
    }
}
