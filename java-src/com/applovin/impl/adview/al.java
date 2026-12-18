package com.applovin.impl.adview;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class al {
    public static final al a = null;
    public static final al b = null;
    public static final al c = null;
    private static final /* synthetic */ al[] d = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/al;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/al;-><clinit>()V");
        safedk_al_clinit_9966f081abc3143bc1bd3a4fec719439();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/al;-><clinit>()V");
    }

    private al(String str, int i) {
        super(str, i);
    }

    static void safedk_al_clinit_9966f081abc3143bc1bd3a4fec719439() {
        a = new al("WhiteXOnOpaqueBlack", 0);
        b = new al("WhiteXOnTransparentGrey", 1);
        c = new al("Invisible", 2);
        d = new al[]{a, b, c};
    }
}
