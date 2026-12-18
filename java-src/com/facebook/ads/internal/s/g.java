package com.facebook.ads.internal.s;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final g a = null;
    public static final g b = null;
    public static final g c = null;
    public static final g d = null;
    public static final g e = null;
    public static final g f = null;
    public static final g g = null;
    public static final g h = null;
    public static final g i = null;
    public static final g j = null;
    public static final g k = null;
    public static final g l = null;
    public static final g m = null;
    public static final g n = null;
    public static final g o = null;
    public static final g p = null;
    public static final g q = null;
    public static final g r = null;
    public static final g s = null;
    public static final g t = null;
    public static final g u = null;
    private static final /* synthetic */ g[] w = null;
    private String v;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/s/g;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/s/g;-><clinit>()V");
        safedk_g_clinit_560e7b60cdb2cc6b43f639c87878dbc3();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/s/g;-><clinit>()V");
    }

    private g(String str, int i2, String str2) {
        super(str, i2);
        this.v = str2;
    }

    public static g a(String str) {
        for (g gVar : values()) {
            if (gVar.v.equalsIgnoreCase(str)) {
                return gVar;
            }
        }
        return null;
    }

    static void safedk_g_clinit_560e7b60cdb2cc6b43f639c87878dbc3() {
        a = new g("TEST", 0, "test");
        b = new g("BROWSER_SESSION", 1, "browser_session");
        c = new g("CLOSE", 2, "close");
        d = new g("SHOW_AD_CALLED", 3, "show_ad_called");
        e = new g("IMPRESSION", 4, "impression");
        f = new g("INVALIDATION", 5, "invalidation");
        g = new g("STORE", 6, "store");
        h = new g("OFF_TARGET_CLICK", 7, "off_target_click");
        i = new g("OPEN_LINK", 8, "open_link");
        j = new g("NATIVE_VIEW", 9, "native_view");
        k = new g("VIDEO", 10, "video");
        l = new g("USER_RETURN", 11, "user_return");
        m = new g("AD_REPORTING", 12, "x_out");
        n = new g("PREVIEW_IMPRESSION", 13, "preview_impression");
        o = new g("AD_SELECTION", 14, "ad_selection");
        p = new g("CLICK_GUARD", 15, "click_guard");
        q = new g("TWO_STEP", 16, "two_step_dialog");
        r = new g("TWO_STEP_CANCEL", 17, "two_step_cancel");
        s = new g("SWIPE_TO_CLICK", 18, "swipe_click");
        t = new g("CLOSE_BROWSE_VIEW", 19, "browse_view_closed");
        u = new g("WATCH_AND_X_MINIMIZED", 20, "watch_and_x_minimized");
        w = new g[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) w.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.v;
    }
}
