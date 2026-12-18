package com.mintegral.msdk.rover;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.click.CommonJumpLoader;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: RoverDoing.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static String b;
    private CampaignEx d;
    private Context e;
    private List<e> c = new ArrayList();
    d a = new d() { // from class: com.mintegral.msdk.rover.c.1
        @Override // com.mintegral.msdk.rover.d
        public final void a(String str, int i, int i2, String str2, String str3) {
            c.a(c.this, str, i, i2, 0, str2, str3);
        }

        @Override // com.mintegral.msdk.rover.d
        public final void a(String str, int i, int i2, int i3, String str2, String str3) {
            c.a(c.this, str, i, i2, i3, str2, str3);
        }

        @Override // com.mintegral.msdk.rover.d
        public final void b(String str, int i, int i2, int i3, String str2, String str3) {
            c.a(c.this, str, i, i2, i3, str2, str3);
        }
    };
    private Map<String, String> f = new HashMap();

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/rover/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/rover/c;-><clinit>()V");
            safedk_c_clinit_94b759efcad1c1542a764e209544b855();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/rover/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_94b759efcad1c1542a764e209544b855() {
        b = "0";
    }

    public c(CampaignEx campaignEx, Context context) {
        CommonJumpLoader commonJumpLoader = new CommonJumpLoader(context, true);
        this.d = campaignEx;
        this.e = context;
        commonJumpLoader.a("2", b, campaignEx, new com.mintegral.msdk.click.d() { // from class: com.mintegral.msdk.rover.c.3
            @Override // com.mintegral.msdk.click.d
            public final void a(Object obj) {
                if (c.this.d != null && c.this.d.getRoverIsPost() == 1) {
                    c.b(c.this);
                }
            }

            @Override // com.mintegral.msdk.click.d
            public final void a(Object obj, String str) {
                if (c.this.d != null && c.this.d.getRoverIsPost() == 1) {
                    c.b(c.this);
                }
            }
        }, this.a);
    }

    static /* synthetic */ void a(c cVar, String str, int i, int i2, int i3, String str2, String str3) {
        try {
            if (cVar.f == null) {
                cVar.f = new HashMap();
            }
            if (!cVar.f.containsKey(str)) {
                cVar.f.put(str, null);
                if (TextUtils.isEmpty(str) || !str.contains("data:*/*;charset=utf-8;base64")) {
                    e eVar = new e();
                    eVar.a(str);
                    eVar.a(i);
                    eVar.b(i2);
                    eVar.c(i3);
                    eVar.b(com.mintegral.msdk.base.utils.a.b(str2));
                    eVar.c(str3 == null ? "" : com.mintegral.msdk.base.utils.a.b(str3));
                    if (cVar.c != null) {
                        cVar.c.add(eVar);
                    } else {
                        cVar.c = new ArrayList();
                        cVar.c.add(eVar);
                    }
                }
            }
        } catch (Exception e) {
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    static /* synthetic */ void b(c cVar) {
        if (cVar.e == null) {
            return;
        }
        com.mintegral.msdk.base.common.d.a aVar = new com.mintegral.msdk.base.common.d.a(cVar.e);
        f fVar = new f() { // from class: com.mintegral.msdk.rover.c.2
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            Looper.prepare();
        }
        aVar.a(cVar.d, cVar.c, fVar);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        Looper.loop();
    }
}
