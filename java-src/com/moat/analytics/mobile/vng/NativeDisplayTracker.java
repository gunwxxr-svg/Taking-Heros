package com.moat.analytics.mobile.vng;

import android.app.Activity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public interface NativeDisplayTracker {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MoatUserInteractionType {
        private static final /* synthetic */ MoatUserInteractionType[] $VALUES = null;
        public static final MoatUserInteractionType CLICK = null;
        public static final MoatUserInteractionType TOUCH = null;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/vng/NativeDisplayTracker$MoatUserInteractionType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/vng/NativeDisplayTracker$MoatUserInteractionType;-><clinit>()V");
            safedk_NativeDisplayTracker$MoatUserInteractionType_clinit_514e6cda113b5eb6050c1501ea88b10d();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/vng/NativeDisplayTracker$MoatUserInteractionType;-><clinit>()V");
        }

        private MoatUserInteractionType(String str, int i) {
            super(str, i);
        }

        static void safedk_NativeDisplayTracker$MoatUserInteractionType_clinit_514e6cda113b5eb6050c1501ea88b10d() {
            TOUCH = new MoatUserInteractionType("TOUCH", 0);
            CLICK = new MoatUserInteractionType("CLICK", 1);
            $VALUES = new MoatUserInteractionType[]{TOUCH, CLICK};
        }

        public static MoatUserInteractionType valueOf(String str) {
            return (MoatUserInteractionType) Enum.valueOf(MoatUserInteractionType.class, str);
        }

        public static MoatUserInteractionType[] values() {
            return (MoatUserInteractionType[]) $VALUES.clone();
        }
    }

    void reportUserInteractionEvent(MoatUserInteractionType moatUserInteractionType);

    @Deprecated
    void setActivity(Activity activity);

    void startTracking();

    void stopTracking();
}
