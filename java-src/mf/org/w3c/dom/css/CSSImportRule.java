package mf.org.w3c.dom.css;

import mf.org.w3c.dom.stylesheets.MediaList;

/* JADX INFO: loaded from: classes3.dex */
public interface CSSImportRule extends CSSRule {
    String getHref();

    MediaList getMedia();

    CSSStyleSheet getStyleSheet();
}
