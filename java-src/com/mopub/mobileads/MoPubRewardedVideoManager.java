package com.mopub.mobileads;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.mopub.common.AdFormat;
import com.mopub.common.AdReport;
import com.mopub.common.AdUrlGenerator;
import com.mopub.common.ClientMetadata;
import com.mopub.common.Constants;
import com.mopub.common.DataKeys;
import com.mopub.common.MediationSettings;
import com.mopub.common.MoPubReward;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.Json;
import com.mopub.common.util.MoPubCollections;
import com.mopub.common.util.Reflection;
import com.mopub.common.util.ReflectionTarget;
import com.mopub.common.util.Utils;
import com.mopub.network.AdRequest;
import com.mopub.network.AdResponse;
import com.mopub.network.MoPubNetworkError;
import com.mopub.network.Networking;
import com.mopub.network.TrackingRequest;
import com.mopub.volley.NoConnectionError;
import com.mopub.volley.RequestQueue;
import com.mopub.volley.VolleyError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class MoPubRewardedVideoManager {
    public static final int API_VERSION = 1;
    private static final String CURRENCIES_JSON_REWARDS_MAP_KEY = "rewards";
    private static final String CURRENCIES_JSON_REWARD_AMOUNT_KEY = "amount";
    private static final String CURRENCIES_JSON_REWARD_NAME_KEY = "name";
    private static final int DEFAULT_LOAD_TIMEOUT = 30000;
    private static MoPubRewardedVideoManager sInstance;

    @NonNull
    private final AdRequestStatusMapping mAdRequestStatus;

    @NonNull
    private final Context mContext;

    @NonNull
    private final Handler mCustomEventTimeoutHandler;

    @NonNull
    private final Map<String, Set<MediationSettings>> mInstanceMediationSettings;

    @NonNull
    private WeakReference<Activity> mMainActivity;

    @NonNull
    private final Map<String, Runnable> mTimeoutMap;

    @Nullable
    private MoPubRewardedVideoListener mVideoListener;

    @NonNull
    private final RewardedAdData mRewardedAdData = new RewardedAdData();

    @NonNull
    private final Handler mCallbackHandler = new Handler(Looper.getMainLooper());

    @NonNull
    private final Set<MediationSettings> mGlobalMediationSettings = new HashSet();

    public static class RewardedVideoRequestListener implements AdRequest.Listener {
        public final String adUnitId;
        private final MoPubRewardedVideoManager mVideoManager;

        public RewardedVideoRequestListener(MoPubRewardedVideoManager videoManager, String adUnitId) {
            this.adUnitId = adUnitId;
            this.mVideoManager = videoManager;
        }

        @Override // com.mopub.network.AdRequest.Listener
        public void onSuccess(AdResponse response) {
            this.mVideoManager.onAdSuccess(response, this.adUnitId);
        }

        @Override // com.mopub.volley.Response.ErrorListener
        public void onErrorResponse(VolleyError volleyError) {
            this.mVideoManager.onAdError(volleyError, this.adUnitId);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class RequestParameters {

        @Nullable
        public final String mCustomerId;

        @Nullable
        public final String mKeywords;

        @Nullable
        public final Location mLocation;

        public RequestParameters(@Nullable String keywords) {
            this(keywords, null);
        }

        public RequestParameters(@Nullable String keywords, @Nullable Location location) {
            this(keywords, location, null);
        }

        public RequestParameters(@Nullable String keywords, @Nullable Location location, @Nullable String customerId) {
            this.mKeywords = keywords;
            this.mLocation = location;
            this.mCustomerId = customerId;
        }
    }

    private MoPubRewardedVideoManager(@NonNull Activity mainActivity, MediationSettings... mediationSettings) {
        this.mMainActivity = new WeakReference<>(mainActivity);
        this.mContext = mainActivity.getApplicationContext();
        MoPubCollections.addAllNonNull(this.mGlobalMediationSettings, mediationSettings);
        this.mInstanceMediationSettings = new HashMap();
        this.mCustomEventTimeoutHandler = new Handler();
        this.mTimeoutMap = new HashMap();
        this.mAdRequestStatus = new AdRequestStatusMapping();
    }

    public static synchronized void init(@NonNull Activity mainActivity, MediationSettings... mediationSettings) {
        if (sInstance == null) {
            sInstance = new MoPubRewardedVideoManager(mainActivity, mediationSettings);
        } else {
            MoPubLog.e("Tried to call initializeRewardedVideo more than once. Only the first initialization call has any effect.");
        }
    }

    @ReflectionTarget
    public static void updateActivity(@NonNull Activity activity) {
        if (sInstance != null) {
            sInstance.mMainActivity = new WeakReference<>(activity);
        } else {
            logErrorNotInitialized();
        }
    }

    @Nullable
    public static <T extends MediationSettings> T getGlobalMediationSettings(@NonNull Class<T> clazz) {
        if (sInstance == null) {
            logErrorNotInitialized();
            return null;
        }
        for (MediationSettings mediationSettings : sInstance.mGlobalMediationSettings) {
            if (clazz.equals(mediationSettings.getClass())) {
                return clazz.cast(mediationSettings);
            }
        }
        return null;
    }

    @Nullable
    public static <T extends MediationSettings> T getInstanceMediationSettings(@NonNull Class<T> clazz, @NonNull String adUnitId) {
        if (sInstance == null) {
            logErrorNotInitialized();
            return null;
        }
        Set<MediationSettings> instanceMediationSettings = sInstance.mInstanceMediationSettings.get(adUnitId);
        if (instanceMediationSettings == null) {
            return null;
        }
        for (MediationSettings mediationSettings : instanceMediationSettings) {
            if (clazz.equals(mediationSettings.getClass())) {
                return clazz.cast(mediationSettings);
            }
        }
        return null;
    }

    public static void setVideoListener(@Nullable MoPubRewardedVideoListener listener) {
        if (sInstance != null) {
            sInstance.mVideoListener = listener;
        } else {
            logErrorNotInitialized();
        }
    }

    public static void loadVideo(@NonNull final String adUnitId, @Nullable RequestParameters requestParameters, @Nullable MediationSettings... mediationSettings) {
        Preconditions.checkNotNull(adUnitId);
        if (sInstance == null) {
            logErrorNotInitialized();
            return;
        }
        String currentlyShowingAdUnitId = sInstance.mRewardedAdData.getCurrentlyShowingAdUnitId();
        if (!adUnitId.equals(currentlyShowingAdUnitId)) {
            if (sInstance.mAdRequestStatus.canPlay(adUnitId)) {
                MoPubLog.d(String.format(Locale.US, "Did not queue rewarded ad request for ad unit %s. This ad unit already finished loading and is ready to show.", adUnitId));
                postToInstance(new Runnable() { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MoPubRewardedVideoManager.sInstance.mVideoListener != null) {
                            MoPubRewardedVideoManager.sInstance.mVideoListener.onRewardedVideoLoadSuccess(adUnitId);
                        }
                    }
                });
                return;
            }
            Set<MediationSettings> newInstanceMediationSettings = new HashSet<>();
            MoPubCollections.addAllNonNull(newInstanceMediationSettings, mediationSettings);
            sInstance.mInstanceMediationSettings.put(adUnitId, newInstanceMediationSettings);
            String customerId = requestParameters == null ? null : requestParameters.mCustomerId;
            if (!TextUtils.isEmpty(customerId)) {
                sInstance.mRewardedAdData.setCustomerId(customerId);
            }
            AdUrlGenerator urlGenerator = new WebViewAdUrlGenerator(sInstance.mContext, false);
            String adUrlString = urlGenerator.withAdUnitId(adUnitId).withKeywords(requestParameters == null ? null : requestParameters.mKeywords).withLocation(requestParameters != null ? requestParameters.mLocation : null).generateUrlString(Constants.HOST);
            loadVideo(adUnitId, adUrlString);
            return;
        }
        MoPubLog.d(String.format(Locale.US, "Did not queue rewarded ad request for ad unit %s. The ad is already showing.", adUnitId));
    }

    private static void loadVideo(@NonNull String adUnitId, @NonNull String adUrlString) {
        if (sInstance == null) {
            logErrorNotInitialized();
            return;
        }
        if (!sInstance.mAdRequestStatus.isLoading(adUnitId)) {
            AdRequest request = new AdRequest(adUrlString, AdFormat.REWARDED_VIDEO, adUnitId, sInstance.mContext, new RewardedVideoRequestListener(sInstance, adUnitId));
            RequestQueue requestQueue = Networking.getRequestQueue(sInstance.mContext);
            requestQueue.add(request);
            sInstance.mAdRequestStatus.markLoading(adUnitId);
            MoPubLog.d(String.format(Locale.US, "Loading rewarded ad request for ad unit %s with URL %s", adUnitId, adUrlString));
            return;
        }
        MoPubLog.d(String.format(Locale.US, "Did not queue rewarded ad request for ad unit %s. A request is already pending.", adUnitId));
    }

    public static boolean hasVideo(@NonNull String adUnitId) {
        if (sInstance != null) {
            CustomEventRewardedAd customEvent = sInstance.mRewardedAdData.getCustomEvent(adUnitId);
            return isPlayable(adUnitId, customEvent);
        }
        logErrorNotInitialized();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void showVideo(@NonNull String adUnitId) {
        if (sInstance != null) {
            CustomEventRewardedAd customEvent = sInstance.mRewardedAdData.getCustomEvent(adUnitId);
            if (isPlayable(adUnitId, customEvent)) {
                if (!sInstance.mRewardedAdData.getAvailableRewards(adUnitId).isEmpty() && sInstance.mRewardedAdData.getMoPubReward(adUnitId) == null) {
                    sInstance.failover(adUnitId, MoPubErrorCode.REWARD_NOT_SELECTED);
                    return;
                }
                sInstance.mRewardedAdData.updateCustomEventLastShownRewardMapping(customEvent.getClass(), sInstance.mRewardedAdData.getMoPubReward(adUnitId));
                sInstance.mRewardedAdData.setCurrentlyShowingAdUnitId(adUnitId);
                sInstance.mAdRequestStatus.markPlayed(adUnitId);
                customEvent.show();
                return;
            }
            if (sInstance.mAdRequestStatus.isLoading(adUnitId)) {
                MoPubLog.d("Rewarded ad is not ready to be shown yet.");
            } else {
                MoPubLog.d("No rewarded ad loading or loaded.");
            }
            sInstance.failover(adUnitId, MoPubErrorCode.VIDEO_NOT_AVAILABLE);
            return;
        }
        logErrorNotInitialized();
    }

    private static boolean isPlayable(String adUnitId, @Nullable CustomEventRewardedAd customEvent) {
        return sInstance != null && sInstance.mAdRequestStatus.canPlay(adUnitId) && customEvent != null && customEvent.isReady();
    }

    @NonNull
    public static Set<MoPubReward> getAvailableRewards(@NonNull String adUnitId) {
        if (sInstance != null) {
            return sInstance.mRewardedAdData.getAvailableRewards(adUnitId);
        }
        logErrorNotInitialized();
        return Collections.emptySet();
    }

    public static void selectReward(@NonNull String adUnitId, @NonNull MoPubReward selectedReward) {
        if (sInstance != null) {
            sInstance.mRewardedAdData.selectReward(adUnitId, selectedReward);
        } else {
            logErrorNotInitialized();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdSuccess(AdResponse adResponse, String adUnitId) {
        this.mAdRequestStatus.markLoaded(adUnitId, adResponse.getFailoverUrl(), adResponse.getImpressionTrackingUrl(), adResponse.getClickTrackingUrl());
        Integer timeoutMillis = adResponse.getAdTimeoutMillis();
        if (timeoutMillis == null || timeoutMillis.intValue() <= 0) {
            timeoutMillis = 30000;
        }
        String customEventClassName = adResponse.getCustomEventClassName();
        if (customEventClassName == null) {
            MoPubLog.e("Couldn't create custom event, class name was null.");
            failover(adUnitId, MoPubErrorCode.ADAPTER_CONFIGURATION_ERROR);
            return;
        }
        CustomEventRewardedAd oldRewardedVideo = this.mRewardedAdData.getCustomEvent(adUnitId);
        if (oldRewardedVideo != null) {
            oldRewardedVideo.onInvalidate();
        }
        try {
            final CustomEventRewardedAd customEvent = (CustomEventRewardedAd) Reflection.instantiateClassWithEmptyConstructor(customEventClassName, CustomEventRewardedAd.class);
            Map<String, Object> localExtras = new TreeMap<>();
            localExtras.put(DataKeys.AD_UNIT_ID_KEY, adUnitId);
            localExtras.put(DataKeys.REWARDED_AD_CURRENCY_NAME_KEY, adResponse.getRewardedVideoCurrencyName());
            localExtras.put(DataKeys.REWARDED_AD_CURRENCY_AMOUNT_STRING_KEY, adResponse.getRewardedVideoCurrencyAmount());
            localExtras.put(DataKeys.REWARDED_AD_DURATION_KEY, adResponse.getRewardedDuration());
            localExtras.put(DataKeys.SHOULD_REWARD_ON_CLICK_KEY, Boolean.valueOf(adResponse.shouldRewardOnClick()));
            localExtras.put(DataKeys.AD_REPORT_KEY, new AdReport(adUnitId, ClientMetadata.getInstance(this.mContext), adResponse));
            localExtras.put(DataKeys.BROADCAST_IDENTIFIER_KEY, Long.valueOf(Utils.generateUniqueId()));
            localExtras.put("Rewarded-Ad-Customer-Id", this.mRewardedAdData.getCustomerId());
            String rewardedCurrencies = adResponse.getRewardedCurrencies();
            this.mRewardedAdData.resetAvailableRewards(adUnitId);
            if (TextUtils.isEmpty(rewardedCurrencies)) {
                this.mRewardedAdData.updateAdUnitRewardMapping(adUnitId, adResponse.getRewardedVideoCurrencyName(), adResponse.getRewardedVideoCurrencyAmount());
            } else {
                try {
                    parseMultiCurrencyJson(adUnitId, rewardedCurrencies);
                } catch (Exception e) {
                    MoPubLog.e("Error parsing rewarded currencies JSON header: " + rewardedCurrencies);
                    failover(adUnitId, MoPubErrorCode.REWARDED_CURRENCIES_PARSING_ERROR);
                    return;
                }
            }
            this.mRewardedAdData.updateAdUnitToServerCompletionUrlMapping(adUnitId, adResponse.getRewardedVideoCompletionUrl());
            Activity mainActivity = this.mMainActivity.get();
            if (mainActivity == null) {
                MoPubLog.d("Could not load custom event because Activity reference was null. Call MoPub#updateActivity before requesting more rewarded ads.");
                this.mAdRequestStatus.markFail(adUnitId);
                return;
            }
            Runnable timeout = new Runnable() { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.2
                @Override // java.lang.Runnable
                public void run() {
                    MoPubLog.d("Custom Event failed to load rewarded ad in a timely fashion.");
                    MoPubRewardedVideoManager.onRewardedVideoLoadFailure(customEvent.getClass(), customEvent.getAdNetworkId(), MoPubErrorCode.NETWORK_TIMEOUT);
                    customEvent.onInvalidate();
                }
            };
            this.mCustomEventTimeoutHandler.postDelayed(timeout, timeoutMillis.intValue());
            this.mTimeoutMap.put(adUnitId, timeout);
            MoPubLog.d(String.format(Locale.US, "Loading custom event with class name %s", customEventClassName));
            customEvent.loadCustomEvent(mainActivity, localExtras, adResponse.getServerExtras());
            String adNetworkId = customEvent.getAdNetworkId();
            this.mRewardedAdData.updateAdUnitCustomEventMapping(adUnitId, customEvent, adNetworkId);
        } catch (Exception e2) {
            MoPubLog.e(String.format(Locale.US, "Couldn't create custom event with class name %s", customEventClassName));
            failover(adUnitId, MoPubErrorCode.ADAPTER_CONFIGURATION_ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdError(@NonNull VolleyError volleyError, @NonNull String adUnitId) {
        MoPubErrorCode errorCode = MoPubErrorCode.INTERNAL_ERROR;
        if (volleyError instanceof MoPubNetworkError) {
            MoPubNetworkError err = (MoPubNetworkError) volleyError;
            switch (AnonymousClass15.$SwitchMap$com$mopub$network$MoPubNetworkError$Reason[err.getReason().ordinal()]) {
                case 1:
                case 2:
                    errorCode = MoPubErrorCode.NO_FILL;
                    break;
                default:
                    errorCode = MoPubErrorCode.INTERNAL_ERROR;
                    break;
            }
        }
        if (volleyError instanceof NoConnectionError) {
            errorCode = MoPubErrorCode.NO_CONNECTION;
        }
        failover(adUnitId, errorCode);
    }

    /* JADX INFO: renamed from: com.mopub.mobileads.MoPubRewardedVideoManager$15, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass15 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$network$MoPubNetworkError$Reason = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/MoPubRewardedVideoManager$15;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubRewardedVideoManager$15;-><clinit>()V");
                safedk_MoPubRewardedVideoManager$15_clinit_1f65caa0a6a2631e9c5b335cce66adf6();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubRewardedVideoManager$15;-><clinit>()V");
            }
        }

        static void safedk_MoPubRewardedVideoManager$15_clinit_1f65caa0a6a2631e9c5b335cce66adf6() {
            $SwitchMap$com$mopub$network$MoPubNetworkError$Reason = new int[MoPubNetworkError.Reason.values().length];
            try {
                $SwitchMap$com$mopub$network$MoPubNetworkError$Reason[MoPubNetworkError.Reason.NO_FILL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$mopub$network$MoPubNetworkError$Reason[MoPubNetworkError.Reason.WARMING_UP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$mopub$network$MoPubNetworkError$Reason[MoPubNetworkError.Reason.BAD_BODY.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$mopub$network$MoPubNetworkError$Reason[MoPubNetworkError.Reason.BAD_HEADER_DATA.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    private void parseMultiCurrencyJson(@NonNull String adUnitId, @NonNull String rewardedCurrencies) throws JSONException {
        Map<String, String> rewardsMap = Json.jsonStringToMap(rewardedCurrencies);
        String[] rewardsArray = Json.jsonArrayToStringArray(rewardsMap.get("rewards"));
        if (rewardsArray.length == 1) {
            Map<String, String> rewardData = Json.jsonStringToMap(rewardsArray[0]);
            this.mRewardedAdData.updateAdUnitRewardMapping(adUnitId, rewardData.get("name"), rewardData.get("amount"));
        }
        for (String rewardDataStr : rewardsArray) {
            Map<String, String> rewardData2 = Json.jsonStringToMap(rewardDataStr);
            this.mRewardedAdData.addAvailableReward(adUnitId, rewardData2.get("name"), rewardData2.get("amount"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failover(@NonNull String adUnitId, @NonNull MoPubErrorCode errorCode) {
        Preconditions.checkNotNull(adUnitId);
        Preconditions.checkNotNull(errorCode);
        String failoverUrl = this.mAdRequestStatus.getFailoverUrl(adUnitId);
        this.mAdRequestStatus.markFail(adUnitId);
        if (failoverUrl != null && !errorCode.equals(MoPubErrorCode.EXPIRED)) {
            loadVideo(adUnitId, failoverUrl);
        } else if (sInstance.mVideoListener != null) {
            sInstance.mVideoListener.onRewardedVideoLoadFailure(adUnitId, errorCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTimeouts(@NonNull String moPubId) {
        Runnable runnable = this.mTimeoutMap.remove(moPubId);
        if (runnable != null) {
            this.mCustomEventTimeoutHandler.removeCallbacks(runnable);
        }
    }

    public static <T extends CustomEventRewardedAd> void onRewardedVideoLoadSuccess(@NonNull Class<T> customEventClass, @NonNull String thirdPartyId) {
        postToInstance(new ForEachMoPubIdRunnable(customEventClass, thirdPartyId) { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.3
            @Override // com.mopub.mobileads.MoPubRewardedVideoManager.ForEachMoPubIdRunnable
            protected void forEach(@NonNull String moPubId) {
                MoPubRewardedVideoManager.sInstance.cancelTimeouts(moPubId);
                if (MoPubRewardedVideoManager.sInstance.mVideoListener != null) {
                    MoPubRewardedVideoManager.sInstance.mVideoListener.onRewardedVideoLoadSuccess(moPubId);
                }
            }
        });
    }

    public static <T extends CustomEventRewardedAd> void onRewardedVideoLoadFailure(@NonNull Class<T> customEventClass, String thirdPartyId, final MoPubErrorCode errorCode) {
        postToInstance(new ForEachMoPubIdRunnable(customEventClass, thirdPartyId) { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.4
            @Override // com.mopub.mobileads.MoPubRewardedVideoManager.ForEachMoPubIdRunnable
            protected void forEach(@NonNull String moPubId) {
                MoPubRewardedVideoManager.sInstance.cancelTimeouts(moPubId);
                MoPubRewardedVideoManager.sInstance.failover(moPubId, errorCode);
            }
        });
    }

    public static <T extends CustomEventRewardedAd> void onRewardedVideoStarted(@NonNull Class<T> customEventClass, String thirdPartyId) {
        final String currentlyShowingAdUnitId = sInstance.mRewardedAdData.getCurrentlyShowingAdUnitId();
        if (TextUtils.isEmpty(currentlyShowingAdUnitId)) {
            postToInstance(new ForEachMoPubIdRunnable(customEventClass, thirdPartyId) { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.5
                @Override // com.mopub.mobileads.MoPubRewardedVideoManager.ForEachMoPubIdRunnable
                protected void forEach(@NonNull String moPubId) {
                    MoPubRewardedVideoManager.onRewardedVideoStartedAction(moPubId);
                }
            });
        } else {
            postToInstance(new Runnable() { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.6
                @Override // java.lang.Runnable
                public void run() {
                    MoPubRewardedVideoManager.onRewardedVideoStartedAction(currentlyShowingAdUnitId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onRewardedVideoStartedAction(@NonNull String adUnitId) {
        Preconditions.checkNotNull(adUnitId);
        if (sInstance.mVideoListener != null) {
            sInstance.mVideoListener.onRewardedVideoStarted(adUnitId);
        }
        TrackingRequest.makeTrackingHttpRequest(sInstance.mAdRequestStatus.getImpressionTrackerUrlString(adUnitId), sInstance.mContext);
        sInstance.mAdRequestStatus.clearImpressionUrl(adUnitId);
    }

    public static <T extends CustomEventRewardedAd> void onRewardedVideoPlaybackError(@NonNull Class<T> customEventClass, String thirdPartyId, final MoPubErrorCode errorCode) {
        final String currentlyShowingAdUnitId = sInstance.mRewardedAdData.getCurrentlyShowingAdUnitId();
        if (TextUtils.isEmpty(currentlyShowingAdUnitId)) {
            postToInstance(new ForEachMoPubIdRunnable(customEventClass, thirdPartyId) { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.7
                @Override // com.mopub.mobileads.MoPubRewardedVideoManager.ForEachMoPubIdRunnable
                protected void forEach(@NonNull String moPubId) {
                    MoPubRewardedVideoManager.onRewardedVideoPlaybackErrorAction(moPubId, errorCode);
                }
            });
        } else {
            postToInstance(new Runnable() { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.8
                @Override // java.lang.Runnable
                public void run() {
                    MoPubRewardedVideoManager.onRewardedVideoPlaybackErrorAction(currentlyShowingAdUnitId, errorCode);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onRewardedVideoPlaybackErrorAction(@NonNull String adUnitId, @NonNull MoPubErrorCode errorCode) {
        Preconditions.checkNotNull(adUnitId);
        Preconditions.checkNotNull(errorCode);
        if (sInstance.mVideoListener != null) {
            sInstance.mVideoListener.onRewardedVideoPlaybackError(adUnitId, errorCode);
        }
    }

    public static <T extends CustomEventRewardedAd> void onRewardedVideoClicked(@NonNull Class<T> customEventClass, String thirdPartyId) {
        final String currentlyShowingAdUnitId = sInstance.mRewardedAdData.getCurrentlyShowingAdUnitId();
        if (TextUtils.isEmpty(currentlyShowingAdUnitId)) {
            postToInstance(new ForEachMoPubIdRunnable(customEventClass, thirdPartyId) { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.9
                @Override // com.mopub.mobileads.MoPubRewardedVideoManager.ForEachMoPubIdRunnable
                protected void forEach(@NonNull String moPubId) {
                    MoPubRewardedVideoManager.onRewardedVideoClickedAction(moPubId);
                }
            });
        } else {
            postToInstance(new Runnable() { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.10
                @Override // java.lang.Runnable
                public void run() {
                    MoPubRewardedVideoManager.onRewardedVideoClickedAction(currentlyShowingAdUnitId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onRewardedVideoClickedAction(@NonNull String adUnitId) {
        Preconditions.checkNotNull(adUnitId);
        if (sInstance.mVideoListener != null) {
            sInstance.mVideoListener.onRewardedVideoClicked(adUnitId);
        }
        TrackingRequest.makeTrackingHttpRequest(sInstance.mAdRequestStatus.getClickTrackerUrlString(adUnitId), sInstance.mContext);
        sInstance.mAdRequestStatus.clearClickUrl(adUnitId);
    }

    public static <T extends CustomEventRewardedAd> void onRewardedVideoClosed(@NonNull Class<T> customEventClass, String thirdPartyId) {
        final String currentlyShowingAdUnitId = sInstance.mRewardedAdData.getCurrentlyShowingAdUnitId();
        if (TextUtils.isEmpty(currentlyShowingAdUnitId)) {
            postToInstance(new ForEachMoPubIdRunnable(customEventClass, thirdPartyId) { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.11
                @Override // com.mopub.mobileads.MoPubRewardedVideoManager.ForEachMoPubIdRunnable
                protected void forEach(@NonNull String moPubId) {
                    MoPubRewardedVideoManager.onRewardedVideoClosedAction(moPubId);
                }
            });
        } else {
            postToInstance(new Runnable() { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.12
                @Override // java.lang.Runnable
                public void run() {
                    MoPubRewardedVideoManager.onRewardedVideoClosedAction(currentlyShowingAdUnitId);
                }
            });
        }
        sInstance.mRewardedAdData.setCurrentlyShowingAdUnitId(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onRewardedVideoClosedAction(@NonNull String adUnitId) {
        Preconditions.checkNotNull(adUnitId);
        if (sInstance.mVideoListener != null) {
            sInstance.mVideoListener.onRewardedVideoClosed(adUnitId);
        }
    }

    public static <T extends CustomEventRewardedAd> void onRewardedVideoCompleted(@NonNull Class<T> customEventClass, String thirdPartyId, @NonNull MoPubReward moPubReward) {
        String currentlyShowingAdUnitId = sInstance.mRewardedAdData.getCurrentlyShowingAdUnitId();
        rewardOnClient(customEventClass, thirdPartyId, moPubReward, currentlyShowingAdUnitId);
        rewardOnServer(currentlyShowingAdUnitId);
    }

    private static void rewardOnServer(final String currentlyShowingAdUnitId) {
        final String serverCompletionUrl = sInstance.mRewardedAdData.getServerCompletionUrl(currentlyShowingAdUnitId);
        if (!TextUtils.isEmpty(serverCompletionUrl)) {
            postToInstance(new Runnable() { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.13
                @Override // java.lang.Runnable
                public void run() {
                    String rewardAmount;
                    MoPubReward reward = MoPubRewardedVideoManager.sInstance.mRewardedAdData.getMoPubReward(currentlyShowingAdUnitId);
                    String rewardName = reward == null ? "" : reward.getLabel();
                    if (reward == null) {
                        rewardAmount = Integer.toString(0);
                    } else {
                        rewardAmount = Integer.toString(reward.getAmount());
                    }
                    RewardedVideoCompletionRequestHandler.makeRewardedVideoCompletionRequest(MoPubRewardedVideoManager.sInstance.mContext, serverCompletionUrl, MoPubRewardedVideoManager.sInstance.mRewardedAdData.getCustomerId(), rewardName, rewardAmount);
                }
            });
        }
    }

    private static <T extends CustomEventRewardedAd> void rewardOnClient(@NonNull final Class<T> customEventClass, final String thirdPartyId, @NonNull final MoPubReward moPubReward, final String currentlyShowingAdUnitId) {
        postToInstance(new Runnable() { // from class: com.mopub.mobileads.MoPubRewardedVideoManager.14
            @Override // java.lang.Runnable
            public void run() {
                MoPubReward chosenReward = MoPubRewardedVideoManager.chooseReward(MoPubRewardedVideoManager.sInstance.mRewardedAdData.getLastShownMoPubReward(customEventClass), moPubReward);
                Set<String> rewardedIds = new HashSet<>();
                if (TextUtils.isEmpty(currentlyShowingAdUnitId)) {
                    Set<String> moPubIds = MoPubRewardedVideoManager.sInstance.mRewardedAdData.getMoPubIdsForAdNetwork(customEventClass, thirdPartyId);
                    rewardedIds.addAll(moPubIds);
                } else {
                    rewardedIds.add(currentlyShowingAdUnitId);
                }
                if (MoPubRewardedVideoManager.sInstance.mVideoListener != null) {
                    MoPubRewardedVideoManager.sInstance.mVideoListener.onRewardedVideoCompleted(rewardedIds, chosenReward);
                }
            }
        });
    }

    @VisibleForTesting
    static MoPubReward chooseReward(@Nullable MoPubReward moPubReward, @NonNull MoPubReward networkReward) {
        if (!networkReward.isSuccessful()) {
            return networkReward;
        }
        if (moPubReward == null) {
            moPubReward = networkReward;
        }
        return moPubReward;
    }

    private static void postToInstance(@NonNull Runnable runnable) {
        if (sInstance != null) {
            sInstance.mCallbackHandler.post(runnable);
        }
    }

    private static void logErrorNotInitialized() {
        MoPubLog.e("MoPub rewarded ad was not initialized. You must call MoPub.initializeRewardedVideo() before loading or attempting to play rewarded ads.");
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static abstract class ForEachMoPubIdRunnable implements Runnable {

        @NonNull
        private final Class<? extends CustomEventRewardedAd> mCustomEventClass;

        @NonNull
        private final String mThirdPartyId;

        protected abstract void forEach(@NonNull String str);

        ForEachMoPubIdRunnable(@NonNull Class<? extends CustomEventRewardedAd> customEventClass, @NonNull String thirdPartyId) {
            Preconditions.checkNotNull(customEventClass);
            Preconditions.checkNotNull(thirdPartyId);
            this.mCustomEventClass = customEventClass;
            this.mThirdPartyId = thirdPartyId;
        }

        @Override // java.lang.Runnable
        public void run() {
            Set<String> moPubIds = MoPubRewardedVideoManager.sInstance.mRewardedAdData.getMoPubIdsForAdNetwork(this.mCustomEventClass, this.mThirdPartyId);
            for (String moPubId : moPubIds) {
                forEach(moPubId);
            }
        }
    }

    @Nullable
    @VisibleForTesting
    @Deprecated
    static RewardedAdData getRewardedAdData() {
        if (sInstance != null) {
            return sInstance.mRewardedAdData;
        }
        return null;
    }

    @Nullable
    @VisibleForTesting
    @Deprecated
    static AdRequestStatusMapping getAdRequestStatusMapping() {
        if (sInstance != null) {
            return sInstance.mAdRequestStatus;
        }
        return null;
    }
}
