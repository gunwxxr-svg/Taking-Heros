package com.x.talkingheros.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowMetrics;
import android.os.Build;

import androidx.annotation.NonNull;

import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/**
 * Manages AdMob Banner, preloaded Rewarded Video (+10 food), and Interstitial ads.
 * Faithfully preserves classic Talking gameplay: rewarded ads refill food stock,
 * interstitials respect cooldown, and COPPA / GDPR privacy flags honor Age Gate + Consent.
 */
public final class AdManager {

    public interface RewardListener {
        void onRewardEarned(int foodAmount);
        void onAdClosedWithoutReward();
        void onAdNotReady();
    }

    public interface ReadyListener {
        void onRewardedAvailabilityChanged(boolean available);
    }

    private final Context appContext;
    private volatile boolean initialized = false;
    private volatile boolean loadingRewarded = false;
    private volatile boolean loadingInterstitial = false;
    private volatile boolean underAgeMode = false;
    private volatile boolean personalizedAdsAllowed = false;
    private RewardedAd rewardedAd;
    private InterstitialAd interstitialAd;
    private long lastInterstitialShownMs = 0L;
    private AdView bannerAdView;
    private ReadyListener readyListener;

    public AdManager(@NonNull Context context) {
        this.appContext = context.getApplicationContext();
    }

    public void setReadyListener(ReadyListener listener) {
        this.readyListener = listener;
    }

    public void applyPrivacySettings(boolean isUnderAge13, boolean personalizedAds) {
        this.underAgeMode = isUnderAge13;
        this.personalizedAdsAllowed = !isUnderAge13 && personalizedAds;
        RequestConfiguration cfg = new RequestConfiguration.Builder()
                .setTagForChildDirectedTreatment(isUnderAge13
                        ? RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE
                        : RequestConfiguration.TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE)
                .setTagForUnderAgeOfConsent(isUnderAge13
                        ? RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE
                        : RequestConfiguration.TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE)
                .build();
        MobileAds.setRequestConfiguration(cfg);
    }

    private AdRequest buildAdRequest() {
        AdRequest.Builder builder = new AdRequest.Builder();
        if (!personalizedAdsAllowed) {
            Bundle extras = new Bundle();
            extras.putString("npa", "1");
            builder.addNetworkExtrasBundle(AdMobAdapter.class, extras);
        }
        return builder.build();
    }

    public void initialize() {
        if (initialized) return;
        initialized = true;
        MobileAds.initialize(appContext, initializationStatus -> {
            preloadRewarded();
            preloadInterstitial();
        });
    }

    public void attachBanner(@NonNull Activity activity, @NonNull ViewGroup container) {
        container.removeAllViews();
        AdView adView = new AdView(activity);
        adView.setAdUnitId(AdConfig.BANNER_UNIT_ID);
        adView.setAdSize(computeAdaptiveBannerSize(activity));
        container.addView(adView);
        container.setVisibility(View.VISIBLE);
        this.bannerAdView = adView;
        adView.loadAd(buildAdRequest());
    }

    private static AdSize computeAdaptiveBannerSize(@NonNull Activity activity) {
        int widthPx;
        float density = activity.getResources().getDisplayMetrics().density;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowMetrics metrics = activity.getWindowManager().getCurrentWindowMetrics();
            widthPx = metrics.getBounds().width();
        } else {
            DisplayMetrics dm = activity.getResources().getDisplayMetrics();
            widthPx = dm.widthPixels;
        }
        int adWidthDp = Math.max(320, Math.round(widthPx / Math.max(1f, density)));
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(activity, adWidthDp);
    }

    public void preloadRewarded() {
        if (rewardedAd != null || loadingRewarded) return;
        loadingRewarded = true;
        RewardedAd.load(
                appContext,
                AdConfig.REWARDED_UNIT_ID,
                buildAdRequest(),
                new RewardedAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull RewardedAd ad) {
                        loadingRewarded = false;
                        rewardedAd = ad;
                        notifyRewardedReady(true);
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        loadingRewarded = false;
                        rewardedAd = null;
                        notifyRewardedReady(false);
                    }
                });
    }

    public void preloadInterstitial() {
        if (interstitialAd != null || loadingInterstitial) return;
        loadingInterstitial = true;
        InterstitialAd.load(
                appContext,
                AdConfig.INTERSTITIAL_UNIT_ID,
                buildAdRequest(),
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd ad) {
                        loadingInterstitial = false;
                        interstitialAd = ad;
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        loadingInterstitial = false;
                        interstitialAd = null;
                    }
                });
    }

    public boolean isRewardedReady() {
        return rewardedAd != null;
    }

    public void showRewarded(@NonNull Activity activity, @NonNull RewardListener listener) {
        RewardedAd ad = rewardedAd;
        if (ad == null) {
            preloadRewarded();
            listener.onAdNotReady();
            return;
        }
        rewardedAd = null;
        notifyRewardedReady(false);

        final boolean[] earned = {false};
        ad.setFullScreenContentCallback(new FullScreenContentCallback() {
            @Override
            public void onAdDismissedFullScreenContent() {
                preloadRewarded();
                if (earned[0]) {
                    listener.onRewardEarned(AdConfig.REWARD_FOOD_PER_AD);
                } else {
                    listener.onAdClosedWithoutReward();
                }
            }

            @Override
            public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                preloadRewarded();
                listener.onAdNotReady();
            }
        });

        ad.show(activity, rewardItem -> {
            earned[0] = true;
        });
    }

    public void maybeShowInterstitial(@NonNull Activity activity) {
        long now = SystemClock.uptimeMillis();
        if (now - lastInterstitialShownMs < AdConfig.INTERSTITIAL_COOLDOWN_MS) {
            return;
        }
        InterstitialAd ad = interstitialAd;
        if (ad == null) {
            preloadInterstitial();
            return;
        }
        interstitialAd = null;
        lastInterstitialShownMs = now;
        ad.setFullScreenContentCallback(new FullScreenContentCallback() {
            @Override
            public void onAdDismissedFullScreenContent() {
                preloadInterstitial();
            }

            @Override
            public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                preloadInterstitial();
            }
        });
        ad.show(activity);
    }

    private void notifyRewardedReady(boolean ready) {
        ReadyListener l = readyListener;
        if (l != null) {
            l.onRewardedAvailabilityChanged(ready);
        }
    }

    public void onPause() {
        if (bannerAdView != null) bannerAdView.pause();
    }

    public void onResume() {
        if (bannerAdView != null) bannerAdView.resume();
    }

    public void destroy() {
        if (bannerAdView != null) {
            bannerAdView.destroy();
            bannerAdView = null;
        }
        readyListener = null;
    }
}
