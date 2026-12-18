package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.InterstitialListener;
import com.ironsource.mediationsdk.sdk.OfferwallListener;
import com.ironsource.mediationsdk.sdk.RewardedInterstitialListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.my.target.ah;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class IronSource {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
    public static final class AD_UNIT {
        private static final /* synthetic */ AD_UNIT[] $VALUES = null;
        public static final AD_UNIT BANNER = null;
        public static final AD_UNIT INTERSTITIAL = null;
        public static final AD_UNIT OFFERWALL = null;
        public static final AD_UNIT REWARDED_VIDEO = null;
        private String mValue;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;-><clinit>()V");
            safedk_IronSource$AD_UNIT_clinit_32642c763b21c3f21c577d101babcad3();
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;-><clinit>()V");
        }

        public static AD_UNIT valueOf(String name) {
            return (AD_UNIT) Enum.valueOf(AD_UNIT.class, name);
        }

        public static AD_UNIT[] values() {
            return (AD_UNIT[]) $VALUES.clone();
        }

        static void safedk_IronSource$AD_UNIT_clinit_32642c763b21c3f21c577d101babcad3() {
            REWARDED_VIDEO = new AD_UNIT("REWARDED_VIDEO", 0, "rewardedVideo");
            INTERSTITIAL = new AD_UNIT("INTERSTITIAL", 1, "interstitial");
            OFFERWALL = new AD_UNIT("OFFERWALL", 2, "offerwall");
            BANNER = new AD_UNIT("BANNER", 3, ah.a.cH);
            $VALUES = new AD_UNIT[]{REWARDED_VIDEO, INTERSTITIAL, OFFERWALL, BANNER};
        }

        private AD_UNIT(String str, int i, String value) {
            super(str, i);
            this.mValue = value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mValue;
        }
    }

    public static void setUserId(String userId) {
        IronSourceObject.getInstance().setIronSourceUserId(userId);
    }

    public static void init(Activity activity, String appKey) {
        init(activity, appKey, (AD_UNIT[]) null);
    }

    public static void init(Activity activity, String appKey, AD_UNIT... adUnits) {
        IronSourceObject.getInstance().init(activity, appKey, false, adUnits);
    }

    public static void initISDemandOnly(Activity activity, String appKey, AD_UNIT... adUnits) {
        IronSourceObject.getInstance().initISDemandOnly(activity, appKey, adUnits);
    }

    public static void onResume(Activity activity) {
        IronSourceObject.getInstance().onResume(activity);
    }

    public static void onPause(Activity activity) {
        IronSourceObject.getInstance().onPause(activity);
    }

    public static synchronized void setAge(int age) {
        IronSourceObject.getInstance().setAge(age);
    }

    public static synchronized void setGender(String gender) {
        IronSourceObject.getInstance().setGender(gender);
    }

    public static void setMediationSegment(String segment) {
        IronSourceObject.getInstance().setMediationSegment(segment);
    }

    public static void setSegment(IronSourceSegment segment) {
        IronSourceObject.getInstance().setSegment(segment);
    }

    public static boolean setDynamicUserId(String dynamicUserId) {
        return IronSourceObject.getInstance().setDynamicUserId(dynamicUserId);
    }

    public static void setMediationType(String mediationType) {
        IronSourceObject.getInstance().setMediationType(mediationType);
    }

    public static void removeRewardedVideoListener() {
        IronSourceObject.getInstance().removeRewardedVideoListener();
    }

    public static void removeInterstitialListener() {
        IronSourceObject.getInstance().removeInterstitialListener();
    }

    public static void removeOfferwallListener() {
        IronSourceObject.getInstance().removeOfferwallListener();
    }

    public static InterstitialPlacement getInterstitialPlacementInfo(String placementName) {
        return IronSourceObject.getInstance().getInterstitialPlacementInfo(placementName);
    }

    public static Placement getRewardedVideoPlacementInfo(String placementName) {
        return IronSourceObject.getInstance().getRewardedVideoPlacementInfo(placementName);
    }

    public static String getAdvertiserId(Context context) {
        return IronSourceObject.getInstance().getAdvertiserId(context);
    }

    public static void shouldTrackNetworkState(Context context, boolean track) {
        IronSourceObject.getInstance().shouldTrackNetworkState(context, track);
    }

    public static void setLogListener(LogListener listener) {
        IronSourceObject.getInstance().setLogListener(listener);
    }

    public static void setAdaptersDebug(boolean enabled) {
        IronSourceObject.getInstance().setAdaptersDebug(enabled);
    }

    public static void showRewardedVideo() {
        IronSourceObject.getInstance().showRewardedVideo();
    }

    public static void showRewardedVideo(String placementName) {
        IronSourceObject.getInstance().showRewardedVideo(placementName);
    }

    public static boolean isRewardedVideoAvailable() {
        return IronSourceObject.getInstance().isRewardedVideoAvailable();
    }

    public static void setRewardedVideoListener(RewardedVideoListener listener) {
        IronSourceObject.getInstance().setRewardedVideoListener(listener);
    }

    public static boolean isRewardedVideoPlacementCapped(String placementName) {
        return IronSourceObject.getInstance().isRewardedVideoPlacementCapped(placementName);
    }

    public static void setRewardedVideoServerParameters(Map<String, String> params) {
        IronSourceObject.getInstance().setRewardedVideoServerParameters(params);
    }

    public static void clearRewardedVideoServerParameters() {
        IronSourceObject.getInstance().clearRewardedVideoServerParameters();
    }

    public static void showISDemandOnlyRewardedVideo(String instanceId) {
        IronSourceObject.getInstance().showISDemandOnlyRewardedVideo(instanceId);
    }

    public static void showISDemandOnlyRewardedVideo(String instanceId, String placementName) {
        IronSourceObject.getInstance().showISDemandOnlyRewardedVideo(instanceId, placementName);
    }

    public static boolean isISDemandOnlyRewardedVideoAvailable(String instanceId) {
        return IronSourceObject.getInstance().isISDemandOnlyRewardedVideoAvailable(instanceId);
    }

    public static void setISDemandOnlyRewardedVideoListener(ISDemandOnlyRewardedVideoListener listener) {
        IronSourceObject.getInstance().setISDemandOnlyRewardedVideoListener(listener);
    }

    public static void loadInterstitial() {
        IronSourceObject.getInstance().loadInterstitial();
    }

    public static void showInterstitial() {
        IronSourceObject.getInstance().showInterstitial();
    }

    public static void showInterstitial(String placementName) {
        IronSourceObject.getInstance().showInterstitial(placementName);
    }

    public static boolean isInterstitialReady() {
        return IronSourceObject.getInstance().isInterstitialReady();
    }

    public static void setInterstitialListener(InterstitialListener listener) {
        IronSourceObject.getInstance().setInterstitialListener(listener);
    }

    public static void setRewardedInterstitialListener(RewardedInterstitialListener listener) {
        IronSourceObject.getInstance().setRewardedInterstitialListener(listener);
    }

    public static boolean isInterstitialPlacementCapped(String placementName) {
        return IronSourceObject.getInstance().isInterstitialPlacementCapped(placementName);
    }

    public static void loadISDemandOnlyInterstitial(String instanceId) {
        IronSourceObject.getInstance().loadISDemandOnlyInterstitial(instanceId);
    }

    public static void showISDemandOnlyInterstitial(String instanceId) {
        IronSourceObject.getInstance().showISDemandOnlyInterstitial(instanceId);
    }

    public static void showISDemandOnlyInterstitial(String instanceId, String placementName) {
        IronSourceObject.getInstance().showISDemandOnlyInterstitial(instanceId, placementName);
    }

    public static boolean isISDemandOnlyInterstitialReady(String instanceId) {
        return IronSourceObject.getInstance().isISDemandOnlyInterstitialReady(instanceId);
    }

    public static void setISDemandOnlyInterstitialListener(ISDemandOnlyInterstitialListener listener) {
        IronSourceObject.getInstance().setISDemandOnlyInterstitialListener(listener);
    }

    public static void showOfferwall() {
        IronSourceObject.getInstance().showOfferwall();
    }

    public static void showOfferwall(String placementName) {
        IronSourceObject.getInstance().showOfferwall(placementName);
    }

    public static boolean isOfferwallAvailable() {
        return IronSourceObject.getInstance().isOfferwallAvailable();
    }

    public static void getOfferwallCredits() {
        IronSourceObject.getInstance().getOfferwallCredits();
    }

    public static void setOfferwallListener(OfferwallListener listener) {
        IronSourceObject.getInstance().setOfferwallListener(listener);
    }

    public static IronSourceBannerLayout createBanner(Activity activity, EBannerSize size) {
        return IronSourceObject.getInstance().createBanner(activity, size);
    }

    public static void loadBanner(IronSourceBannerLayout banner) {
        IronSourceObject.getInstance().loadBanner(banner);
    }

    public static void loadBanner(IronSourceBannerLayout banner, String placementName) {
        IronSourceObject.getInstance().loadBanner(banner, placementName);
    }

    public static void destroyBanner(IronSourceBannerLayout banner) {
        IronSourceObject.getInstance().destroyBanner(banner);
    }

    public static boolean isBannerPlacementCapped(String placementName) {
        return IronSourceObject.getInstance().isBannerPlacementCapped(placementName);
    }

    public static void setSegmentListener(SegmentListener listener) {
        IronSourceObject.getInstance().setSegmentListener(listener);
    }

    public static void setConsent(boolean consent) {
        IronSourceObject.getInstance().setConsent(consent);
    }
}
