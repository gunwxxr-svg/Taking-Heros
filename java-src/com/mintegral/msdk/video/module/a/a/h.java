package com.mintegral.msdk.video.module.a.a;

import com.mintegral.msdk.base.entity.CampaignEx;

/* JADX INFO: compiled from: PlayableStatisticsOnNotifyListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k {
    public h(CampaignEx campaignEx, com.mintegral.msdk.videocommon.download.a aVar, com.mintegral.msdk.videocommon.b.c cVar, String str, com.mintegral.msdk.video.module.a.a aVar2) {
        super(campaignEx, aVar, cVar, str, aVar2);
    }

    @Override // com.mintegral.msdk.video.module.a.a.k, com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
    public final void a(int i, Object obj) {
        switch (i) {
            case 100:
                e();
                d();
                a(2);
                break;
            case 109:
                b(2);
                break;
        }
        super.a(i, obj);
    }
}
