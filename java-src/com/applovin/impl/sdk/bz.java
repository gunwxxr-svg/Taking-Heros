package com.applovin.impl.sdk;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class bz {
    public static void a(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        gh.runOnUiThread(new ck(appLovinAdViewEventListener, appLovinAd, appLovinAdView, appLovinSdk));
    }

    public static void a(AppLovinAdClickListener appLovinAdClickListener, AppLovinAd appLovinAd, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdClickListener == null) {
            return;
        }
        gh.runOnUiThread(new ch(appLovinAdClickListener, appLovinAd, appLovinSdk));
    }

    public static void a(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdDisplayListener == null) {
            return;
        }
        gh.runOnUiThread(new ca(appLovinAdDisplayListener, appLovinAd, appLovinSdk));
    }

    public static void a(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, int i, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        gh.runOnUiThread(new ce(appLovinAdRewardListener, appLovinAd, i, appLovinSdk));
    }

    public static void a(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        gh.runOnUiThread(new cf(appLovinAdRewardListener, appLovinAd, appLovinSdk));
    }

    public static void a(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map<String, String> map, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        gh.runOnUiThread(new cb(appLovinAdRewardListener, appLovinAd, map, appLovinSdk));
    }

    public static void a(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd, double d, boolean z, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdVideoPlaybackListener == null) {
            return;
        }
        gh.runOnUiThread(new cj(appLovinAdVideoPlaybackListener, appLovinAd, d, z, appLovinSdk));
    }

    public static void a(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdVideoPlaybackListener == null) {
            return;
        }
        gh.runOnUiThread(new ci(appLovinAdVideoPlaybackListener, appLovinAd, appLovinSdk));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AppLovinAd b(AppLovinAd appLovinAd) {
        s sVar = (s) appLovinAd;
        return sVar.v() != null ? sVar.v() : appLovinAd;
    }

    public static void b(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        gh.runOnUiThread(new cl(appLovinAdViewEventListener, appLovinAd, appLovinAdView, appLovinSdk));
    }

    public static void b(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdDisplayListener == null) {
            return;
        }
        gh.runOnUiThread(new cg(appLovinAdDisplayListener, appLovinAd, appLovinSdk));
    }

    public static void b(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map<String, String> map, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        gh.runOnUiThread(new cc(appLovinAdRewardListener, appLovinAd, map, appLovinSdk));
    }

    public static void c(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        gh.runOnUiThread(new cm(appLovinAdViewEventListener, appLovinAd, appLovinAdView, appLovinSdk));
    }

    public static void c(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map<String, String> map, AppLovinSdk appLovinSdk) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        gh.runOnUiThread(new cd(appLovinAdRewardListener, appLovinAd, map, appLovinSdk));
    }
}
