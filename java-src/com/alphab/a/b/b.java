package com.alphab.a.b;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.out.MTGConfiguration;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: compiled from: AlphabReqImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    protected Context a;
    protected String b;
    protected l e;
    protected l f;
    protected f g;
    protected int c = 0;
    protected int d = 1;
    protected Handler h = new Handler(Looper.getMainLooper()) { // from class: com.alphab.a.b.b.1
        /* JADX WARN: Type inference failed for: r2v1, types: [com.alphab.a.b.b$1$1] */
        public static C00091 safedk_b$1$1_init_b605f5e4369e813cdfcc35a5e294a745(AnonymousClass1 p0) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/a/b/b$1$1;-><init>(Lcom/alphab/a/b/b$1;)V");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/a/b/b$1$1;-><init>(Lcom/alphab/a/b/b$1;)V");
            ?? r2 = new f() { // from class: com.alphab.a.b.b.1.1
            };
            startTimeStats.stopMeasure("Lcom/alphab/a/b/b$1$1;-><init>(Lcom/alphab/a/b/b$1;)V");
            return r2;
        }

        public static com.mintegral.msdk.base.common.e.a safedk_c_a_6d04cbdcb9385e84548bee65c4ce034f(com.mintegral.msdk.base.common.net.c p0, String p1, l p2, com.mintegral.msdk.base.common.net.d p3) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/net/c;->a(Ljava/lang/String;Lcom/mintegral/msdk/base/common/net/l;Lcom/mintegral/msdk/base/common/net/d;)Lcom/mintegral/msdk/base/common/e/a;");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/c;->a(Ljava/lang/String;Lcom/mintegral/msdk/base/common/net/l;Lcom/mintegral/msdk/base/common/net/d;)Lcom/mintegral/msdk/base/common/e/a;");
            com.mintegral.msdk.base.common.e.a aVarA = p0.a(p1, p2, (com.mintegral.msdk.base.common.net.d<?>) p3);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/c;->a(Ljava/lang/String;Lcom/mintegral/msdk/base/common/net/l;Lcom/mintegral/msdk/base/common/net/d;)Lcom/mintegral/msdk/base/common/e/a;");
            return aVarA;
        }

        public static com.mintegral.msdk.base.common.e.a safedk_e_b_29bf52c8fa4023df92d42df4c26b9697(e p0, String p1, l p2, com.mintegral.msdk.base.common.net.d p3) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/a/b/e;->b(Ljava/lang/String;Lcom/mintegral/msdk/base/common/net/l;Lcom/mintegral/msdk/base/common/net/d;)Lcom/mintegral/msdk/base/common/e/a;");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/a/b/e;->b(Ljava/lang/String;Lcom/mintegral/msdk/base/common/net/l;Lcom/mintegral/msdk/base/common/net/d;)Lcom/mintegral/msdk/base/common/e/a;");
            com.mintegral.msdk.base.common.e.a aVarB = p0.b(p1, p2, p3);
            startTimeStats.stopMeasure("Lcom/alphab/a/b/e;->b(Ljava/lang/String;Lcom/mintegral/msdk/base/common/net/l;Lcom/mintegral/msdk/base/common/net/d;)Lcom/mintegral/msdk/base/common/e/a;");
            return aVarB;
        }

        public static e safedk_e_init_1d4eb0bb832fed45a9484b64a09e0db8(Context p0, com.mintegral.msdk.base.common.e.b p1) {
            Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/a/b/e;-><init>(Landroid/content/Context;Lcom/mintegral/msdk/base/common/e/b;)V");
            if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/a/b/e;-><init>(Landroid/content/Context;Lcom/mintegral/msdk/base/common/e/b;)V");
            e eVar = new e(p0, p1);
            startTimeStats.stopMeasure("Lcom/alphab/a/b/e;-><init>(Landroid/content/Context;Lcom/mintegral/msdk/base/common/e/b;)V");
            return eVar;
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

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what == b.this.c) {
                if (b.this.a != null) {
                    e eVarSafedk_e_init_1d4eb0bb832fed45a9484b64a09e0db8 = safedk_e_init_1d4eb0bb832fed45a9484b64a09e0db8(b.this.a, com.alphab.i.c.a(b.this.a).b().a());
                    if (TextUtils.isEmpty(b.this.b)) {
                        return;
                    }
                    safedk_c_a_6d04cbdcb9385e84548bee65c4ce034f(eVarSafedk_e_init_1d4eb0bb832fed45a9484b64a09e0db8, b.this.b, safedk_l_init_e73dab9640e07c828fdae1b871664590(), safedk_b$1$1_init_b605f5e4369e813cdfcc35a5e294a745(this));
                    return;
                }
                return;
            }
            if (message.what == b.this.d) {
                e eVarSafedk_e_init_1d4eb0bb832fed45a9484b64a09e0db9 = safedk_e_init_1d4eb0bb832fed45a9484b64a09e0db8(b.this.a, com.alphab.i.c.a(b.this.a).b().a());
                safedk_h_a_cf304e6d15baf58d9d6f4473bf40c70c("AlphabReqImpl", "setting  is request");
                safedk_e_b_29bf52c8fa4023df92d42df4c26b9697(eVarSafedk_e_init_1d4eb0bb832fed45a9484b64a09e0db9, com.alphab.a.b, b.this.f, b.this.g);
            }
        }
    };

    public static String safedk_CommonMD5_getMD5_29ab6374d8eeb5262ac80d607d9dc073(String p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/CommonMD5;->getMD5(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/CommonMD5;->getMD5(Ljava/lang/String;)Ljava/lang/String;");
        String md5 = CommonMD5.getMD5(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/CommonMD5;->getMD5(Ljava/lang/String;)Ljava/lang/String;");
        return md5;
    }

    public static com.mintegral.msdk.base.controller.a safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
        com.mintegral.msdk.base.controller.a aVarD = com.mintegral.msdk.base.controller.a.d();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->d()Lcom/mintegral/msdk/base/controller/a;");
        return aVarD;
    }

    public static String safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(com.mintegral.msdk.base.controller.a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
        String strK = p0.k();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->k()Ljava/lang/String;");
        return strK;
    }

    public static String safedk_a_l_b0dddce49064352e00eca5ff67bb7c50(com.mintegral.msdk.base.controller.a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->l()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->l()Ljava/lang/String;");
        String strL = p0.l();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->l()Ljava/lang/String;");
        return strL;
    }

    public static String safedk_c_a_2054f0d74b963358a2d264f30233f02d() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->a()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->a()Ljava/lang/String;");
        String strA = com.mintegral.msdk.base.utils.c.a();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->a()Ljava/lang/String;");
        return strA;
    }

    public static String safedk_c_b_a043cb3a224abde757d0396a117fa8b2() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->b()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->b()Ljava/lang/String;");
        String strB = com.mintegral.msdk.base.utils.c.b();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->b()Ljava/lang/String;");
        return strB;
    }

    public static String safedk_c_c_19ead0e40fe31aa56e6bc2fd1482afc3() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->c()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->c()Ljava/lang/String;");
        String strC = com.mintegral.msdk.base.utils.c.c();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->c()Ljava/lang/String;");
        return strC;
    }

    public static String safedk_c_e_1f636d48f8a4cb3925791384e11fe2cc(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->e(Landroid/content/Context;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->e(Landroid/content/Context;)Ljava/lang/String;");
        String strE = com.mintegral.msdk.base.utils.c.e(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->e(Landroid/content/Context;)Ljava/lang/String;");
        return strE;
    }

    public static String safedk_c_e_d099366136cc40df2b04a84b6239f8b9() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->e()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->e()Ljava/lang/String;");
        String strE = com.mintegral.msdk.base.utils.c.e();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->e()Ljava/lang/String;");
        return strE;
    }

    public static String safedk_c_f_721d4aa9477f923507bd27728fb7e4ca() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->f()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->f()Ljava/lang/String;");
        String strF = com.mintegral.msdk.base.utils.c.f();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->f()Ljava/lang/String;");
        return strF;
    }

    public static int safedk_c_f_ba38d8135fa102728ab73d9a7f57019b(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->f(Landroid/content/Context;)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->f(Landroid/content/Context;)I");
        int iF = com.mintegral.msdk.base.utils.c.f(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->f(Landroid/content/Context;)I");
        return iF;
    }

    public static int safedk_c_h_16f0c28ae9098733b184a0a566d35616(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->h(Landroid/content/Context;)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->h(Landroid/content/Context;)I");
        int iH = com.mintegral.msdk.base.utils.c.h(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->h(Landroid/content/Context;)I");
        return iH;
    }

    public static String safedk_c_h_40da2543f123bd71099a6dd864558cb3() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->h()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->h()Ljava/lang/String;");
        String strH = com.mintegral.msdk.base.utils.c.h();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->h()Ljava/lang/String;");
        return strH;
    }

    public static String safedk_c_i_0231249419490303a111b3f8e52c3b88(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->i(Landroid/content/Context;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->i(Landroid/content/Context;)Ljava/lang/String;");
        String strI = com.mintegral.msdk.base.utils.c.i(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->i(Landroid/content/Context;)Ljava/lang/String;");
        return strI;
    }

    public static int safedk_c_j_9a2652f95dce8664de69a84a80eeb4ec(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->j(Landroid/content/Context;)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->j(Landroid/content/Context;)I");
        int iJ = com.mintegral.msdk.base.utils.c.j(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->j(Landroid/content/Context;)I");
        return iJ;
    }

    public static String safedk_c_k_0c889d6f4459613d1100c87aa103515b() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->k()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->k()Ljava/lang/String;");
        String strK = com.mintegral.msdk.base.utils.c.k();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->k()Ljava/lang/String;");
        return strK;
    }

    public static int safedk_c_k_ecbc92fcc3faa4602d8d73da1fc007d2(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->k(Landroid/content/Context;)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->k(Landroid/content/Context;)I");
        int iK = com.mintegral.msdk.base.utils.c.k(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->k(Landroid/content/Context;)I");
        return iK;
    }

    public static String safedk_c_l_24cbee35a4178596ee06bb0799d47878(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->l(Landroid/content/Context;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->l(Landroid/content/Context;)Ljava/lang/String;");
        String strL = com.mintegral.msdk.base.utils.c.l(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->l(Landroid/content/Context;)Ljava/lang/String;");
        return strL;
    }

    public static int safedk_c_n_f06b59f4840d6cdea6c101d7399904dd(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->n(Landroid/content/Context;)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->n(Landroid/content/Context;)I");
        int iN = com.mintegral.msdk.base.utils.c.n(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->n(Landroid/content/Context;)I");
        return iN;
    }

    public static String safedk_c_o_daf9733689ab139eb922c7c61cbddc55(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->o(Landroid/content/Context;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->o(Landroid/content/Context;)Ljava/lang/String;");
        String strO = com.mintegral.msdk.base.utils.c.o(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->o(Landroid/content/Context;)Ljava/lang/String;");
        return strO;
    }

    public static void safedk_d_a_9b2482b46c4492c869f883a4188b0fc4(l p0, Context p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/net/a/d;->a(Lcom/mintegral/msdk/base/common/net/l;Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/a/d;->a(Lcom/mintegral/msdk/base/common/net/l;Landroid/content/Context;)V");
            com.mintegral.msdk.base.common.net.a.d.a(p0, p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/a/d;->a(Lcom/mintegral/msdk/base/common/net/l;Landroid/content/Context;)V");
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

    public b(Context context) {
        this.a = context;
    }

    protected void a(l lVar) {
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "app_id", safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()));
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "sign", safedk_CommonMD5_getMD5_29ab6374d8eeb5262ac80d607d9dc073(safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9()) + safedk_a_l_b0dddce49064352e00eca5ff67bb7c50(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9())));
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "platform", "1");
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, Build.VERSION.RELEASE);
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, CampaignEx.JSON_KEY_PACKAGE_NAME, safedk_c_l_24cbee35a4178596ee06bb0799d47878(this.a));
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "app_version_name", safedk_c_i_0231249419490303a111b3f8e52c3b88(this.a));
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "app_version_code", new StringBuilder().append(safedk_c_h_16f0c28ae9098733b184a0a566d35616(this.a)).toString());
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "orientation", new StringBuilder().append(safedk_c_f_ba38d8135fa102728ab73d9a7f57019b(this.a)).toString());
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "model", safedk_c_c_19ead0e40fe31aa56e6bc2fd1482afc3());
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "brand", safedk_c_e_d099366136cc40df2b04a84b6239f8b9());
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, ApiHelperImpl.PARAM_GAID, safedk_c_k_0c889d6f4459613d1100c87aa103515b());
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, Constants.RequestParameters.NETWORK_MNC, safedk_c_b_a043cb3a224abde757d0396a117fa8b2());
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, Constants.RequestParameters.NETWORK_MCC, safedk_c_a_2054f0d74b963358a2d264f30233f02d());
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "network_type", new StringBuilder().append(safedk_c_n_f06b59f4840d6cdea6c101d7399904dd(this.a)).toString());
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, SchemaSymbols.ATTVAL_LANGUAGE, safedk_c_e_1f636d48f8a4cb3925791384e11fe2cc(this.a));
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "timezone", safedk_c_h_40da2543f123bd71099a6dd864558cb3());
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "useragent", safedk_c_f_721d4aa9477f923507bd27728fb7e4ca());
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, com.safedk.android.utils.d.g, MTGConfiguration.SDK_VERSION);
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "gp_version", safedk_c_o_daf9733689ab139eb922c7c61cbddc55(this.a));
        safedk_l_a_2723f7323c6ef1216952b4f326f3bb89(lVar, "screen_size", safedk_c_j_9a2652f95dce8664de69a84a80eeb4ec(this.a) + "x" + safedk_c_k_ecbc92fcc3faa4602d8d73da1fc007d2(this.a));
        safedk_d_a_9b2482b46c4492c869f883a4188b0fc4(lVar, this.a);
    }
}
