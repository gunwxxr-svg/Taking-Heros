package com.avocarrot.sdk.nativead.vast;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.avocarrot.sdk.nativead.R;
import com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener;
import com.avocarrot.sdk.utils.ContextUtils;
import com.avocarrot.sdk.vast.domain.VastModel;
import com.avocarrot.sdk.vast.player.VastPlayer;
import com.avocarrot.sdk.vast.player.VastPlayerState;
import com.avocarrot.sdk.vast.player.tracking.EventTracker;
import com.avocarrot.sdk.vast.player.ui.ActivityLifecycleCallbacksAdapter;
import com.avocarrot.sdk.vast.player.ui.BaseVastPlayerView;
import com.avocarrot.sdk.vast.player.ui.FrameLayoutParams;
import com.avocarrot.sdk.vast.player.ui.RelativeLayoutParams;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class NativeVastPlayerView extends BaseVastPlayerView<NativeAdVastPlayerViewListener> implements ButtonPanelView.OnReplayClickListener, ButtonPanelView.OnFullscreenClickListener, ButtonPanelView.OnSoundClickListener, View.OnClickListener, FullscreenCallback {

    @NonNull
    private final ButtonPanelView buttonPanelView;

    @NonNull
    private final FrameLayout container;

    @Nullable
    private NativeAdVastPlayerViewListener listener;

    @NonNull
    private final PlaybackState playbackState;

    @NonNull
    private final ProgressBar progressBar;

    @NonNull
    private final View videoSurface;

    protected NativeVastPlayerView(@NonNull Context context, @NonNull VastModel vastModel, @NonNull VastPlayer vastPlayer, @NonNull EventTracker tracker, @NonNull PlaybackState playbackState) {
        super(context, vastModel, vastPlayer, tracker);
        this.playbackState = playbackState;
        this.videoSurface = Build.VERSION.SDK_INT >= 24 ? new SurfaceView(context) : new TextureView(context);
        this.videoSurface.setId(R.id.avo_nativead_vast_surface_view);
        if (this.videoSurface instanceof SurfaceView) {
            vastPlayer.setSurfaceView((SurfaceView) this.videoSurface);
        } else {
            vastPlayer.setTextureView((TextureView) this.videoSurface);
        }
        this.container = new FrameLayout(context);
        addView(this.container, new RelativeLayoutParams().setHeight(-1).setWidth(-1).addRule(13).build());
        FrameLayout frameLayout = this.container;
        View view = this.videoSurface;
        FrameLayout.LayoutParams layoutParamsBuild = new FrameLayoutParams().setWidth(-1).setHeight(-1).setGravity(17).build();
        if (view != null) {
            frameLayout.addView(view, layoutParamsBuild);
        }
        this.progressBar = new ProgressBar(context);
        this.progressBar.setId(R.id.avo_nativead_vast_progress_view);
        addView(this.progressBar, new RelativeLayoutParams().setWidth(-2).setHeight(-2).addRule(13).build());
        this.buttonPanelView = new ButtonPanelView.Builder().setFullscreenClickListener(this).setReplayClickListener(this).setSoundClickListener(this).build(context);
        this.buttonPanelView.setId(R.id.avo_nativead_vast_button_panel_view);
        FrameLayout frameLayout2 = this.container;
        ButtonPanelView buttonPanelView = this.buttonPanelView;
        FrameLayout.LayoutParams layoutParamsBuild2 = new FrameLayoutParams().setWidth(-1).setHeight(-1).setGravity(80).build();
        if (buttonPanelView != null) {
            frameLayout2.addView(buttonPanelView, layoutParamsBuild2);
        }
        this.buttonPanelView.setVisibility(4);
    }

    public void setListener(@Nullable NativeAdVastPlayerViewListener listener) {
        this.listener = listener;
    }

    @Nullable
    protected Application.ActivityLifecycleCallbacks getLifecycleCallbacks() {
        return new LifecycleCallbacks();
    }

    private boolean isSoundOn() {
        return this.vastPlayer.getVolume() == 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFullscreen() {
        return ContextUtils.getActivity(getContext()) instanceof FullscreenActivity;
    }

    public void proceed(@NonNull VastPlayerState.Loading state) {
        this.progressBar.setVisibility(0);
        this.buttonPanelView.hide();
        this.videoSurface.setOnClickListener(null);
    }

    public void proceed(@NonNull VastPlayerState.Prepared state) {
        this.vastPlayer.seekTo(this.playbackState.position);
        this.vastPlayer.setVolume(this.playbackState.volume);
        this.videoSurface.setOnClickListener(this);
        super.proceed(state);
    }

    public void proceed(@NonNull VastPlayerState.Playing state) {
        super.proceed(state);
        this.progressBar.setVisibility(8);
        this.buttonPanelView.playing(isSoundOn(), isFullscreen());
        if (this.listener != null) {
            this.listener.onStarted();
        }
    }

    public void proceed(@NonNull VastPlayerState.Completed state) {
        super.proceed(state);
        this.buttonPanelView.completed(isSoundOn());
        if (this.listener != null) {
            this.listener.onCompleted();
        }
    }

    public void proceed(@NonNull VastPlayerState.Error state) {
        super.proceed(state);
        if (this.listener != null) {
            this.listener.onError();
        }
    }

    protected int getBaseWidth() {
        return isFullscreen() ? super.getBaseWidth() : this.videoSurface.getWidth();
    }

    protected int getBaseHeight() {
        return isFullscreen() ? super.getBaseHeight() : this.videoSurface.getHeight();
    }

    protected void onAdjustVideoSurfaceSize(int newWidth, int newHeight) {
        this.container.setLayoutParams(new RelativeLayoutParams().setHeight(Integer.valueOf(newHeight)).setWidth(Integer.valueOf(newWidth)).addRule(13).build());
    }

    @Override // com.avocarrot.sdk.nativead.vast.ButtonPanelView.OnSoundClickListener
    public void onSoundOnClicked() {
        this.vastPlayer.setVolume(1.0f);
        this.buttonPanelView.adjustSoundButton(isSoundOn());
    }

    @Override // com.avocarrot.sdk.nativead.vast.ButtonPanelView.OnSoundClickListener
    public void onSoundOffClicked() {
        this.vastPlayer.setVolume(0.0f);
        this.buttonPanelView.adjustSoundButton(isSoundOn());
    }

    @Override // com.avocarrot.sdk.nativead.vast.ButtonPanelView.OnFullscreenClickListener
    public void onFullscreenOnClicked() {
        Activity activity;
        VastModel vastModel = getVastModel();
        if (vastModel != null && (activity = ContextUtils.getActivity(getContext())) != null) {
            FullscreenState.getInstance().setIn(new FullscreenState.In.Builder().build(vastModel));
            FullscreenActivity.start(activity, this.vastPlayer.getCurrentPosition(), this.vastPlayer.getVolume(), this);
        }
    }

    @Override // com.avocarrot.sdk.nativead.vast.ButtonPanelView.OnFullscreenClickListener
    public void onFullscreenOffClicked() {
        Activity activity;
        if (isFullscreen() && (activity = ContextUtils.getActivity(getContext())) != null) {
            activity.finish();
        }
    }

    @Override // com.avocarrot.sdk.nativead.vast.ButtonPanelView.OnReplayClickListener
    public void onReplayClicked() {
        this.vastPlayer.replay();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.buttonPanelView.show();
    }

    @Override // com.avocarrot.sdk.nativead.vast.FullscreenCallback
    public void onClick() {
        if (this.listener != null) {
            this.listener.onClick();
        }
    }

    @Override // com.avocarrot.sdk.nativead.vast.FullscreenCallback
    public void onCompleted() {
        if (this.listener != null) {
            this.listener.onCompleted();
        }
    }

    @Override // com.avocarrot.sdk.nativead.vast.FullscreenCallback
    public void onStarted() {
        if (this.listener != null) {
            this.listener.onStarted();
        }
    }

    @Override // com.avocarrot.sdk.nativead.vast.FullscreenCallback
    public void onError() {
        if (this.listener != null) {
            this.listener.onError();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class LifecycleCallbacks extends ActivityLifecycleCallbacksAdapter {
        private LifecycleCallbacks() {
        }

        public void onActivityResumed(@NonNull Activity activity) {
            FullscreenState.Out outState;
            if (!NativeVastPlayerView.this.isFullscreen() && (outState = FullscreenState.getInstance().getOut()) != null) {
                NativeVastPlayerView.this.vastPlayer.seekTo(outState.position);
                NativeVastPlayerView.this.vastPlayer.setVolume(outState.volume);
                FullscreenState.getInstance().setOut(null);
            }
            NativeVastPlayerView.this.vastPlayer.start();
        }

        public void onActivityPaused(@NonNull Activity activity) {
            NativeVastPlayerView.this.vastPlayer.pause();
            if (NativeVastPlayerView.this.isFullscreen()) {
                FullscreenState.getInstance().setOut(new FullscreenState.Out.Builder().build(NativeVastPlayerView.this.vastPlayer));
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Builder extends BaseVastPlayerView.Builder<Builder, NativeVastPlayerView> {

        @NonNull
        private static final PlaybackState DEFAULT_PLAYBACK_STATE = null;

        @Nullable
        private PlaybackState playbackState;

        static {
            Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/vast/NativeVastPlayerView$Builder;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.avocarrot")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/vast/NativeVastPlayerView$Builder;-><clinit>()V");
                safedk_NativeVastPlayerView$Builder_clinit_b385b2dcba7a4370784bb252c0d1be71();
                startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/vast/NativeVastPlayerView$Builder;-><clinit>()V");
            }
        }

        static void safedk_NativeVastPlayerView$Builder_clinit_b385b2dcba7a4370784bb252c0d1be71() {
            DEFAULT_PLAYBACK_STATE = new PlaybackState(0L, 0.0f);
        }

        @NonNull
        public Builder setPlaybackState(@Nullable PlaybackState playbackState) {
            this.playbackState = playbackState;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @NonNull
        /* JADX INFO: renamed from: self, reason: merged with bridge method [inline-methods] */
        public Builder m21self() {
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Nullable
        /* JADX INFO: renamed from: create, reason: merged with bridge method [inline-methods] */
        public NativeVastPlayerView m20create(@NonNull Context context, @NonNull VastModel vastModel, @NonNull VastPlayer vastPlayer, @NonNull EventTracker tracker) {
            NativeVastPlayerView nativeVastPlayerView = new NativeVastPlayerView(context, vastModel, vastPlayer, tracker, this.playbackState == null ? DEFAULT_PLAYBACK_STATE : this.playbackState);
            nativeVastPlayerView.setId(R.id.avo_nativead_vast_player_view);
            nativeVastPlayerView.setBackgroundColor(0);
            return nativeVastPlayerView;
        }
    }
}
