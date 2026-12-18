package com.mopub.nativeads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.mopub.common.Preconditions;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.Dips;
import com.mopub.common.util.Drawables;
import com.mopub.common.util.Utils;
import com.mopub.mobileads.VastVideoProgressBarWidget;
import com.mopub.mobileads.resource.DrawableConstants;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class MediaLayout extends RelativeLayout {
    private static final float ASPECT_MULTIPLIER_HEIGHT_TO_WIDTH = 1.7777778f;
    private static final float ASPECT_MULTIPLIER_WIDTH_TO_HEIGHT = 0.5625f;
    private static final int CONTROL_SIZE_DIPS = 40;
    private static final int GRADIENT_STRIP_HEIGHT_DIPS = 35;
    private static final int MUTE_SIZE_DIPS = 36;
    private static final int PINNER_PADDING_DIPS = 10;

    @Nullable
    private ImageView mBottomGradient;
    private final int mControlSizePx;
    private final int mGradientStripHeightPx;
    private boolean mIsInitialized;

    @Nullable
    private ProgressBar mLoadingSpinner;

    @NonNull
    private ImageView mMainImageView;

    @NonNull
    private volatile Mode mMode;

    @Nullable
    private ImageView mMuteControl;
    private final int mMuteSizePx;

    @NonNull
    private MuteState mMuteState;

    @Nullable
    private Drawable mMutedDrawable;

    @Nullable
    private View mOverlay;
    private final int mPaddingPx;

    @Nullable
    private ImageView mPlayButton;

    @Nullable
    private ImageView mTopGradient;

    @Nullable
    private Drawable mUnmutedDrawable;

    @Nullable
    private VastVideoProgressBarWidget mVideoProgress;

    @Nullable
    private TextureView mVideoTextureView;

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaLayout(@NonNull Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaLayout(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaLayout(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ void access$000(MediaLayout x0) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->access$000(Lcom/mopub/nativeads/MediaLayout;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->access$000(Lcom/mopub/nativeads/MediaLayout;)V");
            x0.updateViewState();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->access$000(Lcom/mopub/nativeads/MediaLayout;)V");
        }
    }

    private void setLoadingSpinnerVisibility(int visibility) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setLoadingSpinnerVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setLoadingSpinnerVisibility(I)V");
            safedk_MediaLayout_setLoadingSpinnerVisibility_b170fa604c60a2b7d145714fa9b4d6a5(visibility);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setLoadingSpinnerVisibility(I)V");
        }
    }

    private void setMainImageVisibility(int visibility) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setMainImageVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setMainImageVisibility(I)V");
            safedk_MediaLayout_setMainImageVisibility_f135bd4934fe24b502dea6d23ec307c4(visibility);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setMainImageVisibility(I)V");
        }
    }

    private void setPlayButtonVisibility(int visibility) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setPlayButtonVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setPlayButtonVisibility(I)V");
            safedk_MediaLayout_setPlayButtonVisibility_5bdab90dc8aa3420179338df8f500ef3(visibility);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setPlayButtonVisibility(I)V");
        }
    }

    private void setVideoControlVisibility(int visibility) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setVideoControlVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setVideoControlVisibility(I)V");
            safedk_MediaLayout_setVideoControlVisibility_6c34ea9dadf12fd12c012a5b18e3d13d(visibility);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setVideoControlVisibility(I)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateViewState() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->updateViewState()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->updateViewState()V");
            safedk_MediaLayout_updateViewState_e91d079b54f3401241bcffd5d49def31();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->updateViewState()V");
        }
    }

    @Nullable
    public ImageView getMainImageView() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->getMainImageView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->getMainImageView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_MediaLayout_getMainImageView_221b3469bf4ea772371fb5751d3ccfc3 = safedk_MediaLayout_getMainImageView_221b3469bf4ea772371fb5751d3ccfc3();
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->getMainImageView()Landroid/widget/ImageView;");
        return imageViewSafedk_MediaLayout_getMainImageView_221b3469bf4ea772371fb5751d3ccfc3;
    }

    public TextureView getTextureView() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->getTextureView()Landroid/view/TextureView;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return new TextureView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->getTextureView()Landroid/view/TextureView;");
        TextureView textureViewSafedk_MediaLayout_getTextureView_510c79b9f88b399e88ee68db06318db3 = safedk_MediaLayout_getTextureView_510c79b9f88b399e88ee68db06318db3();
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->getTextureView()Landroid/view/TextureView;");
        return textureViewSafedk_MediaLayout_getTextureView_510c79b9f88b399e88ee68db06318db3;
    }

    public void initForVideo() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->initForVideo()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->initForVideo()V");
            safedk_MediaLayout_initForVideo_d171cd933a6bc9164cb64ebb78678adb();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->initForVideo()V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->onMeasure(II)V");
            safedk_MediaLayout_onMeasure_4bfa71a64c9c51b94199ee0ae890e72b(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->onMeasure(II)V");
        }
    }

    public void reset() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->reset()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->reset()V");
            safedk_MediaLayout_reset_0b5e503a1b552a3e20be208f269cd01d();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->reset()V");
        }
    }

    public void resetProgress() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->resetProgress()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->resetProgress()V");
            safedk_MediaLayout_resetProgress_ee49ff322302eb5e4d0c25f059087570();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->resetProgress()V");
        }
    }

    public void setMainImageDrawable(@NonNull Drawable drawable) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setMainImageDrawable(Landroid/graphics/drawable/Drawable;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setMainImageDrawable(Landroid/graphics/drawable/Drawable;)V");
            safedk_MediaLayout_setMainImageDrawable_67e5a35863acfc76c4c15d4eb040fa93(drawable);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setMainImageDrawable(Landroid/graphics/drawable/Drawable;)V");
        }
    }

    public void setMode(@NonNull Mode mode) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setMode(Lcom/mopub/nativeads/MediaLayout$Mode;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setMode(Lcom/mopub/nativeads/MediaLayout$Mode;)V");
            safedk_MediaLayout_setMode_7c2ed731fd88481b4099d905e28e9119(mode);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setMode(Lcom/mopub/nativeads/MediaLayout$Mode;)V");
        }
    }

    public void setMuteControlClickListener(@Nullable View.OnClickListener muteControlListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setMuteControlClickListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setMuteControlClickListener(Landroid/view/View$OnClickListener;)V");
            safedk_MediaLayout_setMuteControlClickListener_c6d463a3cab60a07f33ae01d05e3b566(muteControlListener);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setMuteControlClickListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    public void setMuteState(@NonNull MuteState muteState) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setMuteState(Lcom/mopub/nativeads/MediaLayout$MuteState;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setMuteState(Lcom/mopub/nativeads/MediaLayout$MuteState;)V");
            safedk_MediaLayout_setMuteState_0126c72be15106fb7d832c3f2a5ddd53(muteState);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setMuteState(Lcom/mopub/nativeads/MediaLayout$MuteState;)V");
        }
    }

    public void setPlayButtonClickListener(@Nullable View.OnClickListener playButtonListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setPlayButtonClickListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setPlayButtonClickListener(Landroid/view/View$OnClickListener;)V");
            safedk_MediaLayout_setPlayButtonClickListener_2da1b1ea1f90d0e2b7e69f2bb4f3032a(playButtonListener);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setPlayButtonClickListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    public void setSurfaceTextureListener(@Nullable TextureView.SurfaceTextureListener stl) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V");
            safedk_MediaLayout_setSurfaceTextureListener_a3ad7fd6d5453052a4154bac70bd25ba(stl);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V");
        }
    }

    public void setVideoClickListener(@Nullable View.OnClickListener videoClickListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->setVideoClickListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->setVideoClickListener(Landroid/view/View$OnClickListener;)V");
            safedk_MediaLayout_setVideoClickListener_042cd4a14c5634b9698b9e4bda13a4e8(videoClickListener);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->setVideoClickListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    public void updateProgress(int progressTenthPercentage) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;->updateProgress(I)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout;->updateProgress(I)V");
            safedk_MediaLayout_updateProgress_0a387cd6706fa2b04b39f6c90826117b(progressTenthPercentage);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout;->updateProgress(I)V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Mode {
        private static final /* synthetic */ Mode[] $VALUES = null;
        public static final Mode BUFFERING = null;
        public static final Mode FINISHED = null;
        public static final Mode IMAGE = null;
        public static final Mode LOADING = null;
        public static final Mode PAUSED = null;
        public static final Mode PLAYING = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout$Mode;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout$Mode;-><clinit>()V");
            safedk_MediaLayout$Mode_clinit_dc04c05423c1c8147678a7d1faa960f3();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout$Mode;-><clinit>()V");
        }

        private Mode(String str, int i) {
            super(str, i);
        }

        static void safedk_MediaLayout$Mode_clinit_dc04c05423c1c8147678a7d1faa960f3() {
            IMAGE = new Mode("IMAGE", 0);
            PLAYING = new Mode("PLAYING", 1);
            LOADING = new Mode("LOADING", 2);
            BUFFERING = new Mode("BUFFERING", 3);
            PAUSED = new Mode("PAUSED", 4);
            FINISHED = new Mode("FINISHED", 5);
            $VALUES = new Mode[]{IMAGE, PLAYING, LOADING, BUFFERING, PAUSED, FINISHED};
        }

        public static Mode valueOf(String name) {
            return (Mode) Enum.valueOf(Mode.class, name);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class MuteState {
        private static final /* synthetic */ MuteState[] $VALUES = null;
        public static final MuteState MUTED = null;
        public static final MuteState UNMUTED = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout$MuteState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout$MuteState;-><clinit>()V");
            safedk_MediaLayout$MuteState_clinit_2cb99729d571d8bc688e5cba58558d46();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout$MuteState;-><clinit>()V");
        }

        private MuteState(String str, int i) {
            super(str, i);
        }

        static void safedk_MediaLayout$MuteState_clinit_2cb99729d571d8bc688e5cba58558d46() {
            MUTED = new MuteState("MUTED", 0);
            UNMUTED = new MuteState("UNMUTED", 1);
            $VALUES = new MuteState[]{MUTED, UNMUTED};
        }

        public static MuteState valueOf(String name) {
            return (MuteState) Enum.valueOf(MuteState.class, name);
        }

        public static MuteState[] values() {
            return (MuteState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private MediaLayout(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private MediaLayout(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaLayout(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/nativeads/MediaLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.mMode = Mode.IMAGE;
        Preconditions.checkNotNull(p1);
        this.mMuteState = MuteState.MUTED;
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        params.addRule(13);
        this.mMainImageView = new ImageView(p1);
        this.mMainImageView.setLayoutParams(params);
        this.mMainImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ImageView imageView = this.mMainImageView;
        if (imageView != null) {
            addView(imageView);
        }
        this.mControlSizePx = Dips.asIntPixels(40.0f, p1);
        this.mGradientStripHeightPx = Dips.asIntPixels(35.0f, p1);
        this.mMuteSizePx = Dips.asIntPixels(36.0f, p1);
        this.mPaddingPx = Dips.asIntPixels(10.0f, p1);
    }

    public void safedk_MediaLayout_setSurfaceTextureListener_a3ad7fd6d5453052a4154bac70bd25ba(TextureView.SurfaceTextureListener p0) {
        if (this.mVideoTextureView != null) {
            this.mVideoTextureView.setSurfaceTextureListener(p0);
            SurfaceTexture st = this.mVideoTextureView.getSurfaceTexture();
            if (st != null && p0 != null) {
                p0.onSurfaceTextureAvailable(st, this.mVideoTextureView.getWidth(), this.mVideoTextureView.getHeight());
            }
        }
    }

    public void safedk_MediaLayout_initForVideo_d171cd933a6bc9164cb64ebb78678adb() {
        if (!this.mIsInitialized) {
            RelativeLayout.LayoutParams videoTextureLayoutParams = new RelativeLayout.LayoutParams(-1, -1);
            videoTextureLayoutParams.addRule(13);
            this.mVideoTextureView = new TextureView(getContext());
            this.mVideoTextureView.setLayoutParams(videoTextureLayoutParams);
            this.mVideoTextureView.setId((int) Utils.generateUniqueId());
            TextureView textureView = this.mVideoTextureView;
            if (textureView != null) {
                addView(textureView);
            }
            this.mMainImageView.bringToFront();
            RelativeLayout.LayoutParams loadingSpinnerParams = new RelativeLayout.LayoutParams(this.mControlSizePx, this.mControlSizePx);
            loadingSpinnerParams.addRule(10);
            loadingSpinnerParams.addRule(11);
            this.mLoadingSpinner = new ProgressBar(getContext());
            this.mLoadingSpinner.setLayoutParams(loadingSpinnerParams);
            this.mLoadingSpinner.setPadding(0, this.mPaddingPx, this.mPaddingPx, 0);
            this.mLoadingSpinner.setIndeterminate(true);
            ProgressBar progressBar = this.mLoadingSpinner;
            if (progressBar != null) {
                addView(progressBar);
            }
            RelativeLayout.LayoutParams bottomGradientParams = new RelativeLayout.LayoutParams(-1, this.mGradientStripHeightPx);
            bottomGradientParams.addRule(8, this.mVideoTextureView.getId());
            this.mBottomGradient = new ImageView(getContext());
            this.mBottomGradient.setLayoutParams(bottomGradientParams);
            GradientDrawable bottomGradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{DrawableConstants.GradientStrip.START_COLOR, DrawableConstants.GradientStrip.END_COLOR});
            this.mBottomGradient.setImageDrawable(bottomGradientDrawable);
            ImageView imageView = this.mBottomGradient;
            if (imageView != null) {
                addView(imageView);
            }
            RelativeLayout.LayoutParams topGradientParams = new RelativeLayout.LayoutParams(-1, this.mGradientStripHeightPx);
            topGradientParams.addRule(6, this.mVideoTextureView.getId());
            this.mTopGradient = new ImageView(getContext());
            this.mTopGradient.setLayoutParams(topGradientParams);
            GradientDrawable topGradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{DrawableConstants.GradientStrip.START_COLOR, DrawableConstants.GradientStrip.END_COLOR});
            this.mTopGradient.setImageDrawable(topGradientDrawable);
            ImageView imageView2 = this.mTopGradient;
            if (imageView2 != null) {
                addView(imageView2);
            }
            this.mVideoProgress = new VastVideoProgressBarWidget(getContext());
            this.mVideoProgress.setAnchorId(this.mVideoTextureView.getId());
            this.mVideoProgress.calibrateAndMakeVisible(1000, 0);
            VastVideoProgressBarWidget vastVideoProgressBarWidget = this.mVideoProgress;
            if (vastVideoProgressBarWidget != null) {
                addView(vastVideoProgressBarWidget);
            }
            this.mMutedDrawable = Drawables.NATIVE_MUTED.createDrawable(getContext());
            this.mUnmutedDrawable = Drawables.NATIVE_UNMUTED.createDrawable(getContext());
            RelativeLayout.LayoutParams muteControlParams = new RelativeLayout.LayoutParams(this.mMuteSizePx, this.mMuteSizePx);
            muteControlParams.addRule(9);
            muteControlParams.addRule(2, this.mVideoProgress.getId());
            this.mMuteControl = new ImageView(getContext());
            this.mMuteControl.setLayoutParams(muteControlParams);
            this.mMuteControl.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.mMuteControl.setPadding(this.mPaddingPx, this.mPaddingPx, this.mPaddingPx, this.mPaddingPx);
            this.mMuteControl.setImageDrawable(this.mMutedDrawable);
            ImageView imageView3 = this.mMuteControl;
            if (imageView3 != null) {
                addView(imageView3);
            }
            RelativeLayout.LayoutParams overlayParams = new RelativeLayout.LayoutParams(-1, -1);
            overlayParams.addRule(13);
            this.mOverlay = new View(getContext());
            this.mOverlay.setLayoutParams(overlayParams);
            this.mOverlay.setBackgroundColor(0);
            View view = this.mOverlay;
            if (view != null) {
                addView(view);
            }
            RelativeLayout.LayoutParams playButtonParams = new RelativeLayout.LayoutParams(this.mControlSizePx, this.mControlSizePx);
            playButtonParams.addRule(13);
            this.mPlayButton = new ImageView(getContext());
            this.mPlayButton.setLayoutParams(playButtonParams);
            this.mPlayButton.setImageDrawable(Drawables.NATIVE_PLAY.createDrawable(getContext()));
            ImageView imageView4 = this.mPlayButton;
            if (imageView4 != null) {
                addView(imageView4);
            }
            this.mIsInitialized = true;
            updateViewState();
        }
    }

    public void safedk_MediaLayout_reset_0b5e503a1b552a3e20be208f269cd01d() {
        setMode(Mode.IMAGE);
        setPlayButtonClickListener(null);
        setMuteControlClickListener(null);
        setVideoClickListener(null);
    }

    protected void safedk_MediaLayout_onMeasure_4bfa71a64c9c51b94199ee0ae890e72b(int p0, int p1) {
        int finalWidth;
        int widthMode = View.MeasureSpec.getMode(p0);
        int heightMode = View.MeasureSpec.getMode(p1);
        int measWidth = View.MeasureSpec.getSize(p0);
        int measHeight = View.MeasureSpec.getSize(p1);
        int curWidth = getMeasuredWidth();
        int curHeight = getMeasuredHeight();
        if (widthMode == 1073741824) {
            finalWidth = measWidth;
        } else if (widthMode == Integer.MIN_VALUE) {
            finalWidth = Math.min(measWidth, curWidth);
        } else {
            finalWidth = curWidth;
        }
        int finalHeight = (int) (ASPECT_MULTIPLIER_WIDTH_TO_HEIGHT * finalWidth);
        if (heightMode == 1073741824 && measHeight < finalHeight) {
            finalHeight = measHeight;
            finalWidth = (int) (ASPECT_MULTIPLIER_HEIGHT_TO_WIDTH * finalHeight);
        }
        if (Math.abs(finalHeight - curHeight) >= 2 || Math.abs(finalWidth - curWidth) >= 2) {
            MoPubLog.v(String.format("Resetting mediaLayout size to w: %d h: %d", Integer.valueOf(finalWidth), Integer.valueOf(finalHeight)));
            getLayoutParams().width = finalWidth;
            getLayoutParams().height = finalHeight;
        }
        super.onMeasure(p0, p1);
    }

    public void safedk_MediaLayout_setMainImageDrawable_67e5a35863acfc76c4c15d4eb040fa93(Drawable p0) {
        Preconditions.checkNotNull(p0);
        this.mMainImageView.setImageDrawable(p0);
    }

    public void safedk_MediaLayout_resetProgress_ee49ff322302eb5e4d0c25f059087570() {
        if (this.mVideoProgress != null) {
            this.mVideoProgress.reset();
        }
    }

    public void safedk_MediaLayout_updateProgress_0a387cd6706fa2b04b39f6c90826117b(int p0) {
        if (this.mVideoProgress != null) {
            this.mVideoProgress.updateProgress(p0);
        }
    }

    public TextureView safedk_MediaLayout_getTextureView_510c79b9f88b399e88ee68db06318db3() {
        return this.mVideoTextureView;
    }

    public void safedk_MediaLayout_setMode_7c2ed731fd88481b4099d905e28e9119(Mode p0) {
        Preconditions.checkNotNull(p0);
        this.mMode = p0;
        post(new Runnable() { // from class: com.mopub.nativeads.MediaLayout.1
            @Override // java.lang.Runnable
            public void run() {
                MediaLayout.access$000(MediaLayout.this);
            }
        });
    }

    @Nullable
    public ImageView safedk_MediaLayout_getMainImageView_221b3469bf4ea772371fb5751d3ccfc3() {
        return this.mMainImageView;
    }

    public void safedk_MediaLayout_setMuteControlClickListener_c6d463a3cab60a07f33ae01d05e3b566(View.OnClickListener p0) {
        if (this.mMuteControl != null) {
            this.mMuteControl.setOnClickListener(p0);
        }
    }

    public void safedk_MediaLayout_setPlayButtonClickListener_2da1b1ea1f90d0e2b7e69f2bb4f3032a(View.OnClickListener p0) {
        if (this.mPlayButton != null && this.mOverlay != null) {
            this.mOverlay.setOnClickListener(p0);
            this.mPlayButton.setOnClickListener(p0);
        }
    }

    public void safedk_MediaLayout_setVideoClickListener_042cd4a14c5634b9698b9e4bda13a4e8(View.OnClickListener p0) {
        if (this.mVideoTextureView != null) {
            this.mVideoTextureView.setOnClickListener(p0);
        }
    }

    public void safedk_MediaLayout_setMuteState_0126c72be15106fb7d832c3f2a5ddd53(MuteState p0) {
        Preconditions.checkNotNull(p0);
        if (p0 != this.mMuteState) {
            this.mMuteState = p0;
            if (this.mMuteControl != null) {
                switch (AnonymousClass2.$SwitchMap$com$mopub$nativeads$MediaLayout$MuteState[this.mMuteState.ordinal()]) {
                    case 1:
                        this.mMuteControl.setImageDrawable(this.mMutedDrawable);
                        break;
                    default:
                        this.mMuteControl.setImageDrawable(this.mUnmutedDrawable);
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.mopub.nativeads.MediaLayout$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$nativeads$MediaLayout$Mode = null;
        static final /* synthetic */ int[] $SwitchMap$com$mopub$nativeads$MediaLayout$MuteState = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MediaLayout$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MediaLayout$2;-><clinit>()V");
                safedk_MediaLayout$2_clinit_fb7013bc2b3acad4b394f5a2cf831f61();
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MediaLayout$2;-><clinit>()V");
            }
        }

        static void safedk_MediaLayout$2_clinit_fb7013bc2b3acad4b394f5a2cf831f61() {
            $SwitchMap$com$mopub$nativeads$MediaLayout$Mode = new int[Mode.values().length];
            try {
                $SwitchMap$com$mopub$nativeads$MediaLayout$Mode[Mode.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MediaLayout$Mode[Mode.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MediaLayout$Mode[Mode.BUFFERING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MediaLayout$Mode[Mode.PLAYING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MediaLayout$Mode[Mode.PAUSED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MediaLayout$Mode[Mode.FINISHED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $SwitchMap$com$mopub$nativeads$MediaLayout$MuteState = new int[MuteState.values().length];
            try {
                $SwitchMap$com$mopub$nativeads$MediaLayout$MuteState[MuteState.MUTED.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MediaLayout$MuteState[MuteState.UNMUTED.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    private void safedk_MediaLayout_updateViewState_e91d079b54f3401241bcffd5d49def31() {
        switch (AnonymousClass2.$SwitchMap$com$mopub$nativeads$MediaLayout$Mode[this.mMode.ordinal()]) {
            case 1:
                setMainImageVisibility(0);
                setLoadingSpinnerVisibility(4);
                setVideoControlVisibility(4);
                setPlayButtonVisibility(4);
                return;
            case 2:
                setMainImageVisibility(0);
                setLoadingSpinnerVisibility(0);
                setVideoControlVisibility(4);
                setPlayButtonVisibility(4);
                return;
            case 3:
                setMainImageVisibility(4);
                setLoadingSpinnerVisibility(0);
                setVideoControlVisibility(0);
                setPlayButtonVisibility(4);
                break;
            case 4:
                break;
            case 5:
                setMainImageVisibility(4);
                setLoadingSpinnerVisibility(4);
                setVideoControlVisibility(0);
                setPlayButtonVisibility(0);
                return;
            case 6:
                setMainImageVisibility(0);
                setLoadingSpinnerVisibility(4);
                setVideoControlVisibility(4);
                setPlayButtonVisibility(0);
                return;
            default:
                return;
        }
        setMainImageVisibility(4);
        setLoadingSpinnerVisibility(4);
        setVideoControlVisibility(0);
        setPlayButtonVisibility(4);
    }

    private void safedk_MediaLayout_setMainImageVisibility_f135bd4934fe24b502dea6d23ec307c4(int p0) {
        this.mMainImageView.setVisibility(p0);
    }

    private void safedk_MediaLayout_setLoadingSpinnerVisibility_b170fa604c60a2b7d145714fa9b4d6a5(int p0) {
        if (this.mLoadingSpinner != null) {
            this.mLoadingSpinner.setVisibility(p0);
        }
        if (this.mTopGradient != null) {
            this.mTopGradient.setVisibility(p0);
        }
    }

    private void safedk_MediaLayout_setVideoControlVisibility_6c34ea9dadf12fd12c012a5b18e3d13d(int p0) {
        if (this.mBottomGradient != null) {
            this.mBottomGradient.setVisibility(p0);
        }
        if (this.mVideoProgress != null) {
            this.mVideoProgress.setVisibility(p0);
        }
        if (this.mMuteControl != null) {
            this.mMuteControl.setVisibility(p0);
        }
    }

    private void safedk_MediaLayout_setPlayButtonVisibility_5bdab90dc8aa3420179338df8f500ef3(int p0) {
        if (this.mPlayButton != null && this.mOverlay != null) {
            this.mPlayButton.setVisibility(p0);
            this.mOverlay.setVisibility(p0);
        }
    }
}
