package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.moat.analytics.mobile.inm.WebAdTracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: MoatTrackedHtmlAd.java */
/* JADX INFO: loaded from: classes2.dex */
public class z extends bv {
    private static final String d = null;

    @NonNull
    private final WeakReference<Activity> e;

    @NonNull
    private final bw f;

    @NonNull
    private final Map<String, Object> g;
    private WebAdTracker h;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/z;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/z;-><clinit>()V");
            safedk_z_clinit_e49e419a20466651dbed5f98f11c3512();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/z;-><clinit>()V");
        }
    }

    public static void safedk_WebAdTracker_startTracking_b6b2f4e1e6b65a7bf0de936217e9edbf(WebAdTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/WebAdTracker;->startTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/WebAdTracker;->startTracking()V");
            p0.startTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/WebAdTracker;->startTracking()V");
        }
    }

    public static void safedk_WebAdTracker_stopTracking_8c6903b1679605981450122e461390e5(WebAdTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/WebAdTracker;->stopTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/WebAdTracker;->stopTracking()V");
            p0.stopTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/WebAdTracker;->stopTracking()V");
        }
    }

    static void safedk_z_clinit_e49e419a20466651dbed5f98f11c3512() {
        d = z.class.getSimpleName();
    }

    public z(@NonNull AdContainer adContainer, @NonNull Activity activity, @NonNull bw bwVar, @NonNull Map<String, Object> map) {
        super(adContainer);
        this.e = new WeakReference<>(activity);
        this.f = bwVar;
        this.g = map;
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a() {
        return this.f.a();
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        return this.f.a(view, viewGroup, z);
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View b() {
        return this.f.b();
    }

    @Override // com.inmobi.ads.bw
    @NonNull
    final b c() {
        return this.f.c();
    }

    @Override // com.inmobi.ads.bw
    public final void a(@Nullable View... viewArr) {
        try {
            Activity activity = this.e.get();
            if (this.f.c().o.i && activity != null && ((Boolean) this.g.get("enabled")).booleanValue()) {
                if (this.h == null) {
                    if (this.a instanceof ad) {
                        ad adVar = (ad) this.a;
                        if (adVar.s() != null) {
                            this.h = u.a(activity.getApplication(), adVar.s());
                        }
                    } else {
                        View viewB = this.f.b();
                        if (viewB != null) {
                            this.h = u.a(activity.getApplication(), (WebView) viewB);
                        }
                    }
                }
                safedk_WebAdTracker_startTracking_b6b2f4e1e6b65a7bf0de936217e9edbf(this.h);
            }
        } catch (Exception e) {
            new StringBuilder("Exception in startTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.f.a(viewArr);
        }
    }

    @Override // com.inmobi.ads.bw
    public final void d() {
        try {
            if (this.h != null) {
                safedk_WebAdTracker_stopTracking_8c6903b1679605981450122e461390e5(this.h);
            }
        } catch (Exception e) {
            new StringBuilder("Exception in stopTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.f.d();
        }
    }

    @Override // com.inmobi.ads.bw
    public final void a(int i) {
        this.f.a(i);
    }

    @Override // com.inmobi.ads.bw
    public final void a(Context context, int i) {
        this.f.a(context, i);
    }

    @Override // com.inmobi.ads.bw
    public final void e() {
        this.h = null;
        this.e.clear();
        super.e();
        this.f.e();
    }
}
