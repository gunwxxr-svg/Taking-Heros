package com.mintegral.msdk.base.common.d.c;

import com.mintegral.msdk.base.common.net.a.e;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: ReportResponseHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends e {
    private static final String a = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/d/c/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/d/c/b;-><clinit>()V");
            safedk_b_clinit_35bdd1d250764e23f5352c0de633328c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/d/c/b;-><clinit>()V");
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mintegral.msdk.base.common.net.a.e, com.mintegral.msdk.base.common.net.d
    public abstract void a(String str);

    public abstract void b(String str);

    static void safedk_b_clinit_35bdd1d250764e23f5352c0de633328c() {
        a = b.class.getSimpleName();
    }

    @Override // com.mintegral.msdk.base.common.net.a.e
    /* JADX INFO: renamed from: c */
    public final void a(String str) {
        a(str);
    }

    @Override // com.mintegral.msdk.base.common.net.a.e, com.mintegral.msdk.base.common.net.d
    public final void a(int i) {
        h.d(a, "errorCode = " + i);
        b(c(i));
    }
}
