package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLDivElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLDivElementImpl extends HTMLElementImpl implements HTMLDivElement {
    private static final long serialVersionUID = 2327098984177358833L;

    @Override // mf.org.w3c.dom.html.HTMLDivElement
    public String getAlign() {
        return capitalize(getAttribute("align"));
    }

    @Override // mf.org.w3c.dom.html.HTMLDivElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    public HTMLDivElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
