package com.outfit7.engine.touchzone;

import com.outfit7.talkingfriends.TalkingFriendsApplication;

/* JADX INFO: loaded from: classes3.dex */
public class ClickGesture extends Gesture {
    private static final int CLICK_RANGES_MILLIS = 100;
    private int clickRangeSquare;
    private long[] clickTime;
    private ClickGestureListener listener;

    public ClickGesture(TouchZone tz) {
        super(tz);
        this.clickTime = new long[10];
        this.clickRangeSquare = (int) (20.0f * TalkingFriendsApplication.getMainActivity().metrics.density);
        this.clickRangeSquare *= this.clickRangeSquare;
    }

    public ClickGesture setListener(ClickGestureListener listener) {
        this.listener = listener;
        return this;
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void processEvent(int pid, int action, int x, int y) {
        if (this.nEvents[pid] == 0 && action == 0) {
            this.clickTime[pid] = System.currentTimeMillis();
            this.sx[pid] = x;
            this.sy[pid] = y;
        }
        long now = System.currentTimeMillis();
        int dx = this.sx[pid] - x;
        int dy = this.sy[pid] - y;
        if ((dx * dx) + (dy * dy) > this.clickRangeSquare) {
            this.clickTime[pid] = 0;
        }
        if (now - this.clickTime[pid] > this.tz.triggerClickMillis + 100) {
            this.clickTime[pid] = 0;
        }
        if (action == 1) {
            if (this.clickTime[pid] != 0) {
                if (this.listener != null) {
                    this.listener.click();
                }
                this.tz.cancelEvent(pid, action, x, y);
            } else if (this.listener != null) {
                this.listener.release();
            }
        } else if (this.clickTime[pid] != 0) {
            engageTimeout(pid);
        }
        super.processEvent(pid, action, x, y);
    }

    private void engageTimeout(final int pid) {
        this.tz.postDelayed(new Runnable() { // from class: com.outfit7.engine.touchzone.ClickGesture.1
            @Override // java.lang.Runnable
            public void run() {
                if (ClickGesture.this.clickTime[pid] != 0) {
                    if (ClickGesture.this.listener != null) {
                        ClickGesture.this.listener.click();
                    }
                    ClickGesture.this.tz.cancelEvent(pid);
                }
            }
        }, this.tz.triggerClickMillis);
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void startDispatching(int pid) {
        this.clickTime[pid] = 0;
        super.startDispatching(pid);
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void cancelEvent(int pid) {
        this.clickTime[pid] = 0;
        super.cancelEvent(pid);
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void cancelEvent(int pid, int action, int x, int y) {
        if (this.listener != null) {
            this.listener.release();
        }
        this.clickTime[pid] = 0;
        super.cancelEvent(pid, action, x, y);
    }

    public ClickGestureListener getListener() {
        return this.listener;
    }
}
