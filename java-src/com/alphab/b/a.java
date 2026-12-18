package com.alphab.b;

import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.click.e;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;

/* JADX INFO: compiled from: ExploreGPUrl.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private String a;
    private b b;
    private e c = safedk_e_init_e9aeba2d3b2b661d21788fb39c8a50ed();
    private int d;
    private int e;

    public static void safedk_e_a_9bb305cbceeb9914f43d356d74a6d60b(e p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/click/e;->a()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/e;->a()V");
            p0.a();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/e;->a()V");
        }
    }

    public static e.a safedk_e_a_c77e5ad562e607230343210db821caf5(e p0, String p1, boolean p2, boolean p3, CampaignEx p4) throws Throwable {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/click/e;->a(Ljava/lang/String;ZZLcom/mintegral/msdk/base/entity/CampaignEx;)Lcom/mintegral/msdk/click/e$a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/e;->a(Ljava/lang/String;ZZLcom/mintegral/msdk/base/entity/CampaignEx;)Lcom/mintegral/msdk/click/e$a;");
        e.a aVarA = p0.a(p1, p2, p3, p4);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/e;->a(Ljava/lang/String;ZZLcom/mintegral/msdk/base/entity/CampaignEx;)Lcom/mintegral/msdk/click/e$a;");
        return aVarA;
    }

    public static e safedk_e_init_e9aeba2d3b2b661d21788fb39c8a50ed() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/click/e;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/e;-><init>()V");
        e eVar = new e();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/e;-><init>()V");
        return eVar;
    }

    public static int safedk_getField_I_e_0269675a9677bff8e158da7b59ba3dbd(e.a pObj) {
        Logger.d("Mintegral|SafeDK: Field> Lcom/mintegral/msdk/click/e$a;->e:I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/e$a;->e:I");
        int i = pObj.e;
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/e$a;->e:I");
        return i;
    }

    public static int safedk_getField_I_f_958fc75eedb3c1a92866659350ba17a2(e.a pObj) {
        Logger.d("Mintegral|SafeDK: Field> Lcom/mintegral/msdk/click/e$a;->f:I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/e$a;->f:I");
        int i = pObj.f;
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/e$a;->f:I");
        return i;
    }

    public static String safedk_getField_String_a_363f1b64ebfa68bca87710f0153b39ea(e.a pObj) {
        Logger.d("Mintegral|SafeDK: Field> Lcom/mintegral/msdk/click/e$a;->a:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/e$a;->a:Ljava/lang/String;");
        String str = pObj.a;
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/e$a;->a:Ljava/lang/String;");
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

    public a(String str, int i) {
        this.a = str;
        this.d = i;
    }

    public final void a(b bVar) {
        this.b = bVar;
    }

    public final void a() {
        e.a aVarA;
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(this.a);
            String strSafedk_getField_String_a_363f1b64ebfa68bca87710f0153b39ea = this.a;
            for (int i = 1; i <= this.d && (aVarA = a(strSafedk_getField_String_a_363f1b64ebfa68bca87710f0153b39ea)) != null; i++) {
                if (safedk_getField_I_f_958fc75eedb3c1a92866659350ba17a2(aVarA) == 200) {
                    this.e = safedk_getField_I_e_0269675a9677bff8e158da7b59ba3dbd(aVarA);
                    break;
                }
                strSafedk_getField_String_a_363f1b64ebfa68bca87710f0153b39ea = safedk_getField_String_a_363f1b64ebfa68bca87710f0153b39ea(aVarA);
                if (TextUtils.isEmpty(strSafedk_getField_String_a_363f1b64ebfa68bca87710f0153b39ea)) {
                    break;
                }
                arrayList.add(strSafedk_getField_String_a_363f1b64ebfa68bca87710f0153b39ea);
            }
        } catch (Throwable th) {
            if (safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                th.printStackTrace();
            }
        }
        if (this.b != null) {
            this.b.a(arrayList, this.e);
        }
    }

    private e.a a(String str) {
        try {
            if (this.c == null) {
                return null;
            }
            safedk_e_a_9bb305cbceeb9914f43d356d74a6d60b(this.c);
            return safedk_e_a_c77e5ad562e607230343210db821caf5(this.c, str, false, false, null);
        } catch (Throwable th) {
            if (!safedk_getSField_Z_DEBUG_c3e6bf3327bab37995d775732385160b()) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}
