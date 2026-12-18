package com.inmobi.ads;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.inmobi.rendering.RenderView;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.squareup.picasso.Picasso;
import com.tapjoy.TapjoyConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: NativeAdUnit.java */
/* JADX INFO: loaded from: classes.dex */
final class af extends j {
    static final String x = null;
    private com.inmobi.ads.a A;
    private int B;
    WeakReference<View> y;
    boolean z;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/af;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/af;-><clinit>()V");
            safedk_af_clinit_7911fb841322d969174c91d6a0462532();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/af;-><clinit>()V");
        }
    }

    /* synthetic */ af(Context context, long j, j.b bVar, byte b) {
        this(context, j, bVar);
    }

    /* JADX INFO: compiled from: NativeAdUnit.java */
    /* JADX INFO: loaded from: classes3.dex */
    static final class a {
        @Nullable
        static af a(@NonNull Context context, bf bfVar, j.b bVar, int i) {
            j jVar = g.a.get(bfVar);
            af afVar = jVar instanceof af ? (af) jVar : null;
            if (afVar != null && 1 == i) {
                return null;
            }
            if (afVar == null) {
                String unused = af.x;
                new StringBuilder("Creating new adUnit for placement-ID : ").append(bfVar.a);
                afVar = new af(context, bfVar.a, bVar, (byte) 0);
                if (i != 0) {
                    g.a.put(bfVar, afVar);
                }
            } else {
                String unused2 = af.x;
                new StringBuilder("Found pre-loading adUnit for placement-ID : ").append(bfVar.a);
                afVar.a(context);
                g.a.remove(bfVar);
            }
            afVar.a(bVar);
            afVar.a(bfVar.f);
            return afVar;
        }
    }

    static void safedk_af_clinit_7911fb841322d969174c91d6a0462532() {
        x = af.class.getSimpleName();
    }

    private af(@NonNull Context context, long j, j.b bVar) {
        super(context, j, bVar);
        this.z = false;
        this.B = 0;
    }

    @Override // com.inmobi.ads.j
    public final void a(Context context) {
        super.a(context);
        b(context);
    }

    @Override // com.inmobi.ads.j
    protected final int o() {
        if (1 != this.a) {
            return super.o();
        }
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + this.b);
        a(f(), "ART", "LoadInProgress");
        return 2;
    }

    private void b(Context context) {
        AdContainer adContainerI = i();
        if (adContainerI instanceof ad) {
            ((ad) adContainerI).a(context);
        }
    }

    @Override // com.inmobi.ads.j
    @UiThread
    final void n() {
        try {
            if (m()) {
                c("IllegalState");
            } else {
                this.a = 1;
                super.a(false);
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Unable to Prefetch ad; SDK encountered an unexpected error");
            new StringBuilder("Prefetch failed with unexpected error: ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }

    @Override // com.inmobi.ads.j
    @UiThread
    final void a(boolean z) {
        try {
            if (m()) {
                c("IllegalState");
            } else {
                this.a = 1;
                super.a(z);
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Unable to Prefetch ad; SDK encountered an unexpected error");
            new StringBuilder("Prefetch failed with unexpected error: ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }

    @Override // com.inmobi.ads.j
    protected final void b(long j, boolean z) {
        j.b bVarF;
        boolean z2;
        super.b(j, z);
        if (!z) {
            if (j == this.b) {
                if (2 != this.a && 5 != this.a) {
                    return;
                }
                this.a = 0;
                if (f() != null) {
                    f().a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE));
                    return;
                }
                return;
            }
            return;
        }
        if (j != this.b || 2 != this.a || (bVarF = f()) == null) {
            return;
        }
        if (this.A == null) {
            z2 = false;
        } else if (this.A instanceof az) {
            az azVar = (az) this.A;
            com.inmobi.ads.cache.d.a();
            com.inmobi.ads.cache.a aVarB = com.inmobi.ads.cache.d.b(azVar.i);
            if (aVarB == null || !aVarB.a()) {
                z2 = false;
            } else {
                this.i = new bt(aVarB.e, azVar.j, azVar.k, azVar.f(), azVar.g(), this.e.q);
                z2 = true;
            }
        } else {
            z2 = true;
        }
        if (!z2) {
            bVarF.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        if (a() != null) {
            if (!this.s) {
                F();
            } else {
                this.u = true;
                E();
            }
        }
    }

    @Override // com.inmobi.ads.j
    protected final void c(long j, @NonNull com.inmobi.ads.a aVar) {
        super.c(j, aVar);
        this.A = aVar;
        if (a(aVar)) {
            if (this.q == 0 && !aVar.h) {
                a(true, (RenderView) null);
            } else {
                c(aVar);
            }
            if (aVar.h) {
                this.s = true;
                D();
            }
        }
    }

    @Override // com.inmobi.ads.j
    public final boolean a(com.inmobi.ads.a aVar) {
        if (super.a(aVar)) {
            return true;
        }
        b(aVar);
        return false;
    }

    @Override // com.inmobi.ads.j
    final void F() {
        a(f(), this.f, new Runnable() { // from class: com.inmobi.ads.af.1
            @Override // java.lang.Runnable
            public final void run() {
                if (2 != af.this.a) {
                    return;
                }
                af.this.a = 5;
                AdContainer adContainerI = af.this.i();
                RenderView renderView = af.this.t;
                j.b bVarF = af.this.f();
                if (!(adContainerI instanceof ad)) {
                    if (bVarF != null) {
                        String unused = af.x;
                        bVarF.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                        return;
                    }
                    return;
                }
                ((ad) adContainerI).t = renderView;
                ((ad) adContainerI).v = af.this.q;
                af.this.B();
                if (bVarF != null) {
                    String unused2 = af.x;
                    bVarF.a();
                }
            }
        }, Looper.getMainLooper());
    }

    public final void J() {
        try {
            super.r();
            this.f = null;
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, BaseAdManager.AD_PROVIDER_INMOBI, "Could not destroy native ad; SDK encountered unexpected error");
            new StringBuilder("SDK encountered unexpected error in destroying native ad unit; ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }

    @Override // com.inmobi.ads.j
    protected final String b() {
        return TapjoyConstants.TJC_PLUGIN_NATIVE;
    }

    @Override // com.inmobi.ads.j
    protected final String c() {
        return null;
    }

    @Override // com.inmobi.ads.j
    protected final AdContainer.RenderingProperties.PlacementType d() {
        return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE;
    }

    @Override // com.inmobi.ads.j
    protected final Map<String, String> e() {
        HashMap map = new HashMap();
        map.put("a-parentViewWidth", String.valueOf(com.inmobi.commons.core.utilities.b.c.a().a));
        map.put("a-productVersion", "NS-1.0.0-20160411");
        map.put("trackerType", "url_ping");
        map.put("preload-request", this.m ? "1" : "0");
        return map;
    }

    @Override // com.inmobi.ads.j
    public final void C() {
        if (1 != this.a) {
            return;
        }
        this.a = 9;
        if (!this.m) {
            l();
        } else if (this.p != null) {
            this.p.a(this);
        }
    }

    @Override // com.inmobi.ads.j
    public final void b(InMobiAdRequestStatus inMobiAdRequestStatus) {
        if (1 != this.a) {
            return;
        }
        this.a = 3;
        j.b bVarF = f();
        if (!this.m && bVarF != null) {
            a(bVarF, "VAR", "");
            a(bVarF, "ARN", "");
            bVarF.a(inMobiAdRequestStatus);
        } else if (this.p != null) {
            this.p.a(this, inMobiAdRequestStatus);
        }
    }

    @Override // com.inmobi.ads.j
    public final void l() {
        if (!this.v) {
            j.b bVarF = f();
            try {
                RecyclerView.class.getName();
                Picasso.class.getName();
                if (1 == this.a || 2 == this.a) {
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, x, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
                    a(bVarF, "ART", "LoadInProgress");
                    return;
                }
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, x, "Fetching a Native ad for placement id: " + this.b);
                if (5 == this.a && !h()) {
                    a(bVarF, "VAR", "");
                    a(bVarF, "ARF", "");
                    if (bVarF != null) {
                        b(a());
                        bVarF.a();
                        return;
                    }
                    return;
                }
                super.l();
            } catch (NoClassDefFoundError e) {
                a("MissingDependency");
                if (bVarF != null) {
                    bVarF.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
                }
            }
        }
    }

    @Override // com.inmobi.ads.j
    protected final boolean p() {
        if (1 != this.a && 2 != this.a) {
            return false;
        }
        a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_PENDING), false);
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, x, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
        return true;
    }

    @Override // com.inmobi.ads.j
    protected final void b(com.inmobi.ads.a aVar) {
        this.h.a(aVar);
    }

    public final boolean K() {
        return this.a == 5;
    }

    @Override // com.inmobi.ads.j
    final void b(j.b bVar) {
        if (this.a != 5) {
            if (this.a == 7) {
                this.B++;
            }
        } else {
            this.a = 7;
        }
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "Successfully displayed fullscreen for placement id: " + this.b);
        if (this.B == 0) {
            if (bVar != null) {
                bVar.d();
            } else {
                g();
            }
        }
    }

    @Override // com.inmobi.ads.j
    final void c(j.b bVar) {
        if (this.a == 7) {
            if (this.B > 0) {
                this.B--;
            } else {
                this.a = 5;
            }
        }
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "Successfully dismissed fullscreen for placement id: " + this.b);
        if (this.B == 0 && this.a == 5) {
            if (bVar != null) {
                bVar.e();
            } else {
                g();
            }
        }
    }
}
