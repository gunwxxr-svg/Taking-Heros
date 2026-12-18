package com.mintegral.msdk.video.module.a.a;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.video.module.MintegralVideoView;

/* JADX INFO: compiled from: VideoViewJSListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends o {
    private com.mintegral.msdk.video.js.a.b g;
    private int h;
    private boolean i;

    public n(com.mintegral.msdk.video.js.a.b bVar, CampaignEx campaignEx, com.mintegral.msdk.videocommon.b.c cVar, com.mintegral.msdk.videocommon.download.a aVar, String str, int i, int i2, com.mintegral.msdk.video.module.a.a aVar2) {
        super(campaignEx, cVar, aVar, str, aVar2);
        this.i = false;
        this.g = bVar;
        this.h = i;
        this.i = i2 == 0;
        if (bVar == null) {
            this.a = false;
        }
    }

    @Override // com.mintegral.msdk.video.module.a.a.o, com.mintegral.msdk.video.module.a.a.k, com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
    public final void a(int i, Object obj) {
        Integer num;
        if (this.a) {
            switch (i) {
                case 1:
                    if (!this.g.getJSContainerModule().endCardShowing()) {
                        this.g.getJSNotifyProxy().a(1, "");
                    }
                    break;
                case 2:
                case 6:
                    if (i == 2) {
                        this.g.getJSNotifyProxy().a(2, "");
                    }
                    this.g.getJSVideoModule().videoOperate(3);
                    if (this.b.getVideo_end_type() != 3) {
                        this.g.getJSVideoModule().setVisible(8);
                    } else {
                        this.g.getJSVideoModule().setVisible(0);
                    }
                    if (this.h == 2 && !this.g.getJSContainerModule().endCardShowing()) {
                        this.g.getJSContainerModule().showEndcard(this.b.getVideo_end_type());
                    } else {
                        i = 16;
                    }
                    this.g.getJSNotifyProxy().a(1);
                    break;
                case 5:
                    if (obj != null && (obj instanceof Integer)) {
                        if (((Integer) obj).intValue() == 1) {
                            num = 2;
                        } else {
                            num = 1;
                        }
                        this.g.getJSVideoModule().soundOperate(num.intValue(), -1);
                        this.g.getJSNotifyProxy().a(5, String.valueOf(num));
                    }
                    break;
                case 10:
                    this.g.getJSNotifyProxy().a(0);
                    break;
                case 11:
                case 12:
                    this.g.getJSVideoModule().videoOperate(3);
                    if (this.b.getVideo_end_type() != 3) {
                        this.g.getJSVideoModule().setVisible(8);
                    } else {
                        this.g.getJSVideoModule().setVisible(0);
                    }
                    this.g.getJSNotifyProxy().a(i == 12 ? 2 : 1);
                    this.g.getJSContainerModule().showEndcard(this.b.getVideo_end_type());
                    break;
                case 13:
                    if (!this.g.getJSVideoModule().isH5Canvas()) {
                        this.g.getJSVideoModule().closeVideoOperate(0, 2);
                    }
                    this.g.getJSNotifyProxy().a(-1);
                    break;
                case 14:
                    if (!this.i) {
                        this.g.getJSVideoModule().closeVideoOperate(0, 1);
                    }
                    break;
                case 15:
                    if (obj != null && (obj instanceof MintegralVideoView.a)) {
                        MintegralVideoView.a aVar = (MintegralVideoView.a) obj;
                        if (this.h >= 0 && aVar.a >= this.h) {
                            this.i = true;
                        }
                        this.g.getJSNotifyProxy().a(aVar);
                    }
                    break;
            }
        }
        super.a(i, obj);
    }
}
