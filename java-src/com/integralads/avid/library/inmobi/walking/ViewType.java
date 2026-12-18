package com.integralads.avid.library.inmobi.walking;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewType {
    private static final /* synthetic */ ViewType[] $VALUES = null;
    public static final ViewType OBSTRUCTION_VIEW = null;
    public static final ViewType ROOT_VIEW = null;
    public static final ViewType UNDERLYING_VIEW = null;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/walking/ViewType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/walking/ViewType;-><clinit>()V");
        safedk_ViewType_clinit_abdfae8ceaf37d609fb8e7cb175bf37d();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/walking/ViewType;-><clinit>()V");
    }

    private ViewType(String str, int i) {
        super(str, i);
    }

    public static ViewType valueOf(String str) {
        return (ViewType) Enum.valueOf(ViewType.class, str);
    }

    public static ViewType[] values() {
        return (ViewType[]) $VALUES.clone();
    }

    static void safedk_ViewType_clinit_abdfae8ceaf37d609fb8e7cb175bf37d() {
        ROOT_VIEW = new ViewType("ROOT_VIEW", 0);
        OBSTRUCTION_VIEW = new ViewType("OBSTRUCTION_VIEW", 1);
        UNDERLYING_VIEW = new ViewType("UNDERLYING_VIEW", 2);
        $VALUES = new ViewType[]{ROOT_VIEW, OBSTRUCTION_VIEW, UNDERLYING_VIEW};
    }
}
