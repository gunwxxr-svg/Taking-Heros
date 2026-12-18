package com.bee7.sdk.adunit;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.bee7.sdk.common.NonObfuscatable;
import com.google.android.bee7.repackaged.exoplayer.ExoPlayerLibraryInfo;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;

/* JADX INFO: loaded from: classes2.dex */
public class DemoUtil implements NonObfuscatable {
    public static final long DEMO_SEEK_TIME = 0;
    public static final int TOGGLE_CONTROLS_TIME = 3000;
    private static final CookieManager defaultCookieManager = null;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/DemoUtil;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/adunit/DemoUtil;-><clinit>()V");
            safedk_DemoUtil_clinit_58219e65eb4213c871d137936adf013d();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/DemoUtil;-><clinit>()V");
        }
    }

    static void safedk_DemoUtil_clinit_58219e65eb4213c871d137936adf013d() {
        defaultCookieManager = new CookieManager();
        defaultCookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ORIGINAL_SERVER);
    }

    public static String getUserAgent(Context context) {
        String versionName;
        try {
            String packageName = context.getPackageName();
            PackageInfo info = context.getPackageManager().getPackageInfo(packageName, 0);
            versionName = info.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            versionName = "?";
        }
        return "ExoPlayerDemo/" + versionName + " (Linux;Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/" + ExoPlayerLibraryInfo.VERSION;
    }

    public static void setDefaultCookieManager() {
        CookieHandler currentHandler = CookieHandler.getDefault();
        if (currentHandler != defaultCookieManager) {
            CookieHandler.setDefault(defaultCookieManager);
        }
    }
}
