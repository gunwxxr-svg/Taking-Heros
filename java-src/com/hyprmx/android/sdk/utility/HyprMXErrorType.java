package com.hyprmx.android.sdk.utility;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class HyprMXErrorType {
    public static final HyprMXErrorType HYPRErrorTypeControlNotAvailable = null;
    public static final HyprMXErrorType HYPRErrorTypeFailureToLoad = null;
    public static final HyprMXErrorType HYPRErrorTypeFailureToLoadImage = null;
    public static final HyprMXErrorType HYPRErrorTypeJSONParsingFailure = null;
    public static final HyprMXErrorType HYPRErrorTypeLocationNotFound = null;
    public static final HyprMXErrorType HYPRErrorTypeMissingImageParameterError = null;
    public static final HyprMXErrorType HYPRErrorTypeNotConnected = null;
    public static final HyprMXErrorType HYPRErrorTypeParsingStatusFailedWithNoData = null;
    public static final HyprMXErrorType HYPRErrorTypePostOfferQuestionsNotSupported = null;
    public static final HyprMXErrorType HYPRErrorTypeSDKInternalError = null;
    public static final HyprMXErrorType HYPRErrorTypeShouldNeverHappen = null;
    public static final HyprMXErrorType HYPRErrorTypeSystemError = null;
    public static final HyprMXErrorType HYPRErrorTypeThreadError = null;
    public static final HyprMXErrorType HYPRErrorTypeUnspecified = null;
    public static final HyprMXErrorType HYPRErrorTypeUserOptedOutOfSplashView = null;
    public static final HyprMXErrorType HYPRErrorTypeVastAssetDownloadError = null;
    public static final HyprMXErrorType HYPRErrorTypeVastCachingAssetError = null;
    public static final HyprMXErrorType HYPRErrorTypeVastCachingVastTagError = null;
    public static final HyprMXErrorType HYPRErrorTypeVastDownloadingVastTagError = null;
    public static final HyprMXErrorType HYPRErrorTypeVastParsingVastTagError = null;
    public static final HyprMXErrorType HYPRErrorTypeVastPlayerError = null;
    public static final HyprMXErrorType HYPRErrorTypeVastPreloadResponseError = null;
    public static final HyprMXErrorType HYPRErrorTypeWebTrafficEmptyResponse = null;
    private static final /* synthetic */ HyprMXErrorType[] b = null;
    private final String a;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/HyprMXErrorType;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/HyprMXErrorType;-><clinit>()V");
        safedk_HyprMXErrorType_clinit_7b6c70f65d62384e71803d70e9e39486();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/HyprMXErrorType;-><clinit>()V");
    }

    public static HyprMXErrorType valueOf(String name) {
        return (HyprMXErrorType) Enum.valueOf(HyprMXErrorType.class, name);
    }

    public static HyprMXErrorType[] values() {
        return (HyprMXErrorType[]) b.clone();
    }

    static void safedk_HyprMXErrorType_clinit_7b6c70f65d62384e71803d70e9e39486() {
        HYPRErrorTypeSystemError = new HyprMXErrorType("HYPRErrorTypeSystemError", 0, "System Error");
        HYPRErrorTypeNotConnected = new HyprMXErrorType("HYPRErrorTypeNotConnected", 1, "Device is not connected to the internet");
        HYPRErrorTypeFailureToLoad = new HyprMXErrorType("HYPRErrorTypeFailureToLoad", 2, "Could not load from the API");
        HYPRErrorTypeFailureToLoadImage = new HyprMXErrorType("HYPRErrorTypeFailureToLoadImage", 3, "Could not load image from the specified URL");
        HYPRErrorTypeMissingImageParameterError = new HyprMXErrorType("HYPRErrorTypeMissingImageParameterError", 4, "Image URL is required to download an image");
        HYPRErrorTypeUserOptedOutOfSplashView = new HyprMXErrorType("HYPRErrorTypeUserOptedOutOfSplashView", 5, "User has opted out of splashscreens");
        HYPRErrorTypeControlNotAvailable = new HyprMXErrorType("HYPRErrorTypeControlNotAvailable", 6, "Control being requested is not available");
        HYPRErrorTypeVastAssetDownloadError = new HyprMXErrorType("HYPRErrorTypeVastAssetDownloadError", 7, "Error while downloading VAST asset");
        HYPRErrorTypeVastPreloadResponseError = new HyprMXErrorType("HYPRErrorTypeVastPreloadResponseError", 8, "Error while reading preload response");
        HYPRErrorTypeVastDownloadingVastTagError = new HyprMXErrorType("HYPRErrorTypeVastDownloadingVastTagError", 9, "Error while downloading VAST tag");
        HYPRErrorTypeVastParsingVastTagError = new HyprMXErrorType("HYPRErrorTypeVastParsingVastTagError", 10, "Error while parsing VAST tag");
        HYPRErrorTypeVastCachingVastTagError = new HyprMXErrorType("HYPRErrorTypeVastCachingVastTagError", 11, "Error while caching VAST tag");
        HYPRErrorTypeVastCachingAssetError = new HyprMXErrorType("HYPRErrorTypeVastCachingAssetError", 12, "Error while caching VAST asset");
        HYPRErrorTypeVastPlayerError = new HyprMXErrorType("HYPRErrorTypeVastPlayerError", 13, "Error occurred while playing a VAST video");
        HYPRErrorTypeUnspecified = new HyprMXErrorType("HYPRErrorTypeUnspecified", 14, "Unspecified Error Type");
        HYPRErrorTypeLocationNotFound = new HyprMXErrorType("HYPRErrorTypeLocationNotFound", 15, "Location could not be identified");
        HYPRErrorTypeThreadError = new HyprMXErrorType("HYPRErrorTypeThreadError", 16, "Threading Error");
        HYPRErrorTypeSDKInternalError = new HyprMXErrorType("HYPRErrorTypeSDKInternalError", 17, "SDK Internal Error");
        HYPRErrorTypePostOfferQuestionsNotSupported = new HyprMXErrorType("HYPRErrorTypePostOfferQuestionsNotSupported", 18, "Post Offer Questions are not supported by the Android SDK");
        HYPRErrorTypeJSONParsingFailure = new HyprMXErrorType("HYPRErrorTypeJSONParsingFailure", 19, "There was an error parsing the JSON object");
        HYPRErrorTypeParsingStatusFailedWithNoData = new HyprMXErrorType("HYPRErrorTypeParsingStatusFailedWithNoData", 20, "VAST Parser's success status was failed and NSData length reported as zero");
        HYPRErrorTypeWebTrafficEmptyResponse = new HyprMXErrorType("HYPRErrorTypeWebTrafficEmptyResponse", 21, "WebTraffic offer contents JSON String returned empty");
        HYPRErrorTypeShouldNeverHappen = new HyprMXErrorType("HYPRErrorTypeShouldNeverHappen", 22, "This should NEVER happen.");
        b = new HyprMXErrorType[]{HYPRErrorTypeSystemError, HYPRErrorTypeNotConnected, HYPRErrorTypeFailureToLoad, HYPRErrorTypeFailureToLoadImage, HYPRErrorTypeMissingImageParameterError, HYPRErrorTypeUserOptedOutOfSplashView, HYPRErrorTypeControlNotAvailable, HYPRErrorTypeVastAssetDownloadError, HYPRErrorTypeVastPreloadResponseError, HYPRErrorTypeVastDownloadingVastTagError, HYPRErrorTypeVastParsingVastTagError, HYPRErrorTypeVastCachingVastTagError, HYPRErrorTypeVastCachingAssetError, HYPRErrorTypeVastPlayerError, HYPRErrorTypeUnspecified, HYPRErrorTypeLocationNotFound, HYPRErrorTypeThreadError, HYPRErrorTypeSDKInternalError, HYPRErrorTypePostOfferQuestionsNotSupported, HYPRErrorTypeJSONParsingFailure, HYPRErrorTypeParsingStatusFailedWithNoData, HYPRErrorTypeWebTrafficEmptyResponse, HYPRErrorTypeShouldNeverHappen};
    }

    private HyprMXErrorType(String str, int i, String errorType) {
        super(str, i);
        this.a = errorType;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
