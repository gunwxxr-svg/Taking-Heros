package com.moat.analytics.mobile.iro;

import android.os.Build;
import android.util.Base64;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoatAnalyticsThreadBridge;
import com.safedk.android.utils.Logger;
import java.net.URLEncoder;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class o extends Exception {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static Exception f367;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static Long f368;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final Long f369 = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/o;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/o;-><clinit>()V");
            safedk_o_clinit_f2e1f8e14b6a686d5e0f410f8c4c1e26();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/o;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    o(String str) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/o;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/o;-><init>(Ljava/lang/String;)V");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static void m334() {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/o;->ˊ()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/o;->ˊ()V");
            m331safedk_o__eff334fe78274d88ac33f6c7695def5a();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/o;->ˊ()V");
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static void m335(Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/o;->ˊ(Ljava/lang/Exception;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/o;->ˊ(Ljava/lang/Exception;)V");
            m330safedk_o__a78ac7ecc63ed842037105a27bb2e197(exc);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/o;->ˊ(Ljava/lang/Exception;)V");
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static String m336(String str, Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/o;->ॱ(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/o;->ॱ(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;");
        String strM333safedk_o__8e4b25c925cea815cff3622a6132599b = m333safedk_o__8e4b25c925cea815cff3622a6132599b(str, exc);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/o;->ॱ(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;");
        return strM333safedk_o__8e4b25c925cea815cff3622a6132599b;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static void m337(Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/o;->ॱ(Ljava/lang/Exception;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/o;->ॱ(Ljava/lang/Exception;)V");
            m332safedk_o__5ed647769334d22f42ea43fdbaa1488c(exc);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/o;->ॱ(Ljava/lang/Exception;)V");
        }
    }

    static void safedk_o_clinit_f2e1f8e14b6a686d5e0f410f8c4c1e26() {
        f369 = 60000L;
        f367 = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private o(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.moat.analytics has been disabled");
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/o;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/iro/o;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX INFO: renamed from: safedk_o_ॱ_8e4b25c925cea815cff3622a6132599b, reason: contains not printable characters */
    static String m333safedk_o__8e4b25c925cea815cff3622a6132599b(String p0, Exception p1) {
        return p1 instanceof o ? p0 + " failed: " + p1.getMessage() : p0 + " failed unexpectedly";
    }

    /* JADX INFO: renamed from: safedk_o_ॱ_5ed647769334d22f42ea43fdbaa1488c, reason: contains not printable characters */
    static void m332safedk_o__5ed647769334d22f42ea43fdbaa1488c(Exception p0) {
        if (t.m366().f406) {
            Log.e("MoatException", Log.getStackTraceString(p0));
        } else {
            m335(p0);
        }
    }

    /* JADX INFO: renamed from: safedk_o_ˊ_a78ac7ecc63ed842037105a27bb2e197, reason: contains not printable characters */
    private static void m330safedk_o__a78ac7ecc63ed842037105a27bb2e197(Exception p0) {
        try {
            if (t.m366().f404 == t.c.f421) {
                int i = t.m366().f402;
                if (i != 0 && (i >= 100 || ((double) i) / 100.0d >= Math.random())) {
                    String str = "";
                    String strM351 = "";
                    String str2 = "";
                    String string = "";
                    StringBuilder sb = new StringBuilder("https://px.moatads.com/pixel.gif?e=0&i=MOATSDK1&ac=1");
                    sb.append("&zt=" + (p0 instanceof o ? 1 : 0));
                    sb.append("&zr=" + i);
                    try {
                        sb.append("&zm=" + (p0.getMessage() == null ? "null" : URLEncoder.encode(Base64.encodeToString(p0.getMessage().getBytes("UTF-8"), 0), "UTF-8")));
                        sb.append("&k=" + URLEncoder.encode(Base64.encodeToString(Log.getStackTraceString(p0).getBytes("UTF-8"), 0), "UTF-8"));
                    } catch (Exception e) {
                    }
                    try {
                        str = "IRO";
                        sb.append("&zMoatMMAKv=2bc3418b93f01686fcbd1ebebcc04694651821b2");
                        str2 = "2.4.0";
                        p.b bVarM344 = p.m344();
                        sb.append("&zMoatMMAKan=" + bVarM344.m352());
                        strM351 = bVarM344.m351();
                        string = Integer.toString(Build.VERSION.SDK_INT);
                    } catch (Exception e2) {
                    }
                    sb.append("&d=Android:" + str + ":" + strM351 + ":-");
                    sb.append("&bo=" + str2);
                    sb.append("&bd=" + string);
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    sb.append("&t=" + lValueOf);
                    sb.append("&de=" + String.format(Locale.ROOT, "%.0f", Double.valueOf(Math.floor(Math.random() * Math.pow(10.0d, 12.0d)))));
                    sb.append("&cs=0");
                    if (f368 == null || lValueOf.longValue() - f368.longValue() > f369.longValue()) {
                        MoatAnalyticsThreadBridge.threadStart(new Thread() { // from class: com.moat.analytics.mobile.iro.l.1

                            /* JADX INFO: renamed from: ˎ */
                            private /* synthetic */ String f357;

                            AnonymousClass1() {
                                str = str;
                            }

                            @Override // java.lang.Thread, java.lang.Runnable
                            public final void run() {
                                try {
                                    l.m329(str);
                                } catch (Exception e3) {
                                }
                            }
                        });
                        f368 = lValueOf;
                    }
                }
            } else {
                f367 = p0;
            }
        } catch (Exception e3) {
        }
    }

    /* JADX INFO: renamed from: safedk_o_ˊ_eff334fe78274d88ac33f6c7695def5a, reason: contains not printable characters */
    static void m331safedk_o__eff334fe78274d88ac33f6c7695def5a() {
        if (f367 != null) {
            m335(f367);
            f367 = null;
        }
    }
}
