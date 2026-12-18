package com.facebook.ads.internal.n;

import android.content.Context;
import android.support.annotation.UiThread;
import android.util.Log;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.dynamite.ProviderConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UiThread
public final class a {
    private static boolean a;

    public static synchronized void a(Context context) {
        if (com.facebook.ads.internal.i.a.a() == null) {
            Context applicationContext = context.getApplicationContext();
            com.facebook.ads.internal.i.a.a(applicationContext);
            c(applicationContext);
        }
    }

    public static synchronized void b(Context context) {
        Context contextA = com.facebook.ads.internal.i.a.a();
        if (contextA == null) {
            contextA = context.getApplicationContext();
            com.facebook.ads.internal.i.a.a(contextA);
            c(contextA);
            Log.e(AudienceNetworkAds.TAG, "You don't call AudienceNetworkAds.initialize(). Some functionality may not work properly.");
            com.facebook.ads.internal.w.h.a.a(contextA, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.p, new Exception("initialize() not called."));
        }
        if (!a) {
            if (com.facebook.ads.internal.r.a.p(contextA)) {
                try {
                    Thread.setDefaultUncaughtExceptionHandler(new com.facebook.ads.internal.k.c(Thread.getDefaultUncaughtExceptionHandler(), contextA, d.b(contextA)));
                } catch (SecurityException e) {
                    Log.e(AudienceNetworkAds.TAG, "No permissions to set the default uncaught exception handler", e);
                }
            }
            a = true;
        }
    }

    private static synchronized void c(final Context context) {
        if (com.facebook.ads.internal.w.h.a.a == null) {
            com.facebook.ads.internal.w.h.a.a = new com.facebook.ads.internal.w.h.a.InterfaceC0069a() { // from class: com.facebook.ads.internal.n.a.1
                @Override // com.facebook.ads.internal.w.h.a.InterfaceC0069a
                public Map<String, String> a() {
                    return d.b(context);
                }

                @Override // com.facebook.ads.internal.w.h.a.InterfaceC0069a
                public boolean b() {
                    return com.facebook.ads.internal.w.b.a.a();
                }
            };
        }
        com.facebook.ads.internal.w.a.b.a(context);
    }
}
