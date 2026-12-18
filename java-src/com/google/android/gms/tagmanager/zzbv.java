package com.google.android.gms.tagmanager;

import com.mintegral.msdk.base.utils.CommonMD5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzbv extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.HASH.toString();
    private static final String zzbbt = com.google.android.gms.internal.measurement.zzb.ARG0.toString();
    private static final String zzbby = com.google.android.gms.internal.measurement.zzb.ALGORITHM.toString();
    private static final String zzbbv = com.google.android.gms.internal.measurement.zzb.INPUT_FORMAT.toString();

    public zzbv() {
        super(ID, zzbbt);
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final boolean zznb() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbq
    public final com.google.android.gms.internal.measurement.zzp zze(Map<String, com.google.android.gms.internal.measurement.zzp> map) {
        String strZzc;
        byte[] bArrDecode;
        com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzbbt);
        if (zzpVar == null || zzpVar == zzgj.zzqg()) {
            return zzgj.zzqg();
        }
        String strZzc2 = zzgj.zzc(zzpVar);
        com.google.android.gms.internal.measurement.zzp zzpVar2 = map.get(zzbby);
        String strZzc3 = zzpVar2 == null ? CommonMD5.TAG : zzgj.zzc(zzpVar2);
        com.google.android.gms.internal.measurement.zzp zzpVar3 = map.get(zzbbv);
        if (zzpVar3 == null) {
            strZzc = "text";
        } else {
            strZzc = zzgj.zzc(zzpVar3);
        }
        if ("text".equals(strZzc)) {
            bArrDecode = strZzc2.getBytes();
        } else if ("base16".equals(strZzc)) {
            bArrDecode = zzo.decode(strZzc2);
        } else {
            String strValueOf = String.valueOf(strZzc);
            zzdi.e(strValueOf.length() != 0 ? "Hash: unknown input format: ".concat(strValueOf) : new String("Hash: unknown input format: "));
            return zzgj.zzqg();
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(strZzc3);
            messageDigest.update(bArrDecode);
            return zzgj.zzj(zzo.encode(messageDigest.digest()));
        } catch (NoSuchAlgorithmException e) {
            String strValueOf2 = String.valueOf(strZzc3);
            zzdi.e(strValueOf2.length() != 0 ? "Hash: unknown algorithm: ".concat(strValueOf2) : new String("Hash: unknown algorithm: "));
            return zzgj.zzqg();
        }
    }
}
