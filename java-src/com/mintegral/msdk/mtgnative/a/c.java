package com.mintegral.msdk.mtgnative.a;

import com.mintegral.msdk.out.Campaign;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AdmobCache.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends b<String, List<Campaign>> {
    private static Map<String, Map<Long, Object>> a;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgnative/a/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgnative/a/c;-><clinit>()V");
            safedk_c_clinit_018ee3fc9db963916e7a0900b0173362();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgnative/a/c;-><clinit>()V");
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

    static void safedk_c_clinit_018ee3fc9db963916e7a0900b0173362() {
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
