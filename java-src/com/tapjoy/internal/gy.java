package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
final class gy extends gq implements fr {
    public static final bn a = null;
    private final String b;
    private final String c;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gy;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gy;-><clinit>()V");
            safedk_gy_clinit_955ab455483fdffd7375be2ef8d2880d();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gy;-><clinit>()V");
        }
    }

    gy(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    @Override // com.tapjoy.internal.fr
    public final String a() {
        return this.b;
    }

    @Override // com.tapjoy.internal.fr
    public final String b() {
        return this.c;
    }

    static void safedk_gy_clinit_955ab455483fdffd7375be2ef8d2880d() {
        a = new bn() { // from class: com.tapjoy.internal.gy.1
            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                String strC = "";
                String strC2 = "";
                bsVar.h();
                while (bsVar.j()) {
                    String strL = bsVar.l();
                    if ("campaign_id".equals(strL)) {
                        strC = bsVar.c("");
                    } else if ("product_id".equals(strL)) {
                        strC2 = bsVar.c("");
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
                return new gy(strC, strC2);
            }
        };
    }
}
