package com.moat.analytics.mobile.cha;

import android.os.Build;
import android.util.Base64;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoatAnalyticsThreadBridge;
import com.safedk.android.utils.Logger;
import java.net.URLEncoder;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class o extends Exception {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static Exception f144;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final Long f145 = null;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static Long f146;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/o;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/o;-><clinit>()V");
            safedk_o_clinit_c631d84e98f7931e06b6175a188c49f1();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/o;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    o(String str) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/o;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/o;-><init>(Ljava/lang/String;)V");
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static void m151(Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/o;->ˋ(Ljava/lang/Exception;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/o;->ˋ(Ljava/lang/Exception;)V");
            m147safedk_o__d59b1ee7e961671bf83b9101804d6ca6(exc);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/o;->ˋ(Ljava/lang/Exception;)V");
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static String m152(String str, Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/o;->ˎ(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/o;->ˎ(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;");
        String strM149safedk_o__a34c82c0d486c88ff32fedce33f496cd = m149safedk_o__a34c82c0d486c88ff32fedce33f496cd(str, exc);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/o;->ˎ(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;");
        return strM149safedk_o__a34c82c0d486c88ff32fedce33f496cd;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static void m153(Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/o;->ˎ(Ljava/lang/Exception;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/o;->ˎ(Ljava/lang/Exception;)V");
            m148safedk_o__28b6dd0cbfc7ae0ddcc6f66e324f3221(exc);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/o;->ˎ(Ljava/lang/Exception;)V");
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static void m154() {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/o;->ॱ()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/o;->ॱ()V");
            m150safedk_o__737d2c8d5a7dbbca7dbbe3ee667df1fa();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/o;->ॱ()V");
        }
    }

    static void safedk_o_clinit_c631d84e98f7931e06b6175a188c49f1() {
        f145 = 60000L;
        f144 = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private o(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.moat.analytics has been disabled");
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/o;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/cha/o;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX INFO: renamed from: safedk_o_ˎ_a34c82c0d486c88ff32fedce33f496cd, reason: contains not printable characters */
    static String m149safedk_o__a34c82c0d486c88ff32fedce33f496cd(String p0, Exception p1) {
        return p1 instanceof o ? p0 + " failed: " + p1.getMessage() : p0 + " failed unexpectedly";
    }

    /* JADX INFO: renamed from: safedk_o_ˎ_28b6dd0cbfc7ae0ddcc6f66e324f3221, reason: contains not printable characters */
    static void m148safedk_o__28b6dd0cbfc7ae0ddcc6f66e324f3221(Exception p0) {
        if (t.m187().f186) {
            Log.e("MoatException", Log.getStackTraceString(p0));
        } else {
            m151(p0);
        }
    }

    /* JADX INFO: renamed from: safedk_o_ˋ_d59b1ee7e961671bf83b9101804d6ca6, reason: contains not printable characters */
    private static void m147safedk_o__d59b1ee7e961671bf83b9101804d6ca6(Exception p0) {
        try {
            if (t.m187().f185 == t.a.f196) {
                int i = t.m187().f188;
                if (i != 0 && (i >= 100 || ((double) i) / 100.0d >= Math.random())) {
                    String str = "";
                    String strM177 = "";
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
                        str = BuildConfig.NAMESPACE;
                        sb.append("&zMoatMMAKv=35d482907bc2811c2e46b96f16eb5f9fe00185f3");
                        str2 = BuildConfig.JMMAK_VERSION;
                        r.e eVarM167 = r.m167();
                        sb.append("&zMoatMMAKan=" + eVarM167.m178());
                        strM177 = eVarM167.m177();
                        string = Integer.toString(Build.VERSION.SDK_INT);
                    } catch (Exception e2) {
                    }
                    sb.append("&d=Android:" + str + ":" + strM177 + ":-");
                    sb.append("&bo=" + str2);
                    sb.append("&bd=" + string);
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    sb.append("&t=" + lValueOf);
                    sb.append("&de=" + String.format(Locale.ROOT, "%.0f", Double.valueOf(Math.floor(Math.random() * Math.pow(10.0d, 12.0d)))));
                    sb.append("&cs=0");
                    if (f146 == null || lValueOf.longValue() - f146.longValue() > f145.longValue()) {
                        MoatAnalyticsThreadBridge.threadStart(new Thread() { // from class: com.moat.analytics.mobile.cha.m.2

                            /* JADX INFO: renamed from: ˎ */
                            private /* synthetic */ String f133;

                            AnonymousClass2() {
                                str = str;
                            }

                            @Override // java.lang.Thread, java.lang.Runnable
                            public final void run() {
                                try {
                                    m.m127(str);
                                } catch (Exception e3) {
                                }
                            }
                        });
                        f146 = lValueOf;
                    }
                }
            } else {
                f144 = p0;
            }
        } catch (Exception e3) {
        }
    }

    /* JADX INFO: renamed from: safedk_o_ॱ_737d2c8d5a7dbbca7dbbe3ee667df1fa, reason: contains not printable characters */
    static void m150safedk_o__737d2c8d5a7dbbca7dbbe3ee667df1fa() {
        if (f144 != null) {
            m151(f144);
            f144 = null;
        }
    }
}
