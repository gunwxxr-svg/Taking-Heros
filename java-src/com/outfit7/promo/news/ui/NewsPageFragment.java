package com.outfit7.promo.news.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.support.constraint.ConstraintLayout;
import android.support.constraint.ConstraintSet;
import android.support.graphics.drawable.VectorDrawableCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.view.ContextThemeWrapper;
import android.support.v7.widget.AppCompatButton;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.outfit7.funnetworks.util.UnscaledBitmapLoader;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.promo.news.NewsButtonType;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsCreativeHandler;
import com.outfit7.promo.news.NewsInteraction;
import com.outfit7.promo.news.OnNewsController;
import com.outfit7.promo.news.OnNewsPageController;
import com.outfit7.promo.news.OnNewsVideoController;
import com.outfit7.promo.news.R;
import com.outfit7.promo.news.creative.image.PromoCreativeImageHandler;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class NewsPageFragment implements SensorEventListener, OnNewsVideoController {
    private static final float NS2S = 1.0E-9f;
    private boolean autoAdjustView;
    private AppCompatButton buttonPlay;
    private OnNewsController callback;
    private NewsCreativeHandler creativeHandler;
    private GestureDetector gestureDetector;
    private ImageView imageViewBackground;
    private float imageViewBackgroundOffset;
    private float imageViewBackgroundOffsetMax;
    private float imageViewBackgroundX;
    private ImageView imageViewOverlay;
    private boolean isVisible;
    private Activity newsActivity;
    private NewsContext newsContext;
    private NewsInteraction newsInteraction;
    private NewsVideoView newsVideoView;
    private OnNewsPageController pageCallback;
    private boolean panoramicValidated;
    private boolean panoramicView;
    private boolean preferGyro;
    private ProgressBar progressBar;
    private ViewGroup rootView;
    private SensorManager sensorManager;
    private float sensorTimestamp;
    private boolean viewAdjusted;
    private float buttonPlayScale = 1.0f;
    private int adjustedWidth = 0;

    public static float safedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13(NewsVideoView p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
        float playerCompleteRate = p0.getPlayerCompleteRate();
        startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
        return playerCompleteRate;
    }

    public static View safedk_NewsVideoView_getVideoSurfaceView_3732d9499a1d667ddf6b9fa84867e978(NewsVideoView p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->getVideoSurfaceView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new TextureView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->getVideoSurfaceView()Landroid/view/View;");
        View videoSurfaceView = p0.getVideoSurfaceView();
        startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->getVideoSurfaceView()Landroid/view/View;");
        return videoSurfaceView;
    }

    public static View safedk_NewsVideoView_getVideoSurfaceView_6105e1c3bb20c88ed8a0f70adaf832d7(NewsVideoView p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->getVideoSurfaceView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->getVideoSurfaceView()Landroid/view/View;");
        View videoSurfaceView = p0.getVideoSurfaceView();
        startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->getVideoSurfaceView()Landroid/view/View;");
        return videoSurfaceView;
    }

    public static void safedk_NewsVideoView_releasePlayer_899050ff350364fd2c8da6364e15f3e5(NewsVideoView p0) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->releasePlayer()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->releasePlayer()V");
            p0.releasePlayer();
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->releasePlayer()V");
        }
    }

    public static void safedk_NewsVideoView_setOnTouchListener_80e6e22bd1e6933b9e967a61e2e446c2(NewsVideoView p0, View.OnTouchListener p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V");
            p0.setOnTouchListener(p1);
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V");
        }
    }

    public static void safedk_NewsVideoView_setPlayWhenReady_12857ffef09010d23dd3015e3360cf6f(NewsVideoView p0, boolean p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->setPlayWhenReady(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->setPlayWhenReady(Z)V");
            p0.setPlayWhenReady(p1);
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->setPlayWhenReady(Z)V");
        }
    }

    public static void safedk_NewsVideoView_setVisibility_d3c176e1f34b33f6aab0538b843f711c(NewsVideoView p0, int p1) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->setVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->setVisibility(I)V");
            p0.setVisibility(p1);
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->setVisibility(I)V");
        }
    }

    public static void safedk_NewsVideoView_start_a3fa4440ad45e5aee7bee6d006b4166f(NewsVideoView p0, String p1, OnNewsVideoController p2) {
        Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->start(Ljava/lang/String;Lcom/outfit7/promo/news/OnNewsVideoController;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->start(Ljava/lang/String;Lcom/outfit7/promo/news/OnNewsVideoController;)V");
            p0.start(p1, p2);
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->start(Ljava/lang/String;Lcom/outfit7/promo/news/OnNewsVideoController;)V");
        }
    }

    public NewsPageFragment(Activity activity, NewsInteraction interaction, NewsContext context, NewsCreativeHandler handler, OnNewsController cback) {
        this.newsActivity = activity;
        this.newsInteraction = interaction;
        this.newsContext = context;
        this.creativeHandler = handler;
        this.callback = cback;
        this.panoramicView = handler.getNewsCreativeData().isPanoramicView();
    }

    public View createView(LayoutInflater inflater, ViewGroup container) {
        this.rootView = (ViewGroup) inflater.inflate(R.layout.news_page, container, false);
        this.rootView.setBackgroundColor(0);
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null) {
            container.addView(viewGroup);
        }
        if (this.newsInteraction == null || this.newsContext == null || this.creativeHandler == null) {
            return this.rootView;
        }
        this.gestureDetector = new GestureDetector(this.newsActivity, new SingleTapConfirm());
        this.rootView.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.promo.news.ui.NewsPageFragment.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                NewsPageFragment.this.gestureDetector.onTouchEvent(event);
                return true;
            }
        });
        this.buttonPlay = (AppCompatButton) this.rootView.findViewById(R.id.button_play);
        initializeProgressBar();
        initializeCreatives();
        initializePlayer();
        return this.rootView;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initializePlayer() {
        this.newsVideoView = (NewsVideoView) this.rootView.findViewById(R.id.player_view);
        if (this.creativeHandler.getNewsCreativeData().getVideoUrl() != null && this.creativeHandler.getVideoHandler().isReady()) {
            safedk_NewsVideoView_setVisibility_d3c176e1f34b33f6aab0538b843f711c(this.newsVideoView, 0);
            this.imageViewBackground.setVisibility(4);
            safedk_NewsVideoView_start_a3fa4440ad45e5aee7bee6d006b4166f(this.newsVideoView, this.creativeHandler.getVideoUriString(), this);
            safedk_NewsVideoView_setOnTouchListener_80e6e22bd1e6933b9e967a61e2e446c2(this.newsVideoView, new View.OnTouchListener() { // from class: com.outfit7.promo.news.ui.NewsPageFragment.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    NewsPageFragment.this.gestureDetector.onTouchEvent(event);
                    return true;
                }
            });
        }
    }

    public void releasePlayer(boolean isCloseAction) {
        if (this.newsVideoView != null) {
            if (isCloseAction && this.creativeHandler.getVideoHandler() != null && this.creativeHandler.getVideoHandler().isReady()) {
                this.newsInteraction.videoClosed(this.newsContext, (int) safedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13(this.newsVideoView), this.creativeHandler);
            }
            safedk_NewsVideoView_releasePlayer_899050ff350364fd2c8da6364e15f3e5(this.newsVideoView);
        }
    }

    public void pausePlayer(boolean autoPlay) {
        if (this.newsVideoView != null) {
            safedk_NewsVideoView_setPlayWhenReady_12857ffef09010d23dd3015e3360cf6f(this.newsVideoView, autoPlay);
        }
    }

    private void initializeProgressBar() {
        this.progressBar = (ProgressBar) this.rootView.findViewById(R.id.progress_bar);
        this.progressBar.getIndeterminateDrawable().setColorFilter(ContextCompat.getColor(this.newsActivity, R.color.white), PorterDuff.Mode.SRC_ATOP);
        this.progressBar.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializePlayButton() {
        int styleId;
        int colorResource = R.color.white;
        switch (this.creativeHandler.getNewsCreativeData().getButtonType()) {
            case SKY:
                styleId = R.style.SkyButton;
                colorResource = R.color.button_text_style_sky;
                break;
            case BLUE:
                styleId = R.style.BlueButton;
                break;
            case BLUE_WHITE:
                styleId = R.style.BlueWhiteButton;
                break;
            case BLUE_GRADIENT:
                styleId = R.style.BlueGradientButton;
                break;
            case BLUE_RED:
                styleId = R.style.BlueRedButton;
                break;
            case DEEP_BLUE:
                styleId = R.style.DeepBlueButton;
                break;
            case DARK_BLUE:
                styleId = R.style.DarkBlueButton;
                break;
            case NAVY_BLUE:
                styleId = R.style.NavyBlueButton;
                break;
            case PINK:
                styleId = R.style.PinkButton;
                break;
            case PINK_WHITE:
                styleId = R.style.PinkWhiteButton;
                break;
            case LILA:
                styleId = R.style.LilaButton;
                break;
            case VIOLET:
                styleId = R.style.VioletButton;
                break;
            case VIOLET_WHITE:
                styleId = R.style.VioletWhiteButton;
                break;
            case RED:
                styleId = R.style.RedButton;
                break;
            case LIGHT_RED:
                styleId = R.style.LightRedButton;
                break;
            case BORDEAUX:
                styleId = R.style.BordeauxButton;
                break;
            case WINE:
                styleId = R.style.WineButton;
                break;
            case YELLOW:
                styleId = R.style.YellowButton;
                colorResource = R.color.button_text_style_yellow;
                break;
            case GOLD:
                styleId = R.style.GoldButton;
                colorResource = R.color.button_text_style_gold;
                break;
            case WHITE:
                styleId = R.style.WhiteButton;
                colorResource = R.color.button_text_style_white;
                break;
            case WHITE_RED:
                styleId = R.style.WhiteRedButton;
                colorResource = R.color.button_text_style_white_red;
                break;
            case WHITE_BLACK:
                styleId = R.style.WhiteBlackButton;
                colorResource = R.color.button_text_style_white_black;
                break;
            case GREY:
                styleId = R.style.GreyButton;
                colorResource = R.color.button_text_style_grey;
                break;
            case ORANGE:
                styleId = R.style.OrangeButton;
                break;
            case GREEN:
                styleId = R.style.GreenButton;
                break;
            case TOM_GREEN:
                styleId = R.style.TomGreenButton;
                break;
            case BLACK:
                styleId = R.style.BlackButton;
                break;
            case NO_BUTTON:
                styleId = -1;
                colorResource = R.color.button_text_style_nobutton;
                break;
            default:
                styleId = R.style.LilaButton;
                break;
        }
        String btnText = this.creativeHandler.getNewsCreativeData().getButtonText();
        ContextThemeWrapper wrapper = new ContextThemeWrapper(this.newsActivity, styleId);
        if (styleId == -1 || btnText == null || btnText.isEmpty()) {
            this.buttonPlay.setBackground(null);
        } else {
            this.buttonPlay.setText(btnText);
            if (this.newsActivity != null) {
                Typeface boldTypeface = Util.loadCustomFont(this.newsActivity.getString(R.string.button_play_bold_typeface), this.newsActivity.getAssets());
                if (boldTypeface != null) {
                    this.buttonPlay.setTypeface(boldTypeface);
                }
                this.buttonPlay.setTextColor(ContextCompat.getColor(this.newsActivity, colorResource));
                Drawable drawable = VectorDrawableCompat.create(this.newsActivity.getResources(), R.drawable.button_default, wrapper.getTheme());
                this.buttonPlay.setBackground(drawable);
            }
        }
        if (this.creativeHandler.getNewsCreativeData().getButtonType() != NewsButtonType.NO_BUTTON) {
            this.buttonPlay.setVisibility(0);
        }
        if (this.buttonPlayScale != 1.0f) {
            this.buttonPlay.setScaleX(this.buttonPlayScale);
            this.buttonPlay.setScaleY(this.buttonPlayScale);
            ConstraintLayout.LayoutParams lp = (ConstraintLayout.LayoutParams) this.buttonPlay.getLayoutParams();
            lp.bottomMargin = (int) (lp.bottomMargin * this.buttonPlayScale);
            this.buttonPlay.setLayoutParams(lp);
        }
        AnimationUtil.pulseXYInfiniteAnimationWithFactor(this.buttonPlay, 400, 1.15f);
    }

    private void initializeCreatives() {
        this.imageViewBackground = (ImageView) this.rootView.findViewById(R.id.image_creative);
        this.imageViewOverlay = (ImageView) this.rootView.findViewById(R.id.image_title);
        PromoCreativeImageHandler backgroundHandler = this.creativeHandler.getBackgroundImageHandler();
        if (backgroundHandler == null) {
            setDefaultCreative(this.imageViewBackground, false);
        } else {
            checkIfCreativeIsDone(this.imageViewBackground, backgroundHandler, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIfCreativeIsDone(final ImageView imageView, final PromoCreativeImageHandler h, final boolean overlayImage) {
        final Handler handler = new Handler();
        if (!h.isDone()) {
            handler.postDelayed(new Runnable() { // from class: com.outfit7.promo.news.ui.NewsPageFragment.3
                @Override // java.lang.Runnable
                public void run() {
                    if (h.isDone()) {
                        NewsPageFragment.this.checkIfCreativeIsReady(imageView, h, overlayImage);
                    } else {
                        handler.postDelayed(this, 500L);
                    }
                }
            }, 500L);
        } else {
            checkIfCreativeIsReady(imageView, h, overlayImage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIfCreativeIsReady(ImageView imageView, PromoCreativeImageHandler h, boolean overlayImage) {
        if (!h.isReady()) {
            setDefaultCreative(imageView, overlayImage);
        } else {
            setCreative(imageView, h, overlayImage);
        }
    }

    private void setCreative(final ImageView imageView, final PromoCreativeImageHandler handler, final boolean overlayImage) {
        if (overlayImage) {
            ConstraintSet set = new ConstraintSet();
            set.constrainHeight(imageView.getId(), -2);
            set.constrainWidth(imageView.getId(), 0);
            switch (this.creativeHandler.getNewsCreativeData().getOverlayImagePosition()) {
                case TOP:
                    set.connect(imageView.getId(), 1, 0, 1);
                    set.connect(imageView.getId(), 2, 0, 2);
                    set.connect(imageView.getId(), 3, 0, 3);
                    break;
                case CENTER:
                    set.connect(imageView.getId(), 1, 0, 1);
                    set.connect(imageView.getId(), 2, 0, 2);
                    set.connect(imageView.getId(), 3, 0, 3);
                    set.connect(imageView.getId(), 4, 0, 4);
                    break;
                case BOTTOM:
                    set.connect(imageView.getId(), 1, 0, 1);
                    set.connect(imageView.getId(), 2, 0, 2);
                    set.connect(imageView.getId(), 4, 0, 4);
                    break;
                default:
                    set.connect(imageView.getId(), 1, 0, 1);
                    set.connect(imageView.getId(), 2, 0, 2);
                    set.connect(imageView.getId(), 3, 0, 3);
                    break;
            }
            set.applyTo((ConstraintLayout) this.rootView);
        }
        final Bitmap[] bitmap = new Bitmap[1];
        Thread thread = new Thread(new Runnable() { // from class: com.outfit7.promo.news.ui.NewsPageFragment.4
            @Override // java.lang.Runnable
            public void run() {
                bitmap[0] = UnscaledBitmapLoader.decodeByteArray(handler.getImageData());
                if (NewsPageFragment.this.newsActivity != null) {
                    NewsPageFragment.this.newsActivity.runOnUiThread(new Runnable() { // from class: com.outfit7.promo.news.ui.NewsPageFragment.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bitmap[0] == null) {
                                NewsPageFragment.this.setDefaultCreative(imageView, overlayImage);
                                return;
                            }
                            if (overlayImage || !NewsPageFragment.this.panoramicView) {
                                NewsPageFragment.this.setImageBitmap(imageView, bitmap[0]);
                            } else {
                                NewsPageFragment.this.adjustAndSetImageBitmap(imageView, bitmap[0]);
                            }
                            if (!overlayImage) {
                                NewsPageFragment.this.adjustCustomLayout(imageView, bitmap[0]);
                                PromoCreativeImageHandler overlayHandler = NewsPageFragment.this.creativeHandler.getOverlayImageHandler();
                                if (overlayHandler != null) {
                                    NewsPageFragment.this.checkIfCreativeIsDone(NewsPageFragment.this.imageViewOverlay, overlayHandler, true);
                                }
                                if (!NewsPageFragment.this.panoramicView) {
                                    NewsPageFragment.this.initializePlayButton();
                                }
                            }
                            if (!overlayImage) {
                                NewsPageFragment.this.checkAndPostCustomWidth();
                            }
                            if (!overlayImage) {
                                NewsPageFragment.this.validatePanoramic();
                            }
                        }
                    });
                }
            }
        });
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultCreative(ImageView imageView, boolean overlayImage) {
        if (!overlayImage) {
            if (this.newsActivity != null) {
                boolean landscapeMark = this.newsActivity.getResources().getBoolean(R.bool.promoNewsLandscapeMark);
                int id = isZhCnLocale() ? R.drawable.default_promo_creative_cn : R.drawable.default_promo_creative;
                if (landscapeMark && !this.autoAdjustView) {
                    id = isZhCnLocale() ? R.drawable.default_promo_creative_l_cn : R.drawable.default_promo_creative_l;
                }
                Drawable defaultCreative = ContextCompat.getDrawable(this.newsActivity, id);
                adjustCustomLayout(imageView, ((BitmapDrawable) defaultCreative).getBitmap());
                setImageBitmap(imageView, ((BitmapDrawable) defaultCreative).getBitmap());
            }
            this.buttonPlay.setVisibility(8);
            this.imageViewOverlay.setImageBitmap(null);
            checkAndPostCustomWidth();
        }
        if (canAddEvent(this.creativeHandler.getNewsCreativeData().getId(), overlayImage)) {
            this.newsInteraction.textureLoadFailed(this.newsContext, this.creativeHandler, overlayImage);
        }
    }

    private boolean canAddEvent(String id, boolean overlayImage) {
        if (NewsPagerController.creativeErrors.get(id) == null) {
            NewsPagerController.creativeErrors.put(id, Boolean.valueOf(overlayImage));
            return true;
        }
        boolean isOverlay = NewsPagerController.creativeErrors.get(id).booleanValue();
        return isOverlay != overlayImage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageBitmap(ImageView imageView, Bitmap bitmap) {
        imageView.setImageBitmap(bitmap);
        if (this.creativeHandler.getVideoHandler() != null && this.creativeHandler.getVideoHandler().isReady()) {
            imageView.setVisibility(4);
        }
        this.progressBar.setVisibility(8);
    }

    public void setUserVisibleHint(boolean isVisibleToUser) {
        if (isVisibleToUser) {
            this.isVisible = isVisibleToUser;
            validatePanoramic();
            this.newsInteraction.shown(this.newsContext, this.creativeHandler);
            safedk_NewsVideoView_setPlayWhenReady_12857ffef09010d23dd3015e3360cf6f(this.newsVideoView, true);
            return;
        }
        safedk_NewsVideoView_setPlayWhenReady_12857ffef09010d23dd3015e3360cf6f(this.newsVideoView, false);
    }

    public boolean isViewFromObject(View view) {
        return view == this.rootView;
    }

    @Override // com.outfit7.promo.news.OnNewsVideoController
    public void onVideoStarted() {
        this.newsInteraction.videoStarted(this.newsContext, this.creativeHandler);
    }

    @Override // com.outfit7.promo.news.OnNewsVideoController
    public void onVideoCompleted(float percent) {
        this.newsInteraction.videoCompleted(this.newsContext, (int) percent, this.creativeHandler);
        if (safedk_NewsVideoView_getVideoSurfaceView_6105e1c3bb20c88ed8a0f70adaf832d7(this.newsVideoView) instanceof TextureView) {
            this.imageViewBackground.setImageBitmap(((TextureView) safedk_NewsVideoView_getVideoSurfaceView_3732d9499a1d667ddf6b9fa84867e978(this.newsVideoView)).getBitmap());
            this.imageViewBackground.setVisibility(0);
            safedk_NewsVideoView_setVisibility_d3c176e1f34b33f6aab0538b843f711c(this.newsVideoView, 4);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class SingleTapConfirm extends GestureDetector.SimpleOnGestureListener {
        public static float safedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13(NewsVideoView p0) {
            Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
            if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                return 0.0f;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
            float playerCompleteRate = p0.getPlayerCompleteRate();
            startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->getPlayerCompleteRate()F");
            return playerCompleteRate;
        }

        public static void safedk_NewsVideoView_setPlayWhenReady_12857ffef09010d23dd3015e3360cf6f(NewsVideoView p0, boolean p1) {
            Logger.d("ExoPlayer|SafeDK: Call> Lcom/outfit7/promo/news/ui/NewsVideoView;->setPlayWhenReady(Z)V");
            if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/outfit7/promo/news/ui/NewsVideoView;->setPlayWhenReady(Z)V");
                p0.setPlayWhenReady(p1);
                startTimeStats.stopMeasure("Lcom/outfit7/promo/news/ui/NewsVideoView;->setPlayWhenReady(Z)V");
            }
        }

        private SingleTapConfirm() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent event) {
            if (NewsPageFragment.this.callback != null) {
                NewsPageFragment.this.callback.onNewsCreativeClicked(NewsPageFragment.this.newsInteraction, NewsPageFragment.this.newsContext, NewsPageFragment.this.creativeHandler);
                if (NewsPageFragment.this.newsVideoView != null) {
                    safedk_NewsVideoView_setPlayWhenReady_12857ffef09010d23dd3015e3360cf6f(NewsPageFragment.this.newsVideoView, false);
                    NewsPageFragment.this.newsInteraction.videoClicked(NewsPageFragment.this.newsContext, (int) safedk_NewsVideoView_getPlayerCompleteRate_70ac704b34cc0893c63b54c263c15a13(NewsPageFragment.this.newsVideoView), NewsPageFragment.this.creativeHandler);
                    return true;
                }
                return true;
            }
            return true;
        }
    }

    protected void adjustCustomLayout(ImageView imageView, Bitmap drawable) {
        if (this.autoAdjustView && drawable.getWidth() < drawable.getHeight()) {
            ViewGroup.LayoutParams lp = new ConstraintLayout.LayoutParams(imageView.getLayoutParams());
            lp.width = -2;
            imageView.setLayoutParams(lp);
            float scaleF = Float.parseFloat(this.newsActivity.getString(R.string.promoNewsLandscapeScaleFactor));
            this.buttonPlayScale = scaleF;
            this.viewAdjusted = true;
        }
    }

    protected void checkAndPostCustomWidth() {
        if (this.viewAdjusted) {
            new Handler().post(new Runnable() { // from class: com.outfit7.promo.news.ui.NewsPageFragment.5
                @Override // java.lang.Runnable
                public void run() {
                    NewsPageFragment.this.adjustedWidth = NewsPageFragment.this.imageViewBackground.getWidth();
                    if (NewsPageFragment.this.pageCallback != null) {
                        NewsPageFragment.this.pageCallback.onCreativeSet(this);
                    }
                }
            });
        }
    }

    public int getAdjustedWidth() {
        return this.adjustedWidth;
    }

    public void setPageCallback(OnNewsPageController pageCallback) {
        this.pageCallback = pageCallback;
    }

    public void setAutoAdjustView(boolean autoAdjustView) {
        this.autoAdjustView = autoAdjustView;
    }

    protected boolean isZhCnLocale() {
        return Locale.getDefault().getCountry().equalsIgnoreCase("CN") && Locale.getDefault().getLanguage().equalsIgnoreCase("zh");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void validatePanoramic() {
        if (this.panoramicView && this.isVisible) {
            if (this.imageViewBackground.getTag() != "panoramic") {
                invalidatePanoramic();
                return;
            }
            invalidatePanoramic();
            if (this.sensorManager == null) {
                this.sensorManager = (SensorManager) this.newsActivity.getSystemService("sensor");
                if (this.sensorManager != null) {
                    this.preferGyro = this.newsActivity.getPackageManager().hasSystemFeature("android.hardware.sensor.gyroscope");
                    if (!this.preferGyro && !this.newsActivity.getPackageManager().hasSystemFeature("android.hardware.sensor.accelerometer")) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (this.preferGyro) {
                this.sensorManager.registerListener(this, this.sensorManager.getDefaultSensor(4), 0);
            } else {
                this.sensorManager.registerListener(this, this.sensorManager.getDefaultSensor(1), 1);
            }
            this.imageViewBackgroundX = this.imageViewBackground.getX();
            this.imageViewBackgroundOffset = 0.0f;
            this.sensorTimestamp = 0.0f;
            if (this.pageCallback != null) {
                this.pageCallback.onPanoramicCreativeSet(this);
            }
            this.panoramicValidated = true;
        }
    }

    public void invalidatePanoramic() {
        if (this.panoramicValidated) {
            this.panoramicValidated = false;
            if (this.sensorManager != null) {
                this.sensorManager.unregisterListener(this);
            }
            this.imageViewBackground.setX(this.imageViewBackgroundX);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustAndSetImageBitmap(ImageView imageView, Bitmap bm) {
        imageView.setTag("panoramic");
        this.rootView.setClipChildren(false);
        int newHeight = imageView.getHeight();
        int width = imageView.getWidth();
        int imageWidth = bm.getWidth();
        int imageHeight = bm.getHeight();
        float scaleFactor = imageWidth / imageHeight;
        int newWidth = (int) (newHeight * scaleFactor);
        ViewGroup.LayoutParams lp = new ConstraintLayout.LayoutParams(imageView.getLayoutParams());
        lp.width = newWidth;
        lp.height = newHeight;
        imageView.setLayoutParams(lp);
        this.imageViewBackgroundOffsetMax = Math.abs(newWidth - width) / 2.0f;
        try {
            Bitmap newBitmap = Bitmap.createScaledBitmap(bm, newWidth, newHeight, true);
            setImageBitmap(imageView, newBitmap);
        } catch (Exception e) {
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        if (this.panoramicValidated) {
            if (this.preferGyro && event.sensor.getType() == 4) {
                rotateImage(event.values[1], event.timestamp, 0.005f);
            } else if (event.sensor.getType() == 1) {
                rotateImage(event.values[0], event.timestamp, 0.25f);
            }
        }
    }

    private void rotateImage(float sensorValue, long timestamp, float threshold) {
        if (this.sensorTimestamp != 0.0f && Math.abs(sensorValue) > threshold) {
            float dT = (timestamp - this.sensorTimestamp) * NS2S;
            float axisX = (float) (((((double) (sensorValue * dT)) * 7.5d) * 180.0d) / 3.141592653589793d);
            if (this.imageViewBackgroundOffset + axisX > this.imageViewBackgroundOffsetMax) {
                this.imageViewBackgroundOffset = this.imageViewBackgroundOffsetMax;
            } else if (this.imageViewBackgroundOffset + axisX < (-this.imageViewBackgroundOffsetMax)) {
                this.imageViewBackgroundOffset = -this.imageViewBackgroundOffsetMax;
            } else {
                this.imageViewBackgroundOffset += axisX;
            }
            this.imageViewBackground.setX(this.imageViewBackgroundX + this.imageViewBackgroundOffset);
        }
        this.sensorTimestamp = timestamp;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    public boolean isPanoramicView() {
        return this.panoramicView;
    }
}
