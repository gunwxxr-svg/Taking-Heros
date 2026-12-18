package com.facebook.ads.internal.k;

import android.content.Context;
import android.os.Process;
import android.support.annotation.Nullable;
import android.util.Log;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.w.b.o;
import com.facebook.ads.internal.w.b.s;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c implements Thread.UncaughtExceptionHandler {
    private final Thread.UncaughtExceptionHandler a;
    private final Context b;
    private final Map<String, String> c;

    public c(@Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Context context, Map<String, String> map) {
        this.a = uncaughtExceptionHandler;
        if (context == null) {
            throw new IllegalArgumentException("Missing Context");
        }
        this.b = context.getApplicationContext();
        this.c = map;
    }

    private static void a() {
        try {
            Process.killProcess(Process.myPid());
        } catch (Throwable th) {
        }
        try {
            System.exit(10);
        } catch (Throwable th2) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            String strA = s.a(th);
            if (strA != null && strA.contains("com.facebook.ads")) {
                Map<String, String> mapA = new b(strA, this.c).a();
                mapA.put("subtype", "crash");
                mapA.put("subtype_code", "0");
                e.a(new d(o.b(), o.c(), mapA), this.b);
            }
        } catch (Exception e) {
        }
        if (com.facebook.ads.internal.r.a.X(this.b) && AdInternalSettings.d) {
            try {
                Log.e(AudienceNetworkAds.TAG, "Facebook Audience Network process crashed with exception: ", th);
            } catch (Throwable th2) {
            }
            a();
        } else if (this.a != null) {
            this.a.uncaughtException(thread, th);
        } else {
            a();
        }
    }
}
