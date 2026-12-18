package tv.superawesome.lib.savideoplayer;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class SAVideoPlayerEvent {
    private static final /* synthetic */ SAVideoPlayerEvent[] $VALUES = null;
    public static final SAVideoPlayerEvent Video_15s = null;
    public static final SAVideoPlayerEvent Video_1_2 = null;
    public static final SAVideoPlayerEvent Video_1_4 = null;
    public static final SAVideoPlayerEvent Video_2s = null;
    public static final SAVideoPlayerEvent Video_3_4 = null;
    public static final SAVideoPlayerEvent Video_End = null;
    public static final SAVideoPlayerEvent Video_Error = null;
    public static final SAVideoPlayerEvent Video_Prepared = null;
    public static final SAVideoPlayerEvent Video_Start = null;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/savideoplayer/SAVideoPlayerEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/savideoplayer/SAVideoPlayerEvent;-><clinit>()V");
        safedk_SAVideoPlayerEvent_clinit_912d5b9afa0e74ab4c4bb4e9d226e4e8();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/savideoplayer/SAVideoPlayerEvent;-><clinit>()V");
    }

    private SAVideoPlayerEvent(String str, int i) {
        super(str, i);
    }

    public static SAVideoPlayerEvent valueOf(String name) {
        return (SAVideoPlayerEvent) Enum.valueOf(SAVideoPlayerEvent.class, name);
    }

    public static SAVideoPlayerEvent[] values() {
        return (SAVideoPlayerEvent[]) $VALUES.clone();
    }

    static void safedk_SAVideoPlayerEvent_clinit_912d5b9afa0e74ab4c4bb4e9d226e4e8() {
        Video_Prepared = new SAVideoPlayerEvent("Video_Prepared", 0);
        Video_Start = new SAVideoPlayerEvent("Video_Start", 1);
        Video_2s = new SAVideoPlayerEvent("Video_2s", 2);
        Video_1_4 = new SAVideoPlayerEvent("Video_1_4", 3);
        Video_1_2 = new SAVideoPlayerEvent("Video_1_2", 4);
        Video_3_4 = new SAVideoPlayerEvent("Video_3_4", 5);
        Video_End = new SAVideoPlayerEvent("Video_End", 6);
        Video_15s = new SAVideoPlayerEvent("Video_15s", 7);
        Video_Error = new SAVideoPlayerEvent("Video_Error", 8);
        $VALUES = new SAVideoPlayerEvent[]{Video_Prepared, Video_Start, Video_2s, Video_1_4, Video_1_2, Video_3_4, Video_End, Video_15s, Video_Error};
    }
}
