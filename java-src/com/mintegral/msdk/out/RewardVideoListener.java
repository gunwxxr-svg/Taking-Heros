package com.mintegral.msdk.out;

/* JADX INFO: loaded from: classes.dex */
public interface RewardVideoListener {
    void onAdClose(boolean z, String str, float f);

    void onAdShow();

    void onShowFail(String str);

    void onVideoAdClicked(String str);

    void onVideoLoadFail(String str);

    void onVideoLoadSuccess(String str);
}
