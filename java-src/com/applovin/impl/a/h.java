package com.applovin.impl.a;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static final h a = null;
    public static final h b = null;
    public static final h c = null;
    public static final h d = null;
    public static final h e = null;
    public static final h f = null;
    public static final h g = null;
    public static final h h = null;
    public static final h i = null;
    public static final h j = null;
    public static final h k = null;
    public static final h l = null;
    public static final h m = null;
    private static final /* synthetic */ h[] o = null;
    private final int n;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/a/h;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/a/h;-><clinit>()V");
        safedk_h_clinit_963a3a00192eb6b83b0afd4887b059b6();
        startTimeStats.stopMeasure("Lcom/applovin/impl/a/h;-><clinit>()V");
    }

    private h(String str, int i2, int i3) {
        super(str, i2);
        this.n = i3;
    }

    static void safedk_h_clinit_963a3a00192eb6b83b0afd4887b059b6() {
        a = new h("UNSPECIFIED", 0, -1);
        b = new h("XML_PARSING", 1, 100);
        c = new h("GENERAL_WRAPPER_ERROR", 2, com.safedk.android.internal.c.a);
        d = new h("TIMED_OUT", 3, 301);
        e = new h("WRAPPER_LIMIT_REACHED", 4, IronSourceConstants.OFFERWALL_AVAILABLE);
        f = new h("NO_WRAPPER_RESPONSE", 5, 303);
        g = new h("GENERAL_LINEAR_ERROR", 6, 400);
        h = new h("NO_MEDIA_FILE_PROVIDED", 7, 401);
        i = new h("MEDIA_FILE_TIMEOUT", 8, IronSourceConstants.LOAD_BANNER_CODE);
        j = new h("MEDIA_FILE_ERROR", 9, IronSourceConstants.BANNER_AD_OPENED);
        k = new h("GENERAL_COMPANION_AD_ERROR", 10, 600);
        l = new h("UNABLE_TO_FETCH_COMPANION_AD_RESOURCE", 11, 603);
        m = new h("CAN_NOT_FIND_COMPANION_AD_RESOURCE", 12, IronSourceError.BANNER_NO_ADS_TO_SHOW2);
        o = new h[]{a, b, c, d, e, f, g, h, i, j, k, l, m};
    }

    public int a() {
        return this.n;
    }
}
