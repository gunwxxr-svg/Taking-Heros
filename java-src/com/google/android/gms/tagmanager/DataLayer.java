package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public class DataLayer {
    public static final String EVENT_KEY = "event";
    public static final Object OBJECT_NOT_PRESENT = new Object();
    private static final String[] zzbap = "gtm.lifetime".toString().split("\\.");
    private static final Pattern zzbaq = Pattern.compile("(\\d+)\\s*([smhd]?)");
    private final ConcurrentHashMap<zzb, Integer> zzbar;
    private final Map<String, Object> zzbas;
    private final ReentrantLock zzbat;
    private final LinkedList<Map<String, Object>> zzbau;
    private final zzc zzbav;
    private final CountDownLatch zzbaw;

    /* JADX INFO: loaded from: classes3.dex */
    interface zzb {
        void zzf(Map<String, Object> map);
    }

    /* JADX INFO: loaded from: classes3.dex */
    interface zzc {
        void zza(zzaq zzaqVar);

        void zza(List<zza> list, long j);

        void zzdf(String str);
    }

    @VisibleForTesting
    DataLayer() {
        this(new zzao());
    }

    DataLayer(zzc zzcVar) {
        this.zzbav = zzcVar;
        this.zzbar = new ConcurrentHashMap<>();
        this.zzbas = new HashMap();
        this.zzbat = new ReentrantLock();
        this.zzbau = new LinkedList<>();
        this.zzbaw = new CountDownLatch(1);
        this.zzbav.zza(new zzap(this));
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class zza {
        public final String mKey;
        public final Object mValue;

        zza(String str, Object obj) {
            this.mKey = str;
            this.mValue = obj;
        }

        public final String toString() {
            String str = this.mKey;
            String string = this.mValue.toString();
            return new StringBuilder(String.valueOf(str).length() + 13 + String.valueOf(string).length()).append("Key: ").append(str).append(" value: ").append(string).toString();
        }

        public final int hashCode() {
            return Arrays.hashCode(new Integer[]{Integer.valueOf(this.mKey.hashCode()), Integer.valueOf(this.mValue.hashCode())});
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.mKey.equals(zzaVar.mKey) && this.mValue.equals(zzaVar.mValue);
        }
    }

    public String toString() {
        String string;
        synchronized (this.zzbas) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Object> entry : this.zzbas.entrySet()) {
                sb.append(String.format("{\n\tKey: %s\n\tValue: %s\n}\n", entry.getKey(), entry.getValue()));
            }
            string = sb.toString();
        }
        return string;
    }

    public void pushEvent(String str, Map<String, Object> map) {
        HashMap map2 = new HashMap(map);
        map2.put("event", str);
        push(map2);
    }

    public void push(String str, Object obj) {
        push(zzk(str, obj));
    }

    public void push(Map<String, Object> map) {
        try {
            this.zzbaw.await();
        } catch (InterruptedException e) {
            zzdi.zzab("DataLayer.push: unexpected InterruptedException");
        }
        zzh(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh(Map<String, Object> map) {
        this.zzbat.lock();
        try {
            this.zzbau.offer(map);
            if (this.zzbat.getHoldCount() == 1) {
                int i = 0;
                while (true) {
                    Map<String, Object> mapPoll = this.zzbau.poll();
                    if (mapPoll == null) {
                        break;
                    }
                    synchronized (this.zzbas) {
                        for (String str : mapPoll.keySet()) {
                            zzb(zzk(str, mapPoll.get(str)), this.zzbas);
                        }
                    }
                    Iterator<zzb> it = this.zzbar.keySet().iterator();
                    while (it.hasNext()) {
                        it.next().zzf(mapPoll);
                    }
                    int i2 = i + 1;
                    if (i2 > 500) {
                        this.zzbau.clear();
                        throw new RuntimeException("Seems like an infinite loop of pushing to the data layer");
                    }
                    i = i2;
                }
            }
            Object obj = map;
            for (String str2 : zzbap) {
                if (!(obj instanceof Map)) {
                    obj = null;
                    break;
                }
                obj = ((Map) obj).get(str2);
            }
            Long lZzde = obj == null ? null : zzde(obj.toString());
            if (lZzde != null) {
                ArrayList arrayList = new ArrayList();
                zza(map, "", arrayList);
                this.zzbav.zza(arrayList, lZzde.longValue());
            }
            this.zzbat.unlock();
        } catch (Throwable th) {
            this.zzbat.unlock();
            throw th;
        }
    }

    final void zzdd(String str) {
        push(str, null);
        this.zzbav.zzdf(str);
    }

    private final void zza(Map<String, Object> map, String str, Collection<zza> collection) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String str2 = str.length() == 0 ? "" : ".";
            String key = entry.getKey();
            String string = new StringBuilder(String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(key).length()).append(str).append(str2).append(key).toString();
            if (entry.getValue() instanceof Map) {
                zza((Map) entry.getValue(), string, collection);
            } else if (!string.equals("gtm.lifetime")) {
                collection.add(new zza(string, entry.getValue()));
            }
        }
    }

    @VisibleForTesting
    private static Long zzde(String str) {
        long j;
        Matcher matcher = zzbaq.matcher(str);
        if (!matcher.matches()) {
            String strValueOf = String.valueOf(str);
            zzdi.zzdi(strValueOf.length() != 0 ? "unknown _lifetime: ".concat(strValueOf) : new String("unknown _lifetime: "));
            return null;
        }
        try {
            j = Long.parseLong(matcher.group(1));
        } catch (NumberFormatException e) {
            String strValueOf2 = String.valueOf(str);
            zzdi.zzab(strValueOf2.length() != 0 ? "illegal number in _lifetime value: ".concat(strValueOf2) : new String("illegal number in _lifetime value: "));
            j = 0;
        }
        if (j <= 0) {
            String strValueOf3 = String.valueOf(str);
            zzdi.zzdi(strValueOf3.length() != 0 ? "non-positive _lifetime: ".concat(strValueOf3) : new String("non-positive _lifetime: "));
            return null;
        }
        String strGroup = matcher.group(2);
        if (strGroup.length() == 0) {
            return Long.valueOf(j);
        }
        switch (strGroup.charAt(0)) {
            case 'd':
                return Long.valueOf(j * 1000 * 60 * 60 * 24);
            case 'h':
                return Long.valueOf(j * 1000 * 60 * 60);
            case 'm':
                return Long.valueOf(j * 1000 * 60);
            case 's':
                return Long.valueOf(j * 1000);
            default:
                String strValueOf4 = String.valueOf(str);
                zzdi.zzab(strValueOf4.length() != 0 ? "unknown units in _lifetime: ".concat(strValueOf4) : new String("unknown units in _lifetime: "));
                return null;
        }
    }

    public Object get(String str) {
        synchronized (this.zzbas) {
            Object obj = this.zzbas;
            for (String str2 : str.split("\\.")) {
                if (!(obj instanceof Map)) {
                    return null;
                }
                obj = ((Map) obj).get(str2);
                if (obj == null) {
                    return null;
                }
            }
            return obj;
        }
    }

    @VisibleForTesting
    public static Map<String, Object> mapOf(Object... objArr) {
        if (objArr.length % 2 != 0) {
            throw new IllegalArgumentException("expected even number of key-value pairs");
        }
        HashMap map = new HashMap();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < objArr.length) {
                if (!(objArr[i2] instanceof String)) {
                    String strValueOf = String.valueOf(objArr[i2]);
                    throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 21).append("key is not a string: ").append(strValueOf).toString());
                }
                map.put((String) objArr[i2], objArr[i2 + 1]);
                i = i2 + 2;
            } else {
                return map;
            }
        }
    }

    @VisibleForTesting
    public static List<Object> listOf(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    final void zza(zzb zzbVar) {
        this.zzbar.put(zzbVar, 0);
    }

    static Map<String, Object> zzk(String str, Object obj) {
        HashMap map = new HashMap();
        String[] strArrSplit = str.toString().split("\\.");
        int i = 0;
        HashMap map2 = map;
        while (i < strArrSplit.length - 1) {
            HashMap map3 = new HashMap();
            map2.put(strArrSplit[i], map3);
            i++;
            map2 = map3;
        }
        map2.put(strArrSplit[strArrSplit.length - 1], obj);
        return map;
    }

    @VisibleForTesting
    private final void zzb(Map<String, Object> map, Map<String, Object> map2) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof List) {
                if (!(map2.get(str) instanceof List)) {
                    map2.put(str, new ArrayList());
                }
                zza((List<Object>) obj, (List<Object>) map2.get(str));
            } else if (obj instanceof Map) {
                if (!(map2.get(str) instanceof Map)) {
                    map2.put(str, new HashMap());
                }
                zzb((Map) obj, (Map) map2.get(str));
            } else {
                map2.put(str, obj);
            }
        }
    }

    @VisibleForTesting
    private final void zza(List<Object> list, List<Object> list2) {
        while (list2.size() < list.size()) {
            list2.add(null);
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < list.size()) {
                Object obj = list.get(i2);
                if (obj instanceof List) {
                    if (!(list2.get(i2) instanceof List)) {
                        list2.set(i2, new ArrayList());
                    }
                    zza((List<Object>) obj, (List<Object>) list2.get(i2));
                } else if (obj instanceof Map) {
                    if (!(list2.get(i2) instanceof Map)) {
                        list2.set(i2, new HashMap());
                    }
                    zzb((Map) obj, (Map) list2.get(i2));
                } else if (obj != OBJECT_NOT_PRESENT) {
                    list2.set(i2, obj);
                }
                i = i2 + 1;
            } else {
                return;
            }
        }
    }
}
