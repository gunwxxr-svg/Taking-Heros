package com.facebook.ads.internal.view.component.a;

import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static final int a = 0;
    private static final int b = 0;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a/a;-><clinit>()V");
            safedk_a_clinit_e312dd9cc10f4c18809873647a8e130f();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a/a;-><clinit>()V");
        }
    }

    public static float a(com.facebook.ads.internal.adapters.b.l lVar) {
        int iH = lVar.c().h();
        int i = lVar.c().i();
        if (i > 0) {
            return iH / i;
        }
        return -1.0f;
    }

    public static boolean a(double d) {
        return d < 0.9d;
    }

    public static boolean a(int i, int i2, double d) {
        if (i != 2) {
            if (!((a - i2) - ((x.a(16) + (com.facebook.ads.internal.view.component.a.a * 2)) + (f.a * 2)) < ((int) (((double) (b - (f.a * 2))) / d)))) {
                return false;
            }
        }
        return true;
    }

    static void safedk_a_clinit_e312dd9cc10f4c18809873647a8e130f() {
        a = x.a.heightPixels;
        b = x.a.widthPixels;
    }
}
