package com.bee7.gamewall.enums;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class BannerNotificationPosition {
    private static final /* synthetic */ BannerNotificationPosition[] $VALUES = null;
    public static final BannerNotificationPosition BOTTOM_UP = null;
    public static final BannerNotificationPosition TOP_DOWN = null;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/enums/BannerNotificationPosition;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/enums/BannerNotificationPosition;-><clinit>()V");
        safedk_BannerNotificationPosition_clinit_5673bdc808d54d96dae819dc433a9a9f();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/enums/BannerNotificationPosition;-><clinit>()V");
    }

    private BannerNotificationPosition(String str, int i) {
        super(str, i);
    }

    public static BannerNotificationPosition valueOf(String name) {
        return (BannerNotificationPosition) Enum.valueOf(BannerNotificationPosition.class, name);
    }

    public static BannerNotificationPosition[] values() {
        return (BannerNotificationPosition[]) $VALUES.clone();
    }

    static void safedk_BannerNotificationPosition_clinit_5673bdc808d54d96dae819dc433a9a9f() {
        BOTTOM_UP = new BannerNotificationPosition("BOTTOM_UP", 0);
        TOP_DOWN = new BannerNotificationPosition("TOP_DOWN", 1);
        $VALUES = new BannerNotificationPosition[]{BOTTOM_UP, TOP_DOWN};
    }
}
