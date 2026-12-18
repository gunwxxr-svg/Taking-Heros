package com.moat.analytics.mobile.vng;

import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class m extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    m() {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/m;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/m;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private m(StartTimeStats p1) {
        super("SafeDK: SDK com.moat.analytics has been disabled");
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/m;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/vng/m;-><init>()V")) {
            return;
        }
    }

    static void a(Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/m;->a(Ljava/lang/Exception;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/m;->a(Ljava/lang/Exception;)V");
            safedk_m_a_4e4de16daef3a97d77a0edd266625696(exc);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/m;->a(Ljava/lang/Exception;)V");
        }
    }

    static void safedk_m_a_4e4de16daef3a97d77a0edd266625696(Exception p0) {
        if (w.a().b) {
            Log.e("MoatException", Log.getStackTraceString(p0));
        }
    }
}
