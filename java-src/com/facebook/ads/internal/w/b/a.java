package com.facebook.ads.internal.w.b;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static boolean a;
    private static boolean b;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/a;-><clinit>()V");
            safedk_a_clinit_362bb101bc981130110cc0140b4c506b();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/a;-><clinit>()V");
        }
    }

    @Nullable
    public static synchronized String a(String str) {
        return !a() ? null : System.getProperty("fb.e2e." + str);
    }

    public static synchronized boolean a() {
        if (!b) {
            a = "true".equals(System.getProperty("fb.running_e2e"));
            b = true;
        }
        return a;
    }

    public static synchronized boolean b(String str) {
        return !TextUtils.isEmpty(a(str));
    }

    static void safedk_a_clinit_362bb101bc981130110cc0140b4c506b() {
        a = false;
        b = false;
    }
}
