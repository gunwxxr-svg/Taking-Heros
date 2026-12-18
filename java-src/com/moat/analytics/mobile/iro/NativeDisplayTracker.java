package com.moat.analytics.mobile.iro;

import android.app.Activity;
import android.support.annotation.UiThread;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@UiThread
public interface NativeDisplayTracker {
    void removeListener();

    void reportUserInteractionEvent(MoatUserInteractionType moatUserInteractionType);

    @Deprecated
    void setActivity(Activity activity);

    void setListener(TrackerListener trackerListener);

    void startTracking();

    void stopTracking();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MoatUserInteractionType {
        public static final MoatUserInteractionType CLICK = null;
        public static final MoatUserInteractionType TOUCH = null;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static final /* synthetic */ MoatUserInteractionType[] f238 = null;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/NativeDisplayTracker$MoatUserInteractionType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/NativeDisplayTracker$MoatUserInteractionType;-><clinit>()V");
            safedk_NativeDisplayTracker$MoatUserInteractionType_clinit_2735ea70a7dd527a09ce456abc325cde();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/NativeDisplayTracker$MoatUserInteractionType;-><clinit>()V");
        }

        private MoatUserInteractionType(String str, int i) {
            super(str, i);
        }

        public static MoatUserInteractionType valueOf(String str) {
            return (MoatUserInteractionType) Enum.valueOf(MoatUserInteractionType.class, str);
        }

        public static MoatUserInteractionType[] values() {
            return (MoatUserInteractionType[]) f238.clone();
        }

        static void safedk_NativeDisplayTracker$MoatUserInteractionType_clinit_2735ea70a7dd527a09ce456abc325cde() {
            TOUCH = new MoatUserInteractionType("TOUCH", 0);
            CLICK = new MoatUserInteractionType("CLICK", 1);
            f238 = new MoatUserInteractionType[]{TOUCH, CLICK};
        }
    }
}
