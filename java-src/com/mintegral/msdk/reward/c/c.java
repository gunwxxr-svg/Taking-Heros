package com.mintegral.msdk.reward.c;

import com.mintegral.msdk.base.utils.h;

/* JADX INFO: compiled from: DefaultShowRewardListener.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements com.mintegral.msdk.reward.a.d {
    @Override // com.mintegral.msdk.reward.a.d
    public void a() {
        h.a("ShowRewardListener", "onAdShow");
    }

    @Override // com.mintegral.msdk.reward.a.d
    public void a(boolean z, com.mintegral.msdk.videocommon.b.c cVar) {
        h.a("ShowRewardListener", "onAdClose:isCompleteView:" + z + ",reward:" + cVar);
    }

    @Override // com.mintegral.msdk.reward.a.d
    public void a(String str) {
        h.a("ShowRewardListener", "onShowFail:" + str);
    }

    @Override // com.mintegral.msdk.reward.a.d
    public void b(String str) {
        h.a("ShowRewardListener", "onVideoAdClicked:" + str);
    }
}
