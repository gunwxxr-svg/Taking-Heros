package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class DetectTouchUtils {
    public static final int a = 3000;
    private static final String b = DetectTouchUtils.class.getSimpleName();
    private static long c = 0;
    private static long d = 0;
    private static long e = 0;
    private static long f = 0;

    public static void activityOnTouch(MotionEvent me) {
        try {
            if ((c != me.getEventTime()) && me.getActionMasked() != 2) {
                c = me.getEventTime();
                d = SystemClock.elapsedRealtime();
                Logger.d(b, "detect touch. time: " + d);
            }
        } catch (Throwable th) {
            Logger.d(b, "error in activityOnTouch", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public static long a() {
        return d;
    }

    public static void b() {
        d = 0L;
        c = 0L;
    }

    public static void webViewOnTouch(WebView webView, MotionEvent me) {
        a(webView, me, "");
    }

    public static void a(View view, MotionEvent motionEvent, String str) {
        try {
            if ((e != motionEvent.getEventTime()) && motionEvent.getActionMasked() != 2) {
                Logger.d(b, "webViewOnTouch, class: " + view.toString());
                e = motionEvent.getEventTime();
                a(view, str);
            }
        } catch (Throwable th) {
            Logger.d(b, "error in activityOnTouch", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public static void a(View view, String str) {
        d dVarO = SafeDK.getInstance().o();
        if (dVarO != null) {
            String strB = TextUtils.isEmpty(str) ? BrandSafetyUtils.b(view.getClass()) : str;
            if (!strB.equals("unknown")) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Activity foregroundActivity = com.safedk.android.internal.b.getInstance().getForegroundActivity();
                String strA = "empty";
                if (foregroundActivity != null) {
                    strA = BrandSafetyUtils.a(foregroundActivity.toString(), false);
                }
                dVarO.a(view, strB, jElapsedRealtime, strA);
                return;
            }
            Logger.d(b, "detected touch on webview: UNKOWN_SDK, package: " + strB);
        }
    }
}
