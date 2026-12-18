package mf.org.apache.xerces.dom.events;

import mf.org.w3c.dom.events.Event;
import mf.org.w3c.dom.events.EventTarget;

/* JADX INFO: loaded from: classes5.dex */
public class EventImpl implements Event {
    public EventTarget currentTarget;
    public short eventPhase;
    public EventTarget target;
    public String type = null;
    public boolean initialized = false;
    public boolean bubbles = true;
    public boolean cancelable = false;
    public boolean stopPropagation = false;
    public boolean preventDefault = false;
    protected long timeStamp = System.currentTimeMillis();

    @Override // mf.org.w3c.dom.events.Event
    public void initEvent(String eventTypeArg, boolean canBubbleArg, boolean cancelableArg) {
        this.type = eventTypeArg;
        this.bubbles = canBubbleArg;
        this.cancelable = cancelableArg;
        this.initialized = true;
    }

    @Override // mf.org.w3c.dom.events.Event
    public boolean getBubbles() {
        return this.bubbles;
    }

    @Override // mf.org.w3c.dom.events.Event
    public boolean getCancelable() {
        return this.cancelable;
    }

    @Override // mf.org.w3c.dom.events.Event
    public EventTarget getCurrentTarget() {
        return this.currentTarget;
    }

    @Override // mf.org.w3c.dom.events.Event
    public short getEventPhase() {
        return this.eventPhase;
    }

    @Override // mf.org.w3c.dom.events.Event
    public EventTarget getTarget() {
        return this.target;
    }

    @Override // mf.org.w3c.dom.events.Event
    public String getType() {
        return this.type;
    }

    @Override // mf.org.w3c.dom.events.Event
    public long getTimeStamp() {
        return this.timeStamp;
    }

    @Override // mf.org.w3c.dom.events.Event
    public void stopPropagation() {
        this.stopPropagation = true;
    }

    @Override // mf.org.w3c.dom.events.Event
    public void preventDefault() {
        this.preventDefault = true;
    }
}
