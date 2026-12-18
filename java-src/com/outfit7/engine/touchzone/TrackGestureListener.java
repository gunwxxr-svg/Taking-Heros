package com.outfit7.engine.touchzone;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TrackGestureListener {
    protected int startX;
    protected int startY;

    public abstract boolean track(int i, int i2);

    public void startTracking(int x, int y) {
        this.startX = x;
        this.startY = y;
    }

    public void stopTracking() {
    }
}
