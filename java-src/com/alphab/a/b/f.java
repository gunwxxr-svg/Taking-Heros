package com.alphab.a.b;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: compiled from: SCReqPKGAndReportResHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends a {
    private long a;

    public static void safedk_a_a_2f6e12a4e29d31bc96d44b511e776b18(a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/a/b/a;->a()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/a/b/a;->a()V");
            super.a();
            startTimeStats.stopMeasure("Lcom/alphab/a/b/a;->a()V");
        }
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final /* bridge */ /* synthetic */ void a(JSONObject jSONObject) {
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final void a() {
        safedk_a_a_2f6e12a4e29d31bc96d44b511e776b18(this);
        this.a = System.currentTimeMillis();
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final void a(int i) {
    }
}
