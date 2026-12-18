package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLBaseFontElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLBaseFontElementImpl extends HTMLElementImpl implements HTMLBaseFontElement {
    private static final long serialVersionUID = -3650249921091097229L;

    @Override // mf.org.w3c.dom.html.HTMLBaseFontElement
    public String getColor() {
        return capitalize(getAttribute("color"));
    }

    @Override // mf.org.w3c.dom.html.HTMLBaseFontElement
    public void setColor(String color) {
        setAttribute("color", color);
    }

    @Override // mf.org.w3c.dom.html.HTMLBaseFontElement
    public String getFace() {
        return capitalize(getAttribute("face"));
    }

    @Override // mf.org.w3c.dom.html.HTMLBaseFontElement
    public void setFace(String face) {
        setAttribute("face", face);
    }

    @Override // mf.org.w3c.dom.html.HTMLBaseFontElement
    public String getSize() {
        return getAttribute("size");
    }

    @Override // mf.org.w3c.dom.html.HTMLBaseFontElement
    public void setSize(String size) {
        setAttribute("size", size);
    }

    public HTMLBaseFontElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
