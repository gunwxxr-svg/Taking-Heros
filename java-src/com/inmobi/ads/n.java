package com.inmobi.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.UiThread;
import android.view.View;
import com.inmobi.rendering.RenderView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BannerAdUnit.java */
/* JADX INFO: loaded from: classes2.dex */
class n extends j implements Application.ActivityLifecycleCallbacks {
    private static final String A = null;
    private static final String z = null;
    private boolean B;
    private int C;
    boolean x;
    String y;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/n;-><clinit>()V");
            safedk_n_clinit_c1df8558f754ec4779a1d20d241b7501();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/n;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    n(Context context, long j, j.b bVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/n;-><init>(Landroid/content/Context;JLcom/inmobi/ads/j$b;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, j, bVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/n;-><init>(Landroid/content/Context;JLcom/inmobi/ads/j$b;)V");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/n;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/n;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_n_onActivityCreated_a06b15c740a5dd90d8c9bcf9403d3d48(activity, bundle);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/n;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/n;->onActivityDestroyed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/n;->onActivityDestroyed(Landroid/app/Activity;)V");
            safedk_n_onActivityDestroyed_190952db606e6fbf826b40469562f541(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/n;->onActivityDestroyed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/n;->onActivityPaused(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/n;->onActivityPaused(Landroid/app/Activity;)V");
            safedk_n_onActivityPaused_bc7a4bc69e9e2fbe60fdc163d8768b69(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/n;->onActivityPaused(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/n;->onActivityResumed(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/n;->onActivityResumed(Landroid/app/Activity;)V");
            safedk_n_onActivityResumed_2a57494a96ab4cf54a6645c233a0f829(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/n;->onActivityResumed(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/n;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/n;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            safedk_n_onActivitySaveInstanceState_81706e1eb0ebfcf0305bceef6411dae5(activity, bundle);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/n;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/n;->onActivityStarted(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/n;->onActivityStarted(Landroid/app/Activity;)V");
            safedk_n_onActivityStarted_c0dead2eab374acf010ee04f0f9c8c2c(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/n;->onActivityStarted(Landroid/app/Activity;)V");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/n;->onActivityStopped(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/n;->onActivityStopped(Landroid/app/Activity;)V");
            safedk_n_onActivityStopped_18f758d3594eaa8b3d2a12ccd7b3f23a(activity);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/n;->onActivityStopped(Landroid/app/Activity;)V");
        }
    }

    static void safedk_n_clinit_c1df8558f754ec4779a1d20d241b7501() {
        z = n.class.getSimpleName();
        A = InMobiBanner.class.getSimpleName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private n(Context p1, long p2, j.b p4, StartTimeStats p5) {
        super(p1, p2, p4);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/n;-><init>(Landroid/content/Context;JLcom/inmobi/ads/j$b;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/n;-><init>(Landroid/content/Context;JLcom/inmobi/ads/j$b;)V")) {
            return;
        }
        super(p1, p2, p4);
        this.B = true;
        this.x = false;
        this.C = 0;
        if (p1 instanceof Activity) {
            Application application = ((Activity) p1).getApplication();
            if (this != null) {
                application.registerActivityLifecycleCallbacks(this);
            }
        }
    }

    @Override // com.inmobi.ads.j
    public final void a(Context context) {
        super.a(context);
        if (context instanceof Activity) {
            Application application = ((Activity) context).getApplication();
            if (this != null) {
                application.registerActivityLifecycleCallbacks(this);
            }
        }
    }

    final void J() {
        RenderView renderView = (RenderView) i();
        if (renderView != null) {
            this.x = true;
            renderView.a();
        }
    }

    public final void b(boolean z2) {
        if (z2) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, A, "Initiating Banner refresh for placement id: " + this.b);
        }
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, A, "Fetching a Banner ad for placement id: " + this.b);
        this.v = false;
        this.B = z2;
        super.l();
    }

    @Override // com.inmobi.ads.j
    protected final void b(a aVar) {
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
    protected final String b() {
        return com.my.target.ah.a.cH;
    }

    @Override // com.inmobi.ads.j
    protected final String c() {
        return this.y;
    }

    @Override // com.inmobi.ads.j
    protected final AdContainer.RenderingProperties.PlacementType d() {
        return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE;
    }

    @Override // com.inmobi.ads.j
    protected final Map<String, String> e() {
        HashMap map = new HashMap();
        map.put("u-rt", this.B ? "1" : "0");
        map.put("mk-ad-slot", this.y);
        return map;
    }

    @Override // com.inmobi.ads.j
    @UiThread
    public final void c(long j, @NonNull a aVar) {
        try {
            super.c(j, aVar);
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, A, "Banner ad fetch successful for placement id: " + this.b);
            if (j == this.b && this.a == 2) {
                a(false, j());
                try {
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, A, "Started loading banner ad markup in WebView for placement id: " + this.b);
                    a(null, this.f, null, null);
                } catch (Exception e) {
                    y();
                    if (f() != null) {
                        f().a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, A, "Unable to load ad; SDK encountered an internal error");
                    new StringBuilder("Loading ad markup into container encountered an unexpected error: ").append(e.getMessage());
                }
            }
        } catch (Exception e2) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, A, "Unable to load ad; SDK encountered an internal error");
            new StringBuilder("Handling ad fetch successful encountered an unexpected error: ").append(e2.getMessage());
        }
    }

    @Override // com.inmobi.ads.j, com.inmobi.rendering.RenderView.a
    public final void a(RenderView renderView) {
        try {
            super.a(renderView);
            if (this.a == 2) {
                y();
                this.a = 4;
                B();
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, A, "Successfully loaded Banner ad markup in the WebView for placement id: " + this.b);
                if (f() != null) {
                    f().a();
                }
                q();
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, A, "Unable to load ad; SDK encountered an internal error");
            new StringBuilder("Loading ad markup into container encountered an unexpected error: ").append(e.getMessage());
        }
    }

    @Override // com.inmobi.ads.j, com.inmobi.rendering.RenderView.a
    public final void b(RenderView renderView) {
        try {
            super.b(renderView);
            if (this.a != 4) {
                return;
            }
            this.a = 7;
            d("AdRendered");
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, A, "Unable to load ad; SDK encountered an internal error");
            new StringBuilder("BannerAdUnit.onRenderViewVisible threw unexpected error: ").append(e.getMessage());
        }
    }

