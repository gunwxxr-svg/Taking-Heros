package com.facebook.ads.internal.w.i;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String a = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/i/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/i/a;-><clinit>()V");
            safedk_a_clinit_641f780f5a925ee7ef82a873e064b368();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/i/a;-><clinit>()V");
        }
    }

    public static boolean a(Context context) {
        return b(context) && b.b(context);
    }

    public static boolean b(Context context) {
        if (context == null) {
            Log.v(a, "Invalid context in screen interactive check, assuming interactive.");
            return true;
        }
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            return Build.VERSION.SDK_INT >= 20 ? powerManager.isInteractive() : powerManager.isScreenOn();
        } catch (Exception e) {
            Log.e(a, "Exception in screen interactive check, assuming interactive.", e);
            com.facebook.ads.internal.w.h.a.b(context, "risky", com.facebook.ads.internal.w.h.b.G, e);
            return true;
        }
    }

    static void safedk_a_clinit_641f780f5a925ee7ef82a873e064b368() {
        a = a.class.getSimpleName();
    }
}
