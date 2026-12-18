package com.smaato.soma.video;

/* JADX INFO: loaded from: classes3.dex */
public interface RewardedVideoListener extends VASTAdListener {
    void onFirstQuartileCompleted();

    void onRewardedVideoCompleted();

    void onRewardedVideoStarted();

    void onSecondQuartileCompleted();

    void onThirdQuartileCompleted();
}
