package com.mintegral.msdk.out;

/* JADX INFO: loaded from: classes3.dex */
public interface OfferWallListener {
    void onOfferWallAdClick();

    void onOfferWallClose();

    void onOfferWallCreditsEarned(String str, int i);

    void onOfferWallLoadFail(String str);

    void onOfferWallLoadSuccess();

    void onOfferWallOpen();

    void onOfferWallShowFail(String str);
}
