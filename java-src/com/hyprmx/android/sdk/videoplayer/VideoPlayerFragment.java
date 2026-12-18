package com.hyprmx.android.sdk.videoplayer;

import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.hyprmx.android.sdk.graphics.HyprMXCloseButton;
import com.hyprmx.android.sdk.graphics.HyprMXVideoController;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class VideoPlayerFragment extends Fragment implements VideoPlayerContract.b {
    private static final int a = 0;
    private VideoPlayerContract.a b;
    private VideoView c;
    private HyprMXCloseButton d;
    private HyprMXVideoController e;
    private String f;
    private int g;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;-><clinit>()V");
            safedk_VideoPlayerFragment_clinit_e2175d1d7ac31c669d42025bd2bf937b();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoPlayerFragment() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;-><init>()V");
    }

    static /* synthetic */ HyprMXVideoController a(VideoPlayerFragment videoPlayerFragment) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->a(Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;)Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (HyprMXVideoController) DexBridge.generateEmptyObject("Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->a(Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;)Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;");
        HyprMXVideoController hyprMXVideoControllerSafedk_VideoPlayerFragment_a_e64693c45db4e2434a5656e5617151e1 = safedk_VideoPlayerFragment_a_e64693c45db4e2434a5656e5617151e1(videoPlayerFragment);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->a(Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;)Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;");
        return hyprMXVideoControllerSafedk_VideoPlayerFragment_a_e64693c45db4e2434a5656e5617151e1;
    }

    static /* synthetic */ VideoPlayerContract.a b(VideoPlayerFragment videoPlayerFragment) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->b(Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;)Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerContract$a;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->b(Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;)Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerContract$a;");
        VideoPlayerContract.a aVarSafedk_VideoPlayerFragment_b_ae0f55c6f808a65d0badea36104b8580 = safedk_VideoPlayerFragment_b_ae0f55c6f808a65d0badea36104b8580(videoPlayerFragment);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->b(Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;)Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerContract$a;");
        return aVarSafedk_VideoPlayerFragment_b_ae0f55c6f808a65d0badea36104b8580;
    }

    public static VideoPlayerFragment newInstance(String url) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->newInstance(Ljava/lang/String;)Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (VideoPlayerFragment) DexBridge.generateEmptyObject("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->newInstance(Ljava/lang/String;)Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;");
        VideoPlayerFragment videoPlayerFragmentSafedk_VideoPlayerFragment_newInstance_283354a2f43e0739beac6b1fb9716542 = safedk_VideoPlayerFragment_newInstance_283354a2f43e0739beac6b1fb9716542(url);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->newInstance(Ljava/lang/String;)Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;");
        return videoPlayerFragmentSafedk_VideoPlayerFragment_newInstance_283354a2f43e0739beac6b1fb9716542;
    }

    @Override // com.hyprmx.android.sdk.videoplayer.VideoPlayerContract.b
    public void exitVideoPlayer() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->exitVideoPlayer()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->exitVideoPlayer()V");
            safedk_VideoPlayerFragment_exitVideoPlayer_0501d846614e5315ec09a33b03044693();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->exitVideoPlayer()V");
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onActivityCreated(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onActivityCreated(savedInstanceState);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onActivityCreated(Landroid/os/Bundle;)V");
        safedk_VideoPlayerFragment_onActivityCreated_9d3e04b72a2b4d1f81d32d8dc428e6f8(savedInstanceState);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onActivityCreated(Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onConfigurationChanged(newConfig);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_VideoPlayerFragment_onConfigurationChanged_f5b6c6070a43b472e28af21b518e0f3e(newConfig);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onCreate(savedInstanceState);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onCreate(Landroid/os/Bundle;)V");
        safedk_VideoPlayerFragment_onCreate_15e25ade1ed9d1afd404b982d3d147f1(savedInstanceState);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onCreate(Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            View view = new View(getActivity());
            view.setVisibility(8);
            return view;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        View viewSafedk_VideoPlayerFragment_onCreateView_49901974283f09a0cf9cb2c2142f13a5 = safedk_VideoPlayerFragment_onCreateView_49901974283f09a0cf9cb2c2142f13a5(inflater, container, savedInstanceState);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        return viewSafedk_VideoPlayerFragment_onCreateView_49901974283f09a0cf9cb2c2142f13a5;
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onPause()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onPause();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onPause()V");
        safedk_VideoPlayerFragment_onPause_d1f6e8a0f5bb618f69f023f494d4adb0();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onPause()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onResume()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onResume();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onResume()V");
        safedk_VideoPlayerFragment_onResume_e98967bcefa0bb44aa84737eadbf366e();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onResume()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onViewCreated(view, savedInstanceState);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V");
        safedk_VideoPlayerFragment_onViewCreated_694325299c1e18a2af9bd0bb2961c55e(view, savedInstanceState);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V");
    }

    @Override // com.hyprmx.android.sdk.videoplayer.VideoPlayerContract.b
    public void pauseVideoPlayer() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->pauseVideoPlayer()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->pauseVideoPlayer()V");
            safedk_VideoPlayerFragment_pauseVideoPlayer_7053e7ac01c48ab70f4cd5684a44a09d();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->pauseVideoPlayer()V");
        }
    }

    /* JADX INFO: renamed from: setPresenter, reason: avoid collision after fix types in other method */
    public void setPresenter2(@NonNull VideoPlayerContract.a presenter) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setPresenter(Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerContract$a;)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setPresenter(Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerContract$a;)V");
            safedk_VideoPlayerFragment_setPresenter_436ab50140c38acf7d68139376da54c5(presenter);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setPresenter(Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerContract$a;)V");
        }
    }

    @Override // com.hyprmx.android.sdk.BaseView
    public /* bridge */ /* synthetic */ void setPresenter(@NonNull VideoPlayerContract.a aVar) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setPresenter(Ljava/lang/Object;)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setPresenter(Ljava/lang/Object;)V");
            safedk_VideoPlayerFragment_setPresenter_e7b18cfb9e4bdd03166f96425a2f4c6f(aVar);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setPresenter(Ljava/lang/Object;)V");
        }
    }

    @Override // com.hyprmx.android.sdk.videoplayer.VideoPlayerContract.b
    public void setVideoControllerInvisible() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setVideoControllerInvisible()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setVideoControllerInvisible()V");
            safedk_VideoPlayerFragment_setVideoControllerInvisible_8b86af975d00c2464bf210b11839ea47();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setVideoControllerInvisible()V");
        }
    }

    @Override // com.hyprmx.android.sdk.videoplayer.VideoPlayerContract.b
    public void setVideoControllerVisible() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setVideoControllerVisible()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setVideoControllerVisible()V");
            safedk_VideoPlayerFragment_setVideoControllerVisible_8d847518b2987802a8b7d3fc92fc50fd();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->setVideoControllerVisible()V");
        }
    }

    @Override // com.hyprmx.android.sdk.videoplayer.VideoPlayerContract.b
    public void startVideoPlayer(int seekPosition) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->startVideoPlayer(I)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->startVideoPlayer(I)V");
            safedk_VideoPlayerFragment_startVideoPlayer_8f846b5d6c801b03a2bb0b909b4c20ae(seekPosition);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->startVideoPlayer(I)V");
        }
    }

    @Override // com.hyprmx.android.sdk.videoplayer.VideoPlayerContract.b
    public void updateCountDownTimer() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->updateCountDownTimer()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->updateCountDownTimer()V");
            safedk_VideoPlayerFragment_updateCountDownTimer_fa3ccef708d21a3ef90bc8faf99f636e();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;->updateCountDownTimer()V");
        }
    }

    private VideoPlayerFragment(StartTimeStats p1) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/videoplayer/VideoPlayerFragment;-><init>()V")) {
        }
    }

    static HyprMXVideoController safedk_VideoPlayerFragment_a_e64693c45db4e2434a5656e5617151e1(VideoPlayerFragment p0) {
        return p0.e;
    }

    static VideoPlayerContract.a safedk_VideoPlayerFragment_b_ae0f55c6f808a65d0badea36104b8580(VideoPlayerFragment p0) {
        return p0.b;
    }

    public void safedk_VideoPlayerFragment_setPresenter_e7b18cfb9e4bdd03166f96425a2f4c6f(Object p0) {
        VideoPlayerContract.a aVar = (VideoPlayerContract.a) p0;
        if (this != null) {
            setPresenter2(aVar);
        }
    }

    static void safedk_VideoPlayerFragment_clinit_e2175d1d7ac31c669d42025bd2bf937b() {
        a = Utils.generateViewIdCompat();
    }

    public static VideoPlayerFragment safedk_VideoPlayerFragment_newInstance_283354a2f43e0739beac6b1fb9716542(String p0) {
        Bundle bundle = new Bundle();
        bundle.putString("URL", p0);
        VideoPlayerFragment videoPlayerFragment = new VideoPlayerFragment();
        if (videoPlayerFragment != null) {
            videoPlayerFragment.setArguments(bundle);
        }
        return videoPlayerFragment;
    }

    public void safedk_VideoPlayerFragment_onCreate_15e25ade1ed9d1afd404b982d3d147f1(Bundle p0) {
        if (this != null) {
            super.onCreate(p0);
        }
        this.f = getArguments().getString("URL");
    }

    public void safedk_VideoPlayerFragment_onConfigurationChanged_f5b6c6070a43b472e28af21b518e0f3e(Configuration p0) {
        if (this != null) {
            super.onConfigurationChanged(p0);
        }
        this.e.setLayoutParams(HyprMXVideoController.getVideoControllerLayout(getActivity()));
    }

    @Nullable
    public View safedk_VideoPlayerFragment_onCreateView_49901974283f09a0cf9cb2c2142f13a5(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.c = new VideoView(getContext().getApplicationContext());
        VideoView videoView = this.c;
        if (videoView != null) {
            relativeLayout.addView(videoView, layoutParams);
        }
        this.d = new HyprMXCloseButton(getContext().getApplicationContext(), true);
        HyprMXCloseButton hyprMXCloseButton = this.d;
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(10);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, HyprMXViewUtilities.convertDpToPixel(8, getContext()), HyprMXViewUtilities.convertDpToPixel(8, getContext()), 0);
        if (hyprMXCloseButton != null) {
            relativeLayout.addView(hyprMXCloseButton, layoutParams2);
        }
        this.e = new HyprMXVideoController(getContext().getApplicationContext(), false);
        this.e.setId(Utils.generateViewIdCompat());
        this.e.setVisibility(4);
        HyprMXVideoController hyprMXVideoController = this.e;
        RelativeLayout.LayoutParams videoControllerLayout = HyprMXVideoController.getVideoControllerLayout(getActivity());
        if (hyprMXVideoController != null) {
            relativeLayout.addView(hyprMXVideoController, videoControllerLayout);
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.videoplayer.VideoPlayerFragment.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View v) {
                VideoPlayerFragment.b(VideoPlayerFragment.this).toggleVideoControllerVisibility(VideoPlayerFragment.a(VideoPlayerFragment.this).getVisibility());
            }
        });
        return relativeLayout;
    }

    public void safedk_VideoPlayerFragment_onViewCreated_694325299c1e18a2af9bd0bb2961c55e(View p0, Bundle p1) {
        this.c.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.hyprmx.android.sdk.videoplayer.VideoPlayerFragment.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mp) {
                VideoPlayerFragment.b(VideoPlayerFragment.this).finishVideo();
            }
        });
        this.c.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.hyprmx.android.sdk.videoplayer.VideoPlayerFragment.3
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mp, int what, int extra) {
                VideoPlayerFragment.b(VideoPlayerFragment.this).finishVideo();
                return false;
            }
        });
        this.c.setVideoURI(Uri.parse(this.f));
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.videoplayer.VideoPlayerFragment.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View v) {
                VideoPlayerFragment.b(VideoPlayerFragment.this).finishVideo();
            }
        });
    }

    public void safedk_VideoPlayerFragment_onActivityCreated_9d3e04b72a2b4d1f81d32d8dc428e6f8(Bundle p0) {
        if (this != null) {
            super.onActivityCreated(p0);
        }
    }

    public void safedk_VideoPlayerFragment_onResume_e98967bcefa0bb44aa84737eadbf366e() {
        if (this != null) {
            super.onResume();
        }
        if (this.c != null && !this.c.isPlaying()) {
            this.b.playVideo(this.g);
        }
    }

    public void safedk_VideoPlayerFragment_onPause_d1f6e8a0f5bb618f69f023f494d4adb0() {
        if (this.c.isPlaying()) {
            this.b.pauseVideo();
            if (this == null) {
                return;
            }
        }
        super.onPause();
    }

    public void safedk_VideoPlayerFragment_startVideoPlayer_8f846b5d6c801b03a2bb0b909b4c20ae(int p0) {
        this.c.requestFocus();
        this.c.seekTo(p0);
        this.c.start();
    }

    public void safedk_VideoPlayerFragment_exitVideoPlayer_0501d846614e5315ec09a33b03044693() {
        getActivity().finish();
    }

    public void safedk_VideoPlayerFragment_pauseVideoPlayer_7053e7ac01c48ab70f4cd5684a44a09d() {
        this.g = this.c.getCurrentPosition();
        this.c.pause();
    }

    public void safedk_VideoPlayerFragment_updateCountDownTimer_fa3ccef708d21a3ef90bc8faf99f636e() {
        this.e.updateDurationWidget(this.c.getDuration() - this.c.getCurrentPosition());
    }

    public void safedk_VideoPlayerFragment_setVideoControllerInvisible_8b86af975d00c2464bf210b11839ea47() {
        this.e.setVisibility(4);
    }

    public void safedk_VideoPlayerFragment_setVideoControllerVisible_8d847518b2987802a8b7d3fc92fc50fd() {
        this.e.setVisibility(0);
    }

    public void safedk_VideoPlayerFragment_setPresenter_436ab50140c38acf7d68139376da54c5(VideoPlayerContract.a p0) {
        this.b = p0;
    }
}
