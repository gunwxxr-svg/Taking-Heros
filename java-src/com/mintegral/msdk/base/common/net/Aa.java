package com.mintegral.msdk.base.common.net;

import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.MIntegralUser;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class Aa {
    private static final String C_END = "_mv_end";
    private static final String C_START = "mv_channel_";
    private static String a;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/net/Aa;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/Aa;-><clinit>()V");
            safedk_Aa_clinit_0d3ddbdd0e87e737e06af784eb6c7cfe();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/Aa;-><clinit>()V");
        }
    }

    static void safedk_Aa_clinit_0d3ddbdd0e87e737e06af784eb6c7cfe() {
        a = "";
    }

    private static void b(String str) {
        Integer numC;
        String strC = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                strC = com.mintegral.msdk.base.utils.a.c(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (!TextUtils.isEmpty(strC) && strC.startsWith(C_START) && strC.endsWith(C_END) && (numC = c(strC)) != null) {
                a = String.valueOf(numC);
            } else {
                if (MIntegralConstans.DEBUG) {
                    g();
                    throw new RuntimeException("please don't update this value");
                }
                a = "";
            }
        }
    }

    private static Integer c(String str) {
        Throwable th;
        Integer num = null;
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(C_START);
        int iIndexOf2 = str.indexOf(C_END);
        if (iIndexOf == -1 || iIndexOf2 == -1 || iIndexOf2 <= iIndexOf) {
            return null;
        }
        try {
            Integer numValueOf = Integer.valueOf(str.substring(iIndexOf + 11, iIndexOf2));
            try {
                if (numValueOf.intValue() > 0) {
                    return numValueOf;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                num = numValueOf;
                th.printStackTrace();
                return num;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String a() {
        return a;
    }

    public static String b() {
        try {
            MIntegralUser mIntegralUserC = com.mintegral.msdk.base.controller.b.a().c();
            if (mIntegralUserC == null) {
                return null;
            }
            String json = MIntegralUser.toJSON(mIntegralUserC);
            if (TextUtils.isEmpty(json)) {
                return null;
            }
            return com.mintegral.msdk.base.utils.a.b(json);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static void g() {
        new Handler().postDelayed(new Runnable() { // from class: com.mintegral.msdk.base.common.net.Aa.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Process.killProcess(Process.myPid());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }, 500L);
    }
}
