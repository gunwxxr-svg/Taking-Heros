package com.soomla.traceback;

import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class LogUtils {
    public static final String LOG_TAG = "SOOMLA Traceback";
    public static boolean logDebug;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/LogUtils;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/LogUtils;-><clinit>()V");
            safedk_LogUtils_clinit_abbcd8843ac8060a29ed72fdd07f0bfb();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/LogUtils;-><clinit>()V");
        }
    }

    static void safedk_LogUtils_clinit_abbcd8843ac8060a29ed72fdd07f0bfb() {
        logDebug = false;
    }

    public static void LogDebug(String str, String str2) {
        if (logDebug) {
            Log.d(str, str2);
        }
    }

    public static void LogDebug(String str, String str2, Object obj) {
        if (logDebug) {
            Log.d(str, new StringBuilder().append(str2).append("\n").append(obj.toString()).toString());
        }
    }

    public static void LogWarning(String str, String str2) {
        if (logDebug) {
            Log.w(str, str2);
        }
    }

    public static void LogError(String str, String str2) {
        if (logDebug) {
            Log.e(str, str2);
        }
    }

    public static void LogError(String str, String str2, Throwable th) {
        if (logDebug) {
            Log.e(str, str2, th);
        }
    }

    public static void ExtLogError(String str, String str2) {
        Log.e(str, str2);
    }

    public static void ExtLogError(String str) {
        Log.e(LOG_TAG, str);
    }

    public static void ExtLogWarning(String str, String str2) {
        Log.w(str, str2);
    }

    public static void ExtLogInfo(String str, String str2) {
        Log.i(str, str2);
    }
}
