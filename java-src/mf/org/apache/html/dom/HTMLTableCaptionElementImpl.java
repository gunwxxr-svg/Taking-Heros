package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLTableCaptionElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLTableCaptionElementImpl extends HTMLElementImpl implements HTMLTableCaptionElement {
    private static final long serialVersionUID = 183703024771848940L;

    @Override // mf.org.w3c.dom.html.HTMLTableCaptionElement
    public String getAlign() {
        return getAttribute("align");
    }

    @Override // mf.org.w3c.dom.html.HTMLTableCaptionElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    public HTMLTableCaptionElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
