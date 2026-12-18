package com.google.android.bee7.repackaged.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public class DummyTrackRenderer extends TrackRenderer {
    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected int doPrepare(long positionUs) throws ExoPlaybackException {
        return -1;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected boolean isEnded() {
        throw new IllegalStateException();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected boolean isReady() {
        throw new IllegalStateException();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected void seekTo(long positionUs) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected void doSomeWork(long positionUs, long elapsedRealtimeUs) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected long getDurationUs() {
        throw new IllegalStateException();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected long getBufferedPositionUs() {
        throw new IllegalStateException();
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected long getCurrentPositionUs() {
        throw new IllegalStateException();
    }
}
