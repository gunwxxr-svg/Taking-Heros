package com.applovin.impl.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static final m a = null;
    public static final m b = null;
    public static final m c = null;
    public static final m d = null;
    public static final m e = null;
    public static final m f = null;
    public static final m g = null;
    private static final /* synthetic */ m[] h = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/m;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/m;-><clinit>()V");
        safedk_m_clinit_5ee36201a06642306474cbe1fa879a74();
        startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/m;-><clinit>()V");
    }

    private m(String str, int i) {
        super(str, i);
    }

    static void safedk_m_clinit_5ee36201a06642306474cbe1fa879a74() {
        a = new m("UNKNOWN", 0);
        b = new m("APPLOVIN_PRIMARY_ZONE", 1);
        c = new m("APPLOVIN_CUSTOM_ZONE", 2);
        d = new m("APPLOVIN_MULTIZONE", 3);
        e = new m("MEDIATED_SDK", 4);
        f = new m("REGULAR_AD_TOKEN", 5);
        g = new m("DECODED_AD_TOKEN_JSON", 6);
        h = new m[]{a, b, c, d, e, f, g};
    }
}
