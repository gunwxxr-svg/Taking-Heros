package com.applovin.impl.adview;

import android.media.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class bt implements MediaPlayer.OnPreparedListener {
    final /* synthetic */ az a;

    bt(az azVar) {
        this.a = azVar;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.a.E = new WeakReference(mediaPlayer);
        int i = this.a.i() ? 0 : 1;
        mediaPlayer.setVolume(i, i);
        int videoWidth = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.a.computedLengthSeconds = (int) TimeUnit.MILLISECONDS.toSeconds(mediaPlayer.getDuration());
        this.a.videoView.setVideoSize(videoWidth, videoHeight);
        if (this.a.videoView instanceof AppLovinVideoView) {
            mediaPlayer.setDisplay(((AppLovinVideoView) this.a.videoView).getHolder());
        }
        mediaPlayer.setOnErrorListener(new bu(this));
        if (this.a.s == 0) {
            this.a.q();
            this.a.k();
            this.a.v();
            this.a.u();
            this.a.playVideo();
            this.a.F();
        }
    }
}
