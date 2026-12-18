package com.moat.analytics.mobile.tjy;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class av implements Runnable {
    private static final long b = 0;
    private final aa a;
    private final String c;
    private final ax d;
    private ar e;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/tjy/av;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/av;-><clinit>()V");
            safedk_av_clinit_3946c2ee37526dad169261259f71e22b();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/av;-><clinit>()V");
        }
    }

    private av(String str, aa aaVar, ax axVar) {
        this.e = ar.a;
        this.a = aaVar;
        this.d = axVar;
        this.c = "https://z.moatads.com/" + str + "/android/" + "8ace5ca5da6b9adb3c0f055aad4a98c2aedf4bd7".substring(0, 7) + "/status.json";
    }

    /* synthetic */ av(String str, aa aaVar, ax axVar, at atVar) {
        this(str, aaVar, axVar);
    }

    /* JADX INFO: Infinite loop detected, blocks: 14, insns: 0 */
    private void a() {
        long jCurrentTimeMillis = 0;
        while (true) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 < b) {
                try {
                    Thread.sleep((10 + b) - jCurrentTimeMillis2);
                } catch (InterruptedException e) {
                }
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            ar arVarB = b();
            Handler handler = new Handler(Looper.getMainLooper());
            arVarB.equals(this.e);
            this.e = arVarB;
            handler.post(new aw(this, arVarB));
        }
    }

    private ar b() {
        com.moat.analytics.mobile.tjy.base.functional.a aVarA = this.a.a(this.c + "?ts=" + System.currentTimeMillis() + "&v=1.7.10");
        if (!aVarA.c()) {
            return ar.a;
        }
        u uVar = new u((String) aVarA.b());
        boolean unused = as.d = uVar.a();
        int unused2 = as.e = uVar.c();
        return uVar.b() ? ar.b : ar.a;
    }

    static void safedk_av_clinit_3946c2ee37526dad169261259f71e22b() {
        b = 90000L;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a();
        } catch (Exception e) {
            this.e = ar.a;
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }
}
