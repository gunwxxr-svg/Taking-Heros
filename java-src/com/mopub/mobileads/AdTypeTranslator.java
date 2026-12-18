package com.mopub.mobileads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.mopub.common.AdFormat;
import com.mopub.common.AdType;
import com.mopub.common.util.ResponseHeader;
import com.mopub.network.HeaderUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AdTypeTranslator {
    public static final String BANNER_SUFFIX = "_banner";
    public static final String INTERSTITIAL_SUFFIX = "_interstitial";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
    public static final class CustomEventType {
        private static final /* synthetic */ CustomEventType[] $VALUES = null;
        public static final CustomEventType GOOGLE_PLAY_SERVICES_BANNER = null;
        public static final CustomEventType GOOGLE_PLAY_SERVICES_INTERSTITIAL = null;
        public static final CustomEventType HTML_BANNER = null;
        public static final CustomEventType HTML_INTERSTITIAL = null;
        public static final CustomEventType MILLENNIAL_BANNER = null;
        public static final CustomEventType MILLENNIAL_INTERSTITIAL = null;
        public static final CustomEventType MOPUB_NATIVE = null;
        public static final CustomEventType MOPUB_REWARDED_PLAYABLE = null;
        public static final CustomEventType MOPUB_REWARDED_VIDEO = null;
        public static final CustomEventType MOPUB_VIDEO_NATIVE = null;
        public static final CustomEventType MRAID_BANNER = null;
        public static final CustomEventType MRAID_INTERSTITIAL = null;
        public static final CustomEventType UNSPECIFIED = null;
        public static final CustomEventType VAST_VIDEO_INTERSTITIAL = null;

        @Nullable
        private final String mClassName;
        private final boolean mIsMoPubSpecific;

        @NonNull
        private final String mKey;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/AdTypeTranslator$CustomEventType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/AdTypeTranslator$CustomEventType;-><clinit>()V");
            safedk_AdTypeTranslator$CustomEventType_clinit_49108903fe266f5e7e55680a77c47459();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/AdTypeTranslator$CustomEventType;-><clinit>()V");
        }

        public static CustomEventType valueOf(String name) {
            return (CustomEventType) Enum.valueOf(CustomEventType.class, name);
        }

        public static CustomEventType[] values() {
            return (CustomEventType[]) $VALUES.clone();
        }

        static void safedk_AdTypeTranslator$CustomEventType_clinit_49108903fe266f5e7e55680a77c47459() {
            GOOGLE_PLAY_SERVICES_BANNER = new CustomEventType("GOOGLE_PLAY_SERVICES_BANNER", 0, "admob_native_banner", "com.mopub.mobileads.GooglePlayServicesBanner", false);
            GOOGLE_PLAY_SERVICES_INTERSTITIAL = new CustomEventType("GOOGLE_PLAY_SERVICES_INTERSTITIAL", 1, "admob_full_interstitial", "com.mopub.mobileads.GooglePlayServicesInterstitial", false);
            MILLENNIAL_BANNER = new CustomEventType("MILLENNIAL_BANNER", 2, "millennial_native_banner", "com.mopub.mobileads.MillennialBanner", false);
            MILLENNIAL_INTERSTITIAL = new CustomEventType("MILLENNIAL_INTERSTITIAL", 3, "millennial_full_interstitial", "com.mopub.mobileads.MillennialInterstitial", false);
            MRAID_BANNER = new CustomEventType("MRAID_BANNER", 4, "mraid_banner", "com.mopub.mraid.MraidBanner", true);
            MRAID_INTERSTITIAL = new CustomEventType("MRAID_INTERSTITIAL", 5, "mraid_interstitial", "com.mopub.mraid.MraidInterstitial", true);
            HTML_BANNER = new CustomEventType("HTML_BANNER", 6, "html_banner", "com.mopub.mobileads.HtmlBanner", true);
            HTML_INTERSTITIAL = new CustomEventType("HTML_INTERSTITIAL", 7, "html_interstitial", "com.mopub.mobileads.HtmlInterstitial", true);
            VAST_VIDEO_INTERSTITIAL = new CustomEventType("VAST_VIDEO_INTERSTITIAL", 8, "vast_interstitial", "com.mopub.mobileads.VastVideoInterstitial", true);
            MOPUB_NATIVE = new CustomEventType("MOPUB_NATIVE", 9, "mopub_native", "com.mopub.nativeads.MoPubCustomEventNative", true);
            MOPUB_VIDEO_NATIVE = new CustomEventType("MOPUB_VIDEO_NATIVE", 10, "mopub_video_native", "com.mopub.nativeads.MoPubCustomEventVideoNative", true);
            MOPUB_REWARDED_VIDEO = new CustomEventType("MOPUB_REWARDED_VIDEO", 11, AdType.REWARDED_VIDEO, "com.mopub.mobileads.MoPubRewardedVideo", true);
            MOPUB_REWARDED_PLAYABLE = new CustomEventType("MOPUB_REWARDED_PLAYABLE", 12, AdType.REWARDED_PLAYABLE, "com.mopub.mobileads.MoPubRewardedPlayable", true);
            UNSPECIFIED = new CustomEventType("UNSPECIFIED", 13, "", null, false);
            $VALUES = new CustomEventType[]{GOOGLE_PLAY_SERVICES_BANNER, GOOGLE_PLAY_SERVICES_INTERSTITIAL, MILLENNIAL_BANNER, MILLENNIAL_INTERSTITIAL, MRAID_BANNER, MRAID_INTERSTITIAL, HTML_BANNER, HTML_INTERSTITIAL, VAST_VIDEO_INTERSTITIAL, MOPUB_NATIVE, MOPUB_VIDEO_NATIVE, MOPUB_REWARDED_VIDEO, MOPUB_REWARDED_PLAYABLE, UNSPECIFIED};
        }

        private CustomEventType(String str, int i, String key, String className, boolean isMoPubSpecific) {
            super(str, i);
            this.mKey = key;
            this.mClassName = className;
            this.mIsMoPubSpecific = isMoPubSpecific;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static CustomEventType fromString(@Nullable String key) {
            for (CustomEventType customEventType : values()) {
                if (customEventType.mKey.equals(key)) {
                    return customEventType;
                }
            }
            return UNSPECIFIED;
        }

        private static CustomEventType fromClassName(@Nullable String className) {
            for (CustomEventType customEventType : values()) {
                if (customEventType.mClassName != null && customEventType.mClassName.equals(className)) {
                    return customEventType;
                }
            }
            return UNSPECIFIED;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mClassName;
        }

        public static boolean isMoPubSpecific(@Nullable String className) {
            return fromClassName(className).mIsMoPubSpecific;
        }
    }

    static String getAdNetworkType(String adType, String fullAdType) {
        String adNetworkType = "interstitial".equals(adType) ? fullAdType : adType;
        return adNetworkType != null ? adNetworkType : "unknown";
    }

    public static String getCustomEventName(@NonNull AdFormat adFormat, @NonNull String adType, @Nullable String fullAdType, @NonNull Map<String, String> headers) {
        if (AdType.CUSTOM.equalsIgnoreCase(adType)) {
            return HeaderUtils.extractHeader(headers, ResponseHeader.CUSTOM_EVENT_NAME);
        }
        if (AdType.STATIC_NATIVE.equalsIgnoreCase(adType)) {
            return CustomEventType.MOPUB_NATIVE.toString();
        }
        if (AdType.VIDEO_NATIVE.equalsIgnoreCase(adType)) {
            return CustomEventType.MOPUB_VIDEO_NATIVE.toString();
        }
        if (AdType.REWARDED_VIDEO.equalsIgnoreCase(adType)) {
            return CustomEventType.MOPUB_REWARDED_VIDEO.toString();
        }
        if (AdType.REWARDED_PLAYABLE.equalsIgnoreCase(adType)) {
            return CustomEventType.MOPUB_REWARDED_PLAYABLE.toString();
        }
        if ("html".equalsIgnoreCase(adType) || "mraid".equalsIgnoreCase(adType)) {
            return (AdFormat.INTERSTITIAL.equals(adFormat) ? CustomEventType.fromString(adType + INTERSTITIAL_SUFFIX) : CustomEventType.fromString(adType + BANNER_SUFFIX)).toString();
        }
        return "interstitial".equalsIgnoreCase(adType) ? CustomEventType.fromString(fullAdType + INTERSTITIAL_SUFFIX).toString() : CustomEventType.fromString(adType + BANNER_SUFFIX).toString();
    }
}
