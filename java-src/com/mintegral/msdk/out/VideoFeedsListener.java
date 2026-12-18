package com.mintegral.msdk.out;

/* JADX INFO: loaded from: classes2.dex */
public interface VideoFeedsListener {
    void onAdClicked();

    void onAdShowSuccess(int i);

    void onShowFail(String str);

    void onVideoLoadFail(String str);

    void onVideoLoadSuccess();
}
