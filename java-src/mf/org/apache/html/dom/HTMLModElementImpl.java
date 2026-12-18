package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLModElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLModElementImpl extends HTMLElementImpl implements HTMLModElement {
    private static final long serialVersionUID = 6424581972706750120L;

    @Override // mf.org.w3c.dom.html.HTMLModElement
    public String getCite() {
        return getAttribute("cite");
    }

    @Override // mf.org.w3c.dom.html.HTMLModElement
    public void setCite(String cite) {
        setAttribute("cite", cite);
    }

    @Override // mf.org.w3c.dom.html.HTMLModElement
    public String getDateTime() {
        return getAttribute("datetime");
    }

    @Override // mf.org.w3c.dom.html.HTMLModElement
    public void setDateTime(String dateTime) {
        setAttribute("datetime", dateTime);
    }

    public HTMLModElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
