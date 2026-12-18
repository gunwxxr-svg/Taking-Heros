package com.mintegral.msdk.video.module.a.a;

import android.os.Handler;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.video.module.MintegralContainerView;
import com.mintegral.msdk.video.module.MintegralVideoView;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: VideoViewDefaultListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends o {
    private MintegralVideoView g;
    private MintegralContainerView h;
    private int i;
    private Timer j;
    private Handler k;
    private boolean l;
    private int m;

    public m(MintegralVideoView mintegralVideoView, MintegralContainerView mintegralContainerView, CampaignEx campaignEx, com.mintegral.msdk.videocommon.b.c cVar, com.mintegral.msdk.videocommon.download.a aVar, String str, int i, int i2, com.mintegral.msdk.video.module.a.a aVar2) {
        super(campaignEx, cVar, aVar, str, aVar2);
        this.k = new Handler();
        this.l = false;
        this.g = mintegralVideoView;
        this.h = mintegralContainerView;
        this.m = i;
        this.i = i2;
        if (mintegralVideoView != null) {
            this.l = mintegralVideoView.getVideoSkipTime() == 0;
        }
        if (mintegralVideoView == null || mintegralContainerView == null) {
            this.a = false;
        }
    }

    @Override // com.mintegral.msdk.video.module.a.a.o, com.mintegral.msdk.video.module.a.a.k, com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
    public final void a(int i, Object obj) {
        Integer num;
        if (this.a) {
            switch (i) {
                case 1:
                    if (!this.h.endCardShowing()) {
                        switch (this.h.getVideoInteractiveType()) {
                            case -2:
                                if (this.h.miniCardLoaded()) {
                                    this.h.showVideoClickView(2);
                                }
                                break;
                            case -1:
                                if (this.h.isLast()) {
                                    this.h.showVideoClickView(1);
                                    this.g.soundOperate(0, 1);
                                    try {
                                        g();
                                        this.j = new Timer();
                                        this.j.schedule(new TimerTask() { // from class: com.mintegral.msdk.video.module.a.a.m.1
                                            @Override // java.util.TimerTask, java.lang.Runnable
                                            public final void run() {
                                                try {
                                                    m.this.k.post(new Runnable() { // from class: com.mintegral.msdk.video.module.a.a.m.1.1
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            m.this.h.showVideoClickView(-1);
                                                            m.this.g.soundOperate(0, 2);
                                                        }
                                                    });
                                                } catch (Throwable th) {
                                                    if (MIntegralConstans.DEBUG) {
                                                        th.printStackTrace();
                                                    }
                                                }
                                            }
                                        }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                } else {
                                    this.h.showVideoClickView(-1);
                                    this.g.soundOperate(0, 2);
                                    g();
                                }
                                break;
                        }
                    }
                    break;
                case 2:
                case 6:
                    this.g.videoOperate(3);
                    if (this.m == 2 && !this.h.endCardShowing()) {
                        this.h.showEndcard(this.b.getVideo_end_type());
                    } else {
                        i = 16;
                    }
                    break;
                case 5:
                    if (obj != null && (obj instanceof Integer)) {
                        if (((Integer) obj).intValue() == 1) {
                            num = 2;
                        } else {
                            num = 1;
                        }
                        this.g.soundOperate(num.intValue(), -1);
                    }
                    break;
                case 10:
                    this.g.soundOperate(0, 2);
                    this.g.progressOperate(0, 2);
                    break;
                case 11:
                case 12:
                    this.g.videoOperate(3);
                    if (this.b.getVideo_end_type() != 3) {
                        this.g.setVisibility(8);
                    } else {
                        this.g.setVisibility(0);
                    }
                    this.h.showEndcard(this.b.getVideo_end_type());
                    break;
                case 13:
                    this.g.closeVideoOperate(0, 2);
                    break;
                case 14:
                    if (!this.l) {
                        this.g.closeVideoOperate(0, 1);
                    }
                    break;
                case 15:
                    if (obj != null && (obj instanceof MintegralVideoView.a)) {
                        MintegralVideoView.a aVar = (MintegralVideoView.a) obj;
                        int videoInteractiveType = this.h.getVideoInteractiveType();
                        if (videoInteractiveType >= 0 && aVar.a >= videoInteractiveType) {
                            this.h.showVideoClickView(1);
                            this.g.soundOperate(0, 1);
                        }
                        if (this.i >= 0 && aVar.a >= this.i) {
                            this.g.closeVideoOperate(0, 2);
                            this.l = true;
                        }
                    }
                    break;
            }
        }
        super.a(i, obj);
    }

    private void g() {
        try {
            if (this.j != null) {
                this.j.cancel();
                this.j = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
