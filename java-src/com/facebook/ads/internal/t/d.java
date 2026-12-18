package com.facebook.ads.internal.t;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final d a = null;
    public static final d b = null;
    private static final /* synthetic */ d[] d = null;
    private final long c;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/d;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/t/d;-><clinit>()V");
        safedk_d_clinit_d368217074e3ebc5ac24e51c39cbd783();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/t/d;-><clinit>()V");
    }

    private d(String str, int i, long j) {
        super(str, i);
        this.c = j;
    }

    static void safedk_d_clinit_d368217074e3ebc5ac24e51c39cbd783() {
        a = new d(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0, 0L);
        b = new d(NetstatsParserPatterns.TYPE_BOTH_PATTERN, 1, 1L);
        d = new d[]{a, b};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) d.clone();
    }

    public long a() {
        return this.c;
    }
}
