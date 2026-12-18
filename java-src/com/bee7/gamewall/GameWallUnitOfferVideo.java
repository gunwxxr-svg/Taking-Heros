package com.bee7.gamewall;

import android.content.Context;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnVideoClickListener;
import com.bee7.gamewall.interfaces.OnVideoWithRewardPlayingListener;
import com.bee7.gamewall.video.VideoComponent;
import com.bee7.gamewall.views.Bee7Button;
import com.bee7.gamewall.views.Bee7ImageView;
import com.bee7.sdk.common.util.SharedPreferencesRewardsHelper;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferV2;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class GameWallUnitOfferVideo extends GameWallUnitOffer {
    private static final String TAG = null;
    private TextView adText;
    private boolean autoPlayEnabled;
    private Bee7Button ctaBtn;
    private Callable<Void> nextCallback;
    private boolean nextEnabled;
    private ImageView nextImg;
    private TextView nextText;
    private View.OnClickListener onClickListener;
    private View.OnClickListener onNextClickListener;
    private Publisher publisher;
    private LinearLayout titleLayout;
    private VideoComponent videoComponent;
    private LinearLayout videoPlaceholder;
    private boolean wasVideoStarted;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;-><clinit>()V");
            safedk_GameWallUnitOfferVideo_clinit_7547233ccefbe00d6b73b857cbc35f00();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallUnitOfferVideo(Context context, Publisher publisher, AppOffer _appOffer, OnOfferClickListener _onOfferClickListener, OnVideoClickListener _onVideoClickListener, AppOffersModel.VideoPrequalType _videoPrequaificationlType, GameWallConfiguration.UnitType _unitType, int _index, int _indexV, int _column) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;III)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, publisher, _appOffer, _onOfferClickListener, _onVideoClickListener, _videoPrequaificationlType, _unitType, _index, _indexV, _column, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;III)V");
    }

    static /* synthetic */ boolean access$000(GameWallUnitOfferVideo x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Z");
        boolean z = x0.wasVideoStarted;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Z");
        return z;
    }

    static /* synthetic */ VideoComponent access$100(GameWallUnitOfferVideo x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Lcom/bee7/gamewall/video/VideoComponent;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (VideoComponent) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/video/VideoComponent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Lcom/bee7/gamewall/video/VideoComponent;");
        VideoComponent videoComponent = x0.videoComponent;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Lcom/bee7/gamewall/video/VideoComponent;");
        return videoComponent;
    }

    static /* synthetic */ boolean access$200(GameWallUnitOfferVideo x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Z");
        boolean z = x0.nextEnabled;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Z");
        return z;
    }

    static /* synthetic */ Callable access$300(GameWallUnitOfferVideo x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Ljava/util/concurrent/Callable;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Callable) DexBridge.generateEmptyObject("Ljava/util/concurrent/Callable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Ljava/util/concurrent/Callable;");
        Callable callable = x0.nextCallback;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferVideo;)Ljava/util/concurrent/Callable;");
        return callable;
    }

    public void addVideoView(Publisher publisher, int width, int height) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->addVideoView(Lcom/bee7/sdk/publisher/Publisher;II)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->addVideoView(Lcom/bee7/sdk/publisher/Publisher;II)V");
            safedk_GameWallUnitOfferVideo_addVideoView_c505538bf274813fce0ae7542297880d(publisher, width, height);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->addVideoView(Lcom/bee7/sdk/publisher/Publisher;II)V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer
    public void cleanup() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->cleanup()V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.cleanup();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->cleanup()V");
        safedk_GameWallUnitOfferVideo_cleanup_3b7d0fd95fe6475cedeee3292517ff39();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->cleanup()V");
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public AppOffer getAppOffer(String ignored) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        AppOffer appOfferSafedk_GameWallUnitOfferVideo_getAppOffer_9c76d1cdf96272b1a103ca73106e2161 = safedk_GameWallUnitOfferVideo_getAppOffer_9c76d1cdf96272b1a103ca73106e2161(ignored);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        return appOfferSafedk_GameWallUnitOfferVideo_getAppOffer_9c76d1cdf96272b1a103ca73106e2161;
    }

    public VideoComponent getVideoComponent() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->getVideoComponent()Lcom/bee7/gamewall/video/VideoComponent;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (VideoComponent) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/video/VideoComponent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->getVideoComponent()Lcom/bee7/gamewall/video/VideoComponent;");
        VideoComponent videoComponentSafedk_GameWallUnitOfferVideo_getVideoComponent_f5d5a69e64b3be62b2c50f7a76e8f2a0 = safedk_GameWallUnitOfferVideo_getVideoComponent_f5d5a69e64b3be62b2c50f7a76e8f2a0();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->getVideoComponent()Lcom/bee7/gamewall/video/VideoComponent;");
        return videoComponentSafedk_GameWallUnitOfferVideo_getVideoComponent_f5d5a69e64b3be62b2c50f7a76e8f2a0;
    }

    public boolean icCtaShowing() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->icCtaShowing()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->icCtaShowing()Z");
        boolean zSafedk_GameWallUnitOfferVideo_icCtaShowing_af0797fc1ac9efe594d023ac37d71467 = safedk_GameWallUnitOfferVideo_icCtaShowing_af0797fc1ac9efe594d023ac37d71467();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->icCtaShowing()Z");
        return zSafedk_GameWallUnitOfferVideo_icCtaShowing_af0797fc1ac9efe594d023ac37d71467;
    }

    public boolean isCloseNoticeShowing() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->isCloseNoticeShowing()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->isCloseNoticeShowing()Z");
        boolean zSafedk_GameWallUnitOfferVideo_isCloseNoticeShowing_e5046e1c854cdd6c9b5ac1e0edc37f32 = safedk_GameWallUnitOfferVideo_isCloseNoticeShowing_e5046e1c854cdd6c9b5ac1e0edc37f32();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->isCloseNoticeShowing()Z");
        return zSafedk_GameWallUnitOfferVideo_isCloseNoticeShowing_e5046e1c854cdd6c9b5ac1e0edc37f32;
    }

    public boolean isVideoPlaying() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->isVideoPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->isVideoPlaying()Z");
        boolean zSafedk_GameWallUnitOfferVideo_isVideoPlaying_0236bcef38fca51c296b0237b91fb3d1 = safedk_GameWallUnitOfferVideo_isVideoPlaying_0236bcef38fca51c296b0237b91fb3d1();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->isVideoPlaying()Z");
        return zSafedk_GameWallUnitOfferVideo_isVideoPlaying_0236bcef38fca51c296b0237b91fb3d1;
    }

    public boolean isVideoViewShown() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->isVideoViewShown()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->isVideoViewShown()Z");
        boolean zSafedk_GameWallUnitOfferVideo_isVideoViewShown_86bec0eba70949333134a0658629bc1b = safedk_GameWallUnitOfferVideo_isVideoViewShown_86bec0eba70949333134a0658629bc1b();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->isVideoViewShown()Z");
        return zSafedk_GameWallUnitOfferVideo_isVideoViewShown_86bec0eba70949333134a0658629bc1b;
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer, com.bee7.gamewall.GameWallUnit, android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public boolean removeVideoView(Animation.AnimationListener animationListener, boolean animate, OnVideoWithRewardPlayingListener onVideoWithRewardPlayingListener, boolean showCloseNotice) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->removeVideoView(Landroid/view/animation/Animation$AnimationListener;ZLcom/bee7/gamewall/interfaces/OnVideoWithRewardPlayingListener;Z)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->removeVideoView(Landroid/view/animation/Animation$AnimationListener;ZLcom/bee7/gamewall/interfaces/OnVideoWithRewardPlayingListener;Z)Z");
        boolean zSafedk_GameWallUnitOfferVideo_removeVideoView_de433da77307ddee14ea4ad7e9edbd30 = safedk_GameWallUnitOfferVideo_removeVideoView_de433da77307ddee14ea4ad7e9edbd30(animationListener, animate, onVideoWithRewardPlayingListener, showCloseNotice);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->removeVideoView(Landroid/view/animation/Animation$AnimationListener;ZLcom/bee7/gamewall/interfaces/OnVideoWithRewardPlayingListener;Z)Z");
        return zSafedk_GameWallUnitOfferVideo_removeVideoView_de433da77307ddee14ea4ad7e9edbd30;
    }

    public void replayVideo() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->replayVideo()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->replayVideo()V");
            safedk_GameWallUnitOfferVideo_replayVideo_5085ab4f9cdb1b8d36f875f7b9e2b8c2();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->replayVideo()V");
        }
    }

    public void showCloseNotice() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->showCloseNotice()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->showCloseNotice()V");
            safedk_GameWallUnitOfferVideo_showCloseNotice_19104c68aa7c0aec916dc6f256b9f09e();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->showCloseNotice()V");
        }
    }

    public void showNext(Callable<Void> callable) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->showNext(Ljava/util/concurrent/Callable;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->showNext(Ljava/util/concurrent/Callable;)V");
            safedk_GameWallUnitOfferVideo_showNext_527ee9da8850fa2ee35f878d340cb21f(callable);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->showNext(Ljava/util/concurrent/Callable;)V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public void update() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->update()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->update()V");
            safedk_GameWallUnitOfferVideo_update_41e3e16d026ed28382da9615ab3e1383();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->update()V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer, com.bee7.gamewall.GameWallUnit
    public void update(AppOffer _appOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.update(_appOffer);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferVideo;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        safedk_GameWallUnitOfferVideo_update_d210741d0192cb0ca046f8cccfa4e940(_appOffer);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferVideo;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
    }

    static void safedk_GameWallUnitOfferVideo_clinit_7547233ccefbe00d6b73b857cbc35f00() {
        TAG = GameWallUnitOfferBanner.class.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallUnitOfferVideo(Context p1, Publisher p2, AppOffer p3, OnOfferClickListener p4, OnVideoClickListener p5, AppOffersModel.VideoPrequalType p6, GameWallConfiguration.UnitType p7, int p8, int p9, int p10, StartTimeStats p11) {
        int topOffset;
        super(p1, p3, 0, p4, p5, p6, p7, AppOffersModel.VideoButtonPosition.LEFT, p8, p9, p10);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferVideo;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;III)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallUnitOfferVideo;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;III)V")) {
            return;
        }
        super(p1, p3, 0, p4, p5, p6, p7, AppOffersModel.VideoButtonPosition.LEFT, p8, p9, p10);
        this.wasVideoStarted = false;
        this.autoPlayEnabled = false;
        this.onClickListener = new View.OnClickListener() { // from class: com.bee7.gamewall.GameWallUnitOfferVideo.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (GameWallUnitOfferVideo.this.onOfferClickListener != null) {
                    synchronized (GameWallView.lastClickSync) {
                        if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 500) {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                            return;
                        }
                        GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        Publisher.AppOfferStartOrigin origin = Publisher.AppOfferStartOrigin.DEFAULT_BTN;
                        if (GameWallUnitOfferVideo.access$000(GameWallUnitOfferVideo.this)) {
                            origin = Publisher.AppOfferStartOrigin.DEFAULT_VIDEO_BTN;
                        }
                        GameWallUnitOfferVideo.this.onOfferClickListener.onOfferClick(GameWallUnitOfferVideo.this.appOffer, GameWallUnitOfferVideo.this.appOfferWithResult, GameWallUnitOfferVideo.access$000(GameWallUnitOfferVideo.this), origin);
                        if (GameWallUnitOfferVideo.access$100(GameWallUnitOfferVideo.this) != null) {
                            GameWallUnitOfferVideo.access$100(GameWallUnitOfferVideo.this).onPause();
                        }
                    }
                }
            }
        };
        this.onNextClickListener = new View.OnClickListener() { // from class: com.bee7.gamewall.GameWallUnitOfferVideo.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 500) {
                    GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                    return;
                }
                GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                if (GameWallUnitOfferVideo.access$200(GameWallUnitOfferVideo.this) && GameWallUnitOfferVideo.access$300(GameWallUnitOfferVideo.this) != null) {
                    try {
                        GameWallUnitOfferVideo.access$300(GameWallUnitOfferVideo.this).call();
                    } catch (Exception e) {
                    }
                }
            }
        };
        com.bee7.sdk.common.util.Logger.debug(TAG, "instantiating GameWallUnitOfferVideo " + this.appOffer.getId(), new Object[0]);
        inflate(getContext(), R.layout.gamewall_unit_offer_video, this);
        this.icon = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemIcon);
        this.title = (TextView) findViewById(R.id.gamewallGamesListItemTitle);
        this.titleLayout = (LinearLayout) findViewById(R.id.gamewallGamesListItemTitleLayout);
        this.spinner = (ProgressBar) findViewById(R.id.gamewallGamesListItemSpinner);
        this.videoPlaceholder = (LinearLayout) findViewById(R.id.gamewallGamesListItemVideoPlaceholder);
        this.adText = (TextView) findViewById(R.id.gamewallGamesListItemAdText);
        this.ctaBtn = (Bee7Button) findViewById(R.id.gamewall_video_cta);
        this.nextImg = (ImageView) findViewById(R.id.gamewall_video_next_img);
        this.nextText = (TextView) findViewById(R.id.gamewall_video_next_txt);
        this.publisher = p2;
        if (p2 != null) {
            this.autoPlayEnabled = p2.getAppOffersModel().isAutoPlayEnabled();
        }
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (com.bee7.sdk.common.util.Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.title.setTypeface(typeface);
                this.ctaBtn.setTypeface(typeface);
                this.nextText.setTypeface(typeface);
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        if (this.index == 0 && (topOffset = getResources().getDimensionPixelSize(R.dimen.bee7_video_top_offset)) > 0) {
            View unitView = findViewById(R.id.gameWallUnitVideo);
            unitView.setPadding(unitView.getPaddingLeft(), unitView.getPaddingTop() + topOffset, unitView.getPaddingRight(), unitView.getPaddingBottom());
        }
        update(p3);
    }

    public void safedk_GameWallUnitOfferVideo_update_d210741d0192cb0ca046f8cccfa4e940(AppOffer p0) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "update banner " + this.appOffer.getId(), new Object[0]);
        super.update(p0);
        this.icon.setOnClickListener(this.onClickListener);
        this.titleLayout.setOnClickListener(this.onClickListener);
        this.ctaBtn.setOnClickListener(this.onClickListener);
        this.titleLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferVideo.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0) {
                    GameWallUnitOfferVideo.this.icon.setOnTouchPaddingChange(true);
                } else if (event.getAction() == 1 || event.getAction() == 3) {
                    GameWallUnitOfferVideo.this.icon.setOnTouchPaddingChange(false);
                }
                return false;
            }
        });
        if (this.nextImg != null && this.nextText != null) {
            this.nextText.setOnClickListener(this.onNextClickListener);
            this.nextImg.setOnClickListener(this.onNextClickListener);
        }
        if (this.adText != null && ((AppOfferV2) this.appOffer).isShowAdLabel() && !com.bee7.sdk.common.util.Utils.isZhCn()) {
            this.adText.setVisibility(0);
        }
        setAppOfferIcon();
    }

    public void safedk_GameWallUnitOfferVideo_update_41e3e16d026ed28382da9615ab3e1383() {
        update(this.appOffer);
    }

    public void safedk_GameWallUnitOfferVideo_addVideoView_c505538bf274813fce0ae7542297880d(final Publisher p0, int p1, int p2) {
        this.videoComponent = new VideoComponent(getContext());
        this.videoComponent.setVideoUnitMode(true);
        this.videoComponent.setup(this.appOffer, this.onOfferClickListener, null, this.appOfferWithResult, new VideoComponent.VideoComponentCallbacks() { // from class: com.bee7.gamewall.GameWallUnitOfferVideo.4
            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoEnd() {
                if (!p0.getAppOffersModel().isVideoImpOnStart() && GameWallUnitOfferVideo.this.sharedPreferencesRewardsHelper != null && GameWallUnitOfferVideo.this.appOffer != null) {
                    GameWallUnitOfferVideo.this.sharedPreferencesRewardsHelper.saveGivenRewardKey(GameWallUnitOfferVideo.this.appOffer.getId(), GameWallUnitOfferVideo.this.appOffer.getCampaignId());
                }
                if (GameWallUnitOfferVideo.this.onVideoClickListener != null) {
                    GameWallUnitOfferVideo.this.onVideoClickListener.onVideoClick(GameWallUnitOfferVideo.this.appOffer, GameWallUnitOfferVideo.this.appOfferWithResult);
                }
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoStart() {
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onHide(View v) {
                synchronized (GameWallView.lastClickSync) {
                    synchronized (GameWallView.lastClickSync) {
                        if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 500) {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                            return;
                        }
                        GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        boolean rewardAlreadyGiven = new SharedPreferencesRewardsHelper(GameWallUnitOfferVideo.this.getContext(), p0.getAppOffersModel().getImpressionsCap()).hasBeenRewardAlreadyGiven(GameWallUnitOfferVideo.this.appOffer.getId(), GameWallUnitOfferVideo.this.appOffer.getCampaignId());
                        if (p0.getAppOffersModel().getVideoPrequaificationlType() == AppOffersModel.VideoPrequalType.INLINE_REWARD && !rewardAlreadyGiven && !GameWallUnitOfferVideo.this.isCloseNoticeShowing()) {
                            GameWallUnitOfferVideo.this.showCloseNotice();
                        } else {
                            GameWallUnitOfferVideo.this.removeVideoView(null, true, null, false);
                        }
                    }
                }
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoFailedEvent(String appId, String error, boolean isVideoEnabled) {
                p0.onVideoFailedEvent(appId, error, isVideoEnabled);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoMuteEvent(String appId, boolean mute) {
                p0.onVideoMuteEvent(appId, mute);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoPrequalificationWatched(String appId, int watchedProgress, long rewardGiven) {
                p0.onVideoPrequalificationWatched(appId, watchedProgress, rewardGiven, DefaultPublisher.gwUnitId);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoPrequalificationEnd(String appId, int watchedProgress, long rewardGiven) {
                p0.onVideoPrequalificationWatched(appId, 100, rewardGiven, DefaultPublisher.gwUnitId);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoStartEvent(String appId) {
                p0.onVideoStartEvent(appId);
            }

            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public AppOffersModel getAppOffersModel() {
                return p0.getAppOffersModel();
            }
        }, null, false, true, this.autoPlayEnabled);
        this.videoComponent.setTag("video");
        this.videoComponent.showCloseButton(false);
        this.videoComponent.showCloseNoticeCloseButton(false);
        this.videoPlaceholder.measure(-1, -2);
        if (Utils.isPortrate(getContext())) {
            int videoHeight = (int) ((p1 / 16.0f) * 9.0f);
            LinearLayout linearLayout = this.videoPlaceholder;
            VideoComponent videoComponent = this.videoComponent;
            if (videoComponent != null) {
                linearLayout.addView(videoComponent, -1, videoHeight);
            }
        } else {
            int videoHeight2 = p2 / 2;
            int videoWidth = (int) ((videoHeight2 * 16.0f) / 9.0f);
            DisplayMetrics dm = getContext().getResources().getDisplayMetrics();
            if (dm != null) {
                float ratio = Math.min(dm.heightPixels, dm.widthPixels) / Math.max(dm.heightPixels, dm.widthPixels);
                if (ratio > 0.7f) {
                    videoWidth = p1 / 2;
                    videoHeight2 = (int) ((videoWidth / 16.0f) * 9.0f);
                }
            }
            LinearLayout linearLayout2 = this.videoPlaceholder;
            VideoComponent videoComponent2 = this.videoComponent;
            if (videoComponent2 != null) {
                linearLayout2.addView(videoComponent2, videoWidth, videoHeight2);
            }
        }
        this.videoComponent.showVideo();
        if (!this.autoPlayEnabled) {
            this.videoComponent.onPause();
        }
        this.wasVideoStarted = true;
        if (p0.getAppOffersModel().isVideoImpOnStart() && this.sharedPreferencesRewardsHelper != null && this.appOffer != null) {
            this.sharedPreferencesRewardsHelper.saveGivenRewardKey(this.appOffer.getId(), this.appOffer.getCampaignId());
        }
    }

    public boolean safedk_GameWallUnitOfferVideo_removeVideoView_de433da77307ddee14ea4ad7e9edbd30(Animation.AnimationListener p0, boolean p1, OnVideoWithRewardPlayingListener p2, boolean p3) {
        if (this.videoPlaceholder.getChildCount() <= 0) {
            return false;
        }
        if (this.videoComponent.isVideoPlaying() || this.videoComponent.isCloseNoticeShown()) {
            this.videoComponent.reportVideoWatchedEvent();
        }
        if (this.videoPlaceholder != null && this.videoComponent != null && !this.videoComponent.isCtaShowing()) {
            this.videoComponent.onPause();
        }
        this.videoComponent.remove();
        this.videoPlaceholder.removeAllViews();
        return true;
    }

    public boolean safedk_GameWallUnitOfferVideo_isVideoPlaying_0236bcef38fca51c296b0237b91fb3d1() {
        if (this.videoComponent != null) {
            return this.videoComponent.isVideoPlaying();
        }
        return false;
    }

    public void safedk_GameWallUnitOfferVideo_replayVideo_5085ab4f9cdb1b8d36f875f7b9e2b8c2() {
        if (this.videoComponent != null) {
            this.videoComponent.replayVideo();
        }
    }

    public boolean safedk_GameWallUnitOfferVideo_isVideoViewShown_86bec0eba70949333134a0658629bc1b() {
        return this.videoPlaceholder.getChildCount() > 0;
    }

    public boolean safedk_GameWallUnitOfferVideo_isCloseNoticeShowing_e5046e1c854cdd6c9b5ac1e0edc37f32() {
        if (this.videoComponent != null) {
            return this.videoComponent.isCloseNoticeShown();
        }
        return false;
    }

    public void safedk_GameWallUnitOfferVideo_showCloseNotice_19104c68aa7c0aec916dc6f256b9f09e() {
        if (this.videoComponent != null) {
            this.rewardAlreadyGiven = this.sharedPreferencesRewardsHelper.hasBeenRewardAlreadyGiven(this.appOffer.getId(), this.appOffer.getCampaignId());
            if (this.videoComponent.isVideoPlaying() && this.videoPrequaificationlType == AppOffersModel.VideoPrequalType.INLINE_REWARD && !this.rewardAlreadyGiven) {
                this.videoComponent.showCloseNotice();
            }
        }
    }

    public AppOffer safedk_GameWallUnitOfferVideo_getAppOffer_9c76d1cdf96272b1a103ca73106e2161(String p0) {
        return this.appOffer;
    }

    public VideoComponent safedk_GameWallUnitOfferVideo_getVideoComponent_f5d5a69e64b3be62b2c50f7a76e8f2a0() {
        return this.videoComponent;
    }

    public boolean safedk_GameWallUnitOfferVideo_icCtaShowing_af0797fc1ac9efe594d023ac37d71467() {
        return this.videoComponent.isCtaShowing();
    }

    public void safedk_GameWallUnitOfferVideo_showNext_527ee9da8850fa2ee35f878d340cb21f(Callable<Void> callback) {
        if (this.nextText != null && this.nextImg != null) {
            this.nextCallback = callback;
            this.nextText.setVisibility(0);
            this.nextImg.setVisibility(0);
            this.nextEnabled = true;
        }
    }

    public void safedk_GameWallUnitOfferVideo_cleanup_3b7d0fd95fe6475cedeee3292517ff39() {
        this.icon.setOnClickListener(null);
        this.titleLayout.setOnClickListener(null);
        this.ctaBtn.setOnClickListener(null);
        if (this.nextImg != null && this.nextText != null) {
            this.nextText.setOnClickListener(null);
            this.nextImg.setOnClickListener(null);
        }
        if (this.titleLayout != null) {
            this.titleLayout.setOnTouchListener(null);
        }
        super.cleanup();
    }
}
