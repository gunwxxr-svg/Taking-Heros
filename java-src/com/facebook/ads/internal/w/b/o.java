package com.facebook.ads.internal.w.b;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class o {
    private static final String a = null;
    private static volatile boolean b;
    private static double c;
    private static String d;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/o;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/o;-><clinit>()V");
            safedk_o_clinit_a89a592f45663f3414b82ab9a649fa42();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/o;-><clinit>()V");
        }
    }

    public static void a() {
        if (b) {
            return;
        }
        synchronized (a) {
            if (!b) {
                b = true;
                c = System.currentTimeMillis() / 1000.0d;
                d = UUID.randomUUID().toString();
            }
        }
    }

    public static double b() {
        return c;
    }

    public static String c() {
        return d;
    }

    static void safedk_o_clinit_a89a592f45663f3414b82ab9a649fa42() {
        a = o.class.getSimpleName();
        b = false;
    }
}
