package com.outfit7.talkingfriends.ad;

import android.app.Activity;
import com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial;
import com.outfit7.talkingfriends.ad.interstitials.ChartboostInterstitialManager;

/* JADX INFO: loaded from: classes4.dex */
public class Interstitial extends BaseInterstitial {
    public ChartboostInterstitialManager cbManager;

    public Interstitial(BaseAdManager.AdManagerCallback adManagerCallback) {
        super(adManagerCallback);
        this.cbManager = new ChartboostInterstitialManager(this);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial
    public void onStart(Activity main) {
        super.onStart(main);
        if (haveInterstitials) {
            this.cbManager.onStart();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial
    public void onStop(Activity main) {
        super.onStop(main);
        if (haveInterstitials) {
            this.cbManager.onStop();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial
    public void onDestroy(Activity main) {
        super.onDestroy(main);
        if (haveInterstitials) {
            this.cbManager.onDestroy();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial
    public void onNewIntent() {
        super.onNewIntent();
        if (haveInterstitials) {
            this.cbManager.onNewIntent();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial
    protected void setupProviders() {
        super.setupProviders();
    }
}
