package com.safedk.android.analytics.brandsafety;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class InterstitialFinder implements f, com.safedk.android.internal.a {
    public static final int a = 25;
    public static final int b = 5;
    public static final int c = 540;
    static final String d = "safedk://click";
    private static final String e = "InterstitialFinder";
    private static final Object f = new Object();
    private static final long g = 500;
    private static final long h = 1000;
    private static final int i = 120;
    private static final int j = 900;
    private static final int k = 2;
    private int A;
    private String B;
    private b E;
    private Timer l;
    private TimerTask m;
    private b n;
    private b t;
    private int w;
    private int x;
    private int y;
    private int z;
    private Map<String, b> o = new HashMap();
    private String p = null;
    private Set<String> q = new HashSet();
    private Activity r = null;
    private String s = null;
    private int u = 0;
    private long v = 0;
    private long C = 0;
    private long D = 0;
    private long F = 0;
    private com.safedk.android.analytics.brandsafety.creatives.b.c G = null;
    private String H = null;
    private Set<String> I = new HashSet();
    private ScreenShotOrientation J = ScreenShotOrientation.NOT_INITIALIZED;
    private boolean K = false;
    private Set<String> L = new HashSet(Arrays.asList(com.safedk.android.analytics.brandsafety.creatives.b.c.h, com.safedk.android.analytics.brandsafety.creatives.b.c.f));

    public enum ScreenShotOrientation {
        NOT_INITIALIZED,
        PORTRAIT,
        LANDSCAPE
    }

    static /* synthetic */ int f(InterstitialFinder interstitialFinder) {
        int i2 = interstitialFinder.u + 1;
        interstitialFinder.u = i2;
        return i2;
    }

    public InterstitialFinder(int uploadTimeout, int validFileSize, int stopSamplingFileSize, int dimensionMaxSize, int maxImagesToStore) {
        this.w = uploadTimeout;
        this.x = validFileSize;
        this.y = stopSamplingFileSize;
        this.z = dimensionMaxSize;
        this.A = maxImagesToStore;
        j();
        com.safedk.android.internal.b.getInstance().registerBackgroundForegroundListener(this);
    }

    private void j() {
        List<BrandSafetyUtils.b> listA = BrandSafetyUtils.a(BrandSafetyUtils.AdType.INTERSTITIAL);
        int size = listA.size() > this.A ? this.A : listA.size();
        for (int i2 = 0; i2 < size; i2++) {
            BrandSafetyUtils.b bVar = listA.get(i2);
            this.o.put(bVar.a(), new b(bVar.a(), bVar.b(), bVar.c(), bVar.d()));
        }
    }

    public String a() {
        return this.B;
    }

    public long b() {
        return this.C;
    }

    public b c() {
        return this.t;
    }

    public b d() {
        return this.E;
    }

    public long e() {
        return this.D > this.C ? this.D : this.C;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0254  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(Activity activity) {
        Set<String> set;
        com.safedk.android.analytics.brandsafety.creatives.b.c cVarA;
        String str = null;
        synchronized (this) {
            this.r = activity;
            this.s = activity.toString();
            String strA = BrandSafetyUtils.a(this.s, true);
            String strA2 = BrandSafetyUtils.a(this.s, false);
            String strB = BrandSafetyUtils.b(this.r.getClass());
            d dVarO = SafeDK.getInstance().o();
            if (dVarO != null && dVarO.d() != null) {
                Logger.d(e, "not starting interstitial activity, banner touch is relevant");
            } else if (this.t != null && strA.equals(this.t.o())) {
                if (!TextUtils.isEmpty(this.t.b()) && b(this.t.p(), this.t.d())) {
                    Logger.d(e, "Not starting timer on activity " + activity.toString() + " -- impression already logged");
                } else {
                    Logger.d(e, "Starting counter from previous value " + this.t.q());
                    this.t.n();
                    this.u = this.t.q();
                    Logger.d(e, "Starting timer to sample interstitial on activity " + activity.toString());
                    this.B = activity.getClass().getName();
                    this.C = SystemClock.elapsedRealtime();
                    this.l = new Timer();
                    this.m = new a();
                    this.l.scheduleAtFixedRate(this.m, g, 1000L);
                }
            } else {
                if (this.t == null) {
                    set = null;
                } else if (!this.t.D.equals(strA2)) {
                    Set<String> set2 = this.t.B;
                    if (set2.contains(strA)) {
                        Logger.d(e, "Ignoring restart of suspected mediation " + this.s);
                    } else {
                        set2.add(this.t.o());
                        set = set2;
                    }
                }
                String[] strArr = {strA2, strA};
                if (this.t != null) {
                    if (this.t.v) {
                        cVarA = null;
                    } else {
                        Logger.d(e, "current interstitial activity != null : " + this.t);
                        cVarA = this.t.j();
                        if (cVarA == null || this.L.contains(cVarA.m())) {
                            cVarA = null;
                        } else {
                            Logger.d(e, "setting current interstitial activity's creative info: " + cVarA);
                            if (set != null) {
                                str = com.safedk.android.analytics.brandsafety.creatives.b.c.j;
                            }
                        }
                    }
                } else if (this.G != null && this.G.j().equals(strB) && !this.L.contains(this.G.m())) {
                    Logger.d(e, "creative info is the pending creative info: " + this.G);
                    cVarA = this.G;
                    if (this.H != null) {
                        str = this.H;
                    } else {
                        str = com.safedk.android.analytics.brandsafety.creatives.b.c.g;
                    }
                } else {
                    try {
                        if (!CreativeInfoManager.a(strB) || this.r == null) {
                            cVarA = null;
                        } else {
                            b(this.r.getWindow().getDecorView().findViewById(R.id.content));
                            cVarA = CreativeInfoManager.a(strB, this.I);
                            str = com.safedk.android.analytics.brandsafety.creatives.b.c.f;
                        }
                    } catch (Throwable th) {
                        cVarA = null;
                    }
                }
                this.t = new b(strArr, strB);
                b(cVarA, str);
                Logger.d(e, "created new currentActivityInterstitial info. activityAddress: " + strA + " sdk: " + strB + " creative info: " + cVarA);
                this.n = null;
                if (set != null) {
                    this.t.B = set;
                }
                Logger.d(e, "Starting timer to sample interstitial on activity " + activity.toString());
                this.B = activity.getClass().getName();
                this.C = SystemClock.elapsedRealtime();
                this.l = new Timer();
                this.m = new a();
                this.l.scheduleAtFixedRate(this.m, g, 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void k() {
        try {
            if (this.l != null) {
                Logger.d(e, "Canceling timer for interstitials");
                this.l.cancel();
                this.m.cancel();
            }
        } catch (Throwable th) {
            Logger.e(e, "Failed to stopTimers interstitial finder", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
        if (this.t != null && this.t.q() == 0) {
            this.t.s = this.u;
        }
        this.u = 0;
        this.v = 0L;
        Logger.d(e, "Stop holding reference to activity " + this.r);
        this.r = null;
    }

    public synchronized void b(Activity activity) {
        try {
            if (activity.toString().equals(this.s)) {
                Logger.d(e, "Stopping interstitial finder for activity " + this.s);
                k();
                this.D = SystemClock.elapsedRealtime();
                if (this.t != null && this.t.a() > 0 && System.currentTimeMillis() - this.t.a() < 900) {
                    Logger.d(e, "Activity " + activity + " opened only for a short period - not a real impression");
                    this.t.e(false);
                }
            }
            this.s = null;
            this.I.clear();
            this.K = false;
            this.J = ScreenShotOrientation.NOT_INITIALIZED;
            Logger.d(e, "reset interstitial orientation: " + this.J + ", is changed: " + this.K);
        } catch (Throwable th) {
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public synchronized void a(String str) {
        try {
            if (this.t != null && this.t.o() != null && this.t.o().equals(BrandSafetyUtils.a(str, true))) {
                Logger.d(e, "tmpInterstitialToReport = " + this.n);
                if (this.n != null) {
                    if (this.o.size() < this.A) {
                        Logger.d(e, "waiting to report file " + this.n.n);
                        this.o.put(this.n.m, this.n);
                    } else if (!this.o.containsKey(this.n.m)) {
                        BrandSafetyUtils.c(this.n.n);
                    }
                    Logger.d(e, "currentActivityInterstitial.hashValue = " + this.t.m);
                    if (this.t.m == null) {
                        Logger.d(e, "assigning last captured hash to interstitial: " + this.n.m);
                        this.t.m = this.n.m;
                    }
                    this.n = null;
                }
                if (this.t.m != null && !this.t.x) {
                    a(this.t, "onActivityDestroyed");
                }
                this.t = null;
                this.G = null;
                this.H = null;
            }
        } catch (Throwable th) {
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public synchronized boolean f() {
        return this.t != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(b bVar, String str) {
        if (!bVar.F) {
            Logger.d(e, "info is not interstitial, don't report info");
        } else {
            boolean z = !bVar.v;
            boolean z2 = !bVar.w && bVar.f();
            StatsCollector.b().b(new BrandSafetyEvent(bVar.e(), bVar.b(), BrandSafetyUtils.AdType.INTERSTITIAL.name(), bVar.q(), z2, bVar.g(), bVar.j(), bVar.i(), bVar.d(), bVar.p(), bVar.a(), false, false, z, bVar.D, bVar.k(), "", 0, 0, 0, 0, 0, "", bVar.r()));
            if (z) {
                bVar.b(true);
            }
            if (z2) {
                bVar.c(true);
            }
        }
    }

    synchronized void g() {
        b((String) null);
    }

    synchronized void b(final String str) {
        try {
            if (this.r != null) {
                final String strB = BrandSafetyUtils.b(this.r.getClass());
                this.r.runOnUiThread(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            synchronized (InterstitialFinder.this) {
                                try {
                                    if (InterstitialFinder.this.r != null) {
                                        Logger.d(InterstitialFinder.e, "Run on UI thread in " + InterstitialFinder.this.s);
                                        InterstitialFinder.this.a((ViewGroup) InterstitialFinder.this.r.getWindow().getDecorView().findViewById(R.id.content), strB, str);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } catch (NullPointerException e2) {
                        } catch (Throwable th2) {
                            Logger.e(InterstitialFinder.e, "Failed while taking screenshot", th2);
                            new com.safedk.android.analytics.a.c().b(th2);
                        }
                    }
                });
            }
        } catch (NullPointerException e2) {
        } catch (Throwable th) {
            Logger.e(e, "Failed to get screenshot", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public synchronized void a(com.safedk.android.analytics.brandsafety.creatives.b.c cVar, String str) {
        if (this.t != null && cVar != null) {
            b(cVar, str);
        } else {
            Logger.d(e, "setting pending creative info: " + cVar.toString());
            this.G = cVar;
            this.H = str;
        }
    }

    private void b(com.safedk.android.analytics.brandsafety.creatives.b.c cVar, String str) {
        if (this.t != null && cVar != null) {
            cVar.e(str);
            this.t.a(cVar);
            this.t.m();
            a(this.t, "setCreativeInfo");
        }
    }

    synchronized boolean a(String str, String str2, boolean z) {
        boolean z2;
        if (this.t != null) {
            if (this.t.e().equals(str2)) {
                this.t.a(str, z);
                if (z && !this.t.w) {
                    a(this.t, "setCurrentInterstitialClickURL");
                }
            }
            z2 = true;
        } else {
            z2 = false;
        }
        return z2;
    }

    synchronized boolean a(Activity activity, String str) {
        boolean z = true;
        synchronized (this) {
            if (this.t == null || activity == null) {
                z = false;
            } else if (this.t.e().equals(str)) {
                Logger.d(e, "ad clicked and redirected to another activity");
                this.t.a(true);
            }
        }
        return z;
    }

    synchronized void d(String str) {
        if (this.t != null && this.t.f() && (this.t.g() == null || this.t.g().isEmpty())) {
            Logger.d(e, "detected URL for click in previous activity (not yet destroyed)");
            this.t.a(str, false);
            this.t.h();
            a(this.t, "setPreviousActivityClickUrl");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(View view, String str, String str2) {
        try {
            if (this.t != null) {
                Logger.d(e, "InterstitialFinder: Taking screenshot");
                if (str.contains("com.appsaholic") && this.t.e().equals(str)) {
                    Logger.d(e, "Appsaholic interstitial: check for inner SDK.");
                    String strA = a((ViewGroup) view);
                    if (strA != null && !strA.isEmpty()) {
                        Logger.d(e, "Identified inner SDK: " + strA);
                        this.t.c(strA);
                    }
                }
                String strE = this.t.e();
                Bitmap bitmapA = BrandSafetyUtils.a(view, this.z);
                if (bitmapA != null) {
                    int iA = BrandSafetyUtils.a(bitmapA, 1000);
                    if (BrandSafetyUtils.a(iA, 1000)) {
                        String strA2 = BrandSafetyUtils.a(bitmapA);
                        if (strA2.equals(this.p)) {
                            Logger.d(e, "Found Interstitial!!");
                            if (!this.K) {
                                ScreenShotOrientation screenShotOrientationA = a(bitmapA);
                                if (!screenShotOrientationA.equals(this.J)) {
                                    this.K = true;
                                    this.J = screenShotOrientationA;
                                    Logger.d(e, "interstitial orientation: " + this.J + ", is changed: " + this.K);
                                }
                            }
                            String strA3 = BrandSafetyUtils.a(bitmapA, BrandSafetyUtils.AdType.INTERSTITIAL, strA2, strE);
                            int iB = BrandSafetyUtils.b(strA3);
                            if (iB < this.x) {
                                Logger.d(e, "File size too small " + iB + "KB");
                                BrandSafetyUtils.c(strA3);
                            } else {
                                if (!this.q.contains(strA2)) {
                                    boolean z = false;
                                    if (this.o.size() < this.A) {
                                        if (this.n == null) {
                                            z = true;
                                        } else if (!this.n.m.equals(strA2)) {
                                            BrandSafetyUtils.c(this.n.n);
                                            z = true;
                                        }
                                        if (z) {
                                            Logger.d(e, "keeping file of interstitial " + strA2);
                                            Logger.d(e, "keeping interstitial orientation: " + this.J + ", is changed: " + this.K);
                                            this.n = new b(strA2, strE, strA3, iB, iA, this.u, this.K, this.J, this.t.l());
                                            BrandSafetyUtils.a(this.t.l(), BrandSafetyUtils.AdType.INTERSTITIAL, strA2, strE);
                                        }
                                    } else if (!this.o.containsKey(strA2)) {
                                        Logger.d(e, "No open slot for interstitial " + strA2 + "; next hashes to be reported to server are " + this.o.keySet());
                                        BrandSafetyUtils.c(strA3);
                                    } else {
                                        Logger.d(e, "hash " + strA2 + " is already scheduled for upload");
                                    }
                                    Logger.d(e, "file size = " + iB + "KB");
                                } else {
                                    Logger.d(e, "Not saving file for interstitial " + strA2);
                                    BrandSafetyUtils.c(strA3);
                                    if (this.q.contains(strA2)) {
                                        Logger.d(e, "Interstitial " + strA2 + " was already reported");
                                    } else {
                                        Logger.d(e, "Waiting to report stored interstitial " + this.n.b());
                                    }
                                    if (this.n != null) {
                                        if (this.o.get(this.n.b()) == null) {
                                            BrandSafetyUtils.c(this.n.n);
                                            this.n = null;
                                        } else {
                                            Logger.d(e, "not deleting not best image " + this.n.n);
                                        }
                                    }
                                }
                                if (this.t != null && (this.t.m == null || !this.t.m.equals(strA2))) {
                                    Logger.d(e, "setData orientation: " + this.J + ", is changed: " + this.K);
                                    this.t.a(strA2, null, iB, iA, this.u, this.K, this.J);
                                    this.E = this.t;
                                }
                                if (b(iA, iB)) {
                                    if (!TextUtils.isEmpty(strA2)) {
                                        a(this.t, "takeScreenshot");
                                        this.t.d(true);
                                    }
                                    this.p = null;
                                    k();
                                }
                            }
                        } else {
                            this.J = a(bitmapA);
                            Logger.d(e, "interstitial orientation: " + this.J);
                            this.p = strA2;
                        }
                    } else {
                        Logger.d(e, "Screenshot is mostly uniformed, try again...");
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e(e, "InterstitialFinder: Error while taking screenshot", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public static ScreenShotOrientation h() {
        DisplayMetrics displayMetrics = SafeDK.getInstance().g().getResources().getDisplayMetrics();
        return displayMetrics.heightPixels > displayMetrics.widthPixels ? ScreenShotOrientation.PORTRAIT : ScreenShotOrientation.LANDSCAPE;
    }

    private static ScreenShotOrientation a(Bitmap bitmap) {
        if (bitmap == null) {
            return ScreenShotOrientation.NOT_INITIALIZED;
        }
        return bitmap.getHeight() > bitmap.getWidth() ? ScreenShotOrientation.PORTRAIT : ScreenShotOrientation.LANDSCAPE;
    }

    private String a(View view) {
        return BrandSafetyUtils.b(view.getClass());
    }

    protected String a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 >= viewGroup.getChildCount()) {
                return null;
            }
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof WebView) {
                int width = childAt.getWidth();
                int height = childAt.getHeight();
                Logger.d(e, "View = " + childAt + ": width = " + width + " height = " + height);
                if (childAt.getVisibility() == 0 && a(width, height)) {
                    String strA = a(childAt);
                    Logger.d(e, "Found full screen webview of SDK = " + strA);
                    return strA;
                }
            } else if (childAt instanceof ViewGroup) {
                return a((ViewGroup) childAt);
            }
            i2 = i3 + 1;
        }
    }

    private void b(View view) {
        if (view != null) {
            if (view instanceof TextView) {
                CharSequence text = ((TextView) view).getText();
                Logger.d(e, "extract text for exact ad match=" + ((Object) text));
                this.I.add(text.toString());
            }
            if (view instanceof ViewGroup) {
                int i2 = 0;
                while (true) {
                    int i3 = i2;
                    if (i3 < ((ViewGroup) view).getChildCount()) {
                        b(((ViewGroup) view).getChildAt(i3));
                        i2 = i3 + 1;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private boolean a(int i2, int i3) {
        return i2 == BrandSafetyUtils.a() && i3 == BrandSafetyUtils.b();
    }

    public synchronized Map<String, Set<String>> i() {
        HashMap map;
        map = new HashMap();
        for (b bVar : this.o.values()) {
            Set hashSet = (Set) map.get(bVar.e());
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            hashSet.add(bVar.b());
            map.put(bVar.e(), hashSet);
        }
        return map;
    }

    private boolean b(int i2, int i3) {
        return BrandSafetyUtils.a(i2) && i3 > this.y;
    }

    private String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            char[] cArr = new char[65536];
            while (true) {
                int i2 = inputStreamReader.read(cArr);
                if (i2 == -1) {
                    break;
                }
                sb.append(cArr, 0, i2);
            }
        } catch (ArrayIndexOutOfBoundsException e2) {
            Logger.e(e, "Failed to read configuration from input stream", e2);
        }
        return sb.toString();
    }

    private JSONObject a(String str, String str2, String str3, String str4, String str5) {
        if (this.o != null) {
            Logger.d(e, "Uploading interstitial " + str + " to server");
            b bVar = this.o.get(str);
            com.safedk.android.a.a.C0188a c0188aA = new com.safedk.android.a.a("brand.safedk.com", this.w, bVar.c(), str, str2, str3, str4, str5).a();
            if (c0188aA != null) {
                String strA = c0188aA.a();
                Logger.d(e, "Upload interstitial image succeeded: " + strA);
                if (strA != null && !strA.isEmpty() && this.o != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(com.safedk.android.analytics.brandsafety.b.a, str);
                        jSONObject.put(com.safedk.android.analytics.brandsafety.b.b, bVar.e());
                        String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(bVar.e());
                        if (sdkUUIDByPackage != null) {
                            jSONObject.put(com.safedk.android.analytics.brandsafety.b.c, sdkUUIDByPackage);
                        }
                        jSONObject.put("type", BrandSafetyUtils.AdType.INTERSTITIAL);
                        jSONObject.put(com.safedk.android.analytics.brandsafety.b.e, c0188aA.b());
                        jSONObject.put("image_url", strA);
                        jSONObject.put("text", bVar.l());
                        jSONObject.put(com.safedk.android.analytics.brandsafety.b.h, com.safedk.android.a.a);
                    } catch (JSONException e2) {
                    }
                    e(str);
                    return jSONObject;
                }
            }
        }
        return null;
    }

    private synchronized void e(String str) {
        if (this.o != null && this.o.containsKey(str)) {
            Logger.d(e, "Cleaning stored interstitials: " + str);
            this.q.add(str);
            BrandSafetyUtils.c(this.o.get(str).c());
            this.o.remove(str);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.f
    public void a(j.a aVar, String str) {
        if (this.o.containsKey(str)) {
            h.a(a(str, aVar.a(), aVar.b(), aVar.c(), aVar.d()));
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.f
    public void c(String str) {
        e(str);
    }

    @Override // com.safedk.android.internal.a
    public void y() {
        if (this.t != null && this.t.F && !this.t.v) {
            a(this.t, "onBackground");
        }
    }

    @Override // com.safedk.android.internal.a
    public void z() {
    }

    private class a extends TimerTask {
        private a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (InterstitialFinder.this.u == 2 && InterstitialFinder.this.t != null && !InterstitialFinder.this.t.v) {
                InterstitialFinder.this.a(InterstitialFinder.this.t, "timer task run");
            }
            if (InterstitialFinder.this.v == 0 || jCurrentTimeMillis - InterstitialFinder.this.v >= 900.0d) {
                InterstitialFinder.this.v = jCurrentTimeMillis;
                InterstitialFinder.this.g();
                if (InterstitialFinder.f(InterstitialFinder.this) == InterstitialFinder.i) {
                    InterstitialFinder.this.k();
                }
            }
        }
    }

    public class b extends com.safedk.android.analytics.brandsafety.b {
        ScreenShotOrientation A;
        Set<String> B;
        String C;
        String D;
        boolean E;
        boolean F;
        int y;
        boolean z;

        public b(String[] strArr, String str) {
            super(null, str, BrandSafetyUtils.AdType.INTERSTITIAL);
            this.y = 0;
            this.z = false;
            this.A = ScreenShotOrientation.NOT_INITIALIZED;
            this.C = null;
            this.D = null;
            this.E = true;
            this.F = true;
            this.D = strArr[0];
            this.C = strArr[1];
            this.B = new HashSet();
        }

        public b(String str, String str2, String str3, String str4) {
            super(str, str2, str3, BrandSafetyUtils.AdType.INTERSTITIAL);
            this.y = 0;
            this.z = false;
            this.A = ScreenShotOrientation.NOT_INITIALIZED;
            this.C = null;
            this.D = null;
            this.E = true;
            this.F = true;
            this.j = str4;
        }

        public b(String str, String str2, String str3, int i, int i2, int i3, boolean z, ScreenShotOrientation screenShotOrientation, String str4) {
            super(str, str2, str3, BrandSafetyUtils.AdType.INTERSTITIAL);
            this.y = 0;
            this.z = false;
            this.A = ScreenShotOrientation.NOT_INITIALIZED;
            this.C = null;
            this.D = null;
            this.E = true;
            this.F = true;
            this.p = str2;
            this.j = str4;
            a(str, str3, i, i2, i3, z, screenShotOrientation);
        }

        public void a(String str, String str2, int i, int i2, int i3, boolean z, ScreenShotOrientation screenShotOrientation) {
            this.m = str;
            this.n = str2;
            this.o = i;
            this.y = i2;
            this.s = i3;
            this.z = z;
            this.A = screenShotOrientation;
        }

        public void n() {
            this.E = true;
        }

        public String o() {
            return this.C;
        }

        public int p() {
            return this.y;
        }

        public int q() {
            return this.s;
        }

        public void e(boolean z) {
            this.F = z;
        }

        public void c(String str) {
            this.p = str;
        }

        public boolean r() {
            return this.z;
        }
    }
}
