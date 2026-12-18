package com.google.android.bee7.repackaged.exoplayer;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
class MediaClock {
    private long deltaUs;
    private long positionUs;
    private boolean started;

    MediaClock() {
    }

    public void start() {
        if (!this.started) {
            this.started = true;
            this.deltaUs = elapsedRealtimeMinus(this.positionUs);
        }
    }

    public void stop() {
        if (this.started) {
            this.positionUs = elapsedRealtimeMinus(this.deltaUs);
            this.started = false;
        }
    }

    public void setPositionUs(long timeUs) {
        this.positionUs = timeUs;
        this.deltaUs = elapsedRealtimeMinus(timeUs);
    }

    public long getPositionUs() {
        return this.started ? elapsedRealtimeMinus(this.deltaUs) : this.positionUs;
    }

    private long elapsedRealtimeMinus(long toSubtractUs) {
        return (SystemClock.elapsedRealtime() * 1000) - toSubtractUs;
    }
}
