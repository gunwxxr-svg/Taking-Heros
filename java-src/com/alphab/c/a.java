package com.alphab.c;

import android.content.Context;
import android.text.TextUtils;
import com.mintegral.msdk.base.common.net.d;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: AlphabReportTool.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static String a = "AlphabReportTool";

    /* JADX WARN: Type inference failed for: r2v1, types: [com.alphab.c.a$1] */
    public static AnonymousClass1 safedk_a$1_init_f897e3ad883c1029813f24b6d4be0ac7() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/alphab/c/a$1;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/alphab/c/a$1;-><init>()V");
        ?? r2 = new com.mintegral.msdk.base.common.d.c.b() { // from class: com.alphab.c.a.1
            public static void safedk_h_d_113c6bc832dccb15e56216db558053d3(String p0, String p1) {
                Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->d(Ljava/lang/String;Ljava/lang/String;)V");
                if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                    StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                    startTimeStats2.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->d(Ljava/lang/String;Ljava/lang/String;)V");
                    h.d(p0, p1);
                    startTimeStats2.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->d(Ljava/lang/String;Ljava/lang/String;)V");
                }
            }

            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void a(String str) {
                safedk_h_d_113c6bc832dccb15e56216db558053d3(a.a, str);
            }

            @Override // com.mintegral.msdk.base.common.d.c.b
            public final void b(String str) {
                safedk_h_d_113c6bc832dccb15e56216db558053d3(a.a, str);
            }
        };
        startTimeStats.stopMeasure("Lcom/alphab/c/a$1;-><init>()V");
        return r2;
    }

    public static com.mintegral.msdk.base.common.e.a safedk_a_b_17553ff0856cc40ce742edfc237df93a(com.mintegral.msdk.base.common.d.c.a p0, String p1, l p2, d p3) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/d/c/a;->b(Ljava/lang/String;Lcom/mintegral/msdk/base/common/net/l;Lcom/mintegral/msdk/base/common/net/d;)Lcom/mintegral/msdk/base/common/e/a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/d/c/a;->b(Ljava/lang/String;Lcom/mintegral/msdk/base/common/net/l;Lcom/mintegral/msdk/base/common/net/d;)Lcom/mintegral/msdk/base/common/e/a;");
        com.mintegral.msdk.base.common.e.a aVarB = p0.b(p1, p2, p3);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/d/c/a;->b(Ljava/lang/String;Lcom/mintegral/msdk/base/common/net/l;Lcom/mintegral/msdk/base/common/net/d;)Lcom/mintegral/msdk/base/common/e/a;");
        return aVarB;
    }

    public static void safedk_a_c_d0de1ce1ac99b8d744684f75ed559462(com.mintegral.msdk.base.common.d.c.a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/d/c/a;->c()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/d/c/a;->c()V");
            p0.c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/d/c/a;->c()V");
        }
    }

    public static com.mintegral.msdk.base.common.d.c.a safedk_a_init_3e7bf8e4a8f12f085b87ec87648c9394(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/d/c/a;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/d/c/a;-><init>(Landroid/content/Context;)V");
        com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/d/c/a;-><init>(Landroid/content/Context;)V");
        return aVar;
    }

    public static l safedk_b_a_2ff70893a525a77c0251609fb6b9216a(String p0, Context p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/common/d/b;->a(Ljava/lang/String;Landroid/content/Context;)Lcom/mintegral/msdk/base/common/net/l;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/d/b;->a(Ljava/lang/String;Landroid/content/Context;)Lcom/mintegral/msdk/base/common/net/l;");
        l lVarA = com.mintegral.msdk.base.common.d.b.a(p0, p1);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/d/b;->a(Ljava/lang/String;Landroid/content/Context;)Lcom/mintegral/msdk/base/common/net/l;");
        return lVarA;
    }

    public static String safedk_getSField_String_f_77f2e9885b115685d5faa3843a828942() {
        Logger.d("Mintegral|SafeDK: SField> Lcom/mintegral/msdk/base/common/a;->f:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/a;->f:Ljava/lang/String;");
        String str = com.mintegral.msdk.base.common.a.f;
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/a;->f:Ljava/lang/String;");
        return str;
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

    public static void safedk_h_c_698af5ff7371292c3ef9098b74b911e9(String p0, String p1, Throwable p2) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V");
            h.c(p0, p1, p2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V");
        }
    }

    public static void a(Context context, b bVar) {
        try {
            String string = bVar.toString();
            safedk_h_a_cf304e6d15baf58d9d6f4473bf40c70c(a, "reportDLAPK===" + string);
            if (context != null && !TextUtils.isEmpty(string)) {
                try {
                    com.mintegral.msdk.base.common.d.c.a aVarSafedk_a_init_3e7bf8e4a8f12f085b87ec87648c9394 = safedk_a_init_3e7bf8e4a8f12f085b87ec87648c9394(context);
                    safedk_a_c_d0de1ce1ac99b8d744684f75ed559462(aVarSafedk_a_init_3e7bf8e4a8f12f085b87ec87648c9394);
                    safedk_a_b_17553ff0856cc40ce742edfc237df93a(aVarSafedk_a_init_3e7bf8e4a8f12f085b87ec87648c9394, safedk_getSField_String_f_77f2e9885b115685d5faa3843a828942(), safedk_b_a_2ff70893a525a77c0251609fb6b9216a(string, context), safedk_a$1_init_f897e3ad883c1029813f24b6d4be0ac7());
                } catch (Throwable th) {
                    safedk_h_c_698af5ff7371292c3ef9098b74b911e9(a, th.getMessage(), th);
                }
            }
        } catch (Throwable th2) {
            safedk_h_c_698af5ff7371292c3ef9098b74b911e9(a, th2.getMessage(), th2);
        }
    }
}
