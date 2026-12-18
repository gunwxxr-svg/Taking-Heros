package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLLIElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLLIElementImpl extends HTMLElementImpl implements HTMLLIElement {
    private static final long serialVersionUID = -8987309345926701831L;

    @Override // mf.org.w3c.dom.html.HTMLLIElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLLIElement
    public void setType(String type) {
        setAttribute("type", type);
    }

    @Override // mf.org.w3c.dom.html.HTMLLIElement
    public int getValue() {
        return getInteger(getAttribute("value"));
    }

    @Override // mf.org.w3c.dom.html.HTMLLIElement
    public void setValue(int value) {
        setAttribute("value", String.valueOf(value));
    }

    public HTMLLIElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
