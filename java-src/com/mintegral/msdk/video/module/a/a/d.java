package com.mintegral.msdk.video.module.a.a;

import com.mintegral.msdk.base.entity.CampaignEx;

/* JADX INFO: compiled from: ContainerViewStatisticsListener.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends k {
    public d(CampaignEx campaignEx, com.mintegral.msdk.videocommon.download.a aVar, com.mintegral.msdk.videocommon.b.c cVar, String str, com.mintegral.msdk.video.module.a.a aVar2) {
        super(campaignEx, aVar, cVar, str, aVar2);
    }

    @Override // com.mintegral.msdk.video.module.a.a.k, com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
    public void a(int i, Object obj) {
        super.a(i, obj);
        if (this.a) {
            switch (i) {
                case 105:
                case 106:
                case 113:
                    com.mintegral.msdk.video.module.b.a.d(com.mintegral.msdk.base.controller.a.d().i(), this.b);
                    if (i != 105) {
                        com.mintegral.msdk.click.a.a(com.mintegral.msdk.base.controller.a.d().i(), this.b, this.e, this.b.getNoticeUrl(), true, false);
                    }
                    break;
                case 109:
                    b(2);
                    a(2);
                    break;
                case 110:
                    b(1);
                    a(1);
                    break;
                case 111:
                    a(1);
                    break;
            }
        }
    }
}
