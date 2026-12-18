package com.inmobi.commons.a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.inmobi.commons.core.utilities.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiCameraBridge;
import com.safedk.android.internal.partials.inMobiFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SdkContext.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final String a = null;
    private static final boolean b = false;
    private static Context c;
    private static String d;
    private static String e;
    private static AtomicBoolean f;
    private static boolean g;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/a/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/a/a;-><clinit>()V");
            safedk_a_clinit_62e0b10580004b1d5b92625e71f38aeb();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/a/a;-><clinit>()V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.l);
        inMobiCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    static void safedk_a_clinit_62e0b10580004b1d5b92625e71f38aeb() {
        a = a.class.getSimpleName();
        "row".contains("staging");
        b = false;
        d = "";
        e = "";
        f = new AtomicBoolean();
        g = false;
    }

    public static void a(Context context, String str) {
        if (a()) {
            return;
        }
        c = context.getApplicationContext();
        e = str;
        f.set(true);
        if (Build.VERSION.SDK_INT < 17) {
            try {
                d = new WebView(context).getSettings().getUserAgentString();
            } catch (Exception e2) {
                c = null;
                new StringBuilder("SDK encountered an unexpected error in SdkContext.fetchWebviewUserAgent().handler() method; ").append(e2.getMessage());
            }
        }
        h();
    }

    public static boolean a() {
        return c != null;
    }

    @Nullable
    public static Context b() {
        return c;
    }

    public static void c() {
        c = null;
    }

    public static void a(boolean z) {
        g = z;
    }

    public static boolean d() {
        return g;
    }

    public static String e() {
        return e;
    }

    public static String f() {
        if (TextUtils.isEmpty(d) && Build.VERSION.SDK_INT >= 17) {
            d = c(c);
        }
        return d;
    }

    public static boolean g() {
        return f.get();
    }

    public static void b(boolean z) {
        f.set(z);
    }

    public static File a(Context context) {
        return new File(context.getFilesDir(), "im_cached_content");
    }

    public static void a(File file) {
        c.a(file);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @TargetApi(17)
    private static String c(Context context) {
        try {
            if (b) {
                throw new Exception("android.util.AndroidRuntimeException: android.content.pm.PackageManager$NameNotFoundException: com.google.android.webview");
            }
            return WebSettings.getDefaultUserAgent(context.getApplicationContext());
        } catch (Throwable th) {
            new StringBuilder("SDK encountered an unexpected error in getting user agent information; ").append(th.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(th));
            try {
                String property = System.getProperty("http.agent");
                if (property == null) {
                    return "";
                }
                return property;
            } catch (Exception e2) {
                new StringBuilder("SDK encountered an unexpected error in getting property of http.agent; ").append(e2.getMessage());
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                return "";
            }
        }
    }

    public static boolean b(Context context, String str) {
        if (context == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (Build.VERSION.SDK_INT < 23) {
            return packageManager.checkPermission(str, packageManager.getNameForUid(Binder.getCallingUid())) == 0;
        }
        return c(context, str);
    }

    private static boolean c(Context context, String str) {
        if (context == null || str == null) {
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (packageInfo.requestedPermissions == null) {
                return false;
            }
            String[] strArr = packageInfo.requestedPermissions;
            for (String str2 : strArr) {
                if (str2.equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            new StringBuilder("Could not check manifest for permission:").append(str).append(" Error:").append(e2.getLocalizedMessage());
            return false;
        }
    }

    public static void a(Context context, Intent intent) {
        if (!(context instanceof Activity)) {
            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    public static File a(String str) {
        h();
        File fileA = a(c);
        int length = str.length() / 2;
        return new File(fileA, String.valueOf(str.substring(0, length).hashCode() & Integer.MAX_VALUE) + String.valueOf(str.substring(length).hashCode() & Integer.MAX_VALUE));
    }

    public static void b(@NonNull Context context) {
        try {
            File file = new File(context.getCacheDir(), "im_cached_content");
            if (inMobiFilesBridge.fileExists(file)) {
                c.a(file);
            }
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error in clearOldMediaCacheDirectory; ").append(e2.getMessage());
        }
    }

    private static void h() {
        File fileA = a(c);
        if (!inMobiFilesBridge.fileMkdir(fileA)) {
            fileA.isDirectory();
        }
    }
}
