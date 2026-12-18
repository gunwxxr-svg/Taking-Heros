package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: AdSpec.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v {
    public static final v a = null;
    public static final v b = null;
    public static final v c = null;
    public static final v d = null;
    public static final v e = null;
    public static final v f = null;
    public static final v g = null;
    public static final v h = null;
    public static final v i = null;
    public static final v j = null;
    public static final v k = null;
    public static final v l = null;
    public static final v m = null;
    public static final v n = null;
    public static final v o = null;
    public static final v p = null;
    public static final v q = null;
    public static final v r = null;
    public static final v s = null;
    public static final v t = null;
    private static final /* synthetic */ v[] u = null;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/v;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/v;-><clinit>()V");
        safedk_v_clinit_bc506e3bee5715d9b981a72d278d5fd3();
        startTimeStats.stopMeasure("Liqzone/v;-><clinit>()V");
    }

    private v(String str, int i2) {
        super(str, i2);
    }

    public static v valueOf(String name) {
        return (v) Enum.valueOf(v.class, name);
    }

    public static v[] values() {
        return (v[]) u.clone();
    }

    static void safedk_v_clinit_bc506e3bee5715d9b981a72d278d5fd3() {
        a = new v("VIDEO", 0);
        b = new v("RICH_MEDIA_GENERIC", 1);
        c = new v("STATIC_MED_RECT", 2);
        d = new v("RICH_MEDIA_BANNER", 3);
        e = new v("RICH_MEDIA_MED_RECT", 4);
        f = new v("STATIC_BANNER", 5);
        g = new v("STATIC_INTERSTITIAL", 6);
        h = new v("RICH_MEDIA_INTERSTITIAL", 7);
        i = new v("STATIC_INTERSTITIAL_LANDSCAPE", 8);
        j = new v("RICH_MEDIA_INTERSTITIAL_LANDSCAPE", 9);
        k = new v("TABLET_STATIC_INTERSTITIAL_LANDSCAPE", 10);
        l = new v("TABLET_STATIC_INTERSTITIAL", 11);
        m = new v("TABLET_RICH_MEDIA_INTERSTITIAL", 12);
        n = new v("TABLET_RICH_MEDIA_INTERSTITIAL_LANDSCAPE", 13);
        o = new v("STATIC_LEADERBOARD", 14);
        p = new v("STATIC_SKYSCRAPER", 15);
        q = new v("RICH_MEDIA_LEADERBOARD", 16);
        r = new v("RICH_MEDIA_SKYSCRAPER", 17);
        s = new v("VIDEO_TABLET", 18);
        t = new v("DATA_PUSH", 19);
        u = new v[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t};
    }
}
