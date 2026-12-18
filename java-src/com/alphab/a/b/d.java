package com.alphab.a.b;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.common.net.l;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReqPKGAndReportManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends b {
    private l i;
    private String j;
    private String k;
    private List<String> l;
    private String m;
    private String n;
    private com.mintegral.msdk.base.common.e.a o;

    public static String safedk_a_b_d273da10546acbc2d6480f49686f2747(String p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/a;->b(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/a;->b(Ljava/lang/String;)Ljava/lang/String;");
        String strB = com.mintegral.msdk.base.utils.a.b(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/a;->b(Ljava/lang/String;)Ljava/lang/String;");
        return strB;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.alphab.a.b.d$1] */
    public static AnonymousClass1 safedk_d$1_init_35de67569b887cc4ecc06452ad7386c8(d p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/a/b/d$1;-><init>(Lcom/alphab/a/b/d;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/a/b/d$1;-><init>(Lcom/alphab/a/b/d;)V");
        ?? r2 = new com.mintegral.msdk.base.common.e.a() { // from class: com.alphab.a.b.d.1
            public static void safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(l p1, String p2, String p3) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/net/l;->a(Ljava/lang/String;Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/l;->a(Ljava/lang/String;Ljava/lang/String;)V");
                    p1.a(p2, p3);
                    startTimeStats2.stopMeasure("Lcom/mintegral/msdk/base/common/net/l;->a(Ljava/lang/String;Ljava/lang/String;)V");
                }
            }

            public static String safedk_l_b_76905a850abe3e5c4bc29aabd5f864e0(l p1) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/net/l;->b()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/l;->b()Ljava/lang/String;");
                String strB = p1.b();
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/base/common/net/l;->b()Ljava/lang/String;");
                return strB;
            }

            public static l safedk_l_init_e73dab9640e07c828fdae1b871664590() {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/net/l;-><init>()V");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return null;
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/l;-><init>()V");
                l lVar = new l();
                startTimeStats2.stopMeasure("Lcom/mintegral/msdk/base/common/net/l;-><init>()V");
                return lVar;
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                String strA;
                d.a(d.this, d.this.j, d.this.k, d.this.l, d.this.m, d.this.n);
                if (d.this.i == null) {
                    strA = "";
                } else {
                    strA = com.alphab.a.a.a(safedk_l_b_76905a850abe3e5c4bc29aabd5f864e0(d.this.i));
                }
                d.this.f = safedk_l_init_e73dab9640e07c828fdae1b871664590();
                safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(d.this.f, TtmlNode.TAG_P, strA);
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        };
        startTimeStats.stopMeasure("Lcom/alphab/a/b/d$1;-><init>(Lcom/alphab/a/b/d;)V");
        return r2;
    }

    public static String safedk_getSField_String_r_a3fdfe63c351ebc87f0a50b6bfa353bf() {
        Logger.d("Mintegral|SafeDK: SField> Lcom/mintegral/msdk/base/common/a;->r:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/a;->r:Ljava/lang/String;");
        String str = com.mintegral.msdk.base.common.a.r;
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/a;->r:Ljava/lang/String;");
        return str;
    }

    public static boolean safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b() {
        Logger.d("Mintegral|SafeDK: SField> Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
        boolean z = MIntegralConstans.DEBUG;
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/MIntegralConstans;->DEBUG:Z");
        return z;
    }

    public static void safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(l p0, String p1, String p2) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/net/l;->a(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/l;->a(Ljava/lang/String;Ljava/lang/String;)V");
            p0.a(p1, p2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/l;->a(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public static l safedk_l_init_e73dab9640e07c828fdae1b871664590() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/net/l;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/l;-><init>()V");
        l lVar = new l();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/l;-><init>()V");
        return lVar;
    }

    public d(Context context) {
        super(context);
        this.i = safedk_l_init_e73dab9640e07c828fdae1b871664590();
        this.o = safedk_d$1_init_35de67569b887cc4ecc06452ad7386c8(this);
    }

    public final void a(f fVar) {
        this.g = fVar;
    }

    public final void a(String str, String str2, List<String> list, String str3, String str4) {
        this.j = str;
        this.k = str2;
        this.l = list;
        this.m = str3;
        this.n = str4;
        com.alphab.i.c.a(this.a).a().a(this.o, new com.mintegral.msdk.base.common.e.a.b() { // from class: com.alphab.a.b.d.2
            public static int safedk_getSField_I_e_bfe21fc449f2d8937350ade681831f67() {
                Logger.d("Mintegral|SafeDK: SField> Lcom/mintegral/msdk/base/common/e/a$a;->e:I");
                if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    return 0;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/e/a$a;->e:I");
                int i = com.mintegral.msdk.base.common.e.a.EnumC0110a.e;
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/e/a$a;->e:I");
                return i;
            }

            @Override // com.mintegral.msdk.base.common.e.a.b
            public final void a(int i) {
                if (i == safedk_getSField_I_e_bfe21fc449f2d8937350ade681831f67() && d.this.a != null && d.this.h != null) {
                    d.this.h.sendEmptyMessage(d.this.d);
                }
            }
        });
    }

    @Override // com.alphab.a.b.b
    protected final void a(l lVar) {
        super.a(lVar);
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "is_clever", safedk_getSField_String_r_a3fdfe63c351ebc87f0a50b6bfa353bf());
    }

    static /* synthetic */ void a(d dVar, String str, String str2, List list, String str3, String str4) {
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TtmlNode.TAG_P, str);
                jSONObject.put("v", str2);
                JSONArray jSONArray2 = new JSONArray();
                if (list != null && list.size() >= 0) {
                    for (int i = 0; i < list.size(); i++) {
                        jSONArray2.put(list.get(i));
                    }
                }
                jSONObject.put("ul", jSONArray2);
                jSONObject.put("kw", str3);
                jSONObject.put("fl", str4);
            } catch (Throwable th) {
                if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                    th.printStackTrace();
                }
            }
            jSONArray.put(jSONObject);
            String strSafedk_a_b_d273da10546acbc2d6480f49686f2747 = safedk_a_b_d273da10546acbc2d6480f49686f2747(jSONArray.toString());
            dVar.i = safedk_l_init_e73dab9640e07c828fdae1b871664590();
            if (dVar.i != null && dVar.a != null) {
                safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(dVar.i, "clever", strSafedk_a_b_d273da10546acbc2d6480f49686f2747);
            }
            dVar.a(dVar.i);
        } catch (Throwable th2) {
            if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                th2.printStackTrace();
            }
        }
    }
}
