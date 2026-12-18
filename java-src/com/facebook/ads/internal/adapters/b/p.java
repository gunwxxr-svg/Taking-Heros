package com.facebook.ads.internal.adapters.b;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    public static final p a = null;
    public static final p b = null;
    public static final p c = null;
    private static final /* synthetic */ p[] d = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/b/p;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/b/p;-><clinit>()V");
        safedk_p_clinit_e7aace4ba310bde05137cb23a4df7084();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/b/p;-><clinit>()V");
    }

    private p(String str, int i) {
        super(str, i);
    }

    public static p a(String str) {
        try {
            return valueOf(str);
        } catch (IllegalArgumentException e) {
            return c;
        }
    }

    static void safedk_p_clinit_e7aace4ba310bde05137cb23a4df7084() {
        a = new p("WEBVIEW_PRECACHE", 0);
        b = new p("PROXY_PRECACHE", 1);
        c = new p("FILE_PRECACHE", 2);
        d = new p[]{a, b, c};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) d.clone();
    }
}
