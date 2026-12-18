package com.mintegral.msdk.video.module.a.a;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.video.module.MintegralVideoView;
import java.util.Map;

/* JADX INFO: compiled from: VideoViewStatisticsListener.java */
/* JADX INFO: loaded from: classes4.dex */
public class o extends k {
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private Map<Integer, String> l;

    public o(CampaignEx campaignEx, com.mintegral.msdk.videocommon.b.c cVar, com.mintegral.msdk.videocommon.download.a aVar, String str, com.mintegral.msdk.video.module.a.a aVar2) {
        super(campaignEx, aVar, cVar, str, aVar2);
        this.k = false;
        if (this.a) {
            this.l = campaignEx.getAdvImpList();
        }
    }

    @Override // com.mintegral.msdk.video.module.a.a.k, com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
    public void a(int i, Object obj) {
        int i2;
        int i3;
        try {
            switch (i) {
                case 2:
                case 6:
                case 16:
                    if (this.a && !this.i) {
                        this.i = true;
                        c();
                        com.mintegral.msdk.video.module.b.a.e(com.mintegral.msdk.base.controller.a.d().i(), this.b);
                    }
                    break;
                case 7:
                    if (this.a && obj != null && (obj instanceof Integer)) {
                        int iIntValue = ((Integer) obj).intValue();
                        if (iIntValue == 2) {
                            if (!this.h) {
                                this.h = true;
                                com.mintegral.msdk.video.module.b.a.b(com.mintegral.msdk.base.controller.a.d().i(), this.b);
                            }
                        } else if (iIntValue == 1 && !this.g) {
                            this.g = true;
                            com.mintegral.msdk.video.module.b.a.c(com.mintegral.msdk.base.controller.a.d().i(), this.b);
                        }
                    }
                    break;
                case 11:
                    com.mintegral.msdk.videocommon.download.c.getInstance().b(false);
                    c();
                    break;
                case 12:
                    if (obj != null && (obj instanceof String)) {
                        a((String) obj);
                    }
                    c();
                    a();
                    b();
                    f();
                    com.mintegral.msdk.videocommon.download.c.getInstance().b(false);
                    break;
                case 13:
                    a();
                    b();
                    break;
                case 15:
                    e();
                    d();
                    if (obj == null || !(obj instanceof MintegralVideoView.a)) {
                        i2 = 0;
                        i3 = 0;
                    } else {
                        i3 = ((MintegralVideoView.a) obj).a;
                        i2 = ((MintegralVideoView.a) obj).b;
                    }
                    com.mintegral.msdk.video.module.b.a.a(com.mintegral.msdk.base.controller.a.d().i(), this.b, i3, this.b != null ? this.b.getVideoLength() : 0);
                    com.mintegral.msdk.video.module.b.a.a(this.b, this.l, this.e, i3);
                    if (!this.j) {
                        this.j = true;
                        com.mintegral.msdk.video.module.b.a.a(this.b, this.e);
                    }
                    if (!this.k && i3 >= i2 * 0.8f) {
                        this.k = true;
                        i = 17;
                    }
                    break;
            }
            this.f.a(i, obj);
        } catch (Throwable th) {
            com.mintegral.msdk.base.utils.h.c("NotifyListener", th.getMessage(), th);
        }
    }
}
