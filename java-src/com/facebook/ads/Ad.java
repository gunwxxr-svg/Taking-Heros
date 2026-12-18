package com.facebook.ads;

/* JADX INFO: loaded from: classes4.dex */
public interface Ad {
    void destroy();

    String getPlacementId();

    boolean isAdInvalidated();

    void loadAd();

    void loadAdFromBid(String str);
}
