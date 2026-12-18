package com.moat.analytics.mobile.iro;

import com.my.target.bj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class MoatAdEventType {
    public static final MoatAdEventType AD_EVT_COMPLETE = null;
    public static final MoatAdEventType AD_EVT_ENTER_FULLSCREEN = null;
    public static final MoatAdEventType AD_EVT_EXIT_FULLSCREEN = null;
    public static final MoatAdEventType AD_EVT_FIRST_QUARTILE = null;
    public static final MoatAdEventType AD_EVT_MID_POINT = null;
    public static final MoatAdEventType AD_EVT_PAUSED = null;
    public static final MoatAdEventType AD_EVT_PLAYING = null;
    public static final MoatAdEventType AD_EVT_SKIPPED = null;
    public static final MoatAdEventType AD_EVT_START = null;
    public static final MoatAdEventType AD_EVT_STOPPED = null;
    public static final MoatAdEventType AD_EVT_THIRD_QUARTILE = null;
    public static final MoatAdEventType AD_EVT_VOLUME_CHANGE = null;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static final /* synthetic */ MoatAdEventType[] f235 = null;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final String f236;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/MoatAdEventType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/MoatAdEventType;-><clinit>()V");
        safedk_MoatAdEventType_clinit_1ef39a699be7ad43a698750c153d4638();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/MoatAdEventType;-><clinit>()V");
    }

    public static MoatAdEventType valueOf(String str) {
        return (MoatAdEventType) Enum.valueOf(MoatAdEventType.class, str);
    }

    public static MoatAdEventType[] values() {
        return (MoatAdEventType[]) f235.clone();
    }

    static void safedk_MoatAdEventType_clinit_1ef39a699be7ad43a698750c153d4638() {
        AD_EVT_FIRST_QUARTILE = new MoatAdEventType("AD_EVT_FIRST_QUARTILE", 0, "AdVideoFirstQuartile");
        AD_EVT_MID_POINT = new MoatAdEventType("AD_EVT_MID_POINT", 1, "AdVideoMidpoint");
        AD_EVT_THIRD_QUARTILE = new MoatAdEventType("AD_EVT_THIRD_QUARTILE", 2, "AdVideoThirdQuartile");
        AD_EVT_COMPLETE = new MoatAdEventType("AD_EVT_COMPLETE", 3, "AdVideoComplete");
        AD_EVT_PAUSED = new MoatAdEventType("AD_EVT_PAUSED", 4, "AdPaused");
        AD_EVT_PLAYING = new MoatAdEventType("AD_EVT_PLAYING", 5, "AdPlaying");
        AD_EVT_START = new MoatAdEventType("AD_EVT_START", 6, "AdVideoStart");
        AD_EVT_STOPPED = new MoatAdEventType("AD_EVT_STOPPED", 7, "AdStopped");
        AD_EVT_SKIPPED = new MoatAdEventType("AD_EVT_SKIPPED", 8, "AdSkipped");
        AD_EVT_VOLUME_CHANGE = new MoatAdEventType("AD_EVT_VOLUME_CHANGE", 9, "AdVolumeChange");
        AD_EVT_ENTER_FULLSCREEN = new MoatAdEventType("AD_EVT_ENTER_FULLSCREEN", 10, "fullScreen");
        AD_EVT_EXIT_FULLSCREEN = new MoatAdEventType("AD_EVT_EXIT_FULLSCREEN", 11, bj.gm);
        f235 = new MoatAdEventType[]{AD_EVT_FIRST_QUARTILE, AD_EVT_MID_POINT, AD_EVT_THIRD_QUARTILE, AD_EVT_COMPLETE, AD_EVT_PAUSED, AD_EVT_PLAYING, AD_EVT_START, AD_EVT_STOPPED, AD_EVT_SKIPPED, AD_EVT_VOLUME_CHANGE, AD_EVT_ENTER_FULLSCREEN, AD_EVT_EXIT_FULLSCREEN};
    }

    private MoatAdEventType(String str, int i, String str2) {
        super(str, i);
        this.f236 = str2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f236;
    }

    public static MoatAdEventType fromString(String str) {
        if (str != null) {
            for (MoatAdEventType moatAdEventType : values()) {
                if (str.equalsIgnoreCase(moatAdEventType.toString())) {
                    return moatAdEventType;
                }
            }
        }
        return null;
    }
}
