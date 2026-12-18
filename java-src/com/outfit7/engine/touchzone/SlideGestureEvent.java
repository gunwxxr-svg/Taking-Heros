package com.outfit7.engine.touchzone;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SlideGestureEvent {
    private long eventTime = System.currentTimeMillis();
    private String sig;

    public abstract void execute();

    public SlideGestureEvent(String sig) {
        this.sig = sig;
    }

    public boolean equals(Object event) {
        return ((SlideGestureEvent) event).sig.equals(this.sig);
    }

    public long getEventTime() {
        return this.eventTime;
    }

    public String getSig() {
        return this.sig;
    }
}
