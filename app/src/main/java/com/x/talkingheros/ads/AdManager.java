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

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/**
 * Manages AdMob App Open, Adaptive Banner, Interstitial (5-min / 5-AI-reply breaks),
 * and Rewarded Video (+10 food) ads with unified full-screen mic gating and COPPA/GDPR flags.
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

    public interface FullScreenAdListener {
        void onFullScreenAdOpened();
        void onFullScreenAdClosed();
    }

    private final Context appContext;
    private volatile boolean initialized = false;
    private volatile boolean loadingAppOpen = false;
    private volatile boolean loadingRewarded = false;
    private volatile boolean loadingInterstitial = false;
    private volatile boolean showingFullScreenAd = false;
    private volatile boolean underAgeMode = false;
    private volatile boolean personalizedAdsAllowed = false;

    private AppOpenAd appOpenAd;
    private long appOpenLoadedRealtimeMs = 0L;
    private RewardedAd rewardedAd;
    private InterstitialAd interstitialAd;

    private long lastAppOpenShownMs = 0L;
    private long lastInterstitialShownMs = 0L;
    private long lastAnyFullScreenClosedMs = 0L;

    private AdView bannerAdView;
    private boolean bannerLoaded = false;
    private ReadyListener readyListener;
    private FullScreenAdListener fullScreenAdListener;
    private Runnable oneShotAppOpenLoadedListener;

    public AdManager(@NonNull Context context) {
        this.appContext = context.getApplicationContext();
    }

    public void setReadyListener(ReadyListener listener) {
        this.readyListener = listener;
    }

    public void setFullScreenAdListener(FullScreenAdListener listener) {
        this.fullScreenAdListener = listener;
    }

    public void setOneShotAppOpenLoadedListener(@Nullable Runnable listener) {
        this.oneShotAppOpenLoadedListener = listener;
    }

    public boolean isShowingFullScreenAd() {
        return showingFullScreenAd;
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
            preloadAppOpen();
            preloadRewarded();
            preloadInterstitial();
        });
    }

    public void retryPreloadsIfNeeded() {
        if (!initialized) return;
        if (!isAppOpenAvailable()) preloadAppOpen();
        if (rewardedAd == null) preloadRewarded();
        if (interstitialAd == null) preloadInterstitial();
        if (bannerAdView != null && !bannerLoaded) {
            bannerAdView.loadAd(buildAdRequest());
        }
    }

    public void attachBanner(@NonNull Activity activity, @NonNull ViewGroup container) {
        container.removeAllViews();
        bannerLoaded = false;
        AdView adView = new AdView(activity);
        adView.setAdUnitId(AdConfig.BANNER_UNIT_ID);
        adView.setAdSize(computeAdaptiveBannerSize(activity));
        adView.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                bannerLoaded = true;
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                bannerLoaded = false;
            }
        });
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

    public void preloadAppOpen() {
        if (!initialized || loadingAppOpen || isAppOpenAvailable()) return;
        appOpenAd = null;
        loadingAppOpen = true;
        AppOpenAd.load(
                appContext,
                AdConfig.APP_OPEN_UNIT_ID,
                buildAdRequest(),
                new AppOpenAd.AppOpenAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull AppOpenAd ad) {
                        loadingAppOpen = false;
                        appOpenAd = ad;
                        appOpenLoadedRealtimeMs = SystemClock.elapsedRealtime();
                        Runnable cb = oneShotAppOpenLoadedListener;
                        oneShotAppOpenLoadedListener = null;
                        if (cb != null) {
                            cb.run();
                        }
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        loadingAppOpen = false;
                        appOpenAd = null;
                    }
                });
    }

    public void preloadRewarded() {
        if (!initialized || rewardedAd != null || loadingRewarded) return;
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
        if (!initialized || interstitialAd != null || loadingInterstitial) return;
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

    public boolean isAppOpenAvailable() {
        if (appOpenAd == null) return false;
        long ageMs = SystemClock.elapsedRealtime() - appOpenLoadedRealtimeMs;
        if (ageMs >= AdConfig.APP_OPEN_EXPIRY_MS) {
            appOpenAd = null;
            return false;
        }
        return true;
    }

    public boolean isRewardedReady() {
        return rewardedAd != null;
    }

    public boolean isInterstitialReady() {
        return interstitialAd != null;
    }

    public boolean maybeShowAppOpen(@NonNull Activity activity) {
        if (showingFullScreenAd || activity.isFinishing()) return false;
        long now = SystemClock.uptimeMillis();
        if (lastAppOpenShownMs > 0L && now - lastAppOpenShownMs < AdConfig.APP_OPEN_COOLDOWN_MS) {
            return false;
        }
        if (lastAnyFullScreenClosedMs > 0L && now - lastAnyFullScreenClosedMs < AdConfig.FULLSCREEN_GLOBAL_GAP_MS) {
            return false;
        }
        if (!isAppOpenAvailable()) {
            preloadAppOpen();
            return false;
        }
        AppOpenAd ad = appOpenAd;
        appOpenAd = null;
        lastAppOpenShownMs = now;
        markFullScreenOpened();
        ad.setFullScreenContentCallback(wrapFullScreenCallback(
                this::preloadAppOpen,
                null,
                null));
        ad.show(activity);
        return true;
    }

    public void showRewarded(@NonNull Activity activity, @NonNull RewardListener listener) {
        if (showingFullScreenAd || activity.isFinishing()) {
            listener.onAdNotReady();
            return;
        }
        RewardedAd ad = rewardedAd;
        if (ad == null) {
            preloadRewarded();
            listener.onAdNotReady();
            return;
        }
        rewardedAd = null;
        notifyRewardedReady(false);
        markFullScreenOpened();

        final boolean[] earned = {false};
        ad.setFullScreenContentCallback(wrapFullScreenCallback(
                this::preloadRewarded,
                () -> {
                    if (earned[0]) {
                        listener.onRewardEarned(AdConfig.REWARD_FOOD_PER_AD);
                    } else {
                        listener.onAdClosedWithoutReward();
                    }
                },
                listener::onAdNotReady));

        ad.show(activity, rewardItem -> earned[0] = true);
    }

    public boolean maybeShowInterstitial(@NonNull Activity activity) {
        if (showingFullScreenAd || activity.isFinishing()) return false;
        long now = SystemClock.uptimeMillis();
        if (lastInterstitialShownMs > 0L && now - lastInterstitialShownMs < AdConfig.INTERSTITIAL_COOLDOWN_MS) {
            return false;
        }
        if (lastAnyFullScreenClosedMs > 0L && now - lastAnyFullScreenClosedMs < AdConfig.FULLSCREEN_GLOBAL_GAP_MS) {
            return false;
        }
        InterstitialAd ad = interstitialAd;
        if (ad == null) {
            preloadInterstitial();
            return false;
        }
        interstitialAd = null;
        lastInterstitialShownMs = now;
        markFullScreenOpened();
        ad.setFullScreenContentCallback(wrapFullScreenCallback(
                this::preloadInterstitial,
                null,
                null));
        ad.show(activity);
        return true;
    }

    private FullScreenContentCallback wrapFullScreenCallback(
            @NonNull Runnable preloadNext,
            @Nullable Runnable onDismissed,
            @Nullable Runnable onFailedToShow
    ) {
        return new FullScreenContentCallback() {
            @Override
            public void onAdDismissedFullScreenContent() {
                markFullScreenClosed();
                preloadNext.run();
                if (onDismissed != null) onDismissed.run();
            }

            @Override
            public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                markFullScreenClosed();
                preloadNext.run();
                if (onFailedToShow != null) onFailedToShow.run();
            }
        };
    }

    private void markFullScreenOpened() {
        showingFullScreenAd = true;
        FullScreenAdListener l = fullScreenAdListener;
        if (l != null) {
            l.onFullScreenAdOpened();
        }
    }

    private void markFullScreenClosed() {
        showingFullScreenAd = false;
        lastAnyFullScreenClosedMs = SystemClock.uptimeMillis();
        FullScreenAdListener l = fullScreenAdListener;
        if (l != null) {
            l.onFullScreenAdClosed();
        }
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
        fullScreenAdListener = null;
        oneShotAppOpenLoadedListener = null;
    }
}
