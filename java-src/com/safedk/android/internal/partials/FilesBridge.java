package com.safedk.android.internal.partials;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.a.c;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.f;

/* JADX INFO: loaded from: classes.dex */
public class FilesBridge {
    private static final String a = "SafeDKFiles";
    private static final String b = "";

    public static boolean isFilesEnabled(String sdkPackageName) {
        try {
            boolean zL = SafeDK.getInstance() != null ? SafeDK.getInstance().a(sdkPackageName).l() : true;
            Logger.d(SdksMapping.getSdkNameByPackage(sdkPackageName) + "Files", "Files enabled = " + zL);
            if (!zL && SafeDK.getInstance().h()) {
                new Handler(Looper.getMainLooper()).post(new f(sdkPackageName, "files"));
                return zL;
            }
            return zL;
        } catch (Throwable th) {
            Logger.e(a, "Failed to retrieve files toggle", th);
            new c().b(th);
            return true;
        }
    }
}
