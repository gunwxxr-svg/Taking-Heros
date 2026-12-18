package com.mopub.nativeads;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.util.Dips;
import com.mopub.common.util.Drawables;
import com.mopub.common.util.Utils;
import com.mopub.mobileads.VastVideoProgressBarWidget;
import com.mopub.mobileads.resource.CloseButtonDrawable;
import com.mopub.mobileads.resource.CtaButtonDrawable;
import com.mopub.mobileads.resource.DrawableConstants;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class NativeFullScreenVideoView extends RelativeLayout {

    @NonNull
    private final ImageView mBottomGradient;

    @NonNull
    private final ImageView mCachedVideoFrameView;

    @NonNull
    private final ImageView mCloseControl;

    @VisibleForTesting
    final int mCloseControlSizePx;

    @VisibleForTesting
    final int mClosePaddingPx;

    @NonNull
    private final ImageView mCtaButton;

    @VisibleForTesting
    final int mCtaHeightPx;

    @VisibleForTesting
    final int mCtaMarginPx;

    @VisibleForTesting
    final int mCtaWidthPx;

    @VisibleForTesting
    final int mGradientStripHeightPx;

    @NonNull
    private final ProgressBar mLoadingSpinner;

    @NonNull
    @VisibleForTesting
    Mode mMode;
    private int mOrientation;

    @NonNull
    private final View mOverlay;

    @NonNull
    private final ImageView mPlayButton;

    @VisibleForTesting
    final int mPlayControlSizePx;

    @NonNull
    private final ImageView mPrivacyInformationIcon;

    @VisibleForTesting
    final int mPrivacyInformationIconSizePx;

    @NonNull
    private final ImageView mTopGradient;

    @NonNull
    private final VastVideoProgressBarWidget mVideoProgress;

    @NonNull
    private final TextureView mVideoTexture;

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeFullScreenVideoView(@NonNull Context context, int orientation, @Nullable String ctaText) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;-><init>(Landroid/content/Context;ILjava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, orientation, ctaText, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;-><init>(Landroid/content/Context;ILjava/lang/String;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @VisibleForTesting
    NativeFullScreenVideoView(@NonNull Context context, int orientation, @Nullable String ctaText, @NonNull ImageView cachedImageView, @NonNull TextureView videoTexture, @NonNull ProgressBar loadingSpinner, @NonNull ImageView bottomGradient, @NonNull ImageView topGradient, @NonNull VastVideoProgressBarWidget videoProgress, @NonNull View overlay, @NonNull ImageView playButton, @NonNull ImageView privacyInformationIcon, @NonNull ImageView ctaButton, @NonNull ImageView closeControl) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/widget/ImageView;Landroid/view/TextureView;Landroid/widget/ProgressBar;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/mopub/mobileads/VastVideoProgressBarWidget;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, orientation, ctaText, cachedImageView, videoTexture, loadingSpinner, bottomGradient, topGradient, videoProgress, overlay, playButton, privacyInformationIcon, ctaButton, closeControl, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/widget/ImageView;Landroid/view/TextureView;Landroid/widget/ProgressBar;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/mopub/mobileads/VastVideoProgressBarWidget;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V");
    }

    private void setCachedImageVisibility(int visibility) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCachedImageVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCachedImageVisibility(I)V");
            safedk_NativeFullScreenVideoView_setCachedImageVisibility_4f83c5ba3ae14b302f34c7f1faf0011c(visibility);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCachedImageVisibility(I)V");
        }
    }

    private void setLoadingSpinnerVisibility(int visibility) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setLoadingSpinnerVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setLoadingSpinnerVisibility(I)V");
            safedk_NativeFullScreenVideoView_setLoadingSpinnerVisibility_bb4472bf090b8e5685666b37e8da8515(visibility);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setLoadingSpinnerVisibility(I)V");
        }
    }

    private void setPlayButtonVisibility(int visibility) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setPlayButtonVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setPlayButtonVisibility(I)V");
            safedk_NativeFullScreenVideoView_setPlayButtonVisibility_069100813d31415c6b691f179460bbaf(visibility);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setPlayButtonVisibility(I)V");
        }
    }

    private void setVideoProgressVisibility(int visibility) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setVideoProgressVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setVideoProgressVisibility(I)V");
            safedk_NativeFullScreenVideoView_setVideoProgressVisibility_f5f467be5a1f1f819fddee27e92770cf(visibility);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setVideoProgressVisibility(I)V");
        }
    }

    private void updateControlLayouts() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateControlLayouts()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateControlLayouts()V");
            safedk_NativeFullScreenVideoView_updateControlLayouts_df32aef0dce98e3c6e30a7b6aa260b2a();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateControlLayouts()V");
        }
    }

    private void updateVideoTextureLayout() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateVideoTextureLayout()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateVideoTextureLayout()V");
            safedk_NativeFullScreenVideoView_updateVideoTextureLayout_5e2edeaf2b491fbcf44fd1ca71265235();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateVideoTextureLayout()V");
        }
    }

    private void updateViewState() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateViewState()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateViewState()V");
            safedk_NativeFullScreenVideoView_updateViewState_2a358e28ef9c1a6cb129be8a7b8323df();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateViewState()V");
        }
    }

    @VisibleForTesting
    @Deprecated
    ImageView getCtaButton() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->getCtaButton()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->getCtaButton()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_NativeFullScreenVideoView_getCtaButton_46687c1a623999fc436130c883e0732b = safedk_NativeFullScreenVideoView_getCtaButton_46687c1a623999fc436130c883e0732b();
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->getCtaButton()Landroid/widget/ImageView;");
        return imageViewSafedk_NativeFullScreenVideoView_getCtaButton_46687c1a623999fc436130c883e0732b;
    }

    @NonNull
    public TextureView getTextureView() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->getTextureView()Landroid/view/TextureView;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return new TextureView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->getTextureView()Landroid/view/TextureView;");
        TextureView textureViewSafedk_NativeFullScreenVideoView_getTextureView_80a31a923c02d7afc068df1b0c053d12 = safedk_NativeFullScreenVideoView_getTextureView_80a31a923c02d7afc068df1b0c053d12();
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->getTextureView()Landroid/view/TextureView;");
        return textureViewSafedk_NativeFullScreenVideoView_getTextureView_80a31a923c02d7afc068df1b0c053d12;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void resetProgress() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->resetProgress()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->resetProgress()V");
            safedk_NativeFullScreenVideoView_resetProgress_5e662e78350211181736275481576f73();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->resetProgress()V");
        }
    }

    public void setCachedVideoFrame(@Nullable Bitmap cachedVideoFrame) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCachedVideoFrame(Landroid/graphics/Bitmap;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCachedVideoFrame(Landroid/graphics/Bitmap;)V");
            safedk_NativeFullScreenVideoView_setCachedVideoFrame_0b2f3befbf5d3ffeb4db40eaf8ffa81f(cachedVideoFrame);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCachedVideoFrame(Landroid/graphics/Bitmap;)V");
        }
    }

    public void setCloseControlListener(@Nullable View.OnClickListener closeControlListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCloseControlListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCloseControlListener(Landroid/view/View$OnClickListener;)V");
            safedk_NativeFullScreenVideoView_setCloseControlListener_05dfd5b0d10f7ce5a63705b3634e03d2(closeControlListener);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCloseControlListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    public void setCtaClickListener(@Nullable View.OnClickListener ctaListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCtaClickListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCtaClickListener(Landroid/view/View$OnClickListener;)V");
            safedk_NativeFullScreenVideoView_setCtaClickListener_97dad78aed4163e3c8932411e477f020(ctaListener);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setCtaClickListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    public void setMode(@NonNull Mode mode) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setMode(Lcom/mopub/nativeads/NativeFullScreenVideoView$Mode;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setMode(Lcom/mopub/nativeads/NativeFullScreenVideoView$Mode;)V");
            safedk_NativeFullScreenVideoView_setMode_4c1fda32599524368f9e0269a1f7307b(mode);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setMode(Lcom/mopub/nativeads/NativeFullScreenVideoView$Mode;)V");
        }
    }

    public void setOrientation(int orientation) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setOrientation(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setOrientation(I)V");
            safedk_NativeFullScreenVideoView_setOrientation_8595d907193da145fc8f5fcfc553e838(orientation);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setOrientation(I)V");
        }
    }

    public void setPlayControlClickListener(@Nullable View.OnClickListener playControlListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setPlayControlClickListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setPlayControlClickListener(Landroid/view/View$OnClickListener;)V");
            safedk_NativeFullScreenVideoView_setPlayControlClickListener_191276f2e2a8d5afb5d4f16ca1505395(playControlListener);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setPlayControlClickListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    public void setPrivacyInformationClickListener(@Nullable View.OnClickListener privacyInformationListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setPrivacyInformationClickListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setPrivacyInformationClickListener(Landroid/view/View$OnClickListener;)V");
            safedk_NativeFullScreenVideoView_setPrivacyInformationClickListener_bb0aaad5fa9705d1680b93ab220cecbe(privacyInformationListener);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setPrivacyInformationClickListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    public void setSurfaceTextureListener(@Nullable TextureView.SurfaceTextureListener surfaceTextureListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V");
            safedk_NativeFullScreenVideoView_setSurfaceTextureListener_86ea924fab931371ec3bf144a1e95382(surfaceTextureListener);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V");
        }
    }

    public void updateProgress(int progressPercentage) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateProgress(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateProgress(I)V");
            safedk_NativeFullScreenVideoView_updateProgress_725f0e7ba4482f408722769b4727dab2(progressPercentage);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView;->updateProgress(I)V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Mode {
        private static final /* synthetic */ Mode[] $VALUES = null;
        public static final Mode FINISHED = null;
        public static final Mode LOADING = null;
        public static final Mode PAUSED = null;
        public static final Mode PLAYING = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView$Mode;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView$Mode;-><clinit>()V");
            safedk_NativeFullScreenVideoView$Mode_clinit_3461cc264a53cfda772e1e582ad9933a();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView$Mode;-><clinit>()V");
        }

        private Mode(String str, int i) {
            super(str, i);
        }

        static void safedk_NativeFullScreenVideoView$Mode_clinit_3461cc264a53cfda772e1e582ad9933a() {
            LOADING = new Mode("LOADING", 0);
            PLAYING = new Mode("PLAYING", 1);
            PAUSED = new Mode("PAUSED", 2);
            FINISHED = new Mode("FINISHED", 3);
            $VALUES = new Mode[]{LOADING, PLAYING, PAUSED, FINISHED};
        }

        public static Mode valueOf(String name) {
            return (Mode) Enum.valueOf(Mode.class, name);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NativeFullScreenVideoView(Context p1, int p2, String p3, StartTimeStats p4) {
        this(p1, p2, p3, new ImageView(p1), new TextureView(p1), new ProgressBar(p1), new ImageView(p1), new ImageView(p1), new VastVideoProgressBarWidget(p1), new View(p1), new ImageView(p1), new ImageView(p1), new ImageView(p1), new ImageView(p1));
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;-><init>(Landroid/content/Context;ILjava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/nativeads/NativeFullScreenVideoView;-><init>(Landroid/content/Context;ILjava/lang/String;)V")) {
            this(p1, p2, p3, new ImageView(p1), new TextureView(p1), new ProgressBar(p1), new ImageView(p1), new ImageView(p1), new VastVideoProgressBarWidget(p1), new View(p1), new ImageView(p1), new ImageView(p1), new ImageView(p1), new ImageView(p1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeFullScreenVideoView(Context p1, int p2, String p3, ImageView p4, TextureView p5, ProgressBar p6, ImageView p7, ImageView p8, VastVideoProgressBarWidget p9, View p10, ImageView p11, ImageView p12, ImageView p13, ImageView p14, StartTimeStats p15) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/widget/ImageView;Landroid/view/TextureView;Landroid/widget/ProgressBar;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/mopub/mobileads/VastVideoProgressBarWidget;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/nativeads/NativeFullScreenVideoView;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/widget/ImageView;Landroid/view/TextureView;Landroid/widget/ProgressBar;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/mopub/mobileads/VastVideoProgressBarWidget;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V")) {
            return;
        }
        super(p1);
        Preconditions.checkNotNull(p1);
        Preconditions.checkNotNull(p4);
        Preconditions.checkNotNull(p5);
        Preconditions.checkNotNull(p6);
        Preconditions.checkNotNull(p7);
        Preconditions.checkNotNull(p8);
        Preconditions.checkNotNull(p9);
        Preconditions.checkNotNull(p10);
        Preconditions.checkNotNull(p11);
        Preconditions.checkNotNull(p12);
        Preconditions.checkNotNull(p13);
        Preconditions.checkNotNull(p14);
        this.mOrientation = p2;
        this.mMode = Mode.LOADING;
        this.mCtaWidthPx = Dips.asIntPixels(200.0f, p1);
        this.mCtaHeightPx = Dips.asIntPixels(42.0f, p1);
        this.mCtaMarginPx = Dips.asIntPixels(10.0f, p1);
        this.mCloseControlSizePx = Dips.asIntPixels(50.0f, p1);
        this.mClosePaddingPx = Dips.asIntPixels(8.0f, p1);
        this.mPrivacyInformationIconSizePx = Dips.asIntPixels(44.0f, p1);
        this.mPlayControlSizePx = Dips.asIntPixels(50.0f, p1);
        this.mGradientStripHeightPx = Dips.asIntPixels(45.0f, p1);
        RelativeLayout.LayoutParams videoTextureLayoutParams = new RelativeLayout.LayoutParams(-1, -1);
        videoTextureLayoutParams.addRule(13);
        this.mVideoTexture = p5;
        this.mVideoTexture.setId((int) Utils.generateUniqueId());
        this.mVideoTexture.setLayoutParams(videoTextureLayoutParams);
        TextureView textureView = this.mVideoTexture;
        if (textureView != null) {
            addView(textureView);
        }
        this.mCachedVideoFrameView = p4;
        this.mCachedVideoFrameView.setId((int) Utils.generateUniqueId());
        this.mCachedVideoFrameView.setLayoutParams(videoTextureLayoutParams);
        this.mCachedVideoFrameView.setBackgroundColor(0);
        ImageView imageView = this.mCachedVideoFrameView;
        if (imageView != null) {
            addView(imageView);
        }
        RelativeLayout.LayoutParams spinnerParams = new RelativeLayout.LayoutParams(this.mPlayControlSizePx, this.mPlayControlSizePx);
        spinnerParams.addRule(13);
        this.mLoadingSpinner = p6;
        this.mLoadingSpinner.setId((int) Utils.generateUniqueId());
        this.mLoadingSpinner.setBackground(new LoadingBackground(p1));
        this.mLoadingSpinner.setLayoutParams(spinnerParams);
        this.mLoadingSpinner.setIndeterminate(true);
        ProgressBar progressBar = this.mLoadingSpinner;
        if (progressBar != null) {
            addView(progressBar);
        }
        RelativeLayout.LayoutParams bottomGradientParams = new RelativeLayout.LayoutParams(-1, this.mGradientStripHeightPx);
        bottomGradientParams.addRule(8, this.mVideoTexture.getId());
        this.mBottomGradient = p7;
        this.mBottomGradient.setId((int) Utils.generateUniqueId());
        this.mBottomGradient.setLayoutParams(bottomGradientParams);
        GradientDrawable bottomGradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{DrawableConstants.GradientStrip.START_COLOR, DrawableConstants.GradientStrip.END_COLOR});
        this.mBottomGradient.setImageDrawable(bottomGradientDrawable);
        ImageView imageView2 = this.mBottomGradient;
        if (imageView2 != null) {
            addView(imageView2);
        }
        RelativeLayout.LayoutParams topGradientParams = new RelativeLayout.LayoutParams(-1, this.mGradientStripHeightPx);
        topGradientParams.addRule(10);
        this.mTopGradient = p8;
        this.mTopGradient.setId((int) Utils.generateUniqueId());
        this.mTopGradient.setLayoutParams(topGradientParams);
        GradientDrawable topGradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{DrawableConstants.GradientStrip.START_COLOR, DrawableConstants.GradientStrip.END_COLOR});
        this.mTopGradient.setImageDrawable(topGradientDrawable);
        ImageView imageView3 = this.mTopGradient;
        if (imageView3 != null) {
            addView(imageView3);
        }
        this.mVideoProgress = p9;
        this.mVideoProgress.setId((int) Utils.generateUniqueId());
        this.mVideoProgress.setAnchorId(this.mVideoTexture.getId());
        this.mVideoProgress.calibrateAndMakeVisible(1000, 0);
        VastVideoProgressBarWidget vastVideoProgressBarWidget = this.mVideoProgress;
        if (vastVideoProgressBarWidget != null) {
            addView(vastVideoProgressBarWidget);
        }
        RelativeLayout.LayoutParams overlayParams = new RelativeLayout.LayoutParams(-1, -1);
        overlayParams.addRule(13);
        this.mOverlay = p10;
        this.mOverlay.setId((int) Utils.generateUniqueId());
        this.mOverlay.setLayoutParams(overlayParams);
        this.mOverlay.setBackgroundColor(DrawableConstants.TRANSPARENT_GRAY);
        View view = this.mOverlay;
        if (view != null) {
            addView(view);
        }
        RelativeLayout.LayoutParams playButtonParams = new RelativeLayout.LayoutParams(this.mPlayControlSizePx, this.mPlayControlSizePx);
        playButtonParams.addRule(13);
        this.mPlayButton = p11;
        this.mPlayButton.setId((int) Utils.generateUniqueId());
        this.mPlayButton.setLayoutParams(playButtonParams);
        this.mPlayButton.setImageDrawable(Drawables.NATIVE_PLAY.createDrawable(p1));
        ImageView imageView4 = this.mPlayButton;
        if (imageView4 != null) {
            addView(imageView4);
        }
        this.mPrivacyInformationIcon = p12;
        this.mPrivacyInformationIcon.setId((int) Utils.generateUniqueId());
        this.mPrivacyInformationIcon.setImageDrawable(Drawables.NATIVE_PRIVACY_INFORMATION_ICON.createDrawable(p1));
        this.mPrivacyInformationIcon.setPadding(this.mClosePaddingPx, this.mClosePaddingPx, this.mClosePaddingPx * 2, this.mClosePaddingPx * 2);
        ImageView imageView5 = this.mPrivacyInformationIcon;
        if (imageView5 != null) {
            addView(imageView5);
        }
        CtaButtonDrawable ctaDrawable = new CtaButtonDrawable(p1);
        if (!TextUtils.isEmpty(p3)) {
            ctaDrawable.setCtaText(p3);
        }
        this.mCtaButton = p13;
        this.mCtaButton.setId((int) Utils.generateUniqueId());
        this.mCtaButton.setImageDrawable(ctaDrawable);
        ImageView imageView6 = this.mCtaButton;
        if (imageView6 != null) {
            addView(imageView6);
        }
        this.mCloseControl = p14;
        this.mCloseControl.setId((int) Utils.generateUniqueId());
        this.mCloseControl.setImageDrawable(new CloseButtonDrawable());
        this.mCloseControl.setPadding(this.mClosePaddingPx * 3, this.mClosePaddingPx, this.mClosePaddingPx, this.mClosePaddingPx * 3);
        ImageView imageView7 = this.mCloseControl;
        if (imageView7 != null) {
            addView(imageView7);
        }
        updateViewState();
    }

    public void safedk_NativeFullScreenVideoView_resetProgress_5e662e78350211181736275481576f73() {
        this.mVideoProgress.reset();
    }

    public void safedk_NativeFullScreenVideoView_setMode_4c1fda32599524368f9e0269a1f7307b(Mode p0) {
        Preconditions.checkNotNull(p0);
        if (this.mMode != p0) {
            this.mMode = p0;
            updateViewState();
        }
    }

    @NonNull
    public TextureView safedk_NativeFullScreenVideoView_getTextureView_80a31a923c02d7afc068df1b0c053d12() {
        return this.mVideoTexture;
    }

    public void safedk_NativeFullScreenVideoView_setOrientation_8595d907193da145fc8f5fcfc553e838(int p0) {
        if (this.mOrientation != p0) {
            this.mOrientation = p0;
            updateViewState();
        }
    }

    public void safedk_NativeFullScreenVideoView_setSurfaceTextureListener_86ea924fab931371ec3bf144a1e95382(TextureView.SurfaceTextureListener p0) {
        this.mVideoTexture.setSurfaceTextureListener(p0);
        SurfaceTexture surfaceTexture = this.mVideoTexture.getSurfaceTexture();
        if (surfaceTexture != null && p0 != null) {
            p0.onSurfaceTextureAvailable(surfaceTexture, this.mVideoTexture.getWidth(), this.mVideoTexture.getHeight());
        }
    }

    public void safedk_NativeFullScreenVideoView_setCloseControlListener_05dfd5b0d10f7ce5a63705b3634e03d2(View.OnClickListener p0) {
        this.mCloseControl.setOnClickListener(p0);
    }

    public void safedk_NativeFullScreenVideoView_setPrivacyInformationClickListener_bb0aaad5fa9705d1680b93ab220cecbe(View.OnClickListener p0) {
        this.mPrivacyInformationIcon.setOnClickListener(p0);
    }

    public void safedk_NativeFullScreenVideoView_setCtaClickListener_97dad78aed4163e3c8932411e477f020(View.OnClickListener p0) {
        this.mCtaButton.setOnClickListener(p0);
    }

    public void safedk_NativeFullScreenVideoView_setPlayControlClickListener_191276f2e2a8d5afb5d4f16ca1505395(View.OnClickListener p0) {
        this.mPlayButton.setOnClickListener(p0);
        this.mOverlay.setOnClickListener(p0);
    }

    public void safedk_NativeFullScreenVideoView_updateProgress_725f0e7ba4482f408722769b4727dab2(int p0) {
        this.mVideoProgress.updateProgress(p0);
    }

    public void safedk_NativeFullScreenVideoView_setCachedVideoFrame_0b2f3befbf5d3ffeb4db40eaf8ffa81f(Bitmap p0) {
        this.mCachedVideoFrameView.setImageBitmap(p0);
    }

    /* JADX INFO: renamed from: com.mopub.nativeads.NativeFullScreenVideoView$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$nativeads$NativeFullScreenVideoView$Mode = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeFullScreenVideoView$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeFullScreenVideoView$1;-><clinit>()V");
                safedk_NativeFullScreenVideoView$1_clinit_bd6b6474657eef23c579d7754ad5ab6a();
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeFullScreenVideoView$1;-><clinit>()V");
            }
        }

        static void safedk_NativeFullScreenVideoView$1_clinit_bd6b6474657eef23c579d7754ad5ab6a() {
            $SwitchMap$com$mopub$nativeads$NativeFullScreenVideoView$Mode = new int[Mode.values().length];
            try {
                $SwitchMap$com$mopub$nativeads$NativeFullScreenVideoView$Mode[Mode.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$NativeFullScreenVideoView$Mode[Mode.PLAYING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$NativeFullScreenVideoView$Mode[Mode.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$NativeFullScreenVideoView$Mode[Mode.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    private void safedk_NativeFullScreenVideoView_updateViewState_2a358e28ef9c1a6cb129be8a7b8323df() {
        switch (AnonymousClass1.$SwitchMap$com$mopub$nativeads$NativeFullScreenVideoView$Mode[this.mMode.ordinal()]) {
            case 1:
                setCachedImageVisibility(0);
                setLoadingSpinnerVisibility(0);
                setVideoProgressVisibility(4);
                setPlayButtonVisibility(4);
                break;
            case 2:
                setCachedImageVisibility(4);
                setLoadingSpinnerVisibility(4);
                setVideoProgressVisibility(0);
                setPlayButtonVisibility(4);
                break;
            case 3:
                setCachedImageVisibility(4);
                setLoadingSpinnerVisibility(4);
                setVideoProgressVisibility(0);
                setPlayButtonVisibility(0);
                break;
            case 4:
                setCachedImageVisibility(0);
                setLoadingSpinnerVisibility(4);
                setVideoProgressVisibility(4);
                setPlayButtonVisibility(0);
                break;
        }
        updateVideoTextureLayout();
        updateControlLayouts();
    }

    private void safedk_NativeFullScreenVideoView_setCachedImageVisibility_4f83c5ba3ae14b302f34c7f1faf0011c(int p0) {
        this.mCachedVideoFrameView.setVisibility(p0);
    }

    private void safedk_NativeFullScreenVideoView_setLoadingSpinnerVisibility_bb4472bf090b8e5685666b37e8da8515(int p0) {
        this.mLoadingSpinner.setVisibility(p0);
    }

    private void safedk_NativeFullScreenVideoView_setVideoProgressVisibility_f5f467be5a1f1f819fddee27e92770cf(int p0) {
        this.mVideoProgress.setVisibility(p0);
    }

    private void safedk_NativeFullScreenVideoView_setPlayButtonVisibility_069100813d31415c6b691f179460bbaf(int p0) {
        this.mPlayButton.setVisibility(p0);
        this.mOverlay.setVisibility(p0);
    }

    private void safedk_NativeFullScreenVideoView_updateVideoTextureLayout_5e2edeaf2b491fbcf44fd1ca71265235() {
        Configuration configuration = getContext().getResources().getConfiguration();
        ViewGroup.LayoutParams layoutParams = this.mVideoTexture.getLayoutParams();
        int newWidth = Dips.dipsToIntPixels(configuration.screenWidthDp, getContext());
        if (newWidth != layoutParams.width) {
            layoutParams.width = newWidth;
        }
        int newHeight = Dips.dipsToIntPixels((configuration.screenWidthDp * 9.0f) / 16.0f, getContext());
        if (newHeight != layoutParams.height) {
            layoutParams.height = newHeight;
        }
    }

    private void safedk_NativeFullScreenVideoView_updateControlLayouts_df32aef0dce98e3c6e30a7b6aa260b2a() {
        RelativeLayout.LayoutParams ctaParams = new RelativeLayout.LayoutParams(this.mCtaWidthPx, this.mCtaHeightPx);
        ctaParams.setMargins(this.mCtaMarginPx, this.mCtaMarginPx, this.mCtaMarginPx, this.mCtaMarginPx);
        RelativeLayout.LayoutParams privacyInformationIconParams = new RelativeLayout.LayoutParams(this.mPrivacyInformationIconSizePx, this.mPrivacyInformationIconSizePx);
        RelativeLayout.LayoutParams closeParams = new RelativeLayout.LayoutParams(this.mCloseControlSizePx, this.mCloseControlSizePx);
        switch (this.mOrientation) {
            case 1:
                ctaParams.addRule(3, this.mVideoTexture.getId());
                ctaParams.addRule(14);
                privacyInformationIconParams.addRule(10);
                privacyInformationIconParams.addRule(9);
                closeParams.addRule(10);
                closeParams.addRule(11);
                break;
            case 2:
                ctaParams.addRule(2, this.mVideoProgress.getId());
                ctaParams.addRule(11);
                privacyInformationIconParams.addRule(6, this.mVideoTexture.getId());
                privacyInformationIconParams.addRule(5, this.mVideoTexture.getId());
                closeParams.addRule(6, this.mVideoTexture.getId());
                closeParams.addRule(7, this.mVideoTexture.getId());
                break;
        }
        this.mCtaButton.setLayoutParams(ctaParams);
        this.mPrivacyInformationIcon.setLayoutParams(privacyInformationIconParams);
        this.mCloseControl.setLayoutParams(closeParams);
    }

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static class LoadingBackground extends Drawable {

        @NonNull
        private final RectF mButtonRect;

        @VisibleForTesting
        final int mCornerRadiusPx;

        @NonNull
        private final Paint mPaint;

        LoadingBackground(@NonNull Context context) {
            this(context, new RectF(), new Paint());
        }

        LoadingBackground(@NonNull Context context, @NonNull RectF rectF, @NonNull Paint paint) {
            Preconditions.checkNotNull(context);
            Preconditions.checkNotNull(rectF);
            Preconditions.checkNotNull(paint);
            this.mButtonRect = rectF;
            this.mPaint = paint;
            this.mPaint.setColor(-16777216);
            this.mPaint.setAlpha(128);
            this.mPaint.setAntiAlias(true);
            this.mCornerRadiusPx = Dips.asIntPixels(5.0f, context);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            this.mButtonRect.set(getBounds());
            canvas.drawRoundRect(this.mButtonRect, this.mCornerRadiusPx, this.mCornerRadiusPx, this.mPaint);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int alpha) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter cf) {
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return 0;
        }
    }

    @VisibleForTesting
    @Deprecated
    ImageView safedk_NativeFullScreenVideoView_getCtaButton_46687c1a623999fc436130c883e0732b() {
        return this.mCtaButton;
    }
}
