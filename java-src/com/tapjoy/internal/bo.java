package com.tapjoy.internal;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class bo {
    public static final bn a = null;
    public static final bn b = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/bo;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/bo;-><clinit>()V");
            safedk_bo_clinit_835aa99d28ec8b7d4f1f82b6ec6e7348();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/bo;-><clinit>()V");
        }
    }

    static void safedk_bo_clinit_835aa99d28ec8b7d4f1f82b6ec6e7348() {
        a = new bn() { // from class: com.tapjoy.internal.bo.1
            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                Point point = new Point();
                bsVar.h();
                while (bsVar.j()) {
                    String strL = bsVar.l();
                    if ("x".equals(strL)) {
                        point.x = bsVar.r();
                    } else if ("y".equals(strL)) {
                        point.y = bsVar.r();
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
                return point;
            }
        };
        b = new bn() { // from class: com.tapjoy.internal.bo.2
            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                Rect rect = new Rect();
                switch (AnonymousClass3.a[bsVar.k().ordinal()]) {
                    case 1:
                        bsVar.f();
                        rect.left = bsVar.r();
                        rect.top = bsVar.r();
                        rect.right = bsVar.r();
                        rect.bottom = bsVar.r();
                        while (bsVar.j()) {
                            bsVar.s();
                        }
                        bsVar.g();
                        return rect;
                    case 2:
                        bsVar.h();
                        while (bsVar.j()) {
                            String strL = bsVar.l();
                            if (TtmlNode.LEFT.equals(strL)) {
                                rect.left = bsVar.r();
                            } else if ("top".equals(strL)) {
                                rect.top = bsVar.r();
                            } else if (TtmlNode.RIGHT.equals(strL)) {
                                rect.right = bsVar.r();
                            } else if ("bottom".equals(strL)) {
                                rect.bottom = bsVar.r();
                            } else {
                                bsVar.s();
                            }
                        }
                        bsVar.i();
                        return rect;
                    default:
                        throw new IllegalStateException("Unexpected token: " + bsVar.k());
                }
            }
        };
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.bo$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/bo$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/bo$3;-><clinit>()V");
                safedk_bo$3_clinit_fd82f8399e523ec3fb6f9ba3a60a1701();
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/bo$3;-><clinit>()V");
            }
        }

        static void safedk_bo$3_clinit_fd82f8399e523ec3fb6f9ba3a60a1701() {
            a = new int[bx.values().length];
            try {
                a[bx.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[bx.c.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }
}
