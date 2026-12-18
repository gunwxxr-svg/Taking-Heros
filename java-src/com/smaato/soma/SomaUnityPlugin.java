package com.smaato.soma;

import android.app.Activity;
import android.util.TypedValue;
import android.widget.RelativeLayout;
import com.safedk.android.internal.c;
import com.smaato.soma.bannerutilities.BannerAnimator;
import com.smaato.soma.bannerutilities.constant.BannerStatus;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.interstitial.Interstitial;
import com.smaato.soma.interstitial.InterstitialAdListener;
import com.tonyodev.fetch.FetchService;
import com.unity3d.player.UnityPlayer;

/* JADX INFO: loaded from: classes5.dex */
public class SomaUnityPlugin implements AdListenerInterface, BannerStateListener {
    private static SomaUnityPlugin instance;
    private static Interstitial interstitial;
    private static BannerView mBannerView;

    public SomaUnityPlugin() {
        BannerAnimator.getInstance().setUnity(true);
    }

    public static SomaUnityPlugin getInstance() {
        if (instance == null) {
            instance = new SomaUnityPlugin();
        }
        return instance;
    }

    public void initBannerView(final int publisherId, final int adSpaceId, final int adDimension, final int position) {
        getActivity().runOnUiThread(new Runnable() { // from class: com.smaato.soma.SomaUnityPlugin.1
            @Override // java.lang.Runnable
            public void run() {
                RelativeLayout.LayoutParams rLParams;
                if (SomaUnityPlugin.mBannerView == null) {
                    BannerView unused = SomaUnityPlugin.mBannerView = new BannerView(SomaUnityPlugin.this.getActivity());
                    SomaUnityPlugin.mBannerView.getAdSettings().setPublisherId(publisherId);
                    SomaUnityPlugin.mBannerView.getAdSettings().setAdspaceId(adSpaceId);
                    SomaUnityPlugin.mBannerView.addAdListener(SomaUnityPlugin.this);
                    SomaUnityPlugin.mBannerView.setBannerStateListener(SomaUnityPlugin.this);
                    switch (adDimension) {
                        case 0:
                            rLParams = new RelativeLayout.LayoutParams(SomaUnityPlugin.this.toDP(FetchService.ACTION_LOGGING), SomaUnityPlugin.this.toDP(50));
                            SomaUnityPlugin.mBannerView.getAdSettings().setAdDimension(AdDimension.DEFAULT);
                            break;
                        case 1:
                            rLParams = new RelativeLayout.LayoutParams(SomaUnityPlugin.this.toDP(c.a), SomaUnityPlugin.this.toDP(250));
                            SomaUnityPlugin.mBannerView.getAdSettings().setAdDimension(AdDimension.MEDIUMRECTANGLE);
                            break;
                        case 2:
                            rLParams = new RelativeLayout.LayoutParams(SomaUnityPlugin.this.toDP(728), SomaUnityPlugin.this.toDP(90));
                            SomaUnityPlugin.mBannerView.getAdSettings().setAdDimension(AdDimension.LEADERBOARD);
                            break;
                        case 3:
                            rLParams = new RelativeLayout.LayoutParams(SomaUnityPlugin.this.toDP(120), SomaUnityPlugin.this.toDP(600));
                            SomaUnityPlugin.mBannerView.getAdSettings().setAdDimension(AdDimension.SKYSCRAPER);
                            break;
                        default:
                            rLParams = new RelativeLayout.LayoutParams(SomaUnityPlugin.this.toDP(FetchService.ACTION_LOGGING), SomaUnityPlugin.this.toDP(50));
                            SomaUnityPlugin.mBannerView.getAdSettings().setAdDimension(AdDimension.DEFAULT);
                            break;
                    }
                    RelativeLayout layout = new RelativeLayout(SomaUnityPlugin.this.getActivity());
                    switch (position) {
                        case 0:
                            rLParams.addRule(10);
                            break;
                        case 1:
                            rLParams.addRule(12);
                            break;
                        default:
                            rLParams.addRule(10);
                            break;
                    }
                    rLParams.addRule(13);
                    BannerView bannerView = SomaUnityPlugin.mBannerView;
                    if (bannerView != null) {
                        layout.addView(bannerView, rLParams);
                    }
                    RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
                    SomaUnityPlugin.this.getActivity().addContentView(layout, params);
                }
            }
        });
    }

    public final void hideView() {
        if (mBannerView != null) {
            mBannerView.setVisibility(4);
        }
    }

    public final void showView() {
        if (mBannerView != null) {
            mBannerView.setVisibility(0);
        }
    }

    public final void initInterstitialAd(int publisherId, int adSpaceId) {
        interstitial = new Interstitial(getActivity());
        interstitial.getAdSettings().setPublisherId(publisherId);
        interstitial.getAdSettings().setAdspaceId(adSpaceId);
        interstitial.setInterstitialAdListener(new InterstitialAdListener() { // from class: com.smaato.soma.SomaUnityPlugin.2
            @Override // com.smaato.soma.interstitial.InterstitialAdListener
            public void onWillShow() {
            }

            @Override // com.smaato.soma.interstitial.InterstitialAdListener
            public void onWillOpenLandingPage() {
                UnityPlayer.UnitySendMessage("SomaEventManager", "onWillOpenLandingPage", "");
            }

            @Override // com.smaato.soma.interstitial.InterstitialAdListener
            public void onWillClose() {
                UnityPlayer.UnitySendMessage("SomaEventManager", "onWillCloseLandingPage", "");
            }

            @Override // com.smaato.soma.interstitial.InterstitialAdListener
            public void onReadyToShow() {
                UnityPlayer.UnitySendMessage("SomaEventManager", "onReceiveBanner", "");
                SomaUnityPlugin.interstitial.show();
            }

            @Override // com.smaato.soma.interstitial.InterstitialAdListener
            public void onFailedToLoadAd() {
                UnityPlayer.UnitySendMessage("SomaEventManager", "noAdAvailable", "");
            }
        });
    }

