package com.outfit7.ads.interfaces;

/* JADX INFO: loaded from: classes4.dex */
public abstract class O7VideoCompleteCallback {
    private static O7VideoCompleteCallback mVideoCompleteCallback;

    public abstract void onVideoCompleted(Adapter adapter);

    public static O7VideoCompleteCallback getVideoCompleteCallback() {
        return mVideoCompleteCallback;
    }

    public static void setVideoCompleteCallback(O7VideoCompleteCallback callback) {
        mVideoCompleteCallback = callback;
    }
}
