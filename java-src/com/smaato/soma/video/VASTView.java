package com.smaato.soma.video;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.VideoView;
import com.moat.analytics.mobile.sma.MoatAdEvent;
import com.moat.analytics.mobile.sma.MoatAdEventType;
import com.moat.analytics.mobile.sma.MoatFactory;
import com.moat.analytics.mobile.sma.NativeVideoTracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKCameraBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.ExpandedBannerActivity;
import com.smaato.soma.SOMA;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.internal.dispatcher.VideoAdDispatcher;
import com.smaato.soma.internal.extensions.Extension;
import com.smaato.soma.internal.utilities.GetRequestTask;
import com.smaato.soma.internal.vast.VASTAd;
import java.util.Collection;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class VASTView extends VideoView implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, View.OnTouchListener {
    private int autoCloseDuration;
    private VideoAdDispatcher dispatcher;
    private boolean firstQuartileHandled;
    Handler h;
    private boolean isAutoCloseDisabled;
    private boolean isFullScreenFired;
    private boolean isImpressionFired;
    private boolean isStartFired;
    private boolean isVideoCompleted;
    private VASTAd mVastAd;
    private int mVideoSkipInterval;
    private OnVideoFinishedPlaying onVideoFinishedPlaying;
    private boolean rewardedVideo;
    private boolean secondQuartileHandled;
    private boolean thirdQuartileHandled;
    private long videoDuration;
    private NativeVideoTracker videoTracker;

    protected interface OnVideoFinishedPlaying {
        void onVideoFinishedPlaying();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VASTView(Context context, VASTAd vastAd, boolean rewardedVideo, @Nullable VASTAdListener vastAdListener, int autoCloseDuration, boolean disableAutoClose, int videoSkipInterval) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;-><init>(Landroid/content/Context;Lcom/smaato/soma/internal/vast/VASTAd;ZLcom/smaato/soma/video/VASTAdListener;IZI)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, vastAd, rewardedVideo, vastAdListener, autoCloseDuration, disableAutoClose, videoSkipInterval, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;-><init>(Landroid/content/Context;Lcom/smaato/soma/internal/vast/VASTAd;ZLcom/smaato/soma/video/VASTAdListener;IZI)V");
    }

    static /* synthetic */ VASTAd access$000(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$000(Lcom/smaato/soma/video/VASTView;)Lcom/smaato/soma/internal/vast/VASTAd;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$000(Lcom/smaato/soma/video/VASTView;)Lcom/smaato/soma/internal/vast/VASTAd;");
        VASTAd vASTAd = x0.mVastAd;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$000(Lcom/smaato/soma/video/VASTView;)Lcom/smaato/soma/internal/vast/VASTAd;");
        return vASTAd;
    }

    static /* synthetic */ VASTAd access$002(VASTView x0, VASTAd x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$002(Lcom/smaato/soma/video/VASTView;Lcom/smaato/soma/internal/vast/VASTAd;)Lcom/smaato/soma/internal/vast/VASTAd;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$002(Lcom/smaato/soma/video/VASTView;Lcom/smaato/soma/internal/vast/VASTAd;)Lcom/smaato/soma/internal/vast/VASTAd;");
        VASTAd vASTAd = x0.mVastAd = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$002(Lcom/smaato/soma/video/VASTView;Lcom/smaato/soma/internal/vast/VASTAd;)Lcom/smaato/soma/internal/vast/VASTAd;");
        return vASTAd;
    }

    static /* synthetic */ boolean access$1000(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$1000(Lcom/smaato/soma/video/VASTView;)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$1000(Lcom/smaato/soma/video/VASTView;)Z");
        boolean z = x0.isStartFired;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$1000(Lcom/smaato/soma/video/VASTView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$1002(VASTView x0, boolean x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$1002(Lcom/smaato/soma/video/VASTView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$1002(Lcom/smaato/soma/video/VASTView;Z)Z");
        boolean z = x0.isStartFired = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$1002(Lcom/smaato/soma/video/VASTView;Z)Z");
        return z;
    }

    static /* synthetic */ int access$102(VASTView x0, int x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$102(Lcom/smaato/soma/video/VASTView;I)I");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$102(Lcom/smaato/soma/video/VASTView;I)I");
        int i = x0.mVideoSkipInterval = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$102(Lcom/smaato/soma/video/VASTView;I)I");
        return i;
    }

    static /* synthetic */ boolean access$1100(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$1100(Lcom/smaato/soma/video/VASTView;)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$1100(Lcom/smaato/soma/video/VASTView;)Z");
        boolean z = x0.isFullScreenFired;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$1100(Lcom/smaato/soma/video/VASTView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$1102(VASTView x0, boolean x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$1102(Lcom/smaato/soma/video/VASTView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$1102(Lcom/smaato/soma/video/VASTView;Z)Z");
        boolean z = x0.isFullScreenFired = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$1102(Lcom/smaato/soma/video/VASTView;Z)Z");
        return z;
    }

    static /* synthetic */ Map access$1200(Collection x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$1200(Ljava/util/Collection;)Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$1200(Ljava/util/Collection;)Ljava/util/Map;");
        Map moatParams = getMoatParams(x0);
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$1200(Ljava/util/Collection;)Ljava/util/Map;");
        return moatParams;
    }

    static /* synthetic */ NativeVideoTracker access$1300(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$1300(Lcom/smaato/soma/video/VASTView;)Lcom/moat/analytics/mobile/sma/NativeVideoTracker;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$1300(Lcom/smaato/soma/video/VASTView;)Lcom/moat/analytics/mobile/sma/NativeVideoTracker;");
        NativeVideoTracker nativeVideoTracker = x0.videoTracker;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$1300(Lcom/smaato/soma/video/VASTView;)Lcom/moat/analytics/mobile/sma/NativeVideoTracker;");
        return nativeVideoTracker;
    }

    static /* synthetic */ NativeVideoTracker access$1302(VASTView x0, NativeVideoTracker x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$1302(Lcom/smaato/soma/video/VASTView;Lcom/moat/analytics/mobile/sma/NativeVideoTracker;)Lcom/moat/analytics/mobile/sma/NativeVideoTracker;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$1302(Lcom/smaato/soma/video/VASTView;Lcom/moat/analytics/mobile/sma/NativeVideoTracker;)Lcom/moat/analytics/mobile/sma/NativeVideoTracker;");
        NativeVideoTracker nativeVideoTracker = x0.videoTracker = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$1302(Lcom/smaato/soma/video/VASTView;Lcom/moat/analytics/mobile/sma/NativeVideoTracker;)Lcom/moat/analytics/mobile/sma/NativeVideoTracker;");
        return nativeVideoTracker;
    }

    static /* synthetic */ void access$1400(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$1400(Lcom/smaato/soma/video/VASTView;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$1400(Lcom/smaato/soma/video/VASTView;)V");
            x0.startTrackingProgress();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$1400(Lcom/smaato/soma/video/VASTView;)V");
        }
    }

    static /* synthetic */ OnVideoFinishedPlaying access$1500(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$1500(Lcom/smaato/soma/video/VASTView;)Lcom/smaato/soma/video/VASTView$OnVideoFinishedPlaying;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$1500(Lcom/smaato/soma/video/VASTView;)Lcom/smaato/soma/video/VASTView$OnVideoFinishedPlaying;");
        OnVideoFinishedPlaying onVideoFinishedPlaying = x0.onVideoFinishedPlaying;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$1500(Lcom/smaato/soma/video/VASTView;)Lcom/smaato/soma/video/VASTView$OnVideoFinishedPlaying;");
        return onVideoFinishedPlaying;
    }

    static /* synthetic */ void access$200(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$200(Lcom/smaato/soma/video/VASTView;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$200(Lcom/smaato/soma/video/VASTView;)V");
            x0.init();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$200(Lcom/smaato/soma/video/VASTView;)V");
        }
    }

    static /* synthetic */ long access$300(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$300(Lcom/smaato/soma/video/VASTView;)J");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$300(Lcom/smaato/soma/video/VASTView;)J");
        long j = x0.videoDuration;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$300(Lcom/smaato/soma/video/VASTView;)J");
        return j;
    }

    static /* synthetic */ boolean access$400(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$400(Lcom/smaato/soma/video/VASTView;)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$400(Lcom/smaato/soma/video/VASTView;)Z");
        boolean z = x0.firstQuartileHandled;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$400(Lcom/smaato/soma/video/VASTView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$402(VASTView x0, boolean x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$402(Lcom/smaato/soma/video/VASTView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$402(Lcom/smaato/soma/video/VASTView;Z)Z");
        boolean z = x0.firstQuartileHandled = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$402(Lcom/smaato/soma/video/VASTView;Z)Z");
        return z;
    }

    static /* synthetic */ VideoAdDispatcher access$500(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$500(Lcom/smaato/soma/video/VASTView;)Lcom/smaato/soma/internal/dispatcher/VideoAdDispatcher;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (VideoAdDispatcher) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/dispatcher/VideoAdDispatcher;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$500(Lcom/smaato/soma/video/VASTView;)Lcom/smaato/soma/internal/dispatcher/VideoAdDispatcher;");
        VideoAdDispatcher videoAdDispatcher = x0.dispatcher;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$500(Lcom/smaato/soma/video/VASTView;)Lcom/smaato/soma/internal/dispatcher/VideoAdDispatcher;");
        return videoAdDispatcher;
    }

    static /* synthetic */ boolean access$600(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$600(Lcom/smaato/soma/video/VASTView;)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$600(Lcom/smaato/soma/video/VASTView;)Z");
        boolean z = x0.secondQuartileHandled;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$600(Lcom/smaato/soma/video/VASTView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$602(VASTView x0, boolean x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$602(Lcom/smaato/soma/video/VASTView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$602(Lcom/smaato/soma/video/VASTView;Z)Z");
        boolean z = x0.secondQuartileHandled = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$602(Lcom/smaato/soma/video/VASTView;Z)Z");
        return z;
    }

    static /* synthetic */ boolean access$700(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$700(Lcom/smaato/soma/video/VASTView;)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$700(Lcom/smaato/soma/video/VASTView;)Z");
        boolean z = x0.thirdQuartileHandled;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$700(Lcom/smaato/soma/video/VASTView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$702(VASTView x0, boolean x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$702(Lcom/smaato/soma/video/VASTView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$702(Lcom/smaato/soma/video/VASTView;Z)Z");
        boolean z = x0.thirdQuartileHandled = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$702(Lcom/smaato/soma/video/VASTView;Z)Z");
        return z;
    }

    static /* synthetic */ boolean access$800(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$800(Lcom/smaato/soma/video/VASTView;)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$800(Lcom/smaato/soma/video/VASTView;)Z");
        boolean z = x0.isVideoCompleted;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$800(Lcom/smaato/soma/video/VASTView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$802(VASTView x0, boolean x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$802(Lcom/smaato/soma/video/VASTView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$802(Lcom/smaato/soma/video/VASTView;Z)Z");
        boolean z = x0.isVideoCompleted = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$802(Lcom/smaato/soma/video/VASTView;Z)Z");
        return z;
    }

    static /* synthetic */ boolean access$900(VASTView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$900(Lcom/smaato/soma/video/VASTView;)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$900(Lcom/smaato/soma/video/VASTView;)Z");
        boolean z = x0.isImpressionFired;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$900(Lcom/smaato/soma/video/VASTView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$902(VASTView x0, boolean x1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->access$902(Lcom/smaato/soma/video/VASTView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->access$902(Lcom/smaato/soma/video/VASTView;Z)Z");
        boolean z = x0.isImpressionFired = x1;
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->access$902(Lcom/smaato/soma/video/VASTView;Z)Z");
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> getMoatParams(Collection<Extension> collection) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->getMoatParams(Ljava/util/Collection;)Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->getMoatParams(Ljava/util/Collection;)Ljava/util/Map;");
        Map<String, String> mapSafedk_VASTView_getMoatParams_3cd270d769612fa4c6e225fc720e909d = safedk_VASTView_getMoatParams_3cd270d769612fa4c6e225fc720e909d(collection);
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->getMoatParams(Ljava/util/Collection;)Ljava/util/Map;");
        return mapSafedk_VASTView_getMoatParams_3cd270d769612fa4c6e225fc720e909d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->init()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->init()V");
            safedk_VASTView_init_0a0f91b94c6a9492778a5e27e3df817d();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->init()V");
        }
    }

    public static void safedk_NativeVideoTracker_stopTracking_b6c5cf66a78b184e80d04b6247f01412(NativeVideoTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/NativeVideoTracker;->stopTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/NativeVideoTracker;->stopTracking()V");
            p0.stopTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/NativeVideoTracker;->stopTracking()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTrackingProgress() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->startTrackingProgress()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->startTrackingProgress()V");
            safedk_VASTView_startTrackingProgress_25f0878a3bdb7037b976a813a0cc68b7();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->startTrackingProgress()V");
        }
    }

    public void destroy() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->destroy()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->destroy()V");
            safedk_VASTView_destroy_c9ce0575391c5583819a7c8199d0c216();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->destroy()V");
        }
    }

    public void disableAutoClose(boolean autoCloseDisabled) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->disableAutoClose(Z)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->disableAutoClose(Z)V");
            safedk_VASTView_disableAutoClose_d36df4fddc09131dab1456ac75fbb605(autoCloseDisabled);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->disableAutoClose(Z)V");
        }
    }

    public void finish() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->finish()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->finish()V");
            safedk_VASTView_finish_31b9888f2e7628d2003e6db33cf49a28();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->finish()V");
        }
    }

    public int getAutoCloseDuration() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->getAutoCloseDuration()I");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->getAutoCloseDuration()I");
        int iSafedk_VASTView_getAutoCloseDuration_9dc7bf5cb1579cd9e49164516ef7cf17 = safedk_VASTView_getAutoCloseDuration_9dc7bf5cb1579cd9e49164516ef7cf17();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->getAutoCloseDuration()I");
        return iSafedk_VASTView_getAutoCloseDuration_9dc7bf5cb1579cd9e49164516ef7cf17;
    }

    public OnVideoFinishedPlaying getOnVideoFinishedPlaying() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->getOnVideoFinishedPlaying()Lcom/smaato/soma/video/VASTView$OnVideoFinishedPlaying;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->getOnVideoFinishedPlaying()Lcom/smaato/soma/video/VASTView$OnVideoFinishedPlaying;");
        OnVideoFinishedPlaying onVideoFinishedPlayingSafedk_VASTView_getOnVideoFinishedPlaying_2715e707ea6d3de83323311b74e5e2fc = safedk_VASTView_getOnVideoFinishedPlaying_2715e707ea6d3de83323311b74e5e2fc();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->getOnVideoFinishedPlaying()Lcom/smaato/soma/video/VASTView$OnVideoFinishedPlaying;");
        return onVideoFinishedPlayingSafedk_VASTView_getOnVideoFinishedPlaying_2715e707ea6d3de83323311b74e5e2fc;
    }

    public VASTAd getVastAd() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->getVastAd()Lcom/smaato/soma/internal/vast/VASTAd;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->getVastAd()Lcom/smaato/soma/internal/vast/VASTAd;");
        VASTAd vASTAdSafedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb = safedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->getVastAd()Lcom/smaato/soma/internal/vast/VASTAd;");
        return vASTAdSafedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb;
    }

    public VideoAdDispatcher getVideoAdDispatcher() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->getVideoAdDispatcher()Lcom/smaato/soma/internal/dispatcher/VideoAdDispatcher;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (VideoAdDispatcher) DexBridge.generateEmptyObject("Lcom/smaato/soma/internal/dispatcher/VideoAdDispatcher;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->getVideoAdDispatcher()Lcom/smaato/soma/internal/dispatcher/VideoAdDispatcher;");
        VideoAdDispatcher videoAdDispatcherSafedk_VASTView_getVideoAdDispatcher_c4fd6989735fbaa53fe8ffc5080b39aa = safedk_VASTView_getVideoAdDispatcher_c4fd6989735fbaa53fe8ffc5080b39aa();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->getVideoAdDispatcher()Lcom/smaato/soma/internal/dispatcher/VideoAdDispatcher;");
        return videoAdDispatcherSafedk_VASTView_getVideoAdDispatcher_c4fd6989735fbaa53fe8ffc5080b39aa;
    }

    public int getVideoSkipInterval() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->getVideoSkipInterval()I");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->getVideoSkipInterval()I");
        int iSafedk_VASTView_getVideoSkipInterval_013e00535389869a876fcfd0e193c31f = safedk_VASTView_getVideoSkipInterval_013e00535389869a876fcfd0e193c31f();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->getVideoSkipInterval()I");
        return iSafedk_VASTView_getVideoSkipInterval_013e00535389869a876fcfd0e193c31f;
    }

    public boolean handleMediaPlayerClick() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->handleMediaPlayerClick()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->handleMediaPlayerClick()Z");
        boolean zSafedk_VASTView_handleMediaPlayerClick_9020557234441868d56ef37b5e4b4250 = safedk_VASTView_handleMediaPlayerClick_9020557234441868d56ef37b5e4b4250();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->handleMediaPlayerClick()Z");
        return zSafedk_VASTView_handleMediaPlayerClick_9020557234441868d56ef37b5e4b4250;
    }

    public boolean isAutoCloseDisabled() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->isAutoCloseDisabled()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->isAutoCloseDisabled()Z");
        boolean zSafedk_VASTView_isAutoCloseDisabled_49aaf4d881eacc42ffa681b82e267639 = safedk_VASTView_isAutoCloseDisabled_49aaf4d881eacc42ffa681b82e267639();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->isAutoCloseDisabled()Z");
        return zSafedk_VASTView_isAutoCloseDisabled_49aaf4d881eacc42ffa681b82e267639;
    }

    public boolean isFirstQuartileHandled() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->isFirstQuartileHandled()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->isFirstQuartileHandled()Z");
        boolean zSafedk_VASTView_isFirstQuartileHandled_8208ced73ef71d3576763c34acf9f426 = safedk_VASTView_isFirstQuartileHandled_8208ced73ef71d3576763c34acf9f426();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->isFirstQuartileHandled()Z");
        return zSafedk_VASTView_isFirstQuartileHandled_8208ced73ef71d3576763c34acf9f426;
    }

    public boolean isFullScreenFired() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->isFullScreenFired()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->isFullScreenFired()Z");
        boolean zSafedk_VASTView_isFullScreenFired_635e0667b862bc428310628e84ef7f03 = safedk_VASTView_isFullScreenFired_635e0667b862bc428310628e84ef7f03();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->isFullScreenFired()Z");
        return zSafedk_VASTView_isFullScreenFired_635e0667b862bc428310628e84ef7f03;
    }

    public boolean isImpressionFired() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->isImpressionFired()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->isImpressionFired()Z");
        boolean zSafedk_VASTView_isImpressionFired_aa00ec265f999249e8ee11d4abc7537c = safedk_VASTView_isImpressionFired_aa00ec265f999249e8ee11d4abc7537c();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->isImpressionFired()Z");
        return zSafedk_VASTView_isImpressionFired_aa00ec265f999249e8ee11d4abc7537c;
    }

    public boolean isRewardedVideo() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->isRewardedVideo()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->isRewardedVideo()Z");
        boolean zSafedk_VASTView_isRewardedVideo_a49741e8eae20f5e741a9692802e1a1c = safedk_VASTView_isRewardedVideo_a49741e8eae20f5e741a9692802e1a1c();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->isRewardedVideo()Z");
        return zSafedk_VASTView_isRewardedVideo_a49741e8eae20f5e741a9692802e1a1c;
    }

    public boolean isSecondQuartileHandled() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->isSecondQuartileHandled()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->isSecondQuartileHandled()Z");
        boolean zSafedk_VASTView_isSecondQuartileHandled_b0d12b62425810b4d06fb8a103adc5ed = safedk_VASTView_isSecondQuartileHandled_b0d12b62425810b4d06fb8a103adc5ed();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->isSecondQuartileHandled()Z");
        return zSafedk_VASTView_isSecondQuartileHandled_b0d12b62425810b4d06fb8a103adc5ed;
    }

    public boolean isStartFired() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->isStartFired()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->isStartFired()Z");
        boolean zSafedk_VASTView_isStartFired_9ff20f1f700ce659afe5a0c929632af6 = safedk_VASTView_isStartFired_9ff20f1f700ce659afe5a0c929632af6();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->isStartFired()Z");
        return zSafedk_VASTView_isStartFired_9ff20f1f700ce659afe5a0c929632af6;
    }

    public boolean isThirdQuartileHandled() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->isThirdQuartileHandled()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->isThirdQuartileHandled()Z");
        boolean zSafedk_VASTView_isThirdQuartileHandled_df564d231a7d37ed6a0b82da1a4c0975 = safedk_VASTView_isThirdQuartileHandled_df564d231a7d37ed6a0b82da1a4c0975();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->isThirdQuartileHandled()Z");
        return zSafedk_VASTView_isThirdQuartileHandled_df564d231a7d37ed6a0b82da1a4c0975;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->onCompletion(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->onCompletion(Landroid/media/MediaPlayer;)V");
            safedk_VASTView_onCompletion_d0882dd02a26cbf0365446bfddd95fdd(mp);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->onCompletion(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->onError(Landroid/media/MediaPlayer;II)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->onError(Landroid/media/MediaPlayer;II)Z");
        boolean zSafedk_VASTView_onError_4ec07f83c191bbcbf2aa8a0914cd2a28 = safedk_VASTView_onError_4ec07f83c191bbcbf2aa8a0914cd2a28(mp, what, extra);
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->onError(Landroid/media/MediaPlayer;II)Z");
        return zSafedk_VASTView_onError_4ec07f83c191bbcbf2aa8a0914cd2a28;
    }

    @Override // android.widget.VideoView, android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.smaato")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->onPrepared(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->onPrepared(Landroid/media/MediaPlayer;)V");
            safedk_VASTView_onPrepared_8ee223013e8cca6761aa9e57af4f60d6(mp);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->onPrepared(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_VASTView_onTouch_a1d622874d75be18904a85c9c7c42f9a = safedk_VASTView_onTouch_a1d622874d75be18904a85c9c7c42f9a(v, event);
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_VASTView_onTouch_a1d622874d75be18904a85c9c7c42f9a;
    }

    public void setAutoCloseDuration(int autoCloseDuration) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->setAutoCloseDuration(I)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->setAutoCloseDuration(I)V");
            safedk_VASTView_setAutoCloseDuration_a25cdd440cd23fe1434a0df7fd8e02db(autoCloseDuration);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->setAutoCloseDuration(I)V");
        }
    }

    protected void setIsRewardedVideo(boolean rewardedVideo) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->setIsRewardedVideo(Z)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->setIsRewardedVideo(Z)V");
            safedk_VASTView_setIsRewardedVideo_7eadb4aa79a9bae1414d8eff09786693(rewardedVideo);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->setIsRewardedVideo(Z)V");
        }
    }

    public void setOnVideoFinishedPlaying(OnVideoFinishedPlaying onVideoFinishedPlaying) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->setOnVideoFinishedPlaying(Lcom/smaato/soma/video/VASTView$OnVideoFinishedPlaying;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->setOnVideoFinishedPlaying(Lcom/smaato/soma/video/VASTView$OnVideoFinishedPlaying;)V");
            safedk_VASTView_setOnVideoFinishedPlaying_acb55750c491c4e570dfa78f5d652757(onVideoFinishedPlaying);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->setOnVideoFinishedPlaying(Lcom/smaato/soma/video/VASTView$OnVideoFinishedPlaying;)V");
        }
    }

    public void setVastAd(VASTAd mVastAd) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->setVastAd(Lcom/smaato/soma/internal/vast/VASTAd;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->setVastAd(Lcom/smaato/soma/internal/vast/VASTAd;)V");
            safedk_VASTView_setVastAd_48648f2c97c679483229990455531edf(mVastAd);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->setVastAd(Lcom/smaato/soma/internal/vast/VASTAd;)V");
        }
    }

    public void setVastAdListener(@Nullable VASTAdListener vastAdListener) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->setVastAdListener(Lcom/smaato/soma/video/VASTAdListener;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->setVastAdListener(Lcom/smaato/soma/video/VASTAdListener;)V");
            safedk_VASTView_setVastAdListener_392b1e6b5193f84b4c6f52dcdceb942d(vastAdListener);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->setVastAdListener(Lcom/smaato/soma/video/VASTAdListener;)V");
        }
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void start() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;->start()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.start();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->start()V");
        safedk_VASTView_start_b148ca7dafc494ba51e48c409d431ba8();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->start()V");
    }

    public VideoAdDispatcher safedk_VASTView_getVideoAdDispatcher_c4fd6989735fbaa53fe8ffc5080b39aa() {
        return this.dispatcher;
    }

    public void safedk_VASTView_setVastAdListener_392b1e6b5193f84b4c6f52dcdceb942d(VASTAdListener p0) {
        this.dispatcher.setListener(p0);
    }

    public boolean safedk_VASTView_isAutoCloseDisabled_49aaf4d881eacc42ffa681b82e267639() {
        return this.isAutoCloseDisabled;
    }

    public void safedk_VASTView_disableAutoClose_d36df4fddc09131dab1456ac75fbb605(boolean p0) {
        this.isAutoCloseDisabled = p0;
    }

    public void safedk_VASTView_setAutoCloseDuration_a25cdd440cd23fe1434a0df7fd8e02db(int p0) {
        this.autoCloseDuration = p0;
    }

    public int safedk_VASTView_getAutoCloseDuration_9dc7bf5cb1579cd9e49164516ef7cf17() {
        return this.autoCloseDuration;
    }

    public int safedk_VASTView_getVideoSkipInterval_013e00535389869a876fcfd0e193c31f() {
        return this.mVideoSkipInterval;
    }

    public boolean safedk_VASTView_isRewardedVideo_a49741e8eae20f5e741a9692802e1a1c() {
        return this.rewardedVideo;
    }

    protected void safedk_VASTView_setIsRewardedVideo_7eadb4aa79a9bae1414d8eff09786693(boolean p0) {
        this.rewardedVideo = p0;
    }

    public boolean safedk_VASTView_isFirstQuartileHandled_8208ced73ef71d3576763c34acf9f426() {
        return this.firstQuartileHandled;
    }

    public boolean safedk_VASTView_isSecondQuartileHandled_b0d12b62425810b4d06fb8a103adc5ed() {
        return this.secondQuartileHandled;
    }

    public boolean safedk_VASTView_isThirdQuartileHandled_df564d231a7d37ed6a0b82da1a4c0975() {
        return this.thirdQuartileHandled;
    }

    public boolean safedk_VASTView_isImpressionFired_aa00ec265f999249e8ee11d4abc7537c() {
        return this.isImpressionFired;
    }

    public boolean safedk_VASTView_isStartFired_9ff20f1f700ce659afe5a0c929632af6() {
        return this.isStartFired;
    }

    public boolean safedk_VASTView_isFullScreenFired_635e0667b862bc428310628e84ef7f03() {
        return this.isFullScreenFired;
    }

    public OnVideoFinishedPlaying safedk_VASTView_getOnVideoFinishedPlaying_2715e707ea6d3de83323311b74e5e2fc() {
        return this.onVideoFinishedPlaying;
    }

    public void safedk_VASTView_setOnVideoFinishedPlaying_acb55750c491c4e570dfa78f5d652757(OnVideoFinishedPlaying p0) {
        this.onVideoFinishedPlaying = p0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VASTView(Context p1, final VASTAd p2, final boolean p3, final VASTAdListener p4, final int p5, final boolean p6, final int p7, StartTimeStats p8) {
        super(p1);
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTView;-><init>(Landroid/content/Context;Lcom/smaato/soma/internal/vast/VASTAd;ZLcom/smaato/soma/video/VASTAdListener;IZI)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/video/VASTView;-><init>(Landroid/content/Context;Lcom/smaato/soma/internal/vast/VASTAd;ZLcom/smaato/soma/video/VASTAdListener;IZI)V")) {
            return;
        }
        super(p1);
        this.h = new Handler();
        this.dispatcher = new VideoAdDispatcher();
        this.videoDuration = 0L;
        this.firstQuartileHandled = false;
        this.secondQuartileHandled = false;
        this.thirdQuartileHandled = false;
        this.isImpressionFired = false;
        this.isStartFired = false;
        this.isFullScreenFired = false;
        this.rewardedVideo = false;
        this.isVideoCompleted = false;
        this.isAutoCloseDisabled = false;
        this.autoCloseDuration = 3;
        this.mVideoSkipInterval = 15;
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTView.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                VASTView.access$002(VASTView.this, p2);
                VASTView.this.setAutoCloseDuration(p5);
                VASTView.this.setIsRewardedVideo(p3);
                VASTView.this.disableAutoClose(p6);
                if (!p3) {
                    VASTView.access$102(VASTView.this, p7);
                }
                VASTView.this.setVastAdListener(p4);
                VASTView.access$200(VASTView.this);
                return null;
            }
        }.execute();
    }

    private void safedk_VASTView_init_0a0f91b94c6a9492778a5e27e3df817d() {
        setVideoURI(this.mVastAd.getVideoURL());
        setOnPreparedListener(this);
        setOnCompletionListener(this);
        setOnTouchListener(this);
        setOnErrorListener(this);
        this.videoDuration = this.mVastAd.getDurationInSeconds();
    }

    public void safedk_VASTView_start_b148ca7dafc494ba51e48c409d431ba8() {
        super.start();
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTView.2
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                return null;
            }
        }.execute();
    }

    private void safedk_VASTView_startTrackingProgress_25f0878a3bdb7037b976a813a0cc68b7() {
        Runnable progressTracker = new Runnable() { // from class: com.smaato.soma.video.VASTView.3
            @Override // java.lang.Runnable
            public void run() {
                long currentPosition = VASTView.this.getCurrentPosition() / 1000;
                long quartile = VASTView.access$300(VASTView.this) / 4;
                if (currentPosition >= quartile && !VASTView.access$400(VASTView.this)) {
                    SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), VASTView.access$000(VASTView.this).getTrackingEvent("firstQuartile"));
                    VASTView.access$402(VASTView.this, true);
                    if (VASTView.this.isRewardedVideo()) {
                        VASTView.access$500(VASTView.this).dispatchOnFirstQuartileCompleted();
                    }
                } else if (currentPosition >= 2 * quartile && !VASTView.access$600(VASTView.this)) {
                    SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), VASTView.access$000(VASTView.this).getTrackingEvent("midpoint"));
                    VASTView.access$602(VASTView.this, true);
                    if (VASTView.this.isRewardedVideo()) {
                        VASTView.access$500(VASTView.this).dispatchOnSecondQuartileCompleted();
                    }
                } else if (currentPosition >= 3 * quartile && !VASTView.access$700(VASTView.this)) {
                    SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), VASTView.access$000(VASTView.this).getTrackingEvent("thirdQuartile"));
                    VASTView.access$702(VASTView.this, true);
                    if (VASTView.this.isRewardedVideo()) {
                        VASTView.access$500(VASTView.this).dispatchOnThirdQuartileCompleted();
                    }
                }
                if (!VASTView.access$400(VASTView.this) || !VASTView.access$600(VASTView.this) || !VASTView.access$700(VASTView.this)) {
                    VASTView.this.h.postDelayed(this, 1000L);
                }
            }
        };
        this.h.postDelayed(progressTracker, 1000L);
    }

    public void safedk_VASTView_onPrepared_8ee223013e8cca6761aa9e57af4f60d6(final MediaPlayer p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTView.4
            public static NativeVideoTracker safedk_MoatFactory_createNativeVideoTracker_23ecfe50d45e0de76a05de2b409b561b(MoatFactory p1, String p2) {
                Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/MoatFactory;->createNativeVideoTracker(Ljava/lang/String;)Lcom/moat/analytics/mobile/sma/NativeVideoTracker;");
                if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/MoatFactory;->createNativeVideoTracker(Ljava/lang/String;)Lcom/moat/analytics/mobile/sma/NativeVideoTracker;");
                NativeVideoTracker nativeVideoTrackerCreateNativeVideoTracker = p1.createNativeVideoTracker(p2);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/MoatFactory;->createNativeVideoTracker(Ljava/lang/String;)Lcom/moat/analytics/mobile/sma/NativeVideoTracker;");
                return nativeVideoTrackerCreateNativeVideoTracker;
            }

            public static MoatFactory safedk_MoatFactory_create_dd2d7e6cd959cd3c9a9a6ebef8dc6898() {
                Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/MoatFactory;->create()Lcom/moat/analytics/mobile/sma/MoatFactory;");
                if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/MoatFactory;->create()Lcom/moat/analytics/mobile/sma/MoatFactory;");
                MoatFactory moatFactoryCreate = MoatFactory.create();
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/MoatFactory;->create()Lcom/moat/analytics/mobile/sma/MoatFactory;");
                return moatFactoryCreate;
            }

            public static boolean safedk_NativeVideoTracker_trackVideoAd_406a297a6ea51fd2e0168962df83b1af(NativeVideoTracker p1, Map p2, MediaPlayer p3, View p4) {
                Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/NativeVideoTracker;->trackVideoAd(Ljava/util/Map;Landroid/media/MediaPlayer;Landroid/view/View;)Z");
                if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/NativeVideoTracker;->trackVideoAd(Ljava/util/Map;Landroid/media/MediaPlayer;Landroid/view/View;)Z");
                boolean zA = p1.a(p2, p3, p4);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/NativeVideoTracker;->trackVideoAd(Ljava/util/Map;Landroid/media/MediaPlayer;Landroid/view/View;)Z");
                return zA;
            }

            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                VASTView.access$802(VASTView.this, false);
                Vector<String> imp = VASTView.access$000(VASTView.this).getImpressionTracker();
                Vector<String> start = VASTView.access$000(VASTView.this).getTrackingEvent("start");
                Vector<String> full = VASTView.access$000(VASTView.this).getTrackingEvent("fullscreen");
                if (!VASTView.access$900(VASTView.this)) {
                    SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), imp);
                    VASTView.access$902(VASTView.this, true);
                }
                if (!VASTView.access$1000(VASTView.this)) {
                    SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), start);
                    VASTView.access$1002(VASTView.this, true);
                }
                if (!VASTView.access$1100(VASTView.this)) {
                    SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), full);
                    VASTView.access$1102(VASTView.this, true);
                }
                VASTView.access$500(VASTView.this).dispatchOnRewardedVideoStarted();
                Map<String, String> moatParams = VASTView.access$1200(VASTView.this.getVastAd().getExtensions());
                if (moatParams != null && !moatParams.isEmpty() && SOMA.isInitialized()) {
                    VASTView.access$1302(VASTView.this, safedk_MoatFactory_createNativeVideoTracker_23ecfe50d45e0de76a05de2b409b561b(safedk_MoatFactory_create_dd2d7e6cd959cd3c9a9a6ebef8dc6898(), Values.MOAT_PARTNER_ID_VIDEO));
                    safedk_NativeVideoTracker_trackVideoAd_406a297a6ea51fd2e0168962df83b1af(VASTView.access$1300(VASTView.this), moatParams, p0, VASTView.this);
                }
                VASTView.access$1400(VASTView.this);
                return null;
            }
        }.execute();
    }

    private static Map<String, String> safedk_VASTView_getMoatParams_3cd270d769612fa4c6e225fc720e909d(Collection<Extension> extensions) {
        for (Extension extension : extensions) {
            if (extension.getName().equalsIgnoreCase("moat")) {
                return extension.getConf();
            }
        }
        return null;
    }

    public void safedk_VASTView_onCompletion_d0882dd02a26cbf0365446bfddd95fdd(MediaPlayer p0) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTView.5
            public static MoatAdEvent safedk_MoatAdEvent_init_ade6b7c87629212575d39b6c4680b5e2(MoatAdEventType p1) {
                Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/sma/MoatAdEventType;)V");
                if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/sma/MoatAdEventType;)V");
                MoatAdEvent moatAdEvent = new MoatAdEvent(p1);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/sma/MoatAdEventType;)V");
                return moatAdEvent;
            }

            public static void safedk_NativeVideoTracker_dispatchEvent_98abbad1141a0c4e32d9f8a281104662(NativeVideoTracker p1, MoatAdEvent p2) {
                Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/NativeVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/sma/MoatAdEvent;)V");
                if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/NativeVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/sma/MoatAdEvent;)V");
                    p1.dispatchEvent(p2);
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/NativeVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/sma/MoatAdEvent;)V");
                }
            }

            public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_COMPLETE_0ea4ad5b004d91b36b41c4b4f264730b() {
                Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/sma/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/sma/MoatAdEventType;");
                if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                    return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/sma/MoatAdEventType;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/sma/MoatAdEventType;");
                MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_COMPLETE;
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/sma/MoatAdEventType;");
                return moatAdEventType;
            }

            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (VASTView.access$1300(VASTView.this) != null) {
                    safedk_NativeVideoTracker_dispatchEvent_98abbad1141a0c4e32d9f8a281104662(VASTView.access$1300(VASTView.this), safedk_MoatAdEvent_init_ade6b7c87629212575d39b6c4680b5e2(safedk_getSField_MoatAdEventType_AD_EVT_COMPLETE_0ea4ad5b004d91b36b41c4b4f264730b()));
                }
                VASTView.access$802(VASTView.this, true);
                SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), VASTView.access$000(VASTView.this).getTrackingEvent("complete"));
                VASTView.access$500(VASTView.this).dispatchOnRewardedVideoCompleted();
                if (VASTView.access$1500(VASTView.this) != null) {
                    VASTView.access$1500(VASTView.this).onVideoFinishedPlaying();
                    return null;
                }
                return null;
            }
        }.execute();
    }

    public boolean safedk_VASTView_onError_4ec07f83c191bbcbf2aa8a0914cd2a28(MediaPlayer p0, int p1, int p2) {
        return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.video.VASTView.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Boolean process() throws Exception {
                SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), VASTView.access$000(VASTView.this).getErrorUrls());
                VASTView.access$1500(VASTView.this).onVideoFinishedPlaying();
                return false;
            }
        }.execute().booleanValue();
    }

    public boolean safedk_VASTView_onTouch_a1d622874d75be18904a85c9c7c42f9a(View p0, MotionEvent p1) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTView.7
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (VASTView.access$000(VASTView.this).getVideoClickThrough() != null) {
                    if (VASTView.this.isRewardedVideo()) {
                        if (VASTView.access$800(VASTView.this)) {
                            VASTView.this.handleMediaPlayerClick();
                            return null;
                        }
                        return null;
                    }
                    VASTView.this.handleMediaPlayerClick();
                    return null;
                }
                return null;
            }
        }.execute();
        return false;
    }

    public boolean safedk_VASTView_handleMediaPlayerClick_9020557234441868d56ef37b5e4b4250() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTView.8
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, "com.smaato");
                SmaatoSOMASDKCameraBridge.activityStartActivity(p0, p1);
            }

            public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
            }

            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), VASTView.access$000(VASTView.this).getVideoClickTracking());
                Intent browserIntent = new Intent(VASTView.this.getContext(), (Class<?>) ExpandedBannerActivity.class);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(browserIntent, ExpandedBannerActivity.EXTRA_URL, VASTView.access$000(VASTView.this).getVideoClickThrough().trim());
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(VASTView.this.getContext(), browserIntent);
                VASTView.this.getVideoAdDispatcher().dispatchOnWillOpenLandingPage();
                return null;
            }
        }.execute();
        return false;
    }

    public void safedk_VASTView_finish_31b9888f2e7628d2003e6db33cf49a28() {
        try {
            this.h.removeCallbacksAndMessages(null);
            pause();
        } catch (Exception e) {
        }
    }

    public VASTAd safedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb() {
        return this.mVastAd;
    }

    public void safedk_VASTView_setVastAd_48648f2c97c679483229990455531edf(VASTAd p0) {
        this.mVastAd = p0;
    }

    public void safedk_VASTView_destroy_c9ce0575391c5583819a7c8199d0c216() {
        try {
            if (this.videoTracker != null) {
                safedk_NativeVideoTracker_stopTracking_b6c5cf66a78b184e80d04b6247f01412(this.videoTracker);
            }
            finish();
            this.onVideoFinishedPlaying = null;
            setVastAdListener(null);
            setVastAd(null);
        } catch (Exception e) {
        }
    }
}
