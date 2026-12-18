package com.facebook.ads.internal.u;

import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static Map<String, Long> a;
    private static Map<String, Long> b;
    private static Map<String, String> c;

    /* JADX INFO: renamed from: com.facebook.ads.internal.u.a$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/u/a$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/u/a$1;-><clinit>()V");
                safedk_a$1_clinit_964b2b0eb09f31d4665b735b72ad26d5();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/u/a$1;-><clinit>()V");
            }
        }

        static void safedk_a$1_clinit_964b2b0eb09f31d4665b735b72ad26d5() {
            a = new int[com.facebook.ads.internal.protocol.c.values().length];
            try {
                a[com.facebook.ads.internal.protocol.c.b.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[com.facebook.ads.internal.protocol.c.c.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[com.facebook.ads.internal.protocol.c.d.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[com.facebook.ads.internal.protocol.c.a.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/u/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/u/a;-><clinit>()V");
            safedk_a_clinit_7725d096919dee3a9374cfaaae5bec1c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/u/a;-><clinit>()V");
        }
    }

    public static void a(long j, b bVar) {
        a.put(d(bVar), Long.valueOf(j));
    }

    public static void a(String str, b bVar) {
        c.put(d(bVar), str);
    }

    public static boolean a(b bVar) {
        long jLongValue;
        String strD = d(bVar);
        if (!b.containsKey(strD)) {
            return false;
        }
        long jLongValue2 = b.get(strD).longValue();
        com.facebook.ads.internal.protocol.c cVarC = bVar.c();
        if (!a.containsKey(strD)) {
            switch (AnonymousClass1.a[cVarC.ordinal()]) {
                case 1:
                    jLongValue = MTGInterstitialActivity.WEB_LOAD_TIME;
                    break;
                case 2:
                case 3:
                    jLongValue = -1000;
                    break;
                default:
                    jLongValue = -1000;
                    break;
            }
        } else {
            jLongValue = a.get(strD).longValue();
        }
        return System.currentTimeMillis() - jLongValue2 < jLongValue;
    }

    public static void b(b bVar) {
        b.put(d(bVar), Long.valueOf(System.currentTimeMillis()));
    }

    public static String c(b bVar) {
        return c.get(d(bVar));
    }

    private static String d(b bVar) {
        Locale locale = Locale.US;
        Object[] objArr = new Object[6];
        objArr[0] = bVar.b();
        objArr[1] = bVar.c();
        objArr[2] = bVar.a();
        objArr[3] = Integer.valueOf(bVar.d() == null ? 0 : bVar.d().a());
        objArr[4] = Integer.valueOf(bVar.d() != null ? bVar.d().b() : 0);
        objArr[5] = Integer.valueOf(bVar.e());
        return String.format(locale, "%s:%s:%s:%d:%d:%d", objArr);
    }

    static void safedk_a_clinit_7725d096919dee3a9374cfaaae5bec1c() {
        a = new ConcurrentHashMap();
        b = new ConcurrentHashMap();
        c = new ConcurrentHashMap();
    }
}
