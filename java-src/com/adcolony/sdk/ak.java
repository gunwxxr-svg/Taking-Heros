package com.adcolony.sdk;

import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
class ak {
    static final int a = 5;
    static final int b = 1;
    static final int c = 3;
    static final int d = 0;
    static final int e = 1;
    private static int f;
    private static HashMap<String, Integer> g;
    private static HashMap<String, Integer> h;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ak;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ak;-><clinit>()V");
            safedk_ak_clinit_eb3e27d707bf2df5476b7a48fb19137f();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ak;-><clinit>()V");
        }
    }

    ak() {
    }

    static void safedk_ak_clinit_eb3e27d707bf2df5476b7a48fb19137f() {
        g = new HashMap<>();
        h = new HashMap<>();
    }

    static boolean a(int i, Bundle bundle) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        switch (i) {
            case 0:
                if (iCurrentTimeMillis - f < 5) {
                    return true;
                }
                f = iCurrentTimeMillis;
                return false;
            case 1:
                if (bundle == null) {
                    return false;
                }
                String string = bundle.getString("zone_id");
                if (g.get(string) == null) {
                    g.put(string, Integer.valueOf(iCurrentTimeMillis));
                }
                if (h.get(string) == null) {
                    h.put(string, 0);
                }
                if (iCurrentTimeMillis - g.get(string).intValue() > 1) {
                    h.put(string, 1);
                    g.put(string, Integer.valueOf(iCurrentTimeMillis));
                    return false;
                }
                int iIntValue = h.get(string).intValue() + 1;
                h.put(string, Integer.valueOf(iIntValue));
                return iIntValue > 3;
            default:
                return false;
        }
    }
}
