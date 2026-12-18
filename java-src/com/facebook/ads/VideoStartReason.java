package com.facebook.ads;

import com.facebook.ads.internal.view.i.a.a;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class VideoStartReason {
    public static final VideoStartReason AUTO_STARTED = null;
    public static final VideoStartReason NOT_STARTED = null;
    public static final VideoStartReason USER_STARTED = null;
    private static final /* synthetic */ VideoStartReason[] b = null;
    private final a a;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/VideoStartReason;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/VideoStartReason;-><clinit>()V");
        safedk_VideoStartReason_clinit_31943efad4eab9d456957ffff995bd38();
        startTimeStats.stopMeasure("Lcom/facebook/ads/VideoStartReason;-><clinit>()V");
    }

    private VideoStartReason(String str, int i, a aVar) {
        super(str, i);
        this.a = aVar;
    }

    static void safedk_VideoStartReason_clinit_31943efad4eab9d456957ffff995bd38() {
        NOT_STARTED = new VideoStartReason("NOT_STARTED", 0, a.a);
        USER_STARTED = new VideoStartReason("USER_STARTED", 1, a.b);
        AUTO_STARTED = new VideoStartReason("AUTO_STARTED", 2, a.c);
        b = new VideoStartReason[]{NOT_STARTED, USER_STARTED, AUTO_STARTED};
    }

    public static VideoStartReason valueOf(String str) {
        return (VideoStartReason) Enum.valueOf(VideoStartReason.class, str);
    }

    public static VideoStartReason[] values() {
        return (VideoStartReason[]) b.clone();
    }

    a a() {
        return this.a;
    }
}
