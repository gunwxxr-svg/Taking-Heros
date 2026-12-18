package com.safedk.android.internal.partials;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.a.c;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.f;

/* JADX INFO: loaded from: classes.dex */
public class NotificationsBridge {
    private static final String a = "SafeDKNotifications";
    private static final String b = "";

    public static boolean isNotificationsEnabled(String sdkPackageName) {
        try {
            boolean zP = SafeDK.getInstance() != null ? SafeDK.getInstance().a(sdkPackageName).p() : true;
            Logger.d(SdksMapping.getSdkNameByPackage(sdkPackageName) + "Notifications", "Notifications enabled = " + zP);
            if (!zP && SafeDK.getInstance().h()) {
                new Handler(Looper.getMainLooper()).post(new f(sdkPackageName, "notifications"));
                return zP;
            }
            return zP;
        } catch (Throwable th) {
            Logger.e(a, "Failed to retrieve notifications toggle", th);
            new c().b(th);
            return true;
        }
    }
}
