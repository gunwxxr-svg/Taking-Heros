package com.safedk.android.internal.partials;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.a.c;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.f;

/* JADX INFO: loaded from: classes.dex */
public class PackagemanagerBridge {
    private static final String a = "SafeDKPackagemanager";
    private static final String b = "";

    public static boolean isPackageManagerEnabled(String sdkPackageName) {
        try {
            boolean zQ = SafeDK.getInstance() != null ? SafeDK.getInstance().a(sdkPackageName).q() : true;
            Logger.d(SdksMapping.getSdkNameByPackage(sdkPackageName) + "PackageManager", "PackageManager enabled = " + zQ);
            if (!zQ && SafeDK.getInstance().h()) {
                new Handler(Looper.getMainLooper()).post(new f(sdkPackageName, "package manager"));
                return zQ;
            }
            return zQ;
        } catch (Throwable th) {
            Logger.e(a, "Failed to retrieve packagemanager toggle", th);
            new c().b(th);
            return true;
        }
    }
}
