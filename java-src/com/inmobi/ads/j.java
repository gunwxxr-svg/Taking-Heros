package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.webkit.WebView;
import com.inmobi.commons.core.f.b;
import com.inmobi.commons.core.utilities.b.e;
import com.inmobi.rendering.RenderView;
import com.integralads.avid.library.inmobi.session.AbstractAvidAdSession;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mopub.mobileads.VastResourceXmlManager;
import com.my.target.common.NavigationType;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdUnit.java */
/* JADX INFO: loaded from: classes2.dex */
@UiThread
public abstract class j implements bi.a, h.a, com.inmobi.commons.core.configs.b.c, RenderView.a, com.inmobi.rendering.a {
    private static final String x = null;
    private long A;
    private WeakReference<b> B;
    private RenderView C;
    private bj D;
    private long E;
    private a G;
    private Runnable H;
    private Set<bm> I;
    private InMobiAdRequest.MonetizationContext J;
    private bi K;
    private boolean L;
    int a;
    long b;
    String c;
    Map<String, String> d;
    String f;
    JSONObject g;
    bt i;
    String j;
    String k;
    ad n;
    ExecutorService o;
    d p;
    int q;
    Handler r;
    boolean s;
    RenderView t;
    boolean u;
    String w;
    private WeakReference<Context> y;
    private long z;
    boolean m = false;
    private long F = 0;
    boolean v = false;
    private RenderView.a M = new RenderView.a() { // from class: com.inmobi.ads.j.5
        @Override // com.inmobi.rendering.RenderView.a
        public final void s() {
            j.this.r.post(new Runnable() { // from class: com.inmobi.ads.j.5.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (2 == j.this.a) {
                        j.i(j.this);
                        j.this.E();
                    }
                }
            });
        }

        @Override // com.inmobi.rendering.RenderView.a
        public final void u() {
            j.this.r.post(new Runnable() { // from class: com.inmobi.ads.j.5.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (j.this.j != null) {
                        j.this.h.a(j.this.j);
                    }
                    j.this.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false);
                }
            });
        }

        @Override // com.inmobi.rendering.RenderView.a
        public final void a(RenderView renderView) {
            j.this.r.post(new Runnable() { // from class: com.inmobi.ads.j.5.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (2 == j.this.a) {
                        j.this.G();
                    }
                }
            });
        }

        @Override // com.inmobi.rendering.RenderView.a
        public final void b(RenderView renderView) {
        }

        @Override // com.inmobi.rendering.RenderView.a
        public final void w() {
        }

        @Override // com.inmobi.rendering.RenderView.a
        public final void c(RenderView renderView) {
        }

        @Override // com.inmobi.rendering.RenderView.a
        public final void d(RenderView renderView) {
        }

        @Override // com.inmobi.rendering.RenderView.a
        public final void a(HashMap<Object, Object> map) {
        }

        @Override // com.inmobi.rendering.RenderView.a
        public final void b(HashMap<Object, Object> map) {
        }

        @Override // com.inmobi.rendering.RenderView.a
        public final void x() {
        }

        @Override // com.inmobi.rendering.RenderView.a
        public final void b(String str, String str2, Map<String, Object> map) {
        }
    };
    String l = "unknown";
    h h = new h(this);
    com.inmobi.ads.b e = new com.inmobi.ads.b();

    /* JADX INFO: compiled from: AdUnit.java */
    /* JADX INFO: loaded from: classes4.dex */
    interface b {
        void a();

        void a(InMobiAdRequestStatus inMobiAdRequestStatus);

        void a(j jVar);

        void a(@NonNull Map<Object, Object> map);

        void a(boolean z);

        void b();

        void b(@NonNull Map<Object, Object> map);

        void c();

        void d();

        void e();

        void f();

        void g();

        void h();

        boolean i();

        void j();
    }

    /* JADX INFO: compiled from: AdUnit.java */
    /* JADX INFO: loaded from: classes4.dex */
    interface d {
        void a(@NonNull j jVar);

        void a(@NonNull j jVar, @NonNull InMobiAdRequestStatus inMobiAdRequestStatus);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/j;-><clinit>()V");
            safedk_j_clinit_a54c6bd2aa68daf7956c6cb14eb12aed();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/j;-><clinit>()V");
        }
    }

    protected abstract String b();

    protected abstract void b(com.inmobi.ads.a aVar);

    protected abstract String c();

    protected abstract AdContainer.RenderingProperties.PlacementType d();

    protected abstract boolean p();

    static /* synthetic */ boolean i(j jVar) {
        jVar.L = true;
        return true;
    }

    static void safedk_j_clinit_a54c6bd2aa68daf7956c6cb14eb12aed() {
        x = j.class.getSimpleName();
    }

    @Override // com.inmobi.commons.core.configs.b.c
    public final void a(com.inmobi.commons.core.configs.a aVar) {
        this.e = (com.inmobi.ads.b) aVar;
        com.inmobi.commons.core.e.b.a().a(CampaignUnit.JSON_KEY_ADS, this.e.p);
    }

    public j(Context context, long j, b bVar) {
        this.y = new WeakReference<>(context);
        this.b = j;
        this.B = new WeakReference<>(bVar);
        com.inmobi.commons.core.configs.b.a().a(new com.inmobi.commons.core.configs.g(), (com.inmobi.commons.core.configs.b.c) null);
        com.inmobi.commons.core.configs.b.a().a(this.e, this);
        this.D = new bj(this);
        this.I = new HashSet();
        this.o = Executors.newSingleThreadExecutor();
        this.q = -1;
        this.H = new Runnable() { // from class: com.inmobi.ads.j.7
            @Override // java.lang.Runnable
            public final void run() {
                int iO = j.this.o();
                switch (iO) {
                    case -2:
                    case -1:
                    case 0:
                    case 1:
                    case 2:
                        break;
                    default:
                        new StringBuilder("Unknown return value (").append(iO).append(") from #doAdLoadWork()");
                        break;
                }
                String unused = j.x;
            }
        };
        com.inmobi.commons.core.e.b.a().a(CampaignUnit.JSON_KEY_ADS, this.e.p);
        this.r = new Handler(Looper.getMainLooper());
        this.s = false;
        this.w = "";
        this.g = new JSONObject();
        this.a = 0;
    }

    @Nullable
    public final Context a() {
        if (this.y == null) {
            return null;
        }
        return this.y.get();
    }

    public void a(Context context) {
        this.y = new WeakReference<>(context);
    }

    protected Map<String, String> e() {
        return null;
    }

    @Nullable
    final b f() {
        b bVar = this.B.get();
        if (bVar == null) {
            g();
        }
        return bVar;
    }

    final void g() {
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "Listener was garbage collected. Unable to give callback");
        d("ListenerNotFound");
    }

    final void a(b bVar) {
        this.B = new WeakReference<>(bVar);
    }

    final boolean h() {
        if (1 == this.a) {
            return false;
        }
        if (this.A == -1) {
            return this.z != 0 && System.currentTimeMillis() - this.z > TimeUnit.SECONDS.toMillis(this.e.a(b()).d);
        }
        return this.z != 0 && System.currentTimeMillis() > this.A;
    }

    @NonNull
    protected RenderView j() {
        if ((this.C == null || this.C.s.get()) && a() != null) {
            this.C = new RenderView(a(), new AdContainer.RenderingProperties(d()), this.I, this.j);
            this.C.a(this, this.e);
        }
        return this.C;
    }

    public boolean a(com.inmobi.ads.a aVar) {
        JSONException e;
        IllegalArgumentException e2;
        String str;
        boolean z;
        String str2;
        boolean z2 = false;
        try {
            JSONObject jSONObject = new JSONObject(aVar.b);
            this.z = aVar.d;
            this.A = aVar.b();
            this.j = aVar.e;
            this.k = aVar.f;
            String strOptString = jSONObject.optString("markupType");
            if (strOptString == null || strOptString.length() == 0) {
                str = "html";
            } else {
                switch (strOptString) {
                    case "html":
                        str = "html";
                        break;
                    case "inmobiJson":
                        str = "inmobiJson";
                        break;
                    default:
                        str = "unknown";
                        break;
                }
            }
            this.l = str;
            this.g = jSONObject.has("bidInfo") ? jSONObject.getJSONObject("bidInfo") : new JSONObject();
            if ("unknown".equals(this.l)) {
                return false;
            }
            if ("inmobiJson".equals(this.l)) {
                this.f = jSONObject.getJSONObject("pubContent").toString();
            } else {
                this.f = jSONObject.getString("pubContent").trim();
            }
            if (this.f == null || this.f.length() == 0 || "unknown".equals(this.l)) {
                z = false;
            } else {
                this.f = this.f.replace("@__imm_aft@", String.valueOf(System.currentTimeMillis() - this.E));
                z = true;
            }
            try {
                this.w = jSONObject.optString(com.safedk.android.analytics.brandsafety.creatives.b.c.c, "");
                if (this.I.isEmpty()) {
                    if (jSONObject.has("viewability")) {
                        bm bmVar = new bm(1);
                        bmVar.b = c.a(jSONObject.getJSONArray("viewability"));
                        this.I.add(bmVar);
                        Context contextA = a();
                        if (contextA != null && (contextA instanceof Activity)) {
                            u.a(((Activity) contextA).getApplication());
                        }
                        if (bmVar.b != null) {
                            new StringBuilder("Read out Moat params: ").append(bmVar.b.toString());
                        }
                    }
                    if (jSONObject.has("metaInfo")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("metaInfo");
                        String string = "unknown";
                        if (jSONObject2.has(VastResourceXmlManager.CREATIVE_TYPE)) {
                            string = jSONObject2.getString(VastResourceXmlManager.CREATIVE_TYPE);
                        }
                        if (jSONObject2.has("iasEnabled") && jSONObject2.getBoolean("iasEnabled")) {
                            bm bmVar2 = new bm(3);
                            HashMap map = new HashMap();
                            switch (string) {
                                case "nonvideo":
                                    str2 = "nonvideo";
                                    break;
                                case "video":
                                    str2 = "video";
                                    break;
                                default:
                                    str2 = "unknown";
                                    break;
                            }
                            map.put(VastResourceXmlManager.CREATIVE_TYPE, str2);
                            bmVar2.b = map;
                            if (bmVar2.b != null) {
                                new StringBuilder("Read out IAS params: ").append(bmVar2.b.toString());
                            }
                            this.I.add(bmVar2);
                        }
                    }
                    if (jSONObject.has("tracking") && NavigationType.WEB.equals(jSONObject.getString("tracking"))) {
                        this.q = 0;
                    }
                }
                return z;
            } catch (IllegalArgumentException e3) {
                e2 = e3;
                z2 = z;
            } catch (JSONException e4) {
                e = e4;
                z2 = z;
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                return z2;
            }
        } catch (IllegalArgumentException e5) {
            e2 = e5;
        } catch (JSONException e6) {
            e = e6;
        }
        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
        return z2;
    }

    protected void b(long j, boolean z) {
        new StringBuilder("Asset availability changed (").append(z).append(") for placement ID (").append(j).append(")");
    }

    final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (InMobiAdRequestStatus.StatusCode.NO_FILL.equals(inMobiAdRequestStatus.getStatusCode())) {
            b("NoFill");
            return;
        }
        if (InMobiAdRequestStatus.StatusCode.SERVER_ERROR.equals(inMobiAdRequestStatus.getStatusCode())) {
            b("ServerError");
            return;
        }
        if (InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE.equals(inMobiAdRequestStatus.getStatusCode())) {
            b("NetworkUnreachable");
            return;
        }
        if (InMobiAdRequestStatus.StatusCode.AD_ACTIVE.equals(inMobiAdRequestStatus.getStatusCode())) {
            b("AdActive");
            return;
        }
        if (InMobiAdRequestStatus.StatusCode.REQUEST_PENDING.equals(inMobiAdRequestStatus.getStatusCode())) {
            b("RequestPending");
            return;
        }
        if (InMobiAdRequestStatus.StatusCode.REQUEST_INVALID.equals(inMobiAdRequestStatus.getStatusCode())) {
            b("RequestInvalid");
            return;
        }
        if (InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT.equals(inMobiAdRequestStatus.getStatusCode())) {
            b("RequestTimedOut");
        } else if (InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST.equals(inMobiAdRequestStatus.getStatusCode())) {
            b("EarlyRefreshRequest");
        } else if (InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR.equals(inMobiAdRequestStatus.getStatusCode())) {
            b("InternalError");
        }
    }

    public void a(InMobiAdRequest.MonetizationContext monetizationContext) {
        this.J = monetizationContext;
    }

    public InMobiAdRequest.MonetizationContext k() {
        return this.J;
    }

    @UiThread
    public void l() {
        d("AdLoadRequested");
        if (!com.inmobi.commons.core.utilities.d.a()) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true);
        } else if (!p()) {
            inMobiThreadBridge.executorExecute(this.o, this.H);
        }
    }

    @UiThread
    void a(final boolean z) {
        d("AdPrefetchRequested");
        inMobiThreadBridge.executorExecute(this.o, new Runnable() { // from class: com.inmobi.ads.j.6
            @Override // java.lang.Runnable
            public final void run() {
                String strA;
                try {
                    if (j.this.G == null) {
                        j.this.G = new a(j.this);
                    }
                    if (!com.inmobi.commons.core.utilities.d.a()) {
                        j.this.b(j.this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE));
                        return;
                    }
                    com.inmobi.signals.p.a().e();
                    j.I();
                    com.inmobi.commons.core.configs.h hVar = new com.inmobi.commons.core.configs.h();
                    com.inmobi.commons.core.configs.b.a().a(hVar, (com.inmobi.commons.core.configs.b.c) null);
                    if (!hVar.g) {
                        j.this.E = System.currentTimeMillis();
                        try {
                            if (j.this.K == null) {
                                j.this.K = new bi(j.this);
                            }
                            j jVar = j.this;
                            bi biVar = j.this.K;
                            i iVarJ = j.this.J();
                            boolean z2 = z;
                            if (com.inmobi.commons.core.utilities.b.e.b()) {
                                com.inmobi.ads.c.b();
                            }
                            biVar.a = false;
                            biVar.d = iVarJ;
                            biVar.e = z2;
                            com.inmobi.ads.c cVar = biVar.c;
                            int iA = com.inmobi.ads.c.a(biVar.d.h, biVar.d.j.d);
                            if (iA > 0) {
                                HashMap map = new HashMap();
                                map.put("count", Integer.valueOf(iA));
                                map.put("isPreloaded", "1");
                                map.put("im-accid", com.inmobi.commons.a.a.e());
                                biVar.b.a(CampaignUnit.JSON_KEY_ADS, "AdCacheAdExpired", map);
                            }
                            List<com.inmobi.ads.a> listC = biVar.c.c(biVar.d.d, biVar.d.f, biVar.d.m, g.a(biVar.d.g));
                            int size = listC.size();
                            if (size == 0) {
                                biVar.a = false;
                                if (biVar.a(biVar.d.b)) {
                                    throw new com.inmobi.ads.a.a("Ignoring request to fetch an ad from the network sooner than the minimum request interval");
                                }
                                strA = biVar.a(biVar.d);
                            } else {
                                if (size < biVar.d.j.c) {
                                    biVar.a = true;
                                    if (!z2) {
                                        biVar.b.a(biVar.d.d);
                                    }
                                    biVar.a(listC);
                                    if (biVar.a(biVar.d.b)) {
                                        throw new com.inmobi.ads.a.a("Ignoring request to fetch an ad from the network sooner than the minimum request interval");
                                    }
                                    strA = biVar.a(biVar.d);
                                } else {
                                    biVar.a = true;
                                    strA = listC.get(0).f;
                                    if (!z2) {
                                        biVar.b.a(biVar.d.d);
                                    }
                                    biVar.a(listC);
                                }
                                HashMap map2 = new HashMap();
                                map2.put("im-accid", com.inmobi.commons.a.a.e());
                                map2.put("isPreloaded", "1");
                                biVar.b.a(CampaignUnit.JSON_KEY_ADS, "AdCacheAdRequested", map2);
                            }
                            jVar.k = strA;
                        } catch (com.inmobi.ads.a.a e) {
                            String unused = j.x;
                            e.getMessage();
                            if (!j.this.K.a) {
                                j.this.b(j.this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST));
                            }
                        }
                    }
                } catch (Exception e2) {
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Unable to Prefetch ad; SDK encountered an unexpected error");
                    String unused2 = j.x;
                    new StringBuilder("Prefetch failed with unexpected error: ").append(e2.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @UiThread
    public void n() {
        a(false);
    }

    private void a(@NonNull final String str, final WeakReference<b> weakReference) {
        this.r.post(new Runnable() { // from class: com.inmobi.ads.j.8
            @Override // java.lang.Runnable
            public final void run() {
                j.this.a = 3;
                j.this.b(str);
                if (j.this.v) {
                    String unused = j.x;
                    return;
                }
                b bVar = (b) weakReference.get();
                if (bVar != null) {
                    if (SchemaSymbols.ATTVAL_INT.equals(j.this.b())) {
                        j.this.a(bVar, "AVFB", "");
                        bVar.b();
                        return;
                    } else {
                        bVar.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                        return;
                    }
                }
                j.this.g();
            }
        });
    }

    final void a(b bVar, @NonNull final String str, @Nullable Runnable runnable, @Nullable Looper looper) {
        if ("html".equals(this.l)) {
            this.r.post(new Runnable() { // from class: com.inmobi.ads.j.10
                @Override // java.lang.Runnable
                public final void run() {
                    j.this.j().a(str);
                    j.e(j.this);
                }
            });
            return;
        }
        if ("inmobiJson".equals(this.l)) {
            final WeakReference<b> weakReference = new WeakReference<>(bVar);
            try {
                this.F = SystemClock.elapsedRealtime();
                ak akVar = new ak(d(), new JSONObject(this.f), this.e, this.i);
                if (akVar.c() && a() != null) {
                    ad adVarA = ad.b.a(a(), new AdContainer.RenderingProperties(d()), akVar, this.j, this.k, this.I, this.e);
                    adVarA.a(new ad.c() { // from class: com.inmobi.ads.j.9
                        @Override // com.inmobi.ads.ad.c
                        public final void a() {
                            if (!j.this.v) {
                                b bVar2 = (b) weakReference.get();
                                if (bVar2 != null) {
                                    j.this.a(bVar2, "AVFB", "");
                                    bVar2.b();
                                } else {
                                    j.this.g();
                                }
                            }
                        }

                        @Override // com.inmobi.ads.ad.c
                        public final void b() {
                            j.this.d("AdRendered");
                            if (!j.this.v) {
                                j.this.r.post(new Runnable() { // from class: com.inmobi.ads.j.9.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        j.this.b((b) weakReference.get());
                                    }
                                });
                            }
                        }

                        @Override // com.inmobi.ads.ad.c
                        public final void c() {
                            if (!j.this.v) {
                                b bVar2 = (b) weakReference.get();
                                if (bVar2 != null) {
                                    bVar2.c();
                                } else {
                                    j.this.g();
                                }
                            }
                        }

                        @Override // com.inmobi.ads.ad.c
                        public final void d() {
                            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "Successfully impressed ad for placement id: " + j.this.b);
                            if (!j.this.v) {
                                b bVar2 = (b) weakReference.get();
                                if (bVar2 != null) {
                                    bVar2.g();
                                } else {
                                    j.this.g();
                                }
                            }
                        }

                        @Override // com.inmobi.ads.ad.c
                        public final void e() {
                            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "Ad interaction for placement id: " + j.this.b);
                            if (!j.this.v) {
                                b bVar2 = (b) weakReference.get();
                                if (bVar2 != null) {
                                    bVar2.a(new HashMap());
                                } else {
                                    j.this.g();
                                }
                            }
                        }

                        @Override // com.inmobi.ads.ad.c
                        public final void f() {
                            if (!j.this.v) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "Ad dismissed for placement id: " + j.this.b);
                                j.this.r.post(new Runnable() { // from class: com.inmobi.ads.j.9.2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        j.this.c((b) weakReference.get());
                                    }
                                });
                            }
                        }

                        @Override // com.inmobi.ads.ad.c
                        public final void a(Map<String, String> map) {
                            if (!j.this.v) {
                                b bVar2 = (b) weakReference.get();
                                if (bVar2 != null) {
                                    bVar2.b(new HashMap(map));
                                } else {
                                    j.this.g();
                                }
                            }
                        }

                        @Override // com.inmobi.ads.ad.c
                        public final void g() {
                            if (!j.this.v) {
                                b bVar2 = (b) weakReference.get();
                                if (bVar2 != null) {
                                    bVar2.f();
                                } else {
                                    j.this.g();
                                }
                            }
                        }

                        @Override // com.inmobi.ads.ad.c
                        public final void h() {
                            if (!j.this.v) {
                                b bVar2 = (b) weakReference.get();
                                if (bVar2 != null) {
                                    bVar2.h();
                                } else {
                                    j.this.g();
                                }
                            }
                        }

                        @Override // com.inmobi.ads.ad.c
                        public final void a(String str2, String str3, Map<String, Object> map) {
                            j.this.c(str2, str3, map);
                        }

                        @Override // com.inmobi.ads.ad.c
                        public final void i() {
                            if (!j.this.v) {
                                b bVar2 = (b) weakReference.get();
                                if (bVar2 != null) {
                                    bVar2.j();
                                } else {
                                    j.this.g();
                                }
                            }
                        }
                    });
                    this.n = adVarA;
                    if (runnable != null && looper != null) {
                        new Handler(looper).post(runnable);
                    }
                } else {
                    a("DataModelValidationFailed", weakReference);
                }
            } catch (JSONException e) {
                a("InternalError", weakReference);
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            } catch (Exception e2) {
                new StringBuilder("Encountered unexpected error in loading ad markup into container: ").append(e2.getMessage());
                a("InternalError", weakReference);
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            }
        }
    }

    void b(b bVar) {
    }

    void c(b bVar) {
    }

    final void q() {
        AdContainer adContainerI = i();
        if (adContainerI != null) {
            adContainerI.a(2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i J() {
        i iVar = new i();
        iVar.e = this.c;
        iVar.g = this.d;
        iVar.d = this.b;
        iVar.h = b();
        iVar.j = this.e.a(b());
        iVar.k = e();
        iVar.i = "sdkJson";
        iVar.a = this.e.e;
        iVar.c = this.e.i;
        iVar.b = this.e.g;
        iVar.f = c();
        iVar.m = k();
        iVar.n = K();
        iVar.l = new com.inmobi.commons.core.utilities.uid.d(this.e.s.a);
        return iVar;
    }

    @UiThread
    protected void r() {
        if (!this.v) {
            this.v = true;
            this.j = null;
            this.z = 0L;
            this.A = -1L;
            this.I.clear();
            AdContainer adContainerI = i();
            if (adContainerI != null) {
                adContainerI.destroy();
            }
            this.a = 0;
            this.l = "unknown";
            this.L = false;
            this.t = null;
            this.s = false;
            this.u = false;
            this.w = "";
            this.g = new JSONObject();
        }
    }

    protected void t() {
    }

    protected void v() {
        b("RenderFailed");
    }

    final void y() {
        this.D.removeMessages(0);
    }

    final void z() {
        this.r.post(new Runnable() { // from class: com.inmobi.ads.j.12
            @Override // java.lang.Runnable
            public final void run() {
                j.this.A();
            }
        });
    }

    protected void A() {
        b("RenderTimeOut");
        if (this.a != 2) {
            return;
        }
        this.a = 3;
        if (f() != null) {
            f().a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    final void a(String str) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.ERROR_CODE_KEY, str);
        c(CampaignUnit.JSON_KEY_ADS, "AdLoadRejected", map);
    }

    final void B() {
        HashMap map = new HashMap();
        map.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - this.F));
        c(CampaignUnit.JSON_KEY_ADS, "AdLoadSuccessful", map);
    }

    final void b(String str) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.ERROR_CODE_KEY, str);
        map.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - this.F));
        c(CampaignUnit.JSON_KEY_ADS, "AdLoadFailed", map);
    }

    final void c(String str) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.ERROR_CODE_KEY, str);
        c(CampaignUnit.JSON_KEY_ADS, "AdPrefetchRejected", map);
    }

    final void a(b bVar, String str, String str2) {
        if (bVar != null && bVar.i()) {
            new StringBuilder().append(str).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(str2);
            com.inmobi.ads.b bVar2 = this.e;
            com.inmobi.ads.b.a aVar = bVar2.k.get(b() + "Dict");
            if (aVar == null) {
                aVar = bVar2.j;
            }
            if (aVar.h) {
                String str3 = "";
                if (this.k != null) {
                    str3 = this.k;
                }
                final com.inmobi.commons.core.f.b bVar3 = new com.inmobi.commons.core.f.b(UUID.randomUUID().toString(), this.l, str, this.b, str3, str2, com.inmobi.commons.core.utilities.b.b.a(K()).get("d-nettype-raw"), b(), System.currentTimeMillis());
                final com.inmobi.a.a aVarA = com.inmobi.a.a.a();
                if (!aVarA.c.b(bVar3.j).h) {
                    return;
                }
                inMobiThreadBridge.executorExecute(aVarA.a, new Runnable() { // from class: com.inmobi.a.a.1
                    final /* synthetic */ b a;

                    public AnonymousClass1() {
                        bVar = bVar3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        e.c();
                        if (e.d() == 0) {
                            String unused = a.e;
                        } else {
                            a.a(a.this, bVar);
                            a.a(a.this, bVar.j);
                        }
                    }
                });
            }
        }
    }

    private boolean K() {
        return this.e.m.l && com.inmobi.commons.a.a.d();
    }

    /* JADX INFO: compiled from: AdUnit.java */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a extends Handler {
        private WeakReference<j> a;

        a(j jVar) {
            super(Looper.getMainLooper());
            this.a = new WeakReference<>(jVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            j jVar = this.a == null ? null : this.a.get();
            if (jVar != null) {
                Bundle data = message.getData();
                long j = data.getLong("placementId");
                switch (message.what) {
                    case 1:
                        jVar.a(j, data.getBoolean("adAvailable"), (com.inmobi.ads.a) message.obj);
                        break;
                    case 2:
                        jVar.c(j, (com.inmobi.ads.a) message.obj);
                        break;
                    case 4:
                        jVar.b(j, data.getBoolean("assetAvailable"));
                        break;
                    case 11:
                        jVar.t();
                        break;
                    case 12:
                        jVar.v();
                        break;
                    case 13:
                        jVar.b((InMobiAdRequestStatus) message.obj);
                        break;
                    case 14:
                        jVar.C();
                        break;
                }
            }
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public final void b(String str, String str2, Map<String, Object> map) {
        c(str, str2, map);
    }

    @Override // com.inmobi.ads.bi.a, com.inmobi.ads.h.a
    public final void a(String str, String str2, Map<String, Object> map) {
        c(str, str2, map);
    }

    final void d(String str) {
        c(CampaignUnit.JSON_KEY_ADS, str, new HashMap());
    }

    final void c(String str, String str2, Map<String, Object> map) {
        String str3;
        HashMap map2 = new HashMap();
        map2.put("type", b());
        map2.put("plId", Long.valueOf(this.b));
        map2.put("impId", this.j);
        map2.put("isPreloaded", this.m ? "1" : "0");
        switch (com.inmobi.commons.core.utilities.b.b.a()) {
            case 0:
                str3 = "carrier";
                break;
            case 1:
                str3 = "wifi";
                break;
            default:
                str3 = "NIL";
                break;
        }
        map2.put("networkType", str3);
        if (map.get("clientRequestId") == null) {
            map2.put("clientRequestId", this.k);
        }
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        try {
            com.inmobi.commons.core.e.b.a();
            com.inmobi.commons.core.e.b.a(str, str2, map2);
        } catch (Exception e) {
            new StringBuilder("Error in submitting telemetry event : (").append(e.getMessage()).append(")");
        }
    }

    final void c(@NonNull com.inmobi.ads.a aVar) {
        if (aVar instanceof az) {
            az azVar = (az) aVar;
            Context contextA = a();
            boolean z = this.e.o.j;
            for (bm bmVar : this.I) {
                if (z && 3 == bmVar.a && "video" == bmVar.b.get(VastResourceXmlManager.CREATIVE_TYPE)) {
                    try {
                        bb bbVar = (bb) new ak(d(), new JSONObject(this.f), this.e, new bt(azVar.i, azVar.j, azVar.k, azVar.f(), azVar.g(), this.e.q)).c("VIDEO").get(0);
                        if (contextA != null) {
                            HashSet hashSet = new HashSet();
                            for (NativeTracker nativeTracker : bbVar.u) {
                                if (NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_IAS == nativeTracker.b) {
                                    hashSet.add(a(nativeTracker.a, nativeTracker.c));
                                }
                            }
                            if (hashSet.size() != 0) {
                                bmVar.b.put("avidAdSession", r.a(contextA, hashSet));
                                bmVar.b.put("deferred", true);
                            }
                        }
                    } catch (Exception e) {
                        new StringBuilder("Setting up impression tracking for AVID encountered an unexpected error: ").append(e.getMessage());
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                    }
                }
            }
        }
    }

    @Nullable
    private static String a(String str, Map<String, String> map) {
        if (map != null && str != null) {
            for (String str2 : map.keySet()) {
                str = str.replace(str2, map.get(str2));
            }
        }
        return str;
    }

    /* JADX INFO: compiled from: AdUnit.java */
    /* JADX INFO: loaded from: classes4.dex */
    static class c {
        /* JADX WARN: Code duplicated, block: B:10:0x0034 A[Catch: Exception -> 0x006b, LOOP:0: B:9:0x0032->B:10:0x0034, LOOP_END, TryCatch #0 {Exception -> 0x006b, blocks: (B:4:0x0008, B:6:0x000f, B:8:0x002e, B:10:0x0034, B:12:0x0053, B:13:0x0057, B:15:0x005d), top: B:20:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:12:0x0053 A[Catch: Exception -> 0x006b, TryCatch #0 {Exception -> 0x006b, blocks: (B:4:0x0008, B:6:0x000f, B:8:0x002e, B:10:0x0034, B:12:0x0053, B:13:0x0057, B:15:0x005d), top: B:20:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:15:0x005d A[Catch: Exception -> 0x006b, LOOP:1: B:13:0x0057->B:15:0x005d, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x006b, blocks: (B:4:0x0008, B:6:0x000f, B:8:0x002e, B:10:0x0034, B:12:0x0053, B:13:0x0057, B:15:0x005d), top: B:20:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:8:0x002e A[Catch: Exception -> 0x006b, TryCatch #0 {Exception -> 0x006b, blocks: (B:4:0x0008, B:6:0x000f, B:8:0x002e, B:10:0x0034, B:12:0x0053, B:13:0x0057, B:15:0x005d), top: B:20:0x0008 }] */
        @NonNull
        static HashMap<String, String> a(@NonNull String str, @NonNull String str2, JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject) {
            Iterator<String> itKeys;
            int length;
            HashMap<String, String> map = new HashMap<>();
            if (jSONArray != null) {
                try {
                    int length2 = jSONArray.length();
                    for (int i = 0; i < length2; i++) {
                        map.put(str + (i + 1), jSONArray.getString(i));
                    }
                    if (jSONArray2 != null) {
                        length = jSONArray2.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            map.put(str2 + (i2 + 1), jSONArray2.getString(i2));
                        }
                    }
                    if (jSONObject != null) {
                        itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObject.optString(next));
                        }
                    }
                } catch (Exception e) {
                    String unused = j.x;
                    new StringBuilder("Exception while parsing map details for Moat : ").append(e.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                }
            } else {
                if (jSONArray2 != null) {
                    length = jSONArray2.length();
                    while (i2 < length) {
                        map.put(str2 + (i2 + 1), jSONArray2.getString(i2));
                    }
                }
                if (jSONObject != null) {
                    itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next2 = itKeys.next();
                        map.put(next2, jSONObject.optString(next2));
                    }
                }
            }
            return map;
        }

        @Nullable
        static Map<String, Object> a(@NonNull JSONArray jSONArray) {
            JSONObject jSONObject;
            int i = 0;
            try {
                int length = jSONArray.length();
                while (true) {
                    if (i >= length) {
                        jSONObject = null;
                        break;
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (!jSONObject2.has("moat")) {
                        i++;
                    } else {
                        jSONObject = jSONObject2.getJSONObject("moat");
                        break;
                    }
                }
                if (jSONObject == null) {
                    return null;
                }
                HashMap map = new HashMap();
                map.put("enabled", Boolean.valueOf(jSONObject.getBoolean("enabled")));
                map.put("instrumentVideo", Boolean.valueOf(jSONObject.optBoolean("instrumentVideo", false)));
                map.put(TJAdUnitConstants.String.PARTNER_CODE, jSONObject.optString(TJAdUnitConstants.String.PARTNER_CODE, null));
                map.put("clientLevels", jSONObject.optJSONArray("clientLevels"));
                map.put("clientSlicers", jSONObject.optJSONArray("clientSlicers"));
                map.put("zMoatExtras", jSONObject.optJSONObject("zMoatExtras"));
                return map;
            } catch (JSONException e) {
                String unused = j.x;
                new StringBuilder("Exception while parsing MoatParams from response : ").append(e.getMessage());
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                return null;
            }
        }
    }

    @Override // com.inmobi.ads.bi.a
    public final void a(long j) {
        d("AdPrefetchSuccessful");
        if (!this.v && a() != null && this.G != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 14;
            Bundle bundle = new Bundle();
            bundle.putLong("placementId", j);
            messageObtain.setData(bundle);
            this.G.sendMessage(messageObtain);
        }
    }

    @Override // com.inmobi.ads.bi.a
    public final void b(long j, InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST.equals(inMobiAdRequestStatus.getStatusCode())) {
            c("EarlyRefreshRequest");
        } else if (InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE.equals(inMobiAdRequestStatus.getStatusCode())) {
            c("NetworkUnreachable");
        } else {
            d("AdPrefetchFailed");
        }
        if (!this.v && a() != null && this.G != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 13;
            messageObtain.obj = inMobiAdRequestStatus;
            Bundle bundle = new Bundle();
            bundle.putLong("placementId", j);
            messageObtain.setData(bundle);
            this.G.sendMessage(messageObtain);
        }
    }

    public void C() {
        if (1 == this.a && this.p != null) {
            this.p.a(this);
        }
    }

    public void b(InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (1 == this.a && this.p != null) {
            this.p.a(this, inMobiAdRequestStatus);
        }
    }

    @Override // com.inmobi.rendering.a
    public final void e(final String str) {
        inMobiThreadBridge.executorExecute(this.o, new Runnable() { // from class: com.inmobi.ads.j.2
            @Override // java.lang.Runnable
            public final void run() {
                int iB = 0;
                if (j.this.j == null || str == null) {
                    String unused = j.x;
                    return;
                }
                com.inmobi.ads.c.a();
                String str2 = j.this.j;
                String str3 = str;
                com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
                com.inmobi.ads.a aVarB = com.inmobi.ads.c.b(str2);
                if (aVarB != null) {
                    aVarB.g = str3;
                    iB = bVarA.b(AppleConstantsExtended.kEventSmsOpenedAd, aVarB.a(), "imp_id=?", new String[]{str2});
                }
                String unused2 = j.x;
                new StringBuilder("Updated ").append(iB).append("for blob ").append(str);
            }
        });
    }

    @Override // com.inmobi.rendering.a
    public final void a(final String str, final String str2, @NonNull final com.inmobi.rendering.b bVar) {
        inMobiThreadBridge.executorExecute(this.o, new Runnable() { // from class: com.inmobi.ads.j.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (j.this.j == null) {
                        String unused = j.x;
                        bVar.a(str, str2, "");
                    } else {
                        com.inmobi.ads.c.a();
                        com.inmobi.ads.a aVarB = com.inmobi.ads.c.b(j.this.j);
                        if (aVarB == null) {
                            String unused2 = j.x;
                            bVar.a(str, str2, "");
                        } else {
                            bVar.a(str, str2, aVarB.g);
                            String unused3 = j.x;
                        }
                    }
                } catch (Exception e) {
                    String unused4 = j.x;
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                }
            }
        });
    }

    final void D() {
        inMobiThreadBridge.executorExecute(this.o, new Runnable() { // from class: com.inmobi.ads.j.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    final ak akVar = new ak(j.this.d(), new JSONObject(j.this.f), j.this.e, null);
                    j.this.r.post(new Runnable() { // from class: com.inmobi.ads.j.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                bc bcVar = akVar.k;
                                if (bcVar != null) {
                                    j.this.t = new RenderView(j.this.a(), new AdContainer.RenderingProperties(j.this.d()), j.this.I, j.this.j);
                                    j.this.t.a(j.this.M, j.this.e);
                                    j.this.t.j = true;
                                    j.this.t.setBlobProvider(j.this);
                                    j.this.t.setIsPreload(true);
                                    if (j.this.q == 0) {
                                        j.this.a(true, j.this.t);
                                    }
                                    if ("URL".equals(bcVar.z)) {
                                        j.this.t.b((String) bcVar.e);
                                    } else {
                                        j.this.t.a((String) bcVar.e);
                                    }
                                }
                                j.e(j.this);
                            } catch (Exception e) {
                                String unused = j.x;
                                j.this.a = 3;
                                j.this.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false);
                                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                            }
                        }
                    });
                } catch (Exception e) {
                    String unused = j.x;
                    j.this.r.post(new Runnable() { // from class: com.inmobi.ads.j.4.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            j.this.a = 3;
                            j.this.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false);
                        }
                    });
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                }
            }
        });
    }

    @UiThread
    final void E() {
        if (this.s && this.u && this.L) {
            y();
            F();
        }
    }

    void F() {
    }

    void G() {
    }

    @Nullable
    final AdContainer i() {
        int i = this.a;
        switch (this.l) {
            case "html":
                if (i == 0 || 1 == i || 3 == i) {
                    return null;
                }
                return j();
            case "inmobiJson":
                if (i == 0 || 1 == i || 3 == i || 2 == i) {
                    return null;
                }
                return this.n;
            default:
                return null;
        }
    }

    @Override // com.inmobi.ads.h.a
    public final void a(long j, boolean z) {
        if (!this.v && a() != null && this.G != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            Bundle bundle = new Bundle();
            bundle.putLong("placementId", j);
            bundle.putBoolean("assetAvailable", z);
            messageObtain.setData(bundle);
            this.G.sendMessage(messageObtain);
        }
    }

    @Override // com.inmobi.ads.h.a
    public final void b(long j, com.inmobi.ads.a aVar) {
        if (!this.v && a() != null && this.G != null) {
            this.F = SystemClock.elapsedRealtime();
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = aVar;
            Bundle bundle = new Bundle();
            bundle.putLong("placementId", j);
            bundle.putBoolean("adAvailable", true);
            messageObtain.setData(bundle);
            this.G.sendMessage(messageObtain);
        }
    }

    @UiThread
    protected void a(long j, boolean z, com.inmobi.ads.a aVar) {
        if (j == this.b && 1 == this.a && z) {
            this.z = aVar.d;
            this.A = aVar.b();
        }
    }

    @Override // com.inmobi.ads.h.a
    public final void a(long j, com.inmobi.ads.a aVar) {
        if (!this.v && a() != null && this.G != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putLong("placementId", j);
            messageObtain.setData(bundle);
            messageObtain.obj = aVar;
            this.G.sendMessage(messageObtain);
        }
    }

    @UiThread
    protected void c(long j, @NonNull com.inmobi.ads.a aVar) {
        if (j == this.b && this.a == 1) {
            if (a(aVar)) {
                a(f(), "ARF", "");
                this.F = SystemClock.elapsedRealtime();
                this.a = 2;
            } else {
                b("ParsingFailed");
                a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true);
            }
        }
    }

    @Override // com.inmobi.ads.h.a
    public void a(final long j, final InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (!this.v && a() != null && this.G != null) {
            this.r.post(new Runnable() { // from class: com.inmobi.ads.j.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (j == j.this.b) {
                            j.this.a(j.this.f(), "ARN", "");
                            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "Failed to fetch ad for placement id: " + j.this.b + ", reason phrase available in onAdLoadFailed callback.");
                            j.this.a(inMobiAdRequestStatus, true);
                        }
                    } catch (Exception e) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, "[InMobi]", "Unable to load Ad; SDK encountered an unexpected error");
                        String unused = j.x;
                        new StringBuilder("onAdFetchFailed with error: ").append(e.getMessage());
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                    }
                }
            });
        }
    }

    @UiThread
    void a(InMobiAdRequestStatus inMobiAdRequestStatus, boolean z) {
        if (this.a == 1 && z) {
            this.a = 3;
        }
        b bVarF = f();
        if (bVarF != null) {
            bVarF.a(inMobiAdRequestStatus);
        }
        a(inMobiAdRequestStatus);
    }

    final boolean m() {
        if (1 == this.a) {
            b(this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_PENDING));
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "An ad prefetch is already in progress. Please wait for the prefetch to complete before requesting for another ad for placement id: " + this.b);
            return true;
        }
        if (8 == this.a || 7 == this.a) {
            b(this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + this.b);
            return true;
        }
        if (2 == this.a) {
            if ("html".equals(this.l)) {
                b(this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_PENDING));
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "An ad load is already in progress. Please wait for the load to complete before requesting prefetch for another ad for placement id: " + this.b);
                return true;
            }
            if ("inmobiJson".equals(this.l)) {
                a(this.b);
                return true;
            }
        }
        if (5 == this.a || 9 == this.a) {
            a(this.b);
            return true;
        }
        return false;
    }

    protected int o() {
        String strA;
        try {
            this.a = 1;
            com.inmobi.signals.p.a().e();
            com.inmobi.commons.core.utilities.uid.c.a();
            com.inmobi.commons.core.utilities.uid.c.c();
            com.inmobi.commons.core.configs.h hVar = new com.inmobi.commons.core.configs.h();
            com.inmobi.commons.core.configs.b.a().a(hVar, (com.inmobi.commons.core.configs.b.c) null);
            if (!hVar.g) {
                i iVarJ = J();
                this.E = System.currentTimeMillis();
                if (this.G == null) {
                    this.G = new a(this);
                }
                try {
                    h hVar2 = this.h;
                    if (com.inmobi.commons.core.utilities.b.e.b()) {
                        com.inmobi.ads.c.b();
                    }
                    hVar2.c = null;
                    hVar2.d = false;
                    hVar2.c = iVarJ;
                    if (SchemaSymbols.ATTVAL_INT.equals(hVar2.c.h)) {
                        hVar2.b();
                        List<com.inmobi.ads.a> listC = hVar2.b.c(hVar2.c.d, hVar2.c.f, hVar2.c.m, g.a(hVar2.c.g));
                        if (listC.size() == 0) {
                            hVar2.d = false;
                            if (SystemClock.elapsedRealtime() - hVar2.e < ((long) (hVar2.c.b * 1000))) {
                                throw new com.inmobi.ads.a.a("Ignoring request to fetch an ad from the network sooner than the minimum request interval");
                            }
                            if (hVar2.c.a().equals("1")) {
                                strA = hVar2.a(hVar2.c, true);
                            } else {
                                strA = hVar2.a(hVar2.c, false);
                            }
                        } else {
                            hVar2.d = true;
                            String str = listC.get(0).f;
                            if ("INMOBIJSON".equalsIgnoreCase(listC.get(0).d())) {
                                hVar2.a.b(hVar2.c.d, listC.get(0));
                                hVar2.a(listC);
                                strA = str;
                            } else {
                                strA = hVar2.a();
                            }
                        }
                    } else {
                        strA = hVar2.a();
                    }
                    HashMap map = new HashMap();
                    map.put("im-accid", com.inmobi.commons.a.a.e());
                    map.put("isPreloaded", hVar2.c.a());
                    hVar2.a.a(CampaignUnit.JSON_KEY_ADS, "AdCacheAdRequested", map);
                    this.k = strA;
                    a(f(), "VAR", "");
                    if (this.m && !this.h.d) {
                        d("AdPreLoadRequested");
                    }
                } catch (com.inmobi.ads.a.a e) {
                    e.getMessage();
                    if (!this.h.d) {
                        this.r.post(new Runnable() { // from class: com.inmobi.ads.j.11
                            @Override // java.lang.Runnable
                            public final void run() {
                                j.this.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST), true);
                            }
                        });
                    }
                }
                return 0;
            }
            d("LoadAfterMonetizationDisabled");
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, x, "SDK will not perform this load operation as monetization has been disabled. Please contact InMobi for further info.");
            return -1;
        } catch (Exception e2) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Unable to load ad; SDK encountered an unexpected error");
            new StringBuilder("Load failed with unexpected error: ").append(e2.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            return -2;
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public final void s() {
        if (!this.v && a() != null && this.G != null) {
            this.G.sendEmptyMessage(11);
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public final void u() {
        if (!this.v && a() != null && this.G != null) {
            this.G.sendEmptyMessage(12);
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public void a(RenderView renderView) {
        if (this.v || a() == null || this.G == null) {
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public void b(RenderView renderView) {
        if (this.v || a() == null || this.G == null) {
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public final void w() {
        if (this.v || a() == null || this.G == null || 7 != this.a) {
            return;
        }
        this.a = 3;
        a(f(), "AVFB", "");
        if (f() != null) {
            f().b();
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public void c(RenderView renderView) {
        if (this.v || a() == null || this.G == null) {
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public void d(RenderView renderView) {
        if (this.v || a() == null || this.G == null) {
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public final void a(HashMap<Object, Object> map) {
        if (!this.v && a() != null && this.G != null) {
            new StringBuilder("Ad reward action completed. Params:").append(map.toString());
            if (f() != null) {
                f().b(map);
            }
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public final void b(HashMap<Object, Object> map) {
        if (!this.v && a() != null && this.G != null) {
            new StringBuilder("Ad interaction. Params:").append(map.toString());
            d("AdInteracted");
            if (f() != null) {
                f().a(map);
            }
        }
    }

    @Override // com.inmobi.rendering.RenderView.a
    public final void x() {
        if (!this.v && a() != null && this.G != null && f() != null) {
            f().f();
        }
    }

    final void a(boolean z, RenderView renderView) {
        boolean z2 = this.e.o.j;
        for (bm bmVar : this.I) {
            if (z2 && 3 == bmVar.a) {
                try {
                    AbstractAvidAdSession<WebView> abstractAvidAdSessionA = q.a(a(), z, (String) bmVar.b.get(VastResourceXmlManager.CREATIVE_TYPE), renderView);
                    if (abstractAvidAdSessionA != null) {
                        bmVar.b.put("avidAdSession", abstractAvidAdSessionA);
                        bmVar.b.put("deferred", Boolean.valueOf(z));
                    }
                } catch (Exception e) {
                    new StringBuilder("Setting up impression tracking for IAS encountered an unexpected error: ").append(e.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                }
            }
        }
    }

    static /* synthetic */ void I() {
        com.inmobi.commons.core.utilities.uid.c.a();
        com.inmobi.commons.core.utilities.uid.c.c();
    }

    static /* synthetic */ void e(j jVar) {
        jVar.y();
        jVar.D.sendEmptyMessageDelayed(0, jVar.e.m.a * 1000);
    }
}
