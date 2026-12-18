package com.applovin.impl.sdk;

import android.content.Context;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class bh implements AppLovinAdClickListener, AppLovinAdDisplayListener, AppLovinAdRewardListener, AppLovinAdVideoPlaybackListener {
    final /* synthetic */ bb a;
    private final Context b;
    private final AppLovinAdDisplayListener c;
    private final AppLovinAdClickListener d;
    private final AppLovinAdVideoPlaybackListener e;
    private final AppLovinAdRewardListener f;

    private bh(bb bbVar, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        this.a = bbVar;
        this.c = appLovinAdDisplayListener;
        this.d = appLovinAdClickListener;
        this.e = appLovinAdVideoPlaybackListener;
        this.f = appLovinAdRewardListener;
        this.b = context;
    }

    /* synthetic */ bh(bb bbVar, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener, bc bcVar) {
        this(bbVar, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    private void a(ar arVar) {
        String str;
        int i;
        String strB = this.a.b();
        if (gh.isValidString(strB) && this.a.j) {
            this.a.a(strB, this.b);
        } else {
            this.a.i.a(true);
            if (this.a.j) {
                str = "network_timeout";
                i = -500;
            } else {
                str = "user_closed_video";
                i = -600;
            }
            dr.a().a(arVar, str);
            if (this.a.j) {
                this.a.a(strB, this.b);
            }
            bz.a(this.f, arVar, i, this.a.a);
        }
        this.a.a(arVar);
        bz.b(this.c, arVar, this.a.a);
        if (arVar.af().getAndSet(true)) {
            return;
        }
        this.a.a.getTaskManager().a(new fy(arVar, this.a.a), fi.b);
    }

    private void a(co coVar) {
        this.a.a.getLogger().d("IncentivizedAdController", "Handling ad hidden for mediated ad...");
        bz.b(this.c, coVar, this.a.a);
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(AppLovinAd appLovinAd) {
        bz.a(this.d, appLovinAd, this.a.a);
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adDisplayed(AppLovinAd appLovinAd) {
        bz.a(this.c, appLovinAd, this.a.a);
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd appLovinAd) {
        AppLovinAd appLovinAdA = appLovinAd instanceof au ? ((au) appLovinAd).a() : appLovinAd;
        if (appLovinAdA instanceof ar) {
            a((ar) appLovinAdA);
        } else if (appLovinAdA instanceof co) {
            a((co) appLovinAdA);
        } else {
            this.a.a.getLogger().e("IncentivizedAdController", "Something is terribly wrong. Received `adHidden` callback for invalid ad of type: " + appLovinAdA);
        }
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void userDeclinedToViewAd(AppLovinAd appLovinAd) {
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void userOverQuota(AppLovinAd appLovinAd, Map<String, String> map) {
        this.a.a("quota_exceeded");
        bz.b(this.f, appLovinAd, map, this.a.a);
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void userRewardRejected(AppLovinAd appLovinAd, Map<String, String> map) {
        this.a.a("rejected");
        bz.c(this.f, appLovinAd, map, this.a.a);
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void userRewardVerified(AppLovinAd appLovinAd, Map<String, String> map) {
        this.a.a("accepted");
        bz.a(this.f, appLovinAd, map, this.a.a);
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void validationRequestFailed(AppLovinAd appLovinAd, int i) {
        this.a.a("network_timeout");
        bz.a(this.f, appLovinAd, i, this.a.a);
    }

    @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
    public void videoPlaybackBegan(AppLovinAd appLovinAd) {
        bz.a(this.e, appLovinAd, this.a.a);
    }

    @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
    public void videoPlaybackEnded(AppLovinAd appLovinAd, double d, boolean z) {
        bz.a(this.e, appLovinAd, d, z, this.a.a);
        this.a.j = z;
    }
}
