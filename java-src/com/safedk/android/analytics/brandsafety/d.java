package com.safedk.android.analytics.brandsafety;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.SafeDK;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d implements f, com.safedk.android.internal.a {
    public static final int a = 5000;
    public static final int b = 1000;
    public static final int c = 480;
    private static final String e = "BannerFinder";
    private static final int g = 2000;
    private final Map<String, com.safedk.android.analytics.brandsafety.a> f;
    private int h;
    private int i;
    private int j;
    private int k;
    private TimerTask l;
    private ScheduledFuture<?> o;
    private e q;
    private Map<String, String> r;
    private final ScheduledExecutorService m = Executors.newScheduledThreadPool(1);
    private long n = 0;
    List<k> d = new ArrayList();
    private int p = 180000;

    public d(int i, int i2, int i3, int i4, Map<String, com.safedk.android.analytics.brandsafety.a> map, Map<String, String> map2) {
        Logger.d(e, "Banner finder: scan interval = " + i);
        this.j = i3;
        this.h = i;
        this.i = i2;
        this.k = i4;
        this.f = map;
        this.r = map2;
        Iterator<com.safedk.android.analytics.brandsafety.a> it = this.f.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        com.safedk.android.internal.b.getInstance().registerBackgroundForegroundListener(this);
    }

    void a(final Activity activity) {
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.d.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        String strA = BrandSafetyUtils.a(activity.toString(), true);
                        boolean zA = d.this.a(BrandSafetyUtils.c(activity.getClass()), jElapsedRealtime, strA);
                        if (zA) {
                            d.this.n = jElapsedRealtime;
                            d.this.d.clear();
                            String strA2 = BrandSafetyUtils.a(activity.toString(), false);
                            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
                            ArrayList arrayList = new ArrayList();
                            d.this.a(viewGroup, (String) null, (List<View>) arrayList, d.this.d, 1);
                            Logger.d(d.e, "visible webviews: " + d.this.d.toString());
                            for (int i = 0; i < arrayList.size(); i++) {
                                View view = (View) arrayList.get(i);
                                k kVar = d.this.d.get(i);
                                com.safedk.android.analytics.brandsafety.a aVar = kVar.c;
                                if (aVar != null) {
                                    String str = kVar.a;
                                    String str2 = kVar.b;
                                    e eVarA = aVar.a(str);
                                    boolean z = eVarA != null && eVarA.y.equals(str);
                                    boolean z2 = eVarA != null && eVarA.A;
                                    if (eVarA != null && eVarA.b() != null && eVarA.b() == null && !z2 && eVarA.B != 0) {
                                        Logger.d(d.e, "banner with click but no hash, take screenshot 1");
                                        d.this.a(view, eVarA);
                                        eVarA.A = true;
                                    }
                                    if (z && !z2) {
                                        Logger.d(d.e, "return from iterate - banner: " + eVarA.b() + " waiting to report");
                                    } else if (eVarA == null) {
                                        aVar.a(d.this.d, strA);
                                        Logger.d(d.e, "take screenshot 1");
                                        aVar.a(str, d.this.a(str2, view, str, strA, strA2, aVar, kVar), "iterate()");
                                    } else {
                                        Logger.d(d.e, "take screenshot 2");
                                        Bitmap bitmapA = BrandSafetyUtils.a(view, d.this.k);
                                        d.this.a(bitmapA, d.this.a(bitmapA), eVarA, aVar);
                                    }
                                }
                            }
                            if (zA && d.this.d.isEmpty()) {
                                d.this.d(strA);
                            }
                            if (d.this.q != null && !d.this.a(d.this.d, d.this.q.y)) {
                                d.this.g();
                            }
                        }
                    } catch (Throwable th) {
                        Logger.e(d.e, "Failed while scanning the screen for banners", th);
                        new com.safedk.android.analytics.a.c().b(th);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, e eVar) {
        eVar.a(a(BrandSafetyUtils.a(view, this.k)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        this.r.clear();
        Iterator<com.safedk.android.analytics.brandsafety.a> it = this.f.values().iterator();
        while (it.hasNext()) {
            it.next().a(this.d, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(List<k> list, String str) {
        boolean z = false;
        Iterator<k> it = list.iterator();
        while (true) {
            boolean z2 = z;
            if (it.hasNext()) {
                z = it.next().a.equals(str) ? true : z2;
            } else {
                return z2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e a(String str, View view, String str2, String str3, String str4, com.safedk.android.analytics.brandsafety.a aVar, k kVar) {
        boolean zEquals = aVar.a.equals(BrandSafetyUtils.AdType.NATIVE);
        e eVar = new e("", str, str2, str3, str4, aVar.a, aVar.b, zEquals);
        eVar.A = true;
        if (zEquals) {
            eVar.C = SafeDK.getInstance().w();
            eVar.D = SafeDK.getInstance().x();
            eVar.E = kVar.d;
            eVar.F = kVar.e;
            eVar.G = kVar.f;
        }
        a(view, eVar);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(boolean z, long j, String str) {
        if (z) {
            return false;
        }
        Iterator<com.safedk.android.analytics.brandsafety.a> it = this.f.values().iterator();
        while (it.hasNext()) {
            if (it.next().b(str)) {
                return true;
            }
        }
        return j - this.n >= ((long) this.h);
    }

    protected void a(ViewGroup viewGroup, String str, List<View> list, List<k> list2, int i) {
        if (viewGroup != null) {
            String strA = BrandSafetyUtils.a(viewGroup.getClass());
            if (TextUtils.isEmpty(strA)) {
                strA = str;
            }
            if (!a((View) viewGroup, strA, list, list2, i)) {
                int i2 = i;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    if (!a(childAt, strA, list, list2, i2) && (childAt instanceof ViewGroup)) {
                        i2++;
                        a((ViewGroup) childAt, strA, list, list2, i2);
                    }
                }
            }
        }
    }

    private boolean a(View view, String str, List<View> list, List<k> list2, int i) {
        String strA = BrandSafetyUtils.a(view);
        int width = view.getWidth();
        int height = view.getHeight();
        com.safedk.android.analytics.brandsafety.a aVarB = b(view);
        if (aVarB == null) {
            return false;
        }
        String strA2 = a(view, strA, str, aVarB);
        list2.add(new k(strA, strA2, aVarB, view.getWidth(), view.getHeight(), i));
        list.add(view);
        Logger.d(e, "found view = " + view + ": width = " + width + " height = " + height + " adType = " + aVarB.a + " sdk: " + strA2);
        return true;
    }

    private String a(View view, String str, String str2, com.safedk.android.analytics.brandsafety.a aVar) {
        if (aVar.a.equals(BrandSafetyUtils.AdType.NATIVE)) {
            return this.r.get(str);
        }
        String strA = BrandSafetyUtils.a(view.getClass());
        if (TextUtils.isEmpty(strA)) {
            return TextUtils.isEmpty(str2) ? view.getClass().getName() : str2;
        }
        return strA;
    }

    private com.safedk.android.analytics.brandsafety.a b(View view) {
        for (com.safedk.android.analytics.brandsafety.a aVar : this.f.values()) {
            if (aVar.a(view)) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bitmap bitmap, String str, e eVar, com.safedk.android.analytics.brandsafety.a aVar) {
        if (!TextUtils.isEmpty(str)) {
            String strB = eVar.b();
            if (str.equals(strB)) {
                Logger.d(e, "not GIF");
                aVar.a(eVar, bitmap, eVar.b(), eVar.e());
                eVar.A = false;
                aVar.a(eVar, "checkGifAndReport");
                return;
            }
            if (TextUtils.isEmpty(strB)) {
                eVar.m = str;
                eVar.A = true;
                return;
            } else {
                Logger.d(e, "GIF");
                eVar.a((String) null);
                eVar.A = false;
                return;
            }
        }
        eVar.A = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Bitmap bitmap) {
        if (bitmap == null || !BrandSafetyUtils.a(BrandSafetyUtils.a(bitmap, 500), 500)) {
            return "";
        }
        return BrandSafetyUtils.a(bitmap);
    }

    private void e() {
        Logger.d(e, "Starting timer to scan for banners");
        this.l = new a();
        this.o = this.m.scheduleWithFixedDelay(this.l, 2000L, this.i, TimeUnit.MILLISECONDS);
    }

    private void f() {
        try {
            if (this.l != null) {
                Logger.d(e, "Canceling timer to scan for banners");
                this.l.cancel();
            }
            if (this.o != null) {
                this.o.cancel(true);
            }
        } catch (Throwable th) {
            Logger.e(e, "Failed to stopTimers banner finder", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public boolean a(String str, String str2, boolean z) {
        try {
            if (this.q == null || !this.q.e().equals(str2)) {
                return false;
            }
            if (!this.q.w) {
                this.q.a(str, z);
                if (this.q.f()) {
                    Logger.d(e, "added click to banner: " + this.q);
                    Logger.d(e, "removing last touched banner info");
                    a(this.q, "addClickUrl");
                    g();
                }
            } else {
                Logger.d(e, "add click url: banner click already reported");
            }
        } catch (Throwable th) {
            Logger.d(e, "Failed during addClickUrl: " + th.getMessage());
        }
        return true;
    }

    public void a(e eVar, String str) {
        com.safedk.android.analytics.brandsafety.a aVar = this.f.get(eVar.i.name());
        if (aVar != null) {
            aVar.a(eVar, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.q = null;
    }

    public boolean a(String str) {
        if (this.q != null && this.q.e().equals(str)) {
            Logger.d(e, "marking as clicked: " + this.q);
            this.q.a(true);
            this.q.h();
            return true;
        }
        Logger.d(e, "Detected click but no banner found on screen");
        return false;
    }

    public boolean b(String str) {
        if (this.q == null || !this.q.i() || this.q.w) {
            return false;
        }
        Logger.d(e, "setting internal browser click url: " + this.q);
        this.q.a(str, false);
        if (this.q.f()) {
            a(this.q, "setInternalBrowserClickUrl");
        }
        return true;
    }

    public void a(View view, String str, long j, String str2) {
        try {
            String strA = BrandSafetyUtils.a(view);
            com.safedk.android.analytics.brandsafety.a aVarB = b(view);
            if (aVarB != null) {
                e eVarA = aVarB.a(view, j);
                if (eVarA == null) {
                    Activity foregroundActivity = com.safedk.android.internal.b.getInstance().getForegroundActivity();
                    String strA2 = "";
                    if (foregroundActivity != null) {
                        strA2 = BrandSafetyUtils.a(foregroundActivity.toString(), true);
                    }
                    eVarA = new e("", str, strA, strA2, str2, aVarB.b(), aVarB.b, false);
                    eVarA.a(j);
                    aVarB.a(strA, eVarA, "setOrCreateBannerTouch");
                    Logger.d(e, "didn't find banner to attach with webview address: " + strA + ". created new banner: " + eVarA);
                }
                Logger.d(e, "set last touched webview address: " + strA);
                this.q = eVarA;
                return;
            }
            Logger.d(e, "didn't find banner to attach with timestamp AND can't identify webview type with address: " + strA);
        } catch (Throwable th) {
            Logger.d(e, "Failed during setting touch timestamp: " + th.getMessage());
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.f
    public void a(j.a aVar, String str) {
        try {
            for (com.safedk.android.analytics.brandsafety.a aVar2 : this.f.values()) {
                e eVarD = aVar2.d(str);
                if (eVarD != null) {
                    h.a(a(eVarD, aVar.a(), aVar.b(), aVar.c(), aVar.d(), aVar2));
                    return;
                }
            }
        } catch (Exception e2) {
            Logger.e(e, "Failed while banner upload request", e2);
            new com.safedk.android.analytics.a.c().b(e2);
        }
    }

    private JSONObject a(e eVar, String str, String str2, String str3, String str4, com.safedk.android.analytics.brandsafety.a aVar) {
        String strB = eVar.b();
        Logger.d(e, "Uploading banner " + strB + " to server");
        com.safedk.android.a.a.C0188a c0188aA = new com.safedk.android.a.a("brand.safedk.com", this.j, eVar.c(), strB, str, str2, str3, str4).a();
        if (c0188aA != null) {
            String strA = c0188aA.a();
            Logger.d(e, "Upload image succeeded: " + strA);
            if (strA != null && !strA.isEmpty()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(b.a, strB);
                    jSONObject.put(b.b, eVar.e());
                    String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(eVar.e());
                    if (sdkUUIDByPackage != null) {
                        jSONObject.put(b.c, sdkUUIDByPackage);
                    }
                    jSONObject.put("type", eVar.i);
                    jSONObject.put(b.e, c0188aA.b());
                    jSONObject.put("image_url", strA);
                    jSONObject.put("text", eVar.l());
                    jSONObject.put(b.h, com.safedk.android.a.a);
                } catch (JSONException e2) {
                }
                aVar.e(eVar.b());
                return jSONObject;
            }
        }
        return null;
    }

    @Override // com.safedk.android.internal.a
    public void y() {
        try {
            f();
        } catch (Exception e2) {
            Logger.e(e, "Failed while banner finder transitioned to background", e2);
            new com.safedk.android.analytics.a.c().b(e2);
        }
    }

    @Override // com.safedk.android.internal.a
    public void z() {
        try {
            e();
        } catch (Exception e2) {
            Logger.e(e, "Failed while banner finder transitioned to foreground", e2);
            new com.safedk.android.analytics.a.c().b(e2);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.f
    public void c(String str) {
        Iterator<com.safedk.android.analytics.brandsafety.a> it = this.f.values().iterator();
        while (it.hasNext() && !it.next().e(str)) {
        }
    }

    public void a(String str, String str2) {
        if (!this.r.containsKey(str)) {
            Logger.d(e, String.format("added native view address: %s from sdk: %s", str, str2));
            this.r.put(str, str2);
        }
    }

    public Map<String, Set<String>> a() {
        com.safedk.android.analytics.brandsafety.a aVar = this.f.get(BrandSafetyUtils.AdType.BANNER.name());
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public Map<String, Set<String>> b() {
        com.safedk.android.analytics.brandsafety.a aVar = this.f.get(BrandSafetyUtils.AdType.MEDIUMRECTANGLE.name());
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public Map<String, Set<String>> c() {
        HashMap map = new HashMap();
        for (com.safedk.android.analytics.brandsafety.a aVar : this.f.values()) {
            if (aVar.b().equals(BrandSafetyUtils.AdType.NATIVE)) {
                Map<String, Set<String>> mapD = aVar.d();
                for (String str : mapD.keySet()) {
                    Set hashSet = (Set) map.get(str);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    Set set = hashSet;
                    set.addAll(mapD.get(str));
                    map.put(str, set);
                }
            }
        }
        return map;
    }

    public e d() {
        return this.q;
    }

    public String a(View view) {
        return this.r.get(BrandSafetyUtils.a(view));
    }

    private class a extends TimerTask {
        private a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            d.this.a(com.safedk.android.internal.b.getInstance().getForegroundActivity());
        }
    }
}
