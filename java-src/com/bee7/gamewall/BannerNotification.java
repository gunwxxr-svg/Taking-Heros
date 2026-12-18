package com.bee7.gamewall;

import com.bee7.sdk.common.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class BannerNotification implements NonObfuscatable {
    public static int NUMBER_OF_BANNER_NOTIFICATIONS_LAYOUTS;
    public static int NUMBER_OF_REWARD_BANNER_NOTIFICATIONS_LAYOUTS;
    protected BannerNotificationType bannerNotificationType;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/BannerNotification;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/BannerNotification;-><clinit>()V");
            safedk_BannerNotification_clinit_69f0c4076b6b8ebf43106a2f8cd46081();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/BannerNotification;-><clinit>()V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class BannerNotificationType implements NonObfuscatable {
        private static final /* synthetic */ BannerNotificationType[] $VALUES = null;
        public static final BannerNotificationType LOW_CURRENCY = null;
        public static final BannerNotificationType REMINDER = null;
        public static final BannerNotificationType REWARD = null;
        private final String type;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/BannerNotification$BannerNotificationType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/BannerNotification$BannerNotificationType;-><clinit>()V");
            safedk_BannerNotification$BannerNotificationType_clinit_3233109d66d9375759a9741212c8fa70();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/BannerNotification$BannerNotificationType;-><clinit>()V");
        }

        public static BannerNotificationType valueOf(String name) {
            return (BannerNotificationType) Enum.valueOf(BannerNotificationType.class, name);
        }

        public static BannerNotificationType[] values() {
            return (BannerNotificationType[]) $VALUES.clone();
        }

        static void safedk_BannerNotification$BannerNotificationType_clinit_3233109d66d9375759a9741212c8fa70() {
            REWARD = new BannerNotificationType("REWARD", 0, "REWARD");
            REMINDER = new BannerNotificationType("REMINDER", 1, "REMINDER");
            LOW_CURRENCY = new BannerNotificationType("LOW_CURRENCY", 2, "LOW_CURRENCY");
            $VALUES = new BannerNotificationType[]{REWARD, REMINDER, LOW_CURRENCY};
        }

        private BannerNotificationType(String str, int i, String s) {
            super(str, i);
            this.type = s;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.type;
        }
    }

    static void safedk_BannerNotification_clinit_69f0c4076b6b8ebf43106a2f8cd46081() {
        NUMBER_OF_REWARD_BANNER_NOTIFICATIONS_LAYOUTS = 1;
        NUMBER_OF_BANNER_NOTIFICATIONS_LAYOUTS = 3;
    }

    public BannerNotification(BannerNotificationType bannerNotificationType) {
        this.bannerNotificationType = bannerNotificationType;
    }

    public BannerNotificationType getBannerNotificationType() {
        return this.bannerNotificationType;
    }
}
