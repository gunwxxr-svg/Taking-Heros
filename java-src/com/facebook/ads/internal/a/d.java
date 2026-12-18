package com.facebook.ads.internal.a;

import android.text.TextUtils;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final d a = null;
    public static final d b = null;
    public static final d c = null;
    private static final /* synthetic */ d[] d = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/d;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/d;-><clinit>()V");
        safedk_d_clinit_6ba86a4a33f879ff0d5e00040107b471();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/d;-><clinit>()V");
    }

    private d(String str, int i) {
        super(str, i);
    }

    public static d a(String str) {
        if (TextUtils.isEmpty(str)) {
            return a;
        }
        try {
            return valueOf(str.toUpperCase(Locale.US));
        } catch (IllegalArgumentException e) {
            return a;
        }
    }

    static void safedk_d_clinit_6ba86a4a33f879ff0d5e00040107b471() {
        a = new d(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0);
        b = new d("INSTALLED", 1);
        c = new d("NOT_INSTALLED", 2);
        d = new d[]{a, b, c};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) d.clone();
    }
}
