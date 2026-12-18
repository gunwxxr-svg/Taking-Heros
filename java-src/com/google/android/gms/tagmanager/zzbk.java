package com.google.android.gms.tagmanager;

import android.util.Base64;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzbk extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.ENCODE.toString();
    private static final String zzbbt = com.google.android.gms.internal.measurement.zzb.ARG0.toString();
    private static final String zzbbu = com.google.android.gms.internal.measurement.zzb.NO_PADDING.toString();
    private static final String zzbbv = com.google.android.gms.internal.measurement.zzb.INPUT_FORMAT.toString();
    private static final String zzbbw = com.google.android.gms.internal.measurement.zzb.OUTPUT_FORMAT.toString();

    public zzbk() {
        super(ID, zzbbt);
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        String strZzc;
        String strZzc2;
        byte[] bArrDecode;
        String strEncodeToString;
        com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzbbt);
        if (zzpVar == null || zzpVar == zzgj.zzqg()) {
            return zzgj.zzqg();
        }
        String strZzc3 = zzgj.zzc(zzpVar);
        com.google.android.gms.internal.measurement.zzp zzpVar2 = map.get(zzbbv);
        if (zzpVar2 == null) {
            strZzc = "text";
        } else {
            strZzc = zzgj.zzc(zzpVar2);
        }
        com.google.android.gms.internal.measurement.zzp zzpVar3 = map.get(zzbbw);
        if (zzpVar3 == null) {
            strZzc2 = "base16";
        } else {
            strZzc2 = zzgj.zzc(zzpVar3);
        }
        int i = 2;
        com.google.android.gms.internal.measurement.zzp zzpVar4 = map.get(zzbbu);
        if (zzpVar4 != null && zzgj.zzg(zzpVar4).booleanValue()) {
            i = 3;
        }
        try {
            if ("text".equals(strZzc)) {
                bArrDecode = strZzc3.getBytes();
            } else if ("base16".equals(strZzc)) {
                bArrDecode = zzo.decode(strZzc3);
            } else if ("base64".equals(strZzc)) {
                bArrDecode = Base64.decode(strZzc3, i);
            } else if ("base64url".equals(strZzc)) {
                bArrDecode = Base64.decode(strZzc3, i | 8);
            } else {
                String strValueOf = String.valueOf(strZzc);
                zzdi.e(strValueOf.length() != 0 ? "Encode: unknown input format: ".concat(strValueOf) : new String("Encode: unknown input format: "));
                return zzgj.zzqg();
            }
            if ("base16".equals(strZzc2)) {
                strEncodeToString = zzo.encode(bArrDecode);
            } else if ("base64".equals(strZzc2)) {
                strEncodeToString = Base64.encodeToString(bArrDecode, i);
            } else if ("base64url".equals(strZzc2)) {
                strEncodeToString = Base64.encodeToString(bArrDecode, i | 8);
            } else {
                String strValueOf2 = String.valueOf(strZzc2);
                zzdi.e(strValueOf2.length() != 0 ? "Encode: unknown output format: ".concat(strValueOf2) : new String("Encode: unknown output format: "));
                return zzgj.zzqg();
            }
            return zzgj.zzj(strEncodeToString);
        } catch (IllegalArgumentException e) {
            zzdi.e("Encode: invalid input:");
            return zzgj.zzqg();
        }
    }
}
