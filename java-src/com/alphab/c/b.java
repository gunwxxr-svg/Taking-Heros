package com.alphab.c;

import android.content.Context;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.utils.c;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: ReportAlphabData.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;

    public static boolean safedk_a_a_0582dccd351b1466370b068abc0cfafd(String p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a(Ljava/lang/String;)Z");
        boolean zA = com.mintegral.msdk.base.controller.authoritycontroller.a.a(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a(Ljava/lang/String;)Z");
        return zA;
    }

    public static com.mintegral.msdk.base.controller.authoritycontroller.a safedk_a_a_d61edd649ab28a5f77fc4c7ceb2e7469() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a()Lcom/mintegral/msdk/base/controller/authoritycontroller/a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a()Lcom/mintegral/msdk/base/controller/authoritycontroller/a;");
        com.mintegral.msdk.base.controller.authoritycontroller.a aVarA = com.mintegral.msdk.base.controller.authoritycontroller.a.a();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/authoritycontroller/a;->a()Lcom/mintegral/msdk/base/controller/authoritycontroller/a;");
        return aVarA;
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

    public static Context safedk_a_i_08937ade25b5ddc9f2cc695863955f3d(com.mintegral.msdk.base.controller.a p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/controller/a;->i()Landroid/content/Context;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (Context) DexBridge.generateEmptyObject("Landroid/content/Context;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;->i()Landroid/content/Context;");
        Context contextI = p0.i();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;->i()Landroid/content/Context;");
        return contextI;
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

    public static String safedk_c_a_00fd50b829e1afaa18808015cd4311ba(Context p0, int p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->a(Landroid/content/Context;I)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->a(Landroid/content/Context;I)Ljava/lang/String;");
        String strA = c.a(p0, p1);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->a(Landroid/content/Context;I)Ljava/lang/String;");
        return strA;
    }

    public static int safedk_c_n_f06b59f4840d6cdea6c101d7399904dd(Context p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/c;->n(Landroid/content/Context;)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/c;->n(Landroid/content/Context;)I");
        int iN = c.n(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/c;->n(Landroid/content/Context;)I");
        return iN;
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

    public b() {
        try {
            this.e = safedk_a_k_0dfc4fe555c572f7e06f9600a90869f1(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9());
            Context contextSafedk_a_i_08937ade25b5ddc9f2cc695863955f3d = safedk_a_i_08937ade25b5ddc9f2cc695863955f3d(safedk_a_d_5566002ea6d01ba4bf5739ef5aa68ea9());
            int iSafedk_c_n_f06b59f4840d6cdea6c101d7399904dd = safedk_c_n_f06b59f4840d6cdea6c101d7399904dd(contextSafedk_a_i_08937ade25b5ddc9f2cc695863955f3d);
            this.f = String.valueOf(iSafedk_c_n_f06b59f4840d6cdea6c101d7399904dd);
            this.g = safedk_c_a_00fd50b829e1afaa18808015cd4311ba(contextSafedk_a_i_08937ade25b5ddc9f2cc695863955f3d, iSafedk_c_n_f06b59f4840d6cdea6c101d7399904dd);
            this.a = "2000051";
        } catch (Throwable th) {
            safedk_h_c_698af5ff7371292c3ef9098b74b911e9("ReportAlphabData", th.getMessage(), th);
        }
    }

    public final void a(String str) {
        this.b = str;
    }

    public final void b(String str) {
        this.c = str;
    }

    public final void c(String str) {
        this.d = str;
    }

    public final String toString() {
        safedk_a_a_d61edd649ab28a5f77fc4c7ceb2e7469();
        if (safedk_a_a_0582dccd351b1466370b068abc0cfafd(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
            return "key=" + this.a + "&fromPkg='" + this.b + "&title=" + this.c + "&url=" + this.d + "&appId=" + this.e + "&network=" + this.f + "&networkStr=" + this.g;
        }
        return "key=" + this.a + "&fromPkg='" + this.b + "&title=" + this.c + "&url=" + this.d + "&appId=" + this.e;
    }
}
