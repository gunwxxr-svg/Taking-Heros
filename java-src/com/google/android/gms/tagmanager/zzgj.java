package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class zzgj {
    private static final Object zzbgo = null;
    private static Long zzbgp = new Long(0);
    private static Double zzbgq = new Double(0.0d);
    private static zzgi zzbgr = zzgi.zzar(0);
    private static String zzbgs = new String("");
    private static Boolean zzbgt = new Boolean(false);
    private static List<Object> zzbgu = new ArrayList(0);
    private static Map<Object, Object> zzbgv = new HashMap();
    private static com.google.android.gms.internal.measurement.zzp zzbgw = zzj(zzbgs);

    public static Object zzqa() {
        return null;
    }

    public static Long zzqb() {
        return zzbgp;
    }

    public static Double zzqc() {
        return zzbgq;
    }

    public static Boolean zzqd() {
        return zzbgt;
    }

    public static zzgi zzqe() {
        return zzbgr;
    }

    public static String zzqf() {
        return zzbgs;
    }

    public static com.google.android.gms.internal.measurement.zzp zzqg() {
        return zzbgw;
    }

    private static String zzi(Object obj) {
        return obj == null ? zzbgs : obj.toString();
    }

    public static String zzc(com.google.android.gms.internal.measurement.zzp zzpVar) {
        return zzi(zzh(zzpVar));
    }

    public static zzgi zzd(com.google.android.gms.internal.measurement.zzp zzpVar) {
        Object objZzh = zzh(zzpVar);
        if (objZzh instanceof zzgi) {
            return (zzgi) objZzh;
        }
        if (zzl(objZzh)) {
            return zzgi.zzar(zzm(objZzh));
        }
        if (zzk(objZzh)) {
            return zzgi.zza(Double.valueOf(getDouble(objZzh)));
        }
        return zzec(zzi(objZzh));
    }

    public static Long zze(com.google.android.gms.internal.measurement.zzp zzpVar) {
        Object objZzh = zzh(zzpVar);
        if (zzl(objZzh)) {
            return Long.valueOf(zzm(objZzh));
        }
        zzgi zzgiVarZzec = zzec(zzi(objZzh));
        return zzgiVarZzec == zzbgr ? zzbgp : Long.valueOf(zzgiVarZzec.longValue());
    }

    public static Double zzf(com.google.android.gms.internal.measurement.zzp zzpVar) {
        Object objZzh = zzh(zzpVar);
        if (zzk(objZzh)) {
            return Double.valueOf(getDouble(objZzh));
        }
        zzgi zzgiVarZzec = zzec(zzi(objZzh));
        return zzgiVarZzec == zzbgr ? zzbgq : Double.valueOf(zzgiVarZzec.doubleValue());
    }

    public static Boolean zzg(com.google.android.gms.internal.measurement.zzp zzpVar) {
        Object objZzh = zzh(zzpVar);
        if (objZzh instanceof Boolean) {
            return (Boolean) objZzh;
        }
        String strZzi = zzi(objZzh);
        if ("true".equalsIgnoreCase(strZzi)) {
            return Boolean.TRUE;
        }
        if ("false".equalsIgnoreCase(strZzi)) {
            return Boolean.FALSE;
        }
        return zzbgt;
    }

    public static com.google.android.gms.internal.measurement.zzp zzj(Object obj) {
        boolean z = false;
        com.google.android.gms.internal.measurement.zzp zzpVar = new com.google.android.gms.internal.measurement.zzp();
        if (obj instanceof com.google.android.gms.internal.measurement.zzp) {
            return (com.google.android.gms.internal.measurement.zzp) obj;
        }
        if (obj instanceof String) {
            zzpVar.type = 1;
            zzpVar.string = (String) obj;
        } else if (obj instanceof List) {
            zzpVar.type = 2;
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                com.google.android.gms.internal.measurement.zzp zzpVarZzj = zzj(it.next());
                if (zzpVarZzj == zzbgw) {
                    return zzbgw;
                }
                boolean z3 = z2 || zzpVarZzj.zzqs;
                arrayList.add(zzpVarZzj);
                z2 = z3;
            }
            zzpVar.zzqj = (com.google.android.gms.internal.measurement.zzp[]) arrayList.toArray(new com.google.android.gms.internal.measurement.zzp[0]);
            z = z2;
        } else if (obj instanceof Map) {
            zzpVar.type = 3;
            Set<Map.Entry> setEntrySet = ((Map) obj).entrySet();
            ArrayList arrayList2 = new ArrayList(setEntrySet.size());
            ArrayList arrayList3 = new ArrayList(setEntrySet.size());
            boolean z4 = false;
            for (Map.Entry entry : setEntrySet) {
                com.google.android.gms.internal.measurement.zzp zzpVarZzj2 = zzj(entry.getKey());
                com.google.android.gms.internal.measurement.zzp zzpVarZzj3 = zzj(entry.getValue());
                if (zzpVarZzj2 == zzbgw || zzpVarZzj3 == zzbgw) {
                    return zzbgw;
                }
                boolean z5 = z4 || zzpVarZzj2.zzqs || zzpVarZzj3.zzqs;
                arrayList2.add(zzpVarZzj2);
                arrayList3.add(zzpVarZzj3);
                z4 = z5;
            }
            zzpVar.zzqk = (com.google.android.gms.internal.measurement.zzp[]) arrayList2.toArray(new com.google.android.gms.internal.measurement.zzp[0]);
            zzpVar.zzql = (com.google.android.gms.internal.measurement.zzp[]) arrayList3.toArray(new com.google.android.gms.internal.measurement.zzp[0]);
            z = z4;
        } else if (zzk(obj)) {
            zzpVar.type = 1;
            zzpVar.string = obj.toString();
        } else if (zzl(obj)) {
            zzpVar.type = 6;
            zzpVar.zzqo = zzm(obj);
        } else if (obj instanceof Boolean) {
            zzpVar.type = 8;
            zzpVar.zzqp = ((Boolean) obj).booleanValue();
        } else {
            String strValueOf = String.valueOf(obj == null ? "null" : obj.getClass().toString());
            zzdi.e(strValueOf.length() != 0 ? "Converting to Value from unknown object type: ".concat(strValueOf) : new String("Converting to Value from unknown object type: "));
            return zzbgw;
        }
        zzpVar.zzqs = z;
        return zzpVar;
    }

    public static com.google.android.gms.internal.measurement.zzp zzeb(String str) {
        com.google.android.gms.internal.measurement.zzp zzpVar = new com.google.android.gms.internal.measurement.zzp();
        zzpVar.type = 5;
        zzpVar.zzqn = str;
        return zzpVar;
    }

    private static boolean zzk(Object obj) {
        return (obj instanceof Double) || (obj instanceof Float) || ((obj instanceof zzgi) && ((zzgi) obj).zzpy());
    }

    private static double getDouble(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        zzdi.e("getDouble received non-Number");
        return 0.0d;
    }

    private static boolean zzl(Object obj) {
        return (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || ((obj instanceof zzgi) && ((zzgi) obj).zzpz());
    }

    private static long zzm(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        zzdi.e("getInt64 received non-Number");
        return 0L;
    }

    private static zzgi zzec(String str) {
        try {
            return zzgi.zzea(str);
        } catch (NumberFormatException e) {
            zzdi.e(new StringBuilder(String.valueOf(str).length() + 33).append("Failed to convert '").append(str).append("' to a number.").toString());
            return zzbgr;
        }
    }

    public static Object zzh(com.google.android.gms.internal.measurement.zzp zzpVar) {
        int i = 0;
        if (zzpVar == null) {
            return null;
        }
        switch (zzpVar.type) {
            case 1:
                return zzpVar.string;
            case 2:
                ArrayList arrayList = new ArrayList(zzpVar.zzqj.length);
                com.google.android.gms.internal.measurement.zzp[] zzpVarArr = zzpVar.zzqj;
                int length = zzpVarArr.length;
                while (i < length) {
                    Object objZzh = zzh(zzpVarArr[i]);
                    if (objZzh == null) {
                        return null;
                    }
                    arrayList.add(objZzh);
                    i++;
                }
                return arrayList;
            case 3:
                if (zzpVar.zzqk.length != zzpVar.zzql.length) {
                    String strValueOf = String.valueOf(zzpVar.toString());
                    zzdi.e(strValueOf.length() != 0 ? "Converting an invalid value to object: ".concat(strValueOf) : new String("Converting an invalid value to object: "));
                    return null;
                }
                HashMap map = new HashMap(zzpVar.zzql.length);
                while (i < zzpVar.zzqk.length) {
                    Object objZzh2 = zzh(zzpVar.zzqk[i]);
                    Object objZzh3 = zzh(zzpVar.zzql[i]);
                    if (objZzh2 == null || objZzh3 == null) {
                        return null;
                    }
                    map.put(objZzh2, objZzh3);
                    i++;
                }
                return map;
            case 4:
                zzdi.e("Trying to convert a macro reference to object");
                return null;
            case 5:
                zzdi.e("Trying to convert a function id to object");
                return null;
            case 6:
                return Long.valueOf(zzpVar.zzqo);
            case 7:
                StringBuilder sb = new StringBuilder();
                com.google.android.gms.internal.measurement.zzp[] zzpVarArr2 = zzpVar.zzqq;
                int length2 = zzpVarArr2.length;
                while (i < length2) {
                    String strZzi = zzi(zzh(zzpVarArr2[i]));
                    if (strZzi == zzbgs) {
                        return null;
                    }
                    sb.append(strZzi);
                    i++;
                }
                return sb.toString();
            case 8:
                return Boolean.valueOf(zzpVar.zzqp);
            default:
                zzdi.e(new StringBuilder(46).append("Failed to convert a value of type: ").append(zzpVar.type).toString());
                return null;
        }
    }
}
