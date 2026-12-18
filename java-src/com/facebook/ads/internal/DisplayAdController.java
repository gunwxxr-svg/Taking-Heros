package com.facebook.ads.internal;

import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class DisplayAdController {
    private static final String a = null;
    private static boolean b;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/DisplayAdController;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/DisplayAdController;-><clinit>()V");
            safedk_DisplayAdController_clinit_9516177f61c9c4bfd08e818cd2de12ac();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/DisplayAdController;-><clinit>()V");
        }
    }

    static void safedk_DisplayAdController_clinit_9516177f61c9c4bfd08e818cd2de12ac() {
        a = DisplayAdController.class.getSimpleName();
        b = false;
    }

    @Deprecated
    protected static synchronized void setMainThreadForced(boolean z) {
        Log.d(a, "BaseAdController changed main thread forced from " + b + " to " + z);
        b = z;
    }
}
