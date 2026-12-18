package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class gt extends gs {
    public static final bn d = null;
    public ArrayList a = new ArrayList();
    public Map b;
    public float c;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gt;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gt;-><clinit>()V");
            safedk_gt_clinit_c10099e201688427d27ff2988f7d4b22();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gt;-><clinit>()V");
        }
    }

    public gt(bs bsVar) {
        bsVar.h();
        String strB = null;
        String strB2 = null;
        while (bsVar.j()) {
            String strL = bsVar.l();
            if ("layouts".equals(strL)) {
                bsVar.a(this.a, hc.d);
            } else if ("meta".equals(strL)) {
                this.b = bsVar.d();
            } else if ("max_show_time".equals(strL)) {
                this.c = (float) bsVar.p();
            } else if ("ad_content".equals(strL)) {
                strB2 = bsVar.b();
            } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strL)) {
                strB = bsVar.b();
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
        if (this.a != null) {
            for (hc hcVar : this.a) {
                if (hcVar.c != null) {
                    for (hb hbVar : hcVar.c) {
                        if (hbVar.i == null) {
                            hbVar.i = strB2;
                        }
                        if (hbVar.h == null) {
                            hbVar.h = strB;
                        }
                    }
                }
            }
        }
    }

    static void safedk_gt_clinit_c10099e201688427d27ff2988f7d4b22() {
        d = new bn() { // from class: com.tapjoy.internal.gt.1
            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                return new gt(bsVar);
            }
        };
    }
}
