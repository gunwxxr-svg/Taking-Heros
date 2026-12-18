package com.applovin.impl.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
final class o {
    public static final o a = null;
    public static final o b = null;
    public static final o c = null;
    private static final /* synthetic */ o[] e = null;
    private final String d;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/o;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/o;-><clinit>()V");
        safedk_o_clinit_48f363c04446236a9967c4b9b9a00b44();
        startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/o;-><clinit>()V");
    }

    private o(String str, int i, String str2) {
        super(str, i);
        this.d = str2;
    }

    static void safedk_o_clinit_48f363c04446236a9967c4b9b9a00b44() {
        a = new o("UNSPECIFIED", 0, "UNSPECIFIED");
        b = new o("REGULAR", 1, "REGULAR");
        c = new o("AD_RESPONSE_JSON", 2, "AD_RESPONSE_JSON");
        e = new o[]{a, b, c};
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.d;
    }
}
