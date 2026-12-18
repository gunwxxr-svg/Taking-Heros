package com.mintegral.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DownLoadManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static c a;
    private boolean c = false;
    private ConcurrentHashMap<String, k> d = new ConcurrentHashMap<>();
    private ThreadPoolExecutor b = new ThreadPoolExecutor(5, 5, 15, TimeUnit.SECONDS, new LinkedBlockingDeque());

    private c() {
        this.b.allowCoreThreadTimeOut(true);
    }

    public static c getInstance() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    public final a a(String str, String str2) {
        k kVarC = c(str);
        if (kVarC == null) {
            return null;
        }
        return kVarC.a(str2);
    }

    public final a a(String str) {
        k kVarC = c(str);
        if (kVarC == null) {
            return null;
        }
        return kVarC.b();
    }

    private k c(String str) {
        if (this.d == null || !this.d.containsKey(str)) {
            return null;
        }
        return this.d.get(str);
    }

    public final boolean b(String str) {
        Exception e;
        Iterator<Map.Entry<String, a>> it;
        boolean z = false;
        try {
            k kVarC = c(str);
            boolean z2 = (kVarC == null || kVarC.a() == null) ? false : true;
            try {
                CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayListE = kVarC.e();
                if (copyOnWriteArrayListE != null && copyOnWriteArrayListE.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < copyOnWriteArrayListE.size(); i++) {
                        Map<String, a> map = copyOnWriteArrayListE.get(i);
                        if (map != null) {
                            Set<Map.Entry<String, a>> setEntrySet = map.entrySet();
                            if (setEntrySet == null || setEntrySet.size() <= 0 || (it = setEntrySet.iterator()) == null) {
                                break;
                            }
                            if (it.hasNext()) {
                                arrayList.add(it.next().getValue().k().getRequestIdNotice());
                            }
                        }
                    }
                    if (com.mintegral.msdk.videocommon.a.a() != null && com.mintegral.msdk.videocommon.a.a().size() > 0 && arrayList.size() > 0) {
                        Iterator<Map.Entry<String, com.mintegral.msdk.videocommon.a.C0131a>> it2 = com.mintegral.msdk.videocommon.a.a().entrySet().iterator();
                        while (it2.hasNext()) {
                            if (!arrayList.contains(it2.next().getKey())) {
                                it2.remove();
                            }
                        }
                    }
                }
                return z2;
            } catch (Exception e2) {
                try {
                    if (MIntegralConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                    return z2;
                } catch (Exception e3) {
                    e = e3;
                    z = z2;
                    if (MIntegralConstans.DEBUG) {
                        e.printStackTrace();
                        return z;
                    }
                    return z;
                }
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    public void load(String str) {
        k kVarC = c(str);
        if (kVarC != null) {
            kVarC.c();
        }
    }

    public k createUnitCache(Context context, String str, List list, int i, com.mintegral.msdk.videocommon.listener.a aVar) {
        if (TextUtils.isEmpty(str) || list == null) {
            return null;
        }
        if (this.d.containsKey(str)) {
            k kVar = this.d.get(str);
            kVar.a(aVar);
            kVar.a((List<CampaignEx>) list);
            return kVar;
        }
        k kVar2 = new k(list, this.b, str, i);
        kVar2.a(aVar);
        this.d.put(str, kVar2);
        return kVar2;
    }

    public final void a(boolean z) {
        this.c = z;
        if (this.d != null) {
            Iterator<Map.Entry<String, k>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                k value = it.next().getValue();
                if (value != null) {
                    value.d();
                }
            }
        }
    }

    public final int a(String str, d dVar) {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayListE;
        Iterator<Map.Entry<String, a>> it;
        a value;
        CampaignEx campaignExK;
        if (this.d == null) {
            return 0;
        }
        Iterator<Map.Entry<String, k>> it2 = this.d.entrySet().iterator();
        while (it2.hasNext()) {
            k value2 = it2.next().getValue();
            if (value2 != null && (copyOnWriteArrayListE = value2.e()) != null) {
                for (int i = 0; i < copyOnWriteArrayListE.size(); i++) {
                    Map<String, a> map = copyOnWriteArrayListE.get(i);
                    if (map != null) {
                        Set<Map.Entry<String, a>> setEntrySet = map.entrySet();
                        if (setEntrySet == null || (it = setEntrySet.iterator()) == null) {
                            return 0;
                        }
                        if (it.hasNext() && (value = it.next().getValue()) != null && value.g() && (campaignExK = value.k()) != null) {
                            String videoUrlEncode = campaignExK.getVideoUrlEncode();
                            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(videoUrlEncode) && str.equals(videoUrlEncode) && value.g()) {
                                value.a(dVar);
                                return value.h();
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final void b(boolean z) {
        if (z) {
            if (this.c) {
                return;
            }
        } else {
            this.c = false;
        }
        if (this.d != null) {
            Iterator<Map.Entry<String, k>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().c();
            }
        }
    }

    public final void a() {
        if (this.d != null) {
            for (Map.Entry<String, k> entry : this.d.entrySet()) {
                k value = entry.getValue();
                String key = entry.getKey();
                try {
                    Class.forName("com.mintegral.msdk.videocommon.e.a");
                    com.mintegral.msdk.videocommon.e.b.a();
                    com.mintegral.msdk.videocommon.e.c cVarA = com.mintegral.msdk.videocommon.e.b.a(com.mintegral.msdk.base.controller.a.d().k(), key);
                    if (cVarA != null) {
                        if (cVarA.D() == 2) {
                            value.d();
                        } else {
                            value.c();
                        }
                    }
                } catch (Exception e) {
                    try {
                        if (!TextUtils.isEmpty(key)) {
                            com.mintegral.msdk.b.b.a();
                            com.mintegral.msdk.b.d dVarC = com.mintegral.msdk.b.b.c(com.mintegral.msdk.base.controller.a.d().k(), key);
                            if ((dVarC == null ? com.mintegral.msdk.b.d.c(key) : dVarC).j() == 2) {
                                value.d();
                            } else {
                                value.c();
                            }
                        }
                    } catch (Exception e2) {
                    }
                }
            }
        }
    }
}
