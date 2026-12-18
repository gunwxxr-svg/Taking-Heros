package com.facebook.ads.internal.p;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.facebook.ads.internal.v.a.p;
import com.facebook.ads.internal.w.e.d;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    private static final String a = null;
    private static final AtomicBoolean b = null;
    private static com.facebook.ads.internal.v.a.b c;
    private static String d;
    private static LinkedHashMap<String, String> e;
    private static String f;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/p/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/p/a;-><clinit>()V");
            safedk_a_clinit_176d371c935d6d469cbae4521692cfcc();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/p/a;-><clinit>()V");
        }
    }

    public static String a(int i) {
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i / "bbbbbbbbbb".length(); i2++) {
            sb.append("bbbbbbbbbb");
        }
        return sb.toString();
    }

    @SuppressLint({"CatchGeneralException"})
    public static void a(Context context, com.facebook.ads.internal.v.a.b bVar) {
        if (b.get() || !(context instanceof Application)) {
            return;
        }
        f = context.getPackageName();
        c = bVar;
        d = UUID.randomUUID().toString();
        b.compareAndSet(false, true);
    }

    @SuppressLint({"CatchGeneralException"})
    public static void a(Context context, String str, String str2) {
        com.facebook.ads.internal.v.a.a aVarA = null;
        if (b.get() && com.facebook.ads.internal.r.a.z(context) && Math.random() <= com.facebook.ads.internal.r.a.B(context)) {
            e = new LinkedHashMap<>();
            e.put(b.a.toString(), str2);
            e.put(b.b.toString(), "AN_ANDROID");
            e.put(b.c.toString(), str);
            e.put(b.d.toString(), f);
            e.put(b.e.toString(), d);
            String strA = new p().a((Map<? extends String, ? extends String>) e).a();
            if (com.facebook.ads.internal.r.a.C(context) && Math.random() <= com.facebook.ads.internal.r.a.E(context)) {
                strA = strA + Constants.RequestParameters.AMPERSAND + b.f.toString() + Constants.RequestParameters.EQUAL + a(com.facebook.ads.internal.r.a.D(context));
            }
            try {
                aVarA = d.a(context);
                String str3 = com.facebook.ads.internal.r.a.A(context) + Constants.RequestParameters.AMPERSAND + strA;
                if (str3 != null && !str3.isEmpty()) {
                    aVarA.a(str3, (p) null, c);
                }
            } catch (Exception e2) {
                Log.e(a, "Bot Detection Network Signal Error", e2);
            } finally {
                aVarA.b();
            }
        }
    }

    static void safedk_a_clinit_176d371c935d6d469cbae4521692cfcc() {
        a = a.class.getSimpleName();
        b = new AtomicBoolean();
    }
}
