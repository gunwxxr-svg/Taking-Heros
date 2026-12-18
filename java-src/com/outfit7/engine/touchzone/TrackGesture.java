package com.outfit7.engine.touchzone;

/* JADX INFO: loaded from: classes4.dex */
public class TrackGesture extends Gesture {
    private TrackGestureListener listener;
    private boolean tracking;

    public TrackGesture(TouchZone tz) {
        super(tz);
        this.tracking = false;
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void processEvent(int pid, int action, int x, int y) {
        if (pid != 0) {
            super.processEvent(pid, action, x, y);
            return;
        }
        if (!this.tracking) {
            this.tracking = true;
            if (this.listener != null) {
                this.listener.startTracking(x, y);
            }
        }
        if (action == 1) {
            this.tz.cancelEvent(pid, action, x, y);
        } else if (this.listener != null && !this.listener.track(x, y)) {
            this.tz.cancelEvent(pid, action, x, y);
        }
        super.processEvent(pid, action, x, y);
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void cancelEvent(int pid) {
        this.tracking = false;
        if (this.listener != null) {
            this.listener.stopTracking();
        }
        super.cancelEvent(pid);
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void cancelEvent(int pid, int action, int x, int y) {
        this.tracking = false;
        if (this.listener != null) {
            this.listener.stopTracking();
        }
        super.cancelEvent(pid, action, x, y);
    }

    public TrackGestureListener getListener() {
        return this.listener;
    }

    public void setListener(TrackGestureListener listener) {
        this.listener = listener;
    }
}
