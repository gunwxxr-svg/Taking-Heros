package com.integralads.avid.library.adcolony.session.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class MediaType {
    public static final MediaType DISPLAY = null;
    public static final MediaType VIDEO = null;
    private static final /* synthetic */ MediaType[] b = null;
    private final String a;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/session/internal/MediaType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/internal/MediaType;-><clinit>()V");
        safedk_MediaType_clinit_a7bbac1e7650e598342cbddc98d88623();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/internal/MediaType;-><clinit>()V");
    }

    public static MediaType valueOf(String name) {
        return (MediaType) Enum.valueOf(MediaType.class, name);
    }

    public static MediaType[] values() {
        return (MediaType[]) b.clone();
    }

    static void safedk_MediaType_clinit_a7bbac1e7650e598342cbddc98d88623() {
        DISPLAY = new MediaType("DISPLAY", 0, "display");
        VIDEO = new MediaType("VIDEO", 1, "video");
        b = new MediaType[]{DISPLAY, VIDEO};
    }

    private MediaType(String str, int i, String value) {
        super(str, i);
        this.a = value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
