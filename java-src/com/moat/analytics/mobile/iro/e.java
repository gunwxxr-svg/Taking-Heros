package com.moat.analytics.mobile.iro;

import android.app.Activity;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.ads.AdActivity;
import com.moat.analytics.mobile.iro.base.functional.Optional;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static WeakReference<Activity> f280;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    @Nullable
    private static WebAdTracker f281;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/e;-><clinit>()V");
            safedk_e_clinit_d1db6222ea66816528263ef90085acba();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/e;-><clinit>()V");
        }
    }

    e() {
    }

    static void safedk_e_clinit_d1db6222ea66816528263ef90085acba() {
        f280 = new WeakReference<>(null);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static void m251(Activity activity) {
        try {
            if (t.m366().f404 == t.c.f420) {
                return;
            }
            String name = activity.getClass().getName();
            b.m225(3, "GMAInterstitialHelper", activity, "Activity name: " + name);
            if (name.contains(AdActivity.CLASS_NAME)) {
                if (f280.get() == null || f280.get() != activity) {
                    View decorView = activity.getWindow().getDecorView();
                    if (decorView instanceof ViewGroup) {
                        Optional<WebView> optionalM380 = v.m380((ViewGroup) decorView, true);
                        if (optionalM380.isPresent()) {
                            f280 = new WeakReference<>(activity);
                            WebView webView = optionalM380.get();
                            b.m225(3, "GMAInterstitialHelper", f280.get(), "Starting to track GMA interstitial");
                            WebAdTracker webAdTrackerCreateWebAdTracker = MoatFactory.create().createWebAdTracker(webView);
                            f281 = webAdTrackerCreateWebAdTracker;
                            webAdTrackerCreateWebAdTracker.startTracking();
                            return;
                        }
                        b.m225(3, "GMAInterstitialHelper", activity, "Sorry, no WebView in this activity");
                        return;
                    }
                    return;
                }
                return;
            }
            if (f281 != null) {
                b.m225(3, "GMAInterstitialHelper", f280.get(), "Stopping to track GMA interstitial");
                f281.stopTracking();
                f281 = null;
            }
            f280 = new WeakReference<>(null);
        } catch (Exception e) {
            o.m337(e);
        }
    }
}
