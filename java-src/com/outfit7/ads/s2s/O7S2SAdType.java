package com.outfit7.ads.s2s;

/* JADX INFO: loaded from: classes4.dex */
public enum O7S2SAdType {
    BANNER(0),
    INTERSTITIAL(1),
    VIDEO_INTERSTITIAL(2),
    VIDEO_REWARDED(3),
    VPAID_INTERSTITIAL(4),
    VPAID_REWARDED(5),
    INTERSTITIAL_REWARDED(6);

    private final int adType;

    O7S2SAdType(int adType) {
        this.adType = adType;
    }

    public int getS2SAdType() {
        return this.adType;
    }
}
