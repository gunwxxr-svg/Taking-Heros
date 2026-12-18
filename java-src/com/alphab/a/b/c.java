package com.alphab.a.b;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReqCampaignManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends b {
    private String i;
    private List<String> j;
    private String k;
    private String l;
    private int m;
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

    /* JADX WARN: Type inference failed for: r2v1, types: [com.alphab.a.b.c$1] */
    public static AnonymousClass1 safedk_c$1_init_b530cf5c913bfd83f1a5cee506e6fc8e(c p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/a/b/c$1;-><init>(Lcom/alphab/a/b/c;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/a/b/c$1;-><init>(Lcom/alphab/a/b/c;)V");
        ?? r2 = new com.mintegral.msdk.base.common.e.a() { // from class: com.alphab.a.b.c.1
            public static void safedk_d_c_970140ace0d44a85f8b0c1d9cb43ac3b(l p1) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/net/a/d;->c(Lcom/mintegral/msdk/base/common/net/l;)V");
                if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/a/d;->c(Lcom/mintegral/msdk/base/common/net/l;)V");
                    com.mintegral.msdk.base.common.net.a.d.c(p1);
                    startTimeStats2.stopMeasure("Lcom/mintegral/msdk/base/common/net/a/d;->c(Lcom/mintegral/msdk/base/common/net/l;)V");
                }
            }

            public static void safedk_h_a_cf304e6d15baf58d9d6f4473bf40c70c(String p1, String p2) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/String;)V");
                    h.a(p1, p2);
                    startTimeStats2.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/String;)V");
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

            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                c.a(c.this, c.this.j, c.this.k);
                String strA = "";
                try {
                    safedk_d_c_970140ace0d44a85f8b0c1d9cb43ac3b(c.this.e);
                } catch (Exception e) {
                    safedk_h_a_cf304e6d15baf58d9d6f4473bf40c70c(c.this.i, e.getMessage());
                }
                if (c.this.e != null) {
                    strA = com.alphab.a.a.a(safedk_l_b_76905a850abe3e5c4bc29aabd5f864e0(c.this.e));
                }
                if (!TextUtils.isEmpty(strA)) {
                    c.this.b = com.alphab.a.c + "?p=" + strA;
                }
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        };
        startTimeStats.stopMeasure("Lcom/alphab/a/b/c$1;-><init>(Lcom/alphab/a/b/c;)V");
        return r2;
    }

    public static String safedk_c_a_cfc90b8fbb2b6cc2b75bbc05af7ce786(String p0, Context p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->a(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->a(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;");
        String strA = com.mintegral.msdk.base.utils.c.a(p0, p1);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->a(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;");
        return strA;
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

    public static void safedk_h_a_cf304e6d15baf58d9d6f4473bf40c70c(String p0, String p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/String;)V");
            h.a(p0, p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/String;)V");
        }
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

    public final void a(String str) {
        this.l = str;
    }

    public final void a(int i) {
        this.m = i;
    }

    public c(Context context) {
        super(context);
        this.i = "ReqCampaignManager";
        this.l = "1";
        this.m = 0;
        this.o = safedk_c$1_init_b530cf5c913bfd83f1a5cee506e6fc8e(this);
        this.e = safedk_l_init_e73dab9640e07c828fdae1b871664590();
    }

    public final void a(List<String> list, String str) {
        if (list != null) {
            this.j = list;
            this.k = str;
            if (this.o != null) {
                com.alphab.i.c.a(this.a).a().a(this.o, new com.mintegral.msdk.base.common.e.a.b() { // from class: com.alphab.a.b.c.2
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
                        if (i == safedk_getSField_I_e_bfe21fc449f2d8937350ade681831f67() && c.this.a != null && c.this.h != null) {
                            c.this.h.sendEmptyMessage(c.this.c);
                        }
                    }
                });
            }
        }
    }

    @Override // com.alphab.a.b.b
    protected final void a(l lVar) {
        super.a(lVar);
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "clever_type", this.l);
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "ad_num", "1");
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "tnum", "0");
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "only_impression", "1");
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "ping_mode", "1");
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "offset", "0");
        safedk_h_a_cf304e6d15baf58d9d6f4473bf40c70c(this.i, "cleverTypeUpValue:" + this.m);
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "clever_update", new StringBuilder().append(this.m).toString());
        if (this.l.equals("2")) {
            safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "pkg_source", safedk_c_a_cfc90b8fbb2b6cc2b75bbc05af7ce786(this.n, this.a));
        }
    }

    static /* synthetic */ void a(c cVar, List list, String str) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    TextUtils.isEmpty(str);
                    JSONArray jSONArray = new JSONArray();
                    int size = list.size();
                    if (cVar.l.equals("2")) {
                        cVar.n = (String) list.get(0);
                    }
                    for (int i = 0; i < size; i++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(TtmlNode.TAG_P, list.get(i));
                        jSONObject.put("v", "");
                        jSONArray.put(jSONObject);
                    }
                    String strSafedk_a_b_d273da10546acbc2d6480f49686f2747 = safedk_a_b_d273da10546acbc2d6480f49686f2747(jSONArray.toString());
                    if (cVar.e != null && cVar.a != null) {
                        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(cVar.e, "clever", strSafedk_a_b_d273da10546acbc2d6480f49686f2747);
                        cVar.a(cVar.e);
                    }
                }
            } catch (Throwable th) {
                if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                    th.printStackTrace();
                }
            }
        }
    }
}
