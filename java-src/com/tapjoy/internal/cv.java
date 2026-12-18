package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class cv {
    static final cq a = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/cv;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/cv;-><clinit>()V");
            safedk_cv_clinit_5ab956c21424b928c32690c82ba2cb07();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/cv;-><clinit>()V");
        }
    }

    public static Collection a(Iterable iterable) {
        return (Collection) iterable;
    }

    static void safedk_cv_clinit_5ab956c21424b928c32690c82ba2cb07() {
        a = new cq(", ");
    }
}
