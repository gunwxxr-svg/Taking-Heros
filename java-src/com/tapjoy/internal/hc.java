package com.tapjoy.internal;

import android.graphics.PointF;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class hc {
    public static final bn d = null;
    public af a;
    public PointF b;
    public ArrayList c = new ArrayList();

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hc;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hc;-><clinit>()V");
            safedk_hc_clinit_205ea77687539091b3d07fd066173242();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hc;-><clinit>()V");
        }
    }

    public hc(bs bsVar) {
        this.a = af.a;
        bsVar.h();
        while (bsVar.j()) {
            String strL = bsVar.l();
            if (TJAdUnitConstants.String.BUTTONS.equals(strL)) {
                if (bsVar.k() == bx.a) {
                    bsVar.a(this.c, hb.n);
                } else {
                    bsVar.s();
                }
            } else if ("window_aspect_ratio".equals(strL)) {
                if (bsVar.a()) {
                    PointF pointF = new PointF();
                    bsVar.h();
                    while (bsVar.j()) {
                        String strL2 = bsVar.l();
                        if ("width".equals(strL2)) {
                            pointF.x = (float) bsVar.p();
                        } else if ("height".equals(strL2)) {
                            pointF.y = (float) bsVar.p();
                        } else {
                            bsVar.s();
                        }
                    }
                    bsVar.i();
                    if (pointF.x != 0.0f && pointF.y != 0.0f) {
                        this.b = pointF;
                    }
                } else {
                    bsVar.s();
                }
            } else if ("orientation".equals(strL)) {
                String strM = bsVar.m();
                if ("landscape".equals(strM)) {
                    this.a = af.c;
                } else if ("portrait".equals(strM)) {
                    this.a = af.b;
                }
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
    }

    static void safedk_hc_clinit_205ea77687539091b3d07fd066173242() {
        d = new bn() { // from class: com.tapjoy.internal.hc.1
            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                return new hc(bsVar);
            }
        };
    }
}
