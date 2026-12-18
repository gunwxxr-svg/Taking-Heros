package mf.org.w3c.dom.stylesheets;

import mf.org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public interface StyleSheet {
    boolean getDisabled();

    String getHref();

    MediaList getMedia();

    Node getOwnerNode();

    StyleSheet getParentStyleSheet();

    String getTitle();

    String getType();

    void setDisabled(boolean z);
}
