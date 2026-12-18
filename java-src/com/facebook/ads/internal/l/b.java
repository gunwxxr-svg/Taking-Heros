package com.facebook.ads.internal.l;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.facebook.ads.internal.w.b.d;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static final String a = null;
    private final Context b;
    private final AtomicBoolean c = new AtomicBoolean();

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/l/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/l/b;-><clinit>()V");
            safedk_b_clinit_fc684ec914b0416339211edf18593d47();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/l/b;-><clinit>()V");
        }
    }

    public b(Context context) {
        this.b = context.getApplicationContext();
    }

    static void safedk_b_clinit_fc684ec914b0416339211edf18593d47() {
        a = Build.VERSION.RELEASE;
    }

    public String a() {
        return (Build.MANUFACTURER == null || Build.MANUFACTURER.length() <= 0) ? "" : Build.MANUFACTURER;
    }

    public String b() {
        return (Build.MODEL == null || Build.MODEL.length() <= 0) ? "" : Build.MODEL;
    }

    public String c() {
        String networkOperatorName;
        TelephonyManager telephonyManager = (TelephonyManager) this.b.getSystemService("phone");
        return (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null || networkOperatorName.length() <= 0) ? "" : networkOperatorName;
    }

    public String d() {
        try {
            CharSequence applicationLabel = this.b.getPackageManager().getApplicationLabel(this.b.getPackageManager().getApplicationInfo(f(), 0));
            if (applicationLabel != null && applicationLabel.length() > 0) {
                return applicationLabel.toString();
            }
        } catch (PackageManager.NameNotFoundException e) {
        }
        return "";
    }

    public String e() {
        String installerPackageName;
        try {
            String strF = f();
            return (strF == null || strF.length() < 0 || (installerPackageName = this.b.getPackageManager().getInstallerPackageName(strF)) == null || installerPackageName.length() <= 0) ? "" : installerPackageName;
        } catch (Exception e) {
        }
    }

    public String f() {
        PendingIntent activity = PendingIntent.getActivity(this.b, 0, new Intent(), 0);
        if (activity != null) {
            return Build.VERSION.SDK_INT >= 17 ? activity.getCreatorPackage() : activity.getTargetPackage();
        }
        if (!this.c.getAndSet(true)) {
            com.facebook.ads.internal.w.h.a.b(this.b, "generic", com.facebook.ads.internal.w.h.b.B, new Exception("PI_NULL"));
        }
        return "";
    }

    public String g() {
        String str = null;
        try {
            str = this.b.getPackageManager().getPackageInfo(f(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return !TextUtils.isEmpty(str) ? str : "";
    }

    public int h() {
        try {
            return this.b.getPackageManager().getPackageInfo(f(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public boolean i() {
        return this.b.checkCallingOrSelfPermission("android.permission.BIND_ACCESSIBILITY_SERVICE") == 0;
    }

    public int j() {
        return d.a(this.b);
    }
}
