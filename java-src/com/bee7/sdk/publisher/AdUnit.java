package com.bee7.sdk.publisher;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public interface AdUnit {
    boolean hasVisibleActivity();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class ActivityState {
        private static final /* synthetic */ ActivityState[] $VALUES = null;
        public static final ActivityState DESTROYED = null;
        public static final ActivityState PAUSED = null;
        public static final ActivityState RESUMED = null;
        public static final ActivityState STARTING = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AdUnit$ActivityState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/AdUnit$ActivityState;-><clinit>()V");
            safedk_AdUnit$ActivityState_clinit_4fc8329bb4c24db53896876396a85cbb();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/AdUnit$ActivityState;-><clinit>()V");
        }

        private ActivityState(String str, int i) {
            super(str, i);
        }

        public static ActivityState valueOf(String name) {
            return (ActivityState) Enum.valueOf(ActivityState.class, name);
        }

        public static ActivityState[] values() {
            return (ActivityState[]) $VALUES.clone();
        }

        static void safedk_AdUnit$ActivityState_clinit_4fc8329bb4c24db53896876396a85cbb() {
            STARTING = new ActivityState("STARTING", 0);
            RESUMED = new ActivityState("RESUMED", 1);
            PAUSED = new ActivityState("PAUSED", 2);
            DESTROYED = new ActivityState("DESTROYED", 3);
            $VALUES = new ActivityState[]{STARTING, RESUMED, PAUSED, DESTROYED};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class AdUnitType {
        private static final /* synthetic */ AdUnitType[] $VALUES = null;
        public static final AdUnitType GW = null;
        public static final AdUnitType VIDEO = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AdUnit$AdUnitType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/AdUnit$AdUnitType;-><clinit>()V");
            safedk_AdUnit$AdUnitType_clinit_9b0a1024b8e7332c1d68fe6a89975976();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/AdUnit$AdUnitType;-><clinit>()V");
        }

        private AdUnitType(String str, int i) {
            super(str, i);
        }

        public static AdUnitType valueOf(String name) {
            return (AdUnitType) Enum.valueOf(AdUnitType.class, name);
        }

        public static AdUnitType[] values() {
            return (AdUnitType[]) $VALUES.clone();
        }

        static void safedk_AdUnit$AdUnitType_clinit_9b0a1024b8e7332c1d68fe6a89975976() {
            GW = new AdUnitType("GW", 0);
            VIDEO = new AdUnitType("VIDEO", 1);
            $VALUES = new AdUnitType[]{GW, VIDEO};
        }
    }
}
