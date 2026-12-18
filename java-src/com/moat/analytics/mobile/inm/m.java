package com.moat.analytics.mobile.inm;

import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
class m extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    m() {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/m;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/m;-><init>()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private m(StartTimeStats p1) {
        super("SafeDK: SDK com.moat.analytics has been disabled");
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/m;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/inm/m;-><init>()V")) {
            return;
        }
    }

    static void a(Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/inm/m;->a(Ljava/lang/Exception;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/m;->a(Ljava/lang/Exception;)V");
            safedk_m_a_a5a0415ad6f1694c1fa04ee6e81dccc7(exc);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/m;->a(Ljava/lang/Exception;)V");
        }
    }

    static void safedk_m_a_a5a0415ad6f1694c1fa04ee6e81dccc7(Exception p0) {
        if (w.a().b) {
            Log.e("MoatException", Log.getStackTraceString(p0));
        }
    }
}
