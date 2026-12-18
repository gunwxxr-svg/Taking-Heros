package com.mintegral.msdk.videocommon.listener;

/* JADX INFO: loaded from: classes2.dex */
public interface InterVideoOutListener {
    void onAdClose(boolean z, String str, float f);

    void onAdShow();

    void onShowFail(String str);

    void onVideoAdClicked(String str);

    void onVideoLoadFail(String str);

    void onVideoLoadSuccess(String str);
}
