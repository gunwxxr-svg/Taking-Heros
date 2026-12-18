package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.PlaybackPreparer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ErrorMessageProvider;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoListener;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PlayerView extends FrameLayout {
    private static final int SURFACE_TYPE_NONE = 0;
    private static final int SURFACE_TYPE_SURFACE_VIEW = 1;
    private static final int SURFACE_TYPE_TEXTURE_VIEW = 2;
    private final ImageView artworkView;

    @Nullable
    private final View bufferingView;
    private final ComponentListener componentListener;
    private final AspectRatioFrameLayout contentFrame;
    private final PlayerControlView controller;
    private boolean controllerAutoShow;
    private boolean controllerHideDuringAds;
    private boolean controllerHideOnTouch;
    private int controllerShowTimeoutMs;

    @Nullable
    private CharSequence customErrorMessage;
    private Bitmap defaultArtwork;

    @Nullable
    private ErrorMessageProvider<? super ExoPlaybackException> errorMessageProvider;

    @Nullable
    private final TextView errorMessageView;
    private boolean keepContentOnPlayerReset;
    private final FrameLayout overlayFrameLayout;
    private Player player;
    private boolean showBuffering;
    private final View shutterView;
    private final SubtitleView subtitleView;
    private final View surfaceView;
    private int textureViewRotation;
    private boolean useArtwork;
    private boolean useController;

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayerView(Context context) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayerView(Context context, AttributeSet attrs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlayerView(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ SubtitleView access$100(PlayerView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$100(Lcom/google/android/exoplayer2/ui/PlayerView;)Lcom/google/android/exoplayer2/ui/SubtitleView;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (SubtitleView) DexBridge.generateEmptyObject("Lcom/google/android/exoplayer2/ui/SubtitleView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$100(Lcom/google/android/exoplayer2/ui/PlayerView;)Lcom/google/android/exoplayer2/ui/SubtitleView;");
        SubtitleView subtitleView = x0.subtitleView;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$100(Lcom/google/android/exoplayer2/ui/PlayerView;)Lcom/google/android/exoplayer2/ui/SubtitleView;");
        return subtitleView;
    }

    static /* synthetic */ boolean access$1000(PlayerView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$1000(Lcom/google/android/exoplayer2/ui/PlayerView;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$1000(Lcom/google/android/exoplayer2/ui/PlayerView;)Z");
        boolean zIsPlayingAd = x0.isPlayingAd();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$1000(Lcom/google/android/exoplayer2/ui/PlayerView;)Z");
        return zIsPlayingAd;
    }

    static /* synthetic */ boolean access$1100(PlayerView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$1100(Lcom/google/android/exoplayer2/ui/PlayerView;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$1100(Lcom/google/android/exoplayer2/ui/PlayerView;)Z");
        boolean z = x0.controllerHideDuringAds;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$1100(Lcom/google/android/exoplayer2/ui/PlayerView;)Z");
        return z;
    }

    static /* synthetic */ void access$1200(PlayerView x0, boolean x1) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$1200(Lcom/google/android/exoplayer2/ui/PlayerView;Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$1200(Lcom/google/android/exoplayer2/ui/PlayerView;Z)V");
            x0.maybeShowController(x1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$1200(Lcom/google/android/exoplayer2/ui/PlayerView;Z)V");
        }
    }

    static /* synthetic */ AspectRatioFrameLayout access$200(PlayerView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$200(Lcom/google/android/exoplayer2/ui/PlayerView;)Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (AspectRatioFrameLayout) DexBridge.generateEmptyObject("Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$200(Lcom/google/android/exoplayer2/ui/PlayerView;)Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;");
        AspectRatioFrameLayout aspectRatioFrameLayout = x0.contentFrame;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$200(Lcom/google/android/exoplayer2/ui/PlayerView;)Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;");
        return aspectRatioFrameLayout;
    }

    static /* synthetic */ View access$300(PlayerView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$300(Lcom/google/android/exoplayer2/ui/PlayerView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$300(Lcom/google/android/exoplayer2/ui/PlayerView;)Landroid/view/View;");
        View view = x0.surfaceView;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$300(Lcom/google/android/exoplayer2/ui/PlayerView;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ int access$400(PlayerView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$400(Lcom/google/android/exoplayer2/ui/PlayerView;)I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$400(Lcom/google/android/exoplayer2/ui/PlayerView;)I");
        int i = x0.textureViewRotation;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$400(Lcom/google/android/exoplayer2/ui/PlayerView;)I");
        return i;
    }

    static /* synthetic */ int access$402(PlayerView x0, int x1) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$402(Lcom/google/android/exoplayer2/ui/PlayerView;I)I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$402(Lcom/google/android/exoplayer2/ui/PlayerView;I)I");
        int i = x0.textureViewRotation = x1;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$402(Lcom/google/android/exoplayer2/ui/PlayerView;I)I");
        return i;
    }

    static /* synthetic */ void access$500(TextureView x0, int x1) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$500(Landroid/view/TextureView;I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$500(Landroid/view/TextureView;I)V");
            applyTextureViewRotation(x0, x1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$500(Landroid/view/TextureView;I)V");
        }
    }

    static /* synthetic */ View access$600(PlayerView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$600(Lcom/google/android/exoplayer2/ui/PlayerView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$600(Lcom/google/android/exoplayer2/ui/PlayerView;)Landroid/view/View;");
        View view = x0.shutterView;
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$600(Lcom/google/android/exoplayer2/ui/PlayerView;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ void access$700(PlayerView x0, boolean x1) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$700(Lcom/google/android/exoplayer2/ui/PlayerView;Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$700(Lcom/google/android/exoplayer2/ui/PlayerView;Z)V");
            x0.updateForCurrentTrackSelections(x1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$700(Lcom/google/android/exoplayer2/ui/PlayerView;Z)V");
        }
    }

    static /* synthetic */ void access$800(PlayerView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$800(Lcom/google/android/exoplayer2/ui/PlayerView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$800(Lcom/google/android/exoplayer2/ui/PlayerView;)V");
            x0.updateBuffering();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$800(Lcom/google/android/exoplayer2/ui/PlayerView;)V");
        }
    }

    static /* synthetic */ void access$900(PlayerView x0) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->access$900(Lcom/google/android/exoplayer2/ui/PlayerView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->access$900(Lcom/google/android/exoplayer2/ui/PlayerView;)V");
            x0.updateErrorMessage();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->access$900(Lcom/google/android/exoplayer2/ui/PlayerView;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void applyTextureViewRotation(TextureView textureView, int textureViewRotation) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->applyTextureViewRotation(Landroid/view/TextureView;I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->applyTextureViewRotation(Landroid/view/TextureView;I)V");
            safedk_PlayerView_applyTextureViewRotation_30f312466dbe542b2775da55d6bf1dc2(textureView, textureViewRotation);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->applyTextureViewRotation(Landroid/view/TextureView;I)V");
        }
    }

    private void closeShutter() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->closeShutter()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->closeShutter()V");
            safedk_PlayerView_closeShutter_e8af159eed799552a52830d469e9c243();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->closeShutter()V");
        }
    }

    private static void configureEditModeLogo(Resources resources, ImageView logo) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->configureEditModeLogo(Landroid/content/res/Resources;Landroid/widget/ImageView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->configureEditModeLogo(Landroid/content/res/Resources;Landroid/widget/ImageView;)V");
            safedk_PlayerView_configureEditModeLogo_1ea217f8c0644e11141a34b45e4f8c95(resources, logo);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->configureEditModeLogo(Landroid/content/res/Resources;Landroid/widget/ImageView;)V");
        }
    }

    @TargetApi(23)
    private static void configureEditModeLogoV23(Resources resources, ImageView logo) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->configureEditModeLogoV23(Landroid/content/res/Resources;Landroid/widget/ImageView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->configureEditModeLogoV23(Landroid/content/res/Resources;Landroid/widget/ImageView;)V");
            safedk_PlayerView_configureEditModeLogoV23_79482697334e308055db4a27d137859e(resources, logo);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->configureEditModeLogoV23(Landroid/content/res/Resources;Landroid/widget/ImageView;)V");
        }
    }

    private void hideArtwork() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->hideArtwork()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->hideArtwork()V");
            safedk_PlayerView_hideArtwork_22fac0304d14faae2b10388f7a215ac5();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->hideArtwork()V");
        }
    }

    @SuppressLint({"InlinedApi"})
    private boolean isDpadKey(int keyCode) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->isDpadKey(I)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->isDpadKey(I)Z");
        boolean zSafedk_PlayerView_isDpadKey_1e073fc3a5afb3b7d7490a151c63ac11 = safedk_PlayerView_isDpadKey_1e073fc3a5afb3b7d7490a151c63ac11(keyCode);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->isDpadKey(I)Z");
        return zSafedk_PlayerView_isDpadKey_1e073fc3a5afb3b7d7490a151c63ac11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPlayingAd() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->isPlayingAd()Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->isPlayingAd()Z");
        boolean zSafedk_PlayerView_isPlayingAd_7ab359bac15a6641ef867c63d92de0ef = safedk_PlayerView_isPlayingAd_7ab359bac15a6641ef867c63d92de0ef();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->isPlayingAd()Z");
        return zSafedk_PlayerView_isPlayingAd_7ab359bac15a6641ef867c63d92de0ef;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeShowController(boolean isForced) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->maybeShowController(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->maybeShowController(Z)V");
            safedk_PlayerView_maybeShowController_ad14d09fd53f043720a8b2a0f674bfe5(isForced);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->maybeShowController(Z)V");
        }
    }

    private boolean setArtworkFromBitmap(Bitmap bitmap) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setArtworkFromBitmap(Landroid/graphics/Bitmap;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setArtworkFromBitmap(Landroid/graphics/Bitmap;)Z");
        boolean zSafedk_PlayerView_setArtworkFromBitmap_48b6eb3c9adc28a5fcefde0b9b8a5db6 = safedk_PlayerView_setArtworkFromBitmap_48b6eb3c9adc28a5fcefde0b9b8a5db6(bitmap);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setArtworkFromBitmap(Landroid/graphics/Bitmap;)Z");
        return zSafedk_PlayerView_setArtworkFromBitmap_48b6eb3c9adc28a5fcefde0b9b8a5db6;
    }

    private boolean setArtworkFromMetadata(Metadata metadata) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setArtworkFromMetadata(Lcom/google/android/exoplayer2/metadata/Metadata;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setArtworkFromMetadata(Lcom/google/android/exoplayer2/metadata/Metadata;)Z");
        boolean zSafedk_PlayerView_setArtworkFromMetadata_8e957e1eeeaaaa9419def4f51718f6ee = safedk_PlayerView_setArtworkFromMetadata_8e957e1eeeaaaa9419def4f51718f6ee(metadata);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setArtworkFromMetadata(Lcom/google/android/exoplayer2/metadata/Metadata;)Z");
        return zSafedk_PlayerView_setArtworkFromMetadata_8e957e1eeeaaaa9419def4f51718f6ee;
    }

    private static void setResizeModeRaw(AspectRatioFrameLayout aspectRatioFrame, int resizeMode) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setResizeModeRaw(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setResizeModeRaw(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;I)V");
            safedk_PlayerView_setResizeModeRaw_973423642b6fd8876962bde963f90348(aspectRatioFrame, resizeMode);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setResizeModeRaw(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;I)V");
        }
    }

    private boolean shouldShowControllerIndefinitely() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->shouldShowControllerIndefinitely()Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->shouldShowControllerIndefinitely()Z");
        boolean zSafedk_PlayerView_shouldShowControllerIndefinitely_6577329b60875a640482ca4567c2df47 = safedk_PlayerView_shouldShowControllerIndefinitely_6577329b60875a640482ca4567c2df47();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->shouldShowControllerIndefinitely()Z");
        return zSafedk_PlayerView_shouldShowControllerIndefinitely_6577329b60875a640482ca4567c2df47;
    }

    private void showController(boolean showIndefinitely) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->showController(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->showController(Z)V");
            safedk_PlayerView_showController_378cf6f2b70df367539f1171483036e6(showIndefinitely);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->showController(Z)V");
        }
    }

    public static void switchTargetView(@NonNull Player player, @Nullable PlayerView oldPlayerView, @Nullable PlayerView newPlayerView) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->switchTargetView(Lcom/google/android/exoplayer2/Player;Lcom/google/android/exoplayer2/ui/PlayerView;Lcom/google/android/exoplayer2/ui/PlayerView;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->switchTargetView(Lcom/google/android/exoplayer2/Player;Lcom/google/android/exoplayer2/ui/PlayerView;Lcom/google/android/exoplayer2/ui/PlayerView;)V");
            safedk_PlayerView_switchTargetView_f15f29ba0c474b516a734be3d02441aa(player, oldPlayerView, newPlayerView);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->switchTargetView(Lcom/google/android/exoplayer2/Player;Lcom/google/android/exoplayer2/ui/PlayerView;Lcom/google/android/exoplayer2/ui/PlayerView;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBuffering() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->updateBuffering()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->updateBuffering()V");
            safedk_PlayerView_updateBuffering_1616edb9ca757d1f7c65e0edcb48ab1f();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->updateBuffering()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateErrorMessage() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->updateErrorMessage()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->updateErrorMessage()V");
            safedk_PlayerView_updateErrorMessage_c32db59ea5b37b4093d83d84e927f1eb();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->updateErrorMessage()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateForCurrentTrackSelections(boolean isNewPlayer) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->updateForCurrentTrackSelections(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->updateForCurrentTrackSelections(Z)V");
            safedk_PlayerView_updateForCurrentTrackSelections_253bb69b1d85d129173710f4fa84b72b(isNewPlayer);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->updateForCurrentTrackSelections(Z)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.dispatchKeyEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z");
        boolean zSafedk_PlayerView_dispatchKeyEvent_1c65a2341deb80dfb108f5f66e1d569e = safedk_PlayerView_dispatchKeyEvent_1c65a2341deb80dfb108f5f66e1d569e(event);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z");
        return zSafedk_PlayerView_dispatchKeyEvent_1c65a2341deb80dfb108f5f66e1d569e;
    }

    public boolean dispatchMediaKeyEvent(KeyEvent event) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->dispatchMediaKeyEvent(Landroid/view/KeyEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->dispatchMediaKeyEvent(Landroid/view/KeyEvent;)Z");
        boolean zSafedk_PlayerView_dispatchMediaKeyEvent_ffba0af73d8d55a47b736bb09b5ad13b = safedk_PlayerView_dispatchMediaKeyEvent_ffba0af73d8d55a47b736bb09b5ad13b(event);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->dispatchMediaKeyEvent(Landroid/view/KeyEvent;)Z");
        return zSafedk_PlayerView_dispatchMediaKeyEvent_ffba0af73d8d55a47b736bb09b5ad13b;
    }

    public boolean getControllerAutoShow() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getControllerAutoShow()Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getControllerAutoShow()Z");
        boolean zSafedk_PlayerView_getControllerAutoShow_fce0b8693d5d11a8a133477b3498ce14 = safedk_PlayerView_getControllerAutoShow_fce0b8693d5d11a8a133477b3498ce14();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getControllerAutoShow()Z");
        return zSafedk_PlayerView_getControllerAutoShow_fce0b8693d5d11a8a133477b3498ce14;
    }

    public boolean getControllerHideOnTouch() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getControllerHideOnTouch()Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getControllerHideOnTouch()Z");
        boolean zSafedk_PlayerView_getControllerHideOnTouch_32c7913b366f136937310f21d2881edd = safedk_PlayerView_getControllerHideOnTouch_32c7913b366f136937310f21d2881edd();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getControllerHideOnTouch()Z");
        return zSafedk_PlayerView_getControllerHideOnTouch_32c7913b366f136937310f21d2881edd;
    }

    public int getControllerShowTimeoutMs() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getControllerShowTimeoutMs()I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getControllerShowTimeoutMs()I");
        int iSafedk_PlayerView_getControllerShowTimeoutMs_86531f7bba1bafdae67a11cc134ccbe3 = safedk_PlayerView_getControllerShowTimeoutMs_86531f7bba1bafdae67a11cc134ccbe3();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getControllerShowTimeoutMs()I");
        return iSafedk_PlayerView_getControllerShowTimeoutMs_86531f7bba1bafdae67a11cc134ccbe3;
    }

    public Bitmap getDefaultArtwork() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getDefaultArtwork()Landroid/graphics/Bitmap;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (Bitmap) DexBridge.generateEmptyObject("Landroid/graphics/Bitmap;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getDefaultArtwork()Landroid/graphics/Bitmap;");
        Bitmap bitmapSafedk_PlayerView_getDefaultArtwork_84972cf73ad1fdc14883fdc9e6a3ec76 = safedk_PlayerView_getDefaultArtwork_84972cf73ad1fdc14883fdc9e6a3ec76();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getDefaultArtwork()Landroid/graphics/Bitmap;");
        return bitmapSafedk_PlayerView_getDefaultArtwork_84972cf73ad1fdc14883fdc9e6a3ec76;
    }

    public FrameLayout getOverlayFrameLayout() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getOverlayFrameLayout()Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getOverlayFrameLayout()Landroid/widget/FrameLayout;");
        FrameLayout frameLayoutSafedk_PlayerView_getOverlayFrameLayout_084c93a6e22a3153a3d1a83da43739d4 = safedk_PlayerView_getOverlayFrameLayout_084c93a6e22a3153a3d1a83da43739d4();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getOverlayFrameLayout()Landroid/widget/FrameLayout;");
        return frameLayoutSafedk_PlayerView_getOverlayFrameLayout_084c93a6e22a3153a3d1a83da43739d4;
    }

    public Player getPlayer() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getPlayer()Lcom/google/android/exoplayer2/Player;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getPlayer()Lcom/google/android/exoplayer2/Player;");
        Player playerSafedk_PlayerView_getPlayer_1005557db4624d08f26163c875f7f147 = safedk_PlayerView_getPlayer_1005557db4624d08f26163c875f7f147();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getPlayer()Lcom/google/android/exoplayer2/Player;");
        return playerSafedk_PlayerView_getPlayer_1005557db4624d08f26163c875f7f147;
    }

    public int getResizeMode() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getResizeMode()I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getResizeMode()I");
        int iSafedk_PlayerView_getResizeMode_45f36fafc7be24761647f1ca357be261 = safedk_PlayerView_getResizeMode_45f36fafc7be24761647f1ca357be261();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getResizeMode()I");
        return iSafedk_PlayerView_getResizeMode_45f36fafc7be24761647f1ca357be261;
    }

    public SubtitleView getSubtitleView() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getSubtitleView()Lcom/google/android/exoplayer2/ui/SubtitleView;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (SubtitleView) DexBridge.generateEmptyObject("Lcom/google/android/exoplayer2/ui/SubtitleView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getSubtitleView()Lcom/google/android/exoplayer2/ui/SubtitleView;");
        SubtitleView subtitleViewSafedk_PlayerView_getSubtitleView_b11b43fee206fd05efa2d05e6dc1f913 = safedk_PlayerView_getSubtitleView_b11b43fee206fd05efa2d05e6dc1f913();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getSubtitleView()Lcom/google/android/exoplayer2/ui/SubtitleView;");
        return subtitleViewSafedk_PlayerView_getSubtitleView_b11b43fee206fd05efa2d05e6dc1f913;
    }

    public boolean getUseArtwork() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getUseArtwork()Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getUseArtwork()Z");
        boolean zSafedk_PlayerView_getUseArtwork_b755dd3f993fc0384ebfec0ff2d3efb8 = safedk_PlayerView_getUseArtwork_b755dd3f993fc0384ebfec0ff2d3efb8();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getUseArtwork()Z");
        return zSafedk_PlayerView_getUseArtwork_b755dd3f993fc0384ebfec0ff2d3efb8;
    }

    public boolean getUseController() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getUseController()Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getUseController()Z");
        boolean zSafedk_PlayerView_getUseController_1de5f39e0ade22109d44735a747f4a73 = safedk_PlayerView_getUseController_1de5f39e0ade22109d44735a747f4a73();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getUseController()Z");
        return zSafedk_PlayerView_getUseController_1de5f39e0ade22109d44735a747f4a73;
    }

    public View getVideoSurfaceView() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->getVideoSurfaceView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->getVideoSurfaceView()Landroid/view/View;");
        View viewSafedk_PlayerView_getVideoSurfaceView_f4247765a607a6b6e4581a48064899cd = safedk_PlayerView_getVideoSurfaceView_f4247765a607a6b6e4581a48064899cd();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->getVideoSurfaceView()Landroid/view/View;");
        return viewSafedk_PlayerView_getVideoSurfaceView_f4247765a607a6b6e4581a48064899cd;
    }

    public void hideController() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->hideController()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->hideController()V");
            safedk_PlayerView_hideController_3c0b1a64e8f760371a556ff514ce744c();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->hideController()V");
        }
    }

    public boolean isControllerVisible() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->isControllerVisible()Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->isControllerVisible()Z");
        boolean zSafedk_PlayerView_isControllerVisible_4e3eacd1f5f57f739e3485f1637c4b86 = safedk_PlayerView_isControllerVisible_4e3eacd1f5f57f739e3485f1637c4b86();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->isControllerVisible()Z");
        return zSafedk_PlayerView_isControllerVisible_4e3eacd1f5f57f739e3485f1637c4b86;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onTouchEvent(ev);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_PlayerView_onTouchEvent_6bd74b93f482243a9432c7248155edb8 = safedk_PlayerView_onTouchEvent_6bd74b93f482243a9432c7248155edb8(ev);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_PlayerView_onTouchEvent_6bd74b93f482243a9432c7248155edb8;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent ev) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->onTrackballEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onTrackballEvent(ev);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->onTrackballEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_PlayerView_onTrackballEvent_65ca4b638c9d9b2d06613140533c5e49 = safedk_PlayerView_onTrackballEvent_65ca4b638c9d9b2d06613140533c5e49(ev);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->onTrackballEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_PlayerView_onTrackballEvent_65ca4b638c9d9b2d06613140533c5e49;
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AspectRatioListener listener) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setAspectRatioListener(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout$AspectRatioListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setAspectRatioListener(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout$AspectRatioListener;)V");
            safedk_PlayerView_setAspectRatioListener_c863531078d1b681e1b47e6014cca199(listener);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setAspectRatioListener(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout$AspectRatioListener;)V");
        }
    }

    public void setControlDispatcher(@Nullable ControlDispatcher controlDispatcher) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setControlDispatcher(Lcom/google/android/exoplayer2/ControlDispatcher;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setControlDispatcher(Lcom/google/android/exoplayer2/ControlDispatcher;)V");
            safedk_PlayerView_setControlDispatcher_fdaf3b91bccfe64b72a88546fdc367b2(controlDispatcher);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setControlDispatcher(Lcom/google/android/exoplayer2/ControlDispatcher;)V");
        }
    }

    public void setControllerAutoShow(boolean controllerAutoShow) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerAutoShow(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerAutoShow(Z)V");
            safedk_PlayerView_setControllerAutoShow_e98b4a072e44ba22bb5deeca52e35c6c(controllerAutoShow);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerAutoShow(Z)V");
        }
    }

    public void setControllerHideDuringAds(boolean controllerHideDuringAds) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerHideDuringAds(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerHideDuringAds(Z)V");
            safedk_PlayerView_setControllerHideDuringAds_c0465bd93f1705fda8086008d65beff9(controllerHideDuringAds);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerHideDuringAds(Z)V");
        }
    }

    public void setControllerHideOnTouch(boolean controllerHideOnTouch) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerHideOnTouch(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerHideOnTouch(Z)V");
            safedk_PlayerView_setControllerHideOnTouch_f9e3c6690aea257ca8198601565cbca4(controllerHideOnTouch);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerHideOnTouch(Z)V");
        }
    }

    public void setControllerShowTimeoutMs(int controllerShowTimeoutMs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerShowTimeoutMs(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerShowTimeoutMs(I)V");
            safedk_PlayerView_setControllerShowTimeoutMs_440d7166c665a7dfb7c756d6b9885502(controllerShowTimeoutMs);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerShowTimeoutMs(I)V");
        }
    }

    public void setControllerVisibilityListener(PlayerControlView.VisibilityListener listener) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerVisibilityListener(Lcom/google/android/exoplayer2/ui/PlayerControlView$VisibilityListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerVisibilityListener(Lcom/google/android/exoplayer2/ui/PlayerControlView$VisibilityListener;)V");
            safedk_PlayerView_setControllerVisibilityListener_4ac15f0ebc5518ab07719db2dd4be022(listener);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setControllerVisibilityListener(Lcom/google/android/exoplayer2/ui/PlayerControlView$VisibilityListener;)V");
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence message) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setCustomErrorMessage(Ljava/lang/CharSequence;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setCustomErrorMessage(Ljava/lang/CharSequence;)V");
            safedk_PlayerView_setCustomErrorMessage_6c574a1850e142980d713a83642095d2(message);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setCustomErrorMessage(Ljava/lang/CharSequence;)V");
        }
    }

    public void setDefaultArtwork(Bitmap defaultArtwork) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setDefaultArtwork(Landroid/graphics/Bitmap;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setDefaultArtwork(Landroid/graphics/Bitmap;)V");
            safedk_PlayerView_setDefaultArtwork_62087ab2409801e27ac9a3eab4dbd5ae(defaultArtwork);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setDefaultArtwork(Landroid/graphics/Bitmap;)V");
        }
    }

    public void setErrorMessageProvider(@Nullable ErrorMessageProvider<? super ExoPlaybackException> errorMessageProvider) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setErrorMessageProvider(Lcom/google/android/exoplayer2/util/ErrorMessageProvider;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setErrorMessageProvider(Lcom/google/android/exoplayer2/util/ErrorMessageProvider;)V");
            safedk_PlayerView_setErrorMessageProvider_9433effb69c8af579a4ec4f1bfe4eb13(errorMessageProvider);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setErrorMessageProvider(Lcom/google/android/exoplayer2/util/ErrorMessageProvider;)V");
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] extraAdGroupTimesMs, @Nullable boolean[] extraPlayedAdGroups) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setExtraAdGroupMarkers([J[Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setExtraAdGroupMarkers([J[Z)V");
            safedk_PlayerView_setExtraAdGroupMarkers_07c83a04ffd04ea4e5f60b764b7de508(extraAdGroupTimesMs, extraPlayedAdGroups);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setExtraAdGroupMarkers([J[Z)V");
        }
    }

    public void setFastForwardIncrementMs(int fastForwardMs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setFastForwardIncrementMs(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setFastForwardIncrementMs(I)V");
            safedk_PlayerView_setFastForwardIncrementMs_0d71fddb958ebb89c2d36344f1fdc800(fastForwardMs);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setFastForwardIncrementMs(I)V");
        }
    }

    public void setKeepContentOnPlayerReset(boolean keepContentOnPlayerReset) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setKeepContentOnPlayerReset(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setKeepContentOnPlayerReset(Z)V");
            safedk_PlayerView_setKeepContentOnPlayerReset_1ce1dd405563b8b851ea187ea7fef45a(keepContentOnPlayerReset);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setKeepContentOnPlayerReset(Z)V");
        }
    }

    public void setPlaybackPreparer(@Nullable PlaybackPreparer playbackPreparer) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setPlaybackPreparer(Lcom/google/android/exoplayer2/PlaybackPreparer;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setPlaybackPreparer(Lcom/google/android/exoplayer2/PlaybackPreparer;)V");
            safedk_PlayerView_setPlaybackPreparer_96f594b8d1dc95ac91b15578f0604c86(playbackPreparer);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setPlaybackPreparer(Lcom/google/android/exoplayer2/PlaybackPreparer;)V");
        }
    }

    public void setPlayer(Player player) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setPlayer(Lcom/google/android/exoplayer2/Player;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setPlayer(Lcom/google/android/exoplayer2/Player;)V");
            safedk_PlayerView_setPlayer_e24d5dd49e6088f785d5ff8638137a5c(player);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setPlayer(Lcom/google/android/exoplayer2/Player;)V");
        }
    }

    public void setRepeatToggleModes(int repeatToggleModes) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setRepeatToggleModes(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setRepeatToggleModes(I)V");
            safedk_PlayerView_setRepeatToggleModes_853ccfd0ed8d2da7527652189d7b5ec9(repeatToggleModes);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setRepeatToggleModes(I)V");
        }
    }

    public void setResizeMode(int resizeMode) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setResizeMode(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setResizeMode(I)V");
            safedk_PlayerView_setResizeMode_94f8a978791cd8a95701564180493e03(resizeMode);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setResizeMode(I)V");
        }
    }

    public void setRewindIncrementMs(int rewindMs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setRewindIncrementMs(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setRewindIncrementMs(I)V");
            safedk_PlayerView_setRewindIncrementMs_5bf7232457889a83a8ad9887b4b839dd(rewindMs);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setRewindIncrementMs(I)V");
        }
    }

    public void setShowBuffering(boolean showBuffering) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setShowBuffering(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setShowBuffering(Z)V");
            safedk_PlayerView_setShowBuffering_9b9cc9760a3e4c20f5f63ef392b0f14a(showBuffering);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setShowBuffering(Z)V");
        }
    }

    public void setShowMultiWindowTimeBar(boolean showMultiWindowTimeBar) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setShowMultiWindowTimeBar(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setShowMultiWindowTimeBar(Z)V");
            safedk_PlayerView_setShowMultiWindowTimeBar_a263a7baa57a8da74419651889058ba3(showMultiWindowTimeBar);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setShowMultiWindowTimeBar(Z)V");
        }
    }

    public void setShowShuffleButton(boolean showShuffleButton) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setShowShuffleButton(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setShowShuffleButton(Z)V");
            safedk_PlayerView_setShowShuffleButton_860fb5ca8f130d157e2cd209cb41d662(showShuffleButton);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setShowShuffleButton(Z)V");
        }
    }

    public void setShutterBackgroundColor(int color) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setShutterBackgroundColor(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setShutterBackgroundColor(I)V");
            safedk_PlayerView_setShutterBackgroundColor_16edc6aa95a1491c933f2bb6a54be92c(color);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setShutterBackgroundColor(I)V");
        }
    }

    public void setUseArtwork(boolean useArtwork) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setUseArtwork(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setUseArtwork(Z)V");
            safedk_PlayerView_setUseArtwork_06cba8bd456015c95677c459f381beae(useArtwork);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setUseArtwork(Z)V");
        }
    }

    public void setUseController(boolean useController) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setUseController(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setUseController(Z)V");
            safedk_PlayerView_setUseController_63fa6fca712eed0467289eeac8d54623(useController);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setUseController(Z)V");
        }
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->setVisibility(I)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.setVisibility(visibility);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->setVisibility(I)V");
        safedk_PlayerView_setVisibility_9d2f6a934441eb1e0ce8e63ba6a2af8f(visibility);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->setVisibility(I)V");
    }

    public void showController() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;->showController()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/PlayerView;->showController()V");
            safedk_PlayerView_showController_23ac5c9a3dca221873745d5422ab299c();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/PlayerView;->showController()V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private PlayerView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private PlayerView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PlayerView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/PlayerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        if (isInEditMode()) {
            this.contentFrame = null;
            this.shutterView = null;
            this.surfaceView = null;
            this.artworkView = null;
            this.subtitleView = null;
            this.bufferingView = null;
            this.errorMessageView = null;
            this.controller = null;
            this.componentListener = null;
            this.overlayFrameLayout = null;
            ImageView logo = new ImageView(p1);
            if (Util.SDK_INT >= 23) {
                configureEditModeLogoV23(getResources(), logo);
            } else {
                configureEditModeLogo(getResources(), logo);
            }
            if (logo != null) {
                addView(logo);
                return;
            }
            return;
        }
        boolean shutterColorSet = false;
        int shutterColor = 0;
        int playerLayoutId = R.layout.exo_player_view;
        boolean useArtwork = true;
        int defaultArtworkId = 0;
        boolean useController = true;
        int surfaceType = 1;
        int resizeMode = 0;
        int controllerShowTimeoutMs = 5000;
        boolean controllerHideOnTouch = true;
        boolean controllerAutoShow = true;
        boolean controllerHideDuringAds = true;
        boolean showBuffering = false;
        if (p2 != null) {
            TypedArray a = p1.getTheme().obtainStyledAttributes(p2, R.styleable.PlayerView, 0, 0);
            try {
                shutterColorSet = a.hasValue(R.styleable.PlayerView_shutter_background_color);
                shutterColor = a.getColor(R.styleable.PlayerView_shutter_background_color, 0);
                playerLayoutId = a.getResourceId(R.styleable.PlayerView_player_layout_id, playerLayoutId);
                useArtwork = a.getBoolean(R.styleable.PlayerView_use_artwork, true);
                defaultArtworkId = a.getResourceId(R.styleable.PlayerView_default_artwork, 0);
                useController = a.getBoolean(R.styleable.PlayerView_use_controller, true);
                surfaceType = a.getInt(R.styleable.PlayerView_surface_type, 1);
                resizeMode = a.getInt(R.styleable.PlayerView_resize_mode, 0);
                controllerShowTimeoutMs = a.getInt(R.styleable.PlayerView_show_timeout, 5000);
                controllerHideOnTouch = a.getBoolean(R.styleable.PlayerView_hide_on_touch, true);
                controllerAutoShow = a.getBoolean(R.styleable.PlayerView_auto_show, true);
                showBuffering = a.getBoolean(R.styleable.PlayerView_show_buffering, false);
                this.keepContentOnPlayerReset = a.getBoolean(R.styleable.PlayerView_keep_content_on_player_reset, this.keepContentOnPlayerReset);
                controllerHideDuringAds = a.getBoolean(R.styleable.PlayerView_hide_during_ads, true);
                a.recycle();
            } catch (Throwable th) {
                a.recycle();
                throw th;
            }
        }
        LayoutInflater.from(p1).inflate(playerLayoutId, this);
        this.componentListener = new ComponentListener();
        setDescendantFocusability(262144);
        this.contentFrame = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        if (this.contentFrame != null) {
            setResizeModeRaw(this.contentFrame, resizeMode);
        }
        this.shutterView = findViewById(R.id.exo_shutter);
        if (this.shutterView != null && shutterColorSet) {
            this.shutterView.setBackgroundColor(shutterColor);
        }
        if (this.contentFrame != null && surfaceType != 0) {
            ViewGroup.LayoutParams params = new ViewGroup.LayoutParams(-1, -1);
            this.surfaceView = surfaceType == 2 ? new TextureView(p1) : new SurfaceView(p1);
            this.surfaceView.setLayoutParams(params);
            AspectRatioFrameLayout aspectRatioFrameLayout = this.contentFrame;
            View view = this.surfaceView;
            if (view != null) {
                aspectRatioFrameLayout.addView(view, 0);
            }
        } else {
            this.surfaceView = null;
        }
        this.overlayFrameLayout = (FrameLayout) findViewById(R.id.exo_overlay);
        this.artworkView = (ImageView) findViewById(R.id.exo_artwork);
        this.useArtwork = useArtwork && this.artworkView != null;
        if (defaultArtworkId != 0) {
            this.defaultArtwork = BitmapFactory.decodeResource(p1.getResources(), defaultArtworkId);
        }
        this.subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        if (this.subtitleView != null) {
            this.subtitleView.setUserDefaultStyle();
            this.subtitleView.setUserDefaultTextSize();
        }
        this.bufferingView = findViewById(R.id.exo_buffering);
        if (this.bufferingView != null) {
            this.bufferingView.setVisibility(8);
        }
        this.showBuffering = showBuffering;
        this.errorMessageView = (TextView) findViewById(R.id.exo_error_message);
        if (this.errorMessageView != null) {
            this.errorMessageView.setVisibility(8);
        }
        PlayerControlView customController = (PlayerControlView) findViewById(R.id.exo_controller);
        View controllerPlaceholder = findViewById(R.id.exo_controller_placeholder);
        if (customController != null) {
            this.controller = customController;
        } else if (controllerPlaceholder != null) {
            this.controller = new PlayerControlView(p1, (AttributeSet) null, 0, p2);
            this.controller.setLayoutParams(controllerPlaceholder.getLayoutParams());
            ViewGroup parent = (ViewGroup) controllerPlaceholder.getParent();
            int controllerIndex = parent.indexOfChild(controllerPlaceholder);
            parent.removeView(controllerPlaceholder);
            PlayerControlView playerControlView = this.controller;
            if (playerControlView != null) {
                parent.addView(playerControlView, controllerIndex);
            }
        } else {
            this.controller = null;
        }
        this.controllerShowTimeoutMs = this.controller == null ? 0 : controllerShowTimeoutMs;
        this.controllerHideOnTouch = controllerHideOnTouch;
        this.controllerAutoShow = controllerAutoShow;
        this.controllerHideDuringAds = controllerHideDuringAds;
        this.useController = useController && this.controller != null;
        hideController();
    }

    public static void safedk_PlayerView_switchTargetView_f15f29ba0c474b516a734be3d02441aa(Player p0, PlayerView p1, PlayerView p2) {
        if (p1 != p2) {
            if (p2 != null) {
                p2.setPlayer(p0);
            }
            if (p1 != null) {
                p1.setPlayer(null);
            }
        }
    }

    public Player safedk_PlayerView_getPlayer_1005557db4624d08f26163c875f7f147() {
        return this.player;
    }

    public void safedk_PlayerView_setPlayer_e24d5dd49e6088f785d5ff8638137a5c(Player p0) {
        if (this.player != p0) {
            if (this.player != null) {
                this.player.removeListener(this.componentListener);
                Player.VideoComponent oldVideoComponent = this.player.getVideoComponent();
                if (oldVideoComponent != null) {
                    oldVideoComponent.removeVideoListener(this.componentListener);
                    if (this.surfaceView instanceof TextureView) {
                        oldVideoComponent.clearVideoTextureView((TextureView) this.surfaceView);
                    } else if (this.surfaceView instanceof SurfaceView) {
                        oldVideoComponent.clearVideoSurfaceView((SurfaceView) this.surfaceView);
                    }
                }
                Player.TextComponent oldTextComponent = this.player.getTextComponent();
                if (oldTextComponent != null) {
                    oldTextComponent.removeTextOutput(this.componentListener);
                }
            }
            this.player = p0;
            if (this.useController) {
                this.controller.setPlayer(p0);
            }
            if (this.subtitleView != null) {
                this.subtitleView.setCues(null);
            }
            updateBuffering();
            updateErrorMessage();
            updateForCurrentTrackSelections(true);
            if (p0 != null) {
                Player.VideoComponent newVideoComponent = p0.getVideoComponent();
                if (newVideoComponent != null) {
                    if (this.surfaceView instanceof TextureView) {
                        newVideoComponent.setVideoTextureView((TextureView) this.surfaceView);
                    } else if (this.surfaceView instanceof SurfaceView) {
                        newVideoComponent.setVideoSurfaceView((SurfaceView) this.surfaceView);
                    }
                    newVideoComponent.addVideoListener(this.componentListener);
                }
                Player.TextComponent newTextComponent = p0.getTextComponent();
                if (newTextComponent != null) {
                    newTextComponent.addTextOutput(this.componentListener);
                }
                p0.addListener(this.componentListener);
                maybeShowController(false);
                return;
            }
            hideController();
        }
    }

    public void safedk_PlayerView_setVisibility_9d2f6a934441eb1e0ce8e63ba6a2af8f(int p0) {
        super.setVisibility(p0);
        if (this.surfaceView instanceof SurfaceView) {
            this.surfaceView.setVisibility(p0);
        }
    }

    public void safedk_PlayerView_setResizeMode_94f8a978791cd8a95701564180493e03(int p0) {
        Assertions.checkState(this.contentFrame != null);
        this.contentFrame.setResizeMode(p0);
    }

    public int safedk_PlayerView_getResizeMode_45f36fafc7be24761647f1ca357be261() {
        Assertions.checkState(this.contentFrame != null);
        return this.contentFrame.getResizeMode();
    }

    public boolean safedk_PlayerView_getUseArtwork_b755dd3f993fc0384ebfec0ff2d3efb8() {
        return this.useArtwork;
    }

    public void safedk_PlayerView_setUseArtwork_06cba8bd456015c95677c459f381beae(boolean p0) {
        Assertions.checkState((p0 && this.artworkView == null) ? false : true);
        if (this.useArtwork != p0) {
            this.useArtwork = p0;
            updateForCurrentTrackSelections(false);
        }
    }

    public Bitmap safedk_PlayerView_getDefaultArtwork_84972cf73ad1fdc14883fdc9e6a3ec76() {
        return this.defaultArtwork;
    }

    public void safedk_PlayerView_setDefaultArtwork_62087ab2409801e27ac9a3eab4dbd5ae(Bitmap p0) {
        if (this.defaultArtwork != p0) {
            this.defaultArtwork = p0;
            updateForCurrentTrackSelections(false);
        }
    }

    public boolean safedk_PlayerView_getUseController_1de5f39e0ade22109d44735a747f4a73() {
        return this.useController;
    }

    public void safedk_PlayerView_setUseController_63fa6fca712eed0467289eeac8d54623(boolean p0) {
        Assertions.checkState((p0 && this.controller == null) ? false : true);
        if (this.useController != p0) {
            this.useController = p0;
            if (p0) {
                this.controller.setPlayer(this.player);
            } else if (this.controller != null) {
                this.controller.hide();
                this.controller.setPlayer(null);
            }
        }
    }

    public void safedk_PlayerView_setShutterBackgroundColor_16edc6aa95a1491c933f2bb6a54be92c(int p0) {
        if (this.shutterView != null) {
            this.shutterView.setBackgroundColor(p0);
        }
    }

    public void safedk_PlayerView_setKeepContentOnPlayerReset_1ce1dd405563b8b851ea187ea7fef45a(boolean p0) {
        if (this.keepContentOnPlayerReset != p0) {
            this.keepContentOnPlayerReset = p0;
            updateForCurrentTrackSelections(false);
        }
    }

    public void safedk_PlayerView_setShowBuffering_9b9cc9760a3e4c20f5f63ef392b0f14a(boolean p0) {
        if (this.showBuffering != p0) {
            this.showBuffering = p0;
            updateBuffering();
        }
    }

    public void safedk_PlayerView_setErrorMessageProvider_9433effb69c8af579a4ec4f1bfe4eb13(ErrorMessageProvider<? super ExoPlaybackException> errorMessageProvider) {
        if (this.errorMessageProvider != errorMessageProvider) {
            this.errorMessageProvider = errorMessageProvider;
            updateErrorMessage();
        }
    }

    public void safedk_PlayerView_setCustomErrorMessage_6c574a1850e142980d713a83642095d2(CharSequence p0) {
        Assertions.checkState(this.errorMessageView != null);
        this.customErrorMessage = p0;
        updateErrorMessage();
    }

    public boolean safedk_PlayerView_dispatchKeyEvent_1c65a2341deb80dfb108f5f66e1d569e(KeyEvent p0) {
        if (this.player != null && this.player.isPlayingAd()) {
            this.overlayFrameLayout.requestFocus();
            return super.dispatchKeyEvent(p0);
        }
        boolean isDpadWhenControlHidden = isDpadKey(p0.getKeyCode()) && this.useController && !this.controller.isVisible();
        maybeShowController(true);
        return isDpadWhenControlHidden || dispatchMediaKeyEvent(p0) || super.dispatchKeyEvent(p0);
    }

    public boolean safedk_PlayerView_dispatchMediaKeyEvent_ffba0af73d8d55a47b736bb09b5ad13b(KeyEvent p0) {
        return this.useController && this.controller.dispatchMediaKeyEvent(p0);
    }

    public boolean safedk_PlayerView_isControllerVisible_4e3eacd1f5f57f739e3485f1637c4b86() {
        return this.controller != null && this.controller.isVisible();
    }

    public void safedk_PlayerView_showController_23ac5c9a3dca221873745d5422ab299c() {
        showController(shouldShowControllerIndefinitely());
    }

    public void safedk_PlayerView_hideController_3c0b1a64e8f760371a556ff514ce744c() {
        if (this.controller != null) {
            this.controller.hide();
        }
    }

    public int safedk_PlayerView_getControllerShowTimeoutMs_86531f7bba1bafdae67a11cc134ccbe3() {
        return this.controllerShowTimeoutMs;
    }

    public void safedk_PlayerView_setControllerShowTimeoutMs_440d7166c665a7dfb7c756d6b9885502(int p0) {
        Assertions.checkState(this.controller != null);
        this.controllerShowTimeoutMs = p0;
        if (this.controller.isVisible()) {
            showController();
        }
    }

    public boolean safedk_PlayerView_getControllerHideOnTouch_32c7913b366f136937310f21d2881edd() {
        return this.controllerHideOnTouch;
    }

    public void safedk_PlayerView_setControllerHideOnTouch_f9e3c6690aea257ca8198601565cbca4(boolean p0) {
        Assertions.checkState(this.controller != null);
        this.controllerHideOnTouch = p0;
    }

    public boolean safedk_PlayerView_getControllerAutoShow_fce0b8693d5d11a8a133477b3498ce14() {
        return this.controllerAutoShow;
    }

    public void safedk_PlayerView_setControllerAutoShow_e98b4a072e44ba22bb5deeca52e35c6c(boolean p0) {
        this.controllerAutoShow = p0;
    }

    public void safedk_PlayerView_setControllerHideDuringAds_c0465bd93f1705fda8086008d65beff9(boolean p0) {
        this.controllerHideDuringAds = p0;
    }

    public void safedk_PlayerView_setControllerVisibilityListener_4ac15f0ebc5518ab07719db2dd4be022(PlayerControlView.VisibilityListener p0) {
        Assertions.checkState(this.controller != null);
        this.controller.setVisibilityListener(p0);
    }

    public void safedk_PlayerView_setPlaybackPreparer_96f594b8d1dc95ac91b15578f0604c86(PlaybackPreparer p0) {
        Assertions.checkState(this.controller != null);
        this.controller.setPlaybackPreparer(p0);
    }

    public void safedk_PlayerView_setControlDispatcher_fdaf3b91bccfe64b72a88546fdc367b2(ControlDispatcher p0) {
        Assertions.checkState(this.controller != null);
        this.controller.setControlDispatcher(p0);
    }

    public void safedk_PlayerView_setRewindIncrementMs_5bf7232457889a83a8ad9887b4b839dd(int p0) {
        Assertions.checkState(this.controller != null);
        this.controller.setRewindIncrementMs(p0);
    }

    public void safedk_PlayerView_setFastForwardIncrementMs_0d71fddb958ebb89c2d36344f1fdc800(int p0) {
        Assertions.checkState(this.controller != null);
        this.controller.setFastForwardIncrementMs(p0);
    }

    public void safedk_PlayerView_setRepeatToggleModes_853ccfd0ed8d2da7527652189d7b5ec9(int p0) {
        Assertions.checkState(this.controller != null);
        this.controller.setRepeatToggleModes(p0);
    }

    public void safedk_PlayerView_setShowShuffleButton_860fb5ca8f130d157e2cd209cb41d662(boolean p0) {
        Assertions.checkState(this.controller != null);
        this.controller.setShowShuffleButton(p0);
    }

    public void safedk_PlayerView_setShowMultiWindowTimeBar_a263a7baa57a8da74419651889058ba3(boolean p0) {
        Assertions.checkState(this.controller != null);
        this.controller.setShowMultiWindowTimeBar(p0);
    }

    public void safedk_PlayerView_setExtraAdGroupMarkers_07c83a04ffd04ea4e5f60b764b7de508(long[] p0, boolean[] p1) {
        Assertions.checkState(this.controller != null);
        this.controller.setExtraAdGroupMarkers(p0, p1);
    }

    public void safedk_PlayerView_setAspectRatioListener_c863531078d1b681e1b47e6014cca199(AspectRatioFrameLayout.AspectRatioListener p0) {
        Assertions.checkState(this.contentFrame != null);
        this.contentFrame.setAspectRatioListener(p0);
    }

    public View safedk_PlayerView_getVideoSurfaceView_f4247765a607a6b6e4581a48064899cd() {
        return this.surfaceView;
    }

    public FrameLayout safedk_PlayerView_getOverlayFrameLayout_084c93a6e22a3153a3d1a83da43739d4() {
        return this.overlayFrameLayout;
    }

    public SubtitleView safedk_PlayerView_getSubtitleView_b11b43fee206fd05efa2d05e6dc1f913() {
        return this.subtitleView;
    }

    public boolean safedk_PlayerView_onTouchEvent_6bd74b93f482243a9432c7248155edb8(MotionEvent p0) {
        if (!this.useController || this.player == null || p0.getActionMasked() != 0) {
            return false;
        }
        if (!this.controller.isVisible()) {
            maybeShowController(true);
            return true;
        }
        if (!this.controllerHideOnTouch) {
            return true;
        }
        this.controller.hide();
        return true;
    }

    public boolean safedk_PlayerView_onTrackballEvent_65ca4b638c9d9b2d06613140533c5e49(MotionEvent p0) {
        if (!this.useController || this.player == null) {
            return false;
        }
        maybeShowController(true);
        return true;
    }

    private void safedk_PlayerView_maybeShowController_ad14d09fd53f043720a8b2a0f674bfe5(boolean p0) {
        if ((!isPlayingAd() || !this.controllerHideDuringAds) && this.useController) {
            boolean wasShowingIndefinitely = this.controller.isVisible() && this.controller.getShowTimeoutMs() <= 0;
            boolean shouldShowIndefinitely = shouldShowControllerIndefinitely();
            if (p0 || wasShowingIndefinitely || shouldShowIndefinitely) {
                showController(shouldShowIndefinitely);
            }
        }
    }

    private boolean safedk_PlayerView_shouldShowControllerIndefinitely_6577329b60875a640482ca4567c2df47() {
        if (this.player == null) {
            return true;
        }
        int playbackState = this.player.getPlaybackState();
        return this.controllerAutoShow && (playbackState == 1 || playbackState == 4 || !this.player.getPlayWhenReady());
    }

    private void safedk_PlayerView_showController_378cf6f2b70df367539f1171483036e6(boolean p0) {
        if (this.useController) {
            this.controller.setShowTimeoutMs(p0 ? 0 : this.controllerShowTimeoutMs);
            this.controller.show();
        }
    }

    private boolean safedk_PlayerView_isPlayingAd_7ab359bac15a6641ef867c63d92de0ef() {
        return this.player != null && this.player.isPlayingAd() && this.player.getPlayWhenReady();
    }

    private void safedk_PlayerView_updateForCurrentTrackSelections_253bb69b1d85d129173710f4fa84b72b(boolean p0) {
        if (this.player == null || this.player.getCurrentTrackGroups().isEmpty()) {
            if (!this.keepContentOnPlayerReset) {
                hideArtwork();
                closeShutter();
                return;
            }
            return;
        }
        if (p0 && !this.keepContentOnPlayerReset) {
            closeShutter();
        }
        TrackSelectionArray selections = this.player.getCurrentTrackSelections();
        for (int i = 0; i < selections.length; i++) {
            if (this.player.getRendererType(i) == 2 && selections.get(i) != null) {
                hideArtwork();
                return;
            }
        }
        closeShutter();
        if (this.useArtwork) {
            for (int i2 = 0; i2 < selections.length; i2++) {
                TrackSelection selection = selections.get(i2);
                if (selection != null) {
                    for (int j = 0; j < selection.length(); j++) {
                        Metadata metadata = selection.getFormat(j).metadata;
                        if (metadata != null && setArtworkFromMetadata(metadata)) {
                            return;
                        }
                    }
                }
            }
            if (setArtworkFromBitmap(this.defaultArtwork)) {
                return;
            }
        }
        hideArtwork();
    }

    private boolean safedk_PlayerView_setArtworkFromMetadata_8e957e1eeeaaaa9419def4f51718f6ee(Metadata p0) {
        for (int i = 0; i < p0.length(); i++) {
            Metadata.Entry metadataEntry = p0.get(i);
            if (metadataEntry instanceof ApicFrame) {
                byte[] bitmapData = ((ApicFrame) metadataEntry).pictureData;
                Bitmap bitmap = BitmapFactory.decodeByteArray(bitmapData, 0, bitmapData.length);
                return setArtworkFromBitmap(bitmap);
            }
        }
        return false;
    }

    private boolean safedk_PlayerView_setArtworkFromBitmap_48b6eb3c9adc28a5fcefde0b9b8a5db6(Bitmap p0) {
        if (p0 == null) {
            return false;
        }
        int bitmapWidth = p0.getWidth();
        int bitmapHeight = p0.getHeight();
        if (bitmapWidth <= 0 || bitmapHeight <= 0) {
            return false;
        }
        if (this.contentFrame != null) {
            this.contentFrame.setAspectRatio(bitmapWidth / bitmapHeight);
        }
        this.artworkView.setImageBitmap(p0);
        this.artworkView.setVisibility(0);
        return true;
    }

    private void safedk_PlayerView_hideArtwork_22fac0304d14faae2b10388f7a215ac5() {
        if (this.artworkView != null) {
            this.artworkView.setImageResource(android.R.color.transparent);
            this.artworkView.setVisibility(4);
        }
    }

    private void safedk_PlayerView_closeShutter_e8af159eed799552a52830d469e9c243() {
        if (this.shutterView != null) {
            this.shutterView.setVisibility(0);
        }
    }

    private void safedk_PlayerView_updateBuffering_1616edb9ca757d1f7c65e0edcb48ab1f() {
        if (this.bufferingView != null) {
            boolean showBufferingSpinner = this.showBuffering && this.player != null && this.player.getPlaybackState() == 2 && this.player.getPlayWhenReady();
            this.bufferingView.setVisibility(showBufferingSpinner ? 0 : 8);
        }
    }

    private void safedk_PlayerView_updateErrorMessage_c32db59ea5b37b4093d83d84e927f1eb() {
        if (this.errorMessageView != null) {
            if (this.customErrorMessage != null) {
                this.errorMessageView.setText(this.customErrorMessage);
                this.errorMessageView.setVisibility(0);
                return;
            }
            ExoPlaybackException error = null;
            if (this.player != null && this.player.getPlaybackState() == 1 && this.errorMessageProvider != null) {
                error = this.player.getPlaybackError();
            }
            if (error != null) {
                CharSequence errorMessage = (CharSequence) this.errorMessageProvider.getErrorMessage(error).second;
                this.errorMessageView.setText(errorMessage);
                this.errorMessageView.setVisibility(0);
                return;
            }
            this.errorMessageView.setVisibility(8);
        }
    }

    @TargetApi(23)
    private static void safedk_PlayerView_configureEditModeLogoV23_79482697334e308055db4a27d137859e(Resources p0, ImageView p1) {
        p1.setImageDrawable(p0.getDrawable(R.drawable.exo_edit_mode_logo, null));
        p1.setBackgroundColor(p0.getColor(R.color.exo_edit_mode_background_color, null));
    }

    private static void safedk_PlayerView_configureEditModeLogo_1ea217f8c0644e11141a34b45e4f8c95(Resources p0, ImageView p1) {
        p1.setImageDrawable(p0.getDrawable(R.drawable.exo_edit_mode_logo));
        p1.setBackgroundColor(p0.getColor(R.color.exo_edit_mode_background_color));
    }

    private static void safedk_PlayerView_setResizeModeRaw_973423642b6fd8876962bde963f90348(AspectRatioFrameLayout p0, int p1) {
        p0.setResizeMode(p1);
    }

    private static void safedk_PlayerView_applyTextureViewRotation_30f312466dbe542b2775da55d6bf1dc2(TextureView p0, int p1) {
        float textureViewWidth = p0.getWidth();
        float textureViewHeight = p0.getHeight();
        if (textureViewWidth == 0.0f || textureViewHeight == 0.0f || p1 == 0) {
            p0.setTransform(null);
            return;
        }
        Matrix transformMatrix = new Matrix();
        float pivotX = textureViewWidth / 2.0f;
        float pivotY = textureViewHeight / 2.0f;
        transformMatrix.postRotate(p1, pivotX, pivotY);
        RectF originalTextureRect = new RectF(0.0f, 0.0f, textureViewWidth, textureViewHeight);
        RectF rotatedTextureRect = new RectF();
        transformMatrix.mapRect(rotatedTextureRect, originalTextureRect);
        transformMatrix.postScale(textureViewWidth / rotatedTextureRect.width(), textureViewHeight / rotatedTextureRect.height(), pivotX, pivotY);
        p0.setTransform(transformMatrix);
    }

    @SuppressLint({"InlinedApi"})
    private boolean safedk_PlayerView_isDpadKey_1e073fc3a5afb3b7d7490a151c63ac11(int p0) {
        return p0 == 19 || p0 == 270 || p0 == 22 || p0 == 271 || p0 == 20 || p0 == 269 || p0 == 21 || p0 == 268 || p0 == 23;
    }

    private final class ComponentListener extends Player.DefaultEventListener implements TextOutput, VideoListener, View.OnLayoutChangeListener {
        private ComponentListener() {
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        public void onCues(List<Cue> cues) {
            if (PlayerView.access$100(PlayerView.this) != null) {
                PlayerView.access$100(PlayerView.this).onCues(cues);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoListener
        public void onVideoSizeChanged(int width, int height, int unappliedRotationDegrees, float pixelWidthHeightRatio) {
            if (PlayerView.access$200(PlayerView.this) != null) {
                float videoAspectRatio = (height == 0 || width == 0) ? 1.0f : (width * pixelWidthHeightRatio) / height;
                if (PlayerView.access$300(PlayerView.this) instanceof TextureView) {
                    if (unappliedRotationDegrees == 90 || unappliedRotationDegrees == 270) {
                        videoAspectRatio = 1.0f / videoAspectRatio;
                    }
                    if (PlayerView.access$400(PlayerView.this) != 0) {
                        PlayerView.access$300(PlayerView.this).removeOnLayoutChangeListener(this);
                    }
                    PlayerView.access$402(PlayerView.this, unappliedRotationDegrees);
                    if (PlayerView.access$400(PlayerView.this) != 0) {
                        PlayerView.access$300(PlayerView.this).addOnLayoutChangeListener(this);
                    }
                    PlayerView.access$500((TextureView) PlayerView.access$300(PlayerView.this), PlayerView.access$400(PlayerView.this));
                }
                PlayerView.access$200(PlayerView.this).setAspectRatio(videoAspectRatio);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoListener
        public void onRenderedFirstFrame() {
            if (PlayerView.access$600(PlayerView.this) != null) {
                PlayerView.access$600(PlayerView.this).setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onTracksChanged(TrackGroupArray tracks, TrackSelectionArray selections) {
            PlayerView.access$700(PlayerView.this, false);
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
            PlayerView.access$800(PlayerView.this);
            PlayerView.access$900(PlayerView.this);
            if (PlayerView.access$1000(PlayerView.this) && PlayerView.access$1100(PlayerView.this)) {
                PlayerView.this.hideController();
            } else {
                PlayerView.access$1200(PlayerView.this, false);
            }
        }

        @Override // com.google.android.exoplayer2.Player.DefaultEventListener, com.google.android.exoplayer2.Player.EventListener
        public void onPositionDiscontinuity(int reason) {
            if (PlayerView.access$1000(PlayerView.this) && PlayerView.access$1100(PlayerView.this)) {
                PlayerView.this.hideController();
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            PlayerView.access$500((TextureView) view, PlayerView.access$400(PlayerView.this));
        }
    }
}
