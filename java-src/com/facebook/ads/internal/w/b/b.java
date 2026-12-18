package com.facebook.ads.internal.w.b;

import com.bee7.sdk.adunit.VideoAdUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final b a = null;
    public static final b b = null;
    public static final b c = null;
    public static final b d = null;
    public static final b e = null;
    public static final b f = null;
    public static final b g = null;
    public static final b h = null;
    public static final b i = null;
    public static final b j = null;
    public static final b k = null;
    public static final b l = null;
    public static final b m = null;
    public static final b n = null;
    public static final b[] o = null;
    private static final String q = null;
    private static final /* synthetic */ b[] r = null;
    private final int p;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/b;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/b;-><clinit>()V");
        safedk_b_clinit_f3258ded0bff01d420235363c22ff5dc();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/b;-><clinit>()V");
    }

    private b(String str, int i2, int i3) {
        super(str, i2);
        this.p = i3;
    }

    public static String b() {
        return q;
    }

    static void safedk_b_clinit_f3258ded0bff01d420235363c22ff5dc() {
        a = new b("APP_AD", 0, 0);
        b = new b("LINK_AD", 1, 1);
        c = new b("APP_AD_V2", 2, 2);
        d = new b("LINK_AD_V2", 3, 3);
        e = new b("APP_ENGAGEMENT_AD", 4, 4);
        f = new b("AD_CHOICES", 5, 5);
        g = new b("JS_TRIGGER", 6, 6);
        h = new b("JS_TRIGGER_NO_AUTO_IMP_LOGGING", 7, 7);
        i = new b(VideoAdUnit.VIDEO_AD_ID, 8, 8);
        j = new b("INLINE_VIDEO_AD", 9, 9);
        k = new b("BANNER_TO_INTERSTITIAL", 10, 10);
        l = new b("NATIVE_CLOSE_BUTTON", 11, 11);
        m = new b("UNIFIED_LOGGING", 12, 16);
        n = new b("HTTP_LINKS", 13, 17);
        r = new b[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n};
        o = new b[]{d, e, f, h, l, m, n};
        JSONArray jSONArray = new JSONArray();
        for (b bVar : o) {
            jSONArray.put(bVar.a());
        }
        q = jSONArray.toString();
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) r.clone();
    }

    public int a() {
        return this.p;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.p);
    }
}
