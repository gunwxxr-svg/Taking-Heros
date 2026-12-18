package com.facebook.ads;

import android.content.Context;
import com.chartboost.sdk.CBLocation;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class AdSettings {
    public static final boolean DEBUG = false;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class IntegrationErrorMode {
        public static final IntegrationErrorMode INTEGRATION_ERROR_CALLBACK_MODE = null;
        public static final IntegrationErrorMode INTEGRATION_ERROR_CRASH_DEBUG_MODE = null;
        private static final /* synthetic */ IntegrationErrorMode[] a = null;
        public static final long serialVersionUID = 1;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdSettings$IntegrationErrorMode;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSettings$IntegrationErrorMode;-><clinit>()V");
            safedk_AdSettings$IntegrationErrorMode_clinit_c50c64b76aa17da6be5fb3d9e813f853();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdSettings$IntegrationErrorMode;-><clinit>()V");
        }

        private IntegrationErrorMode(String str, int i) {
            super(str, i);
        }

        static void safedk_AdSettings$IntegrationErrorMode_clinit_c50c64b76aa17da6be5fb3d9e813f853() {
            INTEGRATION_ERROR_CRASH_DEBUG_MODE = new IntegrationErrorMode("INTEGRATION_ERROR_CRASH_DEBUG_MODE", 0);
            INTEGRATION_ERROR_CALLBACK_MODE = new IntegrationErrorMode("INTEGRATION_ERROR_CALLBACK_MODE", 1);
            a = new IntegrationErrorMode[]{INTEGRATION_ERROR_CRASH_DEBUG_MODE, INTEGRATION_ERROR_CALLBACK_MODE};
        }

        public static IntegrationErrorMode valueOf(String str) {
            return (IntegrationErrorMode) Enum.valueOf(IntegrationErrorMode.class, str);
        }

        public static IntegrationErrorMode[] values() {
            return (IntegrationErrorMode[]) a.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class MultiprocessSupportMode {
        public static final MultiprocessSupportMode MULTIPROCESS_SUPPORT_MODE_AUTO = null;
        public static final MultiprocessSupportMode MULTIPROCESS_SUPPORT_MODE_OFF = null;
        private static final /* synthetic */ MultiprocessSupportMode[] a = null;
        public static final long serialVersionUID = 1;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdSettings$MultiprocessSupportMode;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSettings$MultiprocessSupportMode;-><clinit>()V");
            safedk_AdSettings$MultiprocessSupportMode_clinit_a04ed5eedf0f1fab329fecc273b47f3b();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdSettings$MultiprocessSupportMode;-><clinit>()V");
        }

        private MultiprocessSupportMode(String str, int i) {
            super(str, i);
        }

        static void safedk_AdSettings$MultiprocessSupportMode_clinit_a04ed5eedf0f1fab329fecc273b47f3b() {
            MULTIPROCESS_SUPPORT_MODE_AUTO = new MultiprocessSupportMode("MULTIPROCESS_SUPPORT_MODE_AUTO", 0);
            MULTIPROCESS_SUPPORT_MODE_OFF = new MultiprocessSupportMode("MULTIPROCESS_SUPPORT_MODE_OFF", 1);
            a = new MultiprocessSupportMode[]{MULTIPROCESS_SUPPORT_MODE_AUTO, MULTIPROCESS_SUPPORT_MODE_OFF};
        }

        public static MultiprocessSupportMode valueOf(String str) {
            return (MultiprocessSupportMode) Enum.valueOf(MultiprocessSupportMode.class, str);
        }

        public static MultiprocessSupportMode[] values() {
            return (MultiprocessSupportMode[]) a.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class TestAdType implements Serializable {
        public static final TestAdType CAROUSEL_IMG_SQUARE_APP_INSTALL = null;
        public static final TestAdType CAROUSEL_IMG_SQUARE_LINK = null;
        public static final TestAdType DEFAULT = null;
        public static final TestAdType IMG_16_9_APP_INSTALL = null;
        public static final TestAdType IMG_16_9_LINK = null;
        public static final TestAdType VIDEO_HD_16_9_15S_APP_INSTALL = null;
        public static final TestAdType VIDEO_HD_16_9_15S_LINK = null;
        public static final TestAdType VIDEO_HD_16_9_46S_APP_INSTALL = null;
        public static final TestAdType VIDEO_HD_16_9_46S_LINK = null;
        public static final TestAdType VIDEO_HD_9_16_39S_APP_INSTALL = null;
        public static final TestAdType VIDEO_HD_9_16_39S_LINK = null;
        private static final /* synthetic */ TestAdType[] c = null;
        public static final long serialVersionUID = 1;
        private final String a;
        private final String b;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdSettings$TestAdType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdSettings$TestAdType;-><clinit>()V");
            safedk_AdSettings$TestAdType_clinit_ab817341488755cb3e00dc898da70404();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdSettings$TestAdType;-><clinit>()V");
        }

        private TestAdType(String str, int i, String str2, String str3) {
            super(str, i);
            this.a = str2;
            this.b = str3;
        }

        static void safedk_AdSettings$TestAdType_clinit_ab817341488755cb3e00dc898da70404() {
            DEFAULT = new TestAdType(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, CBLocation.LOCATION_DEFAULT);
            IMG_16_9_APP_INSTALL = new TestAdType("IMG_16_9_APP_INSTALL", 1, "IMG_16_9_APP_INSTALL", "Image App install");
            IMG_16_9_LINK = new TestAdType("IMG_16_9_LINK", 2, "IMG_16_9_LINK", "Image link");
            VIDEO_HD_16_9_46S_APP_INSTALL = new TestAdType("VIDEO_HD_16_9_46S_APP_INSTALL", 3, "VID_HD_16_9_46S_APP_INSTALL", "Video 46 sec App install");
            VIDEO_HD_16_9_46S_LINK = new TestAdType("VIDEO_HD_16_9_46S_LINK", 4, "VID_HD_16_9_46S_LINK", "Video 46 sec link");
            VIDEO_HD_16_9_15S_APP_INSTALL = new TestAdType("VIDEO_HD_16_9_15S_APP_INSTALL", 5, "VID_HD_16_9_15S_APP_INSTALL", "Video 15 sec App install");
            VIDEO_HD_16_9_15S_LINK = new TestAdType("VIDEO_HD_16_9_15S_LINK", 6, "VID_HD_16_9_15S_LINK", "Video 15 sec link");
            VIDEO_HD_9_16_39S_APP_INSTALL = new TestAdType("VIDEO_HD_9_16_39S_APP_INSTALL", 7, "VID_HD_9_16_39S_APP_INSTALL", "Video 39 sec App install");
            VIDEO_HD_9_16_39S_LINK = new TestAdType("VIDEO_HD_9_16_39S_LINK", 8, "VID_HD_9_16_39S_LINK", "Video 39 sec link");
            CAROUSEL_IMG_SQUARE_APP_INSTALL = new TestAdType("CAROUSEL_IMG_SQUARE_APP_INSTALL", 9, "CAROUSEL_IMG_SQUARE_APP_INSTALL", "Carousel App install");
            CAROUSEL_IMG_SQUARE_LINK = new TestAdType("CAROUSEL_IMG_SQUARE_LINK", 10, "CAROUSEL_IMG_SQUARE_LINK", "Carousel link");
            c = new TestAdType[]{DEFAULT, IMG_16_9_APP_INSTALL, IMG_16_9_LINK, VIDEO_HD_16_9_46S_APP_INSTALL, VIDEO_HD_16_9_46S_LINK, VIDEO_HD_16_9_15S_APP_INSTALL, VIDEO_HD_16_9_15S_LINK, VIDEO_HD_9_16_39S_APP_INSTALL, VIDEO_HD_9_16_39S_LINK, CAROUSEL_IMG_SQUARE_APP_INSTALL, CAROUSEL_IMG_SQUARE_LINK};
        }

        public static TestAdType valueOf(String str) {
            return (TestAdType) Enum.valueOf(TestAdType.class, str);
        }

        public static TestAdType[] values() {
            return (TestAdType[]) c.clone();
        }

        public String getAdTypeString() {
            return this.a;
        }

        public String getHumanReadable() {
            return this.b;
        }
    }

    public static void addTestDevice(String str) {
        AdInternalSettings.addTestDevice(str);
    }

    public static void addTestDevices(Collection<String> collection) {
        AdInternalSettings.addTestDevices(collection);
    }

    public static void clearTestDevices() {
        AdInternalSettings.clearTestDevices();
    }

    public static String getMediationService() {
        return AdInternalSettings.getMediationService();
    }

    public static TestAdType getTestAdType() {
        Serializable serializable = AdInternalSettings.a.getSerializable("TEST_AD_TYPE_KEY");
        if (serializable != null && (serializable instanceof TestAdType)) {
            return (TestAdType) serializable;
        }
        AdInternalSettings.a.putSerializable("TEST_AD_TYPE_KEY", TestAdType.DEFAULT);
        return TestAdType.DEFAULT;
    }

    public static String getUrlPrefix() {
        return AdInternalSettings.getUrlPrefix();
    }

    public static boolean isChildDirected() {
        return AdInternalSettings.a.getBoolean("BOOL_CHILD_DIRECTED_KEY", false);
    }

    public static boolean isTestMode(Context context) {
        return AdInternalSettings.isTestMode(context);
    }

    public static boolean isVideoAutoplay() {
        return AdInternalSettings.isVideoAutoplay();
    }

    public static boolean isVideoAutoplayOnMobile() {
        return AdInternalSettings.isVideoAutoplayOnMobile();
    }

    public static void setDebugBuild(boolean z) {
        AdInternalSettings.setDebugBuild(z);
    }

    public static void setIntegrationErrorMode(IntegrationErrorMode integrationErrorMode) {
        AdInternalSettings.a.putSerializable("SRL_INTEGRATION_ERROR_MODE_KEY", integrationErrorMode);
    }

    public static void setIsChildDirected(boolean z) {
        AdInternalSettings.a.putBoolean("BOOL_CHILD_DIRECTED_KEY", z);
    }

    public static void setMediationService(String str) {
        AdInternalSettings.setMediationService(str);
    }

    public static void setMultiprocessSupportMode(MultiprocessSupportMode multiprocessSupportMode) {
        AdInternalSettings.c = multiprocessSupportMode == MultiprocessSupportMode.MULTIPROCESS_SUPPORT_MODE_OFF;
    }

    public static void setTestAdType(TestAdType testAdType) {
        AdInternalSettings.a.putSerializable("TEST_AD_TYPE_KEY", testAdType);
    }

    public static void setTestMode(boolean z) {
        AdInternalSettings.setTestMode(z);
    }

    public static void setUrlPrefix(String str) {
        AdInternalSettings.setUrlPrefix(str);
    }

    public static void setVideoAutoplay(boolean z) {
        AdInternalSettings.setVideoAutoplay(z);
    }

    public static void setVideoAutoplayOnMobile(boolean z) {
        AdInternalSettings.setVideoAutoplayOnMobile(z);
    }

    public static void setVisibleAnimation(boolean z) {
        AdInternalSettings.setVisibleAnimation(z);
    }
}
