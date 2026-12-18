package com.applovin.impl.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class fi {
    public static final fi a = null;
    public static final fi b = null;
    public static final fi c = null;
    private static final /* synthetic */ fi[] d = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/fi;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/fi;-><clinit>()V");
        safedk_fi_clinit_3659427921e2ef3b24231805694857b7();
        startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/fi;-><clinit>()V");
    }

    private fi(String str, int i) {
        super(str, i);
    }

    static void safedk_fi_clinit_3659427921e2ef3b24231805694857b7() {
        a = new fi("MAIN", 0);
        b = new fi("BACKGROUND", 1);
        c = new fi("POSTBACKS", 2);
        d = new fi[]{a, b, c};
    }
}
