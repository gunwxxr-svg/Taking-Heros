package com.google.android.gms.internal.measurement;

import com.google.android.gms.tagmanager.zzdi;
import com.google.android.gms.tagmanager.zzgj;
import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzrs {
    public static zzrw zza(zzl zzlVar) throws zzsa {
        zzp[] zzpVarArr = new zzp[zzlVar.zzou.length];
        for (int i = 0; i < zzlVar.zzou.length; i++) {
            zza(i, zzlVar, zzpVarArr, new HashSet(0));
        }
        zzrx zzrxVarZzsr = zzrw.zzsr();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < zzlVar.zzox.length; i2++) {
            arrayList.add(zza(zzlVar.zzox[i2], zzlVar, zzpVarArr, i2));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < zzlVar.zzoy.length; i3++) {
            arrayList2.add(zza(zzlVar.zzoy[i3], zzlVar, zzpVarArr, i3));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < zzlVar.zzow.length; i4++) {
            zzru zzruVarZza = zza(zzlVar.zzow[i4], zzlVar, zzpVarArr, i4);
            zzrxVarZzsr.zzc(zzruVarZza);
            arrayList3.add(zzruVarZza);
        }
        for (zzm zzmVar : zzlVar.zzoz) {
            zzrz zzrzVar = new zzrz();
            for (int i5 : zzmVar.zzpj) {
                zzrzVar.zzd((zzru) arrayList2.get(Integer.valueOf(i5).intValue()));
            }
            for (int i6 : zzmVar.zzpk) {
                zzrzVar.zze((zzru) arrayList2.get(Integer.valueOf(i6).intValue()));
            }
            for (int i7 : zzmVar.zzpl) {
                zzrzVar.zzf((zzru) arrayList.get(Integer.valueOf(i7).intValue()));
            }
            for (int i8 : zzmVar.zzpn) {
                zzrzVar.zzff(zzlVar.zzou[Integer.valueOf(i8).intValue()].string);
            }
            for (int i9 : zzmVar.zzpm) {
                zzrzVar.zzg((zzru) arrayList.get(Integer.valueOf(i9).intValue()));
            }
            for (int i10 : zzmVar.zzpo) {
                zzrzVar.zzfg(zzlVar.zzou[Integer.valueOf(i10).intValue()].string);
            }
            for (int i11 : zzmVar.zzpp) {
                zzrzVar.zzh((zzru) arrayList3.get(Integer.valueOf(i11).intValue()));
            }
            for (int i12 : zzmVar.zzpr) {
                zzrzVar.zzfh(zzlVar.zzou[Integer.valueOf(i12).intValue()].string);
            }
            for (int i13 : zzmVar.zzpq) {
                zzrzVar.zzi((zzru) arrayList3.get(Integer.valueOf(i13).intValue()));
            }
            for (int i14 : zzmVar.zzps) {
                zzrzVar.zzfi(zzlVar.zzou[Integer.valueOf(i14).intValue()].string);
            }
            zzrxVarZzsr.zzb(zzrzVar.zzsw());
        }
        zzrxVarZzsr.zzfe(zzlVar.version);
        zzrxVarZzsr.zzag(zzlVar.zzph);
        return zzrxVarZzsr.zzst();
    }

    public static zzp zzk(zzp zzpVar) {
        zzp zzpVar2 = new zzp();
        zzpVar2.type = zzpVar.type;
        zzpVar2.zzqr = (int[]) zzpVar.zzqr.clone();
        if (zzpVar.zzqs) {
            zzpVar2.zzqs = zzpVar.zzqs;
        }
        return zzpVar2;
    }

    private static zzp zza(int i, zzl zzlVar, zzp[] zzpVarArr, Set<Integer> set) throws zzsa {
        if (set.contains(Integer.valueOf(i))) {
            String strValueOf = String.valueOf(set);
            zzer(new StringBuilder(String.valueOf(strValueOf).length() + 90).append("Value cycle detected.  Current value reference: ").append(i).append(".  Previous value references: ").append(strValueOf).append(".").toString());
        }
        zzp zzpVar = (zzp) zza(zzlVar.zzou, i, TJAdUnitConstants.String.USAGE_TRACKER_VALUES);
        if (zzpVarArr[i] != null) {
            return zzpVarArr[i];
        }
        zzp zzpVarZzk = null;
        set.add(Integer.valueOf(i));
        switch (zzpVar.type) {
            case 1:
            case 5:
            case 6:
            case 8:
                zzpVarZzk = zzpVar;
                break;
            case 2:
                zzg.zza zzaVarZzl = zzl(zzpVar);
                zzpVarZzk = zzk(zzpVar);
                zzpVarZzk.zzqj = new zzp[zzaVarZzl.zzpv.length];
                int[] iArr = zzaVarZzl.zzpv;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    zzpVarZzk.zzqj[i3] = zza(iArr[i2], zzlVar, zzpVarArr, set);
                    i2++;
                    i3++;
                }
                break;
            case 3:
                zzpVarZzk = zzk(zzpVar);
                zzg.zza zzaVarZzl2 = zzl(zzpVar);
                if (zzaVarZzl2.zzpw.length != zzaVarZzl2.zzpx.length) {
                    zzer(new StringBuilder(58).append("Uneven map keys (").append(zzaVarZzl2.zzpw.length).append(") and map values (").append(zzaVarZzl2.zzpx.length).append(")").toString());
                }
                zzpVarZzk.zzqk = new zzp[zzaVarZzl2.zzpw.length];
                zzpVarZzk.zzql = new zzp[zzaVarZzl2.zzpw.length];
                int[] iArr2 = zzaVarZzl2.zzpw;
                int length2 = iArr2.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2) {
                    zzpVarZzk.zzqk[i5] = zza(iArr2[i4], zzlVar, zzpVarArr, set);
                    i4++;
                    i5++;
                }
                int[] iArr3 = zzaVarZzl2.zzpx;
                int length3 = iArr3.length;
                int i6 = 0;
                int i7 = 0;
                while (i6 < length3) {
                    zzpVarZzk.zzql[i7] = zza(iArr3[i6], zzlVar, zzpVarArr, set);
                    i6++;
                    i7++;
                }
                break;
            case 4:
                zzpVarZzk = zzk(zzpVar);
                zzpVarZzk.zzqm = zzgj.zzc(zza(zzl(zzpVar).zzqa, zzlVar, zzpVarArr, set));
                break;
            case 7:
                zzpVarZzk = zzk(zzpVar);
                zzg.zza zzaVarZzl3 = zzl(zzpVar);
                zzpVarZzk.zzqq = new zzp[zzaVarZzl3.zzpz.length];
                int[] iArr4 = zzaVarZzl3.zzpz;
                int length4 = iArr4.length;
                int i8 = 0;
                int i9 = 0;
                while (i8 < length4) {
                    zzpVarZzk.zzqq[i9] = zza(iArr4[i8], zzlVar, zzpVarArr, set);
                    i8++;
                    i9++;
                }
                break;
        }
        if (zzpVarZzk == null) {
            String strValueOf2 = String.valueOf(zzpVar);
            zzer(new StringBuilder(String.valueOf(strValueOf2).length() + 15).append("Invalid value: ").append(strValueOf2).toString());
        }
        zzpVarArr[i] = zzpVarZzk;
        set.remove(Integer.valueOf(i));
        return zzpVarZzk;
    }

    private static zzg.zza zzl(zzp zzpVar) throws zzsa {
        if (((zzg.zza) zzpVar.zza(zzg.zza.zzpt)) == null) {
            String strValueOf = String.valueOf(zzpVar);
            zzer(new StringBuilder(String.valueOf(strValueOf).length() + 54).append("Expected a ServingValue and didn't get one. Value is: ").append(strValueOf).toString());
        }
        return (zzg.zza) zzpVar.zza(zzg.zza.zzpt);
    }

    private static void zzer(String str) throws zzsa {
        zzdi.e(str);
        throw new zzsa(str);
    }

    private static <T> T zza(T[] tArr, int i, String str) throws zzsa {
        if (i < 0 || i >= tArr.length) {
            zzer(new StringBuilder(String.valueOf(str).length() + 45).append("Index out of bounds detected: ").append(i).append(" in ").append(str).toString());
        }
        return tArr[i];
    }

    private static zzru zza(zzh zzhVar, zzl zzlVar, zzp[] zzpVarArr, int i) throws zzsa {
        zzrv zzrvVarZzsp = zzru.zzsp();
        for (int i2 : zzhVar.zzoe) {
            zzk zzkVar = (zzk) zza(zzlVar.zzov, Integer.valueOf(i2).intValue(), "properties");
            String str = (String) zza(zzlVar.zzot, zzkVar.key, "keys");
            zzp zzpVar = (zzp) zza(zzpVarArr, zzkVar.value, TJAdUnitConstants.String.USAGE_TRACKER_VALUES);
            if (zzb.PUSH_AFTER_EVALUATE.toString().equals(str)) {
                zzrvVarZzsp.zzm(zzpVar);
            } else {
                zzrvVarZzsp.zzb(str, zzpVar);
            }
        }
        return zzrvVarZzsp.zzsq();
    }

    public static void zza(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }
}
