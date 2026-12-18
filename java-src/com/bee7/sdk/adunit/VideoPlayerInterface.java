package com.bee7.sdk.adunit;

import com.bee7.sdk.common.NonObfuscatable;

/* JADX INFO: loaded from: classes3.dex */
public interface VideoPlayerInterface extends NonObfuscatable {
    long getCurrentProgress();

    int getProgress();

    void hideMediaController();

    boolean isFinishedPlaying();

    boolean isVideoAtEnd();

    boolean isVideoMuted();

    boolean isVideoPlaying();

    void onDestroy();

    void onPause();

    void onResume();

    void pauseVideo();

    boolean replayVideo();

    void resumeVideo();

    void seekToVideonEnd(long j);

    void showMediaController();

    void showVideo();

    void stopVideo();

    boolean toggleSound(boolean z);
}
