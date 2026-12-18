package com.facebook.ads.internal.w.i;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.util.Log;
import android.view.Window;
import com.facebook.ads.internal.w.b.z;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final String a = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/i/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/i/b;-><clinit>()V");
            safedk_b_clinit_f9b9d8ef1fd263c6ab8b06ce27e77868();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/i/b;-><clinit>()V");
        }
    }

    public static Map<String, String> a(Context context) {
        HashMap map = new HashMap();
        if (context == null) {
            Log.v(a, "Null context in window interactive check.");
            return map;
        }
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            map.put("kgr", String.valueOf(keyguardManager != null && keyguardManager.inKeyguardRestrictedInputMode()));
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    int i = window.getAttributes().flags;
                    map.put("wt", Integer.toString(window.getAttributes().type));
                    map.put("wfdkg", (4194304 & i) > 0 ? "1" : "0");
                    map.put("wfswl", (524288 & i) > 0 ? "1" : "0");
                } else {
                    Log.v(a, "Invalid window in window interactive check, assuming interactive.");
                }
            } else {
                Log.v(a, "Invalid Activity context in window interactive check, assuming interactive.");
            }
        } catch (Exception e) {
            Log.e(a, "Exception in window info check", e);
            com.facebook.ads.internal.w.h.a.b(context, "risky", com.facebook.ads.internal.w.h.b.H, e);
        }
        return map;
    }

    public static boolean b(Context context) {
        return !z.b(a(context));
    }

    static void safedk_b_clinit_f9b9d8ef1fd263c6ab8b06ce27e77868() {
        a = b.class.getSimpleName();
    }
}
