package com.inmobi.ads;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.inmobi.rendering.InMobiAdActivity;
import com.inmobi.rendering.RenderView;
import com.integralads.avid.library.inmobi.session.AbstractAvidAdSession;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import com.tonyodev.fetch.FetchConst;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeAdContainer.java */
/* JADX INFO: loaded from: classes.dex */
public class ad implements Application.ActivityLifecycleCallbacks, AdContainer {
    private static final String y = null;

    @NonNull
    private List<ag> A;
    private aq B;
    private int C;
    private m D;
    private ad E;
    private ag F;
    private String G;
    private ad H;
    private RenderView.a I;
    private final AdContainer.a J;
    private ExecutorService K;
    private Runnable L;
    protected ak a;

    @NonNull
    public AdContainer.RenderingProperties b;

    @NonNull
    com.inmobi.ads.b c;

    @NonNull
    final String d;

    @NonNull
    final String e;

    @Nullable
    protected Set<bm> f;
    protected bw g;
    protected boolean h;
    public boolean i;
    protected boolean j;

    @NonNull
    ad k;

    @Nullable
    protected c l;

    @NonNull
    protected WeakReference<Context> m;

    @Nullable
    WeakReference<Activity> n;
    boolean o;
    int p;
    boolean q;
    boolean r;
    Intent s;
    RenderView t;
    RenderView u;
    int v;

    @Nullable
    public List<RenderView> w;
    ae.a x;

    @NonNull
    private Set<Integer> z;

    /* JADX INFO: compiled from: NativeAdContainer.java */
    /* JADX INFO: loaded from: classes3.dex */
    public interface c {
        void a();

        void a(String str, String str2, Map<String, Object> map);

        void a(Map<String, String> map);

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();

        void h();

