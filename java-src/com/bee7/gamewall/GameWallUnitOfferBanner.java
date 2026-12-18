package com.bee7.gamewall;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bee7.gamewall.assets.AnimFactory;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnVideoClickListener;
import com.bee7.gamewall.interfaces.OnVideoRewardGeneratedListener;
import com.bee7.gamewall.interfaces.OnVideoWithRewardPlayingListener;
import com.bee7.gamewall.video.VideoComponent;
import com.bee7.gamewall.views.Bee7ImageView;
import com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer;
import com.bee7.sdk.common.util.SharedPreferencesRewardsHelper;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes2.dex */
public class GameWallUnitOfferBanner extends GameWallUnitOffer {
    private static final String TAG = null;
    private Bee7ImageView button;
    private RelativeLayout buttonRoot;
    private RelativeLayout buttonVideoLayout;
    private RelativeLayout buttonVideoLayoutLeft;
    private TextView description;
    private float exchangeRate;
    private View.OnClickListener onClickListener;
    private View.OnClickListener onVideoBtnClickListener;
    private LinearLayout ratingsLayout;
    private LinearLayout titleLayout;
    private Bee7ImageView videoButton;
    private VideoComponent videoComponent;
    private LinearLayout videoPlaceholder;
    private ImageView videoRewardIcon;
    private TextView videoRewardText;
    private Animation videoViewCollapseAnim;
    private Animation videoViewExpansionAnim;
    private boolean wasVideoStarted;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;-><clinit>()V");
            safedk_GameWallUnitOfferBanner_clinit_e79e34f8f77889202f7817deedccee0c();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallUnitOfferBanner(Context context, AppOffer _appOffer, OnOfferClickListener _onOfferClickListener, OnVideoClickListener _onVideoClickListener, AppOffersModel.VideoButtonPosition _videoButtonPosition, AppOffersModel.VideoPrequalType _videoPrequaificationlType, int maxDailyRewardFreq, GameWallConfiguration.UnitType _unitType, int _index, int _indexV, int _column, float exchangeRate) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;ILcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIIF)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, _appOffer, _onOfferClickListener, _onVideoClickListener, _videoButtonPosition, _videoPrequaificationlType, maxDailyRewardFreq, _unitType, _index, _indexV, _column, exchangeRate, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;ILcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIIF)V");
    }

    static /* synthetic */ Bee7ImageView access$000(GameWallUnitOfferBanner x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Bee7ImageView) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/views/Bee7ImageView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        Bee7ImageView bee7ImageView = x0.videoButton;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        return bee7ImageView;
    }

    static /* synthetic */ Bee7ImageView access$100(GameWallUnitOfferBanner x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Bee7ImageView) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/views/Bee7ImageView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        Bee7ImageView bee7ImageView = x0.button;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Lcom/bee7/gamewall/views/Bee7ImageView;");
        return bee7ImageView;
    }

    static /* synthetic */ boolean access$200(GameWallUnitOfferBanner x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Z");
        boolean z = x0.wasVideoStarted;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Z");
        return z;
    }

    static /* synthetic */ boolean access$202(GameWallUnitOfferBanner x0, boolean x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$202(Lcom/bee7/gamewall/GameWallUnitOfferBanner;Z)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$202(Lcom/bee7/gamewall/GameWallUnitOfferBanner;Z)Z");
        boolean z = x0.wasVideoStarted = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$202(Lcom/bee7/gamewall/GameWallUnitOfferBanner;Z)Z");
        return z;
    }

    static /* synthetic */ VideoComponent access$300(GameWallUnitOfferBanner x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Lcom/bee7/gamewall/video/VideoComponent;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (VideoComponent) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/video/VideoComponent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Lcom/bee7/gamewall/video/VideoComponent;");
        VideoComponent videoComponent = x0.videoComponent;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Lcom/bee7/gamewall/video/VideoComponent;");
        return videoComponent;
    }

    static /* synthetic */ LinearLayout access$400(GameWallUnitOfferBanner x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$400(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Landroid/widget/LinearLayout;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new LinearLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$400(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Landroid/widget/LinearLayout;");
        LinearLayout linearLayout = x0.videoPlaceholder;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->access$400(Lcom/bee7/gamewall/GameWallUnitOfferBanner;)Landroid/widget/LinearLayout;");
        return linearLayout;
    }

    public void addVideoView(Publisher publisher, OnVideoRewardGeneratedListener onVideoRewardGeneratedListener) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->addVideoView(Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->addVideoView(Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;)V");
            safedk_GameWallUnitOfferBanner_addVideoView_94e050e5b4c269d690f079d468bb6375(publisher, onVideoRewardGeneratedListener);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->addVideoView(Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;)V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public AppOffer getAppOffer(String ignored) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        AppOffer appOfferSafedk_GameWallUnitOfferBanner_getAppOffer_b00e313385dce564719f6d8b11cb426b = safedk_GameWallUnitOfferBanner_getAppOffer_b00e313385dce564719f6d8b11cb426b(ignored);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        return appOfferSafedk_GameWallUnitOfferBanner_getAppOffer_b00e313385dce564719f6d8b11cb426b;
    }

    public VideoComponent getVideoComponent() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->getVideoComponent()Lcom/bee7/gamewall/video/VideoComponent;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (VideoComponent) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/video/VideoComponent;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->getVideoComponent()Lcom/bee7/gamewall/video/VideoComponent;");
        VideoComponent videoComponentSafedk_GameWallUnitOfferBanner_getVideoComponent_209d4a8ed6910dfb5d4e9faf602be719 = safedk_GameWallUnitOfferBanner_getVideoComponent_209d4a8ed6910dfb5d4e9faf602be719();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->getVideoComponent()Lcom/bee7/gamewall/video/VideoComponent;");
        return videoComponentSafedk_GameWallUnitOfferBanner_getVideoComponent_209d4a8ed6910dfb5d4e9faf602be719;
    }

    public boolean icCtaShowing() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->icCtaShowing()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->icCtaShowing()Z");
        boolean zSafedk_GameWallUnitOfferBanner_icCtaShowing_fd723bf1492c9f72f35c60ab0f80b6dc = safedk_GameWallUnitOfferBanner_icCtaShowing_fd723bf1492c9f72f35c60ab0f80b6dc();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->icCtaShowing()Z");
        return zSafedk_GameWallUnitOfferBanner_icCtaShowing_fd723bf1492c9f72f35c60ab0f80b6dc;
    }

    public boolean isCloseNoticeShowing() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->isCloseNoticeShowing()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->isCloseNoticeShowing()Z");
        boolean zSafedk_GameWallUnitOfferBanner_isCloseNoticeShowing_8143a14cb4ea6f5075e1156961f332f2 = safedk_GameWallUnitOfferBanner_isCloseNoticeShowing_8143a14cb4ea6f5075e1156961f332f2();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->isCloseNoticeShowing()Z");
        return zSafedk_GameWallUnitOfferBanner_isCloseNoticeShowing_8143a14cb4ea6f5075e1156961f332f2;
    }

    public boolean isVideoPlaying() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->isVideoPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->isVideoPlaying()Z");
        boolean zSafedk_GameWallUnitOfferBanner_isVideoPlaying_8448e6a8ce6d310310b45b90878effba = safedk_GameWallUnitOfferBanner_isVideoPlaying_8448e6a8ce6d310310b45b90878effba();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->isVideoPlaying()Z");
        return zSafedk_GameWallUnitOfferBanner_isVideoPlaying_8448e6a8ce6d310310b45b90878effba;
    }

    public boolean isVideoViewShown() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->isVideoViewShown()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->isVideoViewShown()Z");
        boolean zSafedk_GameWallUnitOfferBanner_isVideoViewShown_4f5097b068be2cfd5b91ebb966a1be02 = safedk_GameWallUnitOfferBanner_isVideoViewShown_4f5097b068be2cfd5b91ebb966a1be02();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->isVideoViewShown()Z");
        return zSafedk_GameWallUnitOfferBanner_isVideoViewShown_4f5097b068be2cfd5b91ebb966a1be02;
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
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->removeVideoView(Landroid/view/animation/Animation$AnimationListener;ZLcom/bee7/gamewall/interfaces/OnVideoWithRewardPlayingListener;Z)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->removeVideoView(Landroid/view/animation/Animation$AnimationListener;ZLcom/bee7/gamewall/interfaces/OnVideoWithRewardPlayingListener;Z)Z");
        boolean zSafedk_GameWallUnitOfferBanner_removeVideoView_4b7c3fc30b526c8161cb3e96e3168a8d = safedk_GameWallUnitOfferBanner_removeVideoView_4b7c3fc30b526c8161cb3e96e3168a8d(animationListener, animate, onVideoWithRewardPlayingListener, showCloseNotice);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->removeVideoView(Landroid/view/animation/Animation$AnimationListener;ZLcom/bee7/gamewall/interfaces/OnVideoWithRewardPlayingListener;Z)Z");
        return zSafedk_GameWallUnitOfferBanner_removeVideoView_4b7c3fc30b526c8161cb3e96e3168a8d;
    }

    public void replayVideo() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->replayVideo()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->replayVideo()V");
            safedk_GameWallUnitOfferBanner_replayVideo_1eb39cc9b6e3f1950537123720838f1e();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->replayVideo()V");
        }
    }

    public void showCloseNotice() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->showCloseNotice()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->showCloseNotice()V");
            safedk_GameWallUnitOfferBanner_showCloseNotice_63f99280015161d5f6dec20d36439ba6();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->showCloseNotice()V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public void update() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->update()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->update()V");
            safedk_GameWallUnitOfferBanner_update_c55735e80ec069aff855ccb79da0331f();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->update()V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer, com.bee7.gamewall.GameWallUnit
    public void update(AppOffer _appOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.update(_appOffer);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferBanner;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        safedk_GameWallUnitOfferBanner_update_e97b0431ad96073d564bb868e27a0ac4(_appOffer);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferBanner;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
    }

    static void safedk_GameWallUnitOfferBanner_clinit_e79e34f8f77889202f7817deedccee0c() {
        TAG = GameWallUnitOfferBanner.class.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallUnitOfferBanner(Context p1, AppOffer p2, OnOfferClickListener p3, OnVideoClickListener p4, AppOffersModel.VideoButtonPosition p5, AppOffersModel.VideoPrequalType p6, int p7, GameWallConfiguration.UnitType p8, int p9, int p10, int p11, float p12, StartTimeStats p13) {
        super(p1, p2, p7, p3, p4, p6, p8, p5, p9, p10, p11);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferBanner;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;ILcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIIF)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallUnitOfferBanner;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;ILcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIIF)V")) {
            return;
        }
        super(p1, p2, p7, p3, p4, p6, p8, p5, p9, p10, p11);
        this.wasVideoStarted = false;
        this.onVideoBtnClickListener = new View.OnClickListener() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (com.bee7.sdk.common.util.Utils.canVideoBePlayed(GameWallUnitOfferBanner.this.getContext(), GameWallUnitOfferBanner.this.appOffer, GameWallUnitOfferBanner.this.videoPrequaificationlType) && GameWallUnitOfferBanner.access$000(GameWallUnitOfferBanner.this) != null) {
                    synchronized (GameWallView.lastClickSync) {
                        if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 500) {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        } else {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                            GameWallUnitOfferBanner.access$202(GameWallUnitOfferBanner.this, true);
                            GameWallUnitOfferBanner.this.onVideoClickListener.onVideoClick(GameWallUnitOfferBanner.this.appOffer, GameWallUnitOfferBanner.this.appOfferWithResult);
                        }
                    }
                }
            }
        };
        this.onClickListener = new View.OnClickListener() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (GameWallUnitOfferBanner.this.onOfferClickListener != null) {
                    synchronized (GameWallView.lastClickSync) {
                        if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 500) {
                            GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                            return;
                        }
                        GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        Publisher.AppOfferStartOrigin origin = Publisher.AppOfferStartOrigin.DEFAULT_BTN;
                        if (GameWallUnitOfferBanner.access$200(GameWallUnitOfferBanner.this)) {
                            origin = Publisher.AppOfferStartOrigin.DEFAULT_VIDEO_BTN;
                        }
                        GameWallUnitOfferBanner.this.onOfferClickListener.onOfferClick(GameWallUnitOfferBanner.this.appOffer, GameWallUnitOfferBanner.this.appOfferWithResult, GameWallUnitOfferBanner.access$200(GameWallUnitOfferBanner.this), origin);
                    }
                }
            }
        };
        com.bee7.sdk.common.util.Logger.debug(TAG, "instantiating GameWallUnitOfferBanner " + this.appOffer.getLocalizedName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.appOffer.getId(), new Object[0]);
        inflate(getContext(), R.layout.gamewall_unit_offer_banner, this);
        this.icon = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemIcon);
        this.title = (TextView) findViewById(R.id.gamewallGamesListItemTitle);
        this.description = (TextView) findViewById(R.id.gamewallGamesListItemDescription);
        this.ratingsLayout = (LinearLayout) findViewById(R.id.gamewallGamesListItemRatingLayout);
        this.titleLayout = (LinearLayout) findViewById(R.id.gamewallGamesListItemTitleLayout);
        this.buttonRoot = (RelativeLayout) findViewById(R.id.gamewallGamesListItemButtonsHolder);
        this.button = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemButton);
        this.buttonVideoLayout = (RelativeLayout) findViewById(R.id.gamewallGamesListItemButtonVideoLayout);
        this.buttonVideoLayoutLeft = (RelativeLayout) findViewById(R.id.gamewallGamesListItemButtonVideoLayoutLeft);
        this.spinner = (ProgressBar) findViewById(R.id.gamewallGamesListItemSpinner);
        this.videoPlaceholder = (LinearLayout) findViewById(R.id.gamewallGamesListItemVideoPlaceholder);
        this.exchangeRate = p12;
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (com.bee7.sdk.common.util.Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.title.setTypeface(typeface);
                this.description.setTypeface(typeface);
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        update(p2);
    }

    public void safedk_GameWallUnitOfferBanner_update_e97b0431ad96073d564bb868e27a0ac4(AppOffer p0) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "update banner " + this.appOffer.getLocalizedName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.appOffer.getId(), new Object[0]);
        super.update(p0);
        if (this.videoPrequaificationlType == AppOffersModel.VideoPrequalType.NO_VIDEO || !this.appOffer.showVideoButton() || this.appOffer.getState() == AppOffer.State.CONNECTED) {
            this.buttonVideoLayout.setVisibility(8);
            this.buttonVideoLayoutLeft.setVisibility(8);
        } else if (this.videoButtonPosition == AppOffersModel.VideoButtonPosition.RIGHT) {
            this.buttonVideoLayout.setVisibility(0);
            this.buttonVideoLayoutLeft.setVisibility(8);
            this.videoButton = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemButtonVideo);
            this.videoRewardText = (TextView) findViewById(R.id.gamewallGamesListItemVideoRewardText);
            this.videoRewardIcon = (ImageView) findViewById(R.id.gamewallGamesListItemVideoRewardIcon);
        } else {
            this.buttonVideoLayout.setVisibility(8);
            this.buttonVideoLayoutLeft.setVisibility(0);
            this.videoButton = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemButtonVideoLeft);
            this.videoRewardText = (TextView) findViewById(R.id.gamewallGamesListItemVideoRewardTextLeft);
            this.videoRewardIcon = (ImageView) findViewById(R.id.gamewallGamesListItemVideoRewardIconLeft);
            this.buttonVideoLayout = this.buttonVideoLayoutLeft;
        }
        if (com.bee7.sdk.common.util.Utils.canVideoBePlayed(getContext(), p0, this.videoPrequaificationlType) && this.videoButton != null) {
            this.appOfferWithResult.setVideoOffered(true);
            this.videoButton.setOnClickListener(this.onVideoBtnClickListener);
            this.icon.setOnClickListener(this.onVideoBtnClickListener);
            this.titleLayout.setOnClickListener(this.onVideoBtnClickListener);
            this.videoButton.setOnBackgroundPaddingChangedListener(new Bee7ImageView.OnBackgroundPaddingChangedListener() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.1
                @Override // com.bee7.gamewall.views.Bee7ImageView.OnBackgroundPaddingChangedListener
                public void onPaddingSet(boolean set) {
                    GameWallUnitOfferBanner.this.icon.setOnTouchPaddingChange(set);
                }
            });
            this.icon.setOnBackgroundPaddingChangedListener(new Bee7ImageView.OnBackgroundPaddingChangedListener() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.2
                @Override // com.bee7.gamewall.views.Bee7ImageView.OnBackgroundPaddingChangedListener
                public void onPaddingSet(boolean set) {
                    GameWallUnitOfferBanner.access$000(GameWallUnitOfferBanner.this).setOnTouchPaddingChange(set);
                }
            });
            this.titleLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    if (event.getAction() == 0) {
                        GameWallUnitOfferBanner.this.icon.setOnTouchPaddingChange(true);
                        GameWallUnitOfferBanner.access$000(GameWallUnitOfferBanner.this).setOnTouchPaddingChange(true);
                    } else if (event.getAction() == 1 || event.getAction() == 3) {
                        GameWallUnitOfferBanner.this.icon.setOnTouchPaddingChange(false);
                        GameWallUnitOfferBanner.access$000(GameWallUnitOfferBanner.this).setOnTouchPaddingChange(false);
                    }
                    return false;
                }
            });
            if ((this.videoPrequaificationlType == AppOffersModel.VideoPrequalType.INLINE_REWARD || this.videoPrequaificationlType == AppOffersModel.VideoPrequalType.FULLSCREEN_REWARD) && !this.rewardAlreadyGiven && this.appOffer.getVideoReward() > 0) {
                this.videoRewardText.setVisibility(0);
                this.videoRewardIcon.setVisibility(0);
                this.videoRewardText.setText("+" + ((int) (this.appOffer.getVideoReward() * this.exchangeRate)));
            } else {
                this.videoRewardText.setVisibility(8);
                this.videoRewardIcon.setVisibility(8);
            }
        } else {
            this.buttonVideoLayout.setVisibility(8);
            this.icon.setOnClickListener(this.onClickListener);
            this.titleLayout.setOnClickListener(this.onClickListener);
            this.button.setOnBackgroundPaddingChangedListener(new Bee7ImageView.OnBackgroundPaddingChangedListener() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.4
                @Override // com.bee7.gamewall.views.Bee7ImageView.OnBackgroundPaddingChangedListener
                public void onPaddingSet(boolean set) {
                    GameWallUnitOfferBanner.this.icon.setOnTouchPaddingChange(set);
                }
            });
            this.icon.setOnBackgroundPaddingChangedListener(new Bee7ImageView.OnBackgroundPaddingChangedListener() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.5
                @Override // com.bee7.gamewall.views.Bee7ImageView.OnBackgroundPaddingChangedListener
                public void onPaddingSet(boolean set) {
                    GameWallUnitOfferBanner.access$100(GameWallUnitOfferBanner.this).setOnTouchPaddingChange(set);
                }
            });
            this.titleLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.6
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    if (event.getAction() == 0) {
                        GameWallUnitOfferBanner.this.icon.setOnTouchPaddingChange(true);
                        GameWallUnitOfferBanner.access$100(GameWallUnitOfferBanner.this).setOnTouchPaddingChange(true);
                    } else if (event.getAction() == 1 || event.getAction() == 3) {
                        GameWallUnitOfferBanner.this.icon.setOnTouchPaddingChange(false);
                        GameWallUnitOfferBanner.access$100(GameWallUnitOfferBanner.this).setOnTouchPaddingChange(false);
                    }
                    return false;
                }
            });
        }
        if (this.appOffer.showUserRatings()) {
            this.description.setVisibility(8);
            this.ratingsLayout.removeAllViews();
            this.ratingsLayout.setVisibility(0);
            double num = this.appOffer.getUserRating();
            if (num > 0.0d) {
                int numberOfFullStars = (int) num;
                double fractionalPart = num - ((double) numberOfFullStars);
                for (int i = 0; i < 5; i++) {
                    ImageView imageView = new ImageView(getContext());
                    if (i < numberOfFullStars) {
                        imageView.setImageDrawable(getResources().getDrawable(R.drawable.bee7_star_full));
                    } else if (i == numberOfFullStars && fractionalPart > 0.0d) {
                        imageView.setImageDrawable(getResources().getDrawable(R.drawable.bee7_star_half));
                    } else {
                        imageView.setImageDrawable(getResources().getDrawable(R.drawable.bee7_star_empty));
                    }
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, -2);
                    params.rightMargin = getResources().getDimensionPixelSize(R.dimen.bee7_offer_banner_rating_spacing);
                    imageView.setLayoutParams(params);
                    LinearLayout linearLayout = this.ratingsLayout;
                    if (imageView != null) {
                        linearLayout.addView(imageView);
                    }
                }
            } else {
                this.ratingsLayout.setVisibility(8);
                this.description.setVisibility(0);
                this.description.setText(this.appOffer.getLocalizedDescription());
            }
        } else {
            this.ratingsLayout.setVisibility(8);
            this.description.setVisibility(0);
            this.description.setText(this.appOffer.getLocalizedDescription());
        }
        if (this.appOffer.getState() == AppOffer.State.CONNECTED) {
            this.button.setImageDrawable(getResources().getDrawable(R.drawable.bee7_btn_game));
            RelativeLayout.LayoutParams params2 = (RelativeLayout.LayoutParams) this.button.getLayoutParams();
            params2.width = getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_button_game_width);
            params2.height = getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_button_height);
            this.button.setLayoutParams(params2);
            this.description.setVisibility(8);
            this.ratingsLayout.setVisibility(8);
        } else {
            this.button.setImageDrawable(getResources().getDrawable(R.drawable.bee7_btn_dl));
            RelativeLayout.LayoutParams params3 = (RelativeLayout.LayoutParams) this.button.getLayoutParams();
            params3.width = getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_button_dl_width);
            params3.height = getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_button_height);
            this.button.setLayoutParams(params3);
        }
        this.button.setOnClickListener(this.onClickListener);
        setAppOfferIcon();
    }

    public void safedk_GameWallUnitOfferBanner_update_c55735e80ec069aff855ccb79da0331f() {
        update(this.appOffer);
    }

    public void safedk_GameWallUnitOfferBanner_addVideoView_94e050e5b4c269d690f079d468bb6375(final Publisher p0, OnVideoRewardGeneratedListener p1) {
        this.videoComponent = new VideoComponent(getContext());
        this.videoComponent.setup(this.appOffer, this.onOfferClickListener, p1, this.appOfferWithResult, new VideoComponent.VideoComponentCallbacks() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.9
            @Override // com.bee7.gamewall.video.VideoComponent.VideoComponentCallbacks
            public void onVideoEnd() {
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
                        boolean rewardAlreadyGiven = new SharedPreferencesRewardsHelper(GameWallUnitOfferBanner.this.getContext(), p0.getAppOffersModel().getVideoPrequalGlobalConfig().getMaxDailyRewardFreq()).hasBeenRewardAlreadyGiven(GameWallUnitOfferBanner.this.appOffer.getId(), GameWallUnitOfferBanner.this.appOffer.getCampaignId());
                        if (p0.getAppOffersModel().getVideoPrequaificationlType() == AppOffersModel.VideoPrequalType.INLINE_REWARD && !rewardAlreadyGiven && !GameWallUnitOfferBanner.this.isCloseNoticeShowing()) {
                            GameWallUnitOfferBanner.this.showCloseNotice();
                        } else {
                            GameWallUnitOfferBanner.this.removeVideoView(null, true, null, false);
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
        }, new ExoVideoPlayer.GameWallCallback() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.10
            @Override // com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer.GameWallCallback
            public void refreshGameWall() {
            }
        }, false, true);
        this.videoComponent.setTag("video");
        this.videoComponent.showCloseButton(true);
        this.videoComponent.showCloseNoticeCloseButton(true);
        if (this.videoViewExpansionAnim == null || this.videoViewExpansionAnim.hasEnded() || this.videoViewCollapseAnim == null || this.videoViewCollapseAnim.hasEnded()) {
            LinearLayout linearLayout = this.videoPlaceholder;
            VideoComponent videoComponent = this.videoComponent;
            if (videoComponent != null) {
                linearLayout.addView(videoComponent, -1, 1);
            }
            this.videoViewExpansionAnim = AnimFactory.createTransformExpansionVideo(this.videoComponent, this.videoPlaceholder);
            this.videoViewExpansionAnim.setDuration(350L);
            this.videoViewExpansionAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.11
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    if (GameWallUnitOfferBanner.access$100(GameWallUnitOfferBanner.this) != null) {
                        GameWallUnitOfferBanner.access$100(GameWallUnitOfferBanner.this).setEnabled(false);
                    }
                    if (GameWallUnitOfferBanner.access$000(GameWallUnitOfferBanner.this) != null) {
                        GameWallUnitOfferBanner.access$000(GameWallUnitOfferBanner.this).setEnabled(false);
                    }
                    new Handler().postDelayed(new Runnable() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (GameWallUnitOfferBanner.access$100(GameWallUnitOfferBanner.this) != null) {
                                GameWallUnitOfferBanner.access$100(GameWallUnitOfferBanner.this).setEnabled(true);
                            }
                            if (GameWallUnitOfferBanner.access$000(GameWallUnitOfferBanner.this) != null) {
                                GameWallUnitOfferBanner.access$000(GameWallUnitOfferBanner.this).setEnabled(true);
                            }
                        }
                    }, 350L);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (GameWallUnitOfferBanner.access$100(GameWallUnitOfferBanner.this) != null) {
                        GameWallUnitOfferBanner.access$100(GameWallUnitOfferBanner.this).setEnabled(true);
                    }
                    if (GameWallUnitOfferBanner.access$000(GameWallUnitOfferBanner.this) != null) {
                        GameWallUnitOfferBanner.access$000(GameWallUnitOfferBanner.this).setEnabled(true);
                    }
                    GameWallUnitOfferBanner.access$300(GameWallUnitOfferBanner.this).showVideo();
                    GameWallUnitOfferBanner.access$202(GameWallUnitOfferBanner.this, true);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            this.videoComponent.startAnimation(this.videoViewExpansionAnim);
        }
    }

    public boolean safedk_GameWallUnitOfferBanner_removeVideoView_4b7c3fc30b526c8161cb3e96e3168a8d(final Animation.AnimationListener p0, boolean p1, OnVideoWithRewardPlayingListener p2, boolean p3) {
        if (this.videoPlaceholder.getChildCount() <= 0) {
            return false;
        }
        this.rewardAlreadyGiven = this.sharedPreferencesRewardsHelper.hasBeenRewardAlreadyGiven(this.appOffer.getId(), this.appOffer.getCampaignId());
        if (this.videoComponent.isVideoPlaying() && this.videoPrequaificationlType == AppOffersModel.VideoPrequalType.INLINE_REWARD && !this.videoComponent.isCloseNoticeShown() && !this.rewardAlreadyGiven && p3 && !this.videoComponent.isCtaShowing() && p2 != null) {
            p2.onVideoWithRewardPlaying(this.column, this.index, this);
            return false;
        }
        if (this.videoComponent.isVideoPlaying() || this.videoComponent.isCloseNoticeShown()) {
            this.videoComponent.reportVideoWatchedEvent();
        }
        if (p1 && (this.videoViewCollapseAnim == null || this.videoViewCollapseAnim.hasEnded() || this.videoViewExpansionAnim == null || this.videoViewExpansionAnim.hasEnded())) {
            View view = this.videoPlaceholder.getChildAt(0);
            this.videoViewCollapseAnim = AnimFactory.createTransformCollapseVideo(view, this.videoPlaceholder);
            this.videoViewCollapseAnim.setDuration(350L);
            this.videoViewCollapseAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.gamewall.GameWallUnitOfferBanner.12
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    if (GameWallUnitOfferBanner.access$400(GameWallUnitOfferBanner.this) != null && GameWallUnitOfferBanner.access$300(GameWallUnitOfferBanner.this) != null && !GameWallUnitOfferBanner.access$300(GameWallUnitOfferBanner.this).isCtaShowing()) {
                        GameWallUnitOfferBanner.access$300(GameWallUnitOfferBanner.this).onPause();
                    }
                    GameWallUnitOfferBanner.access$300(GameWallUnitOfferBanner.this).remove();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    GameWallUnitOfferBanner.access$400(GameWallUnitOfferBanner.this).removeAllViews();
                    if (p0 != null) {
                        p0.onAnimationEnd(animation);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            view.startAnimation(this.videoViewCollapseAnim);
            return true;
        }
        this.videoPlaceholder.removeAllViews();
        return true;
    }

    public boolean safedk_GameWallUnitOfferBanner_isVideoPlaying_8448e6a8ce6d310310b45b90878effba() {
        if (this.videoComponent != null) {
            return this.videoComponent.isVideoPlaying();
        }
        return false;
    }

    public void safedk_GameWallUnitOfferBanner_replayVideo_1eb39cc9b6e3f1950537123720838f1e() {
        if (this.videoComponent != null) {
            this.videoComponent.replayVideo();
        }
    }

    public boolean safedk_GameWallUnitOfferBanner_isVideoViewShown_4f5097b068be2cfd5b91ebb966a1be02() {
        return this.videoPlaceholder.getChildCount() > 0;
    }

    public boolean safedk_GameWallUnitOfferBanner_isCloseNoticeShowing_8143a14cb4ea6f5075e1156961f332f2() {
        if (this.videoComponent != null) {
            return this.videoComponent.isCloseNoticeShown();
        }
        return false;
    }

    public void safedk_GameWallUnitOfferBanner_showCloseNotice_63f99280015161d5f6dec20d36439ba6() {
        if (this.videoComponent != null) {
            this.rewardAlreadyGiven = this.sharedPreferencesRewardsHelper.hasBeenRewardAlreadyGiven(this.appOffer.getId(), this.appOffer.getCampaignId());
            if (this.videoComponent.isVideoPlaying() && this.videoPrequaificationlType == AppOffersModel.VideoPrequalType.INLINE_REWARD && !this.rewardAlreadyGiven) {
                this.videoComponent.showCloseNotice();
            }
        }
    }

    public AppOffer safedk_GameWallUnitOfferBanner_getAppOffer_b00e313385dce564719f6d8b11cb426b(String p0) {
        return this.appOffer;
    }

    public VideoComponent safedk_GameWallUnitOfferBanner_getVideoComponent_209d4a8ed6910dfb5d4e9faf602be719() {
        return this.videoComponent;
    }

    public boolean safedk_GameWallUnitOfferBanner_icCtaShowing_fd723bf1492c9f72f35c60ab0f80b6dc() {
        return this.videoComponent.isCtaShowing();
    }
}
