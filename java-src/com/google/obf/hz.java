package com.google.obf;

import android.util.Log;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.mopub.mobileads.resource.DrawableConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.URI;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hz {
    public static hz a;
    public boolean b = false;
    public int[] c = {DrawableConstants.TRANSPARENT_GRAY, DrawableConstants.TRANSPARENT_GRAY};
    public int d = -1728053248;
    public int e = 1;
    public int f = 1728053247;
    public int g = 1;
    public String h = "Advertisement";
    public int i = -3355444;
    public String j = "Arial";
    public int k = 12;
    public int l = 4;
    public boolean m = true;
    public String n = "···";
    public String o;
    public int p;
    public float q;
    public int r;
    public int s;
    public int t;

    public hz() {
        String strValueOf = String.valueOf(this.n);
        this.o = strValueOf.length() != 0 ? "Learn More ".concat(strValueOf) : new String("Learn More ");
        this.p = -3355444;
        this.q = 16.0f;
        this.r = 15;
        this.s = 25;
        this.t = 8;
    }

    public static boolean safedk_Ad_isSkippable_34f777cbde4321fbfdc32f49fdead3c0(Ad p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/Ad;->isSkippable()Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/Ad;->isSkippable()Z");
        boolean zIsSkippable = p0.isSkippable();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/Ad;->isSkippable()Z");
        return zIsSkippable;
    }

    public static String safedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d(com.google.ads.interactivemedia.v3.impl.data.b p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/b;->getClickThruUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/b;->getClickThruUrl()Ljava/lang/String;");
        String clickThruUrl = p0.getClickThruUrl();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/b;->getClickThruUrl()Ljava/lang/String;");
        return clickThruUrl;
    }

    public static hz a(Ad ad) {
        if (a != null) {
            return a;
        }
        hz hzVar = new hz();
        hzVar.b = safedk_Ad_isSkippable_34f777cbde4321fbfdc32f49fdead3c0(ad);
        a(hzVar, ad);
        return hzVar;
    }

    static void a(hz hzVar, Ad ad) {
        String strSafedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d = safedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d((com.google.ads.interactivemedia.v3.impl.data.b) ad);
        try {
            if (id.a(strSafedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d)) {
                throw new Exception();
            }
            new URI(strSafedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d);
        } catch (Exception e) {
            String strValueOf = String.valueOf(strSafedk_b_getClickThruUrl_6890a8fc5c03b3740b6921d53188be2d);
            Log.w("IMASDK", strValueOf.length() != 0 ? "Malformed clickthrough URL: ".concat(strValueOf) : new String("Malformed clickthrough URL: "));
            hzVar.m = false;
        }
    }
}
