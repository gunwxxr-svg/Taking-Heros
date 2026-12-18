package com.facebook.ads.internal.view.i.d;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static final d a = null;
    public static final d b = null;
    public static final d c = null;
    public static final d d = null;
    public static final d e = null;
    public static final d f = null;
    public static final d g = null;
    public static final d h = null;
    private static final /* synthetic */ d[] i = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d/d;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d/d;-><clinit>()V");
        safedk_d_clinit_e57d15ba2e471b3b4e738edc9e388427();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d/d;-><clinit>()V");
    }

    private d(String str, int i2) {
        super(str, i2);
    }

    static void safedk_d_clinit_e57d15ba2e471b3b4e738edc9e388427() {
        a = new d("IDLE", 0);
        b = new d("PREPARING", 1);
        c = new d("PREPARED", 2);
        d = new d("STARTED", 3);
        e = new d("PAUSED", 4);
        f = new d("BUFFERING", 5);
        g = new d("PLAYBACK_COMPLETED", 6);
        h = new d("ERROR", 7);
        i = new d[]{a, b, c, d, e, f, g, h};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) i.clone();
    }
}
