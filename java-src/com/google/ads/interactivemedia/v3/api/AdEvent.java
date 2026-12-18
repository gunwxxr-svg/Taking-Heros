package com.google.ads.interactivemedia.v3.api;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes4.dex */
public interface AdEvent {

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public interface AdEventListener {
        void onAdEvent(AdEvent adEvent);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class AdEventType {
        public static final AdEventType AD_BREAK_ENDED = null;
        public static final AdEventType AD_BREAK_READY = null;
        public static final AdEventType AD_BREAK_STARTED = null;
        public static final AdEventType AD_PROGRESS = null;
        public static final AdEventType ALL_ADS_COMPLETED = null;
        public static final AdEventType CLICKED = null;
        public static final AdEventType COMPLETED = null;
        public static final AdEventType CONTENT_PAUSE_REQUESTED = null;
        public static final AdEventType CONTENT_RESUME_REQUESTED = null;
        public static final AdEventType CUEPOINTS_CHANGED = null;
        public static final AdEventType FIRST_QUARTILE = null;
        public static final AdEventType ICON_TAPPED = null;
        public static final AdEventType LOADED = null;
        public static final AdEventType LOG = null;
        public static final AdEventType MIDPOINT = null;
        public static final AdEventType PAUSED = null;
        public static final AdEventType RESUMED = null;
        public static final AdEventType SKIPPED = null;
        public static final AdEventType STARTED = null;
        public static final AdEventType TAPPED = null;
        public static final AdEventType THIRD_QUARTILE = null;
        private static final /* synthetic */ AdEventType[] a = null;

        static {
            Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;-><clinit>()V");
            safedk_AdEvent$AdEventType_clinit_ee395a948bada0e0b803db307298eed9();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;-><clinit>()V");
        }

        public static AdEventType[] values() {
            return (AdEventType[]) a.clone();
        }

        public static AdEventType valueOf(String str) {
            return (AdEventType) Enum.valueOf(AdEventType.class, str);
        }

        private AdEventType(String str, int i) {
            super(str, i);
        }

        static void safedk_AdEvent$AdEventType_clinit_ee395a948bada0e0b803db307298eed9() {
            ALL_ADS_COMPLETED = new AdEventType("ALL_ADS_COMPLETED", 0);
            CLICKED = new AdEventType("CLICKED", 1);
            COMPLETED = new AdEventType("COMPLETED", 2);
            CUEPOINTS_CHANGED = new AdEventType("CUEPOINTS_CHANGED", 3);
            CONTENT_PAUSE_REQUESTED = new AdEventType("CONTENT_PAUSE_REQUESTED", 4);
            CONTENT_RESUME_REQUESTED = new AdEventType("CONTENT_RESUME_REQUESTED", 5);
            FIRST_QUARTILE = new AdEventType("FIRST_QUARTILE", 6);
            LOG = new AdEventType("LOG", 7);
            AD_BREAK_READY = new AdEventType("AD_BREAK_READY", 8);
            MIDPOINT = new AdEventType("MIDPOINT", 9);
            PAUSED = new AdEventType("PAUSED", 10);
            RESUMED = new AdEventType("RESUMED", 11);
            SKIPPED = new AdEventType("SKIPPED", 12);
            STARTED = new AdEventType("STARTED", 13);
            TAPPED = new AdEventType("TAPPED", 14);
            ICON_TAPPED = new AdEventType("ICON_TAPPED", 15);
            THIRD_QUARTILE = new AdEventType("THIRD_QUARTILE", 16);
            LOADED = new AdEventType("LOADED", 17);
            AD_PROGRESS = new AdEventType("AD_PROGRESS", 18);
            AD_BREAK_STARTED = new AdEventType("AD_BREAK_STARTED", 19);
            AD_BREAK_ENDED = new AdEventType("AD_BREAK_ENDED", 20);
            a = new AdEventType[]{ALL_ADS_COMPLETED, CLICKED, COMPLETED, CUEPOINTS_CHANGED, CONTENT_PAUSE_REQUESTED, CONTENT_RESUME_REQUESTED, FIRST_QUARTILE, LOG, AD_BREAK_READY, MIDPOINT, PAUSED, RESUMED, SKIPPED, STARTED, TAPPED, ICON_TAPPED, THIRD_QUARTILE, LOADED, AD_PROGRESS, AD_BREAK_STARTED, AD_BREAK_ENDED};
        }
    }

    Ad getAd();

    Map<String, String> getAdData();

    AdEventType getType();
}
