package com.tapjoy.internal;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJPlacementListener;

/* JADX INFO: loaded from: classes2.dex */
abstract class ff {
    private static final ff a = null;
    private static ff b;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ff;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ff;-><clinit>()V");
            safedk_ff_clinit_33e15b756233f2e71a97c1f15366836f();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ff;-><clinit>()V");
        }
    }

    public abstract Object a(Context context, String str, TJPlacementListener tJPlacementListener);

    ff() {
    }

    static void safedk_ff_clinit_33e15b756233f2e71a97c1f15366836f() {
        fg fgVar = new fg();
        a = fgVar;
        b = fgVar;
    }

    static ff a() {
        return b;
    }
}
