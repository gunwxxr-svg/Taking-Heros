package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class zzcp extends zzau {
    private static zzcp zzabh;

    public zzcp(zzaw zzawVar) {
        super(zzawVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
        synchronized (zzcp.class) {
            zzabh = this;
        }
    }

    public static zzcp zzex() {
        return zzabh;
    }

    public final void zza(zzck zzckVar, String str) {
        String string = zzckVar != null ? zzckVar.toString() : "no hit data";
        String strValueOf = String.valueOf(str);
        zzd(strValueOf.length() != 0 ? "Discarding hit. ".concat(strValueOf) : new String("Discarding hit. "), string);
    }

    public final void zza(Map<String, String> map, String str) {
        String string;
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(entry.getKey());
                sb.append('=');
                sb.append(entry.getValue());
            }
            string = sb.toString();
        } else {
            string = "no hit data";
        }
        String strValueOf = String.valueOf(str);
        zzd(strValueOf.length() != 0 ? "Discarding hit. ".concat(strValueOf) : new String("Discarding hit. "), string);
    }

    public final synchronized void zzb(int i, String str, Object obj, Object obj2, Object obj3) {
        char c;
        synchronized (this) {
            Preconditions.checkNotNull(str);
            int i2 = i >= 0 ? i : 0;
            int i3 = i2 >= 9 ? 8 : i2;
            if (zzbz().zzdw()) {
                c = 'C';
            } else {
                c = 'c';
            }
            char cCharAt = "01VDIWEA?".charAt(i3);
            String str2 = zzav.VERSION;
            String strZzc = zzc(str, zzd(obj), zzd(obj2), zzd(obj3));
            String string = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(strZzc).length()).append("3").append(cCharAt).append(c).append(str2).append(":").append(strZzc).toString();
            if (string.length() > 1024) {
                string = string.substring(0, 1024);
            }
            zzct zzctVarZzcp = zzbw().zzcp();
            if (zzctVarZzcp != null) {
                zzctVarZzcp.zzfk().zzad(string);
            }
        }
    }

    @VisibleForTesting
    private static String zzd(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objValueOf = obj instanceof Integer ? Long.valueOf(((Integer) obj).intValue()) : obj;
        if (!(objValueOf instanceof Long)) {
            if (objValueOf instanceof Boolean) {
                return String.valueOf(objValueOf);
            }
            if (objValueOf instanceof Throwable) {
                return objValueOf.getClass().getCanonicalName();
            }
            return "-";
        }
        if (Math.abs(((Long) objValueOf).longValue()) < 100) {
            return String.valueOf(objValueOf);
        }
        String str = String.valueOf(objValueOf).charAt(0) == '-' ? "-" : "";
        String strValueOf = String.valueOf(Math.abs(((Long) objValueOf).longValue()));
        return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
    }
}
