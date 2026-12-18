package com.outfit7.ads.interfaces;

/* JADX INFO: loaded from: classes4.dex */
public enum O7AdType {
    BANNER(0),
    INTERSTITIAL(1),
    REWARDED(2),
    FLOATER(3),
    NATIVE_AD(4),
    GAME_AD_INLINE_BANNER(5);

    private final int mFingerprintType;

    O7AdType(int fingerprintType) {
        this.mFingerprintType = fingerprintType;
    }

    public int getFingerprintType() {
        return this.mFingerprintType;
    }
}
