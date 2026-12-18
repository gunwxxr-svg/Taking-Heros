package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class zzxl {
    private static final Class<?> zzcbw = zzxu();
    private static final zzyb<?, ?> zzcbx = zzx(false);
    private static final zzyb<?, ?> zzcby = zzx(true);
    private static final zzyb<?, ?> zzcbz = new zzyd();

    public static void zzj(Class<?> cls) {
        if (!zzvm.class.isAssignableFrom(cls) && zzcbw != null && !zzcbw.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i, List<Double> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzg(i, list, z);
        }
    }

    public static void zzb(int i, List<Float> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzf(i, list, z);
        }
    }

    public static void zzc(int i, List<Long> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzc(i, list, z);
        }
    }

    public static void zzd(int i, List<Long> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzd(i, list, z);
        }
    }

    public static void zze(int i, List<Long> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzn(i, list, z);
        }
    }

    public static void zzf(int i, List<Long> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zze(i, list, z);
        }
    }

    public static void zzg(int i, List<Long> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzl(i, list, z);
        }
    }

    public static void zzh(int i, List<Integer> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zza(i, list, z);
        }
    }

    public static void zzi(int i, List<Integer> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzj(i, list, z);
        }
    }

    public static void zzj(int i, List<Integer> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzm(i, list, z);
        }
    }

    public static void zzk(int i, List<Integer> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzb(i, list, z);
        }
    }

    public static void zzl(int i, List<Integer> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzk(i, list, z);
        }
    }

    public static void zzm(int i, List<Integer> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzh(i, list, z);
        }
    }

    public static void zzn(int i, List<Boolean> list, zzyw zzywVar, boolean z) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzi(i, list, z);
        }
    }

    public static void zza(int i, List<String> list, zzyw zzywVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zza(i, list);
        }
    }

    public static void zzb(int i, List<zzud> list, zzyw zzywVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzb(i, list);
        }
    }

    public static void zza(int i, List<?> list, zzyw zzywVar, zzxj zzxjVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zza(i, list, zzxjVar);
        }
    }

    public static void zzb(int i, List<?> list, zzyw zzywVar, zzxj zzxjVar) throws IOException {
        if (list != null && !list.isEmpty()) {
            zzywVar.zzb(i, list, zzxjVar);
        }
    }

    static int zzx(List<Long> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzwh) {
            zzwh zzwhVar = (zzwh) list;
            int iZzay = 0;
            for (int i = 0; i < size; i++) {
                iZzay += zzut.zzay(zzwhVar.getLong(i));
            }
            return iZzay;
        }
        int iZzay2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzay2 += zzut.zzay(list.get(i2).longValue());
        }
        return iZzay2;
    }

    static int zzo(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzx(list) + (list.size() * zzut.zzbb(i));
    }

    static int zzy(List<Long> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzwh) {
            zzwh zzwhVar = (zzwh) list;
            int iZzaz = 0;
            for (int i = 0; i < size; i++) {
                iZzaz += zzut.zzaz(zzwhVar.getLong(i));
            }
            return iZzaz;
        }
        int iZzaz2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzaz2 += zzut.zzaz(list.get(i2).longValue());
        }
        return iZzaz2;
    }

    static int zzp(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (size * zzut.zzbb(i)) + zzy(list);
    }

    static int zzz(List<Long> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzwh) {
            zzwh zzwhVar = (zzwh) list;
            int iZzba = 0;
            for (int i = 0; i < size; i++) {
                iZzba += zzut.zzba(zzwhVar.getLong(i));
            }
            return iZzba;
        }
        int iZzba2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzba2 += zzut.zzba(list.get(i2).longValue());
        }
        return iZzba2;
    }

    static int zzq(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (size * zzut.zzbb(i)) + zzz(list);
    }

    static int zzaa(List<Integer> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzvn) {
            zzvn zzvnVar = (zzvn) list;
            int iZzbh = 0;
            for (int i = 0; i < size; i++) {
                iZzbh += zzut.zzbh(zzvnVar.getInt(i));
            }
            return iZzbh;
        }
        int iZzbh2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzbh2 += zzut.zzbh(list.get(i2).intValue());
        }
        return iZzbh2;
    }

    static int zzr(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (size * zzut.zzbb(i)) + zzaa(list);
    }

    static int zzab(List<Integer> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzvn) {
            zzvn zzvnVar = (zzvn) list;
            int iZzbc = 0;
            for (int i = 0; i < size; i++) {
                iZzbc += zzut.zzbc(zzvnVar.getInt(i));
            }
            return iZzbc;
        }
        int iZzbc2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzbc2 += zzut.zzbc(list.get(i2).intValue());
        }
        return iZzbc2;
    }

    static int zzs(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (size * zzut.zzbb(i)) + zzab(list);
    }

    static int zzac(List<Integer> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzvn) {
            zzvn zzvnVar = (zzvn) list;
            int iZzbd = 0;
            for (int i = 0; i < size; i++) {
                iZzbd += zzut.zzbd(zzvnVar.getInt(i));
            }
            return iZzbd;
        }
        int iZzbd2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzbd2 += zzut.zzbd(list.get(i2).intValue());
        }
        return iZzbd2;
    }

    static int zzt(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (size * zzut.zzbb(i)) + zzac(list);
    }

    static int zzad(List<Integer> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzvn) {
            zzvn zzvnVar = (zzvn) list;
            int iZzbe = 0;
            for (int i = 0; i < size; i++) {
                iZzbe += zzut.zzbe(zzvnVar.getInt(i));
            }
            return iZzbe;
        }
        int iZzbe2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzbe2 += zzut.zzbe(list.get(i2).intValue());
        }
        return iZzbe2;
    }

    static int zzu(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (size * zzut.zzbb(i)) + zzad(list);
    }

    static int zzae(List<?> list) {
        return list.size() << 2;
    }

    static int zzv(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzut.zzk(i, 0) * size;
    }

    static int zzaf(List<?> list) {
        return list.size() << 3;
    }

    static int zzw(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzut.zzg(i, 0L);
    }

    static int zzag(List<?> list) {
        return list.size();
    }

    static int zzx(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzut.zzc(i, true);
    }

    static int zzc(int i, List<?> list) {
        int iZzfx;
        int iZzfx2;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzbb = zzut.zzbb(i) * size;
        if (list instanceof zzwc) {
            zzwc zzwcVar = (zzwc) list;
            int i2 = 0;
            while (i2 < size) {
                Object raw = zzwcVar.getRaw(i2);
                if (raw instanceof zzud) {
                    iZzfx2 = zzut.zzb((zzud) raw);
                } else {
                    iZzfx2 = zzut.zzfx((String) raw);
                }
                i2++;
                iZzbb = iZzfx2 + iZzbb;
            }
            return iZzbb;
        }
        int i3 = 0;
        while (i3 < size) {
            Object obj = list.get(i3);
            if (obj instanceof zzud) {
                iZzfx = zzut.zzb((zzud) obj);
            } else {
                iZzfx = zzut.zzfx((String) obj);
            }
            i3++;
            iZzbb = iZzfx + iZzbb;
        }
        return iZzbb;
    }

    static int zzc(int i, Object obj, zzxj zzxjVar) {
        return obj instanceof zzwa ? zzut.zza(i, (zzwa) obj) : zzut.zzb(i, (zzwt) obj, zzxjVar);
    }

    static int zzc(int i, List<?> list, zzxj zzxjVar) {
        int iZzb;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzbb = zzut.zzbb(i) * size;
        int i2 = 0;
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof zzwa) {
                iZzb = zzut.zza((zzwa) obj);
            } else {
                iZzb = zzut.zzb((zzwt) obj, zzxjVar);
            }
            i2++;
            iZzbb = iZzb + iZzbb;
        }
        return iZzbb;
    }

    static int zzd(int i, List<zzud> list) {
        int i2 = 0;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzbb = zzut.zzbb(i) * size;
        while (true) {
            int i3 = i2;
            if (i3 >= list.size()) {
                return iZzbb;
            }
            iZzbb += zzut.zzb(list.get(i3));
            i2 = i3 + 1;
        }
    }

    static int zzd(int i, List<zzwt> list, zzxj zzxjVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzc += zzut.zzc(i, list.get(i2), zzxjVar);
        }
        return iZzc;
    }

    public static zzyb<?, ?> zzxr() {
        return zzcbx;
    }

    public static zzyb<?, ?> zzxs() {
        return zzcby;
    }

    public static zzyb<?, ?> zzxt() {
        return zzcbz;
    }

    private static zzyb<?, ?> zzx(boolean z) {
        try {
            Class<?> clsZzxv = zzxv();
            if (clsZzxv == null) {
                return null;
            }
            return (zzyb) clsZzxv.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable th) {
            return null;
        }
    }

    private static Class<?> zzxu() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable th) {
            return null;
        }
    }

    private static Class<?> zzxv() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable th) {
            return null;
        }
    }

    static boolean zze(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    static <T> void zza(zzwo zzwoVar, T t, T t2, long j) {
        zzyh.zza(t, j, zzwoVar.zzc(zzyh.zzp(t, j), zzyh.zzp(t2, j)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T, FT extends zzvf<FT>> void zza(zzva<FT> zzvaVar, T t, T t2) {
        zzvd<T> zzvdVarZzs = zzvaVar.zzs(t2);
        if (!zzvdVarZzs.isEmpty()) {
            zzvaVar.zzt(t).zza(zzvdVarZzs);
        }
    }

    static <T, UT, UB> void zza(zzyb<UT, UB> zzybVar, T t, T t2) {
        zzybVar.zzf(t, zzybVar.zzh(zzybVar.zzah(t), zzybVar.zzah(t2)));
    }

    static <UT, UB> UB zza(int i, List<Integer> list, zzvr zzvrVar, UB ub, zzyb<UT, UB> zzybVar) {
        Object objZza;
        int i2;
        if (zzvrVar != null) {
            if (list instanceof RandomAccess) {
                int size = list.size();
                int i3 = 0;
                int i4 = 0;
                objZza = ub;
                while (i3 < size) {
                    int iIntValue = list.get(i3).intValue();
                    if (zzvrVar.zzb(iIntValue)) {
                        if (i3 != i4) {
                            list.set(i4, Integer.valueOf(iIntValue));
                        }
                        i2 = i4 + 1;
                    } else {
                        objZza = zza(i, iIntValue, objZza, zzybVar);
                        i2 = i4;
                    }
                    i3++;
                    i4 = i2;
                }
                if (i4 != size) {
                    list.subList(i4, size).clear();
                }
            } else {
                Iterator<Integer> it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue2 = it.next().intValue();
                    if (!zzvrVar.zzb(iIntValue2)) {
                        ub = (UB) zza(i, iIntValue2, ub, zzybVar);
                        it.remove();
                    }
                }
                objZza = ub;
            }
            return (UB) objZza;
        }
        return ub;
    }

    static <UT, UB> UB zza(int i, int i2, UB ub, zzyb<UT, UB> zzybVar) {
        if (ub == null) {
            ub = zzybVar.zzye();
        }
        zzybVar.zza(ub, i, i2);
        return ub;
    }
}
