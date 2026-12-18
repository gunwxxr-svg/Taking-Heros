package com.google.android.gms.tagmanager;

import com.ironsource.sdk.constants.Constants;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzcx extends zzbq {
    private static final String ID = com.google.android.gms.internal.measurement.zza.JOINER.toString();
    private static final String zzbbt = com.google.android.gms.internal.measurement.zzb.ARG0.toString();
    private static final String zzbcm = com.google.android.gms.internal.measurement.zzb.ITEM_SEPARATOR.toString();
    private static final String zzbcn = com.google.android.gms.internal.measurement.zzb.KEY_VALUE_SEPARATOR.toString();
    private static final String zzbco = com.google.android.gms.internal.measurement.zzb.ESCAPE.toString();

    public zzcx() {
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
        HashSet hashSet;
        com.google.android.gms.internal.measurement.zzp zzpVar = map.get(zzbbt);
        if (zzpVar == null) {
            return zzgj.zzqg();
        }
        com.google.android.gms.internal.measurement.zzp zzpVar2 = map.get(zzbcm);
        if (zzpVar2 != null) {
            strZzc = zzgj.zzc(zzpVar2);
        } else {
            strZzc = "";
        }
        com.google.android.gms.internal.measurement.zzp zzpVar3 = map.get(zzbcn);
        if (zzpVar3 != null) {
            strZzc2 = zzgj.zzc(zzpVar3);
        } else {
            strZzc2 = Constants.RequestParameters.EQUAL;
        }
        int i = zzcz.zzbcq;
        com.google.android.gms.internal.measurement.zzp zzpVar4 = map.get(zzbco);
        if (zzpVar4 == null) {
            hashSet = null;
        } else {
            String strZzc3 = zzgj.zzc(zzpVar4);
            if ("url".equals(strZzc3)) {
                i = zzcz.zzbcr;
                hashSet = null;
            } else if ("backslash".equals(strZzc3)) {
                int i2 = zzcz.zzbcs;
                hashSet = new HashSet();
                zza(hashSet, strZzc);
                zza(hashSet, strZzc2);
                hashSet.remove('\\');
                i = i2;
            } else {
                String strValueOf = String.valueOf(strZzc3);
                zzdi.e(strValueOf.length() != 0 ? "Joiner: unsupported escape type: ".concat(strValueOf) : new String("Joiner: unsupported escape type: "));
                return zzgj.zzqg();
            }
        }
        StringBuilder sb = new StringBuilder();
        switch (zzpVar.type) {
            case 2:
                boolean z = true;
                com.google.android.gms.internal.measurement.zzp[] zzpVarArr = zzpVar.zzqj;
                int length = zzpVarArr.length;
                int i3 = 0;
                while (i3 < length) {
                    com.google.android.gms.internal.measurement.zzp zzpVar5 = zzpVarArr[i3];
                    if (!z) {
                        sb.append(strZzc);
                    }
                    zza(sb, zzgj.zzc(zzpVar5), i, hashSet);
                    i3++;
                    z = false;
                }
                break;
            case 3:
                for (int i4 = 0; i4 < zzpVar.zzqk.length; i4++) {
                    if (i4 > 0) {
                        sb.append(strZzc);
                    }
                    String strZzc4 = zzgj.zzc(zzpVar.zzqk[i4]);
                    String strZzc5 = zzgj.zzc(zzpVar.zzql[i4]);
                    zza(sb, strZzc4, i, hashSet);
                    sb.append(strZzc2);
                    zza(sb, strZzc5, i, hashSet);
                }
                break;
            default:
                zza(sb, zzgj.zzc(zzpVar), i, hashSet);
                break;
        }
        return zzgj.zzj(sb.toString());
    }

    private static void zza(Set<Character> set, String str) {
        for (int i = 0; i < str.length(); i++) {
            set.add(Character.valueOf(str.charAt(i)));
        }
    }

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Set<Ljava/lang/Character;>;)V */
    private static void zza(StringBuilder sb, String str, int i, Set set) {
        sb.append(zza(str, i, set));
    }

    /* JADX WARN: Incorrect types in method signature: (Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Set<Ljava/lang/Character;>;)Ljava/lang/String; */
    private static String zza(String str, int i, Set set) {
        switch (zzcy.zzbcp[i - 1]) {
            case 1:
                try {
                    return zzgn.zzee(str);
                } catch (UnsupportedEncodingException e) {
                    zzdi.zza("Joiner: unsupported encoding", e);
                    return str;
                }
            case 2:
                String strReplace = str.replace("\\", "\\\\");
                Iterator it = set.iterator();
                while (true) {
                    String str2 = strReplace;
                    if (!it.hasNext()) {
                        return str2;
                    }
                    String string = ((Character) it.next()).toString();
                    String strValueOf = String.valueOf(string);
                    strReplace = str2.replace(string, strValueOf.length() != 0 ? "\\".concat(strValueOf) : new String("\\"));
                }
                break;
            default:
                return str;
        }
    }
}
