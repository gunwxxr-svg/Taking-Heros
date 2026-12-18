package com.moat.analytics.mobile.sup;

import android.app.Activity;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.ads.AdActivity;
import com.moat.analytics.mobile.sup.base.functional.Optional;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static WeakReference<Activity> f472;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    @Nullable
    private static WebAdTracker f473;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/b;-><clinit>()V");
            safedk_b_clinit_8113afb7b3904c7466e3847b7266e024();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/b;-><clinit>()V");
        }
    }

    b() {
    }

    static void safedk_b_clinit_8113afb7b3904c7466e3847b7266e024() {
        f472 = new WeakReference<>(null);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static void m411(Activity activity) {
        try {
            if (p.m522().f599 == p.a.f612) {
                return;
            }
            String name = activity.getClass().getName();
            a.AnonymousClass5.m408(3, "GMAInterstitialHelper", activity, "Activity name: ".concat(String.valueOf(name)));
            if (name.contains(AdActivity.CLASS_NAME)) {
                if (f472.get() == null || f472.get() != activity) {
                    View decorView = activity.getWindow().getDecorView();
                    if (decorView instanceof ViewGroup) {
                        Optional<WebView> optionalM559 = u.m559((ViewGroup) decorView, true);
                        if (optionalM559.isPresent()) {
                            f472 = new WeakReference<>(activity);
                            WebView webView = optionalM559.get();
                            a.AnonymousClass5.m408(3, "GMAInterstitialHelper", f472.get(), "Starting to track GMA interstitial");
                            WebAdTracker webAdTrackerCreateWebAdTracker = MoatFactory.create().createWebAdTracker(webView);
                            f473 = webAdTrackerCreateWebAdTracker;
                            webAdTrackerCreateWebAdTracker.startTracking();
                            return;
                        }
                        a.AnonymousClass5.m408(3, "GMAInterstitialHelper", activity, "Sorry, no WebView in this activity");
                        return;
                    }
                    return;
                }
                return;
            }
            if (f473 != null) {
                a.AnonymousClass5.m408(3, "GMAInterstitialHelper", f472.get(), "Stopping to track GMA interstitial");
                f473.stopTracking();
                f473 = null;
            }
            f472 = new WeakReference<>(null);
        } catch (Exception e) {
            l.m495(e);
        }
    }
}
