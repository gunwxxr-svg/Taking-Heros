package com.tapjoy.internal;

import android.graphics.Point;
import android.os.SystemClock;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class gw extends gs {
    public static final bn n = null;
    public gz a;
    public gz b;
    public gz c;
    public Point d;
    public gz e;
    public gz f;
    public String g;
    public fn h;
    public ArrayList i = new ArrayList();
    public ArrayList j = new ArrayList();
    public Map k;
    public long l;
    public gx m;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gw;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gw;-><clinit>()V");
            safedk_gw_clinit_ba8c30e8de445cd6b8f8621b4f5b22b5();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gw;-><clinit>()V");
        }
    }

    public gw() {
    }

    gw(bs bsVar) {
        bsVar.h();
        String strB = null;
        String strB2 = null;
        while (bsVar.j()) {
            String strL = bsVar.l();
            if ("frame".equals(strL)) {
                bsVar.h();
                while (bsVar.j()) {
                    String strL2 = bsVar.l();
                    if ("portrait".equals(strL2)) {
                        this.a = (gz) gz.e.a(bsVar);
                    } else if ("landscape".equals(strL2)) {
                        this.b = (gz) gz.e.a(bsVar);
                    } else if ("close_button".equals(strL2)) {
                        this.c = (gz) gz.e.a(bsVar);
                    } else if ("close_button_offset".equals(strL2)) {
                        this.d = (Point) bo.a.a(bsVar);
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
            } else if ("creative".equals(strL)) {
                bsVar.h();
                while (bsVar.j()) {
                    String strL3 = bsVar.l();
                    if ("portrait".equals(strL3)) {
                        this.e = (gz) gz.e.a(bsVar);
                    } else if ("landscape".equals(strL3)) {
                        this.f = (gz) gz.e.a(bsVar);
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
            } else if ("url".equals(strL)) {
                this.g = bsVar.b();
            } else if (gq.a(strL)) {
                this.h = gq.a(strL, bsVar);
            } else if ("mappings".equals(strL)) {
                bsVar.h();
                while (bsVar.j()) {
                    String strL4 = bsVar.l();
                    if ("portrait".equals(strL4)) {
                        bsVar.a(this.i, gu.h);
                    } else if ("landscape".equals(strL4)) {
                        bsVar.a(this.j, gu.h);
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
            } else if ("meta".equals(strL)) {
                this.k = bsVar.d();
            } else if ("ttl".equals(strL)) {
                this.l = ((long) (bsVar.p() * 1000.0d)) + SystemClock.elapsedRealtime();
            } else if ("no_more_today".equals(strL)) {
                this.m = (gx) gx.d.a(bsVar);
            } else if ("ad_content".equals(strL)) {
                strB = bsVar.b();
            } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strL)) {
                strB2 = bsVar.b();
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
        if (this.g == null) {
            this.g = "";
        }
        if (this.i != null) {
            for (gu guVar : this.i) {
                if (guVar.f == null) {
                    guVar.f = strB;
                }
                if (guVar.e == null) {
                    guVar.e = strB2;
                }
            }
        }
        if (this.j != null) {
            for (gu guVar2 : this.j) {
                if (guVar2.f == null) {
                    guVar2.f = strB;
                }
                if (guVar2.e == null) {
                    guVar2.e = strB2;
                }
            }
        }
    }

    public final boolean a() {
        return (this.c == null || this.a == null || this.e == null) ? false : true;
    }

    public final boolean b() {
        return (this.c == null || this.b == null || this.f == null) ? false : true;
    }

    static void safedk_gw_clinit_ba8c30e8de445cd6b8f8621b4f5b22b5() {
        n = new bn() { // from class: com.tapjoy.internal.gw.1
            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                return new gw(bsVar);
            }
        };
    }
}
