package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.integralads.avid.library.adcolony.deferred.AvidDeferredAdSessionListener;
import com.integralads.avid.library.adcolony.session.AvidAdSessionManager;
import com.integralads.avid.library.adcolony.session.AvidDisplayAdSession;
import com.integralads.avid.library.adcolony.session.AvidManagedVideoAdSession;
import com.integralads.avid.library.adcolony.session.AvidVideoAdSession;
import com.integralads.avid.library.adcolony.session.ExternalAvidAdSessionContext;
import com.integralads.avid.library.adcolony.video.AvidVideoPlaybackListener;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class g {
    private AvidDisplayAdSession a;
    private AvidVideoAdSession b;
    private AvidManagedVideoAdSession c;
    private AdColonyCustomMessageListener d;
    private JSONArray e;
    private int f;
    private String g = "";
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;

    public static void safedk_AvidDeferredAdSessionListener_recordReadyEvent_2bbfeda7dbc101630b24cadfdf9fb1cb(AvidDeferredAdSessionListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;->recordReadyEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;->recordReadyEvent()V");
            p0.recordReadyEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;->recordReadyEvent()V");
        }
    }

    public static void safedk_AvidDisplayAdSession_endSession_4e53095e86e90a745f713056ebfba242(AvidDisplayAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->endSession()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->endSession()V");
            p0.endSession();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->endSession()V");
        }
    }

    public static String safedk_AvidDisplayAdSession_getAvidAdSessionId_754eed25ea4678e516468eb4c33f60d9(AvidDisplayAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->getAvidAdSessionId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->getAvidAdSessionId()Ljava/lang/String;");
        String avidAdSessionId = p0.getAvidAdSessionId();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->getAvidAdSessionId()Ljava/lang/String;");
        return avidAdSessionId;
    }

    public static AvidDeferredAdSessionListener safedk_AvidDisplayAdSession_getAvidDeferredAdSessionListener_7c02031f10d067080d8356e72a08cd03(AvidDisplayAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;");
        AvidDeferredAdSessionListener avidDeferredAdSessionListener = p0.getAvidDeferredAdSessionListener();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;");
        return avidDeferredAdSessionListener;
    }

    public static void safedk_AvidDisplayAdSession_registerAdView_1fdf42dd4e8b6cf8097ea06a7c7a66ae(AvidDisplayAdSession p0, View p1, Activity p2) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
            p0.registerAdView(p1, p2);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
        }
    }

    public static void safedk_AvidManagedVideoAdSession_endSession_927e2fcdd222336f390a368c631a2a38(AvidManagedVideoAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->endSession()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->endSession()V");
            p0.endSession();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->endSession()V");
        }
    }

    public static AvidDeferredAdSessionListener safedk_AvidManagedVideoAdSession_getAvidDeferredAdSessionListener_19db336f5ae9d1b09efbcfd0f7549073(AvidManagedVideoAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;");
        AvidDeferredAdSessionListener avidDeferredAdSessionListener = p0.getAvidDeferredAdSessionListener();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;");
        return avidDeferredAdSessionListener;
    }

    public static AvidVideoPlaybackListener safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682(AvidManagedVideoAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidVideoPlaybackListener()Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidVideoPlaybackListener()Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;");
        AvidVideoPlaybackListener avidVideoPlaybackListener = p0.getAvidVideoPlaybackListener();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidVideoPlaybackListener()Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;");
        return avidVideoPlaybackListener;
    }

    public static void safedk_AvidManagedVideoAdSession_registerAdView_6d952f3bbb8aa324db479589eec476f6(AvidManagedVideoAdSession p0, View p1, Activity p2) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
            p0.registerAdView(p1, p2);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
        }
    }

    public static void safedk_AvidVideoAdSession_endSession_302f7e1e6f1a554819a3490509c43cc4(AvidVideoAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->endSession()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->endSession()V");
            p0.endSession();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->endSession()V");
        }
    }

    public static AvidDeferredAdSessionListener safedk_AvidVideoAdSession_getAvidDeferredAdSessionListener_b433b9ae317c55262ef42b134ab647e9(AvidVideoAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;");
        AvidDeferredAdSessionListener avidDeferredAdSessionListener = p0.getAvidDeferredAdSessionListener();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/adcolony/deferred/AvidDeferredAdSessionListener;");
        return avidDeferredAdSessionListener;
    }

    public static void safedk_AvidVideoAdSession_registerAdView_e8d6b2ae62159c408d985367565ae1fa(AvidVideoAdSession p0, View p1, Activity p2) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
            p0.registerAdView(p1, p2);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdClickThruEvent_c3d2a6b7a924a0dbaf91cec5f3ada766(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdClickThruEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdClickThruEvent()V");
            p0.recordAdClickThruEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdClickThruEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdCompleteEvent_12e756531a4d267abf1b9d4afb9a778a(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdCompleteEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdCompleteEvent()V");
            p0.recordAdCompleteEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdCompleteEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdImpressionEvent_b56ce78e7b3d1459e513d62a42e14cd2(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdImpressionEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdImpressionEvent()V");
            p0.recordAdImpressionEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdImpressionEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdLoadedEvent_efe7c333e7ffa5988d3dbd9d300c67f1(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdLoadedEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdLoadedEvent()V");
            p0.recordAdLoadedEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdLoadedEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdPausedEvent_7038afa72929e328e1f8cd01b3594569(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdPausedEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdPausedEvent()V");
            p0.recordAdPausedEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdPausedEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdPlayingEvent_341602697f481a9c932fa9a21802ed36(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdPlayingEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdPlayingEvent()V");
            p0.recordAdPlayingEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdPlayingEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdSkippedEvent_4ca8b71e8f59f8ae67d3262ddfd207a8(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdSkippedEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdSkippedEvent()V");
            p0.recordAdSkippedEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdSkippedEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdStartedEvent_ccebff49fd417e1239d10aef2e83c659(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdStartedEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdStartedEvent()V");
            p0.recordAdStartedEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdStartedEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdStoppedEvent_df79cd0612b13b19f9e3e4b8aa3f27a5(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdStoppedEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdStoppedEvent()V");
            p0.recordAdStoppedEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdStoppedEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdUserCloseEvent_738386d053c8efd8053caf395e71ffe6(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdUserCloseEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdUserCloseEvent()V");
            p0.recordAdUserCloseEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdUserCloseEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVideoFirstQuartileEvent_1e267bafcd586130344087cbe6f281a8(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoFirstQuartileEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoFirstQuartileEvent()V");
            p0.recordAdVideoFirstQuartileEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoFirstQuartileEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVideoMidpointEvent_3ec6f2e24f69d96fc1f1a7b5eef9b987(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoMidpointEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoMidpointEvent()V");
            p0.recordAdVideoMidpointEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoMidpointEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVideoStartEvent_8a10e3a51796eace44cd2670e4ae0841(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoStartEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoStartEvent()V");
            p0.recordAdVideoStartEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoStartEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVideoThirdQuartileEvent_05e4e57c71f2f38939d381eeb22cceb5(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoThirdQuartileEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoThirdQuartileEvent()V");
            p0.recordAdVideoThirdQuartileEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVideoThirdQuartileEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVolumeChangeEvent_f393dd60dbeeb56ba33f11ed06219e3a(AvidVideoPlaybackListener p0, Integer p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVolumeChangeEvent(Ljava/lang/Integer;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVolumeChangeEvent(Ljava/lang/Integer;)V");
            p0.recordAdVolumeChangeEvent(p1);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVolumeChangeEvent(Ljava/lang/Integer;)V");
        }
    }

    g(JSONObject jSONObject) {
        this.f = -1;
        this.f = a(jSONObject);
        this.e = y.g(jSONObject, "js_resources");
    }

    int a(JSONObject jSONObject) {
        if (this.f == -1) {
            this.h = y.c(jSONObject, "ad_unit_type");
            String strB = y.b(jSONObject, "ad_type");
            if (this.h == 0) {
                return 2;
            }
            if (this.h == 1) {
                return !strB.equals("video") ? 1 : 2;
            }
            return strB.equals("video") ? 0 : 1;
        }
        return this.f;
    }

    void a(c cVar) {
        if (!this.k && this.f >= 0) {
            if (this.f == 2) {
                c();
            }
            b(cVar);
            switch (this.f) {
                case 0:
                    safedk_AvidDeferredAdSessionListener_recordReadyEvent_2bbfeda7dbc101630b24cadfdf9fb1cb(safedk_AvidVideoAdSession_getAvidDeferredAdSessionListener_b433b9ae317c55262ef42b134ab647e9(this.b));
                    break;
                case 1:
                    safedk_AvidDeferredAdSessionListener_recordReadyEvent_2bbfeda7dbc101630b24cadfdf9fb1cb(safedk_AvidDisplayAdSession_getAvidDeferredAdSessionListener_7c02031f10d067080d8356e72a08cd03(this.a));
                    break;
                case 2:
                    safedk_AvidDeferredAdSessionListener_recordReadyEvent_2bbfeda7dbc101630b24cadfdf9fb1cb(safedk_AvidManagedVideoAdSession_getAvidDeferredAdSessionListener_19db336f5ae9d1b09efbcfd0f7549073(this.c));
                    break;
            }
            this.k = true;
            a("record_ready");
        }
    }

    void a() {
        switch (d()) {
            case 0:
                safedk_AvidVideoAdSession_endSession_302f7e1e6f1a554819a3490509c43cc4(this.b);
                this.b = null;
                a("end_session");
                break;
            case 1:
                safedk_AvidDisplayAdSession_endSession_4e53095e86e90a745f713056ebfba242(this.a);
                this.a = null;
                a("end_session");
                break;
        }
    }

    void b() {
        final Activity activityC;
        if (this.f >= 0 && (activityC = a.c()) != null) {
            aw.a(new Runnable() { // from class: com.adcolony.sdk.g.1
                public static AvidDisplayAdSession safedk_AvidAdSessionManager_startAvidDisplayAdSession_2b57d85b6ecbc07fd6bebd949d75ec98(Context p0, ExternalAvidAdSessionContext p1) {
                    Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidAdSessionManager;->startAvidDisplayAdSession(Landroid/content/Context;Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;");
                    if (!DexBridge.isSDKEnabled("com.integralads")) {
                        return (AvidDisplayAdSession) DexBridge.generateEmptyObject("Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidAdSessionManager;->startAvidDisplayAdSession(Landroid/content/Context;Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;");
                    AvidDisplayAdSession avidDisplayAdSessionStartAvidDisplayAdSession = AvidAdSessionManager.startAvidDisplayAdSession(p0, p1);
                    startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidAdSessionManager;->startAvidDisplayAdSession(Landroid/content/Context;Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;");
                    return avidDisplayAdSessionStartAvidDisplayAdSession;
                }

                public static AvidManagedVideoAdSession safedk_AvidAdSessionManager_startAvidManagedVideoAdSession_1559445e4876b9d2022071fc59d2a7ba(Context p0, ExternalAvidAdSessionContext p1) {
                    Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidAdSessionManager;->startAvidManagedVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;");
                    if (!DexBridge.isSDKEnabled("com.integralads")) {
                        return (AvidManagedVideoAdSession) DexBridge.generateEmptyObject("Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidAdSessionManager;->startAvidManagedVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;");
                    AvidManagedVideoAdSession avidManagedVideoAdSessionStartAvidManagedVideoAdSession = AvidAdSessionManager.startAvidManagedVideoAdSession(p0, p1);
                    startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidAdSessionManager;->startAvidManagedVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;");
                    return avidManagedVideoAdSessionStartAvidManagedVideoAdSession;
                }

                public static AvidVideoAdSession safedk_AvidAdSessionManager_startAvidVideoAdSession_712cd43fe0d64f40e3405e0e41f224c3(Context p0, ExternalAvidAdSessionContext p1) {
                    Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidAdSessionManager;->startAvidVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;");
                    if (!DexBridge.isSDKEnabled("com.integralads")) {
                        return (AvidVideoAdSession) DexBridge.generateEmptyObject("Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidAdSessionManager;->startAvidVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;");
                    AvidVideoAdSession avidVideoAdSessionStartAvidVideoAdSession = AvidAdSessionManager.startAvidVideoAdSession(p0, p1);
                    startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidAdSessionManager;->startAvidVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/adcolony/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;");
                    return avidVideoAdSessionStartAvidVideoAdSession;
                }

                public static String safedk_AvidDisplayAdSession_getAvidAdSessionId_754eed25ea4678e516468eb4c33f60d9(AvidDisplayAdSession p0) {
                    Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->getAvidAdSessionId()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled("com.integralads")) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->getAvidAdSessionId()Ljava/lang/String;");
                    String avidAdSessionId = p0.getAvidAdSessionId();
                    startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidDisplayAdSession;->getAvidAdSessionId()Ljava/lang/String;");
                    return avidAdSessionId;
                }

                public static String safedk_AvidManagedVideoAdSession_getAvidAdSessionId_1716c5281c85e1e39d55137ff7fecb7e(AvidManagedVideoAdSession p0) {
                    Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidAdSessionId()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled("com.integralads")) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidAdSessionId()Ljava/lang/String;");
                    String avidAdSessionId = p0.getAvidAdSessionId();
                    startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidAdSessionId()Ljava/lang/String;");
                    return avidAdSessionId;
                }

                public static void safedk_AvidManagedVideoAdSession_injectJavaScriptResource_a6b49e2c6fb87e9c713a4f1db2a445f7(AvidManagedVideoAdSession p0, String p1) {
                    Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->injectJavaScriptResource(Ljava/lang/String;)V");
                    if (DexBridge.isSDKEnabled("com.integralads")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->injectJavaScriptResource(Ljava/lang/String;)V");
                        p0.injectJavaScriptResource(p1);
                        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->injectJavaScriptResource(Ljava/lang/String;)V");
                    }
                }

                public static String safedk_AvidVideoAdSession_getAvidAdSessionId_07c214c1992e85acc8e65099542ec8da(AvidVideoAdSession p0) {
                    Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->getAvidAdSessionId()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled("com.integralads")) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->getAvidAdSessionId()Ljava/lang/String;");
                    String avidAdSessionId = p0.getAvidAdSessionId();
                    startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidVideoAdSession;->getAvidAdSessionId()Ljava/lang/String;");
                    return avidAdSessionId;
                }

                @Override // java.lang.Runnable
                public void run() {
                    l lVarA = a.a();
                    switch (g.this.d()) {
                        case 0:
                            g.this.b = safedk_AvidAdSessionManager_startAvidVideoAdSession_712cd43fe0d64f40e3405e0e41f224c3(activityC, lVarA.D());
                            g.this.g = safedk_AvidVideoAdSession_getAvidAdSessionId_07c214c1992e85acc8e65099542ec8da(g.this.b);
                            g.this.a("start_session");
                            break;
                        case 1:
                            g.this.a = safedk_AvidAdSessionManager_startAvidDisplayAdSession_2b57d85b6ecbc07fd6bebd949d75ec98(activityC, lVarA.D());
                            g.this.g = safedk_AvidDisplayAdSession_getAvidAdSessionId_754eed25ea4678e516468eb4c33f60d9(g.this.a);
                            g.this.a("start_session");
                            break;
                        case 2:
                            g.this.c = safedk_AvidAdSessionManager_startAvidManagedVideoAdSession_1559445e4876b9d2022071fc59d2a7ba(activityC, lVarA.D());
                            g.this.g = safedk_AvidManagedVideoAdSession_getAvidAdSessionId_1716c5281c85e1e39d55137ff7fecb7e(g.this.c);
                            g.this.a("start_session");
                            for (int i = 0; i < g.this.e.length(); i++) {
                                safedk_AvidManagedVideoAdSession_injectJavaScriptResource_a6b49e2c6fb87e9c713a4f1db2a445f7(g.this.c, y.c(g.this.e, i));
                                g.this.a("inject_javascript");
                            }
                            break;
                    }
                }
            });
        }
    }

    void a(String str) {
        JSONObject jSONObjectA = y.a();
        JSONObject jSONObjectA2 = y.a();
        y.b(jSONObjectA2, "session_type", this.f);
        y.a(jSONObjectA2, "session_id", this.g);
        y.a(jSONObjectA2, "event", str);
        y.a(jSONObjectA, "type", "ias_hook");
        y.a(jSONObjectA, "message", jSONObjectA2.toString());
        new af("CustomMessage.controller_send", 0, jSONObjectA).b();
    }

    void b(c cVar) {
        Activity activityC = a.c();
        if (activityC != null) {
            a("register_ad_view");
            ay value = a.a().x().get(Integer.valueOf(cVar.c()));
            if (value == null && !cVar.h().isEmpty()) {
                value = cVar.h().entrySet().iterator().next().getValue();
            }
            if (this.b != null && value != null) {
                safedk_AvidVideoAdSession_registerAdView_e8d6b2ae62159c408d985367565ae1fa(this.b, value, activityC);
                return;
            }
            if (this.a != null && value != null) {
                safedk_AvidDisplayAdSession_registerAdView_1fdf42dd4e8b6cf8097ea06a7c7a66ae(this.a, value, activityC);
                if (this.h == 1 && cVar != null) {
                    JSONObject jSONObjectA = y.a();
                    y.a(jSONObjectA, "id", safedk_AvidDisplayAdSession_getAvidAdSessionId_754eed25ea4678e516468eb4c33f60d9(this.a));
                    new af("AdSession.send_avid_id", cVar.c(), jSONObjectA).b();
                    return;
                }
                return;
            }
            if (this.c != null) {
                safedk_AvidManagedVideoAdSession_registerAdView_6d952f3bbb8aa324db479589eec476f6(this.c, cVar, activityC);
                cVar.a(this.c);
                a("register_obstructions");
            }
        }
    }

    void c() {
        this.d = new AdColonyCustomMessageListener() { // from class: com.adcolony.sdk.g.2
            @Override // com.adcolony.sdk.AdColonyCustomMessageListener
            public void onAdColonyCustomMessage(AdColonyCustomMessage message) {
                JSONObject jSONObjectA = y.a(message.getMessage());
                String strB = y.b(jSONObjectA, "event_type");
                boolean zD = y.d(jSONObjectA, "replay");
                boolean zEquals = y.b(jSONObjectA, "skip_type").equals("dec");
                if (!strB.equals("skip") || !zEquals) {
                    if (!zD || (!strB.equals("start") && !strB.equals(CampaignEx.JSON_NATIVE_VIDEO_FIRST_QUARTILE) && !strB.equals("midpoint") && !strB.equals(CampaignEx.JSON_NATIVE_VIDEO_THIRD_QUARTILE) && !strB.equals("complete"))) {
                        g.this.b(strB);
                    }
                }
            }
        };
        AdColony.addCustomMessageListener(this.d, "ias_ad_event");
    }

    void b(String str) {
        if (a.d() && this.c != null) {
            AvidVideoPlaybackListener avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682 = safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682(this.c);
            try {
                switch (str) {
                    case "start":
                        safedk_AvidVideoPlaybackListener_recordAdLoadedEvent_efe7c333e7ffa5988d3dbd9d300c67f1(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        safedk_AvidVideoPlaybackListener_recordAdStartedEvent_ccebff49fd417e1239d10aef2e83c659(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        safedk_AvidVideoPlaybackListener_recordAdPlayingEvent_341602697f481a9c932fa9a21802ed36(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        safedk_AvidVideoPlaybackListener_recordAdImpressionEvent_b56ce78e7b3d1459e513d62a42e14cd2(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        safedk_AvidVideoPlaybackListener_recordAdVideoStartEvent_8a10e3a51796eace44cd2670e4ae0841(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        a(str);
                        break;
                    case "first_quartile":
                        safedk_AvidVideoPlaybackListener_recordAdVideoFirstQuartileEvent_1e267bafcd586130344087cbe6f281a8(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        a(str);
                        break;
                    case "midpoint":
                        safedk_AvidVideoPlaybackListener_recordAdVideoMidpointEvent_3ec6f2e24f69d96fc1f1a7b5eef9b987(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        a(str);
                        break;
                    case "third_quartile":
                        safedk_AvidVideoPlaybackListener_recordAdVideoThirdQuartileEvent_05e4e57c71f2f38939d381eeb22cceb5(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        a(str);
                        break;
                    case "complete":
                        safedk_AvidVideoPlaybackListener_recordAdCompleteEvent_12e756531a4d267abf1b9d4afb9a778a(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        a(str);
                        break;
                    case "continue":
                        safedk_AvidVideoPlaybackListener_recordAdUserCloseEvent_738386d053c8efd8053caf395e71ffe6(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        safedk_AvidVideoPlaybackListener_recordAdStoppedEvent_df79cd0612b13b19f9e3e4b8aa3f27a5(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        AdColony.removeCustomMessageListener("ias_ad_event");
                        safedk_AvidManagedVideoAdSession_endSession_927e2fcdd222336f390a368c631a2a38(this.c);
                        a("end_session");
                        this.c = null;
                        a(str);
                        break;
                    case "in_video_engagement":
                    case "html5_interaction":
                        safedk_AvidVideoPlaybackListener_recordAdClickThruEvent_c3d2a6b7a924a0dbaf91cec5f3ada766(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        a(str);
                        if (this.j && !this.i) {
                            safedk_AvidVideoPlaybackListener_recordAdPausedEvent_7038afa72929e328e1f8cd01b3594569(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                            a("pause");
                            this.i = true;
                            this.j = false;
                            break;
                        }
                        break;
                    case "skip":
                    case "cancel":
                        safedk_AvidVideoPlaybackListener_recordAdSkippedEvent_4ca8b71e8f59f8ae67d3262ddfd207a8(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        safedk_AvidVideoPlaybackListener_recordAdStoppedEvent_df79cd0612b13b19f9e3e4b8aa3f27a5(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                        AdColony.removeCustomMessageListener("ias_ad_event");
                        safedk_AvidManagedVideoAdSession_endSession_927e2fcdd222336f390a368c631a2a38(this.c);
                        a("end_session");
                        this.c = null;
                        a(str);
                        break;
                    case "sound_mute":
                        safedk_AvidVideoPlaybackListener_recordAdVolumeChangeEvent_f393dd60dbeeb56ba33f11ed06219e3a(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682, 0);
                        a(str);
                        break;
                    case "sound_unmute":
                        safedk_AvidVideoPlaybackListener_recordAdVolumeChangeEvent_f393dd60dbeeb56ba33f11ed06219e3a(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682, 100);
                        a(str);
                        break;
                    case "pause":
                        if (!this.i && !this.j) {
                            safedk_AvidVideoPlaybackListener_recordAdPausedEvent_7038afa72929e328e1f8cd01b3594569(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                            a("pause");
                            this.i = true;
                            this.j = false;
                            break;
                        }
                        break;
                    case "resume":
                        if (this.i) {
                            safedk_AvidVideoPlaybackListener_recordAdPlayingEvent_341602697f481a9c932fa9a21802ed36(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682);
                            a("resume");
                            this.i = false;
                            break;
                        }
                        break;
                    default:
                        break;
                }
            } catch (IllegalStateException e) {
                new aa.a().a("Recording IAS event for ").a(str).a(" caused IllegalStateException.").a(aa.f);
            }
        }
    }

    int d() {
        return this.f;
    }

    AvidManagedVideoAdSession e() {
        return this.c;
    }

    void f() {
        this.j = true;
    }
}
