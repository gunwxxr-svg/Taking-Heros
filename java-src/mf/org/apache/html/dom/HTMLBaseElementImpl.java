package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLBaseElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLBaseElementImpl extends HTMLElementImpl implements HTMLBaseElement {
    private static final long serialVersionUID = -396648580810072153L;

    @Override // mf.org.w3c.dom.html.HTMLBaseElement
    public String getHref() {
        return getAttribute("href");
    }

    @Override // mf.org.w3c.dom.html.HTMLBaseElement
    public void setHref(String href) {
        setAttribute("href", href);
    }

    @Override // mf.org.w3c.dom.html.HTMLBaseElement
    public String getTarget() {
        return getAttribute("target");
    }

    @Override // mf.org.w3c.dom.html.HTMLBaseElement
    public void setTarget(String target) {
        setAttribute("target", target);
    }

    public HTMLBaseElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
