package com.hyprmx.android.sdk.videoplayer;

import android.os.Handler;
import com.hyprmx.android.sdk.utility.Utils;

/* JADX INFO: loaded from: classes5.dex */
public class VideoPlayerPresenter implements VideoPlayerContract.a {
    private VideoPlayerContract.b a;
    private Runnable b;
    private Handler c;
    private boolean d;
    private boolean e;

    public VideoPlayerPresenter(VideoPlayerContract.b videoPlayerView) {
        this.a = videoPlayerView;
        this.a.setPresenter(this);
        this.c = new Handler();
        Utils.assertRunningOnMainThread();
        this.b = new Runnable() { // from class: com.hyprmx.android.sdk.videoplayer.VideoPlayerPresenter.1
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayerPresenter.this.a.updateCountDownTimer();
                if (VideoPlayerPresenter.this.d) {
                    VideoPlayerPresenter.this.c.postDelayed(VideoPlayerPresenter.this.b, 200L);
                }
            }
        };
    }

    @Override // com.hyprmx.android.sdk.videoplayer.VideoPlayerContract.a
    public void playVideo(int seekPosition) {
        if (!this.e) {
            this.e = true;
            this.a.startVideoPlayer(seekPosition);
            Utils.assertRunningOnMainThread();
            if (this.d) {
                return;
            }
            this.d = true;
            this.b.run();
        }
    }

    @Override // com.hyprmx.android.sdk.videoplayer.VideoPlayerContract.a
    public void finishVideo() {
        a();
        this.a.exitVideoPlayer();
        this.e = false;
    }

    @Override // com.hyprmx.android.sdk.videoplayer.VideoPlayerContract.a
    public void pauseVideo() {
        this.a.pauseVideoPlayer();
        this.e = false;
        a();
    }

    @Override // com.hyprmx.android.sdk.videoplayer.VideoPlayerContract.a
    public void toggleVideoControllerVisibility(int visibility) {
        if (visibility == 0) {
            this.a.setVideoControllerInvisible();
        } else {
            this.a.setVideoControllerVisible();
        }
    }

    @Override // com.hyprmx.android.sdk.BasePresenter
    public void start() {
        playVideo(0);
    }

    private void a() {
        Utils.assertRunningOnMainThread();
        if (this.d) {
            this.d = false;
            this.c.removeCallbacks(this.b);
        }
    }
}
