package com.facebook.ads.internal.w.h;

import android.content.Context;
import android.support.annotation.AnyThread;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.util.Log;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.k.e;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
@AnyThread
public class a {

    @Nullable
    public static InterfaceC0069a a;

    @VisibleForTesting
    static Executor b;
    public static boolean c;
    private static final Set<Integer> d = null;

    /* JADX INFO: renamed from: com.facebook.ads.internal.w.h.a$a, reason: collision with other inner class name */
    public interface InterfaceC0069a {
        Map<String, String> a();

        boolean b();
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/h/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/h/a;-><clinit>()V");
            safedk_a_clinit_bc7cec7ec23579c08e5fd89037b06a6d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/h/a;-><clinit>()V");
        }
    }

    public static void a(Context context, String str, int i, Exception exc) {
        boolean z = false;
        try {
            synchronized (d) {
                if (!d.contains(Integer.valueOf(i))) {
                    d.add(Integer.valueOf(i));
                    z = true;
                }
            }
            if (z && a(context, str, i, Math.random())) {
                c(context, str, i, exc);
            }
        } catch (Throwable th) {
            a(th);
        }
    }

    public static void a(Throwable th) {
        Log.e(AudienceNetworkAds.TAG, "Exception during logging debug event.", th);
        if (c) {
            throw new RuntimeException(th);
        }
    }

    @VisibleForTesting
    static boolean a(Context context, String str, int i, double d2) {
        return d2 >= 1.0d - (com.facebook.ads.internal.r.a.s(context).contains(new StringBuilder().append(str).append(":").append(i).toString()) ? ((double) (com.facebook.ads.internal.r.a.u(context) * com.facebook.ads.internal.r.a.t(context))) / 10000.0d : ((double) com.facebook.ads.internal.r.a.u(context)) / 100.0d);
    }

    public static void b(Context context, String str, int i, Exception exc) {
        try {
            if (context == null) {
                a(new RuntimeException("Can't log Debug Event. Context is null."));
                return;
            }
            com.facebook.ads.internal.i.a.a(context);
            if (c) {
                String str2 = "Debug crash because of event with subtype = " + str + ", subtypeCode = " + i;
                if (!AdInternalSettings.d || i != b.aa) {
                    throw new RuntimeException(str2, exc);
                }
            }
            if (a(context, str, i, Math.random())) {
                c(context, str, i, exc);
            }
        } catch (Throwable th) {
            a(th);
        }
    }

    private static void c(final Context context, final String str, final int i, final Exception exc) {
        if (a != null && a.b()) {
            Log.e(AudienceNetworkAds.TAG, "Debug Event with subtype = " + str + ", subtypeCode = " + i, exc);
        }
        FacebookAudienceNetworkThreadBridge.executorExecute(b, new Runnable() { // from class: com.facebook.ads.internal.w.h.a.1
            @Override // java.lang.Runnable
            public void run() {
                Map<String, String> map;
                try {
                    if (a.a != null) {
                        map = a.a.a();
                    } else {
                        if (a.c) {
                            throw new RuntimeException("Debug crash because sEnvironmentDataProvider not injected", exc);
                        }
                        map = new HashMap<>();
                    }
                    map.put("subtype", str);
                    map.put("subtype_code", String.valueOf(i));
                    e.a(exc, context, map);
                } catch (Throwable th) {
                    a.a(th);
                }
            }
        });
    }

    static void safedk_a_clinit_bc7cec7ec23579c08e5fd89037b06a6d() {
        d = new HashSet();
        b = Executors.newSingleThreadExecutor();
        c = false;
    }
}
