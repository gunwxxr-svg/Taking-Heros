package com.hyprmx.android.sdk.videoplayer;

import com.hyprmx.android.sdk.BasePresenter;
import com.hyprmx.android.sdk.BaseView;

/* JADX INFO: loaded from: classes.dex */
public class VideoPlayerContract {

    /* JADX INFO: loaded from: classes3.dex */
    interface a extends BasePresenter {
        void finishVideo();

        void pauseVideo();

        void playVideo(int i);

        void toggleVideoControllerVisibility(int i);
    }

    /* JADX INFO: loaded from: classes3.dex */
    interface b extends BaseView<a> {
        void exitVideoPlayer();

        void pauseVideoPlayer();

        void setVideoControllerInvisible();

        void setVideoControllerVisible();

        void startVideoPlayer(int i);

        void updateCountDownTimer();
    }
}
