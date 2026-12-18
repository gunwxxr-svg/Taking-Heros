package com.facebook.ads;

import com.facebook.ads.internal.t.l;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class VideoAutoplayBehavior {
    public static final VideoAutoplayBehavior DEFAULT = null;
    public static final VideoAutoplayBehavior OFF = null;
    public static final VideoAutoplayBehavior ON = null;
    private static final /* synthetic */ VideoAutoplayBehavior[] a = null;

    /* JADX INFO: renamed from: com.facebook.ads.VideoAutoplayBehavior$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/VideoAutoplayBehavior$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/VideoAutoplayBehavior$1;-><clinit>()V");
                safedk_VideoAutoplayBehavior$1_clinit_5146c8b6fcdf988c52eb85fd0a4ca324();
                startTimeStats.stopMeasure("Lcom/facebook/ads/VideoAutoplayBehavior$1;-><clinit>()V");
            }
        }

        static void safedk_VideoAutoplayBehavior$1_clinit_5146c8b6fcdf988c52eb85fd0a4ca324() {
            a = new int[l.values().length];
            try {
                a[l.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[l.b.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[l.c.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/VideoAutoplayBehavior;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/VideoAutoplayBehavior;-><clinit>()V");
        safedk_VideoAutoplayBehavior_clinit_ee66b6a24208758e0fb337dbb4eec06b();
        startTimeStats.stopMeasure("Lcom/facebook/ads/VideoAutoplayBehavior;-><clinit>()V");
    }

    private VideoAutoplayBehavior(String str, int i) {
        super(str, i);
    }

    public static VideoAutoplayBehavior fromInternalAutoplayBehavior(l lVar) {
        if (lVar == null) {
            return DEFAULT;
        }
        switch (AnonymousClass1.a[lVar.ordinal()]) {
            case 1:
                return DEFAULT;
            case 2:
                return ON;
            case 3:
                return OFF;
            default:
                return DEFAULT;
        }
    }

    static void safedk_VideoAutoplayBehavior_clinit_ee66b6a24208758e0fb337dbb4eec06b() {
        DEFAULT = new VideoAutoplayBehavior(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        ON = new VideoAutoplayBehavior("ON", 1);
        OFF = new VideoAutoplayBehavior("OFF", 2);
        a = new VideoAutoplayBehavior[]{DEFAULT, ON, OFF};
    }

    public static VideoAutoplayBehavior valueOf(String str) {
        return (VideoAutoplayBehavior) Enum.valueOf(VideoAutoplayBehavior.class, str);
    }

    public static VideoAutoplayBehavior[] values() {
        return (VideoAutoplayBehavior[]) a.clone();
    }
}
