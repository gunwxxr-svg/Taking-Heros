package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLFontElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLFontElementImpl extends HTMLElementImpl implements HTMLFontElement {
    private static final long serialVersionUID = -415914342045846318L;

    @Override // mf.org.w3c.dom.html.HTMLFontElement
    public String getColor() {
        return capitalize(getAttribute("color"));
    }

    @Override // mf.org.w3c.dom.html.HTMLFontElement
    public void setColor(String color) {
        setAttribute("color", color);
    }

    @Override // mf.org.w3c.dom.html.HTMLFontElement
    public String getFace() {
        return capitalize(getAttribute("face"));
    }

    @Override // mf.org.w3c.dom.html.HTMLFontElement
    public void setFace(String face) {
        setAttribute("face", face);
    }

    @Override // mf.org.w3c.dom.html.HTMLFontElement
    public String getSize() {
        return getAttribute("size");
    }

    @Override // mf.org.w3c.dom.html.HTMLFontElement
    public void setSize(String size) {
        setAttribute("size", size);
    }

    public HTMLFontElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
