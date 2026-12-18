package com.facebook.ads;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.EnumSet;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class CacheFlag {
    public static final EnumSet<CacheFlag> ALL = null;
    public static final CacheFlag ICON = null;
    public static final CacheFlag IMAGE = null;
    public static final CacheFlag NONE = null;
    public static final CacheFlag VIDEO = null;
    private static final /* synthetic */ CacheFlag[] a = null;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/CacheFlag;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/CacheFlag;-><clinit>()V");
        safedk_CacheFlag_clinit_9114fe0e770a8d498f93739d464c039d();
        startTimeStats.stopMeasure("Lcom/facebook/ads/CacheFlag;-><clinit>()V");
    }

    private CacheFlag(String str, int i) {
        super(str, i);
    }

    static void safedk_CacheFlag_clinit_9114fe0e770a8d498f93739d464c039d() {
        NONE = new CacheFlag(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0);
        ICON = new CacheFlag("ICON", 1);
        IMAGE = new CacheFlag("IMAGE", 2);
        VIDEO = new CacheFlag("VIDEO", 3);
        a = new CacheFlag[]{NONE, ICON, IMAGE, VIDEO};
        ALL = EnumSet.allOf(CacheFlag.class);
    }

    public static CacheFlag valueOf(String str) {
        return (CacheFlag) Enum.valueOf(CacheFlag.class, str);
    }

    public static CacheFlag[] values() {
        return (CacheFlag[]) a.clone();
    }
}
