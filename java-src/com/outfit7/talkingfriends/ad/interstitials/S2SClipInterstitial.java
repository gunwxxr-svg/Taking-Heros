package com.outfit7.talkingfriends.ad.interstitials;

import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.EventLogger;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.outfit7.talkingfriends.clips.S2SClips;

/* JADX INFO: loaded from: classes2.dex */
public class S2SClipInterstitial extends BaseInterstitial.BaseAd implements EventLogger {
    private static final String TAG = Logger.createTag(S2SClipInterstitial.class);
    private String adProvider;
    private S2SClips cp;
    private Interstitial interstitial;
    private String params;
    private String version;
    private int videoType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S2SClipInterstitial(Interstitial interstitial, String adProvider, String version, String params) {
        super();
        interstitial.getClass();
        this.interstitial = interstitial;
        this.adProvider = adProvider;
        this.params = params;
        this.version = version;
        this.cp = new S2SClips(adProvider, version, params);
        this.cp.setIsRewarded(false);
        this.cp.setEventLogger(this);
        this.cp.setGridName(adProvider + "_clip");
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public BaseInterstitial.BaseAd newInstance() {
        return new S2SClipInterstitial(this.interstitial, this.adProvider, this.version, this.params);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean haveAd() {
        return this.wasAdLoaded;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean showAd() {
        if (this.wasAdLoaded) {
            return this.cp.showClip();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingfriends.ad.interstitials.S2SClipInterstitial$1] */
    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void fetchAd() {
        new Thread() { // from class: com.outfit7.talkingfriends.ad.interstitials.S2SClipInterstitial.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                S2SClipInterstitial.this.fetchAd010();
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchAd010() {
        Logger.debug("==800==", "fetchAd");
        if (!this.cp.loadClip()) {
            adFailed(3);
        } else {
            adLoaded();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public String getName() {
        return getClass().getSimpleName() + "-" + this.adProvider;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void logClickedEvent() {
        Logger.debug("==827==", "logClickedEvent");
        super.logClickedEvent();
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void logClosedEvent() {
        Logger.debug("==827==", "logClosedEvent");
        super.logClosedEvent();
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
    protected BaseAdManager.GridParams newGridParams() {
        return new BaseAdManager.GridParams() { // from class: com.outfit7.talkingfriends.ad.interstitials.S2SClipInterstitial.2
        };
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
    public void logEvent(String event) {
        Logger.debug("==827==", "logEvent = %s", (Object) event);
        super.logEvent(event);
    }

    @Override // com.outfit7.talkingfriends.ad.EventLogger
    public void logEvent(String event, String provider, int index) {
        Logger.debug("==827==", "logEvent = %s, provider = %s, index = %s", event, provider, Integer.valueOf(index));
        super.logEvent(event);
    }

    @Override // com.outfit7.talkingfriends.ad.EventLogger
    public void logEvent(String event, String provider, int index, String jsonData) {
        Logger.debug("==827==", "logEvent = %s, provider = %s, index = %s, jsonData = %s", event, provider, Integer.valueOf(index), jsonData);
        super.logEvent(event, jsonData);
    }
}
