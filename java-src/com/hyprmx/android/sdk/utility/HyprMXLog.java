package com.hyprmx.android.sdk.utility;

import android.util.Log;
import com.google.android.gms.games.GamesStatusCodes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
public class HyprMXLog {
    private static StringBuffer a;
    private static boolean b;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/HyprMXLog;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/HyprMXLog;-><clinit>()V");
            safedk_HyprMXLog_clinit_6dec3548a193c08dd47d08d095224f2d();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/HyprMXLog;-><clinit>()V");
        }
    }

    static void safedk_HyprMXLog_clinit_6dec3548a193c08dd47d08d095224f2d() {
        a = new StringBuffer();
        b = false;
    }

    private HyprMXLog() {
        throw new AssertionError("No instances.");
    }

    public static void v(String message) {
        a(message);
        if (b) {
            a(message, 0);
        }
    }

    public static void d(String message) {
        a(message);
        if (b) {
            a(message, 1);
        }
    }

    public static void i(String message) {
        a(message);
        a(message, 2);
    }

    public static void w(String message) {
        a(message);
        a(message, 3);
    }

    public static void e(String message) {
        a(message);
        a(message, 4);
    }

    public static void e(Throwable throwable) {
        String stackTraceString = Log.getStackTraceString(throwable);
        a(stackTraceString);
        a(stackTraceString, 4);
    }

    public static void i(String message, Throwable throwable) {
        a(message, throwable);
        a(message + "\n" + Log.getStackTraceString(throwable), 2);
    }

    public static void w(String message, Throwable throwable) {
        a(message, throwable);
        a(message + "\n" + Log.getStackTraceString(throwable), 3);
    }

    public static void e(String message, Throwable throwable) {
        a(message, throwable);
        a(message + "\n" + Log.getStackTraceString(throwable), 4);
    }

    private static void a(String str, int i) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        int iLastIndexOf = stackTraceElement.getClassName().lastIndexOf(".") + 1;
        int iLastIndexOf2 = stackTraceElement.getClassName().lastIndexOf("$");
        if (iLastIndexOf2 == -1) {
            iLastIndexOf2 = stackTraceElement.getClassName().length();
        }
        String strSubstring = stackTraceElement.getClassName().substring(iLastIndexOf, iLastIndexOf2);
        switch (i) {
            case 0:
                Log.v(strSubstring, str + " ---- @ " + stackTraceElement.toString() + "\n");
                break;
            case 1:
                Log.d(strSubstring, str + " ---- @ " + stackTraceElement.toString() + "\n");
                break;
            case 2:
                Log.i(strSubstring, str + " ---- @ " + stackTraceElement.toString() + "\n");
                break;
            case 3:
                Log.w(strSubstring, str + " ---- @ " + stackTraceElement.toString() + "\n");
                break;
            case 4:
                Log.e(strSubstring, str + " ---- @ " + stackTraceElement.toString() + "\n");
                break;
        }
    }

    private static void a(String str) {
        a.append(str + "\n");
        a();
    }

    private static void a(String str, Throwable th) {
        a.append(str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + th.toString() + "\n");
        a();
    }

    private static void a() {
        if (a.length() > 800) {
            a.delete(0, a.length() - 800);
        }
    }

    public static String getLoggedMessages() {
        return a.toString();
    }

    public static void resetLoggedMessages() {
        a.delete(0, a.length());
    }

    public static void longDebugLog(String message) {
        while (message.length() > 4000) {
            d(message.substring(0, GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND));
            message = message.substring(GamesStatusCodes.STATUS_SNAPSHOT_NOT_FOUND);
        }
        d(message);
    }

    public static void enableDebugLogs(boolean enabled) {
        b = enabled;
    }
}
