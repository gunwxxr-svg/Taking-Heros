package com.applovin.impl.sdk;

import com.applovin.nativeAds.AppLovinNativeAdLoadListener;
import com.applovin.sdk.AppLovinLogger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
abstract class dw implements ax, AppLovinNativeAdLoadListener {
    protected final AppLovinSdkImpl a;
    protected final AppLovinLogger b;
    protected final Object c = new Object();
    protected final Map<p, dx> d = new HashMap();
    protected final Map<p, dx> e = new HashMap();
    protected final Map<p, Object> f = new HashMap();
    protected final Set<p> g = new HashSet();

    dw(AppLovinSdkImpl appLovinSdkImpl) {
        this.a = appLovinSdkImpl;
        this.b = appLovinSdkImpl.getLogger();
        a();
    }

    private dx l(p pVar) {
        return this.d.get(pVar);
    }

    private dx m(p pVar) {
        return this.e.get(pVar);
    }

    private dx n(p pVar) {
        dx dxVarM;
        synchronized (this.c) {
            dxVarM = m(pVar);
            if (dxVarM == null || dxVarM.a() <= 0) {
                dxVarM = l(pVar);
            }
        }
        return dxVarM;
    }

    abstract eb a(p pVar);

    abstract p a(cn cnVar);

    abstract void a();

    abstract void a(Object obj, cn cnVar);

    abstract void a(Object obj, p pVar, int i);

    public void a(LinkedHashSet<p> linkedHashSet) {
        if (this.f == null || this.f.isEmpty()) {
            return;
        }
        synchronized (this.c) {
            Iterator<p> it = this.f.keySet().iterator();
            while (it.hasNext()) {
                p next = it.next();
                if (!next.m() && !linkedHashSet.contains(next)) {
                    Object obj = this.f.get(next);
                    it.remove();
                    this.b.userError("AppLovinAdService", "Failed to load ad for zone (" + next.a() + "). Please check that the zone has been added to your AppLovin account.");
                    a(obj, next, -7);
                }
            }
        }
    }

    public boolean a(p pVar, Object obj) {
        boolean z;
        synchronized (this.c) {
            if (k(pVar)) {
                z = false;
            } else {
                b(pVar, obj);
                z = true;
            }
        }
        return z;
    }

    void b(cn cnVar) {
        j(a(cnVar));
    }

    public void b(p pVar, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            j(pVar);
        }
    }

    public void b(p pVar, Object obj) {
        synchronized (this.c) {
            if (this.f.containsKey(pVar)) {
                this.b.w("PreloadManager", "Possibly missing prior registered preload callback.");
            }
            this.f.put(pVar, obj);
        }
    }

    public boolean b(p pVar) {
        return this.f.containsKey(pVar);
    }

    public cn c(p pVar) {
        cn cnVarF;
        synchronized (this.c) {
            dx dxVarN = n(pVar);
            cnVarF = dxVarN != null ? dxVarN.f() : null;
        }
        return cnVarF;
    }

    protected void c(cn cnVar) {
        Object obj;
        p pVarA = a(cnVar);
        boolean zL = pVarA.l();
        synchronized (this.c) {
            obj = this.f.get(pVarA);
            this.f.remove(pVarA);
            this.g.add(pVarA);
            if (obj == null || zL) {
                l(pVarA).a(cnVar);
                this.b.d("PreloadManager", "Ad enqueued: " + cnVar);
            } else {
                this.b.d("PreloadManager", "Additional callback found or dummy ads are enabled; skipping enqueue...");
            }
        }
        if (obj != null) {
            this.b.d("PreloadManager", "Called additional callback regarding " + cnVar);
            try {
                if (zL) {
                    a(obj, new au(pVarA, this.a));
                } else {
                    a(obj, cnVar);
                    b(cnVar);
                }
            } catch (Throwable th) {
                this.a.getLogger().userError("PreloadManager", "Encountered throwable while notifying user callback", th);
            }
        }
        this.b.d("PreloadManager", "Pulled ad from network and saved to preload cache: " + cnVar);
    }

    protected void c(p pVar, int i) {
        Object objRemove;
        this.b.d("PreloadManager", "Failed to pre-load an ad of zone " + pVar + ", error code " + i);
        synchronized (this.c) {
            objRemove = this.f.remove(pVar);
            this.g.add(pVar);
        }
        if (objRemove != null) {
            try {
                a(objRemove, pVar, i);
            } catch (Throwable th) {
                this.a.getLogger().userError("PreloadManager", "Encountered exception while invoking user callback", th);
            }
        }
    }

    public cn d(p pVar) {
        cn cnVarE;
        synchronized (this.c) {
            dx dxVarN = n(pVar);
            cnVarE = dxVarN != null ? dxVarN.e() : null;
        }
        return cnVarE;
    }

    public cn e(p pVar) {
        cn cnVarE;
        synchronized (this.c) {
            dx dxVarL = l(pVar);
            if (dxVarL == null) {
                cnVarE = null;
            } else if (pVar.l()) {
                dx dxVarM = m(pVar);
                if (dxVarM.c()) {
                    cnVarE = new au(pVar, this.a);
                } else if (dxVarL.a() > 0) {
                    dxVarM.a(dxVarL.e());
                    cnVarE = new au(pVar, this.a);
                } else {
                    cnVarE = (dxVarM.a() <= 0 || !((Boolean) this.a.get(ee.cV)).booleanValue()) ? null : new au(pVar, this.a);
                }
            } else {
                cnVarE = dxVarL.e();
            }
        }
        if (cnVarE != null) {
            this.b.d("PreloadManager", "Retrieved ad of zone " + pVar + "...");
        } else {
            this.b.d("PreloadManager", "Unable to retrieve ad of zone " + pVar + "...");
        }
        return cnVarE;
    }

    public boolean f(p pVar) {
        boolean zC;
        synchronized (this.c) {
            dx dxVarL = l(pVar);
            zC = dxVarL != null ? dxVarL.c() : false;
        }
        return zC;
    }

    public void g(p pVar) {
        int iB;
        if (pVar == null) {
            return;
        }
        synchronized (this.c) {
            dx dxVarL = l(pVar);
            iB = dxVarL != null ? dxVarL.b() - dxVarL.a() : 0;
        }
        b(pVar, iB);
    }

    public boolean h(p pVar) {
        synchronized (this.c) {
            dx dxVarM = m(pVar);
            if (((Boolean) this.a.get(ee.cW)).booleanValue() && dxVarM != null && dxVarM.a() > 0) {
                return true;
            }
            dx dxVarL = l(pVar);
            boolean z = (dxVarL == null || dxVarL.d()) ? false : true;
            return z;
        }
    }

    public void i(p pVar) {
        synchronized (this.c) {
            dx dxVarL = l(pVar);
            if (dxVarL != null) {
                dxVarL.a(pVar.f());
            } else {
                this.d.put(pVar, new dx(pVar.f()));
            }
            dx dxVarM = m(pVar);
            if (dxVarM != null) {
                dxVarM.a(pVar.g());
            } else {
                this.e.put(pVar, new dx(pVar.g()));
            }
        }
    }

    public void j(p pVar) {
        if (!((Boolean) this.a.get(ee.J)).booleanValue() || f(pVar)) {
            return;
        }
        this.b.d("PreloadManager", "Preloading ad for zone " + pVar + "...");
        this.a.getTaskManager().a(a(pVar), fi.a, 500L);
    }

    boolean k(p pVar) {
        boolean zContains;
        synchronized (this.c) {
            zContains = this.g.contains(pVar);
        }
        return zContains;
    }
}
