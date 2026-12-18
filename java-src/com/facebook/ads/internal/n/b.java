package com.facebook.ads.internal.n;

import android.content.Context;
import android.os.Build;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class b {
    private static final String a = null;
    private static final AtomicBoolean b = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/n/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/n/b;-><clinit>()V");
            safedk_b_clinit_c357beefcf6a3b627f53bf33d976561d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/n/b;-><clinit>()V");
        }
    }

    b() {
    }

    static String a(Context context) {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, "is_emu", String.valueOf(Build.FINGERPRINT.contains("generic") || Build.FINGERPRINT.startsWith("unknown") || Build.MODEL.contains("google_sdk") || Build.MODEL.contains("Emulator") || Build.MODEL.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion") || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT)));
        a(jSONObject, "apk_size", String.valueOf(b(context)));
        return jSONObject.toString();
    }

    private static void a(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
        }
    }

    private static long b(Context context) {
        try {
            return FacebookAudienceNetworkFilesBridge.fileLength(new File(context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).publicSourceDir));
        } catch (Exception e) {
            if (b.compareAndSet(false, true)) {
                com.facebook.ads.internal.w.h.a.b(context, "generic", com.facebook.ads.internal.w.h.b.C, e);
            }
            return -1L;
        }
    }

    static void safedk_b_clinit_c357beefcf6a3b627f53bf33d976561d() {
        a = b.class.getSimpleName();
        b = new AtomicBoolean();
    }
}
