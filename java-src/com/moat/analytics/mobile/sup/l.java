package com.moat.analytics.mobile.sup;

import android.os.Build;
import android.util.Base64;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoatAnalyticsThreadBridge;
import com.safedk.android.utils.Logger;
import java.net.URLEncoder;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class l extends Exception {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Exception f579;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static Long f580;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static final Long f581 = null;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/l;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/l;-><clinit>()V");
            safedk_l_clinit_90eaf2c66dda18b91e3647b95ac7ea7b();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/l;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    l(String str) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/l;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/l;-><init>(Ljava/lang/String;)V");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static void m492(Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/l;->ˊ(Ljava/lang/Exception;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/l;->ˊ(Ljava/lang/Exception;)V");
            m488safedk_l__085bdb1d0c9a697ec56afa66cb3e521d(exc);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/l;->ˊ(Ljava/lang/Exception;)V");
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static String m493(String str, Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/l;->ˎ(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/l;->ˎ(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;");
        String strM490safedk_l__f69fea7d629452b992435787ef473a76 = m490safedk_l__f69fea7d629452b992435787ef473a76(str, exc);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/l;->ˎ(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;");
        return strM490safedk_l__f69fea7d629452b992435787ef473a76;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static void m494() {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/l;->ˎ()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/l;->ˎ()V");
            m489safedk_l__137e0235ae65e7f9caefb7b718c27369();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/l;->ˎ()V");
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static void m495(Exception exc) {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/l;->ˏ(Ljava/lang/Exception;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/l;->ˏ(Ljava/lang/Exception;)V");
            m491safedk_l__26193cae97d08ae999a63464d3bc1e4d(exc);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/l;->ˏ(Ljava/lang/Exception;)V");
        }
    }

    static void safedk_l_clinit_90eaf2c66dda18b91e3647b95ac7ea7b() {
        f581 = 60000L;
        f579 = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private l(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.moat.analytics has been disabled");
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/l;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/sup/l;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }

    /* JADX INFO: renamed from: safedk_l_ˎ_f69fea7d629452b992435787ef473a76, reason: contains not printable characters */
    static String m490safedk_l__f69fea7d629452b992435787ef473a76(String p0, Exception p1) {
        return p1 instanceof l ? new StringBuilder().append(p0).append(" failed: ").append(p1.getMessage()).toString() : new StringBuilder().append(p0).append(" failed unexpectedly").toString();
    }

    /* JADX INFO: renamed from: safedk_l_ˏ_26193cae97d08ae999a63464d3bc1e4d, reason: contains not printable characters */
    static void m491safedk_l__26193cae97d08ae999a63464d3bc1e4d(Exception p0) {
        if (p.m522().f597) {
            Log.e("MoatException", Log.getStackTraceString(p0));
        } else {
            m492(p0);
        }
    }

    /* JADX INFO: renamed from: safedk_l_ˊ_085bdb1d0c9a697ec56afa66cb3e521d, reason: contains not printable characters */
    private static void m488safedk_l__085bdb1d0c9a697ec56afa66cb3e521d(Exception p0) {
        try {
            if (p.m522().f599 == p.a.f611) {
                int i = p.m522().f603;
                if (i != 0 && (i >= 100 || ((double) i) / 100.0d >= Math.random())) {
                    String str = "";
                    String strM556 = "";
                    String str2 = "";
                    String string = "";
                    StringBuilder sb = new StringBuilder("https://px.moatads.com/pixel.gif?e=0&i=MOATSDK1&ac=1");
                    sb.append(new StringBuilder("&zt=").append(p0 instanceof l ? 1 : 0).toString());
                    sb.append("&zr=".concat(String.valueOf(i)));
                    try {
                        sb.append(new StringBuilder("&zm=").append(p0.getMessage() == null ? "null" : URLEncoder.encode(Base64.encodeToString(p0.getMessage().getBytes("UTF-8"), 0), "UTF-8")).toString());
                        sb.append(new StringBuilder("&k=").append(URLEncoder.encode(Base64.encodeToString(Log.getStackTraceString(p0).getBytes("UTF-8"), 0), "UTF-8")).toString());
                    } catch (Exception e) {
                    }
                    try {
                        str = BuildConfig.NAMESPACE;
                        sb.append("&zMoatMMAKv=26d81e7cdf81479c04c1951ffb28bfa2bd7d8f4f");
                        str2 = BuildConfig.JMMAK_VERSION;
                        s.e eVarM552 = s.m552();
                        sb.append(new StringBuilder("&zMoatMMAKan=").append(eVarM552.m557()).toString());
                        strM556 = eVarM552.m556();
                        string = Integer.toString(Build.VERSION.SDK_INT);
                    } catch (Exception e2) {
                    }
                    sb.append(new StringBuilder("&d=Android:").append(str).append(":").append(strM556).append(":-").toString());
                    sb.append("&bo=".concat(String.valueOf(str2)));
                    sb.append("&bd=".concat(String.valueOf(string)));
                    Long lValueOf = Long.valueOf(System.currentTimeMillis());
                    sb.append("&t=".concat(String.valueOf(lValueOf)));
                    sb.append(new StringBuilder("&de=").append(String.format(Locale.ROOT, "%.0f", Double.valueOf(Math.floor(Math.random() * Math.pow(10.0d, 12.0d))))).toString());
                    sb.append("&cs=0");
                    if (f580 == null || lValueOf.longValue() - f580.longValue() > f581.longValue()) {
                        MoatAnalyticsThreadBridge.threadStart(new Thread() { // from class: com.moat.analytics.mobile.sup.n.3

                            /* JADX INFO: renamed from: ˏ */
                            private /* synthetic */ String f592;

                            AnonymousClass3() {
                                str = str;
                            }

                            @Override // java.lang.Thread, java.lang.Runnable
                            public final void run() {
                                try {
                                    n.m516(str);
                                } catch (Exception e3) {
                                }
                            }
                        });
                        f580 = lValueOf;
                    }
                }
            } else {
                f579 = p0;
            }
        } catch (Exception e3) {
        }
    }

    /* JADX INFO: renamed from: safedk_l_ˎ_137e0235ae65e7f9caefb7b718c27369, reason: contains not printable characters */
    static void m489safedk_l__137e0235ae65e7f9caefb7b718c27369() {
        if (f579 != null) {
            m492(f579);
            f579 = null;
        }
    }
}
