package com.mintegral.msdk.interstitialvideo.out;

import android.app.Activity;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.reward.b.a;

/* JADX INFO: loaded from: classes4.dex */
public class MTGInterstitialVideoHandler {
    private a a;

    public MTGInterstitialVideoHandler(Activity activity, String str) {
        if (com.mintegral.msdk.base.controller.a.d().i() == null && activity != null) {
            com.mintegral.msdk.base.controller.a.d().a(activity);
        }
        a(str);
    }

    public MTGInterstitialVideoHandler(String str) {
        a(str);
    }

    private void a(String str) {
        try {
            if (this.a == null) {
                this.a = new a();
                this.a.a(true);
            }
            this.a.b(str);
        } catch (Throwable th) {
            h.c("MTGRewardVideoHandler", th.getMessage(), th);
        }
    }

    public void load() {
        if (this.a != null) {
            this.a.b(true);
        }
    }

    public void show() {
        if (this.a != null) {
            this.a.a((String) null, (String) null);
        }
    }

    public void setRewardVideoListener(InterstitialVideoListenr interstitialVideoListenr) {
        if (this.a != null) {
            this.a.a(new com.mintegral.msdk.interstitialvideo.a.a(interstitialVideoListenr));
        }
    }

    public void clearVideoCache() {
        try {
            if (this.a != null) {
                a.a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playVideoMute(int i) {
        if (this.a != null) {
            this.a.a(i);
        }
    }
}
