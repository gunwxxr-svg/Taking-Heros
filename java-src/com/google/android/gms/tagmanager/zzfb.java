package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzrs;
import com.google.android.gms.internal.measurement.zzru;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.android.gms.internal.measurement.zzry;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
final class zzfb {
    private static final zzdz<com.google.android.gms.internal.measurement.zzp> zzbep = new zzdz<>(zzgj.zzqg(), true);
    private final DataLayer zzazg;
    private final zzrw zzbeq;
    private final zzbo zzber;
    private final Map<String, zzbq> zzbes;
    private final Map<String, zzbq> zzbet;
    private final Map<String, zzbq> zzbeu;
    private final zzp<zzru, zzdz<com.google.android.gms.internal.measurement.zzp>> zzbev;
    private final zzp<String, zzfh> zzbew;
    private final Set<zzry> zzbex;
    private final Map<String, zzfi> zzbey;
    private volatile String zzbez;
    private int zzbfa;

    public zzfb(Context context, zzrw zzrwVar, DataLayer dataLayer, zzan zzanVar, zzan zzanVar2, zzbo zzboVar) {
        if (zzrwVar == null) {
            throw new NullPointerException("resource cannot be null");
        }
        this.zzbeq = zzrwVar;
        this.zzbex = new HashSet(zzrwVar.zzrw());
        this.zzazg = dataLayer;
        this.zzber = zzboVar;
        zzfc zzfcVar = new zzfc(this);
        new zzq();
        this.zzbev = zzq.zza(1048576, zzfcVar);
        zzfd zzfdVar = new zzfd(this);
        new zzq();
        this.zzbew = zzq.zza(1048576, zzfdVar);
        this.zzbes = new HashMap();
        zzb(new zzm(context));
        zzb(new zzam(zzanVar2));
        zzb(new zzaz(dataLayer));
        zzb(new zzgk(context, dataLayer));
        this.zzbet = new HashMap();
        zzc(new zzak());
        zzc(new zzbl());
        zzc(new zzbm());
        zzc(new zzbs());
        zzc(new zzbt());
        zzc(new zzde());
        zzc(new zzdf());
        zzc(new zzel());
        zzc(new zzfy());
        this.zzbeu = new HashMap();
        zza(new zze(context));
        zza(new zzf(context));
        zza(new zzh(context));
        zza(new zzi(context));
        zza(new zzj(context));
        zza(new zzk(context));
        zza(new zzl(context));
        zza(new zzt());
        zza(new zzaj(this.zzbeq.getVersion()));
        zza(new zzam(zzanVar));
        zza(new zzas(dataLayer));
        zza(new zzbc(context));
        zza(new zzbd());
        zza(new zzbk());
        zza(new zzbp(this));
        zza(new zzbu());
        zza(new zzbv());
        zza(new zzcv(context));
        zza(new zzcx());
        zza(new zzdd());
        zza(new zzdk());
        zza(new zzdm(context));
        zza(new zzea());
        zza(new zzee());
        zza(new zzei());
        zza(new zzek());
        zza(new zzem(context));
        zza(new zzfj());
        zza(new zzfk());
        zza(new zzge());
        zza(new zzgl());
        this.zzbey = new HashMap();
        for (zzry zzryVar : this.zzbex) {
            for (int i = 0; i < zzryVar.zzsu().size(); i++) {
                zzru zzruVar = zzryVar.zzsu().get(i);
                zzfi zzfiVarZzb = zzb(this.zzbey, zza(zzruVar));
                zzfiVarZzb.zza(zzryVar);
                zzfiVarZzb.zza(zzryVar, zzruVar);
                zzfiVarZzb.zza(zzryVar, "Unknown");
            }
            for (int i2 = 0; i2 < zzryVar.zzsv().size(); i2++) {
                zzru zzruVar2 = zzryVar.zzsv().get(i2);
                zzfi zzfiVarZzb2 = zzb(this.zzbey, zza(zzruVar2));
                zzfiVarZzb2.zza(zzryVar);
                zzfiVarZzb2.zzb(zzryVar, zzruVar2);
                zzfiVarZzb2.zzb(zzryVar, "Unknown");
            }
        }
        for (Map.Entry<String, List<zzru>> entry : this.zzbeq.zzss().entrySet()) {
            for (zzru zzruVar3 : entry.getValue()) {
                if (!zzgj.zzg(zzruVar3.zzry().get(com.google.android.gms.internal.measurement.zzb.NOT_DEFAULT_MACRO.toString())).booleanValue()) {
                    zzb(this.zzbey, entry.getKey()).zzb(zzruVar3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x011a A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x0005, B:6:0x000b, B:8:0x0015, B:15:0x0047, B:17:0x004f, B:18:0x0056, B:20:0x005e, B:21:0x006a, B:23:0x0073, B:25:0x007d, B:27:0x00ab, B:28:0x00ae, B:29:0x00b2, B:30:0x00b5, B:32:0x00be, B:34:0x00c4, B:35:0x00c9, B:36:0x00cd, B:39:0x00d8, B:42:0x00e2, B:44:0x00ea, B:49:0x0107, B:51:0x011a, B:53:0x0122, B:57:0x0154, B:59:0x015e, B:60:0x016c, B:54:0x013c, B:48:0x00f6, B:56:0x014d, B:55:0x0140, B:10:0x001f), top: B:64:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0122 A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x0005, B:6:0x000b, B:8:0x0015, B:15:0x0047, B:17:0x004f, B:18:0x0056, B:20:0x005e, B:21:0x006a, B:23:0x0073, B:25:0x007d, B:27:0x00ab, B:28:0x00ae, B:29:0x00b2, B:30:0x00b5, B:32:0x00be, B:34:0x00c4, B:35:0x00c9, B:36:0x00cd, B:39:0x00d8, B:42:0x00e2, B:44:0x00ea, B:49:0x0107, B:51:0x011a, B:53:0x0122, B:57:0x0154, B:59:0x015e, B:60:0x016c, B:54:0x013c, B:48:0x00f6, B:56:0x014d, B:55:0x0140, B:10:0x001f), top: B:64:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0154 A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x0005, B:6:0x000b, B:8:0x0015, B:15:0x0047, B:17:0x004f, B:18:0x0056, B:20:0x005e, B:21:0x006a, B:23:0x0073, B:25:0x007d, B:27:0x00ab, B:28:0x00ae, B:29:0x00b2, B:30:0x00b5, B:32:0x00be, B:34:0x00c4, B:35:0x00c9, B:36:0x00cd, B:39:0x00d8, B:42:0x00e2, B:44:0x00ea, B:49:0x0107, B:51:0x011a, B:53:0x0122, B:57:0x0154, B:59:0x015e, B:60:0x016c, B:54:0x013c, B:48:0x00f6, B:56:0x014d, B:55:0x0140, B:10:0x001f), top: B:64:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x015e A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x0005, B:6:0x000b, B:8:0x0015, B:15:0x0047, B:17:0x004f, B:18:0x0056, B:20:0x005e, B:21:0x006a, B:23:0x0073, B:25:0x007d, B:27:0x00ab, B:28:0x00ae, B:29:0x00b2, B:30:0x00b5, B:32:0x00be, B:34:0x00c4, B:35:0x00c9, B:36:0x00cd, B:39:0x00d8, B:42:0x00e2, B:44:0x00ea, B:49:0x0107, B:51:0x011a, B:53:0x0122, B:57:0x0154, B:59:0x015e, B:60:0x016c, B:54:0x013c, B:48:0x00f6, B:56:0x014d, B:55:0x0140, B:10:0x001f), top: B:64:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x016c A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x0005, B:6:0x000b, B:8:0x0015, B:15:0x0047, B:17:0x004f, B:18:0x0056, B:20:0x005e, B:21:0x006a, B:23:0x0073, B:25:0x007d, B:27:0x00ab, B:28:0x00ae, B:29:0x00b2, B:30:0x00b5, B:32:0x00be, B:34:0x00c4, B:35:0x00c9, B:36:0x00cd, B:39:0x00d8, B:42:0x00e2, B:44:0x00ea, B:49:0x0107, B:51:0x011a, B:53:0x0122, B:57:0x0154, B:59:0x015e, B:60:0x016c, B:54:0x013c, B:48:0x00f6, B:56:0x014d, B:55:0x0140, B:10:0x001f), top: B:64:0x0001 }] */
    public final synchronized void zzf(List<com.google.android.gms.internal.measurement.zzn> list) {
        Long lValueOf;
        Map<String, Object> mapZzk;
        Object obj;
        Map<String, Object> map;
        for (com.google.android.gms.internal.measurement.zzn zznVar : list) {
            if (zznVar.name == null || !zznVar.name.startsWith("gaExperiment:")) {
                String strValueOf = String.valueOf(zznVar);
                zzdi.v(new StringBuilder(String.valueOf(strValueOf).length() + 22).append("Ignored supplemental: ").append(strValueOf).toString());
            } else {
                DataLayer dataLayer = this.zzazg;
                if (zznVar.zzqe == null) {
                    zzdi.zzab("supplemental missing experimentSupplemental");
                } else {
                    for (com.google.android.gms.internal.measurement.zzp zzpVar : zznVar.zzqe.zzop) {
                        dataLayer.zzdd(zzgj.zzc(zzpVar));
                    }
                    for (com.google.android.gms.internal.measurement.zzp zzpVar2 : zznVar.zzqe.zzoo) {
                        Object objZzh = zzgj.zzh(zzpVar2);
                        if (!(objZzh instanceof Map)) {
                            String strValueOf2 = String.valueOf(objZzh);
                            zzdi.zzab(new StringBuilder(String.valueOf(strValueOf2).length() + 36).append("value: ").append(strValueOf2).append(" is not a map value, ignored.").toString());
                            map = null;
                        } else {
                            map = (Map) objZzh;
                        }
                        if (map != null) {
                            dataLayer.push(map);
                        }
                    }
                    for (com.google.android.gms.internal.measurement.zzi zziVar : zznVar.zzqe.zzoq) {
                        if (zziVar.zzoj == null) {
                            zzdi.zzab("GaExperimentRandom: No key");
                        } else {
                            Object objValueOf = dataLayer.get(zziVar.zzoj);
                            if (!(objValueOf instanceof Number)) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(((Number) objValueOf).longValue());
                            }
                            long j = zziVar.zzok;
                            long j2 = zziVar.zzol;
                            if (zziVar.zzom && lValueOf != null && lValueOf.longValue() >= j && lValueOf.longValue() <= j2) {
                                dataLayer.zzdd(zziVar.zzoj);
                                mapZzk = DataLayer.zzk(zziVar.zzoj, objValueOf);
                                if (zziVar.zzon > 0) {
                                    if (!mapZzk.containsKey("gtm")) {
                                        mapZzk.put("gtm", DataLayer.mapOf("lifetime", Long.valueOf(zziVar.zzon)));
                                    } else {
                                        obj = mapZzk.get("gtm");
                                        if (obj instanceof Map) {
                                            ((Map) obj).put("lifetime", Long.valueOf(zziVar.zzon));
                                        } else {
                                            zzdi.zzab("GaExperimentRandom: gtm not a map");
                                        }
                                    }
                                }
                                dataLayer.push(mapZzk);
                            } else if (j <= j2) {
                                objValueOf = Long.valueOf(Math.round((Math.random() * (j2 - j)) + j));
                                dataLayer.zzdd(zziVar.zzoj);
                                mapZzk = DataLayer.zzk(zziVar.zzoj, objValueOf);
                                if (zziVar.zzon > 0) {
                                    if (!mapZzk.containsKey("gtm")) {
                                        mapZzk.put("gtm", DataLayer.mapOf("lifetime", Long.valueOf(zziVar.zzon)));
                                    } else {
                                        obj = mapZzk.get("gtm");
                                        if (obj instanceof Map) {
                                            ((Map) obj).put("lifetime", Long.valueOf(zziVar.zzon));
                                        } else {
                                            zzdi.zzab("GaExperimentRandom: gtm not a map");
                                        }
                                    }
                                }
                                dataLayer.push(mapZzk);
                            } else {
                                zzdi.zzab("GaExperimentRandom: random range invalid");
                            }
                        }
                    }
                }
            }
        }
    }

    public final synchronized void zzda(String str) {
        zzdw(str);
        zzar zzarVarZzoi = this.zzber.zzdm(str).zzoi();
        Iterator<zzru> it = zza(this.zzbex, new HashSet(), new zzff(this), zzarVarZzoi.zznx()).getObject().iterator();
        while (it.hasNext()) {
            zza(this.zzbes, it.next(), new HashSet(), zzarVarZzoi.zznw());
        }
        zzdw(null);
    }

    public final zzdz<com.google.android.gms.internal.measurement.zzp> zzdv(String str) {
        this.zzbfa = 0;
        return zza(str, new HashSet(), this.zzber.zzdl(str).zzoh());
    }

    @VisibleForTesting
    private final synchronized void zzdw(String str) {
        this.zzbez = str;
    }

    final synchronized String zzpj() {
        return this.zzbez;
    }

    private static zzfi zzb(Map<String, zzfi> map, String str) {
        zzfi zzfiVar = map.get(str);
        if (zzfiVar == null) {
            zzfi zzfiVar2 = new zzfi();
            map.put(str, zzfiVar2);
            return zzfiVar2;
        }
        return zzfiVar;
    }

    private final zzdz<Set<zzru>> zza(Set<zzry> set, Set<String> set2, zzfg zzfgVar, zzfa zzfaVar) {
        zzdz zzdzVar;
        Set<zzru> hashSet = new HashSet<>();
        Set<zzru> hashSet2 = new HashSet<>();
        boolean z = true;
        Iterator<zzry> it = set.iterator();
        while (true) {
            boolean z2 = z;
            if (it.hasNext()) {
                zzry next = it.next();
                zzeq zzeqVarZzow = zzfaVar.zzow();
                boolean z3 = true;
                Iterator<zzru> it2 = next.zzsb().iterator();
                while (true) {
                    boolean z4 = z3;
                    if (it2.hasNext()) {
                        zzdz<Boolean> zzdzVarZza = zza(it2.next(), set2, zzeqVarZzow.zzoq());
                        if (zzdzVarZza.getObject().booleanValue()) {
                            zzgj.zzj(false);
                            zzdzVar = new zzdz(false, zzdzVarZza.zzoy());
                            break;
                        }
                        z3 = z4 && zzdzVarZza.zzoy();
                    } else {
                        Iterator<zzru> it3 = next.zzsa().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                zzdz<Boolean> zzdzVarZza2 = zza(it3.next(), set2, zzeqVarZzow.zzor());
                                if (!zzdzVarZza2.getObject().booleanValue()) {
                                    zzgj.zzj(false);
                                    zzdzVar = new zzdz(false, zzdzVarZza2.zzoy());
                                    break;
                                }
                                z4 = z4 && zzdzVarZza2.zzoy();
                            } else {
                                zzgj.zzj(true);
                                zzdzVar = new zzdz(true, z4);
                                break;
                            }
                        }
                    }
                }
                if (((Boolean) zzdzVar.getObject()).booleanValue()) {
                    zzfgVar.zza(next, hashSet, hashSet2, zzeqVarZzow);
                }
                z = z2 && zzdzVar.zzoy();
            } else {
                hashSet.removeAll(hashSet2);
                zzfaVar.zzb(hashSet);
                return new zzdz<>(hashSet, z2);
            }
        }
    }

    private static String zza(zzru zzruVar) {
        return zzgj.zzc(zzruVar.zzry().get(com.google.android.gms.internal.measurement.zzb.INSTANCE_NAME.toString()));
    }

    private static void zza(Map<String, zzbq> map, zzbq zzbqVar) {
        if (map.containsKey(zzbqVar.zzok())) {
            String strValueOf = String.valueOf(zzbqVar.zzok());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Duplicate function type name: ".concat(strValueOf) : new String("Duplicate function type name: "));
        }
        map.put(zzbqVar.zzok(), zzbqVar);
    }

    @VisibleForTesting
    private final void zza(zzbq zzbqVar) {
        zza(this.zzbeu, zzbqVar);
    }

    @VisibleForTesting
    private final void zzb(zzbq zzbqVar) {
        zza(this.zzbes, zzbqVar);
    }

    @VisibleForTesting
    private final void zzc(zzbq zzbqVar) {
        zza(this.zzbet, zzbqVar);
    }

    @VisibleForTesting
    private final zzdz<Boolean> zza(zzru zzruVar, Set<String> set, zzen zzenVar) {
        zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVarZza = zza(this.zzbet, zzruVar, set, zzenVar);
        Boolean boolZzg = zzgj.zzg(zzdzVarZza.getObject());
        zzenVar.zza(zzgj.zzj(boolZzg));
        return new zzdz<>(boolZzg, zzdzVarZza.zzoy());
    }

    private final String zzpk() {
        if (this.zzbfa <= 1) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toString(this.zzbfa));
        for (int i = 2; i < this.zzbfa; i++) {
            sb.append(' ');
        }
        sb.append(": ");
        return sb.toString();
    }

    private final zzdz<com.google.android.gms.internal.measurement.zzp> zza(String str, Set<String> set, zzdl zzdlVar) {
        zzru next;
        zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVar;
        this.zzbfa++;
        zzfh zzfhVar = this.zzbew.get(str);
        if (zzfhVar != null) {
            this.zzber.zzoj();
            zza(zzfhVar.zzpm(), set);
            this.zzbfa--;
            return zzfhVar.zzpl();
        }
        zzfi zzfiVar = this.zzbey.get(str);
        if (zzfiVar == null) {
            String strZzpk = zzpk();
            zzdi.e(new StringBuilder(String.valueOf(strZzpk).length() + 15 + String.valueOf(str).length()).append(strZzpk).append("Invalid macro: ").append(str).toString());
            this.zzbfa--;
            return zzbep;
        }
        zzdz<Set<zzru>> zzdzVarZza = zza(zzfiVar.zzpn(), set, new zzfe(this, zzfiVar.zzpo(), zzfiVar.zzpp(), zzfiVar.zzpr(), zzfiVar.zzpq()), zzdlVar.zznx());
        if (zzdzVarZza.getObject().isEmpty()) {
            next = zzfiVar.zzps();
        } else {
            if (zzdzVarZza.getObject().size() > 1) {
                String strZzpk2 = zzpk();
                zzdi.zzab(new StringBuilder(String.valueOf(strZzpk2).length() + 37 + String.valueOf(str).length()).append(strZzpk2).append("Multiple macros active for macroName ").append(str).toString());
            }
            next = zzdzVarZza.getObject().iterator().next();
        }
        if (next == null) {
            this.zzbfa--;
            return zzbep;
        }
        zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVarZza2 = zza(this.zzbeu, next, set, zzdlVar.zzop());
        boolean z = zzdzVarZza.zzoy() && zzdzVarZza2.zzoy();
        if (zzdzVarZza2 == zzbep) {
            zzdzVar = zzbep;
        } else {
            zzdzVar = new zzdz<>(zzdzVarZza2.getObject(), z);
        }
        com.google.android.gms.internal.measurement.zzp zzpVarZzpm = next.zzpm();
        if (zzdzVar.zzoy()) {
            this.zzbew.zza(str, new zzfh(zzdzVar, zzpVarZzpm));
        }
        zza(zzpVarZzpm, set);
        this.zzbfa--;
        return zzdzVar;
    }

    private final void zza(com.google.android.gms.internal.measurement.zzp zzpVar, Set<String> set) {
        zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVarZza;
        if (zzpVar != null && (zzdzVarZza = zza(zzpVar, set, new zzdx())) != zzbep) {
            Object objZzh = zzgj.zzh(zzdzVarZza.getObject());
            if (objZzh instanceof Map) {
                this.zzazg.push((Map) objZzh);
                return;
            }
            if (objZzh instanceof List) {
                for (Object obj : (List) objZzh) {
                    if (obj instanceof Map) {
                        this.zzazg.push((Map) obj);
                    } else {
                        zzdi.zzab("pushAfterEvaluate: value not a Map");
                    }
                }
                return;
            }
            zzdi.zzab("pushAfterEvaluate: value not a Map or List");
        }
    }

    private final zzdz<com.google.android.gms.internal.measurement.zzp> zza(com.google.android.gms.internal.measurement.zzp zzpVar, Set<String> set, zzgm zzgmVar) {
        if (!zzpVar.zzqs) {
            return new zzdz<>(zzpVar, true);
        }
        switch (zzpVar.type) {
            case 2:
                com.google.android.gms.internal.measurement.zzp zzpVarZzk = zzrs.zzk(zzpVar);
                zzpVarZzk.zzqj = new com.google.android.gms.internal.measurement.zzp[zzpVar.zzqj.length];
                for (int i = 0; i < zzpVar.zzqj.length; i++) {
                    zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVarZza = zza(zzpVar.zzqj[i], set, zzgmVar.zzw(i));
                    if (zzdzVarZza == zzbep) {
                        return zzbep;
                    }
                    zzpVarZzk.zzqj[i] = zzdzVarZza.getObject();
                }
                return new zzdz<>(zzpVarZzk, false);
            case 3:
                com.google.android.gms.internal.measurement.zzp zzpVarZzk2 = zzrs.zzk(zzpVar);
                if (zzpVar.zzqk.length != zzpVar.zzql.length) {
                    String strValueOf = String.valueOf(zzpVar.toString());
                    zzdi.e(strValueOf.length() != 0 ? "Invalid serving value: ".concat(strValueOf) : new String("Invalid serving value: "));
                    return zzbep;
                }
                zzpVarZzk2.zzqk = new com.google.android.gms.internal.measurement.zzp[zzpVar.zzqk.length];
                zzpVarZzk2.zzql = new com.google.android.gms.internal.measurement.zzp[zzpVar.zzqk.length];
                for (int i2 = 0; i2 < zzpVar.zzqk.length; i2++) {
                    zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVarZza2 = zza(zzpVar.zzqk[i2], set, zzgmVar.zzx(i2));
                    zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVarZza3 = zza(zzpVar.zzql[i2], set, zzgmVar.zzy(i2));
                    if (zzdzVarZza2 == zzbep || zzdzVarZza3 == zzbep) {
                        return zzbep;
                    }
                    zzpVarZzk2.zzqk[i2] = zzdzVarZza2.getObject();
                    zzpVarZzk2.zzql[i2] = zzdzVarZza3.getObject();
                }
                return new zzdz<>(zzpVarZzk2, false);
            case 4:
                if (set.contains(zzpVar.zzqm)) {
                    String str = zzpVar.zzqm;
                    String string = set.toString();
                    zzdi.e(new StringBuilder(String.valueOf(str).length() + 79 + String.valueOf(string).length()).append("Macro cycle detected.  Current macro reference: ").append(str).append(".  Previous macro references: ").append(string).append(".").toString());
                    return zzbep;
                }
                set.add(zzpVar.zzqm);
                zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVarZza4 = zzgn.zza(zza(zzpVar.zzqm, set, zzgmVar.zzox()), zzpVar.zzqr);
                set.remove(zzpVar.zzqm);
                return zzdzVarZza4;
            case 5:
            case 6:
            default:
                zzdi.e(new StringBuilder(25).append("Unknown type: ").append(zzpVar.type).toString());
                return zzbep;
            case 7:
                com.google.android.gms.internal.measurement.zzp zzpVarZzk3 = zzrs.zzk(zzpVar);
                zzpVarZzk3.zzqq = new com.google.android.gms.internal.measurement.zzp[zzpVar.zzqq.length];
                for (int i3 = 0; i3 < zzpVar.zzqq.length; i3++) {
                    zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVarZza5 = zza(zzpVar.zzqq[i3], set, zzgmVar.zzz(i3));
                    if (zzdzVarZza5 == zzbep) {
                        return zzbep;
                    }
                    zzpVarZzk3.zzqq[i3] = zzdzVarZza5.getObject();
                }
                return new zzdz<>(zzpVarZzk3, false);
        }
    }

    private final zzdz<com.google.android.gms.internal.measurement.zzp> zza(Map<String, zzbq> map, zzru zzruVar, Set<String> set, zzen zzenVar) {
        boolean z;
        com.google.android.gms.internal.measurement.zzp zzpVar = zzruVar.zzry().get(com.google.android.gms.internal.measurement.zzb.FUNCTION.toString());
        if (zzpVar == null) {
            zzdi.e("No function id in properties");
            return zzbep;
        }
        String str = zzpVar.zzqn;
        zzbq zzbqVar = map.get(str);
        if (zzbqVar == null) {
            zzdi.e(String.valueOf(str).concat(" has no backing implementation."));
            return zzbep;
        }
        zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVar = this.zzbev.get(zzruVar);
        if (zzdzVar == null) {
            HashMap map2 = new HashMap();
            boolean z2 = true;
            for (Map.Entry<String, com.google.android.gms.internal.measurement.zzp> entry : zzruVar.zzry().entrySet()) {
                zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVarZza = zza(entry.getValue(), set, zzenVar.zzds(entry.getKey()).zzb(entry.getValue()));
                if (zzdzVarZza == zzbep) {
                    return zzbep;
                }
                if (zzdzVarZza.zzoy()) {
                    zzruVar.zza(entry.getKey(), zzdzVarZza.getObject());
                    z = z2;
                } else {
                    z = false;
                }
                map2.put(entry.getKey(), zzdzVarZza.getObject());
                z2 = z;
            }
            if (!zzbqVar.zza(map2.keySet())) {
                String strValueOf = String.valueOf(zzbqVar.zzol());
                String strValueOf2 = String.valueOf(map2.keySet());
                zzdi.e(new StringBuilder(String.valueOf(str).length() + 43 + String.valueOf(strValueOf).length() + String.valueOf(strValueOf2).length()).append("Incorrect keys for function ").append(str).append(" required ").append(strValueOf).append(" had ").append(strValueOf2).toString());
                return zzbep;
            }
            boolean z3 = z2 && zzbqVar.zznb();
            zzdz<com.google.android.gms.internal.measurement.zzp> zzdzVar2 = new zzdz<>(zzbqVar.zze(map2), z3);
            if (z3) {
                this.zzbev.zza(zzruVar, zzdzVar2);
            }
            zzenVar.zza(zzdzVar2.getObject());
            return zzdzVar2;
        }
        this.zzber.zzoj();
        return zzdzVar;
    }
}
