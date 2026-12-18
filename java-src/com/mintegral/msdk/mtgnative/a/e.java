package com.mintegral.msdk.mtgnative.a;

import com.mintegral.msdk.out.Campaign;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MyTargetCache.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends b<String, List<Campaign>> {
    private static Map<String, Map<Long, Object>> a;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgnative/a/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgnative/a/e;-><clinit>()V");
            safedk_e_clinit_baf30f9d5dd61c58b9e85bf44d168631();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgnative/a/e;-><clinit>()V");
        }
    }

    @Override // com.mintegral.msdk.mtgnative.a.b
    public final /* bridge */ /* synthetic */ void a(String str, List<Campaign> list) {
        a(str, list, a);
    }

    @Override // com.mintegral.msdk.mtgnative.a.b
    public final /* synthetic */ List<Campaign> b(String str, int i) {
        return a(str, a, i);
    }

    static void safedk_e_clinit_baf30f9d5dd61c58b9e85bf44d168631() {
        a = new HashMap();
    }

    @Override // com.mintegral.msdk.mtgnative.a.b
    public final void a(String str, Campaign campaign) {
        a(campaign, str, a);
    }

    @Override // com.mintegral.msdk.mtgnative.a.b
    public final void a(String str) {
        try {
            a(str, a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
