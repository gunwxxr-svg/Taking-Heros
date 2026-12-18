package com.applovin.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdType {
    public static final AppLovinAdType INCENTIVIZED = null;
    public static final AppLovinAdType NATIVE = null;
    public static final AppLovinAdType REGULAR = null;
    private final String a;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/sdk/AppLovinAdType;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.g, "Lcom/applovin/sdk/AppLovinAdType;-><clinit>()V");
            safedk_AppLovinAdType_clinit_447a361d49c8e26c4c5aa1ea01f9f751();
            startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdType;-><clinit>()V");
        }
    }

    public AppLovinAdType(String str) {
        this.a = str;
    }

    public static Set<AppLovinAdType> allTypes() {
        HashSet hashSet = new HashSet(2);
        hashSet.add(REGULAR);
        hashSet.add(INCENTIVIZED);
        return hashSet;
    }

    public static AppLovinAdType fromString(String str) {
        return str.toUpperCase(Locale.ENGLISH).equals(INCENTIVIZED.getLabel()) ? INCENTIVIZED : REGULAR;
    }

    static void safedk_AppLovinAdType_clinit_447a361d49c8e26c4c5aa1ea01f9f751() {
        REGULAR = new AppLovinAdType("REGULAR");
        INCENTIVIZED = new AppLovinAdType("VIDEOA");
        NATIVE = new AppLovinAdType("NATIVE");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AppLovinAdType appLovinAdType = (AppLovinAdType) obj;
        if (this.a != null) {
            if (this.a.equals(appLovinAdType.a)) {
                return true;
            }
        } else if (appLovinAdType.a == null) {
            return true;
        }
        return false;
    }

    public String getLabel() {
        return this.a.toUpperCase(Locale.ENGLISH);
    }

    public int hashCode() {
        if (this.a != null) {
            return this.a.hashCode();
        }
        return 0;
    }

    public String toString() {
        return getLabel();
    }
}
