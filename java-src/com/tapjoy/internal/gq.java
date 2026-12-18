package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
abstract class gq implements fn {
    private static final String[] a = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gq;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gq;-><clinit>()V");
            safedk_gq_clinit_cc7cadb5ab8b3211c836b3dbd55b49d0();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gq;-><clinit>()V");
        }
    }

    gq() {
    }

    static void safedk_gq_clinit_cc7cadb5ab8b3211c836b3dbd55b49d0() {
        String[] strArr = {"reward", "purchase", "custom_action"};
        a = strArr;
        Arrays.sort(strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tapjoy.internal.fn
    public final void a(fo foVar) {
        if (this instanceof fr) {
            fr frVar = (fr) this;
            foVar.a(frVar.a(), frVar.b());
        } else if (this instanceof fs) {
            fs fsVar = (fs) this;
            foVar.a(fsVar.a(), fsVar.b(), fsVar.c(), fsVar.d());
        }
    }

    public static boolean a(String str) {
        return Arrays.binarySearch(a, str) >= 0;
    }

    public static gq a(String str, bs bsVar) {
        if ("reward".equals(str)) {
            return (gq) bsVar.a(ha.a);
        }
        if ("purchase".equals(str)) {
            return (gq) bsVar.a(gy.a);
        }
        return null;
    }
}
