package com.google.android.bee7.repackaged.exoplayer;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
final class ExoPlayerImpl implements ExoPlayer {
    private static final String TAG = "ExoPlayerImpl";
    private final Handler eventHandler;
    private final ExoPlayerImplInternal internalPlayer;
    private final CopyOnWriteArraySet<ExoPlayer.Listener> listeners;
    private int pendingPlayWhenReadyAcks;
    private boolean playWhenReady;
    private int playbackState;
    private final boolean[] rendererEnabledFlags;

    @SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(int rendererCount, int minBufferMs, int minRebufferMs) {
        Log.i(TAG, "Init 1.3.3");
        this.playWhenReady = false;
        this.playbackState = 1;
        this.listeners = new CopyOnWriteArraySet<>();
        this.rendererEnabledFlags = new boolean[rendererCount];
        for (int i = 0; i < this.rendererEnabledFlags.length; i++) {
            this.rendererEnabledFlags[i] = true;
        }
        this.eventHandler = new Handler() { // from class: com.google.android.bee7.repackaged.exoplayer.ExoPlayerImpl.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                ExoPlayerImpl.this.handleEvent(msg);
            }
        };
        this.internalPlayer = new ExoPlayerImplInternal(this.eventHandler, this.playWhenReady, this.rendererEnabledFlags, minBufferMs, minRebufferMs);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public Looper getPlaybackLooper() {
        return this.internalPlayer.getPlaybackLooper();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public void addListener(ExoPlayer.Listener listener) {
        this.listeners.add(listener);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public int getPlaybackState() {
        return this.playbackState;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public void prepare(TrackRenderer... renderers) {
        this.internalPlayer.prepare(renderers);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public void setRendererEnabled(int index, boolean enabled) {
        if (this.rendererEnabledFlags[index] != enabled) {
            this.rendererEnabledFlags[index] = enabled;
            this.internalPlayer.setRendererEnabled(index, enabled);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public boolean getRendererEnabled(int index) {
        return this.rendererEnabledFlags[index];
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public void setPlayWhenReady(boolean playWhenReady) {
        if (this.playWhenReady != playWhenReady) {
            this.playWhenReady = playWhenReady;
            this.pendingPlayWhenReadyAcks++;
            this.internalPlayer.setPlayWhenReady(playWhenReady);
            for (ExoPlayer.Listener listener : this.listeners) {
                listener.onPlayerStateChanged(playWhenReady, this.playbackState);
            }
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public boolean getPlayWhenReady() {
        return this.playWhenReady;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public boolean isPlayWhenReadyCommitted() {
        return this.pendingPlayWhenReadyAcks == 0;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public void seekTo(long positionMs) {
        this.internalPlayer.seekTo(positionMs);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public void stop() {
        this.internalPlayer.stop();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public void release() {
        this.internalPlayer.release();
        this.eventHandler.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public void sendMessage(ExoPlayer.ExoPlayerComponent target, int messageType, Object message) {
        this.internalPlayer.sendMessage(target, messageType, message);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public void blockingSendMessage(ExoPlayer.ExoPlayerComponent target, int messageType, Object message) {
        this.internalPlayer.blockingSendMessage(target, messageType, message);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public long getDuration() {
        return this.internalPlayer.getDuration();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public long getCurrentPosition() {
        return this.internalPlayer.getCurrentPosition();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public long getBufferedPosition() {
        return this.internalPlayer.getBufferedPosition();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.ExoPlayer
    public int getBufferedPercentage() {
        long bufferedPosition = getBufferedPosition();
        long duration = getDuration();
        if (bufferedPosition == -1 || duration == -1) {
            return 0;
        }
        return (int) (duration != 0 ? (100 * bufferedPosition) / duration : 100L);
    }

    void handleEvent(Message msg) {
        switch (msg.what) {
            case 1:
                this.playbackState = msg.arg1;
                for (ExoPlayer.Listener listener : this.listeners) {
                    listener.onPlayerStateChanged(this.playWhenReady, this.playbackState);
                }
                break;
            case 2:
                this.pendingPlayWhenReadyAcks--;
                if (this.pendingPlayWhenReadyAcks == 0) {
                    for (ExoPlayer.Listener listener2 : this.listeners) {
                        listener2.onPlayWhenReadyCommitted();
                    }
                }
                break;
            case 3:
                ExoPlaybackException exception = (ExoPlaybackException) msg.obj;
                for (ExoPlayer.Listener listener3 : this.listeners) {
                    listener3.onPlayerError(exception);
                }
                break;
        }
    }
}
