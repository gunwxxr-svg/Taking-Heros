package com.bee7.gamewall.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bee7.gamewall.GameWallImpl;
import com.bee7.gamewall.GameWallView;
import com.bee7.gamewall.R;
import com.bee7.gamewall.assets.AnimFactory;
import com.bee7.gamewall.assets.AssetsManager;
import com.bee7.gamewall.assets.AssetsManagerSetBitmapTask;
import com.bee7.gamewall.assets.UnscaledBitmapLoader;
import com.bee7.gamewall.dialogs.DialogNoInternet;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnVideoRewardGeneratedListener;
import com.bee7.gamewall.views.Bee7ImageView;
import com.bee7.sdk.adunit.AbstractVideoPlayer;
import com.bee7.sdk.adunit.VideoCallbackListener;
import com.bee7.sdk.adunit.VideoPlayerInterface;
import com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public class VideoComponent extends RelativeLayout {
    private static final String TAG = null;
    private AppOffer appOffer;
    private AppOfferWithResult appOfferWithResult;
    private boolean autoPlayEnabled;
    private TextView circleCounter;
    private Bee7ImageView closeNoticeClose;
    private TextView closeNoticeContinueWatching;
    private RelativeLayout closeNoticeLayout;
    private TextView closeNoticeMessage;
    private Handler controlsHandler;
    private RelativeLayout controlsLayout;
    private ImageView ctaImage;
    private boolean ctaVisible;
    private ExoVideoPlayer.GameWallCallback gameWallCallback;
    private boolean immersiveMode;
    private RelativeLayout ingamewallCtaLayout;
    private RelativeLayout ingamewallErrorLayout;
    private TextView ingamewallVideoErrorMessage;
    private FrameLayout ingamewallVideoLayout;
    private boolean isCloseNoticeShown;
    private boolean isFullscreen;
    private OnOfferClickListener onOfferClickListener;
    private OnVideoRewardGeneratedListener onVideoRewardGeneratedListener;
    private int placeForVideo;
    private ProgressBar progressBar;
    private boolean startAlreadyReported;
    private Bee7ImageView videoClose;
    private VideoComponentCallbacks videoComponentCallbacks;
    private Bee7ImageView videoErrorPlay;
    private Bee7ImageView videoMute;
    private Bee7ImageView videoPlay;
    private VideoPlayerInterface videoPlayerInterface;
    private boolean videoUnitMode;
    private boolean videoVisible;
    private boolean watchedAlreadyReported;

    /* JADX INFO: loaded from: classes2.dex */
    public interface VideoComponentCallbacks {
        AppOffersModel getAppOffersModel();

        void onHide(View view);

        void onVideoEnd();

        void onVideoFailedEvent(String str, String str2, boolean z);

        void onVideoMuteEvent(String str, boolean z);

        void onVideoPrequalificationEnd(String str, int i, long j);

        void onVideoPrequalificationWatched(String str, int i, long j);

        void onVideoStart();

        void onVideoStartEvent(String str);
    }

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;-><clinit>()V");
            safedk_VideoComponent_clinit_5506ac344432b1000b6e3412028bf804();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoComponent(Context context) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoComponent(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoComponent(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ FrameLayout access$000(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$000(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$000(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/FrameLayout;");
        FrameLayout frameLayout = x0.ingamewallVideoLayout;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$000(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/FrameLayout;");
        return frameLayout;
    }

    static /* synthetic */ AppOffer access$100(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$100(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$100(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        AppOffer appOffer = x0.appOffer;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$100(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        return appOffer;
    }

    static /* synthetic */ boolean access$1000(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1000(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1000(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        boolean z = x0.immersiveMode;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1000(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        return z;
    }

    static /* synthetic */ RelativeLayout access$1100(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1100(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1100(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        RelativeLayout relativeLayout = x0.closeNoticeLayout;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1100(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        return relativeLayout;
    }

    static /* synthetic */ boolean access$1202(VideoComponent x0, boolean x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1202(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1202(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        boolean z = x0.isCloseNoticeShown = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1202(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        return z;
    }

    static /* synthetic */ OnVideoRewardGeneratedListener access$1300(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1300(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1300(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;");
        OnVideoRewardGeneratedListener onVideoRewardGeneratedListener = x0.onVideoRewardGeneratedListener;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1300(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;");
        return onVideoRewardGeneratedListener;
    }

    static /* synthetic */ Handler access$1400(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1400(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1400(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/os/Handler;");
        Handler handler = x0.controlsHandler;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1400(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/os/Handler;");
        return handler;
    }

    static /* synthetic */ Handler access$1402(VideoComponent x0, Handler x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1402(Lcom/bee7/gamewall/video/VideoComponent;Landroid/os/Handler;)Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1402(Lcom/bee7/gamewall/video/VideoComponent;Landroid/os/Handler;)Landroid/os/Handler;");
        Handler handler = x0.controlsHandler = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1402(Lcom/bee7/gamewall/video/VideoComponent;Landroid/os/Handler;)Landroid/os/Handler;");
        return handler;
    }

    static /* synthetic */ boolean access$1500(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1500(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1500(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        boolean z = x0.isFullscreen;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1500(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        return z;
    }

    static /* synthetic */ RelativeLayout access$1600(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1600(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1600(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        RelativeLayout relativeLayout = x0.ingamewallCtaLayout;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1600(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        return relativeLayout;
    }

    static /* synthetic */ VideoPlayerInterface access$1700(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1700(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/sdk/adunit/VideoPlayerInterface;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1700(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/sdk/adunit/VideoPlayerInterface;");
        VideoPlayerInterface videoPlayerInterface = x0.videoPlayerInterface;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1700(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/sdk/adunit/VideoPlayerInterface;");
        return videoPlayerInterface;
    }

    static /* synthetic */ VideoPlayerInterface access$1702(VideoComponent x0, VideoPlayerInterface x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1702(Lcom/bee7/gamewall/video/VideoComponent;Lcom/bee7/sdk/adunit/VideoPlayerInterface;)Lcom/bee7/sdk/adunit/VideoPlayerInterface;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1702(Lcom/bee7/gamewall/video/VideoComponent;Lcom/bee7/sdk/adunit/VideoPlayerInterface;)Lcom/bee7/sdk/adunit/VideoPlayerInterface;");
        VideoPlayerInterface videoPlayerInterface = x0.videoPlayerInterface = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1702(Lcom/bee7/gamewall/video/VideoComponent;Lcom/bee7/sdk/adunit/VideoPlayerInterface;)Lcom/bee7/sdk/adunit/VideoPlayerInterface;");
        return videoPlayerInterface;
    }

    static /* synthetic */ void access$1800(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1800(Lcom/bee7/gamewall/video/VideoComponent;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1800(Lcom/bee7/gamewall/video/VideoComponent;)V");
            x0.showTimedControlsVisibility();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1800(Lcom/bee7/gamewall/video/VideoComponent;)V");
        }
    }

    static /* synthetic */ TextView access$1900(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$1900(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$1900(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/TextView;");
        TextView textView = x0.circleCounter;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$1900(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/TextView;");
        return textView;
    }

    static /* synthetic */ VideoComponentCallbacks access$200(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$200(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/video/VideoComponent$VideoComponentCallbacks;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$200(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/video/VideoComponent$VideoComponentCallbacks;");
        VideoComponentCallbacks videoComponentCallbacks = x0.videoComponentCallbacks;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$200(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/video/VideoComponent$VideoComponentCallbacks;");
        return videoComponentCallbacks;
    }

    static /* synthetic */ void access$2000(VideoComponent x0, AppOffer x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$2000(Lcom/bee7/gamewall/video/VideoComponent;Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$2000(Lcom/bee7/gamewall/video/VideoComponent;Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
            x0.setOfferIconAsCreative(x1);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$2000(Lcom/bee7/gamewall/video/VideoComponent;Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        }
    }

    static /* synthetic */ boolean access$2100(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$2100(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$2100(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        boolean z = x0.autoPlayEnabled;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$2100(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        return z;
    }

    static /* synthetic */ boolean access$2102(VideoComponent x0, boolean x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$2102(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$2102(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        boolean z = x0.autoPlayEnabled = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$2102(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        return z;
    }

    static /* synthetic */ Bee7ImageView access$2200(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$2200(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Bee7ImageView) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/views/Bee7ImageView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$2200(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        Bee7ImageView bee7ImageView = x0.videoPlay;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$2200(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        return bee7ImageView;
    }

    static /* synthetic */ OnOfferClickListener access$2300(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$2300(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/interfaces/OnOfferClickListener;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$2300(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/interfaces/OnOfferClickListener;");
        OnOfferClickListener onOfferClickListener = x0.onOfferClickListener;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$2300(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/interfaces/OnOfferClickListener;");
        return onOfferClickListener;
    }

    static /* synthetic */ AppOfferWithResult access$2400(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$2400(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$2400(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
        AppOfferWithResult appOfferWithResult = x0.appOfferWithResult;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$2400(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
        return appOfferWithResult;
    }

    static /* synthetic */ Bee7ImageView access$2500(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$2500(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Bee7ImageView) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/views/Bee7ImageView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$2500(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        Bee7ImageView bee7ImageView = x0.videoMute;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$2500(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        return bee7ImageView;
    }

    static /* synthetic */ Bee7ImageView access$2600(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$2600(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Bee7ImageView) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/views/Bee7ImageView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$2600(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        Bee7ImageView bee7ImageView = x0.videoClose;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$2600(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        return bee7ImageView;
    }

    static /* synthetic */ Bee7ImageView access$2700(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$2700(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Bee7ImageView) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/views/Bee7ImageView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$2700(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        Bee7ImageView bee7ImageView = x0.closeNoticeClose;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$2700(Lcom/bee7/gamewall/video/VideoComponent;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        return bee7ImageView;
    }

    static /* synthetic */ void access$2800(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$2800(Lcom/bee7/gamewall/video/VideoComponent;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$2800(Lcom/bee7/gamewall/video/VideoComponent;)V");
            x0.hideControlsVisibility();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$2800(Lcom/bee7/gamewall/video/VideoComponent;)V");
        }
    }

    static /* synthetic */ RelativeLayout access$300(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$300(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$300(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        RelativeLayout relativeLayout = x0.controlsLayout;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$300(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        return relativeLayout;
    }

    static /* synthetic */ boolean access$400(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$400(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$400(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        boolean z = x0.videoUnitMode;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$400(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        return z;
    }

    static /* synthetic */ RelativeLayout access$500(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$500(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$500(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        RelativeLayout relativeLayout = x0.ingamewallErrorLayout;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$500(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/RelativeLayout;");
        return relativeLayout;
    }

    static /* synthetic */ ImageView access$600(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$600(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$600(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/ImageView;");
        ImageView imageView = x0.ctaImage;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$600(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/ImageView;");
        return imageView;
    }

    static /* synthetic */ boolean access$702(VideoComponent x0, boolean x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$702(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$702(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        boolean z = x0.ctaVisible = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$702(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        return z;
    }

    static /* synthetic */ boolean access$800(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$800(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$800(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        boolean z = x0.videoVisible;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$800(Lcom/bee7/gamewall/video/VideoComponent;)Z");
        return z;
    }

    static /* synthetic */ boolean access$802(VideoComponent x0, boolean x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$802(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$802(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        boolean z = x0.videoVisible = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$802(Lcom/bee7/gamewall/video/VideoComponent;Z)Z");
        return z;
    }

    static /* synthetic */ ProgressBar access$900(VideoComponent x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->access$900(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/ProgressBar;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new ProgressBar(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->access$900(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/ProgressBar;");
        ProgressBar progressBar = x0.progressBar;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->access$900(Lcom/bee7/gamewall/video/VideoComponent;)Landroid/widget/ProgressBar;");
        return progressBar;
    }

    private int getProgress() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->getProgress()I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->getProgress()I");
        int iSafedk_VideoComponent_getProgress_1a8dd7f53e0ba98fa0ef2c61e5800dc1 = safedk_VideoComponent_getProgress_1a8dd7f53e0ba98fa0ef2c61e5800dc1();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->getProgress()I");
        return iSafedk_VideoComponent_getProgress_1a8dd7f53e0ba98fa0ef2c61e5800dc1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideControlsVisibility() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->hideControlsVisibility()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->hideControlsVisibility()V");
            safedk_VideoComponent_hideControlsVisibility_ff65ee5a39450546f6f150a5cd946f35();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->hideControlsVisibility()V");
        }
    }

    private void init(Context context) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->init(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->init(Landroid/content/Context;)V");
            safedk_VideoComponent_init_dbe0a6e4e74f59b34118372cd879e2a9(context);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->init(Landroid/content/Context;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOfferIconAsCreative(AppOffer appOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->setOfferIconAsCreative(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->setOfferIconAsCreative(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
            safedk_VideoComponent_setOfferIconAsCreative_1339d688bafac43f8734813b507dfbdc(appOffer);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->setOfferIconAsCreative(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTimedControlsVisibility() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->showTimedControlsVisibility()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->showTimedControlsVisibility()V");
            safedk_VideoComponent_showTimedControlsVisibility_0275a1a0d942b72cc634a7bf4b089df4();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->showTimedControlsVisibility()V");
        }
    }

    public boolean isAutoPlayEnabled() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->isAutoPlayEnabled()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->isAutoPlayEnabled()Z");
        boolean zSafedk_VideoComponent_isAutoPlayEnabled_33b0b143155c7737289afa7ad6d28f21 = safedk_VideoComponent_isAutoPlayEnabled_33b0b143155c7737289afa7ad6d28f21();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->isAutoPlayEnabled()Z");
        return zSafedk_VideoComponent_isAutoPlayEnabled_33b0b143155c7737289afa7ad6d28f21;
    }

    public boolean isCloseNoticeShown() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->isCloseNoticeShown()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->isCloseNoticeShown()Z");
        boolean zSafedk_VideoComponent_isCloseNoticeShown_b8a80391bc05954c91a3bfd5433b0eba = safedk_VideoComponent_isCloseNoticeShown_b8a80391bc05954c91a3bfd5433b0eba();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->isCloseNoticeShown()Z");
        return zSafedk_VideoComponent_isCloseNoticeShown_b8a80391bc05954c91a3bfd5433b0eba;
    }

    public boolean isCtaShowing() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->isCtaShowing()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->isCtaShowing()Z");
        boolean zSafedk_VideoComponent_isCtaShowing_48a9dbb062379dfa2ca4ae9959828641 = safedk_VideoComponent_isCtaShowing_48a9dbb062379dfa2ca4ae9959828641();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->isCtaShowing()Z");
        return zSafedk_VideoComponent_isCtaShowing_48a9dbb062379dfa2ca4ae9959828641;
    }

    public boolean isVideoPlaying() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->isVideoPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->isVideoPlaying()Z");
        boolean zSafedk_VideoComponent_isVideoPlaying_64fc4795de60cb344258ef6bc8308ef6 = safedk_VideoComponent_isVideoPlaying_64fc4795de60cb344258ef6bc8308ef6();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->isVideoPlaying()Z");
        return zSafedk_VideoComponent_isVideoPlaying_64fc4795de60cb344258ef6bc8308ef6;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->onDetachedFromWindow()V");
        safedk_VideoComponent_onDetachedFromWindow_b7139f722fa8964cc0678a43d2ccfba7();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->onDetachedFromWindow()V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void onPause() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->onPause()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->onPause()V");
            safedk_VideoComponent_onPause_05942de84b21b631b97c73e240e5f72f();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->onPause()V");
        }
    }

    public void onResume() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->onResume()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->onResume()V");
            safedk_VideoComponent_onResume_5e6486bba7845ed934cc780a0e82fd26();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->onResume()V");
        }
    }

    public void remove() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->remove()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->remove()V");
            safedk_VideoComponent_remove_2587af12bdeda24d0cbe2062a96736fa();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->remove()V");
        }
    }

    public boolean replayVideo() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->replayVideo()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->replayVideo()Z");
        boolean zSafedk_VideoComponent_replayVideo_b892afdca61e46ecb43713bd8af0a75b = safedk_VideoComponent_replayVideo_b892afdca61e46ecb43713bd8af0a75b();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->replayVideo()Z");
        return zSafedk_VideoComponent_replayVideo_b892afdca61e46ecb43713bd8af0a75b;
    }

    public void reportVideoMuteEvent(boolean mute) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->reportVideoMuteEvent(Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->reportVideoMuteEvent(Z)V");
            safedk_VideoComponent_reportVideoMuteEvent_694b495b8dedea3500164298a1f5e677(mute);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->reportVideoMuteEvent(Z)V");
        }
    }

    public void reportVideoStartEvent() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->reportVideoStartEvent()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->reportVideoStartEvent()V");
            safedk_VideoComponent_reportVideoStartEvent_eaee41f799e69dcf5fa11d80822a7d25();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->reportVideoStartEvent()V");
        }
    }

    public void reportVideoWatchedEvent() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->reportVideoWatchedEvent()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->reportVideoWatchedEvent()V");
            safedk_VideoComponent_reportVideoWatchedEvent_e1bc2584f1b9f8b01b1b6b28be795a6d();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->reportVideoWatchedEvent()V");
        }
    }

    public void setVideoUnitMode(boolean videoUnitMode) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->setVideoUnitMode(Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->setVideoUnitMode(Z)V");
            safedk_VideoComponent_setVideoUnitMode_f261cd967b94bea6efdea71192cce3de(videoUnitMode);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->setVideoUnitMode(Z)V");
        }
    }

    public void setup(AppOffer _appOffer, OnOfferClickListener _onOfferClickListener, OnVideoRewardGeneratedListener _onVideoRewardGeneratedListener, AppOfferWithResult _appOfferWithResult, VideoComponentCallbacks _videoComponentCallbacks, ExoVideoPlayer.GameWallCallback _gameWallCallback, boolean _immersiveMode, boolean waitForVideoShow) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->setup(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;Lcom/bee7/gamewall/video/VideoComponent$VideoComponentCallbacks;Lcom/bee7/sdk/adunit/exoplayer/ExoVideoPlayer$GameWallCallback;ZZ)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->setup(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;Lcom/bee7/gamewall/video/VideoComponent$VideoComponentCallbacks;Lcom/bee7/sdk/adunit/exoplayer/ExoVideoPlayer$GameWallCallback;ZZ)V");
            safedk_VideoComponent_setup_943c12bfc2fc97d2f6deb8b2eccb32db(_appOffer, _onOfferClickListener, _onVideoRewardGeneratedListener, _appOfferWithResult, _videoComponentCallbacks, _gameWallCallback, _immersiveMode, waitForVideoShow);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->setup(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;Lcom/bee7/gamewall/video/VideoComponent$VideoComponentCallbacks;Lcom/bee7/sdk/adunit/exoplayer/ExoVideoPlayer$GameWallCallback;ZZ)V");
        }
    }

    public void setup(AppOffer _appOffer, OnOfferClickListener _onOfferClickListener, OnVideoRewardGeneratedListener _onVideoRewardGeneratedListener, AppOfferWithResult _appOfferWithResult, VideoComponentCallbacks _videoComponentCallbacks, ExoVideoPlayer.GameWallCallback _gameWallCallback, boolean _immersiveMode, boolean waitForVideoShow, boolean autoPlay) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->setup(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;Lcom/bee7/gamewall/video/VideoComponent$VideoComponentCallbacks;Lcom/bee7/sdk/adunit/exoplayer/ExoVideoPlayer$GameWallCallback;ZZZ)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->setup(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;Lcom/bee7/gamewall/video/VideoComponent$VideoComponentCallbacks;Lcom/bee7/sdk/adunit/exoplayer/ExoVideoPlayer$GameWallCallback;ZZZ)V");
            safedk_VideoComponent_setup_ebeff186c9b14e33d53bcfad9f964fc7(_appOffer, _onOfferClickListener, _onVideoRewardGeneratedListener, _appOfferWithResult, _videoComponentCallbacks, _gameWallCallback, _immersiveMode, waitForVideoShow, autoPlay);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->setup(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;Lcom/bee7/gamewall/video/VideoComponent$VideoComponentCallbacks;Lcom/bee7/sdk/adunit/exoplayer/ExoVideoPlayer$GameWallCallback;ZZZ)V");
        }
    }

    public void showCloseButton(boolean show) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->showCloseButton(Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->showCloseButton(Z)V");
            safedk_VideoComponent_showCloseButton_3c24dc3c2415702e52931fca5a3bed3f(show);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->showCloseButton(Z)V");
        }
    }

    public void showCloseNotice() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->showCloseNotice()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->showCloseNotice()V");
            safedk_VideoComponent_showCloseNotice_e56d87af96ce9a697dc6987edbed2311();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->showCloseNotice()V");
        }
    }

    public void showCloseNoticeCloseButton(boolean show) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->showCloseNoticeCloseButton(Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->showCloseNoticeCloseButton(Z)V");
            safedk_VideoComponent_showCloseNoticeCloseButton_1a9ce9a952834f41c94c0e41d3d0d5a8(show);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->showCloseNoticeCloseButton(Z)V");
        }
    }

    public void showVideo() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;->showVideo()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/video/VideoComponent;->showVideo()V");
            safedk_VideoComponent_showVideo_274c917cab801021b8ea9b3763206a27();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/video/VideoComponent;->showVideo()V");
        }
    }

    static void safedk_VideoComponent_clinit_5506ac344432b1000b6e3412028bf804() {
        TAG = VideoComponent.class.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VideoComponent(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.ctaVisible = false;
        this.videoVisible = false;
        this.isCloseNoticeShown = false;
        this.watchedAlreadyReported = false;
        this.startAlreadyReported = false;
        this.placeForVideo = 0;
        this.immersiveMode = false;
        init(p1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VideoComponent(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.ctaVisible = false;
        this.videoVisible = false;
        this.isCloseNoticeShown = false;
        this.watchedAlreadyReported = false;
        this.startAlreadyReported = false;
        this.placeForVideo = 0;
        this.immersiveMode = false;
        init(p1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private VideoComponent(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/video/VideoComponent;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.ctaVisible = false;
        this.videoVisible = false;
        this.isCloseNoticeShown = false;
        this.watchedAlreadyReported = false;
        this.startAlreadyReported = false;
        this.placeForVideo = 0;
        this.immersiveMode = false;
        init(p1);
    }

    private void safedk_VideoComponent_init_dbe0a6e4e74f59b34118372cd879e2a9(Context p0) {
        LayoutInflater inflater = (LayoutInflater) p0.getSystemService("layout_inflater");
        inflater.inflate(R.layout.gamewall_video_component, (ViewGroup) this, true);
        this.ctaImage = (ImageView) findViewById(R.id.gamewallGamesListCTAImage);
        this.ingamewallVideoLayout = (FrameLayout) findViewById(R.id.ingamewall_video_layout);
        this.progressBar = (ProgressBar) findViewById(R.id.progressBar);
        this.controlsLayout = (RelativeLayout) findViewById(R.id.ingamewall_controls_layout);
        this.videoMute = (Bee7ImageView) findViewById(R.id.ingamewall_video_mute);
        this.circleCounter = (TextView) findViewById(R.id.ingamewall_video_counter);
        this.closeNoticeLayout = (RelativeLayout) findViewById(R.id.ingamewall_video_notice_layout);
        this.closeNoticeMessage = (TextView) findViewById(R.id.ingamewall_video_notice_message);
        this.closeNoticeContinueWatching = (TextView) findViewById(R.id.ingamewall_video_notice_text);
        this.ingamewallCtaLayout = (RelativeLayout) findViewById(R.id.ingamewall_cta_layout);
        this.videoClose = (Bee7ImageView) findViewById(R.id.ingamewall_video_close);
        this.closeNoticeClose = (Bee7ImageView) findViewById(R.id.ingamewall_close_notice_close);
        this.videoPlay = (Bee7ImageView) findViewById(R.id.ingamewall_video_play);
        this.ingamewallErrorLayout = (RelativeLayout) findViewById(R.id.ingamewall_video_error_layout);
        this.ingamewallVideoErrorMessage = (TextView) findViewById(R.id.ingamewall_video_error_message);
        this.videoErrorPlay = (Bee7ImageView) findViewById(R.id.ingamewall_video_error_play);
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.closeNoticeMessage.setTypeface(typeface);
                this.closeNoticeContinueWatching.setTypeface(typeface);
                if (this.ingamewallVideoErrorMessage != null) {
                    this.ingamewallVideoErrorMessage.setTypeface(typeface);
                }
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        this.controlsHandler = new Handler();
        if (getContext().getSharedPreferences(AbstractVideoPlayer.PREF_COM_PLAYER, 0).getBoolean(AbstractVideoPlayer.PREF_PLAYER_MUTE_CONF_KEY, false)) {
            this.videoMute.setImageDrawable(getResources().getDrawable(R.drawable.bee7_btn_sound_off));
        } else {
            this.videoMute.setImageDrawable(getResources().getDrawable(R.drawable.bee7_btn_sound_on));
        }
        this.videoUnitMode = false;
    }

    public void safedk_VideoComponent_setup_943c12bfc2fc97d2f6deb8b2eccb32db(AppOffer p0, OnOfferClickListener p1, OnVideoRewardGeneratedListener p2, AppOfferWithResult p3, VideoComponentCallbacks p4, ExoVideoPlayer.GameWallCallback p5, boolean p6, boolean p7) {
        setup(p0, p1, p2, p3, p4, p5, p6, p7, true);
    }

    public void safedk_VideoComponent_setup_ebeff186c9b14e33d53bcfad9f964fc7(AppOffer p0, OnOfferClickListener p1, OnVideoRewardGeneratedListener p2, AppOfferWithResult p3, VideoComponentCallbacks p4, ExoVideoPlayer.GameWallCallback p5, boolean p6, boolean p7, boolean p8) {
        this.isFullscreen = false;
        this.immersiveMode = p6;
        this.appOffer = p0;
        this.onOfferClickListener = p1;
        this.onVideoRewardGeneratedListener = p2;
        this.appOfferWithResult = p3;
        this.videoComponentCallbacks = p4;
        this.gameWallCallback = p5;
        this.autoPlayEnabled = p8;
        if (!this.isFullscreen) {
            WindowManager wm = (WindowManager) getContext().getSystemService("window");
            Display display = wm.getDefaultDisplay();
            if (com.bee7.gamewall.Utils.isPortrate(getContext())) {
                com.bee7.sdk.common.util.Logger.debug("placeForVideo", "width " + display.getWidth(), new Object[0]);
                this.placeForVideo = display.getWidth();
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(this.placeForVideo, AnimFactory.getVideoViewHeight(this.placeForVideo));
                setLayoutParams(params);
            } else {
                com.bee7.sdk.common.util.Logger.debug("placeForVideo", "height " + display.getHeight(), new Object[0]);
                this.placeForVideo = (((((((display.getHeight() - getResources().getDimensionPixelSize(R.dimen.bee7_dialog_vertical_margin)) - getResources().getDimensionPixelSize(R.dimen.bee7_dialog_vertical_margin)) - getResources().getDimensionPixelSize(R.dimen.bee7_ingamewall_video_margin_vertical)) - getResources().getDimensionPixelSize(R.dimen.bee7_ingamewall_video_margin_vertical)) - getResources().getDimensionPixelSize(R.dimen.bee7_video_dialog_icon_size)) - getResources().getDimensionPixelSize(R.dimen.bee7_dialog_vertical_item_spacing)) - getResources().getDimensionPixelSize(R.dimen.bee7_dialog_dl_button_height)) - getResources().getDimensionPixelSize(R.dimen.bee7_dialog_vertical_item_spacing);
                LinearLayout.LayoutParams params2 = new LinearLayout.LayoutParams(AnimFactory.getVideoViewWidth(this.placeForVideo), this.placeForVideo);
                setLayoutParams(params2);
            }
        }
        this.videoPlayerInterface = new ExoVideoPlayer(getContext(), this.appOffer.getVideoUrl(), 0L, false, true, p7, new VideoCallbackListener() { // from class: com.bee7.gamewall.video.VideoComponent.1
            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            @TargetApi(11)
            public ViewGroup onSurfaceView(TextureView surfaceView) {
                VideoComponent.access$000(VideoComponent.this).removeAllViews();
                VideoComponent.access$000(VideoComponent.this).setAlpha(0.0f);
                FrameLayout frameLayoutAccess$000 = VideoComponent.access$000(VideoComponent.this);
                if (surfaceView != null) {
                    frameLayoutAccess$000.addView(surfaceView);
                }
                return VideoComponent.access$000(VideoComponent.this);
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onError(String e, boolean isVideoDisabled) {
                com.bee7.sdk.common.util.Logger.debug("ExoVideoPlayer", "onError: " + e + ", isVideoDisabled: " + isVideoDisabled, new Object[0]);
                VideoComponent.access$200(VideoComponent.this).onVideoFailedEvent(VideoComponent.access$100(VideoComponent.this).getId(), e, isVideoDisabled);
                if (VideoComponent.access$300(VideoComponent.this) != null) {
                    VideoComponent.access$300(VideoComponent.this).setVisibility(4);
                }
                if (VideoComponent.access$400(VideoComponent.this)) {
                    VideoComponent.access$500(VideoComponent.this).setVisibility(0);
                } else {
                    VideoComponent.access$600(VideoComponent.this).setVisibility(0);
                    VideoComponent.access$702(VideoComponent.this, true);
                }
                VideoComponent.access$802(VideoComponent.this, false);
                VideoComponent.access$900(VideoComponent.this).setVisibility(8);
                if (!Utils.isOnline(VideoComponent.this.getContext()) && !VideoComponent.access$400(VideoComponent.this)) {
                    new DialogNoInternet(VideoComponent.this.getContext(), VideoComponent.access$1000(VideoComponent.this)).show();
                    onVideoEnd(0, false);
                    VideoComponent.access$802(VideoComponent.this, false);
                }
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onVideoEnd(int videoPlayed, boolean error) {
                if (VideoComponent.access$1100(VideoComponent.this).isShown()) {
                    VideoComponent.access$1100(VideoComponent.this).setVisibility(8);
                    VideoComponent.access$1202(VideoComponent.this, false);
                }
                VideoComponent.this.reportVideoWatchedEvent();
                if (VideoComponent.access$100(VideoComponent.this) != null && !error && VideoComponent.access$1300(VideoComponent.this) != null && videoPlayed >= 90 && (VideoComponent.access$200(VideoComponent.this).getAppOffersModel().getVideoPrequaificationlType() == AppOffersModel.VideoPrequalType.FULLSCREEN_REWARD || VideoComponent.access$200(VideoComponent.this).getAppOffersModel().getVideoPrequaificationlType() == AppOffersModel.VideoPrequalType.INLINE_REWARD)) {
                    VideoComponent.access$1300(VideoComponent.this).onVideoRewardGenerated(VideoComponent.access$100(VideoComponent.this));
                }
                if (VideoComponent.access$1400(VideoComponent.this) != null) {
                    VideoComponent.access$1400(VideoComponent.this).removeCallbacksAndMessages(null);
                }
                if (!error) {
                    if (VideoComponent.access$1500(VideoComponent.this)) {
                        VideoComponent.access$1600(VideoComponent.this).setVisibility(0);
                    }
                    VideoComponent.access$600(VideoComponent.this).setVisibility(0);
                    VideoComponent.access$000(VideoComponent.this).setVisibility(8);
                    VideoComponent.access$300(VideoComponent.this).setVisibility(8);
                    VideoComponent.access$702(VideoComponent.this, true);
                    if (VideoComponent.access$200(VideoComponent.this) != null) {
                        VideoComponent.access$200(VideoComponent.this).onVideoEnd();
                    }
                    Animation videoViewHideAnim = AnimFactory.createAlphaHide(VideoComponent.access$000(VideoComponent.this));
                    videoViewHideAnim.setDuration(550L);
                    videoViewHideAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.gamewall.video.VideoComponent.1.1
                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                            if (VideoComponent.access$000(VideoComponent.this) != null) {
                                VideoComponent.access$000(VideoComponent.this).setVisibility(8);
                                VideoComponent.access$000(VideoComponent.this).removeAllViews();
                            }
                            System.gc();
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation) {
                        }
                    });
                    VideoComponent.access$802(VideoComponent.this, false);
                    VideoComponent.access$000(VideoComponent.this).startAnimation(videoViewHideAnim);
                    if (VideoComponent.access$1700(VideoComponent.this) != null) {
                        VideoComponent.access$1700(VideoComponent.this).onDestroy();
                    }
                    VideoComponent.access$1702(VideoComponent.this, null);
                    if (VideoComponent.access$1400(VideoComponent.this) != null) {
                        VideoComponent.access$1400(VideoComponent.this).removeCallbacksAndMessages(null);
                    }
                    VideoComponent.access$1402(VideoComponent.this, null);
                }
                VideoComponent.this.setKeepScreenOn(false);
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onVideoStart() {
                VideoComponent.access$1800(VideoComponent.this);
                VideoComponent.this.reportVideoStartEvent();
                if (VideoComponent.access$200(VideoComponent.this) != null) {
                    VideoComponent.access$200(VideoComponent.this).onVideoStart();
                }
                if (VideoComponent.access$1600(VideoComponent.this) != null) {
                    VideoComponent.access$1600(VideoComponent.this).setVisibility(8);
                }
                if (!VideoComponent.access$800(VideoComponent.this)) {
                    Animation videoViewHideAnim = AnimFactory.createAlphaShow(VideoComponent.access$000(VideoComponent.this), false);
                    videoViewHideAnim.setDuration(550L);
                    videoViewHideAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.gamewall.video.VideoComponent.1.2
                        @Override // android.view.animation.Animation.AnimationListener
                        @TargetApi(11)
                        public void onAnimationStart(Animation animation) {
                            if (VideoComponent.access$000(VideoComponent.this) != null) {
                                VideoComponent.access$000(VideoComponent.this).setVisibility(0);
                            }
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation) {
                        }
                    });
                    VideoComponent.access$802(VideoComponent.this, true);
                    VideoComponent.access$000(VideoComponent.this).startAnimation(videoViewHideAnim);
                }
                VideoComponent.this.setKeepScreenOn(true);
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onBuffer(boolean buffering) {
                if (buffering) {
                    VideoComponent.access$900(VideoComponent.this).setVisibility(0);
                } else {
                    VideoComponent.access$900(VideoComponent.this).setVisibility(8);
                }
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onTimeToEndUpdate(long progress) {
                if (VideoComponent.access$1900(VideoComponent.this) != null) {
                    VideoComponent.access$1900(VideoComponent.this).setText(String.valueOf(progress));
                }
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onProgress(long progress, long max) {
            }
        }, this.videoComponentCallbacks.getAppOffersModel().getVideoPrequalGlobalConfig(), this.gameWallCallback);
        if (!TextUtils.isEmpty(this.appOffer.getCreativeUrl())) {
            try {
                URL cUrl = new URL(this.appOffer.getCreativeUrl());
                AssetsManagerSetBitmapTask task = new AssetsManagerSetBitmapTask(cUrl, getContext()) { // from class: com.bee7.gamewall.video.VideoComponent.2
                    @Override // com.bee7.gamewall.assets.AssetsManagerSetBitmapTask
                    public void bitmapLoadedPost(Bitmap bitmap) {
                        if (bitmap != null && VideoComponent.access$600(VideoComponent.this) != null) {
                            VideoComponent.access$600(VideoComponent.this).setImageBitmap(bitmap);
                        } else {
                            VideoComponent.access$2000(VideoComponent.this, VideoComponent.access$100(VideoComponent.this));
                        }
                    }
                };
                task.setParams(this.appOffer);
                AssetsManager.getInstance().runEndScreenTask(task, AnimFactory.getVideoViewHeight(this.placeForVideo), this.placeForVideo);
            } catch (Exception e) {
                setOfferIconAsCreative(this.appOffer);
            }
        } else {
            setOfferIconAsCreative(this.appOffer);
        }
        this.ingamewallVideoLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoComponent.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                synchronized (GameWallView.lastClickSync) {
                    if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 1000) {
                        GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        return;
                    }
                    if (!VideoComponent.access$2100(VideoComponent.this) && VideoComponent.access$2200(VideoComponent.this) != null) {
                        VideoComponent.access$2102(VideoComponent.this, true);
                        VideoComponent.access$2200(VideoComponent.this).setVisibility(8);
                        VideoComponent.access$1700(VideoComponent.this).resumeVideo();
                    } else {
                        GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        if (VideoComponent.access$2300(VideoComponent.this) != null) {
                            VideoComponent.access$2300(VideoComponent.this).onOfferClick(VideoComponent.access$100(VideoComponent.this), VideoComponent.access$2400(VideoComponent.this), true, Publisher.AppOfferStartOrigin.DIALOG_VIDEO);
                        }
                    }
                }
            }
        });
        this.closeNoticeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoComponent.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                VideoComponent.access$1100(VideoComponent.this).setVisibility(8);
                VideoComponent.access$1202(VideoComponent.this, false);
                if (VideoComponent.access$1700(VideoComponent.this) != null) {
                    if (VideoComponent.access$1700(VideoComponent.this).isVideoAtEnd()) {
                        VideoComponent.access$1700(VideoComponent.this).seekToVideonEnd(RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
                    } else {
                        VideoComponent.access$1700(VideoComponent.this).resumeVideo();
                    }
                }
            }
        });
        this.closeNoticeContinueWatching.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoComponent.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                VideoComponent.access$1100(VideoComponent.this).setVisibility(8);
                VideoComponent.access$1202(VideoComponent.this, false);
                if (VideoComponent.access$1700(VideoComponent.this) != null) {
                    if (VideoComponent.access$1700(VideoComponent.this).isVideoAtEnd()) {
                        VideoComponent.access$1700(VideoComponent.this).seekToVideonEnd(RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
                    } else {
                        VideoComponent.access$1700(VideoComponent.this).resumeVideo();
                    }
                }
            }
        });
        this.videoMute.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoComponent.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (VideoComponent.access$1700(VideoComponent.this) != null && VideoComponent.access$1700(VideoComponent.this).toggleSound(true)) {
                    VideoComponent.access$2500(VideoComponent.this).setImageDrawable(VideoComponent.this.getResources().getDrawable(R.drawable.bee7_btn_sound_on));
                    VideoComponent.this.reportVideoMuteEvent(false);
                } else {
                    VideoComponent.access$2500(VideoComponent.this).setImageDrawable(VideoComponent.this.getResources().getDrawable(R.drawable.bee7_btn_sound_off));
                    VideoComponent.this.reportVideoMuteEvent(true);
                }
            }
        });
        this.ctaImage.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoComponent.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (VideoComponent.access$2300(VideoComponent.this) != null) {
                    synchronized (GameWallView.lastClickSync) {
                        if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 1000) {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        } else {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                            VideoComponent.access$2300(VideoComponent.this).onOfferClick(VideoComponent.access$100(VideoComponent.this), VideoComponent.access$2400(VideoComponent.this), true, Publisher.AppOfferStartOrigin.DIALOG_VIDEO_IMG_BTN);
                        }
                    }
                }
            }
        });
        if (this.videoClose != null) {
            this.videoClose.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoComponent.8
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (VideoComponent.access$200(VideoComponent.this) != null) {
                        VideoComponent.access$200(VideoComponent.this).onHide(VideoComponent.access$2600(VideoComponent.this));
                    }
                }
            });
        }
        if (this.closeNoticeClose != null) {
            this.closeNoticeClose.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoComponent.9
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (VideoComponent.access$200(VideoComponent.this) != null) {
                        VideoComponent.access$200(VideoComponent.this).onHide(VideoComponent.access$2700(VideoComponent.this));
                    }
                }
            });
        }
        if (this.videoPlay != null) {
            this.videoPlay.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoComponent.10
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    VideoComponent.access$2200(VideoComponent.this).setVisibility(8);
                    VideoComponent.access$2102(VideoComponent.this, true);
                    VideoComponent.access$1700(VideoComponent.this).resumeVideo();
                }
            });
        }
        if (this.ingamewallErrorLayout != null) {
            this.ingamewallErrorLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoComponent.11
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (Utils.isOnline(VideoComponent.this.getContext())) {
                        VideoComponent.access$2102(VideoComponent.this, true);
                        VideoComponent.access$500(VideoComponent.this).setVisibility(8);
                        VideoComponent.access$1700(VideoComponent.this).showVideo();
                    }
                }
            });
        }
        if (this.videoErrorPlay != null) {
            this.videoErrorPlay.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.video.VideoComponent.12
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (Utils.isOnline(VideoComponent.this.getContext())) {
                        VideoComponent.access$2102(VideoComponent.this, true);
                        VideoComponent.access$500(VideoComponent.this).setVisibility(8);
                        VideoComponent.access$1700(VideoComponent.this).showVideo();
                    }
                }
            });
        }
    }

    private void safedk_VideoComponent_setOfferIconAsCreative_1339d688bafac43f8734813b507dfbdc(AppOffer p0) {
        if (p0 != null) {
            UnscaledBitmapLoader.ScreenDPI screenDPI = UnscaledBitmapLoader.ScreenDPI.DENSITY_XXXHDPI;
            AppOffer.IconUrlSize iconUrlSize = GameWallImpl.getAppOfIconUrlSize(getResources());
            AssetsManagerSetBitmapTask task = new AssetsManagerSetBitmapTask(p0.getIconUrl(iconUrlSize), getContext()) { // from class: com.bee7.gamewall.video.VideoComponent.13
                @Override // com.bee7.gamewall.assets.AssetsManagerSetBitmapTask
                public void bitmapLoadedPost(Bitmap bitmap) {
                    if (VideoComponent.access$600(VideoComponent.this) != null) {
                        VideoComponent.access$600(VideoComponent.this).setImageBitmap(bitmap);
                    }
                }
            };
            task.setParams(p0);
            task.setSourceImageDPI(screenDPI);
            AssetsManager.getInstance().runIconTask(task);
        }
    }

    private void safedk_VideoComponent_showTimedControlsVisibility_0275a1a0d942b72cc634a7bf4b089df4() {
        this.controlsLayout.setVisibility(0);
        if (this.videoPlay != null) {
            if (!this.autoPlayEnabled) {
                this.videoPlay.setVisibility(0);
            } else {
                this.videoPlay.setVisibility(8);
            }
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.controlsLayout.setAlpha(1.0f);
        }
        this.ctaVisible = false;
        if (this.videoPlayerInterface != null) {
            this.videoPlayerInterface.showMediaController();
        }
        if (this.controlsHandler != null) {
            this.controlsHandler.postDelayed(new Runnable() { // from class: com.bee7.gamewall.video.VideoComponent.14
                @Override // java.lang.Runnable
                public void run() {
                    VideoComponent.access$2800(VideoComponent.this);
                }
            }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
        }
    }

    private void safedk_VideoComponent_hideControlsVisibility_ff65ee5a39450546f6f150a5cd946f35() {
        if (Build.VERSION.SDK_INT >= 16) {
            this.controlsLayout.setAlpha(0.75f);
        }
        this.ctaVisible = false;
        if (this.videoPlayerInterface != null) {
            this.videoPlayerInterface.hideMediaController();
        }
    }

    public void safedk_VideoComponent_showCloseNotice_e56d87af96ce9a697dc6987edbed2311() {
        this.closeNoticeLayout.setVisibility(0);
        this.isCloseNoticeShown = true;
        if (this.videoPlayerInterface != null) {
            this.videoPlayerInterface.pauseVideo();
        }
    }

    protected void safedk_VideoComponent_onDetachedFromWindow_b7139f722fa8964cc0678a43d2ccfba7() {
        super.onDetachedFromWindow();
        this.onOfferClickListener = null;
        this.onVideoRewardGeneratedListener = null;
        if (this.videoPlayerInterface != null) {
            this.videoPlayerInterface.onDestroy();
        }
        this.videoPlayerInterface = null;
        if (this.controlsHandler != null) {
            this.controlsHandler.removeCallbacksAndMessages(null);
        }
        this.controlsHandler = null;
        this.appOffer = null;
        Drawable drawable = this.ctaImage.getDrawable();
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            bitmap.recycle();
        }
        this.ctaImage.setImageDrawable(null);
        this.ctaImage.destroyDrawingCache();
        this.ctaImage = null;
        this.ingamewallVideoLayout.removeAllViews();
        this.ingamewallVideoLayout = null;
        System.gc();
    }

    public void safedk_VideoComponent_onPause_05942de84b21b631b97c73e240e5f72f() {
        if (this.videoPlayerInterface != null) {
            this.videoPlayerInterface.pauseVideo();
            if (this.videoUnitMode && this.videoPlay != null) {
                this.videoPlay.setVisibility(0);
            }
        }
    }

    public void safedk_VideoComponent_onResume_5e6486bba7845ed934cc780a0e82fd26() {
        if (this.videoPlayerInterface != null) {
            if (this.ingamewallErrorLayout != null && this.ingamewallErrorLayout.getVisibility() == 0) {
                if (this.videoUnitMode && this.videoPlay != null) {
                    this.videoPlay.setVisibility(8);
                }
                this.ingamewallErrorLayout.callOnClick();
                return;
            }
            if (this.autoPlayEnabled) {
                if (this.videoPlay != null && this.videoPlay.getVisibility() == 0) {
                    this.videoPlay.setVisibility(8);
                }
                this.videoPlayerInterface.resumeVideo();
            }
        }
    }

    public boolean safedk_VideoComponent_replayVideo_b892afdca61e46ecb43713bd8af0a75b() {
        this.watchedAlreadyReported = false;
        this.startAlreadyReported = false;
        if (this.videoPlayerInterface == null) {
            setup(this.appOffer, this.onOfferClickListener, this.onVideoRewardGeneratedListener, this.appOfferWithResult, this.videoComponentCallbacks, this.gameWallCallback, this.immersiveMode, false);
        }
        return this.videoPlayerInterface != null && this.videoPlayerInterface.replayVideo();
    }

    private int safedk_VideoComponent_getProgress_1a8dd7f53e0ba98fa0ef2c61e5800dc1() {
        if (this.videoPlayerInterface != null) {
            return this.videoPlayerInterface.getProgress();
        }
        return 0;
    }

    public boolean safedk_VideoComponent_isVideoPlaying_64fc4795de60cb344258ef6bc8308ef6() {
        if (this.videoPlayerInterface != null) {
            return this.videoPlayerInterface.isVideoPlaying();
        }
        return false;
    }

    public boolean safedk_VideoComponent_isCtaShowing_48a9dbb062379dfa2ca4ae9959828641() {
        return this.ctaVisible;
    }

    public boolean safedk_VideoComponent_isCloseNoticeShown_b8a80391bc05954c91a3bfd5433b0eba() {
        return this.isCloseNoticeShown;
    }

    public void safedk_VideoComponent_reportVideoMuteEvent_694b495b8dedea3500164298a1f5e677(boolean p0) {
        this.videoComponentCallbacks.onVideoMuteEvent(this.appOffer.getId(), p0);
    }

    public void safedk_VideoComponent_reportVideoWatchedEvent_e1bc2584f1b9f8b01b1b6b28be795a6d() {
        if (!this.watchedAlreadyReported) {
            this.watchedAlreadyReported = true;
            if (getProgress() >= 90) {
                this.videoComponentCallbacks.onVideoPrequalificationEnd(this.appOffer.getId(), getProgress(), this.appOffer.getVideoReward());
            } else {
                this.videoComponentCallbacks.onVideoPrequalificationWatched(this.appOffer.getId(), getProgress(), this.appOffer.getVideoReward());
            }
        }
    }

    public void safedk_VideoComponent_reportVideoStartEvent_eaee41f799e69dcf5fa11d80822a7d25() {
        if (this.videoPlayerInterface != null && this.videoPlayerInterface.isVideoPlaying() && !this.startAlreadyReported) {
            this.startAlreadyReported = true;
            this.videoComponentCallbacks.onVideoStartEvent(this.appOffer.getId());
        }
    }

    public void safedk_VideoComponent_showCloseButton_3c24dc3c2415702e52931fca5a3bed3f(boolean p0) {
        if (p0) {
            this.videoClose.setVisibility(0);
        } else {
            this.videoClose.setVisibility(8);
        }
    }

    public void safedk_VideoComponent_showCloseNoticeCloseButton_1a9ce9a952834f41c94c0e41d3d0d5a8(boolean p0) {
        if (p0) {
            this.closeNoticeClose.setVisibility(0);
        } else {
            this.closeNoticeClose.setVisibility(8);
        }
    }

    public void safedk_VideoComponent_showVideo_274c917cab801021b8ea9b3763206a27() {
        if (this.videoPlayerInterface != null) {
            this.videoPlayerInterface.showVideo();
        }
    }

    public void safedk_VideoComponent_remove_2587af12bdeda24d0cbe2062a96736fa() {
        if (this.videoPlayerInterface != null) {
            this.videoPlayerInterface.stopVideo();
        }
    }

    public boolean safedk_VideoComponent_isAutoPlayEnabled_33b0b143155c7737289afa7ad6d28f21() {
        return this.autoPlayEnabled;
    }

    public void safedk_VideoComponent_setVideoUnitMode_f261cd967b94bea6efdea71192cce3de(boolean p0) {
        this.videoUnitMode = p0;
    }
}
