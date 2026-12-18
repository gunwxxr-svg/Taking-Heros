package com.inmobi.ads;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.UiThread;
import android.support.v7.widget.RecyclerView;
import com.inmobi.rendering.InMobiAdActivity;
import com.inmobi.rendering.RenderView;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.squareup.picasso.Picasso;
import com.tonyodev.fetch.FetchConst;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: compiled from: InterstitialAdUnit.java */
/* JADX INFO: loaded from: classes2.dex */
class x extends j {
    private static final String y = null;
    private static final String z = null;
    private int A;
    private ArrayList<WeakReference<j.b>> B;
    boolean x;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/x;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/x;-><clinit>()V");
            safedk_x_clinit_ff2b821a0fa864d55edb5fc58df8a354();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/x;-><clinit>()V");
        }
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    /* synthetic */ x(Context context, long j, j.b bVar, byte b2) {
        this(context, j, bVar);
    }

    static /* synthetic */ boolean b(x xVar) throws b, c {
        return xVar.b(false);
    }

    static void safedk_x_clinit_ff2b821a0fa864d55edb5fc58df8a354() {
        y = x.class.getSimpleName();
        z = InMobiInterstitial.class.getSimpleName();
    }

    /* JADX INFO: compiled from: InterstitialAdUnit.java */
    /* JADX INFO: loaded from: classes3.dex */
    static final class a {
        static final Map<bf, x> a = null;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/x$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/x$a;-><clinit>()V");
                safedk_x$a_clinit_eceb1d8e4bc2b485c732ea381c8ae81c();
                startTimeStats.stopMeasure("Lcom/inmobi/ads/x$a;-><clinit>()V");
            }
        }

        static void safedk_x$a_clinit_eceb1d8e4bc2b485c732ea381c8ae81c() {
            a = new HashMap();
        }

        @NonNull
        static x a(Context context, bf bfVar, j.b bVar) {
            long j = bfVar.a;
            x xVar = a.get(bfVar);
            if (xVar != null) {
                if (xVar.h()) {
                    String unused = x.y;
                    new StringBuilder("Found expired adUnit for placement(").append(j).append("), thus clearing it.");
                    xVar.r();
                }
                xVar.a(context);
                if (bVar != null) {
                    xVar.a(bVar);
                    return xVar;
                }
                return xVar;
            }
            x xVar2 = new x(context, j, bVar, (byte) 0);
            a.put(bfVar, xVar2);
            return xVar2;
        }
    }

    private x(Context context, long j, j.b bVar) {
        super(context, j, bVar);
        this.A = 0;
        this.x = false;
        this.B = new ArrayList<>(1);
    }

    @Override // com.inmobi.ads.j
    @NonNull
    protected final RenderView j() {
        RenderView renderViewJ = super.j();
        if (this.x) {
            renderViewJ.a();
        }
        return renderViewJ;
    }

    @Override // com.inmobi.ads.j
    public final void l() {
    }

    @UiThread
    public final void d(j.b bVar) {
        boolean z2 = true;
        try {
            RecyclerView.class.getName();
            Picasso.class.getName();
            this.v = false;
            if (bVar == null) {
                g();
                return;
            }
            if (-1 == f(bVar)) {
                this.B.add(new WeakReference<>(bVar));
                if (!com.inmobi.commons.core.utilities.d.a()) {
                    a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true);
                    return;
                }
                switch (this.a) {
                    case 1:
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, z, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + this.b);
                        break;
                    case 2:
                        if ("html".equals(this.l)) {
                            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, z, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + this.b);
                        } else if (bVar != null) {
                            bVar.a(true);
                        }
                        break;
                    case 3:
                    case 5:
                    case 6:
                    default:
                        z2 = false;
                        break;
                    case 4:
                        if (bVar != null) {
                            bVar.a(true);
                        }
                        break;
                    case 7:
                    case 8:
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, z, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + this.b);
                        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE);
                        a(inMobiAdRequestStatus);
                        int iF = f(bVar);
                        if (iF != -1) {
                            this.B.remove(iF);
                        }
                        if (bVar != null) {
                            bVar.a(inMobiAdRequestStatus);
                        }
                        break;
                }
                if (z2) {
                    d("AdLoadRequested");
                    return;
                } else {
                    super.l();
                    return;
                }
            }
            a(bVar, "ART", "LoadInProgress");
        } catch (NoClassDefFoundError e) {
            a("MissingDependency");
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true);
        }
    }

    @UiThread
    private int f(j.b bVar) {
        j.b bVar2;
        int i = -1;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 < this.B.size()) {
                WeakReference<j.b> weakReference = this.B.get(i3);
                if (weakReference != null && (bVar2 = weakReference.get()) != null && bVar2.equals(bVar)) {
                    i = i3;
                }
                i2 = i3 + 1;
            } else {
                return i;
            }
        }
    }

    @Override // com.inmobi.ads.j
    protected final boolean p() {
        return false;
    }

    private boolean M() {
        boolean z2 = true;
        try {
            if ("html".equals(this.l)) {
                if (!h()) {
                    N();
                    z2 = false;
                } else {
                    super.r();
                }
            } else {
                b(true);
                N();
                z2 = false;
            }
        } catch (b e) {
        } catch (c e2) {
        }
        return z2;
    }

    private void N() {
        this.r.post(new Runnable() { // from class: com.inmobi.ads.x.1
            @Override // java.lang.Runnable
            public final void run() {
                int i = 0;
                while (true) {
                    int i2 = i;
                    if (i2 >= x.this.B.size()) {
                        x.this.B.clear();
                        return;
                    }
                    j.b bVar = (j.b) ((WeakReference) x.this.B.get(i2)).get();
                    if (bVar == null) {
                        x.this.g();
                    } else {
                        x.this.a(bVar, "VAR", "");
                        x.this.a(bVar, "ARF", "");
                        bVar.a(true);
                        bVar.a();
                        bVar.a(x.this);
                    }
                    i = i2 + 1;
                }
            }
        });
    }

    @Override // com.inmobi.ads.j
    protected final Map<String, String> e() {
        HashMap map = new HashMap();
        map.put("preload-request", this.m ? "1" : "0");
        return map;
    }

    @Override // com.inmobi.ads.j
    public final boolean a(com.inmobi.ads.a aVar) {
        if (!super.a(aVar)) {
            b(aVar);
            return false;
        }
        if (aVar instanceof az) {
            az azVar = (az) aVar;
            com.inmobi.ads.cache.d.a();
            com.inmobi.ads.cache.a aVarB = com.inmobi.ads.cache.d.b(azVar.i);
            if (aVarB == null || !aVarB.a()) {
                return false;
            }
            this.i = new bt(aVarB.e, azVar.j, azVar.k, azVar.f(), azVar.g(), this.e.q);
        }
        return true;
    }

    @Override // com.inmobi.ads.j
    protected final void r() {
        super.r();
    }

    final void e(j.b bVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (bVar == null) {
                g();
                return;
            }
            if (!J()) {
                a(bVar, "AVRR", "");
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, y, "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
                HashMap map = new HashMap();
                map.put(IronSourceConstants.ERROR_CODE_KEY, "ShowIntBeforeReady");
                c(CampaignUnit.JSON_KEY_ADS, "AdShowFailed", map);
                bVar.b();
                return;
            }
            if (com.inmobi.commons.core.utilities.b.e.e()) {
                a(bVar);
                this.a = 7;
                if ("html".equals(this.l)) {
                    AdContainer adContainerI = i();
                    if (h()) {
                        h(bVar);
                        if (adContainerI != null) {
                            adContainerI.destroy();
                            return;
                        }
                        return;
                    }
                    g(bVar);
                    return;
                }
                final WeakReference weakReference = new WeakReference(bVar);
                inMobiThreadBridge.executorExecute(this.o, new Runnable() { // from class: com.inmobi.ads.x.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        final j.b bVar2 = (j.b) weakReference.get();
                        if (bVar2 != null) {
                            try {
                                if (x.b(x.this)) {
                                    x.this.a(bVar2, x.this.f, new Runnable() { // from class: com.inmobi.ads.x.2.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            AdContainer adContainerI2 = x.this.i();
                                            RenderView renderView = x.this.t;
                                            if (renderView != null) {
                                                if (!(adContainerI2 instanceof ad)) {
                                                    x.this.h(bVar2);
                                                } else {
                                                    ((ad) adContainerI2).t = renderView;
                                                    ((ad) adContainerI2).v = x.this.q;
                                                }
                                            }
                                            x.this.g(bVar2);
                                        }
                                    }, Looper.getMainLooper());
                                } else {
                                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.class.getSimpleName(), "Unable to Show Ad, canShowAd Failed");
                                    x.this.h(bVar2);
                                }
                            } catch (b e) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.class.getSimpleName(), e.getMessage());
                                x.this.h(bVar2);
                            } catch (c e2) {
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.class.getSimpleName(), e2.getMessage());
                                x.this.h(bVar2);
                            }
                        }
                    }
                });
                return;
            }
            super.r();
            bVar.b();
            return;
        }
        a(bVar, "AVRR", "");
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.class.getSimpleName(), "Please ensure that you call show() on the UI thread");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UiThread
    public void g(j.b bVar) {
        d("ShowInt");
        boolean zO = O();
        if (bVar == null) {
            g();
        }
        if (zO) {
            bVar.c();
            return;
        }
        this.a = 3;
        a(bVar, "AVRR", "");
        bVar.b();
    }

    private boolean O() {
        try {
            new StringBuilder(">>> Starting ").append(InMobiAdActivity.class.getSimpleName()).append(" to display interstitial ad ...");
            AdContainer adContainerI = i();
            if (adContainerI == null || "unknown".equals(adContainerI.getMarkupType())) {
                return false;
            }
            int iA = InMobiAdActivity.a(adContainerI);
            Intent intent = new Intent(a(), (Class<?>) InMobiAdActivity.class);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", iA);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", "html".equals(this.l) ? 200 : FetchConst.NETWORK_WIFI);
            safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, "com.inmobi.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
            com.inmobi.commons.a.a.a(a(), intent);
            return true;
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.class.getSimpleName(), "Cannot show ad; SDK encountered an unexpected error");
            new StringBuilder("Encountered unexpected error while showing ad: ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return false;
        }
    }

    @Override // com.inmobi.ads.j
    protected final String b() {
        return SchemaSymbols.ATTVAL_INT;
    }

    @Override // com.inmobi.ads.j
    protected final String c() {
        return null;
    }

    @Override // com.inmobi.ads.j
    protected final AdContainer.RenderingProperties.PlacementType d() {
        return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN;
    }

    @Override // com.inmobi.ads.j, com.inmobi.ads.h.a
    public final void a(final long j, final InMobiAdRequestStatus inMobiAdRequestStatus) {
        this.r.post(new Runnable() { // from class: com.inmobi.ads.x.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (j == x.this.b) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, x.z, "Failed to fetch ad for placement id: " + j + ", reason phrase available in onAdLoadFailed callback.");
                        for (int i = 0; i < x.this.B.size(); i++) {
                            j.b bVar = (j.b) ((WeakReference) x.this.B.get(i)).get();
                            if (bVar != null) {
                                if (i < x.this.B.size() - 1) {
                                    x.this.a(bVar, "VAR", "");
                                }
                                x.this.a(bVar, "ARN", "");
                            } else {
                                x.this.g();
                            }
                        }
                        x.this.a(inMobiAdRequestStatus, true);
                    }
                } catch (Exception e) {
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, "[InMobi]", "Unable to load Ad; SDK encountered an unexpected error");
                    String unused = x.y;
                    new StringBuilder("onAdFetchFailed with error: ").append(e.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                }
            }
        });
    }

    @Override // com.inmobi.ads.j
    @UiThread
    public final void c(long j, @NonNull com.inmobi.ads.a aVar) {
        try {
            super.c(j, aVar);
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, z, "Interstitial ad successfully fetched for placement id: " + this.b);
            if (j == this.b && this.a == 2) {
                a(true, j());
                try {
                    a(null, this.f, null, null);
                } catch (Exception e) {
                    y();
                    a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false);
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.class.getSimpleName(), "Unable to load ad; SDK encountered an internal error");
                    new StringBuilder("Loading ad markup into container encountered an unexpected error: ").append(e.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                }
            }
        } catch (Exception e2) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, z, "Unable to load ad; SDK encountered an internal error");
            new StringBuilder("Handling ad fetch successful encountered an unexpected error: ").append(e2.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
        }
    }

    @Override // com.inmobi.ads.j
    @UiThread
    public final void a(long j, boolean z2, com.inmobi.ads.a aVar) {
        try {
            super.a(j, z2, aVar);
            if (j == this.b) {
                if (1 != this.a || !z2) {
                    if (4 != this.a && 5 != this.a && 2 != this.a) {
                        return;
                    }
                    this.a = 0;
                    Iterator<WeakReference<j.b>> it = this.B.iterator();
                    while (it.hasNext()) {
                        j.b bVar = it.next().get();
                        if (bVar != null) {
                            bVar.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE));
                        } else {
                            g();
                        }
                        this.B.clear();
                    }
                    return;
                }
                this.a = 2;
                if (super.a(aVar)) {
                    a(f(), "ARF", "");
                    c(aVar);
                    if (aVar.h) {
                        this.s = true;
                        D();
                        return;
                    }
                    Iterator<WeakReference<j.b>> it2 = this.B.iterator();
                    while (it2.hasNext()) {
                        j.b bVar2 = it2.next().get();
                        if (bVar2 != null) {
                            bVar2.a(true);
                        } else {
                            g();
                        }
                    }
                    return;
                }
                Iterator<WeakReference<j.b>> it3 = this.B.iterator();
                while (it3.hasNext()) {
                    j.b bVar3 = it3.next().get();
                    if (bVar3 != null) {
                        bVar3.a(false);
                    } else {
                        g();
                    }
                }
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiInterstitial.class.getSimpleName(), "Unable to load ad; SDK encountered an internal error");
            new StringBuilder("Handling ad availability change event encountered an unexpected error: ").append(e.getMessage());
        }
    }

    @Override // com.inmobi.ads.j
    @UiThread
    public final void b(long j, boolean z2) {
        super.b(j, z2);
        if (!z2) {
            if (j == this.b) {
                if (2 != this.a && 5 != this.a) {
                    return;
                }
                this.a = 0;
                a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), false);
                return;
            }
            return;
        }
        if (j == this.b && 2 == this.a) {
            if (!this.s) {
                F();
            } else {
                this.u = true;
                E();
            }
        }
    }

    @Override // com.inmobi.ads.j
    final void F() {
        B();
        this.a = 5;
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.B.size()) {
                j.b bVar = this.B.get(i2).get();
                if (bVar == null) {
                    g();
                } else {
                    if (i2 < this.B.size() - 1) {
                        a(bVar, "VAR", "");
                        a(bVar, "ARF", "");
                    }
                    bVar.a(this);
                }
                i = i2 + 1;
            } else {
                this.B.clear();
                return;
            }
        }
    }

    @Override // com.inmobi.ads.j
    public final void t() {
        super.t();
        if (this.a == 4) {
            y();
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, z, "Successfully loaded Interstitial ad markup in the WebView for placement id: " + this.b);
            q();
            F();
        }
    }

    @Override // com.inmobi.ads.j, com.inmobi.rendering.RenderView.a
    public final void a(RenderView renderView) {
        super.a(renderView);
        if (this.a != 2) {
            return;
        }
        this.a = 4;
        G();
    }

    @Override // com.inmobi.ads.j
    public final void v() {
        super.v();
        if (this.a == 4) {
            y();
            this.a = 3;
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, z, "Failed to load the Interstitial markup in the WebView for placement id: " + this.b);
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false);
        }
    }

    @Override // com.inmobi.ads.j, com.inmobi.rendering.RenderView.a
    public final synchronized void c(RenderView renderView) {
        super.c(renderView);
        b(f());
    }

    @Override // com.inmobi.ads.j, com.inmobi.rendering.RenderView.a
    public final synchronized void d(RenderView renderView) {
        super.d(renderView);
        c(f());
    }

    @Override // com.inmobi.ads.j
    public final void A() {
        b("RenderTimeOut");
        if (this.j != null) {
            this.h.a(this.j);
        }
        if (4 != this.a && 2 != this.a) {
            return;
        }
        this.a = 3;
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, y, "Failed to load the Interstitial markup in the webview due to time out for placement id: " + this.b);
        a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), false);
    }

    @Override // com.inmobi.ads.j
    final void G() {
        Iterator<WeakReference<j.b>> it = this.B.iterator();
        while (it.hasNext()) {
            j.b bVar = it.next().get();
            if (bVar != null) {
                bVar.a(true);
            } else {
                g();
            }
        }
    }

    /* JADX INFO: compiled from: InterstitialAdUnit.java */
    /* JADX INFO: loaded from: classes3.dex */
    private final class b extends Exception {
        final /* synthetic */ x a;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(x xVar, String str) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/x$b;-><init>(Lcom/inmobi/ads/x;Ljava/lang/String;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(xVar, str, startTimeStats);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/x$b;-><init>(Lcom/inmobi/ads/x;Ljava/lang/String;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private b(x p1, String p2, StartTimeStats p3) {
            super("SafeDK: SDK com.inmobi has been disabled");
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/x$b;-><init>(Lcom/inmobi/ads/x;Ljava/lang/String;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/x$b;-><init>(Lcom/inmobi/ads/x;Ljava/lang/String;)V")) {
            } else {
                this.a = p1;
                super(p2);
            }
        }
    }

    /* JADX INFO: compiled from: InterstitialAdUnit.java */
    /* JADX INFO: loaded from: classes3.dex */
    private final class c extends Exception {
        final /* synthetic */ x a;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(x xVar, String str) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/x$c;-><init>(Lcom/inmobi/ads/x;Ljava/lang/String;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(xVar, str, startTimeStats);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/x$c;-><init>(Lcom/inmobi/ads/x;Ljava/lang/String;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private c(x p1, String p2, StartTimeStats p3) {
            super("SafeDK: SDK com.inmobi has been disabled");
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/x$c;-><init>(Lcom/inmobi/ads/x;Ljava/lang/String;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/x$c;-><init>(Lcom/inmobi/ads/x;Ljava/lang/String;)V")) {
            } else {
                this.a = p1;
                super(p2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(final j.b bVar) {
        a(bVar, "AVFB", "");
        this.r.post(new Runnable() { // from class: com.inmobi.ads.x.4
            @Override // java.lang.Runnable
            public final void run() {
                x.this.a = 0;
                if (bVar != null) {
                    bVar.b();
                } else {
                    x.this.g();
                }
            }
        });
    }

    @Override // com.inmobi.ads.j
    public final void a(InMobiAdRequest.MonetizationContext monetizationContext) {
        super.a(InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY);
    }

    @Override // com.inmobi.ads.j
    public final InMobiAdRequest.MonetizationContext k() {
        return InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.inmobi.ads.j
    public final void n() {
        this.r.post(new Runnable() { // from class: com.inmobi.ads.x.5
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    x.this.v = false;
                    if (x.this.m()) {
                        x.this.c("IllegalState");
                    } else {
                        x.this.a = 1;
                        x.super.n();
                    }
                } catch (Exception e) {
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, x.z, "Unable to Prefetch ad; SDK encountered an unexpected error");
                    String unused = x.y;
                    new StringBuilder("Prefetch failed with unexpected error: ").append(e.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                }
            }
        });
    }

    @Override // com.inmobi.ads.j
    @UiThread
    public final void C() {
        if (1 != this.a) {
            return;
        }
        this.a = 9;
        if (this.p != null) {
            this.p.a(this);
        }
        Iterator<WeakReference<j.b>> it = this.B.iterator();
        while (it.hasNext()) {
            j.b bVar = it.next().get();
            if (bVar != null) {
                d(bVar);
                return;
            }
            g();
        }
    }

    @Override // com.inmobi.ads.j
    @UiThread
    public final void b(InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (1 != this.a) {
            return;
        }
        this.a = 3;
        if (this.p != null) {
            this.p.a(this, inMobiAdRequestStatus);
        }
        if (this.B.size() > 0) {
            a(inMobiAdRequestStatus, false);
        }
    }

    @Override // com.inmobi.ads.j
    protected final int o() {
        if (1 == this.a) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, z, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + this.b);
            return 2;
        }
        if (5 == this.a) {
            if (M()) {
                return super.o();
            }
            return 1;
        }
        return super.o();
    }

    @Override // com.inmobi.ads.j
    protected final void b(com.inmobi.ads.a aVar) {
        this.h.a(aVar);
    }

    public final boolean J() {
        return this.a == 5;
    }

    @Override // com.inmobi.ads.j
    @UiThread
    final void a(InMobiAdRequestStatus inMobiAdRequestStatus, boolean z2) {
        if (this.a == 1 && z2) {
            this.a = 3;
        }
        Iterator<WeakReference<j.b>> it = this.B.iterator();
        while (it.hasNext()) {
            j.b bVar = it.next().get();
            if (bVar != null) {
                bVar.a(inMobiAdRequestStatus);
            } else {
                g();
            }
        }
        this.B.clear();
        a(inMobiAdRequestStatus);
        super.r();
    }

    @Override // com.inmobi.ads.j
    final void b(j.b bVar) {
        if (this.a == 7) {
            this.A++;
            if (this.A == 1) {
                d("AdRendered");
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, z, "Successfully displayed Interstitial for placement id: " + this.b);
                if (bVar != null) {
                    bVar.d();
                    return;
                } else {
                    g();
                    return;
                }
            }
            this.a = 8;
            return;
        }
        if (this.a == 8) {
            this.A++;
        }
    }

    @Override // com.inmobi.ads.j
    final void c(j.b bVar) {
        if (this.a == 8) {
            this.A--;
            if (this.A != 1) {
                return;
            }
            this.a = 7;
            return;
        }
        if (this.a == 7) {
            this.A--;
            d("IntClosed");
            super.r();
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, z, "Interstitial ad dismissed for placement id: " + this.b);
            if (bVar != null) {
                bVar.e();
            } else {
                g();
            }
        }
    }

    private boolean b(boolean z2) throws b, c {
        com.inmobi.ads.a aVarA = null;
        String strA = g.a(this.d);
        if (!z2) {
            aVarA = this.h.a(this.b, null, this.e.a(SchemaSymbols.ATTVAL_INT).c, InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY, strA);
        } else {
            h hVar = this.h;
            long j = this.b;
            this.e.a(SchemaSymbols.ATTVAL_INT);
            InMobiAdRequest.MonetizationContext monetizationContext = InMobiAdRequest.MonetizationContext.MONETIZATION_CONTEXT_ACTIVITY;
            hVar.b();
            List<com.inmobi.ads.a> listC = hVar.b.c(j, null, monetizationContext, strA);
            if (listC.size() > 0) {
                aVarA = listC.get(0);
            }
        }
        if (aVarA == null) {
            throw new b(this, "No Cached Ad found for AdUnit");
        }
        if (!a(aVarA)) {
            throw new c(this, "No Cached Asset for AdUnit");
        }
        return true;
    }
}
