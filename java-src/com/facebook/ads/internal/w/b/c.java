package com.facebook.ads.internal.w.b;

import android.content.Context;
import android.util.Log;
import com.facebook.ads.internal.settings.AdInternalSettings;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static void a() {
        try {
            Class.forName("android.os.AsyncTask");
        } catch (Throwable th) {
        }
    }

    public static void a(Context context, String str) {
        if (AdInternalSettings.isTestMode(context)) {
            Log.d("FBAudienceNetworkLog", str + " (displayed for test ads only)");
        }
    }
}
