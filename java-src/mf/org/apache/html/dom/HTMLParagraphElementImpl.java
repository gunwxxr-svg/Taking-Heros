package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLParagraphElement;

/* JADX INFO: loaded from: classes.dex */
public class HTMLParagraphElementImpl extends HTMLElementImpl implements HTMLParagraphElement {
    private static final long serialVersionUID = 8075287150683866287L;

    @Override // mf.org.w3c.dom.html.HTMLParagraphElement
    public String getAlign() {
        return getAttribute("align");
    }

    @Override // mf.org.w3c.dom.html.HTMLParagraphElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    public HTMLParagraphElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
