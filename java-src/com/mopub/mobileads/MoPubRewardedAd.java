package com.mopub.mobileads;

import android.app.Activity;
import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.mopub.common.DataKeys;
import com.mopub.common.LifecycleListener;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class MoPubRewardedAd extends CustomEventRewardedAd {
    private boolean mIsLoaded;
    private int mRewardedAdCurrencyAmount;

    @Nullable
    private String mRewardedAdCurrencyName;

    @Override // com.mopub.mobileads.CustomEventRewardedAd
    @Nullable
    protected LifecycleListener getLifecycleListener() {
        return null;
    }

    @Override // com.mopub.mobileads.CustomEventRewardedAd
    protected boolean checkAndInitializeSdk(@NonNull Activity launcherActivity, @NonNull Map<String, Object> localExtras, @NonNull Map<String, String> serverExtras) throws Exception {
        return false;
    }

    @Override // com.mopub.mobileads.CustomEventRewardedAd
    protected void loadWithSdkInitialized(@NonNull Activity activity, @NonNull Map<String, Object> localExtras, @NonNull Map<String, String> serverExtras) throws Exception {
        Preconditions.checkNotNull(activity, "activity cannot be null");
        Preconditions.checkNotNull(localExtras, "localExtras cannot be null");
        Preconditions.checkNotNull(serverExtras, "serverExtras cannot be null");
        Object rewardedAdCurrencyName = localExtras.get(DataKeys.REWARDED_AD_CURRENCY_NAME_KEY);
        if (rewardedAdCurrencyName instanceof String) {
            this.mRewardedAdCurrencyName = (String) rewardedAdCurrencyName;
        } else {
            MoPubLog.d("No currency name specified for rewarded video. Using the default name.");
            this.mRewardedAdCurrencyName = "";
        }
        Object rewardedAdCurrencyAmount = localExtras.get(DataKeys.REWARDED_AD_CURRENCY_AMOUNT_STRING_KEY);
        if (rewardedAdCurrencyAmount instanceof String) {
            try {
                this.mRewardedAdCurrencyAmount = Integer.parseInt((String) rewardedAdCurrencyAmount);
            } catch (NumberFormatException e) {
                MoPubLog.d("Unable to convert currency amount: " + rewardedAdCurrencyAmount + ". Using the default reward amount: 0");
                this.mRewardedAdCurrencyAmount = 0;
            }
        } else {
            MoPubLog.d("No currency amount specified for rewarded ad. Using the default reward amount: 0");
            this.mRewardedAdCurrencyAmount = 0;
        }
        if (this.mRewardedAdCurrencyAmount < 0) {
            MoPubLog.d("Negative currency amount specified for rewarded ad. Using the default reward amount: 0");
            this.mRewardedAdCurrencyAmount = 0;
        }
    }

    @Override // com.mopub.mobileads.CustomEventRewardedAd
    protected void onInvalidate() {
        this.mIsLoaded = false;
    }

    @Override // com.mopub.mobileads.CustomEventRewardedAd
    protected boolean isReady() {
        return this.mIsLoaded;
    }

    protected class MoPubRewardedAdListener implements CustomEventInterstitial.CustomEventInterstitialListener {

        @NonNull
        private final Runnable mAdExpiration;

        @NonNull
        final Class<? extends MoPubRewardedAd> mCustomEventClass;

        @NonNull
        private Handler mHandler;

        public MoPubRewardedAdListener(Class<? extends MoPubRewardedAd> customEventClass) {
            Preconditions.checkNotNull(customEventClass);
            this.mCustomEventClass = customEventClass;
            this.mHandler = new Handler();
            this.mAdExpiration = new Runnable() { // from class: com.mopub.mobileads.MoPubRewardedAd.MoPubRewardedAdListener.1
                @Override // java.lang.Runnable
                public void run() {
                    MoPubLog.d("Expiring unused Rewarded ad.");
                    MoPubRewardedAdListener.this.onInterstitialFailed(MoPubErrorCode.EXPIRED);
                }
            };
        }

        @Override // com.mopub.mobileads.CustomEventInterstitial.CustomEventInterstitialListener
        public void onInterstitialLoaded() {
            MoPubRewardedAd.this.mIsLoaded = true;
            if (AdTypeTranslator.CustomEventType.isMoPubSpecific(this.mCustomEventClass.getName())) {
                this.mHandler.postDelayed(this.mAdExpiration, 14400000L);
            }
            MoPubRewardedVideoManager.onRewardedVideoLoadSuccess(this.mCustomEventClass, MoPubRewardedAd.this.getAdNetworkId());
        }

        @Override // com.mopub.mobileads.CustomEventInterstitial.CustomEventInterstitialListener
        public void onInterstitialFailed(MoPubErrorCode errorCode) {
            this.mHandler.removeCallbacks(this.mAdExpiration);
            switch (AnonymousClass1.$SwitchMap$com$mopub$mobileads$MoPubErrorCode[errorCode.ordinal()]) {
                case 1:
                    MoPubRewardedVideoManager.onRewardedVideoPlaybackError(this.mCustomEventClass, MoPubRewardedAd.this.getAdNetworkId(), errorCode);
                    break;
                default:
                    MoPubRewardedVideoManager.onRewardedVideoLoadFailure(this.mCustomEventClass, MoPubRewardedAd.this.getAdNetworkId(), errorCode);
                    break;
            }
        }

        @Override // com.mopub.mobileads.CustomEventInterstitial.CustomEventInterstitialListener
        public void onInterstitialShown() {
            this.mHandler.removeCallbacks(this.mAdExpiration);
            MoPubRewardedVideoManager.onRewardedVideoStarted(this.mCustomEventClass, MoPubRewardedAd.this.getAdNetworkId());
        }

        @Override // com.mopub.mobileads.CustomEventInterstitial.CustomEventInterstitialListener
        public void onInterstitialClicked() {
            MoPubRewardedVideoManager.onRewardedVideoClicked(this.mCustomEventClass, MoPubRewardedAd.this.getAdNetworkId());
        }

        @Override // com.mopub.mobileads.CustomEventInterstitial.CustomEventInterstitialListener
        public void onLeaveApplication() {
        }

        @Override // com.mopub.mobileads.CustomEventInterstitial.CustomEventInterstitialListener
        public void onInterstitialDismissed() {
            MoPubRewardedVideoManager.onRewardedVideoClosed(this.mCustomEventClass, MoPubRewardedAd.this.getAdNetworkId());
        }

        @VisibleForTesting
        @Deprecated
        void setHandler(@NonNull Handler handler) {
            this.mHandler = handler;
        }
    }

    /* JADX INFO: renamed from: com.mopub.mobileads.MoPubRewardedAd$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$mobileads$MoPubErrorCode = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubRewardedAd$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubRewardedAd$1;-><clinit>()V");
                safedk_MoPubRewardedAd$1_clinit_dc1dba0f1ea61d4caec29dc8da419743();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubRewardedAd$1;-><clinit>()V");
            }
        }

        static void safedk_MoPubRewardedAd$1_clinit_dc1dba0f1ea61d4caec29dc8da419743() {
            $SwitchMap$com$mopub$mobileads$MoPubErrorCode = new int[MoPubErrorCode.values().length];
            try {
                $SwitchMap$com$mopub$mobileads$MoPubErrorCode[MoPubErrorCode.VIDEO_PLAYBACK_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    @Nullable
    protected String getRewardedAdCurrencyName() {
        return this.mRewardedAdCurrencyName;
    }

    protected int getRewardedAdCurrencyAmount() {
        return this.mRewardedAdCurrencyAmount;
    }

    @VisibleForTesting
    @Deprecated
    void setIsLoaded(boolean isLoaded) {
        this.mIsLoaded = isLoaded;
    }

    @VisibleForTesting
    @Deprecated
    MoPubRewardedAdListener createListener(@NonNull Class<? extends MoPubRewardedAd> customEventClass) {
        return new MoPubRewardedAdListener(customEventClass);
    }
}
