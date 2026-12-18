package com.hyprmx.android.sdk;

import android.app.Application;
import android.content.Context;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AppHolder {
    private static Application a;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/AppHolder;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/AppHolder;-><clinit>()V");
            safedk_AppHolder_clinit_149d07bdf4804ccf9bc1d1df142c35ed();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/AppHolder;-><clinit>()V");
        }
    }

    static void safedk_AppHolder_clinit_149d07bdf4804ccf9bc1d1df142c35ed() {
        try {
            a = (Application) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
        } catch (Throwable th) {
            HyprMXLog.e("Error getting Application context with error message: " + th.getMessage());
            a = null;
        }
    }

    protected static Context a() {
        if (a == null) {
            return null;
        }
        return a.getApplicationContext();
    }
}
