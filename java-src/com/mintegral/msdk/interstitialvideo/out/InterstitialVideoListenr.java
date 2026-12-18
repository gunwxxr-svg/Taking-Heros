package com.mintegral.msdk.interstitialvideo.out;

/* JADX INFO: loaded from: classes4.dex */
public interface InterstitialVideoListenr {
    void onAdClose(boolean z);

    void onAdShow();

    void onShowFail(String str);

    void onVideoAdClicked(String str);

    void onVideoLoadFail(String str);

    void onVideoLoadSuccess(String str);
}
