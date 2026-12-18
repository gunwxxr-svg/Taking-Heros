package com.inmobi.commons.core.utilities;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiCameraBridge;
import java.net.URISyntaxException;
import java.net.URLDecoder;

/* JADX INFO: compiled from: ClickUrlHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final String a = null;

    static {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/b;-><clinit>()V");
            safedk_b_clinit_4d1b7a2f4982fd3049598f309f359d2f();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/b;-><clinit>()V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.l);
        inMobiCameraBridge.activityStartActivity(p0, p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static ComponentName safedk_Intent_resolveActivity_2157619a429f5eefe8a5cd3fee73da2a(Intent p0, PackageManager p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;");
        return p0 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.resolveActivity(p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    static void safedk_b_clinit_4d1b7a2f4982fd3049598f309f359d2f() {
        a = b.class.getSimpleName();
    }

    public static boolean a(Context context, String str) {
        if (str == null) {
            return false;
        }
        if (context == null) {
            return a(Uri.parse(str));
        }
        try {
            return safedk_Intent_resolveActivity_2157619a429f5eefe8a5cd3fee73da2a(new Intent("android.intent.action.VIEW", Uri.parse(str)), context.getPackageManager()) != null;
        } catch (Exception e) {
            return false;
        }
    }

    public static void b(Context context, @NonNull String str) throws ActivityNotFoundException, URISyntaxException {
        while (context != null) {
            try {
                Intent uri = Intent.parseUri(str, 0);
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(uri, 268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, uri);
                return;
            } catch (ActivityNotFoundException e) {
                if (Constants.INTENT_SCHEME.equals(Uri.parse(str).getScheme())) {
                    str = b(str);
                    if (TextUtils.isEmpty(str)) {
                    }
                }
                throw e;
            }
        }
    }

    @Nullable
    public static String a(Context context, @NonNull String str, @Nullable String str2) {
        if (context == null) {
            return null;
        }
        try {
            Intent uri = Intent.parseUri(str, 0);
            if (safedk_Intent_resolveActivity_2157619a429f5eefe8a5cd3fee73da2a(uri, context.getPackageManager()) != null) {
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(uri, 268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, uri);
            } else {
                new StringBuilder("No app can handle the:").append(str).append(", trying with fallback URL if any");
                if (!TextUtils.isEmpty(str2)) {
                    str = a(context, str2, null);
                } else {
                    if (Constants.INTENT_SCHEME.equals(Uri.parse(str).getScheme())) {
                        String strB = b(str);
                        if (!TextUtils.isEmpty(strB)) {
                            str = a(context, URLDecoder.decode(strB, "UTF-8"), null);
                        }
                    }
                    return null;
                }
            }
            return str;
        } catch (Exception e) {
            new StringBuilder("No app can handle the url:").append(str).append(", Log : ").append(e.getMessage());
        }
    }

    @Nullable
    private static String b(String str) {
        try {
            return safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent.parseUri(str, 1), "browser_fallback_url");
        } catch (URISyntaxException e) {
            new StringBuilder("Exception while getting Fallback Url :").append(e.getMessage());
            return null;
        }
    }

    private static boolean a(Uri uri) {
        return Constants.HTTP.equals(uri.getScheme()) || "https".equals(uri.getScheme());
    }

    public static boolean a(@NonNull String str) {
        Uri uri = Uri.parse(str);
        return (!a(uri) || "play.google.com".equals(uri.getHost()) || "market.android.com".equals(uri.getHost()) || "market".equals(uri.getScheme())) ? false : true;
    }
}
