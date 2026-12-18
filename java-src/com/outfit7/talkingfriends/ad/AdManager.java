package com.outfit7.talkingfriends.ad;

import android.app.Activity;
import android.location.Location;
import android.widget.RelativeLayout;
import com.outfit7.funnetworks.tracker.EventTracker;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.SmaatoManager;
import com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial;
import com.tonyodev.fetch.FetchService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class AdManager extends BaseAdManager {
    private static final String TAG = Logger.createTag(AdManager.class, "AdManagerGoogle");
    private static String[] googleProviders = {BaseAdManager.AD_PROVIDER_ADMOB, BaseAdManager.AD_PROVIDER_INMOBI, BaseAdManager.AD_PROVIDER_INMOBI_13PLUS, "mopub", BaseAdManager.AD_PROVIDER_MOPUB_TWITTER, BaseAdManager.AD_PROVIDER_NEXAGE, BaseAdManager.AD_PROVIDER_NEXAGE_RTB, "facebook", BaseAdManager.AD_PROVIDER_ADX, BaseAdManager.AD_PROVIDER_ADX_2ND, BaseAdManager.AD_PROVIDER_ADX_13PLUS, BaseAdManager.AD_PROVIDER_IQZONE, BaseAdManager.AD_PROVIDER_SMAATO, BaseAdManager.AD_PROVIDER_SMAATO_13PLUS, BaseAdManager.AD_PROVIDER_SMAATO_2ND};
    private static String[] cdnProviders = {BaseAdManager.AD_PROVIDER_JINKE};

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void adClicked() {
        super.adClicked();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void addRunAfterSetupTask(Runnable runnable) {
        super.addRunAfterSetupTask(runnable);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void adjustAdLabel(AdProvider adProvider) {
        super.adjustAdLabel(adProvider);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ boolean canShowFullPageAd() {
        return super.canShowFullPageAd();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    @Deprecated
    public /* bridge */ /* synthetic */ boolean canUseTwitter() {
        return super.canUseTwitter();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void checkIfInterstitialWillBeShown(String str) {
        super.checkIfInterstitialWillBeShown(str);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void decMenuDisabled() {
        super.decMenuDisabled();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void forceLoadNewAd() {
        super.forceLoadNewAd();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.getActivity();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ RelativeLayout getAdContainer() {
        return super.getAdContainer();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getAdHeightLP() {
        return super.getAdHeightLP();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getAdHeightPX() {
        return super.getAdHeightPX();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getAdWidthLP() {
        return super.getAdWidthLP();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getAdWidthPX() {
        return super.getAdWidthPX();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getAgeGateYearOfBirth() {
        return super.getAgeGateYearOfBirth();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getConnectionEstablishedTimeout() {
        return super.getConnectionEstablishedTimeout();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ float getDPI() {
        return super.getDPI();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ Location getLocation() {
        return super.getLocation();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ String getMarketSpecificGridString() {
        return super.getMarketSpecificGridString();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getNCycle() {
        return super.getNCycle();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getScreenHeight() {
        return super.getScreenHeight();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getScreenHeightLP() {
        return super.getScreenHeightLP();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getScreenWidth() {
        return super.getScreenWidth();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getScreenWidthLP() {
        return super.getScreenWidthLP();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int getSocketTimeout() {
        return super.getSocketTimeout();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ AdInterfaces.UnityAdManagerCallback getUnityAdManagerCallback() {
        return super.getUnityAdManagerCallback();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ boolean getUseExtendedBarcode() {
        return super.getUseExtendedBarcode();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void hideAds() {
        super.hideAds();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void houseAdClicked() {
        super.houseAdClicked();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void incMenuDisabled() {
        super.incMenuDisabled();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ boolean isAgeGateOptIn() {
        return super.isAgeGateOptIn();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ boolean isAppSoftPaused() {
        return super.isAppSoftPaused();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ boolean isInDebugMode() {
        return super.isInDebugMode();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void logEvent(String str, String str2, boolean z, String[] strArr) {
        super.logEvent(str, str2, z, strArr);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void logEvent(String str, String str2, String[] strArr) {
        super.logEvent(str, str2, strArr);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ String matchDebugAdproviderNameWithGridName(List list, String str) {
        return super.matchDebugAdproviderNameWithGridName(list, str);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void newSession() {
        super.newSession();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void onAdLayout() {
        super.onAdLayout();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void onLayout(int i, int i2) {
        super.onLayout(i, i2);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void onPause() {
        super.onPause();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void onResume() {
        super.onResume();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void registerAdLabelListener(AdInterfaces.AdLabelListener adLabelListener) {
        super.registerAdLabelListener(adLabelListener);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void removeOtherViews() {
        super.removeOtherViews();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ boolean runAdsInTestMode() {
        return super.runAdsInTestMode();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void setAgeGateState(int i) {
        super.setAgeGateState(i);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void setBannerDisabled(boolean z) {
        super.setBannerDisabled(z);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void setEventTracker(EventTracker eventTracker) {
        super.setEventTracker(eventTracker);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void setInitAdsWithoutGrid(boolean z) {
        super.setInitAdsWithoutGrid(z);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void setInterstitial(BaseInterstitial baseInterstitial) {
        super.setInterstitial(baseInterstitial);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void setMarketSpecificGridString(String str) {
        super.setMarketSpecificGridString(str);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void setUnityAdManagerCallback(AdInterfaces.UnityAdManagerCallback unityAdManagerCallback) {
        super.setUnityAdManagerCallback(unityAdManagerCallback);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void setupAdProviders() {
        super.setupAdProviders();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void setupAdProviders(String str, boolean z) {
        super.setupAdProviders(str, z);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void showAds() {
        super.showAds();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void softPause() {
        super.softPause();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void softResume() {
        super.softResume();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ int timeToWaitForAdToShowSeconds() {
        return super.timeToWaitForAdToShowSeconds();
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void updateStats(String str, int i, long j) {
        super.updateStats(str, i, j);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ void updateUcbStats(String str, AdProviderBase.AdProviderStats adProviderStats) {
        super.updateUcbStats(str, adProviderStats);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    public /* bridge */ /* synthetic */ boolean useCMAds() {
        return super.useCMAds();
    }

    static {
        availableProviders = (String[]) Util.concatArray(availableProviders, googleProviders);
    }

    public AdManager(BaseAdManager.AdManagerCallback adManagerCallback, int idActiveAd, int idInactiveAd) {
        super(adManagerCallback, idActiveAd, idInactiveAd);
    }

    @Override // com.outfit7.talkingfriends.ad.BaseAdManager
    void registerProviders() {
        super.registerProviders();
        List<AdProvider> apl = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl.add(new AmAdProvider(this, 728, 0));
        }
        apl.add(new AmAdProvider(this, FetchService.ACTION_LOGGING, 0));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_ADMOB.toLowerCase(Locale.US), apl);
        List<AdProvider> apl2 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl2.add(new AmAdProvider(this, 728, 1));
        }
        apl2.add(new AmAdProvider(this, FetchService.ACTION_LOGGING, 1));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_ADX.toLowerCase(Locale.US), apl2);
        List<AdProvider> apl3 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl3.add(new AmAdProvider(this, 728, 2));
        }
        apl3.add(new AmAdProvider(this, FetchService.ACTION_LOGGING, 2));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_ADX_2ND.toLowerCase(Locale.US), apl3);
        List<AdProvider> apl4 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl4.add(new AmAdProvider(this, 728, 3));
        }
        apl4.add(new AmAdProvider(this, FetchService.ACTION_LOGGING, 3));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_ADX_13PLUS.toLowerCase(Locale.US), apl4);
        List<AdProvider> apl5 = new ArrayList<>();
        apl5.add(new InMobiAdProvider(this, FetchService.ACTION_LOGGING, false));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_INMOBI.toLowerCase(Locale.US), apl5);
        List<AdProvider> apl6 = new ArrayList<>();
        apl6.add(new InMobiAdProvider(this, FetchService.ACTION_LOGGING, true));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_INMOBI_13PLUS.toLowerCase(Locale.US), apl6);
        List<AdProvider> apl7 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl7.add(new MoPubAdProvider(this, 728));
        }
        apl7.add(new MoPubAdProvider(this, FetchService.ACTION_LOGGING));
        this.registeredProviders.put("mopub".toLowerCase(Locale.US), apl7);
        List<AdProvider> apl8 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl8.add(new MoPubAdProvider(this, 728, true));
        }
        apl8.add(new MoPubAdProvider(this, FetchService.ACTION_LOGGING, true));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_MOPUB_TWITTER.toLowerCase(Locale.US), apl8);
        List<AdProvider> apl9 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl9.add(new FBAdProvider(this, 728, 0));
        }
        apl9.add(new FBAdProvider(this, FetchService.ACTION_LOGGING, 0));
        this.registeredProviders.put("facebook".toLowerCase(Locale.US), apl9);
        List<AdProvider> apl10 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl10.add(new IQzoneAdProvider(this, 728));
        }
        apl10.add(new IQzoneAdProvider(this, FetchService.ACTION_LOGGING));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_IQZONE.toLowerCase(Locale.US), apl10);
        List<AdProvider> apl11 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl11.add(new SmaatoAdProvider(this, 728, SmaatoManager.SMAATO));
        }
        apl11.add(new SmaatoAdProvider(this, FetchService.ACTION_LOGGING, SmaatoManager.SMAATO));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_SMAATO.toLowerCase(Locale.US), apl11);
        List<AdProvider> apl12 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl12.add(new SmaatoAdProvider(this, 728, SmaatoManager.SMAATO_13PLUS));
        }
        apl12.add(new SmaatoAdProvider(this, FetchService.ACTION_LOGGING, SmaatoManager.SMAATO_13PLUS));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_SMAATO_13PLUS.toLowerCase(Locale.US), apl12);
        List<AdProvider> apl13 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl13.add(new SmaatoAdProvider(this, 728, SmaatoManager.SMAATO_2ND));
        }
        apl13.add(new SmaatoAdProvider(this, FetchService.ACTION_LOGGING, SmaatoManager.SMAATO_2ND));
        this.registeredProviders.put(BaseAdManager.AD_PROVIDER_SMAATO_2ND.toLowerCase(Locale.US), apl13);
    }
}
