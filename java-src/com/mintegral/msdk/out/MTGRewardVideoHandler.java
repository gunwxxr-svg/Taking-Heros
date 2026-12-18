package com.mintegral.msdk.out;

import android.app.Activity;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.reward.b.a;

/* JADX INFO: loaded from: classes4.dex */
public class MTGRewardVideoHandler {
    private a a;

    public MTGRewardVideoHandler(Activity activity, String str) {
        if (com.mintegral.msdk.base.controller.a.d().i() == null && activity != null) {
            com.mintegral.msdk.base.controller.a.d().a(activity);
        }
        a(str);
    }

    public MTGRewardVideoHandler(String str) {
        a(str);
    }

    private void a(String str) {
        try {
            if (this.a == null) {
                this.a = new a();
                this.a.a(false);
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

    public boolean isReady() {
        if (this.a != null) {
            return this.a.c(false);
        }
        return false;
    }

    public void show(String str) {
        if (this.a != null) {
            this.a.a(str, (String) null);
        }
    }

    public void show(String str, String str2) {
        if (this.a != null) {
            this.a.a(str, str2);
        }
    }

    public void setRewardVideoListener(RewardVideoListener rewardVideoListener) {
        if (this.a != null) {
            this.a.a(new com.mintegral.msdk.reward.c.a(rewardVideoListener));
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
