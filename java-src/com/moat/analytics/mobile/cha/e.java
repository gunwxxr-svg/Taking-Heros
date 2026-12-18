package com.moat.analytics.mobile.cha;

import android.app.Activity;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.ads.AdActivity;
import com.moat.analytics.mobile.cha.base.functional.Optional;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class e {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static WeakReference<Activity> f55;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    @Nullable
    private static WebAdTracker f56;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/e;-><clinit>()V");
            safedk_e_clinit_a0726226fd82882ddc9f45477899018d();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/e;-><clinit>()V");
        }
    }

    e() {
    }

    static void safedk_e_clinit_a0726226fd82882ddc9f45477899018d() {
        f55 = new WeakReference<>(null);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static void m68(Activity activity) {
        try {
            if (t.m187().f185 == t.a.f197) {
                return;
            }
            String name = activity.getClass().getName();
            a.m33(3, "GMAInterstitialHelper", activity, "Activity name: " + name);
            if (name.contains(AdActivity.CLASS_NAME)) {
                if (f55.get() == null || f55.get() != activity) {
                    View decorView = activity.getWindow().getDecorView();
                    if (decorView instanceof ViewGroup) {
                        Optional<WebView> optionalM208 = x.m208((ViewGroup) decorView, true);
                        if (optionalM208.isPresent()) {
                            f55 = new WeakReference<>(activity);
                            WebView webView = optionalM208.get();
                            a.m33(3, "GMAInterstitialHelper", f55.get(), "Starting to track GMA interstitial");
                            WebAdTracker webAdTrackerCreateWebAdTracker = MoatFactory.create().createWebAdTracker(webView);
                            f56 = webAdTrackerCreateWebAdTracker;
                            webAdTrackerCreateWebAdTracker.startTracking();
                            return;
                        }
                        a.m33(3, "GMAInterstitialHelper", activity, "Sorry, no WebView in this activity");
                        return;
                    }
                    return;
                }
                return;
            }
            if (f56 != null) {
                a.m33(3, "GMAInterstitialHelper", f55.get(), "Stopping to track GMA interstitial");
                f56.stopTracking();
                f56 = null;
            }
            f55 = new WeakReference<>(null);
        } catch (Exception e) {
            o.m153(e);
        }
    }
}