    @Override // com.inmobi.ads.j, com.inmobi.rendering.RenderView.a
    public final synchronized void c(RenderView renderView) {
        try {
            super.c(renderView);
            if (this.a == 7) {
                this.C++;
                this.a = 8;
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, A, "Successfully displayed banner ad for placement Id : " + this.b);
                if (f() != null) {
                    f().d();
                }
            } else if (this.a == 8) {
                this.C++;
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, A, "Unable to display ad; SDK encountered an internal error");
            new StringBuilder("BannerAdUnit.onAdScreenDisplayed threw unexpected error: ").append(e.getMessage());
        }
    }

    @Override // com.inmobi.ads.j, com.inmobi.rendering.RenderView.a
    public final synchronized void d(RenderView renderView) {
        try {
            super.d(renderView);
            if (this.a == 8) {
                int i = this.C - 1;
                this.C = i;
                if (i == 0) {
                    this.a = 7;
                    if (f() != null) {
                        f().e();
                    }
                }
            }
        } catch (Exception e) {
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, A, "Unable to dismiss ad; SDK encountered an internal error");
            new StringBuilder("BannerAdUnit.onAdScreenDismissed threw unexpected error: ").append(e.getMessage());
        }
    }

    public void safedk_n_onActivityCreated_a06b15c740a5dd90d8c9bcf9403d3d48(Activity p0, Bundle p1) {
    }

    public void safedk_n_onActivityStarted_c0dead2eab374acf010ee04f0f9c8c2c(Activity p0) {
        Context contextA = a();
        if (contextA != null && contextA.equals(p0)) {
            M();
        }
    }

    public void safedk_n_onActivityResumed_2a57494a96ab4cf54a6645c233a0f829(Activity p0) {
    }

    public void safedk_n_onActivityPaused_bc7a4bc69e9e2fbe60fdc163d8768b69(Activity p0) {
    }

    public void safedk_n_onActivityStopped_18f758d3594eaa8b3d2a12ccd7b3f23a(Activity p0) {
        Context contextA = a();
        if (contextA != null && contextA.equals(p0)) {
            L();
        }
    }

    public void safedk_n_onActivitySaveInstanceState_81706e1eb0ebfcf0305bceef6411dae5(Activity p0, Bundle p1) {
    }

    public void safedk_n_onActivityDestroyed_190952db606e6fbf826b40469562f541(Activity p0) {
        Context contextA = a();
        if (contextA != null && contextA.equals(p0)) {
            ((Activity) contextA).getApplication().unregisterActivityLifecycleCallbacks(this);
            r();
        }
    }

    @Override // com.inmobi.ads.j
    protected final boolean p() {
        if (1 == this.a || 2 == this.a) {
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_PENDING), false);
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, A, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: " + this.b);
            return true;
        }
        if (this.a != 8) {
            return false;
        }
        a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false);
        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, A, "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: " + this.b);
        return true;
    }

    @Override // com.inmobi.ads.j
    public final void n() {
        this.a = 1;
        super.n();
    }

    final boolean K() {
        return this.a == 8;
    }

    public final void L() {
        AdContainer adContainerI;
        bw viewableAd;
        int i = this.a;
        if ((i == 4 || i == 7 || i == 8) && (adContainerI = i()) != null && (viewableAd = adContainerI.getViewableAd()) != null) {
            viewableAd.d();
        }
    }

    public final void M() {
        AdContainer adContainerI;
        bw viewableAd;
        int i = this.a;
        if ((i == 4 || i == 7 || i == 8) && (adContainerI = i()) != null && (viewableAd = adContainerI.getViewableAd()) != null) {
            viewableAd.a(new View[0]);
        }
    }
}
