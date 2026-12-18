package com.safedk.android.internal.partials;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.a.c;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;

/* JADX INFO: loaded from: classes.dex */
public class ThreadBridge {
    private static final String a = "SafeDKThread";
    private static final String b = "";

    public static void sendThreadReport(String sdkPackageName) {
        try {
            if (StatsReporter.b()) {
                Logger.d(SdksMapping.getSdkNameByPackage(sdkPackageName) + "Thread", "Sending thread report");
                StartTimeStats.getInstance().a(sdkPackageName);
            }
        } catch (Throwable th) {
            Logger.e(a, "Failed to send thread report", th);
            new c().b(th);
        }
    }
}
