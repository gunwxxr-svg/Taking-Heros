package com.mintegral.msdk.base.b;

import com.mintegral.msdk.out.Campaign;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CTtimeDao.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends a<Campaign> {
    private static final String b = null;
    private static c c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/b/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/b/c;-><clinit>()V");
            safedk_c_clinit_1d8a055972e7409bf5ceb326493c509a();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/b/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_1d8a055972e7409bf5ceb326493c509a() {
        b = c.class.getName();
    }

    private c(h hVar) {
        super(hVar);
    }

    public static c a(h hVar) {
        if (c == null) {
            c = new c(hVar);
        }
        return c;
    }

    public final synchronized void a(Long l) {
        try {
            String str = "t_time<" + (System.currentTimeMillis() - (l.longValue() * 1000));
            if (b() != null) {
                b().delete("c_t_time", str, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
