package com.inmobi.ads;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import com.integralads.avid.library.inmobi.deferred.AvidDeferredAdSessionListener;
import com.integralads.avid.library.inmobi.session.AvidAdSessionManager;
import com.integralads.avid.library.inmobi.session.AvidManagedVideoAdSession;
import com.integralads.avid.library.inmobi.session.ExternalAvidAdSessionContext;
import com.integralads.avid.library.inmobi.video.AvidVideoPlaybackListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: IasTrackedNativeV2VideoAd.java */
/* JADX INFO: loaded from: classes2.dex */
class r extends bv {
    private static final String d = null;

    @NonNull
    private final WeakReference<Activity> e;

    @NonNull
    private final bw f;

    @NonNull
    private final AvidManagedVideoAdSession g;

    @Nullable
    private a h;

    @Nullable
    private WeakReference<View> i;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/r;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/r;-><clinit>()V");
            safedk_r_clinit_0aeb6dc77e10d22ae8da7c2486c38961();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/r;-><clinit>()V");
        }
    }

    public static AvidManagedVideoAdSession safedk_AvidAdSessionManager_startAvidManagedVideoAdSession_4277e055090110065fba650ff7fcb96d(Context p0, ExternalAvidAdSessionContext p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AvidAdSessionManager;->startAvidManagedVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return (AvidManagedVideoAdSession) DexBridge.generateEmptyObject("Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AvidAdSessionManager;->startAvidManagedVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;");
        AvidManagedVideoAdSession avidManagedVideoAdSessionStartAvidManagedVideoAdSession = AvidAdSessionManager.startAvidManagedVideoAdSession(p0, p1);
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AvidAdSessionManager;->startAvidManagedVideoAdSession(Landroid/content/Context;Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;)Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;");
        return avidManagedVideoAdSessionStartAvidManagedVideoAdSession;
    }

    public static void safedk_AvidDeferredAdSessionListener_recordReadyEvent_202963f308cc7474eaef45ba3774852b(AvidDeferredAdSessionListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;->recordReadyEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;->recordReadyEvent()V");
            p0.recordReadyEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;->recordReadyEvent()V");
        }
    }

    public static void safedk_AvidManagedVideoAdSession_endSession_bc93d240a6b5ce08abb9438e5b8b9a03(AvidManagedVideoAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->endSession()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->endSession()V");
            p0.endSession();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->endSession()V");
        }
    }

    public static AvidDeferredAdSessionListener safedk_AvidManagedVideoAdSession_getAvidDeferredAdSessionListener_c7ce2e0463aaa9149c57bb98c3c9a1f5(AvidManagedVideoAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;");
        AvidDeferredAdSessionListener avidDeferredAdSessionListener = p0.getAvidDeferredAdSessionListener();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->getAvidDeferredAdSessionListener()Lcom/integralads/avid/library/inmobi/deferred/AvidDeferredAdSessionListener;");
        return avidDeferredAdSessionListener;
    }

    public static AvidVideoPlaybackListener safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(AvidManagedVideoAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->getAvidVideoPlaybackListener()Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->getAvidVideoPlaybackListener()Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;");
        AvidVideoPlaybackListener avidVideoPlaybackListener = p0.getAvidVideoPlaybackListener();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->getAvidVideoPlaybackListener()Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;");
        return avidVideoPlaybackListener;
    }

    public static void safedk_AvidManagedVideoAdSession_injectJavaScriptResource_2f63bd9612e0058b7b2e2cf830eacf9f(AvidManagedVideoAdSession p0, String p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->injectJavaScriptResource(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->injectJavaScriptResource(Ljava/lang/String;)V");
            p0.injectJavaScriptResource(p1);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->injectJavaScriptResource(Ljava/lang/String;)V");
        }
    }

    public static void safedk_AvidManagedVideoAdSession_registerAdView_1d757a0b9dbe1958505821db1d915b80(AvidManagedVideoAdSession p0, View p1, Activity p2) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
            p0.registerAdView(p1, p2);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->registerAdView(Landroid/view/View;Landroid/app/Activity;)V");
        }
    }

    public static void safedk_AvidManagedVideoAdSession_registerFriendlyObstruction_f14978a5747175c8b174a257c7711716(AvidManagedVideoAdSession p0, View p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->registerFriendlyObstruction(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->registerFriendlyObstruction(Landroid/view/View;)V");
            p0.registerFriendlyObstruction(p1);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->registerFriendlyObstruction(Landroid/view/View;)V");
        }
    }

    public static void safedk_AvidManagedVideoAdSession_unregisterAdView_27d7a5b6b791528c21021a4605869057(AvidManagedVideoAdSession p0, View p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->unregisterAdView(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->unregisterAdView(Landroid/view/View;)V");
            p0.unregisterAdView(p1);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/AvidManagedVideoAdSession;->unregisterAdView(Landroid/view/View;)V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdClickThruEvent_29bbfcb8477317e956e25f3df3a577f1(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdClickThruEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdClickThruEvent()V");
            p0.recordAdClickThruEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdClickThruEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdCompleteEvent_370f011032526ca1c2a0f6e2e91e2e2c(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdCompleteEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdCompleteEvent()V");
            p0.recordAdCompleteEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdCompleteEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdEnteredFullscreenEvent_b007f357b5b76494718a4e8ed0959293(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdEnteredFullscreenEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdEnteredFullscreenEvent()V");
            p0.recordAdEnteredFullscreenEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdEnteredFullscreenEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdError_0f4663c51f3adfaaaa37b897cf1ec13f(AvidVideoPlaybackListener p0, String p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdError(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdError(Ljava/lang/String;)V");
            p0.recordAdError(p1);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdError(Ljava/lang/String;)V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdExitedFullscreenEvent_6dd03e3607cbf15bee1490c9a043217b(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdExitedFullscreenEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdExitedFullscreenEvent()V");
            p0.recordAdExitedFullscreenEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdExitedFullscreenEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdExpandedChangeEvent_9b6a07f517078407468482e6aaaa69ff(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdExpandedChangeEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdExpandedChangeEvent()V");
            p0.recordAdExpandedChangeEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdExpandedChangeEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdImpressionEvent_c9eed0b56a532561a396728d86a5d150(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdImpressionEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdImpressionEvent()V");
            p0.recordAdImpressionEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdImpressionEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdLoadedEvent_f6b473860f690c80ea10d9eebdf2ce89(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdLoadedEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdLoadedEvent()V");
            p0.recordAdLoadedEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdLoadedEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdPausedEvent_2d8f1d0a9b4eeb74e86b8690ae1dd869(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdPausedEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdPausedEvent()V");
            p0.recordAdPausedEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdPausedEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdPlayingEvent_5b28556e11cecab6d5385eb97a26015f(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdPlayingEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdPlayingEvent()V");
            p0.recordAdPlayingEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdPlayingEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdSkippedEvent_40112575f3f3349e75c930d24fd3186a(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdSkippedEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdSkippedEvent()V");
            p0.recordAdSkippedEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdSkippedEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdStartedEvent_11eabcd0653b73b8b61d2380baeca44e(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdStartedEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdStartedEvent()V");
            p0.recordAdStartedEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdStartedEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdStoppedEvent_51d3e86ba85832c0a3955c85ce9b92b4(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdStoppedEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdStoppedEvent()V");
            p0.recordAdStoppedEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdStoppedEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdUserCloseEvent_ab6fa547c40c5b03e448a6e275f23e63(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdUserCloseEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdUserCloseEvent()V");
            p0.recordAdUserCloseEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdUserCloseEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdUserMinimizeEvent_fe7bc84ff68efde52cf55d9397478186(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdUserMinimizeEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdUserMinimizeEvent()V");
            p0.recordAdUserMinimizeEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdUserMinimizeEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVideoFirstQuartileEvent_68c3f327389e831f28b0e401ee45d4b1(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoFirstQuartileEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoFirstQuartileEvent()V");
            p0.recordAdVideoFirstQuartileEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoFirstQuartileEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVideoMidpointEvent_226a287d45dd3bb1806519c5c1b8a9dc(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoMidpointEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoMidpointEvent()V");
            p0.recordAdVideoMidpointEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoMidpointEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVideoStartEvent_ad11ce13c9019857dc826ba27114df0c(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoStartEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoStartEvent()V");
            p0.recordAdVideoStartEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoStartEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVideoThirdQuartileEvent_b77a867cb4db954f5a89881d8092f6c3(AvidVideoPlaybackListener p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoThirdQuartileEvent()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoThirdQuartileEvent()V");
            p0.recordAdVideoThirdQuartileEvent();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVideoThirdQuartileEvent()V");
        }
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVolumeChangeEvent_b7e9b00937465e42d2afb596eaf86655(AvidVideoPlaybackListener p0, Integer p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVolumeChangeEvent(Ljava/lang/Integer;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVolumeChangeEvent(Ljava/lang/Integer;)V");
            p0.recordAdVolumeChangeEvent(p1);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/video/AvidVideoPlaybackListener;->recordAdVolumeChangeEvent(Ljava/lang/Integer;)V");
        }
    }

    public static ExternalAvidAdSessionContext safedk_ExternalAvidAdSessionContext_init_6afdbdb121581daad180f7aac1565209(String p0, boolean p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;-><init>(Ljava/lang/String;Z)V");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;-><init>(Ljava/lang/String;Z)V");
        ExternalAvidAdSessionContext externalAvidAdSessionContext = new ExternalAvidAdSessionContext(p0, p1);
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/session/ExternalAvidAdSessionContext;-><init>(Ljava/lang/String;Z)V");
        return externalAvidAdSessionContext;
    }

    static void safedk_r_clinit_0aeb6dc77e10d22ae8da7c2486c38961() {
        d = r.class.getSimpleName();
    }

    r(@NonNull Activity activity, @NonNull bw bwVar, @NonNull ba baVar, @NonNull AvidManagedVideoAdSession avidManagedVideoAdSession) {
        super(baVar);
        this.e = new WeakReference<>(activity);
        this.f = bwVar;
        this.g = avidManagedVideoAdSession;
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a() {
        return this.f.a();
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        return this.f.a(view, viewGroup, z);
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View b() {
        return this.f.b();
    }

    @Override // com.inmobi.ads.bw
    public final bw.a f() {
        return this.f.f();
    }

    @Override // com.inmobi.ads.bw
    @NonNull
    final b c() {
        return this.f.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ViewGroup viewGroup, NativeVideoWrapper nativeVideoWrapper) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (!childAt.equals(nativeVideoWrapper)) {
                safedk_AvidManagedVideoAdSession_registerFriendlyObstruction_f14978a5747175c8b174a257c7711716(this.g, childAt);
                if ((childAt instanceof ViewGroup) && ((ViewGroup) childAt).getChildCount() > 0) {
                    a((ViewGroup) childAt, nativeVideoWrapper);
                }
            }
        }
    }

    private void g() {
        final NativeVideoWrapper nativeVideoWrapper;
        Activity activity = this.e.get();
        if (activity != null && (this.a instanceof ba) && (nativeVideoWrapper = (NativeVideoWrapper) this.a.getVideoContainerView()) != null) {
            this.i = new WeakReference<>(nativeVideoWrapper);
            final View viewB = this.f.b();
            if (nativeVideoWrapper != null && viewB != null && (viewB instanceof ViewGroup)) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.ads.r.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        r.this.a((ViewGroup) viewB, nativeVideoWrapper);
                    }
                });
            }
            safedk_AvidManagedVideoAdSession_registerAdView_1d757a0b9dbe1958505821db1d915b80(this.g, this.i.get(), activity);
            if (this.h == null) {
                this.h = new a(activity.getApplicationContext(), this);
                activity.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.h);
            }
            new StringBuilder("Registered ad view with AVID Video AdSession ").append(this.g.hashCode());
        }
    }

    @Override // com.inmobi.ads.bw
    @SuppressLint({"SwitchIntDef"})
    public final void a(int i) {
        int iA;
        try {
            if (safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g) != null) {
                new StringBuilder("Sending event (").append(i).append(") to IAS AdSession : ").append(this.g.hashCode());
                switch (i) {
                    case 0:
                        safedk_AvidVideoPlaybackListener_recordAdImpressionEvent_c9eed0b56a532561a396728d86a5d150(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 1:
                        safedk_AvidVideoPlaybackListener_recordAdExpandedChangeEvent_9b6a07f517078407468482e6aaaa69ff(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        safedk_AvidVideoPlaybackListener_recordAdEnteredFullscreenEvent_b007f357b5b76494718a4e8ed0959293(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 2:
                        safedk_AvidVideoPlaybackListener_recordAdExitedFullscreenEvent_6dd03e3607cbf15bee1490c9a043217b(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        safedk_AvidVideoPlaybackListener_recordAdUserMinimizeEvent_fe7bc84ff68efde52cf55d9397478186(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 3:
                        safedk_AvidVideoPlaybackListener_recordAdUserCloseEvent_ab6fa547c40c5b03e448a6e275f23e63(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 4:
                        safedk_AvidVideoPlaybackListener_recordAdClickThruEvent_29bbfcb8477317e956e25f3df3a577f1(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 6:
                        safedk_AvidVideoPlaybackListener_recordAdStartedEvent_11eabcd0653b73b8b61d2380baeca44e(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        safedk_AvidVideoPlaybackListener_recordAdVideoStartEvent_ad11ce13c9019857dc826ba27114df0c(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 7:
                        safedk_AvidVideoPlaybackListener_recordAdPausedEvent_2d8f1d0a9b4eeb74e86b8690ae1dd869(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        safedk_AvidManagedVideoAdSession_unregisterAdView_27d7a5b6b791528c21021a4605869057(this.g, this.i == null ? null : this.i.get());
                        break;
                    case 8:
                        safedk_AvidVideoPlaybackListener_recordAdPlayingEvent_5b28556e11cecab6d5385eb97a26015f(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 9:
                        safedk_AvidVideoPlaybackListener_recordAdVideoFirstQuartileEvent_68c3f327389e831f28b0e401ee45d4b1(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 10:
                        safedk_AvidVideoPlaybackListener_recordAdVideoMidpointEvent_226a287d45dd3bb1806519c5c1b8a9dc(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 11:
                        safedk_AvidVideoPlaybackListener_recordAdVideoThirdQuartileEvent_b77a867cb4db954f5a89881d8092f6c3(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 12:
                        safedk_AvidVideoPlaybackListener_recordAdCompleteEvent_370f011032526ca1c2a0f6e2e91e2e2c(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        safedk_AvidVideoPlaybackListener_recordAdStoppedEvent_51d3e86ba85832c0a3955c85ce9b92b4(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 13:
                    case 14:
                        AvidVideoPlaybackListener avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278 = safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g);
                        if (13 == i) {
                            iA = 0;
                        } else {
                            iA = this.h != null ? com.inmobi.commons.core.utilities.b.b.a(this.e.get()) : 1;
                        }
                        safedk_AvidVideoPlaybackListener_recordAdVolumeChangeEvent_b7e9b00937465e42d2afb596eaf86655(avidVideoPlaybackListenerSafedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278, Integer.valueOf(iA));
                        if (this.h != null) {
                            this.h.d = 13 == i;
                        }
                        break;
                    case 15:
                        safedk_AvidVideoPlaybackListener_recordAdSkippedEvent_40112575f3f3349e75c930d24fd3186a(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                        break;
                    case 16:
                        g();
                        break;
                    case 17:
                        safedk_AvidVideoPlaybackListener_recordAdError_0f4663c51f3adfaaaa37b897cf1ec13f(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g), "Unknown Player error");
                        break;
                }
            }
        } catch (Exception e) {
            new StringBuilder("Exception in onAdEvent with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.f.a(i);
        }
    }

    @Override // com.inmobi.ads.bw
    public final void a(Context context, int i) {
        this.f.a(context, i);
    }

    @Override // com.inmobi.ads.bw
    public final void e() {
        super.e();
        try {
            this.e.clear();
            if (this.i != null) {
                this.i.clear();
            }
            this.h = null;
        } catch (Exception e) {
            new StringBuilder("Exception in destroy with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.f.e();
        }
    }

    /* JADX INFO: compiled from: IasTrackedNativeV2VideoAd.java */
    /* JADX INFO: loaded from: classes.dex */
    private static final class a extends ContentObserver {
        private Context a;
        private int b;
        private WeakReference<r> c;
        private boolean d;

        a(Context context, r rVar) {
            super(new Handler());
            this.a = context;
            this.b = -1;
            this.d = false;
            this.c = new WeakReference<>(rVar);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            int iA;
            super.onChange(z);
            if (this.a != null && (iA = com.inmobi.commons.core.utilities.b.b.a(this.a)) != this.b) {
                this.b = iA;
                r rVar = this.c.get();
                if (!this.d && rVar != null) {
                    r.a(rVar, iA);
                }
            }
        }
    }

    @NonNull
    static AvidManagedVideoAdSession a(@NonNull Context context, @NonNull Set<String> set) {
        AvidManagedVideoAdSession avidManagedVideoAdSessionSafedk_AvidAdSessionManager_startAvidManagedVideoAdSession_4277e055090110065fba650ff7fcb96d = safedk_AvidAdSessionManager_startAvidManagedVideoAdSession_4277e055090110065fba650ff7fcb96d(context, safedk_ExternalAvidAdSessionContext_init_6afdbdb121581daad180f7aac1565209("7.1.0", true));
        if (context instanceof Activity) {
            safedk_AvidManagedVideoAdSession_registerAdView_1d757a0b9dbe1958505821db1d915b80(avidManagedVideoAdSessionSafedk_AvidAdSessionManager_startAvidManagedVideoAdSession_4277e055090110065fba650ff7fcb96d, null, (Activity) context);
        } else {
            safedk_AvidManagedVideoAdSession_registerAdView_1d757a0b9dbe1958505821db1d915b80(avidManagedVideoAdSessionSafedk_AvidAdSessionManager_startAvidManagedVideoAdSession_4277e055090110065fba650ff7fcb96d, null, null);
        }
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            safedk_AvidManagedVideoAdSession_injectJavaScriptResource_2f63bd9612e0058b7b2e2cf830eacf9f(avidManagedVideoAdSessionSafedk_AvidAdSessionManager_startAvidManagedVideoAdSession_4277e055090110065fba650ff7fcb96d, it.next());
        }
        return avidManagedVideoAdSessionSafedk_AvidAdSessionManager_startAvidManagedVideoAdSession_4277e055090110065fba650ff7fcb96d;
    }

    @Override // com.inmobi.ads.bw
    public final void a(@Nullable View... viewArr) {
        try {
            if (this.f.c().o.j) {
                g();
                try {
                    if (safedk_AvidManagedVideoAdSession_getAvidDeferredAdSessionListener_c7ce2e0463aaa9149c57bb98c3c9a1f5(this.g) != null) {
                        safedk_AvidDeferredAdSessionListener_recordReadyEvent_202963f308cc7474eaef45ba3774852b(safedk_AvidManagedVideoAdSession_getAvidDeferredAdSessionListener_c7ce2e0463aaa9149c57bb98c3c9a1f5(this.g));
                    }
                } catch (Exception e) {
                }
                if (safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g) != null) {
                    safedk_AvidVideoPlaybackListener_recordAdLoadedEvent_f6b473860f690c80ea10d9eebdf2ce89(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(this.g));
                }
            }
        } catch (Exception e2) {
            new StringBuilder("Exception in startTrackingForImpression with message : ").append(e2.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
        } finally {
            this.f.a(viewArr);
        }
    }

    @Override // com.inmobi.ads.bw
    public final void d() {
        try {
            if (!((ba) this.a).i()) {
                safedk_AvidManagedVideoAdSession_unregisterAdView_27d7a5b6b791528c21021a4605869057(this.g, this.i == null ? null : this.i.get());
                safedk_AvidManagedVideoAdSession_endSession_bc93d240a6b5ce08abb9438e5b8b9a03(this.g);
                new StringBuilder("Unregistered VideoView to IAS AdSession : ").append(this.g.hashCode());
            }
            Activity activity = this.e.get();
            if (activity != null && this.h != null) {
                activity.getContentResolver().unregisterContentObserver(this.h);
            }
        } catch (Exception e) {
            new StringBuilder("Exception in stopTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.f.d();
        }
    }

    static /* synthetic */ void a(r rVar, int i) {
        try {
            if (safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(rVar.g) != null) {
                new StringBuilder("Sending volumeChange to IAS AdSession(").append(rVar.g.hashCode()).append(") with volume - ").append(i);
                safedk_AvidVideoPlaybackListener_recordAdVolumeChangeEvent_b7e9b00937465e42d2afb596eaf86655(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_32832fb5eae583240cb499802529c278(rVar.g), Integer.valueOf(i));
            }
        } catch (Exception e) {
            new StringBuilder("Exception in onVolumeChange with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }
}
