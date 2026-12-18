package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLHeadingElement;

/* JADX INFO: loaded from: classes.dex */
public class HTMLHeadingElementImpl extends HTMLElementImpl implements HTMLHeadingElement {
    private static final long serialVersionUID = 6605827989383069095L;

    @Override // mf.org.w3c.dom.html.HTMLHeadingElement
    public String getAlign() {
        return getCapitalized("align");
    }

    @Override // mf.org.w3c.dom.html.HTMLHeadingElement
    public void setAlign(String align) {
        setAttribute("align", align);
    }

    public HTMLHeadingElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
