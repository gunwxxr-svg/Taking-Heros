package com.inmobi.commons.core.utilities.b;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AppInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static final String c = null;
    private static a d;
    private static Object e;
    public String a;
    public Map<String, String> b = new HashMap();
    private String f;
    private String g;
    private String h;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/b/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/b/a;-><clinit>()V");
            safedk_a_clinit_83e90381f9f6a9ad2279b37a157edd82();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/b/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_83e90381f9f6a9ad2279b37a157edd82() {
        c = a.class.getSimpleName();
        e = new Object();
    }

    private a() {
        Context contextB = com.inmobi.commons.a.a.b();
        try {
            PackageManager packageManager = contextB.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(contextB.getPackageName(), 128);
            if (applicationInfo != null) {
                this.f = applicationInfo.packageName;
                this.g = applicationInfo.loadLabel(packageManager).toString();
                this.a = packageManager.getInstallerPackageName(this.f);
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(contextB.getPackageName(), 128);
            String string = null;
            if (packageInfo != null && ((string = packageInfo.versionName) == null || string.equals(""))) {
                string = new StringBuilder().append(packageInfo.versionCode).toString();
            }
            if (string != null && !string.equals("")) {
                this.h = string;
            }
        } catch (Exception e2) {
        }
        this.b.put("u-appbid", this.f);
        this.b.put("u-appdnm", this.g);
        this.b.put("u-appver", this.h);
    }

    public static a a() {
        a aVar = d;
        if (aVar == null) {
            synchronized (e) {
                aVar = d;
                if (aVar == null) {
                    aVar = new a();
                    d = aVar;
                }
            }
        }
        return aVar;
    }
}