        void i();
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ad;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ad;-><clinit>()V");
            safedk_ad_clinit_99f83103c56253f56287e482c934dc1a();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ad;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    ad(@NonNull Context context, @NonNull AdContainer.RenderingProperties renderingProperties, @NonNull ak akVar, @NonNull String str, @NonNull String str2, @Nullable Set<bm> set, @NonNull com.inmobi.ads.b bVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ad;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Lcom/inmobi/ads/ak;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/inmobi/ads/b;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, renderingProperties, akVar, str, str2, set, bVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/ad;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Lcom/inmobi/ads/ak;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/inmobi/ads/b;)V");
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ad;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ad;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_ad_onActivityCreated_5d78c25ebde97b48c075f09e04b3294b(activity, bundle);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ad;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ad;->onActivityDestroyed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ad;->onActivityDestroyed(Landroid/app/Activity;)V");
            safedk_ad_onActivityDestroyed_4806d37d715826d162efe501b9439df0(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ad;->onActivityDestroyed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ad;->onActivityPaused(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ad;->onActivityPaused(Landroid/app/Activity;)V");
            safedk_ad_onActivityPaused_6cbd7bd9004cb23f356b735494c24a1c(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ad;->onActivityPaused(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ad;->onActivityResumed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ad;->onActivityResumed(Landroid/app/Activity;)V");
            safedk_ad_onActivityResumed_fda764ed85d9a50cf6076d44df0bd63c(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ad;->onActivityResumed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ad;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ad;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_ad_onActivitySaveInstanceState_7aad0ab0135b49068a909f36db3ae80a(activity, bundle);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ad;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ad;->onActivityStarted(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ad;->onActivityStarted(Landroid/app/Activity;)V");
            safedk_ad_onActivityStarted_b27eacfcfb48e005ce2fa63ffdbd9215(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ad;->onActivityStarted(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ad;->onActivityStopped(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ad;->onActivityStopped(Landroid/app/Activity;)V");
            safedk_ad_onActivityStopped_f70f350c234fb67582fba9f70e7c25e6(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ad;->onActivityStopped(Landroid/app/Activity;)V");
        }
    }

    static void safedk_ad_clinit_99f83103c56253f56287e482c934dc1a() {
        y = ad.class.getSimpleName();
    }

    private ad(Context p1, AdContainer.RenderingProperties p2, ak p3, String p4, String p5, Set p6, com.inmobi.ads.b p7, StartTimeStats p8) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ad;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Lcom/inmobi/ads/ak;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/inmobi/ads/b;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/ad;-><init>(Landroid/content/Context;Lcom/inmobi/ads/AdContainer$RenderingProperties;Lcom/inmobi/ads/ak;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/inmobi/ads/b;)V")) {
            this.z = new HashSet();
            this.A = new ArrayList();
            this.i = false;
            this.m = new WeakReference<>(null);
            this.C = -1;
            this.o = false;
            this.p = 0;
            this.q = true;
            this.r = false;
            this.F = null;
            this.G = null;
            this.s = null;
            this.J = new AdContainer.a() { // from class: com.inmobi.ads.ad.1
                @Override // com.inmobi.ads.AdContainer.a
                public final void a() {
                    String unused = ad.y;
                    c cVarE = ad.this.e();
                    if (cVarE != null) {
                        cVarE.a();
                    }
                }

                @Override // com.inmobi.ads.AdContainer.a
                public final void a(Object obj) {
                    c cVarE;
                    if (ad.this.l() != null && (cVarE = ad.this.e()) != null) {
                        cVarE.b();
                    }
                }

                @Override // com.inmobi.ads.AdContainer.a
                public final void b(Object obj) {
                    c cVarE = ad.this.e();
                    if (cVarE != null) {
                        cVarE.f();
                    }
                }
            };
            this.L = new Runnable() { // from class: com.inmobi.ads.ad.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (!ad.this.i && AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == ad.this.b.a && ad.this.a.c) {
                        String unused = ad.y;
                        ad.a(ad.this);
                    }
                }
            };
            this.x = new ae.a() { // from class: com.inmobi.ads.ad.3
                @Override // com.inmobi.ads.ae.a
                public final void a(View view, boolean z) {
                    ad.this.a(z);
                }
            };
            this.b = p2;
            this.a = p3;
            this.d = p4;
            this.e = p5;
            a((AdContainer) this);
            this.h = false;
            this.i = false;
            this.c = p7;
            this.D = new m();
            if (p6 != null) {
                this.f = new HashSet(p6);
            }
            this.a.d.z = System.currentTimeMillis();
            a(p1);
            this.v = -1;
            this.K = Executors.newSingleThreadExecutor();
            this.K.submit(this.L);
        }
    }

    @Override // com.inmobi.ads.AdContainer
    public void setRequestedScreenOrientation() {
        Activity activityL = l();
        if (activityL != null && !this.i) {
            switch (this.a.a) {
                case 1:
                    activityL.setRequestedOrientation(1);
                    break;
                case 2:
                    activityL.setRequestedOrientation(0);
                    break;
                default:
                    activityL.setRequestedOrientation(activityL.getRequestedOrientation());
                    break;
            }
        }
    }

    @Override // com.inmobi.ads.AdContainer
    public AdContainer.RenderingProperties getRenderingProperties() {
        return this.b;
    }

    @Override // com.inmobi.ads.AdContainer
    @Nullable
    public AdContainer.a getFullScreenEventsListener() {
        return this.J;
    }

    @Override // com.inmobi.ads.AdContainer
    public final void a() {
    }

    @Override // com.inmobi.ads.AdContainer
    public String getMarkupType() {
        return "inmobiJson";
    }

    final void a(Context context) {
        B();
        this.m = new WeakReference<>(context);
        if (context instanceof Activity) {
            Application application = ((Activity) context).getApplication();
            if (this != null) {
                application.registerActivityLifecycleCallbacks(this);
            }
        }
    }

    @Nullable
    public final Context d() {
        return this.m.get();
    }

    public final void a(@NonNull AdContainer adContainer) {
        if (adContainer instanceof ad) {
            this.k = (ad) adContainer;
        }
    }

    @Nullable
    public final c e() {
        return this.l;
    }

    public final void a(@NonNull c cVar) {
        this.l = cVar;
    }

    @Nullable
    public final View f() {
        if (this.g == null) {
            return null;
        }
        return this.g.b();
    }

    final void g() {
        Map<String, String> mapA = a(this.a.d);
        a(1, mapA);
        a(2, mapA);
    }

    @Override // com.inmobi.ads.AdContainer
    @SuppressLint({"SwitchIntDef"})
    public bw getViewableAd() {
        Context contextJ = j();
        if (this.g == null && contextJ != null) {
            g();
            this.g = new v(contextJ, this, new by(this, this.t));
            if (this.f != null) {
                if (contextJ instanceof Activity) {
                    try {
                        Activity activity = (Activity) contextJ;
                        for (bm bmVar : this.f) {
                            switch (bmVar.a) {
                                case 1:
                                    if (this.v == 0) {
                                        this.g = new z(this, activity, this.g, bmVar.b);
                                    } else {
                                        bmVar.b.put("zMoatIID", UUID.randomUUID().toString());
                                        this.g = new aa(activity, this.g, bmVar.b);
                                    }
                                    break;
                                case 3:
                                    if (this.v == 0) {
                                        AbstractAvidAdSession abstractAvidAdSession = (AbstractAvidAdSession) bmVar.b.get("avidAdSession");
                                        boolean z = bmVar.b.containsKey("deferred") && ((Boolean) bmVar.b.get("deferred")).booleanValue();
                                        if (abstractAvidAdSession != null) {
                                            this.g = new q(this, activity, this.g, abstractAvidAdSession, z);
                                        }
                                    }
                                    break;
                            }
                        }
                    } catch (Exception e) {
                        new StringBuilder("Exception occurred while creating the Display viewable ad : ").append(e.getMessage());
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                    }
                } else {
                    HashMap map = new HashMap();
                    map.put("type", TapjoyConstants.TJC_PLUGIN_NATIVE);
                    map.put("impId", this.d);
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "TrackersForService", map);
                }
            }
        }
        return this.g;
    }

    @Override // com.inmobi.ads.AdContainer
    @Nullable
    public View getVideoContainerView() {
        return null;
    }

    @NonNull
    public final ak h() {
        return this.a;
    }

    @Override // com.inmobi.ads.AdContainer
    public final boolean c() {
        return this.i;
    }

    @Override // com.inmobi.ads.AdContainer
    public void destroy() {
        if (!this.i) {
            this.i = true;
            this.C = -1;
            if (this.E != null) {
                this.E.b();
            }
            this.i = true;
            this.l = null;
            aq aqVarA = A();
            if (aqVarA != null) {
                l lVar = aqVarA.c;
                Iterator<l.a> it = lVar.a.iterator();
                while (it.hasNext()) {
                    it.next().a.cancel();
                }
                lVar.a.clear();
                aqVarA.b();
            }
            this.A.clear();
            if (this.g != null) {
                this.g.d();
                this.g.e();
            }
            B();
            this.m.clear();
            if (this.n != null) {
                this.n.clear();
            }
            if (this.w != null) {
                this.w.clear();
            }
            this.a = null;
            this.t = null;
            if (this.H != null) {
                this.H.destroy();
                this.H = null;
            }
        }
    }

    boolean i() {
        return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == this.b.a && l() != null;
    }

    @Nullable
    protected final Context j() {
        return (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == this.b.a || i()) ? l() : this.m.get();
    }

    protected final boolean k() {
        return this.h;
    }

    @Nullable
    private ag b(@Nullable ak akVar, @NonNull ag agVar) {
        ag agVarA = null;
        if (akVar != null) {
            String str = agVar.r;
            String str2 = agVar.s;
            agVarA = str != null ? a(agVar, akVar, str) : null;
            if (agVarA == null && str2 != null) {
                agVarA = a(agVar, akVar, str2);
            }
            if (agVarA != null) {
                new StringBuilder("Referenced asset (").append(agVarA.d).append(")");
            }
        }
        return agVarA;
    }

    private ag a(@NonNull ag agVar, @NonNull ak akVar, @NonNull String str) {
        if (!com.inmobi.commons.core.utilities.b.a(this.m.get(), str)) {
            String[] strArrSplit = str.split("\\|");
            ag agVarB = akVar.b(strArrSplit[0]);
            if (agVarB == null) {
                return b(akVar.f, agVar);
            }
            if (agVarB.equals(agVar)) {
                return null;
            }
            if (1 != strArrSplit.length && 2 != strArrSplit.length) {
                if (strArrSplit.length > 2) {
                    agVarB.m = ak.a(strArrSplit[2]);
                }
                return agVarB;
            }
            agVarB.m = 1;
            return agVarB;
        }
        return agVar;
    }

    @Nullable
    protected static ag a(@Nullable ak akVar, @NonNull ag agVar) {
        while (akVar != null) {
            String str = agVar.j;
            if (str != null && str.length() != 0) {
                String[] strArrSplit = str.split("\\|");
                if (1 != strArrSplit.length) {
                    ag agVarB = akVar.b(strArrSplit[0]);
                    if (agVarB != null) {
                        if (agVarB.equals(agVar)) {
                            return null;
                        }
                        agVarB.l = a(strArrSplit[1]);
                        new StringBuilder("Referenced asset (").append(agVarB.d).append(")");
                        return agVarB;
                    }
                    akVar = akVar.f;
                } else {
                    agVar.l = a(strArrSplit[0]);
                    return agVar;
                }
            } else {
                agVar.l = 0;
                return agVar;
            }
        }
        return null;
    }

    private static int a(String str) {
        switch (str.toLowerCase(Locale.US).trim()) {
            case "skip":
                return 2;
            case "reload":
            case "replay":
                return 3;
            case "exit":
                return 1;
            case "fullscreen":
                return 4;
            case "play":
                return 5;
            case "":
            default:
                return 0;
        }
    }

    final void a(@NonNull ag agVar, boolean z) {
        ag agVarB;
        bp bpVarF;
        if (this.a.j && !this.i && (agVarB = b(this.a, agVar)) != null) {
            Map<String, String> mapA = a(agVarB);
            agVarB.i = agVar.i;
            if ("VIDEO".equals(agVarB.b) || agVarB.h) {
                if (this.g != null) {
                    this.g.a(4);
                }
                int i = agVarB.i;
                if (i == 0) {
                    return;
                }
                String str = agVarB.r;
                if (this.q && 4 == i) {
                    return;
                }
                String str2 = (2 != agVarB.m || (bpVarF = ((bb) agVarB).b().f()) == null || bpVarF.e == null || bpVarF.e.trim().isEmpty()) ? str : bpVarF.e;
                if (!com.inmobi.commons.core.utilities.b.a(C(), str2)) {
                    new StringBuilder("Invalid url:").append(str2).append(" will use fallback");
                    str2 = agVarB.s;
                    if (!com.inmobi.commons.core.utilities.b.a(C(), str2)) {
                        return;
                    }
                }
                String strA = com.inmobi.commons.core.utilities.d.a(str2, mapA);
                if (this.r && !z) {
                    ad adVarC = c(this);
                    if (adVarC == null) {
                        return;
                    }
                    c cVar = adVarC.l;
                    if (cVar != null) {
                        if (1 == i && com.inmobi.commons.core.utilities.b.a(strA)) {
                            cVar.c();
                        } else {
                            cVar.g();
                        }
                    }
                    this.F = agVarB;
                    this.G = strA;
                    return;
                }
                a(agVarB, i, strA);
            }
        }
    }

    final void a(int i, ag agVar) {
        if (!this.z.contains(Integer.valueOf(i)) && !this.i) {
            w();
            a(i, (ai) agVar);
        }
    }

    @Override // com.inmobi.ads.AdContainer
    public void setFullScreenActivityContext(Activity activity) {
        this.n = new WeakReference<>(activity);
    }

    @Nullable
    public final Activity l() {
        if (this.n == null) {
            return null;
        }
        return this.n.get();
    }

    private void w() {
        ai aiVarA = this.a.a(0);
        if (!this.z.contains(0) && aiVarA != null) {
            a(0, aiVarA);
        }
    }

    private void a(@NonNull ag agVar, @Nullable Map<String, String> map) {
        a(CampaignUnit.JSON_KEY_ADS, "ReportClick", new HashMap());
        if (2 == agVar.m) {
            bp bpVarF = ((bb) agVar).b().f();
            if (bpVarF != null && (bpVarF.e != null || agVar.r == null)) {
                if (bpVarF.d.size() > 0) {
                    Iterator<NativeTracker> it = bpVarF.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CLICK).iterator();
                    while (it.hasNext()) {
                        ag.a(it.next(), map);
                    }
                    return;
                }
                return;
            }
            agVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CLICK, map);
            return;
        }
        agVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CLICK, map);
    }

