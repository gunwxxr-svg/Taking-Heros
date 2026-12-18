package com.tapjoy.internal;

import android.graphics.Point;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class gx {
    public static final bn d = null;
    public final gz a;
    public final Point b;
    public final Point c;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gx;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gx;-><clinit>()V");
            safedk_gx_clinit_7a7ca4bd36615ffa725abfb9b343c6ac();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gx;-><clinit>()V");
        }
    }

    public gx(gz gzVar, Point point, Point point2) {
        this.a = gzVar;
        this.b = point;
        this.c = point2;
    }

    static void safedk_gx_clinit_7a7ca4bd36615ffa725abfb9b343c6ac() {
        d = new bn() { // from class: com.tapjoy.internal.gx.1
            private static Point b(bs bsVar) {
                Point point = null;
                bsVar.h();
                while (bsVar.j()) {
                    if ("offset".equals(bsVar.l())) {
                        bsVar.h();
                        int iR = 0;
                        int iR2 = 0;
                        while (bsVar.j()) {
                            String strL = bsVar.l();
                            if ("x".equals(strL)) {
                                iR2 = bsVar.r();
                            } else if ("y".equals(strL)) {
                                iR = bsVar.r();
                            } else {
                                bsVar.s();
                            }
                        }
                        bsVar.i();
                        point = new Point(iR2, iR);
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
                return point;
            }

            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                bsVar.h();
                gz gzVar = null;
                Point pointB = null;
                Point pointB2 = null;
                while (bsVar.j()) {
                    String strL = bsVar.l();
                    if ("image".equals(strL)) {
                        String strM = bsVar.m();
                        if (!ct.c(strM)) {
                            gzVar = new gz(new URL(strM));
                        }
                    } else if ("landscape".equals(strL)) {
                        pointB2 = b(bsVar);
                    } else if ("portrait".equals(strL)) {
                        pointB = b(bsVar);
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
                return new gx(gzVar, pointB2, pointB);
            }
        };
    }
}
