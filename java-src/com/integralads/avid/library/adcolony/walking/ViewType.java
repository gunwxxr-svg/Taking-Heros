package com.integralads.avid.library.adcolony.walking;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewType {
    public static final ViewType OBSTRUCTION_VIEW = null;
    public static final ViewType ROOT_VIEW = null;
    public static final ViewType UNDERLYING_VIEW = null;
    private static final /* synthetic */ ViewType[] a = null;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/walking/ViewType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/walking/ViewType;-><clinit>()V");
        safedk_ViewType_clinit_ea9e2d29060801e0fd748e16d47c8bf0();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/walking/ViewType;-><clinit>()V");
    }

    private ViewType(String str, int i) {
        super(str, i);
    }

    public static ViewType valueOf(String name) {
        return (ViewType) Enum.valueOf(ViewType.class, name);
    }

    public static ViewType[] values() {
        return (ViewType[]) a.clone();
    }

    static void safedk_ViewType_clinit_ea9e2d29060801e0fd748e16d47c8bf0() {
        ROOT_VIEW = new ViewType("ROOT_VIEW", 0);
        OBSTRUCTION_VIEW = new ViewType("OBSTRUCTION_VIEW", 1);
        UNDERLYING_VIEW = new ViewType("UNDERLYING_VIEW", 2);
        a = new ViewType[]{ROOT_VIEW, OBSTRUCTION_VIEW, UNDERLYING_VIEW};
    }
}
