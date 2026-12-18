package com.tapjoy.internal;

import android.content.Context;
import android.content.Intent;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes.dex */
public final class gb {
    private static final gb q = null;
    private static gb r;
    private static Handler w;
    private static File x;
    public gk b;
    public Context e;
    public ge f;
    public ga g;
    public go h;
    public fz i;
    public String j;
    public boolean k;
    public String l;
    public String m;
    public String o;
    private String u;
    private String v;
    public boolean c = false;
    private boolean s = false;
    public String d = null;
    private boolean t = false;
    public boolean n = false;
    public gc p = gc.a((fq) null);
    public final gj a = new gj(this);

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gb;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gb;-><clinit>()V");
            safedk_gb_clinit_397e93915b8a4debf65827215d7842df();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gb;-><clinit>()V");
        }
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    static void safedk_gb_clinit_397e93915b8a4debf65827215d7842df() {
        gb gbVar = new gb();
        q = gbVar;
        r = gbVar;
    }

    public static gb a() {
        return r;
    }

    private gb() {
    }

    final synchronized void b(Context context) {
        if (this.e == null) {
            Context applicationContext = context.getApplicationContext();
            this.e = applicationContext;
            fd.a().a(applicationContext);
            this.f = ge.a(applicationContext);
            File file = new File(c(applicationContext), "events2");
            if (this.i == null) {
                this.i = new fz(file);
            }
            this.g = new ga(this.f, this.i);
            this.h = new go(this.g);
            this.b = new gk(applicationContext);
            fh.a(new fj(new File(c(applicationContext), "usages"), this.g));
            gv gvVar = gv.a;
            gvVar.b = applicationContext.getApplicationContext();
            gvVar.c = applicationContext.getSharedPreferences("tapjoyCacheDataMMF2E", 0);
            gvVar.d = applicationContext.getSharedPreferences("tapjoyCacheDataMMF2U", 0);
            gvVar.a();
        }
    }

    public final ee a(boolean z) {
        if (z) {
            this.f.a();
        }
        return this.f.b();
    }

    public final synchronized void b() {
        if (this.k) {
            gd.b(this.e).e(this.d);
            a((String) null);
        }
    }

    public final synchronized void a(final String str) {
        if (this.k) {
            if (str == null && this.o != null) {
                str = this.o;
            }
            this.o = null;
            if (str != null) {
                ee eeVarB = this.f.b();
                fy.a("GCM registration id of device {} updated for sender {}: {}", eeVarB.d.h, this.d, str);
                new hn(eeVarB, str).a(new ck() { // from class: com.tapjoy.internal.gb.1
                    @Override // com.tapjoy.internal.ck
                    public final void a(cf cfVar) {
                    }

                    @Override // com.tapjoy.internal.ck
                    public final /* synthetic */ void a(cf cfVar, Object obj) {
                        gd gdVarB = gd.b(gb.this.e);
                        String str2 = str;
                        long jCurrentTimeMillis = 0 != 0 ? System.currentTimeMillis() + 0 : 0L;
                        if (!str2.equals(gdVarB.b.b(gdVarB.a))) {
                            new Object[1][0] = str2;
                            return;
                        }
                        gdVarB.b.b(gdVarB.a, true);
                        if (jCurrentTimeMillis != 0) {
                            new Object[1][0] = new Timestamp(jCurrentTimeMillis);
                        }
                        gdVarB.b.a(gdVarB.a, jCurrentTimeMillis);
                    }
                }, cf.a);
            }
        } else if (str != null) {
            this.o = str;
        }
    }

    public static void a(GLSurfaceView gLSurfaceView) {
        if (fy.a(gLSurfaceView, "setGLSurfaceView: The given GLSurfaceView was null")) {
            ft.a(gLSurfaceView);
        }
    }

    public final Set c() {
        return !c("getUserTags") ? new HashSet() : this.f.e();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:23:0x004a, B:25:0x0050, B:26:0x007a, B:31:0x007f), top: B:33:0x004a }] */
    public final void a(Set set) {
        if (c("setUserTags")) {
            if (set != null && !set.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (str != null) {
                        String strTrim = str.trim();
                        if (!strTrim.isEmpty() && strTrim.length() <= 200) {
                            hashSet.add(strTrim);
                            if (hashSet.size() >= 200) {
                                break;
                            }
                        }
                    }
                }
                set = hashSet;
            }
            ge geVar = this.f;
            synchronized (geVar) {
                if (set == null) {
                    geVar.c.z.c();
                    geVar.b.A.clear();
                } else if (!set.isEmpty()) {
                    geVar.c.z.a(Base64.encodeToString(ej.c.b(new ej(new ArrayList(set))), 2));
                    geVar.b.A.clear();
                    geVar.b.A.addAll(set);
                } else {
                    geVar.c.z.c();
                    geVar.b.A.clear();
                }
                throw th;
            }
        }
    }

    public final synchronized void a(Context context, String str, String str2, String str3, String str4, String str5) {
        boolean z;
        boolean z2;
        synchronized (this) {
            if (!this.k) {
                b(context);
                if (fy.a(this.e != null, "The given context was null")) {
                    if (str4 != null && str4.length() == 24 && str4.matches("[0-9a-f]{24}")) {
                        z = true;
                    } else {
                        fy.b("Invalid App ID: {}", str4);
                        z = false;
                    }
                    if (z) {
                        if (str5 != null && str5.length() == 20 && str5.matches("[0-9A-Za-z\\-_]{20}")) {
                            z2 = true;
                        } else {
                            fy.b("Invalid App Key: {}", str5);
                            z2 = false;
                        }
                        if (z2) {
                            this.l = str;
                            this.m = str2;
                            this.u = str4;
                            this.v = str5;
                            try {
                                cj cjVar = new cj("TapjoySDK" + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2 + " (" + Build.MODEL + "; Android " + Build.VERSION.RELEASE + "; " + Locale.getDefault() + ")", new URL(str3));
                                cf.b = cjVar;
                                cf.a = Executors.newCachedThreadPool();
                                fz fzVar = this.i;
                                fzVar.b = cjVar;
                                fzVar.a();
                                new Object[1][0] = str3;
                                this.k = true;
                                gf gfVar = new gf(d(this.e));
                                if (!(gfVar.b() != null) && gfVar.a()) {
                                    ga gaVar = this.g;
                                    gaVar.a(gaVar.a(eb.APP, "install"));
                                }
                                ge geVar = this.f;
                                if (!ct.c(str4) && !str4.equals(geVar.c.D.a())) {
                                    geVar.c.D.a(str4);
                                    geVar.c.a(false);
                                }
                                b();
                            } catch (MalformedURLException e) {
                                throw new IllegalArgumentException(e);
                            }
                        }
                    }
                }
            }
        }
    }

    public final boolean b(String str) {
        if ((this.k || this.j != null) && this.e != null) {
            return true;
        }
        if (fy.a) {
            fy.b(str + ": Should be called after initializing the SDK");
        }
        return false;
    }

    public final boolean c(String str) {
        if (this.e != null) {
            return true;
        }
        if (fy.a) {
            fy.b(str + ": Should be called after initializing the SDK");
        }
        return false;
    }

    public final boolean d() {
        return this.h != null && this.h.b.get();
    }

    public final boolean e() {
        boolean z;
        go goVar = this.h;
        if (goVar.c != null) {
            goVar.c.cancel(false);
            goVar.c = null;
        }
        if (goVar.b.compareAndSet(false, true)) {
            fy.a("New session started");
            ga gaVar = goVar.a;
            ef efVarD = gaVar.a.d();
            ge geVar = gaVar.a;
            synchronized (geVar) {
                int iB = geVar.c.h.b() + 1;
                geVar.c.h.a(iB);
                geVar.b.h = Integer.valueOf(iB);
            }
            dy.a aVarA = gaVar.a(eb.APP, "bootup");
            gaVar.c = SystemClock.elapsedRealtime();
            if (efVarD != null) {
                aVarA.s = efVarD;
            }
            gaVar.a(aVarA);
            ev.c.notifyObservers();
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        gj gjVar = this.a;
        synchronized (gjVar) {
            gjVar.b = null;
        }
        gv.a.a();
        return true;
    }

    final void a(Map map) {
        ga gaVar = this.g;
        dy.a aVarA = gaVar.a(eb.CAMPAIGN, "impression");
        if (map != null) {
            aVarA.r = bm.a((Object) map);
        }
        gaVar.a(aVarA);
    }

    final void a(Map map, long j) {
        ga gaVar = this.g;
        dy.a aVarA = gaVar.a(eb.CAMPAIGN, "view");
        aVarA.i = Long.valueOf(j);
        if (map != null) {
            aVarA.r = bm.a((Object) map);
        }
        gaVar.a(aVarA);
    }

    final void a(Map map, String str) {
        ga gaVar = this.g;
        dy.a aVarA = gaVar.a(eb.CAMPAIGN, "click");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(TtmlNode.TAG_REGION, str);
        aVarA.r = bm.a((Object) linkedHashMap);
        gaVar.a(aVarA);
    }

    public static synchronized void a(Runnable runnable) {
        if (w == null) {
            w = new Handler(Looper.getMainLooper());
        }
        w.post(runnable);
    }

    public static synchronized File c(Context context) {
        if (x == null) {
            x = context.getDir("fiverocks", 0);
        }
        return x;
    }

    static File d(Context context) {
        return new File(c(context), "install");
    }

    public static String a(Context context, Intent intent) {
        String strA = f.a(intent);
        if (strA != null) {
            gb gbVar = r;
            gbVar.b(context);
            if (ct.c(gbVar.f.c()) || safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(intent, "fiverocks:force", false)) {
                ge geVar = gbVar.f;
                synchronized (geVar) {
                    geVar.c.d.a(strA);
                    geVar.b.d = strA;
                }
                if (strA.length() > 0) {
                    ga gaVar = gbVar.g;
                    gaVar.a(gaVar.a(eb.APP, TapjoyConstants.TJC_REFERRER));
                }
            }
        }
        return strA;
    }

    public static gb a(Context context) {
        gb gbVar = r;
        gbVar.b(context);
        return gbVar;
    }
}
