package com.applovin.impl.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class s {
    public static final s a = null;
    public static final s b = null;
    private static final /* synthetic */ s[] c = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/a/s;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/a/s;-><clinit>()V");
        safedk_s_clinit_92018571bdae6e35c66a30021a63291e();
        startTimeStats.stopMeasure("Lcom/applovin/impl/a/s;-><clinit>()V");
    }

    private s(String str, int i) {
        super(str, i);
    }

    static void safedk_s_clinit_92018571bdae6e35c66a30021a63291e() {
        a = new s("Progressive", 0);
        b = new s("Streaming", 1);
        c = new s[]{a, b};
    }
}
