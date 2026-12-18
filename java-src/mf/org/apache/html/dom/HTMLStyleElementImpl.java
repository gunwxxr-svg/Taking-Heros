package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLStyleElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLStyleElementImpl extends HTMLElementImpl implements HTMLStyleElement {
    private static final long serialVersionUID = -9001815754196124532L;

    @Override // mf.org.w3c.dom.html.HTMLStyleElement
    public boolean getDisabled() {
        return getBinary("disabled");
    }

    @Override // mf.org.w3c.dom.html.HTMLStyleElement
    public void setDisabled(boolean disabled) {
        setAttribute("disabled", disabled);
    }

    @Override // mf.org.w3c.dom.html.HTMLStyleElement
    public String getMedia() {
        return getAttribute("media");
    }

    @Override // mf.org.w3c.dom.html.HTMLStyleElement
    public void setMedia(String media) {
        setAttribute("media", media);
    }

    @Override // mf.org.w3c.dom.html.HTMLStyleElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLStyleElement
    public void setType(String type) {
        setAttribute("type", type);
    }

    public HTMLStyleElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
