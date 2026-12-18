package com.soomla.traceback;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class Advertising {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class AdType {
        public static final AdType APP_WALL = null;
        public static final AdType BANNER = null;
        public static final AdType EXTERNAL = null;
        public static final AdType INTERSTITIAL = null;
        public static final AdType NATIVE = null;
        public static final AdType NATIVE_HTML = null;
        public static final AdType OFFER_WALL = null;
        public static final AdType REWARDED = null;
        public static final AdType REWARDED_VIDEO = null;
        public static final AdType RICH_MEDIA = null;
        public static final AdType UNKNOWN = null;
        public static final AdType VIDEO = null;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static final /* synthetic */ AdType[] f680 = null;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private final int f681;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/Advertising$AdType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/Advertising$AdType;-><clinit>()V");
            safedk_Advertising$AdType_clinit_fbffe08d5a11608adc4fa7d5aa7450fc();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/Advertising$AdType;-><clinit>()V");
        }

        public static AdType valueOf(String str) {
            return (AdType) Enum.valueOf(AdType.class, str);
        }

        public static AdType[] values() {
            return (AdType[]) f680.clone();
        }

        static void safedk_Advertising$AdType_clinit_fbffe08d5a11608adc4fa7d5aa7450fc() {
            UNKNOWN = new AdType("UNKNOWN", 0, -1);
            RICH_MEDIA = new AdType("RICH_MEDIA", 1, 0);
            INTERSTITIAL = new AdType("INTERSTITIAL", 2, 1);
            APP_WALL = new AdType("APP_WALL", 3, 2);
            VIDEO = new AdType("VIDEO", 4, 3);
            REWARDED_VIDEO = new AdType("REWARDED_VIDEO", 5, 4);
            NATIVE = new AdType("NATIVE", 6, 5);
            BANNER = new AdType("BANNER", 7, 6);
            OFFER_WALL = new AdType("OFFER_WALL", 8, 7);
            NATIVE_HTML = new AdType("NATIVE_HTML", 9, 8);
            EXTERNAL = new AdType("EXTERNAL", 10, 9);
            REWARDED = new AdType("REWARDED", 11, 10);
            f680 = new AdType[]{UNKNOWN, RICH_MEDIA, INTERSTITIAL, APP_WALL, VIDEO, REWARDED_VIDEO, NATIVE, BANNER, OFFER_WALL, NATIVE_HTML, EXTERNAL, REWARDED};
        }

        private AdType(String str, int i, int i2) {
            super(str, i);
            this.f681 = i2;
        }

        public static AdType fromInt(int i) {
            switch (i) {
                case -1:
                    return UNKNOWN;
                case 0:
                    return RICH_MEDIA;
                case 1:
                    return INTERSTITIAL;
                case 2:
                    return APP_WALL;
                case 3:
                    return VIDEO;
                case 4:
                    return REWARDED_VIDEO;
                case 5:
                    return NATIVE;
                case 6:
                    return BANNER;
                case 7:
                    return OFFER_WALL;
                case 8:
                    return NATIVE_HTML;
                case 9:
                    return EXTERNAL;
                default:
                    return null;
            }
        }

        public final int getValue() {
            return this.f681;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class AdvertiserIdType {
        public static final AdvertiserIdType AMAZON_ID = null;
        public static final AdvertiserIdType APP_NAME = null;
        public static final AdvertiserIdType DOMAIN = null;
        public static final AdvertiserIdType ITUNES_ID = null;
        public static final AdvertiserIdType PACKAGE_NAME = null;
        public static final AdvertiserIdType UNKNOWN = null;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static final /* synthetic */ AdvertiserIdType[] f682 = null;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private final int f683;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/Advertising$AdvertiserIdType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/Advertising$AdvertiserIdType;-><clinit>()V");
            safedk_Advertising$AdvertiserIdType_clinit_d443caa880fe5d0a19c991e6203be2b5();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/Advertising$AdvertiserIdType;-><clinit>()V");
        }

        public static AdvertiserIdType valueOf(String str) {
            return (AdvertiserIdType) Enum.valueOf(AdvertiserIdType.class, str);
        }

        public static AdvertiserIdType[] values() {
            return (AdvertiserIdType[]) f682.clone();
        }

        static void safedk_Advertising$AdvertiserIdType_clinit_d443caa880fe5d0a19c991e6203be2b5() {
            UNKNOWN = new AdvertiserIdType("UNKNOWN", 0, -1);
            DOMAIN = new AdvertiserIdType("DOMAIN", 1, 0);
            PACKAGE_NAME = new AdvertiserIdType("PACKAGE_NAME", 2, 1);
            AMAZON_ID = new AdvertiserIdType("AMAZON_ID", 3, 2);
            ITUNES_ID = new AdvertiserIdType("ITUNES_ID", 4, 3);
            APP_NAME = new AdvertiserIdType("APP_NAME", 5, 4);
            f682 = new AdvertiserIdType[]{UNKNOWN, DOMAIN, PACKAGE_NAME, AMAZON_ID, ITUNES_ID, APP_NAME};
        }

        private AdvertiserIdType(String str, int i, int i2) {
            super(str, i);
            this.f683 = i2;
        }

        public static AdvertiserIdType fromInt(int i) {
            switch (i) {
                case -1:
                    return UNKNOWN;
                case 0:
                    return DOMAIN;
                case 1:
                    return PACKAGE_NAME;
                case 2:
                    return AMAZON_ID;
                case 3:
                    return ITUNES_ID;
                case 4:
                    return APP_NAME;
                default:
                    return null;
            }
        }

        public final int getValue() {
            return this.f683;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class CreativeType {
        public static final CreativeType HTML = null;
        public static final CreativeType IMAGE = null;
        public static final CreativeType PLAYABLE = null;
        public static final CreativeType STATIC = null;
        public static final CreativeType UNKNOWN = null;
        public static final CreativeType VIDEO = null;
        public static final CreativeType WEBPAGE = null;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static final /* synthetic */ CreativeType[] f684 = null;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private final int f685;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/Advertising$CreativeType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/Advertising$CreativeType;-><clinit>()V");
            safedk_Advertising$CreativeType_clinit_3a46611c8d968ece3fdd6a4295e6f741();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/Advertising$CreativeType;-><clinit>()V");
        }

        public static CreativeType valueOf(String str) {
            return (CreativeType) Enum.valueOf(CreativeType.class, str);
        }

        public static CreativeType[] values() {
            return (CreativeType[]) f684.clone();
        }

        static void safedk_Advertising$CreativeType_clinit_3a46611c8d968ece3fdd6a4295e6f741() {
            UNKNOWN = new CreativeType("UNKNOWN", 0, -1);
            IMAGE = new CreativeType("IMAGE", 1, 0);
            HTML = new CreativeType("HTML", 2, 1);
            VIDEO = new CreativeType("VIDEO", 3, 2);
            PLAYABLE = new CreativeType("PLAYABLE", 4, 3);
            WEBPAGE = new CreativeType("WEBPAGE", 5, 4);
            STATIC = new CreativeType("STATIC", 6, 5);
            f684 = new CreativeType[]{UNKNOWN, IMAGE, HTML, VIDEO, PLAYABLE, WEBPAGE, STATIC};
        }

        private CreativeType(String str, int i, int i2) {
            super(str, i);
            this.f685 = i2;
        }

        public static CreativeType fromInt(int i) {
            switch (i) {
                case -1:
                    return UNKNOWN;
                case 0:
                    return IMAGE;
                case 1:
                    return HTML;
                case 2:
                    return VIDEO;
                case 3:
                    return PLAYABLE;
                case 4:
                    return WEBPAGE;
                case 5:
                    return STATIC;
                default:
                    return null;
            }
        }

        public final int getValue() {
            return this.f685;
        }
    }
}
