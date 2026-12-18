package com.mintegral.msdk.mtgnative.a;

import android.text.TextUtils;
import com.mintegral.msdk.base.utils.t;
import com.mintegral.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AbsNativeCache.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b<K, V> {
    public abstract void a(K k, V v);

    public abstract void a(String str);

    public abstract void a(String str, Campaign campaign);

    public abstract V b(K k, int i);

    public V a(K k, int i) {
        return null;
    }

    public static long a() {
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB == null) {
            com.mintegral.msdk.b.b.a();
            aVarB = com.mintegral.msdk.b.b.b();
        }
        return aVarB.az() * 1000;
    }

    public static void a(String str, List<Campaign> list, Map<String, Map<Long, Object>> map) {
        if (!TextUtils.isEmpty(str) && list != null && list.size() > 0) {
            HashMap map2 = new HashMap();
            map2.put(Long.valueOf(System.currentTimeMillis()), list);
            map.put(str, map2);
        }
    }

    public static List<Campaign> a(String str, Map<String, Map<Long, Object>> map, int i) {
        Map<Long, Object> map2;
        if (!TextUtils.isEmpty(str) && map != null && map.containsKey(str) && (map2 = map.get(str)) != null && map2.size() > 0) {
            Iterator<Map.Entry<Long, Object>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Long, Object> next = it.next();
                if (System.currentTimeMillis() - next.getKey().longValue() > a()) {
                    it.remove();
                    return null;
                }
                List list = (List) next.getValue();
                if (list != null && list.size() > 0) {
                    if (i == 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(list);
                        it.remove();
                        return arrayList;
                    }
                    return list.subList(0, Math.min(list.size(), i));
                }
            }
        }
        return null;
    }

    public static void a(Campaign campaign, String str, Map<String, Map<Long, Object>> map) {
        if (campaign != null || !TextUtils.isEmpty(str) || map != null || map.containsKey(str)) {
            Iterator<Map.Entry<Long, Object>> it = map.get(str).entrySet().iterator();
            while (it.hasNext()) {
                List list = (List) it.next().getValue();
                if (list != null && list.size() > 0) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((Campaign) it2.next()).getId().equals(campaign.getId())) {
                            it2.remove();
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void a(String str, Map<String, Map<Long, Object>> map) {
        try {
            if (!t.a(str) && map != null && map.containsKey(str)) {
                Iterator<String> it = map.keySet().iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (t.b(next) && next.equals(str)) {
                        it.remove();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
