package com.applovin.sdk;

import com.applovin.impl.sdk.ad;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.my.target.ah;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.c;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class AppLovinAdSize {
    public static final AppLovinAdSize BANNER = null;
    public static final AppLovinAdSize INTERSTITIAL = null;
    public static final AppLovinAdSize LEADER = null;
    public static final AppLovinAdSize MREC = null;
    public static final AppLovinAdSize NATIVE = null;
    public static final int SPAN = -1;
    private final int a;
    private final int b;
    private final String c;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/sdk/AppLovinAdSize;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.g, "Lcom/applovin/sdk/AppLovinAdSize;-><clinit>()V");
            safedk_AppLovinAdSize_clinit_870d02048ec6293577fa9408abca85a8();
            startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdSize;-><clinit>()V");
        }
    }

    protected AppLovinAdSize(int i, int i2, String str) {
        if (i < 0 && i != -1) {
            throw new IllegalArgumentException("Ad width must be a positive number. Number provided: " + i);
        }
        if (i > 9999) {
            throw new IllegalArgumentException("Ad width must be less then 9999. Number provided: " + i);
        }
        if (i2 < 0 && i2 != -1) {
            throw new IllegalArgumentException("Ad height must be a positive number. Number provided: " + i2);
        }
        if (i2 > 9999) {
            throw new IllegalArgumentException("Ad height must be less then 9999. Number provided: " + i2);
        }
        if (str == null) {
            throw new IllegalArgumentException("No label specified");
        }
        if (str.length() > 9) {
            throw new IllegalArgumentException("Provided label is too long. Label provided: " + str);
        }
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public AppLovinAdSize(String str) {
        this(0, 0, str);
    }

    private static int a(String str) {
        if (TtmlNode.TAG_SPAN.equalsIgnoreCase(str)) {
            return -1;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static Set<AppLovinAdSize> allSizes() {
        HashSet hashSet = new HashSet(4);
        hashSet.add(BANNER);
        hashSet.add(MREC);
        hashSet.add(INTERSTITIAL);
        hashSet.add(LEADER);
        hashSet.add(NATIVE);
        return hashSet;
    }

    public static AppLovinAdSize fromString(String str) {
        if (str == null || str.length() < 1) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        if (lowerCase.equals(ah.a.cH)) {
            return BANNER;
        }
        if (lowerCase.equals("interstitial") || lowerCase.equals("inter")) {
            return INTERSTITIAL;
        }
        if (lowerCase.equals("mrec")) {
            return MREC;
        }
        if (lowerCase.equals("leader")) {
            return LEADER;
        }
        List<String> listA = ad.a(str, "x");
        return listA.size() == 2 ? new AppLovinAdSize(a(listA.get(0)), a(listA.get(1)), str) : new AppLovinAdSize(0, 0, str);
    }

    static void safedk_AppLovinAdSize_clinit_870d02048ec6293577fa9408abca85a8() {
        BANNER = new AppLovinAdSize(-1, 50, "BANNER");
        LEADER = new AppLovinAdSize(-1, 75, "LEADER");
        INTERSTITIAL = new AppLovinAdSize(-1, -1, "INTER");
        MREC = new AppLovinAdSize(c.a, 250, "MREC");
        NATIVE = new AppLovinAdSize("NATIVE");
    }

    public int getHeight() {
        return this.b;
    }

    public String getLabel() {
        return this.c.toUpperCase(Locale.ENGLISH);
    }

    public int getWidth() {
        return this.a;
    }

    public String toString() {
        return getLabel();
    }
}
