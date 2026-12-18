package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes4.dex */
public class bb {
    protected final AppLovinSdkImpl a;
    protected final AppLovinAdServiceImpl b;
    private AppLovinAd c;
    private String d;
    private String e;
    private SoftReference<AppLovinAdLoadListener> f;
    private volatile String h;
    private gc i;
    private SoftReference<AppLovinInterstitialAdDialog> k;
    private final Object g = new Object();
    private volatile boolean j = false;

    public bb(String str, AppLovinSdk appLovinSdk) {
        this.a = (AppLovinSdkImpl) appLovinSdk;
        this.b = (AppLovinAdServiceImpl) appLovinSdk.getAdService();
        this.e = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ar arVar, AppLovinAdRewardListener appLovinAdRewardListener) {
        this.i = new gc(arVar, appLovinAdRewardListener, this.a);
        this.a.getTaskManager().a(this.i, fi.b);
    }

    private void a(co coVar, Activity activity, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        g gVar = new g();
        gVar.a(appLovinAdClickListener);
        gVar.a(appLovinAdDisplayListener);
        gVar.a(appLovinAdRewardListener);
        this.a.getMediationService().showAd(coVar, this.d, activity, gVar);
        a(coVar);
    }

    private void a(s sVar, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        if (!sVar.getType().equals(AppLovinAdType.INCENTIVIZED)) {
            this.a.getLogger().e("IncentivizedAdController", "Failed to render an ad of type " + sVar.getType() + " in an Incentivized Ad interstitial.");
            a(sVar, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener);
            return;
        }
        if (!gh.a((AppLovinAd) sVar, this.a)) {
            a(sVar, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener);
            return;
        }
        if (sVar.m() == q.b) {
            if (!gh.a(sVar instanceof au ? (ar) this.a.c().c(sVar.t()) : (ar) sVar, context, this.a)) {
                this.a.getLogger().userError("IncentivizedAdController", "Failed to render an ad: video cache has been removed.");
                a(sVar, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener);
                return;
            }
        }
        bc bcVar = new bc(this, sVar, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        boolean zBooleanValue = ((Boolean) this.a.get(ee.ap)).booleanValue();
        if (zBooleanValue && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            bk.a().a(this.a).a((Activity) context).a(this).a(appLovinAdRewardListener).a(bcVar).a().a(sVar);
            return;
        }
        if (zBooleanValue) {
            this.a.getLogger().userError("IncentivizedAdController", "Unable to show Incentivized Ad prompt. Must pass in an active Activity context.");
        }
        bcVar.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppLovinAd appLovinAd) {
        if (this.c != null) {
            if (this.c instanceof au) {
                if (appLovinAd == ((au) this.c).a()) {
                    this.c = null;
                }
            } else if (appLovinAd == this.c) {
                this.c = null;
            }
        }
        this.d = null;
    }

    private void a(AppLovinAd appLovinAd, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        s sVar = appLovinAd != null ? (s) appLovinAd : (s) this.c;
        if (sVar == null) {
            this.a.getLogger().userError("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
            e();
            return;
        }
        if (!(sVar.m() == q.c)) {
            a(sVar, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
            return;
        }
        AppLovinAd appLovinAdA = gh.a((AppLovinAd) sVar, (AppLovinSdk) this.a);
        if (!(appLovinAdA instanceof co)) {
            this.a.getLogger().userError("IncentivizedAdController", "Skipping mediated incentivized video playback: an unknown ad was pre-loaded: '" + appLovinAdA + "'");
            e();
        } else if (context instanceof Activity) {
            a((co) appLovinAdA, (Activity) context, appLovinAdRewardListener, appLovinAdDisplayListener, appLovinAdClickListener);
        } else {
            this.a.getLogger().userError("IncentivizedAdController", "Skipping incentivized video playback: Activity required.");
            a(sVar, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppLovinAd appLovinAd, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener) {
        bz.a(appLovinAdVideoPlaybackListener, appLovinAd, 0.0d, false, this.a);
        bz.b(appLovinAdDisplayListener, appLovinAd, this.a);
    }

    private void e() {
        AppLovinAdLoadListener appLovinAdLoadListener;
        if (this.f == null || (appLovinAdLoadListener = this.f.get()) == null) {
            return;
        }
        appLovinAdLoadListener.failedToReceiveAd(-300);
    }

    private AppLovinAdRewardListener f() {
        return new bd(this);
    }

    public void a(AppLovinAd appLovinAd, Context context, String str, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdRewardListener appLovinAdRewardListenerF = appLovinAdRewardListener == null ? f() : appLovinAdRewardListener;
        this.d = str;
        a(appLovinAd, context, appLovinAdRewardListenerF, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    void a(AppLovinAd appLovinAd, AppLovinAdRewardListener appLovinAdRewardListener) {
        bz.a(appLovinAdRewardListener, appLovinAd, this.a);
    }

    public void a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.a.getLogger().d("IncentivizedAdController", "User requested preload of incentivized ad...");
        this.f = new SoftReference<>(appLovinAdLoadListener);
        if (!a()) {
            b(new be(this, appLovinAdLoadListener));
            return;
        }
        this.a.getLogger().userError("IncentivizedAdController", "Attempted to call preloadAndNotify: while an ad was already loaded or currently being played. Do not call preloadAndNotify: again until the last ad has been closed (adHidden).");
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(this.c);
        }
    }

    void a(String str) {
        synchronized (this.g) {
            this.h = str;
        }
    }

    void a(String str, Context context) {
        if (str == null || !((Boolean) this.a.get(ee.aq)).booleanValue()) {
            return;
        }
        new bi(this.a, context, str).a();
    }

    public boolean a() {
        return this.c != null;
    }

    String b() {
        String str;
        synchronized (this.g) {
            str = this.h;
        }
        return str;
    }

    void b(AppLovinAdLoadListener appLovinAdLoadListener) {
        if (TextUtils.isEmpty(this.e)) {
            this.b.a(appLovinAdLoadListener);
        } else {
            this.b.loadNextAdForZoneId(this.e, appLovinAdLoadListener);
        }
    }

    public String c() {
        return this.e;
    }

    public void d() {
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialog;
        if (this.k == null || (appLovinInterstitialAdDialog = this.k.get()) == null) {
            return;
        }
        appLovinInterstitialAdDialog.dismiss();
    }
}
