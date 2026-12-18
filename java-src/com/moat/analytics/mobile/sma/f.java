package com.moat.analytics.mobile.sma;

import android.app.Activity;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.ads.AdActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
class f {

    @Nullable
    private static WebAdTracker a;
    private static WeakReference<Activity> b;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/f;-><clinit>()V");
            safedk_f_clinit_dc0ab8fcc9cd9e07b17719ccda6c297c();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/f;-><clinit>()V");
        }
    }

    f() {
    }

    private static void a() {
        if (a != null) {
            p.a(3, "GMAInterstitialHelper", b.get(), "Stopping to track GMA interstitial");
            a.stopTracking();
            a = null;
        }
    }

    static void a(Activity activity) {
        try {
            if (w.a().a != w.d.a) {
                if (!b(activity)) {
                    a();
                    b = new WeakReference<>(null);
                } else if (b.get() == null || b.get() != activity) {
                    View decorView = activity.getWindow().getDecorView();
                    if (decorView instanceof ViewGroup) {
                        com.moat.analytics.mobile.sma.a.b.a<WebView> aVarA = ab.a((ViewGroup) decorView);
                        if (aVarA.c()) {
                            b = new WeakReference<>(activity);
                            a(aVarA.b());
                        } else {
                            p.a(3, "GMAInterstitialHelper", activity, "Sorry, no WebView in this activity");
                        }
                    }
                }
            }
        } catch (Exception e) {
            m.a(e);
        }
    }

    private static void a(WebView webView) {
        p.a(3, "GMAInterstitialHelper", b.get(), "Starting to track GMA interstitial");
        a = MoatFactory.create().createWebAdTracker(webView);
        a.startTracking();
    }

    private static boolean b(Activity activity) {
        String name = activity.getClass().getName();
        p.a(3, "GMAInterstitialHelper", activity, "Activity name: " + name);
        return name.contains(AdActivity.CLASS_NAME);
    }

    static void safedk_f_clinit_dc0ab8fcc9cd9e07b17719ccda6c297c() {
        b = new WeakReference<>(null);
    }
}
