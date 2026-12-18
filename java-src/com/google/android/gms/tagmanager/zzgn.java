package com.google.android.gms.tagmanager;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes.dex */
final class zzgn {
    static zzdz<com.google.android.gms.internal.measurement.zzp> zza(zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVar, int... iArr) {
        zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVarZza;
        int length = iArr.length;
        int i = 0;
        zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVar2 = zzdzVar;
        while (i < length) {
            int i2 = iArr[i];
            if (zzgj.zzh(zzdzVar2.getObject()) instanceof String) {
                switch (i2) {
                    case 12:
                        zzdzVarZza = zza(zzdzVar2);
                        break;
                    default:
                        zzdi.e(new StringBuilder(39).append("Unsupported Value Escaping: ").append(i2).toString());
                        zzdzVarZza = zzdzVar2;
                        break;
                }
            } else {
                zzdi.e("Escaping can only be applied to strings.");
                zzdzVarZza = zzdzVar2;
            }
            i++;
            zzdzVar2 = zzdzVarZza;
        }
        return zzdzVar2;
    }

    static String zzee(String str) throws UnsupportedEncodingException {
        return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20");
    }

    private static zzdz<com.google.android.gms.internal.measurement.zzp> zza(zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVar) {
        try {
            return new zzdz<>(zzgj.zzj(zzee(zzgj.zzc(zzdzVar.getObject()))), zzdzVar.zzoy());
        } catch (UnsupportedEncodingException e) {
            zzdi.zza("Escape URI: unsupported encoding", e);
            return zzdzVar;
        }
    }
}
