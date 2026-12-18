package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.google.android.gms.common.util.VisibleForTesting;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public class zzcw {
    private static String zzbck;

    @VisibleForTesting
    static Map<String, String> zzbcl = new HashMap();

    public static void zzdq(String str) {
        synchronized (zzcw.class) {
            zzbck = str;
        }
    }

    static void zzf(Context context, String str) {
        zzft.zza(context, "gtm_install_referrer", TapjoyConstants.TJC_REFERRER, str);
        zzh(context, str);
    }

    public static String zzg(Context context, String str) {
        if (zzbck == null) {
            synchronized (zzcw.class) {
                if (zzbck == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_install_referrer", 0);
                    if (sharedPreferences != null) {
                        zzbck = sharedPreferences.getString(TapjoyConstants.TJC_REFERRER, "");
                    } else {
                        zzbck = "";
                    }
                }
            }
        }
        return zzv(zzbck, str);
    }

    public static void zzh(Context context, String str) {
        String strZzv = zzv(str, "conv");
        if (strZzv != null && strZzv.length() > 0) {
            zzbcl.put(strZzv, str);
            zzft.zza(context, "gtm_click_referrers", strZzv, str);
        }
    }

    public static String zzv(String str, String str2) {
        if (str2 == null) {
            if (str.length() <= 0) {
                return null;
            }
            return str;
        }
        String strValueOf = String.valueOf(str);
        return Uri.parse(strValueOf.length() != 0 ? "http://hostname/?".concat(strValueOf) : new String("http://hostname/?")).getQueryParameter(str2);
    }
}
