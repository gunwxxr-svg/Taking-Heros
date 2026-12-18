package com.mopub.nativeads;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.VideoView;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.mopub.common.Constants;
import com.mopub.common.Preconditions;
import com.mopub.common.UrlAction;
import com.mopub.common.UrlHandler;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.mobileads.BaseVideoViewController;
import com.mopub.mobileads.VastVideoConfig;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class NativeVideoViewController extends BaseVideoViewController implements TextureView.SurfaceTextureListener, NativeVideoController.Listener, AudioManager.OnAudioFocusChangeListener {

    @Nullable
    private Bitmap mCachedVideoFrame;
    private boolean mEnded;
    private boolean mError;

    @NonNull
    private final NativeFullScreenVideoView mFullScreenVideoView;
    private int mLatestVideoControllerState;

    @NonNull
    private final NativeVideoController mNativeVideoController;

    @NonNull
    private VastVideoConfig mVastVideoConfig;

    @NonNull
    private VideoState mVideoState;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    static final class VideoState {
        private static final /* synthetic */ VideoState[] $VALUES = null;
        public static final VideoState BUFFERING = null;
        public static final VideoState ENDED = null;
        public static final VideoState FAILED_LOAD = null;
        public static final VideoState LOADING = null;
        public static final VideoState NONE = null;
        public static final VideoState PAUSED = null;
        public static final VideoState PLAYING = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeVideoViewController$VideoState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeVideoViewController$VideoState;-><clinit>()V");
            safedk_NativeVideoViewController$VideoState_clinit_80c758c3883e013b5b37e2e167bc2931();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeVideoViewController$VideoState;-><clinit>()V");
        }

        private VideoState(String str, int i) {
            super(str, i);
        }

        static void safedk_NativeVideoViewController$VideoState_clinit_80c758c3883e013b5b37e2e167bc2931() {
            NONE = new VideoState(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0);
            LOADING = new VideoState("LOADING", 1);
            BUFFERING = new VideoState("BUFFERING", 2);
            PAUSED = new VideoState("PAUSED", 3);
            PLAYING = new VideoState("PLAYING", 4);
            ENDED = new VideoState("ENDED", 5);
            FAILED_LOAD = new VideoState("FAILED_LOAD", 6);
            $VALUES = new VideoState[]{NONE, LOADING, BUFFERING, PAUSED, PLAYING, ENDED, FAILED_LOAD};
        }

        public static VideoState valueOf(String name) {
            return (VideoState) Enum.valueOf(VideoState.class, name);
        }

        public static VideoState[] values() {
            return (VideoState[]) $VALUES.clone();
        }
    }

    public NativeVideoViewController(@NonNull Context context, @NonNull Bundle intentExtras, @NonNull Bundle savedInstanceState, @NonNull BaseVideoViewController.BaseVideoViewControllerListener baseVideoViewControllerListener) {
        this(context, intentExtras, savedInstanceState, baseVideoViewControllerListener, new NativeFullScreenVideoView(context, context.getResources().getConfiguration().orientation, ((VastVideoConfig) intentExtras.get(Constants.NATIVE_VAST_VIDEO_CONFIG)).getCustomCtaText()));
    }

    @VisibleForTesting
    NativeVideoViewController(@NonNull Context context, @NonNull Bundle intentExtras, @NonNull Bundle savedInstanceState, @NonNull BaseVideoViewController.BaseVideoViewControllerListener baseVideoViewControllerListener, @NonNull NativeFullScreenVideoView fullScreenVideoView) {
        super(context, null, baseVideoViewControllerListener);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(intentExtras);
        Preconditions.checkNotNull(baseVideoViewControllerListener);
        Preconditions.checkNotNull(fullScreenVideoView);
        this.mVideoState = VideoState.NONE;
        this.mVastVideoConfig = (VastVideoConfig) intentExtras.get(Constants.NATIVE_VAST_VIDEO_CONFIG);
        this.mFullScreenVideoView = fullScreenVideoView;
        long videoId = ((Long) intentExtras.get(Constants.NATIVE_VIDEO_ID)).longValue();
        this.mNativeVideoController = NativeVideoController.getForId(videoId);
        Preconditions.checkNotNull(this.mVastVideoConfig);
        Preconditions.checkNotNull(this.mNativeVideoController);
    }

    @Override // com.mopub.mobileads.BaseVideoViewController
    protected VideoView getVideoView() {
        return null;
    }

    @Override // com.mopub.mobileads.BaseVideoViewController
    protected void onCreate() {
        this.mFullScreenVideoView.setSurfaceTextureListener(this);
        this.mFullScreenVideoView.setMode(NativeFullScreenVideoView.Mode.LOADING);
        this.mFullScreenVideoView.setPlayControlClickListener(new View.OnClickListener() { // from class: com.mopub.nativeads.NativeVideoViewController.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (NativeVideoViewController.this.mEnded) {
                    NativeVideoViewController.this.mEnded = false;
                    NativeVideoViewController.this.mFullScreenVideoView.resetProgress();
                    NativeVideoViewController.this.mNativeVideoController.seekTo(0L);
                }
                NativeVideoViewController.this.applyState(VideoState.PLAYING);
            }
        });
        this.mFullScreenVideoView.setCloseControlListener(new View.OnClickListener() { // from class: com.mopub.nativeads.NativeVideoViewController.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                NativeVideoViewController.this.applyState(VideoState.PAUSED, true);
                NativeVideoViewController.this.getBaseVideoViewControllerListener().onFinish();
            }
        });
        this.mFullScreenVideoView.setCtaClickListener(new View.OnClickListener() { // from class: com.mopub.nativeads.NativeVideoViewController.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                NativeVideoViewController.this.mNativeVideoController.setPlayWhenReady(false);
                NativeVideoViewController.this.mCachedVideoFrame = NativeVideoViewController.this.mFullScreenVideoView.getTextureView().getBitmap();
                NativeVideoViewController.this.mNativeVideoController.handleCtaClick((Activity) NativeVideoViewController.this.getContext());
            }
        });
        this.mFullScreenVideoView.setPrivacyInformationClickListener(new View.OnClickListener() { // from class: com.mopub.nativeads.NativeVideoViewController.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                NativeVideoViewController.this.mNativeVideoController.setPlayWhenReady(false);
                NativeVideoViewController.this.mCachedVideoFrame = NativeVideoViewController.this.mFullScreenVideoView.getTextureView().getBitmap();
                new UrlHandler.Builder().withSupportedUrlActions(UrlAction.OPEN_IN_APP_BROWSER, new UrlAction[0]).build().handleUrl(NativeVideoViewController.this.getContext(), "https://www.mopub.com/optout/");
            }
        });
        ViewGroup.LayoutParams adViewLayout = new ViewGroup.LayoutParams(-1, -1);
        this.mFullScreenVideoView.setLayoutParams(adViewLayout);
        getBaseVideoViewControllerListener().onSetContentView(this.mFullScreenVideoView);
        this.mNativeVideoController.setProgressListener(new NativeVideoController.NativeVideoProgressRunnable.ProgressListener() { // from class: com.mopub.nativeads.NativeVideoViewController.5
            @Override // com.mopub.nativeads.NativeVideoController.NativeVideoProgressRunnable.ProgressListener
            public void updateProgress(int progressTenthPercent) {
                NativeVideoViewController.this.mFullScreenVideoView.updateProgress(progressTenthPercent);
            }
        });
    }

    @Override // com.mopub.mobileads.BaseVideoViewController
    protected void onResume() {
        if (this.mCachedVideoFrame != null) {
            this.mFullScreenVideoView.setCachedVideoFrame(this.mCachedVideoFrame);
        }
        this.mNativeVideoController.prepare(this);
        this.mNativeVideoController.setListener(this);
        this.mNativeVideoController.setOnAudioFocusChangeListener(this);
    }

    @Override // com.mopub.mobileads.BaseVideoViewController
    protected void onPause() {
    }

    @Override // com.mopub.mobileads.BaseVideoViewController
    protected void onDestroy() {
    }

    @Override // com.mopub.mobileads.BaseVideoViewController
    protected void onSaveInstanceState(@NonNull Bundle outState) {
    }

    @Override // com.mopub.mobileads.BaseVideoViewController
    protected void onConfigurationChanged(Configuration configuration) {
        this.mFullScreenVideoView.setOrientation(configuration.orientation);
    }

    @Override // com.mopub.mobileads.BaseVideoViewController
    protected void onBackPressed() {
        applyState(VideoState.PAUSED, true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
        this.mNativeVideoController.setTextureView(this.mFullScreenVideoView.getTextureView());
        if (!this.mEnded) {
            this.mNativeVideoController.seekTo(this.mNativeVideoController.getCurrentPosition());
        }
        this.mNativeVideoController.setPlayWhenReady(!this.mEnded);
        long currentPosition = this.mNativeVideoController.getCurrentPosition();
        long duration = this.mNativeVideoController.getDuration();
        long remaining = duration - currentPosition;
        if (remaining < 750) {
            this.mEnded = true;
            maybeChangeState();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        this.mNativeVideoController.release(this);
        applyState(VideoState.PAUSED);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
    }

    @Override // com.mopub.nativeads.NativeVideoController.Listener
    public void onStateChanged(boolean playWhenReady, int playbackState) {
        this.mLatestVideoControllerState = playbackState;
        maybeChangeState();
    }

    @Override // com.mopub.nativeads.NativeVideoController.Listener
    public void onError(Exception e) {
        MoPubLog.w("Error playing back video.", e);
        this.mError = true;
        maybeChangeState();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int focusChange) {
        if (focusChange == -1 || focusChange == -2) {
            applyState(VideoState.PAUSED);
            return;
        }
        if (focusChange == -3) {
            this.mNativeVideoController.setAudioVolume(0.3f);
        } else if (focusChange == 1) {
            this.mNativeVideoController.setAudioVolume(1.0f);
            maybeChangeState();
        }
    }

    private void maybeChangeState() {
        VideoState newState = this.mVideoState;
        if (this.mError) {
            newState = VideoState.FAILED_LOAD;
        } else if (this.mEnded) {
            newState = VideoState.ENDED;
        } else if (this.mLatestVideoControllerState == 2 || this.mLatestVideoControllerState == 1) {
            newState = VideoState.LOADING;
        } else if (this.mLatestVideoControllerState == 3) {
            newState = VideoState.BUFFERING;
        } else if (this.mLatestVideoControllerState == 4) {
            newState = VideoState.PLAYING;
        } else if (this.mLatestVideoControllerState == 5 || this.mLatestVideoControllerState == 6) {
            newState = VideoState.ENDED;
        }
        applyState(newState);
    }

    @VisibleForTesting
    void applyState(@NonNull VideoState videoState) {
        applyState(videoState, false);
    }

    @VisibleForTesting
    void applyState(@NonNull VideoState videoState, boolean transitionToInline) {
        Preconditions.checkNotNull(videoState);
        if (this.mVideoState != videoState) {
            switch (AnonymousClass6.$SwitchMap$com$mopub$nativeads$NativeVideoViewController$VideoState[videoState.ordinal()]) {
                case 1:
                    this.mNativeVideoController.setPlayWhenReady(false);
                    this.mNativeVideoController.setAudioEnabled(false);
                    this.mNativeVideoController.setAppAudioEnabled(false);
                    this.mFullScreenVideoView.setMode(NativeFullScreenVideoView.Mode.LOADING);
                    this.mVastVideoConfig.handleError(getContext(), null, 0);
                    break;
                case 2:
                case 3:
                    this.mNativeVideoController.setPlayWhenReady(true);
                    this.mFullScreenVideoView.setMode(NativeFullScreenVideoView.Mode.LOADING);
                    break;
                case 4:
                    this.mNativeVideoController.setPlayWhenReady(true);
                    this.mNativeVideoController.setAudioEnabled(true);
                    this.mNativeVideoController.setAppAudioEnabled(true);
                    this.mFullScreenVideoView.setMode(NativeFullScreenVideoView.Mode.PLAYING);
                    break;
                case 5:
                    if (!transitionToInline) {
                        this.mNativeVideoController.setAppAudioEnabled(false);
                    }
                    this.mNativeVideoController.setPlayWhenReady(false);
                    this.mFullScreenVideoView.setMode(NativeFullScreenVideoView.Mode.PAUSED);
                    break;
                case 6:
                    this.mEnded = true;
                    this.mNativeVideoController.setAppAudioEnabled(false);
                    this.mFullScreenVideoView.updateProgress(1000);
                    this.mFullScreenVideoView.setMode(NativeFullScreenVideoView.Mode.FINISHED);
                    this.mVastVideoConfig.handleComplete(getContext(), 0);
                    break;
            }
            this.mVideoState = videoState;
        }
    }

    /* JADX INFO: renamed from: com.mopub.nativeads.NativeVideoViewController$6, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$nativeads$NativeVideoViewController$VideoState = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeVideoViewController$6;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeVideoViewController$6;-><clinit>()V");
                safedk_NativeVideoViewController$6_clinit_cc7da4d29de82a2ccfed6bfb3b570fde();
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeVideoViewController$6;-><clinit>()V");
            }
        }

        static void safedk_NativeVideoViewController$6_clinit_cc7da4d29de82a2ccfed6bfb3b570fde() {
            $SwitchMap$com$mopub$nativeads$NativeVideoViewController$VideoState = new int[VideoState.values().length];
            try {
                $SwitchMap$com$mopub$nativeads$NativeVideoViewController$VideoState[VideoState.FAILED_LOAD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$NativeVideoViewController$VideoState[VideoState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$NativeVideoViewController$VideoState[VideoState.BUFFERING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$NativeVideoViewController$VideoState[VideoState.PLAYING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$NativeVideoViewController$VideoState[VideoState.PAUSED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$NativeVideoViewController$VideoState[VideoState.ENDED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    @VisibleForTesting
    @Deprecated
    NativeFullScreenVideoView getNativeFullScreenVideoView() {
        return this.mFullScreenVideoView;
    }

    @VisibleForTesting
    @Deprecated
    VideoState getVideoState() {
        return this.mVideoState;
    }
}
