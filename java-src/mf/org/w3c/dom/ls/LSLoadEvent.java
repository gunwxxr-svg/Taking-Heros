package mf.org.w3c.dom.ls;

import mf.org.w3c.dom.Document;
import mf.org.w3c.dom.events.Event;

/* JADX INFO: loaded from: classes3.dex */
public interface LSLoadEvent extends Event {
    LSInput getInput();

    Document getNewDocument();
}
