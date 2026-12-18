package com.chartboost.sdk.impl;

import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ChartboostFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes.dex */
public class aq {
    private static String a;
    private static final boolean b = false;

    static {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/aq;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/aq;-><clinit>()V");
            safedk_aq_clinit_11ed85dcbffdcb46a506c0984e5ad445();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/aq;-><clinit>()V");
        }
    }

    static void safedk_aq_clinit_11ed85dcbffdcb46a506c0984e5ad445() {
        a = "CBTrace";
        b = a();
    }

    private static boolean a() {
        File fileB;
        try {
            if (!Log.isLoggable(a, 4) || !s.a().c().equals("mounted") || (fileB = s.a().b()) == null) {
                return false;
            }
            return ChartboostFilesBridge.fileExists(new File(fileB, ".chartboost/log_trace"));
        } catch (Throwable th) {
            return false;
        }
    }

    public static void a(String str, String str2) {
        if (b) {
            Log.i(a, str + ": " + str2);
        }
    }

    public static void a(String str, boolean z) {
        if (b) {
            Log.i(a, str + ": " + z);
        }
    }

    public static void a(String str, Object obj) {
        if (b) {
            if (obj != null) {
                Log.i(a, str + ": " + obj.getClass().getName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + obj.hashCode());
            } else {
                Log.i(a, str + ": null");
            }
        }
    }

    public static void a(String str) {
        if (b) {
            Log.i(a, str);
        }
    }
}
