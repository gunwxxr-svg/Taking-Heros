package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLBodyElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLBodyElementImpl extends HTMLElementImpl implements HTMLBodyElement {
    private static final long serialVersionUID = 9058852459426595202L;

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public String getALink() {
        return getAttribute("alink");
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public void setALink(String aLink) {
        setAttribute("alink", aLink);
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public String getBackground() {
        return getAttribute("background");
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public void setBackground(String background) {
        setAttribute("background", background);
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public String getBgColor() {
        return getAttribute("bgcolor");
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public void setBgColor(String bgColor) {
        setAttribute("bgcolor", bgColor);
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public String getLink() {
        return getAttribute("link");
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public void setLink(String link) {
        setAttribute("link", link);
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public String getText() {
        return getAttribute("text");
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public void setText(String text) {
        setAttribute("text", text);
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public String getVLink() {
        return getAttribute("vlink");
    }

    @Override // mf.org.w3c.dom.html.HTMLBodyElement
    public void setVLink(String vLink) {
        setAttribute("vlink", vLink);
    }

    public HTMLBodyElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
