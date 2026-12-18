package com.safedk.android.utils;

import android.util.Log;
import com.safedk.android.SafeDK;

/* JADX INFO: loaded from: classes.dex */
public final class Logger {
    private static boolean debugMode = false;

    private Logger() {
    }

    private static boolean isDebug() {
        return debugMode || (SafeDK.getInstance() != null && SafeDK.getInstance().h());
    }

    public static void setDebugMode(boolean debug) {
        debugMode = debug;
    }

    public static int v(String tag, String msg) {
        if (isDebug()) {
            return Log.v(tag, msg);
        }
        return 0;
    }

    public static int v(String tag, String msg, Throwable tr) {
        if (isDebug()) {
            return Log.v(tag, msg, tr);
        }
        return 0;
    }

    public static int d(String tag, String msg) {
        if (isDebug()) {
            return Log.d(tag, msg);
        }
        return 0;
    }

    public static int d(String tag, String msg, Throwable tr) {
        if (isDebug()) {
            return Log.d(tag, msg, tr);
        }
        return 0;
    }

    public static int d(String tag_msg) {
        if (!isDebug()) {
            return 0;
        }
        String[] strArrSplit = tag_msg.split("\\|");
        return Log.d(strArrSplit[0], strArrSplit[1]);
    }

    public static int i(String tag, String msg) {
        return Log.i(tag, msg);
    }

    public static int i(String tag, String msg, Throwable tr) {
        return Log.i(tag, msg, tr);
    }

    public static int w(String tag, String msg) {
        return Log.w(tag, msg);
    }

    public static int w(String tag, String msg, Throwable tr) {
        return Log.w(tag, msg, tr);
    }

    public static int w(String tag, Throwable tr) {
        return Log.w(tag, tr);
    }

    public static int e(String tag, String msg) {
        try {
            return Log.e(tag, msg);
        } catch (Throwable th) {
            return 0;
        }
    }

    public static int e(String tag, String msg, Throwable tr) {
        try {
            return Log.e(tag, msg, tr);
        } catch (Throwable th) {
            return 0;
        }
    }

    public static void printStackTrace() {
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            Log.d("StackTrace", stackTraceElement.toString());
        }
    }
}
