package com.mopub.mraid;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
final class MraidOrientation {
    private static final /* synthetic */ MraidOrientation[] $VALUES = null;
    public static final MraidOrientation LANDSCAPE = null;
    public static final MraidOrientation NONE = null;
    public static final MraidOrientation PORTRAIT = null;
    private final int mActivityInfoOrientation;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidOrientation;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidOrientation;-><clinit>()V");
        safedk_MraidOrientation_clinit_84f5b191d0d235f7d508604eead53252();
        startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidOrientation;-><clinit>()V");
    }

    public static MraidOrientation valueOf(String name) {
        return (MraidOrientation) Enum.valueOf(MraidOrientation.class, name);
    }

    public static MraidOrientation[] values() {
        return (MraidOrientation[]) $VALUES.clone();
    }

    static void safedk_MraidOrientation_clinit_84f5b191d0d235f7d508604eead53252() {
        PORTRAIT = new MraidOrientation("PORTRAIT", 0, 1);
        LANDSCAPE = new MraidOrientation("LANDSCAPE", 1, 0);
        NONE = new MraidOrientation(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 2, -1);
        $VALUES = new MraidOrientation[]{PORTRAIT, LANDSCAPE, NONE};
    }

    private MraidOrientation(String str, int i, int activityInfoOrientation) {
        super(str, i);
        this.mActivityInfoOrientation = activityInfoOrientation;
    }

    int getActivityInfoOrientation() {
        return this.mActivityInfoOrientation;
    }
}
