package com.tapjoy.internal;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: classes.dex */
public final class hb {
    public static final bn n = null;
    public hd a;
    public hd b;
    public hd c;
    public hd d;
    public int e;
    public int f;
    public String g;
    public String h;
    public String i;
    public boolean j;
    public String k;
    public gz l;
    public gz m;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hb;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hb;-><clinit>()V");
            safedk_hb_clinit_ff59417e6e1f112b1cc6e4f8de64b0d1();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hb;-><clinit>()V");
        }
    }

    public hb(bs bsVar) {
        this.e = 9;
        this.f = 10;
        this.j = false;
        bsVar.h();
        while (bsVar.j()) {
            String strL = bsVar.l();
            if ("x".equals(strL)) {
                this.a = hd.a(bsVar.m());
            } else if ("y".equals(strL)) {
                this.b = hd.a(bsVar.m());
            } else if ("width".equals(strL)) {
                this.c = hd.a(bsVar.m());
            } else if ("height".equals(strL)) {
                this.d = hd.a(bsVar.m());
            } else if ("url".equals(strL)) {
                this.g = bsVar.m();
            } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strL)) {
                this.h = bsVar.m();
            } else if ("ad_content".equals(strL)) {
                this.i = bsVar.m();
            } else if (TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL.equals(strL)) {
                this.j = bsVar.n();
            } else if ("value".equals(strL)) {
                this.k = bsVar.m();
            } else if ("image".equals(strL)) {
                this.l = (gz) gz.e.a(bsVar);
            } else if ("image_clicked".equals(strL)) {
                this.m = (gz) gz.e.a(bsVar);
            } else if ("align".equals(strL)) {
                String strM = bsVar.m();
                if (TtmlNode.LEFT.equals(strM)) {
                    this.e = 9;
                } else if (TtmlNode.RIGHT.equals(strM)) {
                    this.e = 11;
                } else if (TtmlNode.CENTER.equals(strM)) {
                    this.e = 14;
                } else {
                    bsVar.s();
                }
            } else if ("valign".equals(strL)) {
                String strM2 = bsVar.m();
                if ("top".equals(strM2)) {
                    this.f = 10;
                } else if ("middle".equals(strM2)) {
                    this.f = 15;
                } else if ("bottom".equals(strM2)) {
                    this.f = 12;
                } else {
                    bsVar.s();
                }
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
    }

    static void safedk_hb_clinit_ff59417e6e1f112b1cc6e4f8de64b0d1() {
        n = new bn() { // from class: com.tapjoy.internal.hb.1
            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                return new hb(bsVar);
            }
        };
    }
}
