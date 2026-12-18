package com.mintegral.msdk.reward.c;

import com.mintegral.msdk.out.RewardVideoListener;
import com.mintegral.msdk.videocommon.listener.InterVideoOutListener;

/* JADX INFO: compiled from: DecoratorRewardVideoListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InterVideoOutListener {
    private RewardVideoListener a;

    public a(RewardVideoListener rewardVideoListener) {
        this.a = rewardVideoListener;
    }

    @Override // com.mintegral.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdShow() {
        if (this.a != null) {
            this.a.onAdShow();
        }
    }

    @Override // com.mintegral.msdk.videocommon.listener.InterVideoOutListener
    public final void onAdClose(boolean z, String str, float f) {
        if (this.a != null) {
            this.a.onAdClose(z, str, f);
        }
    }

    @Override // com.mintegral.msdk.videocommon.listener.InterVideoOutListener
    public final void onShowFail(String str) {
        if (this.a != null) {
            this.a.onShowFail(str);
        }
    }

    @Override // com.mintegral.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoAdClicked(String str) {
        if (this.a != null) {
            this.a.onVideoAdClicked(str);
        }
    }

    @Override // com.mintegral.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoLoadFail(String str) {
        if (this.a != null) {
            this.a.onVideoLoadFail(str);
        }
    }

    @Override // com.mintegral.msdk.videocommon.listener.InterVideoOutListener
    public final void onVideoLoadSuccess(String str) {
        if (this.a != null) {
            this.a.onVideoLoadSuccess(str);
        }
    }
}
