package com.safedk.android.internal.partials;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.a.c;
import com.safedk.android.analytics.a.g;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.f;

/* JADX INFO: loaded from: classes.dex */
public class AdvertisingidBridge {
    private static final String a = "com.google.ads";
    private static final String b = AdvertisingidBridge.class.getCanonicalName();

    public static boolean isAdvertisingIdEnabled() {
        c cVar = new c();
        try {
            String strA = a(cVar);
            String sdkNameByPackage = SdksMapping.getSdkNameByPackage(strA);
            if (sdkNameByPackage == null || strA.equals("com.google.ads")) {
                return true;
            }
            boolean zR = SafeDK.getInstance() != null ? SafeDK.getInstance().a(strA).r() : true;
            Logger.d(sdkNameByPackage + "AdvertisingId", "AdvertisingId enabled = " + zR);
            if (!zR && SafeDK.getInstance().h()) {
                new Handler(Looper.getMainLooper()).post(new f(strA, "AdvertisingId"));
                return zR;
            }
            return zR;
        } catch (Throwable th) {
            cVar.b(th);
            return true;
        }
    }

    private static String a(c cVar) {
        int i;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int i2 = 0;
        while (true) {
            if (i2 >= stackTrace.length) {
                i = i2;
                break;
            }
            i = i2 + 1;
            StackTraceElement stackTraceElement = stackTrace[i2];
            if (stackTraceElement.getClassName().equals(b) && stackTraceElement.getMethodName().equals("isAdvertisingIdEnabled")) {
                break;
            }
            i2 = i;
        }
        while (i < stackTrace.length) {
            g gVarA = cVar.a(stackTrace[i]);
            if (gVarA == null || gVarA.b().equals("com.google.ads")) {
                i++;
            } else {
                return gVarA.b();
            }
        }
        return "com.google.ads";
    }
}