    final Map<String, String> a(@NonNull ag agVar) {
        HashMap map = new HashMap(3);
        if (this.i || this.a == null) {
            return map;
        }
        map.put("$LTS", String.valueOf(this.a.d.z));
        ai aiVarA = ak.a(agVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (aiVarA != null && 0 != aiVarA.z) {
            jCurrentTimeMillis = aiVarA.z;
        }
        map.put("$STS", String.valueOf(jCurrentTimeMillis));
        map.put("$TS", String.valueOf(System.currentTimeMillis()));
        return map;
    }

    private void b(@Nullable ag agVar, @Nullable Map<String, String> map) {
        if (agVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", agVar.g);
                jSONObject.put("asset", agVar.f);
            } catch (JSONException e) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            }
            HashMap map2 = new HashMap();
            map2.put("type", TapjoyConstants.TJC_PLUGIN_NATIVE);
            map2.put("impId", this.d);
            map2.put("pageJson", jSONObject);
            com.inmobi.commons.core.e.b.a();
            com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "PageRendered", map2);
            agVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_PAGE_VIEW, map);
        }
    }

    final void a(boolean z) {
        if (z) {
            x();
        } else {
            y();
        }
    }

    static NativeTimerView b(View view) {
        if (view != null) {
            return (NativeTimerView) view.findViewWithTag("timerView");
        }
        return null;
    }

    protected static void c(View view) {
        NativeTimerView nativeTimerViewB = b(view);
        if (nativeTimerViewB == null || nativeTimerViewB.c == null || !nativeTimerViewB.c.isRunning()) {
            return;
        }
        nativeTimerViewB.b = nativeTimerViewB.c.getCurrentPlayTime();
        nativeTimerViewB.c.cancel();
    }

    protected static void d(View view) {
        NativeTimerView nativeTimerViewB = b(view);
        if (nativeTimerViewB == null || nativeTimerViewB.c == null || nativeTimerViewB.c.isRunning()) {
            return;
        }
        nativeTimerViewB.c.setCurrentPlayTime(nativeTimerViewB.b);
        nativeTimerViewB.c.start();
    }

    private void x() {
        aq aqVarA = A();
        if (aqVarA == null) {
            return;
        }
        l lVar = aqVarA.c;
        if (lVar.b) {
            return;
        }
        lVar.b = true;
        lVar.a(lVar.a);
    }

    private void y() {
        aq aqVarA = A();
        if (aqVarA == null) {
            return;
        }
        l lVar = aqVarA.c;
        if (!lVar.b) {
            return;
        }
        lVar.b = false;
        for (l.a aVar : lVar.a) {
            ValueAnimator valueAnimator = (ValueAnimator) aVar.a;
            aVar.b = valueAnimator.getCurrentPlayTime();
            if (valueAnimator.getAnimatedFraction() == 1.0d) {
                aVar.c = true;
            }
            valueAnimator.cancel();
        }
    }

    final void m() {
        ad adVarC = c(this);
        if (adVarC == null) {
            return;
        }
        c cVar = adVarC.l;
        if (cVar != null) {
            cVar.c();
        }
        this.K.submit(new Runnable() { // from class: com.inmobi.ads.ad.5
            public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
            }

            public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (ad.this.E == null) {
                    ad.a(ad.this);
                }
                int iA = InMobiAdActivity.a((AdContainer) ad.this.E);
                Intent intent = new Intent(ad.this.m.get(), (Class<?>) InMobiAdActivity.class);
                safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", iA);
                safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
                safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
                safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", FetchConst.NETWORK_WIFI);
                if (!ad.this.r) {
                    com.inmobi.commons.a.a.a(ad.this.m.get(), intent);
                } else {
                    ad.this.s = intent;
                }
            }
        });
    }

    boolean n() {
        return false;
    }

    final void o() {
        if (n()) {
            this.o = true;
            c cVar = this.l;
            if (cVar != null && this.a.g != null) {
                cVar.a(this.a.g);
            }
        }
    }

    private void a(bb bbVar, ad adVar) {
        bp bpVarF = bbVar.b().f();
        if (bpVarF != null && bpVarF.g) {
            Iterator<NativeTracker> it = bpVarF.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_END_CARD_CLOSE).iterator();
            while (it.hasNext()) {
                bb.a(it.next(), a(bbVar));
            }
            bpVarF.g = false;
            adVar.a("EndCardClosed", adVar.z());
        }
    }

    private Map<String, Object> z() {
        List<ag> listC = this.H.a.c("WEBVIEW");
        bc bcVar = listC.size() > 0 ? (bc) listC.get(0) : null;
        String str = bcVar == null ? "Static" : "Rich";
        HashMap map = new HashMap();
        map.put("type", str);
        map.put("dataType", bcVar == null ? "URL" : bcVar.z);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, Map<String, Object> map) {
        ad adVarC = c(this);
        if (adVarC == null) {
            new StringBuilder("Target container is null. Discarding telemetry event : [").append(str2).append(" ]");
            return;
        }
        c cVar = adVarC.l;
        if (cVar != null) {
            cVar.a(str, str2, map);
        } else {
            new StringBuilder("InteractionCallback is null. Discarding telemetry event : [").append(str2).append(" ]");
        }
    }

    final void a(String str, Map<String, Object> map) {
        try {
            map.put("clientRequestId", this.e);
            map.put("impId", this.d);
            com.inmobi.commons.core.e.b.a();
            com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, str, map);
        } catch (Exception e) {
            new StringBuilder("Error in sendTelemetryEvent : (").append(e.getMessage()).append(")");
        }
    }

    private static ad c(@Nullable ad adVar) {
        ad adVar2 = adVar;
        while (adVar2 != null) {
            if (adVar2.l() != null || adVar2 == adVar2.k) {
                return adVar2;
            }
            adVar2 = adVar2.k;
        }
        return null;
    }

    @Nullable
    private aq A() {
        ap apVar = this.g == null ? null : (ap) this.g.f();
        if (apVar != null) {
            this.B = apVar.a;
        }
        return this.B;
    }

    @Override // com.inmobi.ads.AdContainer
    public m getApkDownloader() {
        return this.D;
    }

    public final void a(@NonNull RenderView renderView) {
        if (this.w == null) {
            this.w = new LinkedList();
        }
        if (!this.w.contains(renderView)) {
            this.w.add(renderView);
        }
    }

    private void a(@NonNull ag agVar, int i, String str) {
        c cVar;
        if (1 == i) {
            if (!com.inmobi.commons.core.utilities.b.a(str)) {
                a(str, (String) null, agVar);
                return;
            }
            Context context = this.m.get();
            if (context == null) {
                return;
            }
            if (l() == null && (cVar = this.l) != null) {
                cVar.c();
            }
            InMobiAdActivity.a((RenderView) null);
            InMobiAdActivity.a(u());
            Intent intent = new Intent(context, (Class<?>) InMobiAdActivity.class);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "com.inmobi.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", str);
            com.inmobi.commons.a.a.a(context, intent);
            return;
        }
        a(str, agVar.s, agVar);
    }

    private void a(@NonNull String str, @Nullable String str2, @NonNull ag agVar) {
        String strA;
        ad adVarC;
        if (this.m.get() == null || (strA = com.inmobi.commons.core.utilities.b.a(this.m.get(), str, str2)) == null || (adVarC = c(this)) == null) {
            return;
        }
        c cVar = adVarC.l;
        if (cVar != null && !this.r) {
            cVar.g();
        }
        if (strA.equals(str2)) {
            agVar.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_FALLBACK_URL, a(agVar));
        }
    }

    private void B() {
        Context context = this.m.get();
        if (context instanceof Activity) {
            ((Activity) context).getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    public void safedk_ad_onActivityCreated_5d78c25ebde97b48c075f09e04b3294b(Activity p0, Bundle p1) {
    }

    public void safedk_ad_onActivityStarted_b27eacfcfb48e005ce2fa63ffdbd9215(Activity p0) {
        Context contextC = C();
        if (contextC != null && contextC.equals(p0)) {
            p();
        }
    }

    final void p() {
        this.j = false;
        d(f());
        x();
        if (this.g != null) {
            this.g.a(C(), 0);
        }
    }

    public void safedk_ad_onActivityResumed_fda764ed85d9a50cf6076d44df0bd63c(Activity p0) {
    }

    public void safedk_ad_onActivityPaused_6cbd7bd9004cb23f356b735494c24a1c(Activity p0) {
    }

    public void safedk_ad_onActivityStopped_f70f350c234fb67582fba9f70e7c25e6(Activity p0) {
        Context contextC = C();
        if (contextC != null && contextC.equals(p0)) {
            q();
        }
    }

    private Context C() {
        Activity activityL = l();
        if (activityL == null) {
            return this.m.get();
        }
        return activityL;
    }

    void q() {
        this.j = true;
        c(f());
        y();
        if (this.g != null) {
            this.g.a(C(), 1);
        }
    }

    public void safedk_ad_onActivitySaveInstanceState_7aad0ab0135b49068a909f36db3ae80a(Activity p0, Bundle p1) {
    }

    public void safedk_ad_onActivityDestroyed_4806d37d715826d162efe501b9439df0(Activity p0) {
        if (this.g != null) {
            this.g.a(p0, 2);
        }
    }

    final void r() {
        if (this.F != null && this.G != null) {
            a(this.F, this.F.i, this.G);
        } else if (this.s != null && this.m.get() != null) {
            com.inmobi.commons.a.a.a(this.m.get(), this.s);
        }
    }

    @Nullable
    final RenderView s() {
        return this.t == null ? this.u : this.t;
    }

    final void t() {
        inMobiThreadBridge.threadStart(new a(this));
    }

    @UiThread
    public final void c(@Nullable ag agVar) {
        bp bpVarF;
        a("EndCardRequested", z());
        ad adVar = this.H;
        if (adVar != null && f() != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) f();
                View viewA = adVar.getViewableAd().a(null, viewGroup, false);
                if (viewA != null) {
                    if (viewA != null) {
                        viewGroup.addView(viewA);
                    }
                    viewA.setClickable(true);
                    adVar.x();
                    a("EndCardDisplayed", z());
                    if (!(agVar instanceof bb) || (bpVarF = ((bb) agVar).b().f()) == null) {
                        return;
                    }
                    bpVarF.g = true;
                    return;
                }
                b();
                return;
            } catch (Exception e) {
                b();
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                return;
            }
        }
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "Failed to show end card");
        b();
    }

    /* JADX INFO: compiled from: NativeAdContainer.java */
    /* JADX INFO: loaded from: classes3.dex */
    final class a extends Thread {
        private WeakReference<ad> b;

        a(@NonNull ad adVar) {
            this.b = new WeakReference<>(adVar);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            if (ad.this.l() == null) {
                String unused = ad.y;
                return;
            }
            ad adVar = this.b.get();
            if (adVar != null && !adVar.i) {
                try {
                    ak akVarH = adVar.h();
                    if (ad.this.l() == null || akVarH.e.length() == 0) {
                        String unused2 = ad.y;
                    } else {
                        String unused3 = ad.y;
                        JSONObject jSONObjectA = akVarH.a();
                        if (jSONObjectA != null) {
                            ak akVar = new ak(ad.this.b.a, jSONObjectA, akVarH, ad.this.b.a == AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE, ad.this.c, null);
                            if (!akVar.c()) {
                                String unused4 = ad.y;
                            } else {
                                ad adVarA = b.a(ad.this.l(), new AdContainer.RenderingProperties(AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE), akVar, ad.this.d, ad.this.e, null, ad.this.c);
                                String unused5 = ad.y;
                                adVarA.a((AdContainer) adVar);
                                adVarA.t = adVar.t;
                                adVar.H = adVarA;
                            }
                        }
                    }
                } catch (Exception e) {
                    String unused6 = ad.y;
                    new StringBuilder("Encountered unexpected error in EndCardBuilder: ").append(e.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                }
            }
        }
    }

    @NonNull
    final RenderView.a u() {
        if (this.I == null) {
            this.I = new RenderView.a() { // from class: com.inmobi.ads.ad.7
                @Override // com.inmobi.rendering.RenderView.a
                public final void s() {
                }

                @Override // com.inmobi.rendering.RenderView.a
                public final void u() {
                }

                @Override // com.inmobi.rendering.RenderView.a
                public final void a(RenderView renderView) {
                }

                @Override // com.inmobi.rendering.RenderView.a
                public final void b(RenderView renderView) {
                }

                @Override // com.inmobi.rendering.RenderView.a
                public final void w() {
                    c cVarE = ad.this.e();
                    if (cVarE != null) {
                        cVarE.a();
                    }
                }

                @Override // com.inmobi.rendering.RenderView.a
                public final void c(RenderView renderView) {
                    c cVarE = ad.this.e();
                    if (cVarE != null) {
                        cVarE.b();
                    }
                }

                @Override // com.inmobi.rendering.RenderView.a
                public final void d(RenderView renderView) {
                    c cVarE = ad.this.e();
                    if (cVarE != null) {
                        cVarE.f();
                    }
                }

                @Override // com.inmobi.rendering.RenderView.a
                public final void a(HashMap<Object, Object> map) {
                }

                @Override // com.inmobi.rendering.RenderView.a
                public final void b(HashMap<Object, Object> map) {
                    c cVarE = ad.this.e();
                    if (cVarE != null) {
                        cVarE.e();
                    }
                }

                @Override // com.inmobi.rendering.RenderView.a
                public final void x() {
                    c cVarE = ad.this.e();
                    if (cVarE != null) {
                        cVarE.g();
                    }
                }

                @Override // com.inmobi.rendering.RenderView.a
                public final void b(String str, String str2, Map<String, Object> map) {
                    ad.this.a(str, str2, map);
                }
            };
        }
        return this.I;
    }

    /* JADX INFO: compiled from: NativeAdContainer.java */
    /* JADX INFO: loaded from: classes3.dex */
    static final class b {
        static ad a(@NonNull Context context, @NonNull AdContainer.RenderingProperties renderingProperties, @NonNull ak akVar, @NonNull String str, @NonNull String str2, @Nullable Set<bm> set, @NonNull com.inmobi.ads.b bVar) {
            return new ArrayList(akVar.h.keySet()).contains("VIDEO") ? new ba(context, renderingProperties, akVar, str, str2, set, bVar) : new ad(context, renderingProperties, akVar, str, str2, set, bVar);
        }
    }

    @Override // com.inmobi.ads.AdContainer
    public final void a(int i, Map<String, String> map) {
        if (this.i) {
        }
        switch (i) {
            case 1:
                this.a.d.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_LOAD, map);
                break;
            case 2:
                this.a.d.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_CLIENT_FILL, map);
                break;
        }
    }

    private void a(int i, @NonNull ai aiVar) {
        if (!this.i) {
            this.z.add(Integer.valueOf(i));
            aiVar.z = System.currentTimeMillis();
            if (this.h) {
                b(aiVar, a(aiVar));
            } else {
                this.A.add(aiVar);
            }
        }
    }

    final void a(@Nullable View view, @NonNull ag agVar) {
        c cVar;
        if (!this.i) {
            w();
            ag agVarB = b(this.a, agVar);
            if (agVarB != null) {
                Map<String, String> mapA = a(agVarB);
                a(agVarB, mapA);
                if (!agVarB.equals(agVar)) {
                    a(agVar, mapA);
                }
            } else {
                a(agVar, a(agVar));
            }
            ad adVarC = c(this);
            if (adVarC != null) {
                if (!agVar.r.trim().isEmpty() && (cVar = adVarC.l) != null) {
                    cVar.e();
                }
                ag agVarA = a(this.a, agVar);
                if (agVarA != null) {
                    if (view != null && "VIDEO".equals(agVarA.b) && 5 == agVarA.l) {
                        view.setVisibility(4);
                        agVar.x = 4;
                    }
                    b(agVarA);
                }
            }
        }
    }

    void a(View view) {
        c cVar;
        if (!this.h && !this.i) {
            this.h = true;
            this.a.d.a(NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_RENDER, a(this.a.d));
            HashMap map = new HashMap();
            map.put("type", AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == getRenderingProperties().a ? SchemaSymbols.ATTVAL_INT : TapjoyConstants.TJC_PLUGIN_NATIVE);
            map.put("clientRequestId", this.e);
            map.put("impId", this.d);
            com.inmobi.commons.core.e.b.a();
            com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "AdRendered", map);
            com.inmobi.commons.core.e.b.a();
            com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "ViewableBeaconFired", map);
            w();
            for (ag agVar : this.A) {
                b(agVar, a(agVar));
            }
            this.A.clear();
            ad adVarC = c(this);
            if (adVarC != null && (cVar = adVarC.l) != null) {
                cVar.d();
            }
        }
    }

    @TargetApi(15)
    protected void b(@NonNull ag agVar) {
        NativeVideoWrapper nativeVideoWrapper;
        switch (agVar.l) {
            case 0:
            case 5:
                break;
            case 1:
                try {
                    if (this.t != null) {
                        this.t.c("window.imraid.broadcastEvent('close');");
                    }
                    b();
                } catch (Exception e) {
                    new StringBuilder("Encountered unexpected error in handling exit action on video: ").append(e.getMessage());
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in exiting video");
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                    return;
                }
                break;
            case 2:
            default:
                this.o = true;
                if (this.t != null && this.t != null) {
                    this.t.c("window.imraid.broadcastEvent('skip');");
                }
                c(f());
                c(agVar);
                break;
            case 3:
                try {
                    if (this.t != null) {
                        this.t.c("window.imraid.broadcastEvent('replay');");
                    }
                    if (f() != null) {
                        View viewF = f();
                        ViewGroup viewGroup = (ViewGroup) viewF.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(viewF);
                        }
                    }
                    ad adVar = this.k;
                    NativeTimerView nativeTimerViewB = b(adVar.f());
                    if (nativeTimerViewB != null && nativeTimerViewB.c != null && nativeTimerViewB.c.isRunning()) {
                        nativeTimerViewB.c.setCurrentPlayTime(nativeTimerViewB.a * 1000);
                        nativeTimerViewB.a(1.0f);
                    }
                    if (!"VIDEO".equals(agVar.b)) {
                        new StringBuilder("Action 3 not valid for asset of type: ").append(agVar.b);
                        break;
                    } else if ((adVar instanceof ba) && (nativeVideoWrapper = (NativeVideoWrapper) adVar.getVideoContainerView()) != null) {
                        NativeVideoView videoView = nativeVideoWrapper.getVideoView();
                        bb bbVar = (bb) videoView.getTag();
                        if (bbVar != null) {
                            if (bbVar.a()) {
                                videoView.e();
                            } else {
                                videoView.d();
                            }
                        } else if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN == this.b.a) {
                            videoView.e();
                        } else {
                            videoView.d();
                        }
                        a(bbVar, adVar);
                        videoView.start();
                        break;
                    }
                } catch (Exception e2) {
                    new StringBuilder("Encountered unexpected error in handling replay action on video: ").append(e2.getMessage());
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in replaying video");
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                    return;
                }
                break;
            case 4:
                try {
                    if (AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE == this.b.a) {
                        m();
                    }
                } catch (Exception e3) {
                    new StringBuilder("Encountered unexpected error in handling fullscreen action ").append(e3.getMessage());
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in launching fullscreen ad");
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e3));
                    return;
                }
                break;
        }
    }

    @Override // com.inmobi.ads.AdContainer
    public final void b() {
        ad adVarC;
        try {
            if (!this.i && (adVarC = c(this)) != null) {
                adVarC.o();
                InMobiAdActivity.a((Object) adVarC);
                if (adVarC instanceof ba) {
                    ba baVar = (ba) adVarC;
                    NativeVideoWrapper nativeVideoWrapper = (NativeVideoWrapper) baVar.getVideoContainerView();
                    if (nativeVideoWrapper != null) {
                        NativeVideoView videoView = nativeVideoWrapper.getVideoView();
                        bb bbVar = (bb) videoView.getTag();
                        bbVar.v.put("seekPosition", Integer.valueOf(videoView.getCurrentPosition()));
                        bbVar.v.put("lastMediaVolume", Integer.valueOf(videoView.getVolume()));
                        if (bbVar.y != null) {
                            ((bb) bbVar.y).a(bbVar);
                        }
                        a(bbVar, baVar);
                    }
                }
                Activity activity = adVarC.n == null ? null : adVarC.n.get();
                if (activity != null && (activity instanceof InMobiAdActivity)) {
                    ((InMobiAdActivity) activity).a = true;
                    activity.finish();
                    if (this.C != -1) {
                        activity.overridePendingTransition(0, this.C);
                    }
                }
                this.k.E = null;
                this.k.K.submit(this.L);
            }
        } catch (Exception e) {
            new StringBuilder("Encountered unexpected error in handling exit action on video: ").append(e.getMessage());
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered unexpected error in exiting video");
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }

    @Override // com.inmobi.ads.AdContainer
    @NonNull
    public /* bridge */ /* synthetic */ Object getDataModel() {
        return this.a;
    }

    static /* synthetic */ void a(ad adVar) {
        JSONObject jSONObjectA;
        ak akVar = adVar.a;
        if (akVar.e.length() == 0 || (jSONObjectA = akVar.a()) == null) {
            return;
        }
        ak akVar2 = new ak(adVar.b.a, jSONObjectA, akVar, adVar.b.a == AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE, adVar.c, null);
        akVar2.c = akVar.c;
        akVar2.j = akVar.j;
        Context context = adVar.m.get();
        if (!akVar2.c() || context == null) {
            return;
        }
        adVar.E = b.a(context, new AdContainer.RenderingProperties(AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE), akVar2, adVar.d, adVar.e, adVar.f, adVar.c);
        adVar.E.a((AdContainer) adVar);
        if (adVar.l != null) {
            adVar.E.l = adVar.l;
        }
        if (akVar.c) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.ads.ad.4
                @Override // java.lang.Runnable
                public final void run() {
                    ad.this.E.getViewableAd().a(null, new RelativeLayout(ad.this.j()), false);
                }
            });
        }
    }
}
