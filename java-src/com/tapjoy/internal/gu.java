package com.tapjoy.internal;

import android.graphics.Rect;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: classes.dex */
public final class gu {
    public static final bn h = null;
    public final Rect a;
    public final String b;
    public final boolean c;
    public final String d;
    public String e;
    public String f;
    public final fn g;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gu;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gu;-><clinit>()V");
            safedk_gu_clinit_ff8add6282c5f270e454ee85c5fb3f39();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gu;-><clinit>()V");
        }
    }

    gu(Rect rect, String str, boolean z, String str2, String str3, String str4, fn fnVar) {
        this.a = rect;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = fnVar;
    }

    static void safedk_gu_clinit_ff8add6282c5f270e454ee85c5fb3f39() {
        h = new bn() { // from class: com.tapjoy.internal.gu.1
            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                boolean zN = false;
                String strM = "";
                bsVar.h();
                gq gqVarA = null;
                String strB = null;
                String strB2 = null;
                String strM2 = null;
                Rect rect = null;
                while (bsVar.j()) {
                    String strL = bsVar.l();
                    if (TtmlNode.TAG_REGION.equals(strL)) {
                        rect = (Rect) bo.b.a(bsVar);
                    } else if ("value".equals(strL)) {
                        strM2 = bsVar.m();
                    } else if (TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL.equals(strL)) {
                        zN = bsVar.n();
                    } else if ("url".equals(strL)) {
                        strM = bsVar.m();
                    } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strL)) {
                        strB2 = bsVar.b();
                    } else if ("ad_content".equals(strL)) {
                        strB = bsVar.b();
                    } else if (gq.a(strL)) {
                        gqVarA = gq.a(strL, bsVar);
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
                return new gu(rect, strM2, zN, strM, strB2, strB, gqVarA);
            }
        };
    }
}
