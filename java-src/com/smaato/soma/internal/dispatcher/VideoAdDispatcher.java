package com.smaato.soma.internal.dispatcher;

import com.smaato.soma.video.RewardedVideoListener;
import com.smaato.soma.video.VASTAdListener;

/* JADX INFO: loaded from: classes2.dex */
public class VideoAdDispatcher extends InterstitialAdDispatcher {
    public void setListener(RewardedVideoListener listener) {
        this.listener = listener;
    }

    public VASTAdListener getVASTAdListener() {
        if (this.listener instanceof VASTAdListener) {
            return (VASTAdListener) this.listener;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RewardedVideoListener getRewardedVideoListener() {
        if (this.listener instanceof RewardedVideoListener) {
            return (RewardedVideoListener) this.listener;
        }
        return null;
    }

    public void dispatchOnRewardedVideoStarted() {
        this.onMainThread.post(new Runnable() { // from class: com.smaato.soma.internal.dispatcher.VideoAdDispatcher.1
            @Override // java.lang.Runnable
            public void run() {
                if (VideoAdDispatcher.this.getRewardedVideoListener() != null) {
                    VideoAdDispatcher.this.getRewardedVideoListener().onRewardedVideoStarted();
                }
            }
        });
    }

    public void dispatchOnFirstQuartileCompleted() {
        this.onMainThread.post(new Runnable() { // from class: com.smaato.soma.internal.dispatcher.VideoAdDispatcher.2
            @Override // java.lang.Runnable
            public void run() {
                if (VideoAdDispatcher.this.getRewardedVideoListener() != null) {
                    VideoAdDispatcher.this.getRewardedVideoListener().onFirstQuartileCompleted();
                }
            }
        });
    }

    public void dispatchOnSecondQuartileCompleted() {
        this.onMainThread.post(new Runnable() { // from class: com.smaato.soma.internal.dispatcher.VideoAdDispatcher.3
            @Override // java.lang.Runnable
            public void run() {
                if (VideoAdDispatcher.this.getRewardedVideoListener() != null) {
                    VideoAdDispatcher.this.getRewardedVideoListener().onSecondQuartileCompleted();
                }
            }
        });
    }

    public void dispatchOnThirdQuartileCompleted() {
        this.onMainThread.post(new Runnable() { // from class: com.smaato.soma.internal.dispatcher.VideoAdDispatcher.4
            @Override // java.lang.Runnable
            public void run() {
                if (VideoAdDispatcher.this.getRewardedVideoListener() != null) {
                    VideoAdDispatcher.this.getRewardedVideoListener().onThirdQuartileCompleted();
                }
            }
        });
    }

    public void dispatchOnRewardedVideoCompleted() {
        this.onMainThread.post(new Runnable() { // from class: com.smaato.soma.internal.dispatcher.VideoAdDispatcher.5
            @Override // java.lang.Runnable
            public void run() {
                if (VideoAdDispatcher.this.getRewardedVideoListener() != null) {
                    VideoAdDispatcher.this.getRewardedVideoListener().onRewardedVideoCompleted();
                }
            }
        });
    }
}
