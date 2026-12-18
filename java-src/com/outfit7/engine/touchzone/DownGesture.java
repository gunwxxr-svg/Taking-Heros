package com.outfit7.engine.touchzone;

/* JADX INFO: loaded from: classes2.dex */
public class DownGesture extends Gesture {
    private DownGestureListener listener;

    public DownGesture(TouchZone tz) {
        super(tz);
    }

    public DownGesture setListener(DownGestureListener listener) {
        this.listener = listener;
        return this;
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void processEvent(int pid, int action, int x, int y) {
        if (this.nEvents[pid] == 0 && action == 0) {
            if (this.listener != null) {
                this.listener.down(x, y);
            }
            this.tz.cancelEvent(pid, action, x, y);
            return;
        }
        super.processEvent(pid, action, x, y);
    }

    public DownGestureListener getListener() {
        return this.listener;
    }
}
