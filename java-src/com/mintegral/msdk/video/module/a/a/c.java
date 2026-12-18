package com.mintegral.msdk.video.module.a.a;

import com.mintegral.msdk.base.entity.CampaignEx;

/* JADX INFO: compiled from: ContainerViewJSListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends d {
    private com.mintegral.msdk.video.js.a.b g;

    public c(com.mintegral.msdk.video.js.a.b bVar, CampaignEx campaignEx, com.mintegral.msdk.videocommon.b.c cVar, com.mintegral.msdk.videocommon.download.a aVar, String str, com.mintegral.msdk.video.module.a.a aVar2) {
        super(campaignEx, aVar, cVar, str, aVar2);
        this.g = bVar;
        if (bVar == null) {
            this.a = false;
        }
    }

    @Override // com.mintegral.msdk.video.module.a.a.d, com.mintegral.msdk.video.module.a.a.k, com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
    public final void a(int i, Object obj) {
        if (this.a) {
            switch (i) {
                case 105:
                    this.g.getJSNotifyProxy().a(3, "");
                    i = -1;
                    break;
                case 107:
                    this.g.getJSContainerModule().showVideoClickView(-1);
                    this.g.getJSVideoModule().setCover(false);
                    this.g.getJSVideoModule().videoOperate(1);
                    break;
                case 112:
                    this.g.getJSVideoModule().setCover(true);
                    this.g.getJSVideoModule().videoOperate(2);
                    break;
            }
        }
        super.a(i, obj);
    }
}
