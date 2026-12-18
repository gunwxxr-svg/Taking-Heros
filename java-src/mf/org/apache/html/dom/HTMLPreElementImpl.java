package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLPreElement;

/* JADX INFO: loaded from: classes5.dex */
public class HTMLPreElementImpl extends HTMLElementImpl implements HTMLPreElement {
    private static final long serialVersionUID = -4195360849946217644L;

    @Override // mf.org.w3c.dom.html.HTMLPreElement
    public int getWidth() {
        return getInteger(getAttribute("width"));
    }

    @Override // mf.org.w3c.dom.html.HTMLPreElement
    public void setWidth(int width) {
        setAttribute("width", String.valueOf(width));
    }

    public HTMLPreElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
