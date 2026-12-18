package com.tapjoy;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.fy;
import com.tapjoy.internal.gb;

/* JADX INFO: loaded from: classes4.dex */
public class TapjoyLog {
    private static final String a = null;
    private static int b;
    private static int c;
    private static int d;
    private static boolean e;
    private static int f;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TapjoyLog;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TapjoyLog;-><clinit>()V");
            safedk_TapjoyLog_clinit_d152a0078afb10f9e5a22d2553c8089a();
            startTimeStats.stopMeasure("Lcom/tapjoy/TapjoyLog;-><clinit>()V");
        }
    }

    static void safedk_TapjoyLog_clinit_d152a0078afb10f9e5a22d2553c8089a() {
        a = TapjoyLog.class.getSimpleName();
        b = 6;
        c = 4;
        d = 2;
        e = false;
        f = b;
    }

    public static void setDebugEnabled(boolean enable) {
        boolean z;
        e = enable;
        gb gbVarA = gb.a();
        if (fy.a != enable) {
            fy.a = enable;
            if (enable) {
                fy.a("The debug mode has been enabled");
            } else {
                fy.a("The debug mode has been disabled");
            }
            z = true;
        } else {
            z = false;
        }
        if (z && enable && gbVarA.k) {
            gbVarA.i.a();
        }
        if (e) {
            a(TapjoyConstants.LOG_LEVEL_DEBUG_ON, false);
        } else {
            a(TapjoyConstants.LOG_LEVEL_DEBUG_OFF, false);
        }
    }

    public static void setInternalLogging(boolean isInternalLogging) {
        if (isInternalLogging) {
            a(TapjoyConstants.LOG_LEVEL_INTERNAL, true);
        }
    }

    @TargetApi(19)
    static void a(String str, boolean z) {
        if (!z && TapjoyAppSettings.getInstance() != null && TapjoyAppSettings.getInstance().a != null) {
            d(a, "setLoggingLevel -- log setting already persisted");
            return;
        }
        if (str.equals(TapjoyConstants.LOG_LEVEL_INTERNAL)) {
            f = d;
            if (Build.VERSION.SDK_INT >= 19) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tapjoy.TapjoyLog.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        TapjoyLog.d(TapjoyLog.a, "Enabling WebView debugging");
                        WebView.setWebContentsDebuggingEnabled(true);
                    }
                });
            }
        } else if (str.equals(TapjoyConstants.LOG_LEVEL_DEBUG_ON)) {
            f = c;
        } else if (str.equals(TapjoyConstants.LOG_LEVEL_DEBUG_OFF)) {
            f = b;
        } else {
            d(a, "unrecognized loggingLevel: " + str);
            f = b;
        }
        d(a, "logThreshold=" + f);
    }

    public static boolean isLoggingEnabled() {
        return e;
    }

    public static void i(String tag, String msg) {
        a(4, tag, msg);
    }

    public static void e(String tag, String msg) {
        e(tag, new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTERNAL_ERROR, msg));
    }

    public static void e(String tag, TapjoyErrorMessage error) {
        if (error != null) {
            if (f == d || error.getType() != TapjoyErrorMessage.ErrorType.INTERNAL_ERROR) {
                a(6, tag, error.toString());
            }
        }
    }

    public static void w(String tag, String msg) {
        a(5, tag, msg);
    }

    public static void d(String tag, String msg) {
        a(3, tag, msg);
    }

    public static void v(String tag, String msg) {
        a(2, tag, msg);
    }

    private static void a(int i, String str, String str2) {
        String str3 = a + ":" + str;
        if (f <= i) {
            if (str2.length() > 4096) {
                for (int i2 = 0; i2 <= str2.length() / 4096; i2++) {
                    int i3 = i2 * 4096;
                    int length = (i2 + 1) * 4096;
                    if (length > str2.length()) {
                        length = str2.length();
                    }
                    Log.println(i, str3, str2.substring(i3, length));
                }
                return;
            }
            Log.println(i, str3, str2);
        }
    }
}
