package com.mintegral.msdk.mtgnative.a;

import com.mintegral.msdk.out.Campaign;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NativeCacheFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f {
    public static Map<Integer, b<String, List<Campaign>>> a;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgnative/a/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgnative/a/f;-><clinit>()V");
            safedk_f_clinit_f72e5ce01cdb9334cc10933f9087ef4c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgnative/a/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_f72e5ce01cdb9334cc10933f9087ef4c() {
        a = new HashMap();
    }

    public static b<String, List<Campaign>> a(int i) {
        b<String, List<Campaign>> eVar;
        if (a.containsKey(Integer.valueOf(i))) {
            return a.get(Integer.valueOf(i));
        }
        switch (i) {
            case 1:
                eVar = new a(i);
                break;
            case 2:
                eVar = new a(i);
                break;
            case 3:
                eVar = new d();
                break;
            case 4:
            case 5:
            default:
                eVar = new a(i);
                break;
            case 6:
                eVar = new c();
                break;
            case 7:
                eVar = new e();
                break;
        }
        a.put(Integer.valueOf(i), eVar);
        return eVar;
    }
}
