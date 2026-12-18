package com.integralads.avid.library.inmobi.session.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class MediaType {
    private static final /* synthetic */ MediaType[] $VALUES = null;
    public static final MediaType DISPLAY = null;
    public static final MediaType VIDEO = null;
    private final String value;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/session/internal/MediaType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/internal/MediaType;-><clinit>()V");
        safedk_MediaType_clinit_1938e3626edc44fb42f5427d814bb271();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/internal/MediaType;-><clinit>()V");
    }

    public static MediaType valueOf(String str) {
        return (MediaType) Enum.valueOf(MediaType.class, str);
    }

    public static MediaType[] values() {
        return (MediaType[]) $VALUES.clone();
    }

    static void safedk_MediaType_clinit_1938e3626edc44fb42f5427d814bb271() {
        DISPLAY = new MediaType("DISPLAY", 0, "display");
        VIDEO = new MediaType("VIDEO", 1, "video");
        $VALUES = new MediaType[]{DISPLAY, VIDEO};
    }

    private MediaType(String str, int i, String str2) {
        super(str, i);
        this.value = str2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }
}
