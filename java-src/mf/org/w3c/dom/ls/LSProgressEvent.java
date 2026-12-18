package mf.org.w3c.dom.ls;

import mf.org.w3c.dom.events.Event;

/* JADX INFO: loaded from: classes4.dex */
public interface LSProgressEvent extends Event {
    LSInput getInput();

    int getPosition();

    int getTotalSize();
}
