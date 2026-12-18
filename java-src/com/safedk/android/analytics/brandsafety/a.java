package com.safedk.android.analytics.brandsafety;

import android.graphics.Bitmap;
import android.view.View;
import android.webkit.WebView;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    protected BrandSafetyUtils.AdType a;
    protected String b;
    private final String c = a.class.getSimpleName();
    private Set<String> d = Collections.newSetFromMap(new ConcurrentHashMap());
    private Map<String, e> e = new ConcurrentHashMap();
    private Map<String, e> f = new HashMap();
    private int g;
    private long h;

    protected abstract boolean a(float f, float f2);

    public a(int i, long j, BrandSafetyUtils.AdType adType, String str) {
        this.b = "";
        this.g = i;
        this.h = j;
        this.a = adType;
        this.b = str;
    }

    public boolean a(View view) {
        try {
            if (view.getVisibility() == 0 && (view instanceof WebView)) {
                return a(view.getWidth(), view.getHeight());
            }
        } catch (Throwable th) {
            Logger.d(e(), "failed to identify ad", th);
        }
        return false;
    }

    public void a() {
        List<BrandSafetyUtils.b> listA = BrandSafetyUtils.a(this.a);
        int size = listA.size() > this.g ? this.g : listA.size();
        for (int i = 0; i < size; i++) {
            BrandSafetyUtils.b bVar = listA.get(i);
            e eVar = new e(bVar.a(), bVar.b(), bVar.c(), bVar.d(), this.a, this.b);
            this.e.put(bVar.a(), eVar);
            Logger.d(e(), "restored banner to upload later: " + eVar.toString());
        }
    }

    public BrandSafetyUtils.AdType b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public void a(String str, e eVar, String str2) {
        Logger.d(e(), "found banner: " + eVar);
        this.f.put(str, eVar);
        a(eVar, str2);
    }

    public e a(String str) {
        return this.f.get(str);
    }

    public boolean b(String str) {
        for (e eVar : this.f.values()) {
            if (eVar.A && eVar.z.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public Map<String, Set<String>> d() {
        HashMap map = new HashMap();
        for (e eVar : this.e.values()) {
            Set hashSet = (Set) map.get(eVar.e());
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            hashSet.add(eVar.b());
            map.put(eVar.e(), hashSet);
        }
        return map;
    }

    public void a(e eVar, Bitmap bitmap, String str, String str2) {
        if (this.e.size() < this.g && !this.d.contains(str)) {
            Logger.d(e(), "Saving banner " + str + " to file");
            String strA = BrandSafetyUtils.a(bitmap, eVar.i, str, str2);
            BrandSafetyUtils.a(eVar.l(), eVar.i, str, str2);
            eVar.b(strA);
            eVar.a(BrandSafetyUtils.b(strA));
            this.e.put(eVar.b(), eVar);
            return;
        }
        Logger.d(e(), "Not saving file for banner " + str);
        if (this.d.contains(str)) {
            Logger.d(e(), "Banner " + str + " was already reported");
        } else {
            Logger.d(e(), "Waiting to report stored banners: " + this.e.keySet());
        }
    }

    public void a(List<k> list, String str) {
        Iterator<Map.Entry<String, e>> it = this.f.entrySet().iterator();
        ArrayList arrayList = new ArrayList();
        Iterator<k> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().a);
        }
        if (it.hasNext()) {
            Logger.d(e(), "report unseen banners, with activity address: " + str);
        }
        while (it.hasNext()) {
            e value = it.next().getValue();
            if (!arrayList.contains(value.y) && str.equals(value.z)) {
                Logger.d(this.c, String.format("removed banner: %s", value));
                it.remove();
                c(value.y);
            }
        }
    }

    protected void c(String str) {
    }

    public e a(View view, long j) {
        String strA = BrandSafetyUtils.a(view);
        for (e eVar : this.f.values()) {
            if (eVar.y.equals(strA)) {
                Logger.d(e(), "setting timestamp " + j + " on banner touch, webview address: " + strA);
                eVar.a(j);
                return eVar;
            }
        }
        return null;
    }

    public void a(e eVar, String str) {
        if (eVar != null) {
            com.safedk.android.analytics.brandsafety.creatives.b.c cVarB = CreativeInfoManager.b(eVar.y);
            if (cVarB != null) {
                Logger.d(e(), "attaching " + cVarB.g() + " to banner " + eVar.y);
                cVarB.e(com.safedk.android.analytics.brandsafety.creatives.b.c.h);
                eVar.a(cVarB);
                eVar.m();
                eVar.a(cVarB.h(), false);
            } else {
                Logger.d(e(), "no creative info found for address " + eVar.y);
            }
            if (eVar.e().equals("unknown") || eVar.e() == null || eVar.e().isEmpty()) {
                Logger.d(e(), "report banner - unknown sdk: " + eVar.toString() + ". NOT REPORTING AND REMOVING");
                this.f.remove(eVar);
                return;
            }
            Logger.d(e(), String.format("before report: %s", str));
            Logger.d(e(), "report banner: " + eVar);
            boolean z = !eVar.v;
            boolean z2 = !eVar.w && eVar.f();
            StatsCollector.b().b(new BrandSafetyEvent(eVar.e(), eVar.A ? null : eVar.b(), eVar.i.name(), 0, z2, eVar.g(), eVar.j(), eVar.i(), eVar.d(), 0, 0L, eVar.A, eVar.B != 0, z, eVar.H, eVar.k(), "", eVar.C, eVar.D, eVar.E, eVar.F, eVar.G, eVar.y, false));
            if (z) {
                eVar.b(true);
            }
            if (z2) {
                eVar.c(true);
                return;
            }
            return;
        }
        Logger.d(e(), "Error: Reporting null banner");
    }

    public e d(String str) {
        return this.e.get(str);
    }

    public boolean e(String str) {
        if (this.e.size() <= 0 || !this.e.containsKey(str)) {
            return false;
        }
        Logger.d(e(), "Cleaning stored banner " + str);
        this.d.add(str);
        BrandSafetyUtils.c(this.e.get(str).c());
        this.e.remove(str);
        return true;
    }

    public String e() {
        return this.c;
    }
}
