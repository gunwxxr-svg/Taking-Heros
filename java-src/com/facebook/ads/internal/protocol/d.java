package com.facebook.ads.internal.protocol;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchService;
import java.io.Serializable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Serializable {

    @Deprecated
    public static final d a = null;
    public static final d b = null;
    public static final d c = null;
    public static final d d = null;
    public static final d e = null;
    private static final /* synthetic */ d[] h = null;
    private final int f;
    private final int g;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/protocol/d;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/protocol/d;-><clinit>()V");
        safedk_d_clinit_989bb67854950ec3608cb1a167adfc7d();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/protocol/d;-><clinit>()V");
    }

    private d(String str, int i, int i2, int i3) {
        super(str, i);
        this.f = i2;
        this.g = i3;
    }

    public static d a(int i, int i2) {
        if (b.g == i2 && b.f == i) {
            return b;
        }
        if (a.g == i2 && a.f == i) {
            return a;
        }
        if (c.g == i2 && c.f == i) {
            return c;
        }
        if (d.g == i2 && d.f == i) {
            return d;
        }
        if (e.g == i2 && e.f == i) {
            return e;
        }
        return null;
    }

    static void safedk_d_clinit_989bb67854950ec3608cb1a167adfc7d() {
        a = new d("BANNER_320_50", 0, FetchService.ACTION_LOGGING, 50);
        b = new d("INTERSTITIAL", 1, 0, 0);
        c = new d("BANNER_HEIGHT_50", 2, -1, 50);
        d = new d("BANNER_HEIGHT_90", 3, -1, 90);
        e = new d("RECTANGLE_HEIGHT_250", 4, -1, 250);
        h = new d[]{a, b, c, d, e};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) h.clone();
    }

    public int a() {
        return this.f;
    }

    public int b() {
        return this.g;
    }
}
