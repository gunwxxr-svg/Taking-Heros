package com.mopub.mobileads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
final class VideoTrackingEvent {
    private static final /* synthetic */ VideoTrackingEvent[] $VALUES = null;
    public static final VideoTrackingEvent COMPANION_AD_CLICK = null;
    public static final VideoTrackingEvent COMPANION_AD_VIEW = null;
    public static final VideoTrackingEvent COMPLETE = null;
    public static final VideoTrackingEvent FIRST_QUARTILE = null;
    public static final VideoTrackingEvent MIDPOINT = null;
    public static final VideoTrackingEvent START = null;
    public static final VideoTrackingEvent THIRD_QUARTILE = null;
    public static final VideoTrackingEvent UNKNOWN = null;
    private final String name;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/VideoTrackingEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VideoTrackingEvent;-><clinit>()V");
        safedk_VideoTrackingEvent_clinit_6f6cfbd096a53d675241e5d37c60799c();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VideoTrackingEvent;-><clinit>()V");
    }

    public static VideoTrackingEvent valueOf(String name) {
        return (VideoTrackingEvent) Enum.valueOf(VideoTrackingEvent.class, name);
    }

    public static VideoTrackingEvent[] values() {
        return (VideoTrackingEvent[]) $VALUES.clone();
    }

    static void safedk_VideoTrackingEvent_clinit_6f6cfbd096a53d675241e5d37c60799c() {
        START = new VideoTrackingEvent("START", 0, "start");
        FIRST_QUARTILE = new VideoTrackingEvent("FIRST_QUARTILE", 1, "firstQuartile");
        MIDPOINT = new VideoTrackingEvent("MIDPOINT", 2, "midpoint");
        THIRD_QUARTILE = new VideoTrackingEvent("THIRD_QUARTILE", 3, "thirdQuartile");
        COMPLETE = new VideoTrackingEvent("COMPLETE", 4, "complete");
        COMPANION_AD_VIEW = new VideoTrackingEvent("COMPANION_AD_VIEW", 5, "companionAdView");
        COMPANION_AD_CLICK = new VideoTrackingEvent("COMPANION_AD_CLICK", 6, "companionAdClick");
        UNKNOWN = new VideoTrackingEvent("UNKNOWN", 7, "");
        $VALUES = new VideoTrackingEvent[]{START, FIRST_QUARTILE, MIDPOINT, THIRD_QUARTILE, COMPLETE, COMPANION_AD_VIEW, COMPANION_AD_CLICK, UNKNOWN};
    }

    private VideoTrackingEvent(@NonNull String str, int i, String name) {
        super(str, i);
        this.name = name;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    @NonNull
    public static VideoTrackingEvent fromString(@Nullable String name) {
        if (name == null) {
            return UNKNOWN;
        }
        for (VideoTrackingEvent event : values()) {
            if (name.equals(event.getName())) {
                return event;
            }
        }
        return UNKNOWN;
    }
}
