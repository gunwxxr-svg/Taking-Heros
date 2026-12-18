package com.bee7.sdk.adunit;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.common.assets.AssetsManager;
import com.bee7.sdk.common.assets.AssetsManagerSetBitmapTask;
import com.bee7.sdk.common.util.IconDrawableHelper;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.PublisherConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferDefaultIconListener;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResultImpl;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.Bee7FilesBridge;
import com.safedk.android.internal.partials.Bee7ThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.net.URL;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public class Bee7VideoUnitActivity extends Activity implements NonObfuscatable {
    private static final String CACHE_LOCAL_DIR = ".Bee7PublisherImgCache";
    private final long ANIMATION_AFTER_VIDEO_END;
    private final long ANIMATION_DURATION_LONG;
    private final long ANIMATION_DURATION_MEDIUM;
    private final long ANIMATION_DURATION_SHORT;
    private final String TAG;
    private PublisherConfiguration.VideoAdUnitConfig adUnitConfig;
    private String adUnitId;
    private ImageView backgroundImage;
    private Bee7VideoUnitInterface bee7VideoUnitInterface;
    Handler bufferHandler;
    private View closeIcon;
    private DialogSpinnerRedirect dialogSpinnerRedirect;
    private LinearLayout downloadButton;
    private RelativeLayout endLayout;
    private boolean endScreenShown;
    private boolean focus;
    private boolean ignoreFocusChange;
    private AppOfferWithResult offer;
    private ImageView offerIcon;
    private boolean onClickWasTriggered;
    private boolean onCloseAlreadyCalled;
    private boolean onVideoEndAlreadyCalled;
    private ProgressBar progressBar;
    private int progressOfVideoAlreadyPlayed;
    private boolean showVideoClose;
    private boolean timeoutDetector;
    private View videoCloseIcon;
    private LinearLayout videoDownload;
    private FrameLayout videoFrame;
    private boolean videoHideAllreadyCalled;
    private RelativeLayout videoLayout;
    private ImageView videoMute;
    private VideoPlayerInterface videoPlayerInterface;
    private GameWallConfiguration.VideoPrequalGlobalConfig videoPrequalGlobalConfig;
    private View videoProgressBar;
    private boolean videoReplay;
    private boolean videoShown;
    private LinearLayout videoUnitPopup;

    /* JADX INFO: loaded from: classes.dex */
    public interface Bee7VideoUnitInterface {
        void onClose(String str, AppOfferWithResult appOfferWithResult, int i);

        void onDestroy(String str);

        void onEndScreenClick(String str, AppOfferWithResult appOfferWithResult, Callable<Void> callable);

        void onError(String str, boolean z, String str2, AppOfferWithResult appOfferWithResult, int i);

        void onPause(int i, String str, AppOfferWithResult appOfferWithResult);

        void onResume(String str);

        void onVideoClickEnabled(String str, AppOfferWithResult appOfferWithResult, int i);

        void onVideoEnd(int i, boolean z, String str, AppOfferWithResult appOfferWithResult);

        void onVideoMute(boolean z, String str, AppOfferWithResult appOfferWithResult);

        void onVideoReplay(String str, AppOfferWithResult appOfferWithResult);

        void onVideoScreenClick(String str, AppOfferWithResult appOfferWithResult, Callable<Void> callable);

        void onVideoStart(String str, AppOfferWithResult appOfferWithResult);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7VideoUnitActivity() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/Bee7VideoUnitActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/Bee7VideoUnitActivity;-><init>()V");
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.bee7");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/Bee7VideoUnitActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/adunit/Bee7VideoUnitActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_Bee7VideoUnitActivity_onCreate_1d597472dd9352e3a93ab6e18b146768(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/Bee7VideoUnitActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/Bee7VideoUnitActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/adunit/Bee7VideoUnitActivity;->onDestroy()V");
        safedk_Bee7VideoUnitActivity_onDestroy_cf71b3a6747441ab6ba4c276f838406e();
        startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/Bee7VideoUnitActivity;->onDestroy()V");
    }

    private Bee7VideoUnitActivity(StartTimeStats p1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/Bee7VideoUnitActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/adunit/Bee7VideoUnitActivity;-><init>()V")) {
            this.TAG = Bee7VideoUnitActivity.class.getSimpleName();
            this.ANIMATION_DURATION_SHORT = 200L;
            this.ANIMATION_DURATION_MEDIUM = 350L;
            this.ANIMATION_DURATION_LONG = 550L;
            this.ANIMATION_AFTER_VIDEO_END = 850L;
            this.videoShown = true;
            this.endScreenShown = false;
            this.onCloseAlreadyCalled = false;
            this.onVideoEndAlreadyCalled = false;
            this.onClickWasTriggered = false;
            this.videoHideAllreadyCalled = false;
            this.videoReplay = false;
            this.timeoutDetector = false;
            this.showVideoClose = false;
            this.focus = false;
            this.ignoreFocusChange = false;
            this.adUnitId = "";
            this.progressOfVideoAlreadyPlayed = 0;
            this.bufferHandler = new Handler();
        }
    }

    protected void safedk_Bee7VideoUnitActivity_onCreate_1d597472dd9352e3a93ab6e18b146768(Bundle p0) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onCreate()", new Object[0]);
        if (getIntent() != null) {
            this.adUnitId = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), "adUnitId");
        }
        this.offer = new AppOfferWithResultImpl(AdUnitManager.getInstance().getCurrentAppOffer(this.adUnitId));
        this.offer.setVideoOffered(true);
        this.offer.setUnitType(GameWallConfiguration.UnitType.OFFER_VIDEO);
        this.offer.setLayoutType(GameWallConfiguration.LayoutType.LANDSCAPE_LEFT);
        this.offer.setGameWallPosition(new Pair<>(0, 0));
        this.videoPrequalGlobalConfig = AdUnitManager.getInstance().getVideoPrequalGlobalConfig();
        this.bee7VideoUnitInterface = AdUnitManager.getInstance();
        this.adUnitConfig = AdUnitManager.getInstance().getVideoAdUnitConfig(this.adUnitId);
        setupMainWindowDisplayMode();
        super.onCreate(p0);
        setContentView(getResources().getIdentifier("bee7_video_unit_layout", TtmlNode.TAG_LAYOUT, getPackageName()));
        if (this.offer.getAppOffer() == null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to get current app offer", new Object[0]);
            finish();
        } else {
            settupContentLayout();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        setupMainWindowDisplayMode();
        super.onResume();
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onResume()", new Object[0]);
        if (this.onClickWasTriggered && this.dialogSpinnerRedirect != null && this.dialogSpinnerRedirect.isShowing()) {
            this.dialogSpinnerRedirect.dismiss();
            if (this.videoPlayerInterface != null) {
                this.videoPlayerInterface.stopVideo();
            }
            if (this.videoShown) {
                hideVideoShowEnd(false);
            }
        }
        if (this.dialogSpinnerRedirect != null && this.dialogSpinnerRedirect.isShowing()) {
            this.dialogSpinnerRedirect.dismiss();
        }
        getWindow().addFlags(128);
        if (this.bee7VideoUnitInterface != null) {
            this.bee7VideoUnitInterface.onResume(this.adUnitId);
        }
        this.ignoreFocusChange = false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onPause()", new Object[0]);
        if (this.bee7VideoUnitInterface != null) {
            this.bee7VideoUnitInterface.onPause(this.videoPlayerInterface != null ? this.videoPlayerInterface.getProgress() : 0, this.adUnitId, this.offer);
        }
        if (Build.VERSION.SDK_INT >= 11) {
            pauseVideo(false);
            this.ignoreFocusChange = true;
        }
        getWindow().clearFlags(128);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onStop()", new Object[0]);
    }

    protected void safedk_Bee7VideoUnitActivity_onDestroy_cf71b3a6747441ab6ba4c276f838406e() {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onDestroy()", new Object[0]);
        if (this.videoShown && !this.onVideoEndAlreadyCalled && this.bee7VideoUnitInterface != null) {
            this.bee7VideoUnitInterface.onVideoEnd(this.videoPlayerInterface != null ? this.videoPlayerInterface.getProgress() : 0, false, this.adUnitId, this.offer);
        }
        if (!this.onCloseAlreadyCalled && this.bee7VideoUnitInterface != null) {
            this.bee7VideoUnitInterface.onClose(this.adUnitId, this.offer, this.videoPlayerInterface != null ? this.videoPlayerInterface.getProgress() : 0);
        }
        if (this.bee7VideoUnitInterface != null) {
            this.bee7VideoUnitInterface.onDestroy(this.adUnitId);
        }
        if (this.videoPlayerInterface != null) {
            this.videoPlayerInterface.onDestroy();
        }
        if (this.dialogSpinnerRedirect != null && this.dialogSpinnerRedirect.isShowing()) {
            this.dialogSpinnerRedirect.dismiss();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.endScreenShown || (this.videoCloseIcon != null && this.videoCloseIcon.getVisibility() == 0)) {
            if (this.bee7VideoUnitInterface != null) {
                this.bee7VideoUnitInterface.onClose(this.adUnitId, this.offer, this.videoPlayerInterface != null ? this.videoPlayerInterface.getProgress() : 0);
                this.onCloseAlreadyCalled = true;
            }
            super.onBackPressed();
        }
    }

    void pauseVideo(boolean hasFocus) {
        if (hasFocus != this.focus && !this.ignoreFocusChange) {
            this.focus = hasFocus;
            if (hasFocus) {
                if (this.videoShown) {
                    if (this.videoPlayerInterface != null) {
                        if (this.videoPlayerInterface.isFinishedPlaying()) {
                            com.bee7.sdk.common.util.Logger.debug(this.TAG, "isFinishedPlaying", new Object[0]);
                            if (this.bee7VideoUnitInterface != null) {
                                this.bee7VideoUnitInterface.onVideoEnd(this.videoPlayerInterface.getProgress(), false, this.adUnitId, this.offer);
                                this.onVideoEndAlreadyCalled = true;
                            }
                            hideVideoShowEnd(true);
                            return;
                        }
                        com.bee7.sdk.common.util.Logger.debug(this.TAG, "videoPlayerInterface onResume", new Object[0]);
                        this.videoPlayerInterface.onResume();
                        if (!this.timeoutDetector) {
                            postVideoBufferTimeout();
                            return;
                        }
                        return;
                    }
                    if (this.videoPrequalGlobalConfig != null) {
                        com.bee7.sdk.common.util.Logger.debug(this.TAG, "videoPlayerInterface onResume 2", new Object[0]);
                        this.videoPlayerInterface = createExoVideoPlayer();
                        this.videoPlayerInterface.onResume();
                        showVideoLayout(false);
                        if (!this.timeoutDetector) {
                            postVideoBufferTimeout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.videoPlayerInterface != null) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "videoPlayerInterface onPause", new Object[0]);
                this.videoPlayerInterface.onPause();
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onWindowFocusChanged: " + hasFocus, new Object[0]);
        pauseVideo(hasFocus);
    }

    private VideoPlayerInterface createExoVideoPlayer() {
        return new ExoVideoPlayer(this, this.offer.getAppOffer().getVideoUrl(), 0L, this.adUnitConfig != null && this.adUnitConfig.isMuteOn(), false, false, new VideoCallbackListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.1
            float parentWidth = 0.0f;
            ViewGroup.LayoutParams progressParams;

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            @TargetApi(11)
            public ViewGroup onSurfaceView(TextureView textureView) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "onSurfaceView", new Object[0]);
                Bee7VideoUnitActivity.this.videoFrame.removeAllViews();
                FrameLayout frameLayout = Bee7VideoUnitActivity.this.videoFrame;
                if (textureView != null) {
                    frameLayout.addView(textureView);
                }
                Bee7VideoUnitActivity.this.videoLayout.setAlpha(0.0f);
                return Bee7VideoUnitActivity.this.videoFrame;
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onError(String exception, boolean isVideoDisabled) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "onError " + exception, new Object[0]);
                if (Bee7VideoUnitActivity.this.bee7VideoUnitInterface != null) {
                    Bee7VideoUnitActivity.this.bee7VideoUnitInterface.onError(exception, isVideoDisabled, Bee7VideoUnitActivity.this.adUnitId, Bee7VideoUnitActivity.this.offer, Bee7VideoUnitActivity.this.progressOfVideoAlreadyPlayed);
                }
                Bee7VideoUnitActivity.this.hideVideoShowEnd(false);
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onVideoEnd(int videoPlayed, boolean error) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "onVideoEnd " + videoPlayed + ", error " + error, new Object[0]);
                if (Bee7VideoUnitActivity.this.bee7VideoUnitInterface != null) {
                    Bee7VideoUnitActivity.this.bee7VideoUnitInterface.onVideoEnd(videoPlayed, error, Bee7VideoUnitActivity.this.adUnitId, Bee7VideoUnitActivity.this.offer);
                    Bee7VideoUnitActivity.this.onVideoEndAlreadyCalled = true;
                }
                Bee7VideoUnitActivity.this.hideVideoShowEnd(true);
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onVideoStart() {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "onVideoStart", new Object[0]);
                if (Bee7VideoUnitActivity.this.bee7VideoUnitInterface != null) {
                    Bee7VideoUnitActivity.this.bee7VideoUnitInterface.onVideoStart(Bee7VideoUnitActivity.this.adUnitId, Bee7VideoUnitActivity.this.offer);
                }
                Bee7VideoUnitActivity.this.showVideoFrame(true);
                Bee7VideoUnitActivity.this.removeVideoBufferTimeout();
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onBuffer(boolean buffering) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "onBuffer " + buffering, new Object[0]);
                if (buffering) {
                    Bee7VideoUnitActivity.this.progressBar.setVisibility(0);
                    if (!Bee7VideoUnitActivity.this.timeoutDetector) {
                        Bee7VideoUnitActivity.this.postVideoBufferTimeout();
                        return;
                    }
                    return;
                }
                Bee7VideoUnitActivity.this.progressBar.setVisibility(8);
                Bee7VideoUnitActivity.this.removeVideoBufferTimeout();
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onTimeToEndUpdate(long progress) {
            }

            @Override // com.bee7.sdk.adunit.VideoCallbackListener
            public void onProgress(long progress, long max) {
                if (!Bee7VideoUnitActivity.this.videoReplay) {
                    if (Bee7VideoUnitActivity.this.adUnitConfig.getDownloadBtnSecs() <= 0 || progress < Bee7VideoUnitActivity.this.adUnitConfig.getDownloadBtnSecs() * 1000) {
                        if (Bee7VideoUnitActivity.this.videoDownload.getVisibility() != 8) {
                            Bee7VideoUnitActivity.this.videoDownload.setVisibility(8);
                        }
                    } else if (Bee7VideoUnitActivity.this.videoDownload.getVisibility() == 8) {
                        Bee7VideoUnitActivity.this.videoDownload.setVisibility(4);
                        Animation videoViewShowAnim = Bee7VideoUnitActivity.this.createAlphaShow(Bee7VideoUnitActivity.this.videoDownload);
                        videoViewShowAnim.setDuration(350L);
                        videoViewShowAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.1.1
                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationStart(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationEnd(Animation animation) {
                                Bee7VideoUnitActivity.this.videoDownload.setVisibility(0);
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationRepeat(Animation animation) {
                            }
                        });
                        Bee7VideoUnitActivity.this.videoDownload.startAnimation(videoViewShowAnim);
                        if (Bee7VideoUnitActivity.this.bee7VideoUnitInterface != null) {
                            Bee7VideoUnitActivity.this.bee7VideoUnitInterface.onVideoClickEnabled(Bee7VideoUnitActivity.this.adUnitId, Bee7VideoUnitActivity.this.offer, Bee7VideoUnitActivity.this.adUnitConfig.getDownloadBtnSecs());
                        }
                    }
                    if (!Bee7VideoUnitActivity.this.timeoutDetector) {
                        if ((Bee7VideoUnitActivity.this.adUnitConfig.getCloseBtnSecs() <= 0 || progress < Bee7VideoUnitActivity.this.adUnitConfig.getCloseBtnSecs() * 1000) && !Bee7VideoUnitActivity.this.showVideoClose) {
                            if (Bee7VideoUnitActivity.this.videoCloseIcon.getVisibility() != 8) {
                                Bee7VideoUnitActivity.this.videoCloseIcon.setVisibility(8);
                            }
                        } else if (Bee7VideoUnitActivity.this.videoCloseIcon.getVisibility() == 8) {
                            Bee7VideoUnitActivity.this.videoCloseIcon.setVisibility(4);
                            Animation videoViewShowAnim2 = Bee7VideoUnitActivity.this.createAlphaShow(Bee7VideoUnitActivity.this.videoCloseIcon);
                            videoViewShowAnim2.setDuration(350L);
                            videoViewShowAnim2.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.1.2
                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationStart(Animation animation) {
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationEnd(Animation animation) {
                                    Bee7VideoUnitActivity.this.videoCloseIcon.setVisibility(0);
                                }

                                @Override // android.view.animation.Animation.AnimationListener
                                public void onAnimationRepeat(Animation animation) {
                                }
                            });
                            Bee7VideoUnitActivity.this.videoCloseIcon.startAnimation(videoViewShowAnim2);
                        }
                    }
                }
                if (this.parentWidth == 0.0f) {
                    this.parentWidth = ((LinearLayout) Bee7VideoUnitActivity.this.videoProgressBar.getParent()).getWidth();
                }
                if (this.progressParams == null) {
                    this.progressParams = Bee7VideoUnitActivity.this.videoProgressBar.getLayoutParams();
                }
                if (Bee7VideoUnitActivity.this.videoPlayerInterface.getProgress() > 0) {
                    Bee7VideoUnitActivity.this.progressOfVideoAlreadyPlayed = Bee7VideoUnitActivity.this.videoPlayerInterface.getProgress();
                }
                float step = this.parentWidth / max;
                float viewProgress = step * progress;
                this.progressParams.width = (int) viewProgress;
                Bee7VideoUnitActivity.this.videoProgressBar.setLayoutParams(this.progressParams);
            }
        }, this.videoPrequalGlobalConfig, new ExoVideoPlayer.GameWallCallback() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.2
            @Override // com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer.GameWallCallback
            public void refreshGameWall() {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "refreshGameWall", new Object[0]);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postVideoBufferTimeout() {
        this.timeoutDetector = true;
        this.bufferHandler.postDelayed(new Runnable() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.3
            @Override // java.lang.Runnable
            public void run() {
                if (Bee7VideoUnitActivity.this.videoShown) {
                    Bee7VideoUnitActivity.this.showVideoClose = true;
                    if (Bee7VideoUnitActivity.this.videoCloseIcon.getVisibility() == 8) {
                        Bee7VideoUnitActivity.this.videoCloseIcon.setVisibility(4);
                        Animation videoViewShowAnim = Bee7VideoUnitActivity.this.createAlphaShow(Bee7VideoUnitActivity.this.videoCloseIcon);
                        videoViewShowAnim.setDuration(350L);
                        videoViewShowAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.3.1
                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationStart(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationEnd(Animation animation) {
                                Bee7VideoUnitActivity.this.videoCloseIcon.setVisibility(0);
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationRepeat(Animation animation) {
                            }
                        });
                        Bee7VideoUnitActivity.this.videoCloseIcon.startAnimation(videoViewShowAnim);
                    }
                }
            }
        }, this.adUnitConfig.getCloseButtonAfterSecs() * 1000);
        this.bufferHandler.postDelayed(new Runnable() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.4
            @Override // java.lang.Runnable
            public void run() {
                if (Bee7VideoUnitActivity.this.dialogSpinnerRedirect != null && Bee7VideoUnitActivity.this.dialogSpinnerRedirect.isShowing()) {
                    Bee7VideoUnitActivity.this.dialogSpinnerRedirect.dismiss();
                }
                if (Bee7VideoUnitActivity.this.videoPlayerInterface != null) {
                    Bee7VideoUnitActivity.this.videoPlayerInterface.stopVideo();
                }
                if (Bee7VideoUnitActivity.this.videoShown) {
                    Bee7VideoUnitActivity.this.hideVideoShowEnd(false);
                }
            }
        }, (long) (this.adUnitConfig.getCloseButtonAfterSecs() * this.adUnitConfig.getCloseButtonAfterSecsFactor() * 1000.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeVideoBufferTimeout() {
        this.timeoutDetector = false;
        this.bufferHandler.removeCallbacksAndMessages(null);
    }

    @TargetApi(11)
    private void settupContentLayout() {
        this.videoLayout = (RelativeLayout) findViewById(getResources().getIdentifier("bee7_video_unit_video_layout", "id", getPackageName()));
        this.videoFrame = (FrameLayout) findViewById(getResources().getIdentifier("bee7_video_unit_video_frame", "id", getPackageName()));
        this.progressBar = (ProgressBar) findViewById(getResources().getIdentifier("bee7_video_unit_progress_bar", "id", getPackageName()));
        this.videoMute = (ImageView) findViewById(getResources().getIdentifier("bee7_video_unit_video_mute", "id", getPackageName()));
        this.endLayout = (RelativeLayout) findViewById(getResources().getIdentifier("bee7_video_unit_end_layout", "id", getPackageName()));
        this.offerIcon = (ImageView) findViewById(getResources().getIdentifier("bee7_video_unit_offer_icon", "id", getPackageName()));
        TextView offerName = (TextView) findViewById(getResources().getIdentifier("bee7_video_unit_offer_name", "id", getPackageName()));
        View replayIcon = findViewById(getResources().getIdentifier("bee7_video_unit_replay_icon", "id", getPackageName()));
        this.closeIcon = findViewById(getResources().getIdentifier("bee7_video_unit_close_icon", "id", getPackageName()));
        this.videoCloseIcon = findViewById(getResources().getIdentifier("bee7_video_unit_video_close_icon", "id", getPackageName()));
        ImageView logo = (ImageView) findViewById(getResources().getIdentifier("bee7_video_unit_trademark_icon", "id", getPackageName()));
        LinearLayout linearLayout = (LinearLayout) findViewById(getResources().getIdentifier("bee7_video_unit_offer_rating_layout", "id", getPackageName()));
        this.downloadButton = (LinearLayout) findViewById(getResources().getIdentifier("bee7_video_unit_offer_button", "id", getPackageName()));
        this.backgroundImage = (ImageView) findViewById(getResources().getIdentifier("bee7_video_unit_end_layout_background", "id", getPackageName()));
        this.videoProgressBar = findViewById(getResources().getIdentifier("bee7_video_unit_video_progress_bar", "id", getPackageName()));
        this.videoDownload = (LinearLayout) findViewById(getResources().getIdentifier("bee7_video_unit_video_download", "id", getPackageName()));
        this.videoUnitPopup = (LinearLayout) findViewById(getResources().getIdentifier("bee7_video_unit_popup", "id", getPackageName()));
        this.videoMute.setAlpha(0.7f);
        this.videoFrame.setAlpha(0.0f);
        if (this.adUnitConfig != null && this.adUnitConfig.isMuteOn()) {
            this.videoMute.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("bee7_video_unit_icon_sound_off_2", "drawable", getPackageName())));
        } else {
            this.videoMute.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("bee7_video_unit_icon_sound_on_2", "drawable", getPackageName())));
        }
        offerName.setText(this.offer.getAppOffer().getLocalizedName());
        logo.setColorFilter(Color.parseColor("#ffffff"), PorterDuff.Mode.SRC_ATOP);
        if (shouldHideFooter()) {
            logo.setVisibility(4);
        }
        setDownloadButtonBg(this.adUnitConfig);
        this.videoLayout.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.5
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                Bee7VideoUnitActivity.this.videoLayout.getViewTreeObserver().removeOnPreDrawListener(this);
                int videoWidth = Bee7VideoUnitActivity.this.videoLayout.getWidth();
                int videoHeight = (int) ((videoWidth / 16.0f) * 9.0f);
                if (videoHeight > Bee7VideoUnitActivity.this.videoLayout.getHeight()) {
                    videoHeight = Bee7VideoUnitActivity.this.videoLayout.getHeight();
                    videoWidth = (int) ((videoHeight / 9.0f) * 16.0f);
                }
                RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(videoWidth, videoHeight);
                params.addRule(13, -1);
                Bee7VideoUnitActivity.this.videoFrame.setLayoutParams(params);
                try {
                    URL cUrl = new URL(Bee7VideoUnitActivity.this.offer.getAppOffer().getCreativeUrl());
                    AssetsManagerSetBitmapTask task = new AssetsManagerSetBitmapTask(cUrl, Bee7VideoUnitActivity.this) { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.5.1
                        @Override // com.bee7.sdk.common.assets.AssetsManagerSetBitmapTask
                        public void bitmapLoadedPost(Bitmap bitmap) {
                            if (bitmap != null && Bee7VideoUnitActivity.this.backgroundImage != null) {
                                Bee7VideoUnitActivity.this.backgroundImage.setImageBitmap(bitmap);
                            }
                        }
                    };
                    task.setParams(Bee7VideoUnitActivity.this.offer.getAppOffer());
                    AssetsManager.getInstance().runBlurryEndScreenTask(task, Bee7VideoUnitActivity.this.videoLayout.getWidth(), Bee7VideoUnitActivity.this.videoLayout.getHeight(), 0.7f, 3);
                    return false;
                } catch (Exception e) {
                    return false;
                }
            }
        });
        if (Build.VERSION.SDK_INT >= 11) {
            setLayoutCallbacks(this.videoFrame);
        }
        double num = this.offer.getAppOffer().getUserRating();
        if (num >= (this.adUnitConfig != null ? this.adUnitConfig.getRatingsMin() : 100.0d)) {
            int numberOfFullStars = (int) num;
            double fractionalPart = num - ((double) numberOfFullStars);
            for (int i = 0; i < 5; i++) {
                ImageView imageView = new ImageView(this);
                if (i < numberOfFullStars) {
                    imageView.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("bee7_video_unit_star_full", "drawable", getPackageName())));
                } else if (i == numberOfFullStars && fractionalPart > 0.0d) {
                    imageView.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("bee7_video_unit_star_half", "drawable", getPackageName())));
                } else {
                    imageView.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("bee7_video_unit_star_empty", "drawable", getPackageName())));
                }
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(getResources().getDimensionPixelSize(getResources().getIdentifier("bee7_video_unit_rating_icon_size", "dimen", getPackageName())), getResources().getDimensionPixelSize(getResources().getIdentifier("bee7_video_unit_rating_icon_size", "dimen", getPackageName())));
                params.rightMargin = getResources().getDimensionPixelSize(getResources().getIdentifier("bee7_video_unit_rating_spacing", "dimen", getPackageName()));
                imageView.setLayoutParams(params);
                if (imageView != null) {
                    linearLayout.addView(imageView);
                }
            }
        } else {
            linearLayout.setVisibility(4);
        }
        this.dialogSpinnerRedirect = new DialogSpinnerRedirect(this, true);
        this.videoMute.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (Bee7VideoUnitActivity.this.videoPlayerInterface == null || !Bee7VideoUnitActivity.this.videoPlayerInterface.toggleSound(false)) {
                    com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "toggleSound true", new Object[0]);
                    Bee7VideoUnitActivity.this.videoMute.setImageDrawable(Bee7VideoUnitActivity.this.getResources().getDrawable(Bee7VideoUnitActivity.this.getResources().getIdentifier("bee7_video_unit_icon_sound_off_2", "drawable", Bee7VideoUnitActivity.this.getPackageName())));
                    if (Bee7VideoUnitActivity.this.bee7VideoUnitInterface != null) {
                        Bee7VideoUnitActivity.this.bee7VideoUnitInterface.onVideoMute(true, Bee7VideoUnitActivity.this.adUnitId, Bee7VideoUnitActivity.this.offer);
                        return;
                    }
                    return;
                }
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "toggleSound false", new Object[0]);
                Bee7VideoUnitActivity.this.videoMute.setImageDrawable(Bee7VideoUnitActivity.this.getResources().getDrawable(Bee7VideoUnitActivity.this.getResources().getIdentifier("bee7_video_unit_icon_sound_on_2", "drawable", Bee7VideoUnitActivity.this.getPackageName())));
                if (Bee7VideoUnitActivity.this.bee7VideoUnitInterface != null) {
                    Bee7VideoUnitActivity.this.bee7VideoUnitInterface.onVideoMute(false, Bee7VideoUnitActivity.this.adUnitId, Bee7VideoUnitActivity.this.offer);
                }
            }
        });
        replayIcon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (Bee7VideoUnitActivity.this.videoPlayerInterface != null) {
                    Bee7VideoUnitActivity.this.videoPlayerInterface.replayVideo();
                }
                if (Bee7VideoUnitActivity.this.bee7VideoUnitInterface != null) {
                    Bee7VideoUnitActivity.this.bee7VideoUnitInterface.onVideoReplay(Bee7VideoUnitActivity.this.adUnitId, Bee7VideoUnitActivity.this.offer);
                }
                Bee7VideoUnitActivity.this.onClickWasTriggered = false;
                Bee7VideoUnitActivity.this.videoReplay = true;
                Bee7VideoUnitActivity.this.showVideoLayout(Bee7VideoUnitActivity.this.videoReplay);
            }
        });
        this.closeIcon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int progress;
                if (Bee7VideoUnitActivity.this.bee7VideoUnitInterface != null) {
                    Bee7VideoUnitInterface bee7VideoUnitInterface = Bee7VideoUnitActivity.this.bee7VideoUnitInterface;
                    String str = Bee7VideoUnitActivity.this.adUnitId;
                    AppOfferWithResult appOfferWithResult = Bee7VideoUnitActivity.this.offer;
                    if (Bee7VideoUnitActivity.this.videoPlayerInterface != null) {
                        progress = Bee7VideoUnitActivity.this.videoPlayerInterface.getProgress();
                    } else {
                        progress = 0;
                    }
                    bee7VideoUnitInterface.onClose(str, appOfferWithResult, progress);
                    Bee7VideoUnitActivity.this.onCloseAlreadyCalled = true;
                }
                Bee7VideoUnitActivity.this.finish();
            }
        });
        offerName.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "Offer name click", new Object[0]);
                Bee7VideoUnitActivity.this.offer.setClickOrigin(Publisher.AppOfferStartOrigin.DIALOG_OFFER_TEXT);
                Bee7VideoUnitActivity.this.onEndScreenClick();
            }
        });
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "Ratings click", new Object[0]);
                Bee7VideoUnitActivity.this.offer.setClickOrigin(Publisher.AppOfferStartOrigin.DIALOG_OFFER_TEXT);
                Bee7VideoUnitActivity.this.onEndScreenClick();
            }
        });
        this.downloadButton.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "Download button click", new Object[0]);
                Bee7VideoUnitActivity.this.offer.setClickOrigin(Publisher.AppOfferStartOrigin.DIALOG_VIDEO_BTN);
                Bee7VideoUnitActivity.this.onEndScreenClick();
            }
        });
        this.offerIcon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.12
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "Offer icon click", new Object[0]);
                Bee7VideoUnitActivity.this.offer.setClickOrigin(Publisher.AppOfferStartOrigin.DIALOG_OFFER_ICON);
                Bee7VideoUnitActivity.this.onEndScreenClick();
            }
        });
        this.videoUnitPopup.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "End layout click", new Object[0]);
                Bee7VideoUnitActivity.this.offer.setClickOrigin(Publisher.AppOfferStartOrigin.DIALOG_VIDEO_IMG_BTN);
                Bee7VideoUnitActivity.this.onEndScreenClick();
            }
        });
        this.videoCloseIcon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.14
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int progress;
                if (Bee7VideoUnitActivity.this.bee7VideoUnitInterface != null) {
                    Bee7VideoUnitInterface bee7VideoUnitInterface = Bee7VideoUnitActivity.this.bee7VideoUnitInterface;
                    String str = Bee7VideoUnitActivity.this.adUnitId;
                    AppOfferWithResult appOfferWithResult = Bee7VideoUnitActivity.this.offer;
                    if (Bee7VideoUnitActivity.this.videoPlayerInterface != null) {
                        progress = Bee7VideoUnitActivity.this.videoPlayerInterface.getProgress();
                    } else {
                        progress = 0;
                    }
                    bee7VideoUnitInterface.onClose(str, appOfferWithResult, progress);
                    Bee7VideoUnitActivity.this.onCloseAlreadyCalled = true;
                }
                Bee7VideoUnitActivity.this.finish();
            }
        });
        this.videoDownload.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.15
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "video download click", new Object[0]);
                Bee7VideoUnitActivity.this.offer.setClickOrigin(Publisher.AppOfferStartOrigin.DIALOG_VIDEO_BTN);
                Bee7VideoUnitActivity.this.clickOnVideoDownload();
            }
        });
        setAppOfferIcon();
    }

    private void setDownloadButtonBg(PublisherConfiguration.VideoAdUnitConfig adUnitConfig) {
        if (adUnitConfig != null && adUnitConfig.getDownloadButtonUiParameters() != null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "setDownloadButtonBg", new Object[0]);
            PublisherConfiguration.VideoAdUnitConfig.DownloadButtonUiParameters downloadButtonUiParameters = adUnitConfig.getDownloadButtonUiParameters();
            int[] colors = {downloadButtonUiParameters.getStartColor(), downloadButtonUiParameters.getEndColor()};
            float radius = TypedValue.applyDimension(1, downloadButtonUiParameters.getCornerRadius(), getResources().getDisplayMetrics());
            GradientDrawable gd = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, colors);
            gd.setStroke((int) TypedValue.applyDimension(1, downloadButtonUiParameters.getStrokeWidth(), getResources().getDisplayMetrics()), downloadButtonUiParameters.getStrokeColor());
            gd.setCornerRadius(radius);
            int[] colors2 = {downloadButtonUiParameters.getStartColor(), downloadButtonUiParameters.getEndColor()};
            GradientDrawable gd2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, colors2);
            gd2.setStroke((int) TypedValue.applyDimension(1, downloadButtonUiParameters.getStrokeWidth(), getResources().getDisplayMetrics()), downloadButtonUiParameters.getStrokeColor());
            gd2.setCornerRadius(radius);
            if (Build.VERSION.SDK_INT >= 16) {
                this.downloadButton.setBackground(gd);
                this.videoDownload.setBackground(gd2);
            } else {
                this.downloadButton.setBackgroundDrawable(gd);
                this.videoDownload.setBackgroundDrawable(gd2);
            }
            ImageView icon = (ImageView) findViewById(getResources().getIdentifier("bee7_video_unit_video_download_icon", "id", getPackageName()));
            ImageView icon2 = (ImageView) findViewById(getResources().getIdentifier("bee7_video_unit_offer_button_icon", "id", getPackageName()));
            icon.setColorFilter(downloadButtonUiParameters.getOverlayColor());
            icon2.setColorFilter(downloadButtonUiParameters.getOverlayColor());
            TextView textView = (TextView) findViewById(getResources().getIdentifier("bee7_video_unit_video_download_text", "id", getPackageName()));
            TextView textView2 = (TextView) findViewById(getResources().getIdentifier("bee7_video_unit_offer_button_text", "id", getPackageName()));
            textView.setTextColor(downloadButtonUiParameters.getOverlayColor());
            textView2.setTextColor(downloadButtonUiParameters.getOverlayColor());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickOnVideoDownload() {
        if (this.bee7VideoUnitInterface != null && this.videoPlayerInterface != null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "bee7VideoUnitInterface clickOnVideoDownload", new Object[0]);
            if (this.dialogSpinnerRedirect != null) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "dialogSpinnerRedirect show()", new Object[0]);
                this.dialogSpinnerRedirect.show();
            }
            if (this.videoPlayerInterface != null) {
                this.videoPlayerInterface.onPause();
            }
            this.bee7VideoUnitInterface.onVideoScreenClick(this.adUnitId, this.offer, new Callable<Void>() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.16
                @Override // java.util.concurrent.Callable
                public Void call() throws Exception {
                    if (Bee7VideoUnitActivity.this.dialogSpinnerRedirect != null && Bee7VideoUnitActivity.this.dialogSpinnerRedirect.isShowing()) {
                        Bee7VideoUnitActivity.this.dialogSpinnerRedirect.dismiss();
                        return null;
                    }
                    return null;
                }
            });
        }
    }

    @TargetApi(11)
    private void setLayoutCallbacks(View view) {
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.17
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                Bee7VideoUnitActivity.this.ignoreFocusChange = false;
            }
        });
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.18
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Bee7VideoUnitActivity.this.pauseVideo(Bee7VideoUnitActivity.this.getWindow().getDecorView().hasWindowFocus());
            }
        });
    }

    private void setAppOfferIcon() {
        if (this.offerIcon == null) {
            throw new IllegalStateException("GameWallUnit icon view or spinner view must not be null!");
        }
        DisplayMetrics metrics = getResources().getDisplayMetrics();
        int densityDpi = (int) (metrics.density * 160.0f);
        Handler mainHandler = new Handler(getMainLooper());
        Bee7ThreadBridge.threadStart(new Thread(new AnonymousClass19(densityDpi, mainHandler)));
    }

    /* JADX INFO: renamed from: com.bee7.sdk.adunit.Bee7VideoUnitActivity$19, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass19 implements Runnable {
        final /* synthetic */ int val$densityDpi;
        final /* synthetic */ Handler val$mainHandler;

        AnonymousClass19(int i, Handler handler) {
            this.val$densityDpi = i;
            this.val$mainHandler = handler;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            final AppOffer.IconUrlSize iconUrlSize = AppOffer.IconUrlSize.LARGE;
            URL iconUrl = Bee7VideoUnitActivity.this.offer.getAppOffer().getIconUrl(iconUrlSize);
            if (iconUrl == null) {
                Bee7VideoUnitActivity.this.runOnUiThread(new Runnable() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.19.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Bee7VideoUnitActivity.this.offer.getAppOffer().getDefaultIconBitmap(Bee7VideoUnitActivity.this, iconUrlSize, new AppOfferDefaultIconListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.19.1.1
                            @Override // com.bee7.sdk.publisher.appoffer.AppOfferDefaultIconListener
                            public void onDefaultIcon(Bitmap bitmap) {
                                Bee7VideoUnitActivity.this.offerIcon.setImageBitmap(bitmap);
                            }
                        });
                    }
                });
                return;
            }
            File cacheDir = new File(Bee7VideoUnitActivity.this.getCacheDir(), Bee7VideoUnitActivity.CACHE_LOCAL_DIR);
            if (!Bee7FilesBridge.fileExists(cacheDir)) {
                Bee7FilesBridge.fileMkdirs(cacheDir);
            }
            File thumbFile = new File(cacheDir, IconDrawableHelper.md5(iconUrl.toString()));
            byte[] data = IconDrawableHelper.readFromDisk(thumbFile);
            if (data != null) {
                try {
                    final Bitmap bm = IconDrawableHelper.makeBitmap(data, this.val$densityDpi, Bee7VideoUnitActivity.this);
                    if (bm != null) {
                        this.val$mainHandler.post(new Runnable() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.19.2
                            @Override // java.lang.Runnable
                            public void run() {
                                Bee7VideoUnitActivity.this.offerIcon.setImageBitmap(bm);
                            }
                        });
                        return;
                    }
                    IconDrawableHelper.deleteFromDisk(cacheDir, iconUrl);
                } catch (OutOfMemoryError e) {
                    com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, e, "Failed to get bitmap ", iconUrl);
                } catch (Throwable e2) {
                    com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, e2, "Failed to get bitmap ", iconUrl);
                    IconDrawableHelper.deleteFromDisk(cacheDir, iconUrl);
                }
            }
            com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "Downloading icon started: ", iconUrl);
            byte[] data2 = IconDrawableHelper.download(iconUrl);
            if (data2 == null) {
                com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "Can't get icon ", iconUrl);
            } else {
                IconDrawableHelper.storeToDisk(cacheDir, data2, iconUrl);
                final Bitmap bm2 = IconDrawableHelper.makeBitmap(data2, this.val$densityDpi, Bee7VideoUnitActivity.this);
                if (bm2 != null) {
                    this.val$mainHandler.post(new Runnable() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.19.3
                        @Override // java.lang.Runnable
                        public void run() {
                            Bee7VideoUnitActivity.this.offerIcon.setImageBitmap(bm2);
                        }
                    });
                    return;
                }
            }
            this.val$mainHandler.post(new Runnable() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.19.4
                @Override // java.lang.Runnable
                public void run() {
                    Bee7VideoUnitActivity.this.offer.getAppOffer().getDefaultIconBitmap(Bee7VideoUnitActivity.this, iconUrlSize, new AppOfferDefaultIconListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.19.4.1
                        @Override // com.bee7.sdk.publisher.appoffer.AppOfferDefaultIconListener
                        public void onDefaultIcon(Bitmap bitmap) {
                            Bee7VideoUnitActivity.this.offerIcon.setImageBitmap(bitmap);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEndScreenClick() {
        if (this.bee7VideoUnitInterface != null) {
            if (this.dialogSpinnerRedirect != null) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "dialogSpinnerRedirect show()", new Object[0]);
                this.dialogSpinnerRedirect.show();
            }
            this.bee7VideoUnitInterface.onEndScreenClick(this.adUnitId, this.offer, new Callable<Void>() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.20
                @Override // java.util.concurrent.Callable
                public Void call() throws Exception {
                    com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "bee7VideoUnitInterface onEndScreenClick callable", new Object[0]);
                    if (Bee7VideoUnitActivity.this.dialogSpinnerRedirect != null) {
                        Bee7VideoUnitActivity.this.dialogSpinnerRedirect.dismiss();
                        com.bee7.sdk.common.util.Logger.debug(Bee7VideoUnitActivity.this.TAG, "dialogSpinnerRedirect hide()", new Object[0]);
                        return null;
                    }
                    return null;
                }
            });
            this.onClickWasTriggered = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(11)
    public void showVideoLayout(boolean replay) {
        this.videoHideAllreadyCalled = false;
        if (replay) {
            this.videoDownload.setVisibility(0);
            this.videoCloseIcon.setVisibility(0);
        } else {
            this.videoDownload.setVisibility(8);
            this.videoCloseIcon.setVisibility(8);
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "showVideoLayout()", new Object[0]);
        if (this.videoLayout != null && this.videoLayout.getAlpha() <= 0.0f) {
            Animation videoViewShowAnim = createAlphaShow(this.videoLayout);
            videoViewShowAnim.setDuration(350L);
            videoViewShowAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.21
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    if (Bee7VideoUnitActivity.this.videoLayout != null) {
                        Bee7VideoUnitActivity.this.videoLayout.setAlpha(0.0f);
                        Bee7VideoUnitActivity.this.videoLayout.setVisibility(0);
                    }
                    Bee7VideoUnitActivity.this.videoShown = true;
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            this.videoLayout.startAnimation(videoViewShowAnim);
        }
        if (this.endLayout != null && this.endLayout.getAlpha() > 0.0f && this.endLayout.getVisibility() == 0) {
            Animation endLayoutHideAnim = createAlphaHide(this.endLayout);
            endLayoutHideAnim.setDuration(350L);
            endLayoutHideAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.22
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    Bee7VideoUnitActivity.this.endScreenShown = false;
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (Bee7VideoUnitActivity.this.endLayout != null) {
                        Bee7VideoUnitActivity.this.endLayout.setVisibility(8);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            this.endLayout.startAnimation(endLayoutHideAnim);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(11)
    public void showVideoFrame(boolean show) {
        if (show) {
            if (this.videoFrame != null && this.videoFrame.getAlpha() <= 0.0f) {
                Animation videoFrameShowAnim = createAlphaShow(this.videoFrame);
                videoFrameShowAnim.setDuration(200L);
                videoFrameShowAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.23
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        if (Bee7VideoUnitActivity.this.videoFrame != null) {
                            Bee7VideoUnitActivity.this.videoFrame.setAlpha(0.0f);
                            Bee7VideoUnitActivity.this.videoFrame.setVisibility(0);
                        }
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }
                });
                this.videoFrame.startAnimation(videoFrameShowAnim);
                return;
            }
            return;
        }
        if (this.videoFrame != null && this.videoFrame.getAlpha() > 0.0f) {
            Animation videoFrameHideAnim = createAlphaHide(this.videoFrame);
            videoFrameHideAnim.setDuration(200L);
            videoFrameHideAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.24
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (Bee7VideoUnitActivity.this.videoFrame != null) {
                        Bee7VideoUnitActivity.this.videoFrame.setVisibility(8);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }
            });
            this.videoFrame.startAnimation(videoFrameHideAnim);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(11)
    public void hideVideoShowEnd(boolean enableDelay) {
        if (!this.videoHideAllreadyCalled) {
            this.videoHideAllreadyCalled = true;
            this.timeoutDetector = false;
            this.bufferHandler.removeCallbacksAndMessages(null);
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "hideVideoShowEnd(), enableDelay " + enableDelay, new Object[0]);
            long delay = 850;
            if (!enableDelay) {
                delay = 0;
            }
            Handler handler = new Handler();
            handler.postDelayed(new Runnable() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.25
                @Override // java.lang.Runnable
                public void run() {
                    Bee7VideoUnitActivity.this.endLayout.setVisibility(4);
                    Animation endLayoutShowAnim = Bee7VideoUnitActivity.this.createAlphaShow(Bee7VideoUnitActivity.this.endLayout);
                    endLayoutShowAnim.setDuration(550L);
                    endLayoutShowAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.25.1
                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationStart(Animation animation) {
                            if (Bee7VideoUnitActivity.this.endLayout != null) {
                                Bee7VideoUnitActivity.this.endLayout.setVisibility(0);
                                Bee7VideoUnitActivity.this.endLayout.setAlpha(0.0f);
                            }
                            Bee7VideoUnitActivity.this.endScreenShown = true;
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                            Bee7VideoUnitActivity.this.showVideoFrame(false);
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation) {
                        }
                    });
                    Bee7VideoUnitActivity.this.endLayout.startAnimation(endLayoutShowAnim);
                    Animation videoViewHideAnim = Bee7VideoUnitActivity.this.createAlphaHide(Bee7VideoUnitActivity.this.videoLayout);
                    videoViewHideAnim.setDuration(550L);
                    videoViewHideAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.25.2
                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationStart(Animation animation) {
                            Bee7VideoUnitActivity.this.videoShown = false;
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                            if (Bee7VideoUnitActivity.this.videoLayout != null) {
                                Bee7VideoUnitActivity.this.videoLayout.setVisibility(8);
                                Bee7VideoUnitActivity.this.videoProgressBar.setLayoutParams(new LinearLayout.LayoutParams(0, -1));
                            }
                            System.gc();
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation) {
                        }
                    });
                    Bee7VideoUnitActivity.this.videoLayout.startAnimation(videoViewHideAnim);
                }
            }, delay);
        }
    }

    public Animation createAlphaHide(View view) {
        return new AlphaTransformAnimation(view, 1.0f, 0.0f);
    }

    public Animation createAlphaShow(View view) {
        return new AlphaTransformAnimation(view, 0.0f, 1.0f);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @TargetApi(11)
    public static class AlphaTransformAnimation extends Animation {
        private float fromAlpha;
        private float toAlpha;
        private View view;

        public AlphaTransformAnimation(View view, float fromAlpha, float toAlpha) {
            this.view = view;
            this.fromAlpha = fromAlpha;
            this.toAlpha = toAlpha;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
            if (interpolatedTime > 1.0f) {
                interpolatedTime = 0.0f;
            }
            float alpha = this.fromAlpha + ((this.toAlpha - this.fromAlpha) * interpolatedTime);
            this.view.setAlpha(alpha);
        }
    }

    @TargetApi(11)
    private void setupMainWindowDisplayMode() {
        View decorView = setSystemUiVisibilityMode();
        decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bee7.sdk.adunit.Bee7VideoUnitActivity.26
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int visibility) {
                Bee7VideoUnitActivity.this.setSystemUiVisibilityMode();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View setSystemUiVisibilityMode() {
        View decorView = getWindow().getDecorView();
        if (Build.VERSION.SDK_INT >= 19) {
            decorView.setSystemUiVisibility(5894);
        } else if (Build.VERSION.SDK_INT >= 14) {
            decorView.setSystemUiVisibility(1);
        }
        return decorView;
    }

    private boolean shouldHideFooter() {
        try {
            String tmp = Utils.getLanguageCode() + "_" + Utils.getCountryCode();
            return "zh_CN".equalsIgnoreCase(tmp);
        } catch (Exception e) {
            return false;
        }
    }
}