    public final void asyncLoadNewInterstitial() {
        if (interstitial != null) {
            interstitial.asyncLoadNewBanner();
        } else {
            printInterstitialInitWarning();
        }
    }

    public final void asyncLoadNewBanner() {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.3
        })) {
            mBannerView.asyncLoadNewBanner();
        }
    }

    public final void setLocationUpdateEnabled(boolean value) {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.4
        })) {
            mBannerView.setLocationUpdateEnabled(value);
        }
    }

    public final void setInterstitialLocationUpdateEnabled(boolean value) {
        if (interstitial != null) {
            interstitial.setLocationUpdateEnabled(value);
        } else {
            printInterstitialInitWarning();
        }
    }

    public final void setInterstitialLocation(double latitude, double longitude) {
        if (interstitial != null) {
            interstitial.getUserSettings().setLatitude(latitude);
            interstitial.getUserSettings().setLongitude(longitude);
        } else {
            printInterstitialInitWarning();
        }
    }

    private final void printInterstitialInitWarning() {
        Debugger.showLog(new LogMessage("SomaUnityPlugin", "Interstitial is null. Call the initInterstitialAd(int publisherId, int adSpaceId) method first", 1, DebugCategory.WARNING));
    }

    private boolean isInvalidInput(Object inputParam, Object methodParam) {
        if (inputParam != null) {
            return false;
        }
        Debugger.showLog(new LogMessage("SomaUnityPlugin", "The method " + methodParam.getClass().getEnclosingMethod().getName() + " is not supported for InterstitialAd. BannerView is null.", 1, DebugCategory.WARNING));
        return true;
    }

    public final void setAdType(int adType) {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.5
        })) {
            switch (adType) {
                case 0:
                    mBannerView.getAdSettings().setAdType(AdType.ALL);
                    break;
                case 1:
                    mBannerView.getAdSettings().setAdType(AdType.IMAGE);
                    break;
                case 2:
                    mBannerView.getAdSettings().setAdType(AdType.RICHMEDIA);
                    break;
                default:
                    mBannerView.getAdSettings().setAdType(AdType.ALL);
                    break;
            }
        }
    }

    public final void setAge(int age) {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.6
        })) {
            mBannerView.getUserSettings().setAge(age);
        }
    }

    public final void setCity(String city) {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.7
        })) {
            mBannerView.getUserSettings().setCity(city);
        }
    }

    public final void setKeywordList(String keywordList) {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.8
        })) {
            mBannerView.getUserSettings().setKeywordList(keywordList);
        }
    }

    public final void setSearchQuery(String searchQuery) {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.9
        })) {
            mBannerView.getUserSettings().setSearchQuery(searchQuery);
        }
    }

    public final void setUserGender(int userGender) {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.10
        })) {
            switch (userGender) {
                case 0:
                    mBannerView.getUserSettings().setUserGender(UserSettings.Gender.MALE);
                    break;
                case 1:
                    mBannerView.getUserSettings().setUserGender(UserSettings.Gender.FEMALE);
                    break;
                default:
                    mBannerView.getUserSettings().setUserGender(UserSettings.Gender.UNSET);
                    break;
            }
        }
    }

    public final void setRegion(String region) {
        mBannerView.getUserSettings().setRegion(region);
    }

    public final void setCOPPA(Boolean value) {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.11
        })) {
            mBannerView.getUserSettings().setCOPPA(value.booleanValue());
        }
    }

    public final void setAutoReloadFrequency(int autoReloadFrequency) {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.12
        })) {
            mBannerView.setAutoReloadFrequency(autoReloadFrequency);
        }
    }

    public final void setAutoReloadEnabled(boolean autoReloadEnabled) {
        if (!isInvalidInput(mBannerView, new Object() { // from class: com.smaato.soma.SomaUnityPlugin.13
        })) {
            mBannerView.setAutoReloadEnabled(autoReloadEnabled);
        }
    }

    @Override // com.smaato.soma.AdListenerInterface
    public void onReceiveAd(AdDownloaderInterface sender, ReceivedBannerInterface receivedBanner) {
        if (receivedBanner.getStatus() == BannerStatus.ERROR) {
            UnityPlayer.UnitySendMessage("SomaEventManager", "noAdAvailable", "");
        } else {
            UnityPlayer.UnitySendMessage("SomaEventManager", "onReceiveBanner", "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity getActivity() {
        return UnityPlayer.currentActivity;
    }

    @Override // com.smaato.soma.BannerStateListener
    public void onWillOpenLandingPage(BaseView sender) {
        UnityPlayer.UnitySendMessage("SomaEventManager", "onWillOpenLandingPage", "");
    }

    @Override // com.smaato.soma.BannerStateListener
    public void onWillCloseLandingPage(BaseView sender) {
        UnityPlayer.UnitySendMessage("SomaEventManager", "onWillCloseLandingPage", "");
        mBannerView.asyncLoadNewBanner();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int toDP(int value) {
        return (int) TypedValue.applyDimension(1, value, getActivity().getResources().getDisplayMetrics());
    }
}
