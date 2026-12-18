package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLUListElement;

/* JADX INFO: loaded from: classes.dex */
public class HTMLUListElementImpl extends HTMLElementImpl implements HTMLUListElement {
    private static final long serialVersionUID = -3220401442015109211L;

    @Override // mf.org.w3c.dom.html.HTMLUListElement
    public boolean getCompact() {
        return getBinary("compact");
    }

    @Override // mf.org.w3c.dom.html.HTMLUListElement
    public void setCompact(boolean compact) {
        setAttribute("compact", compact);
    }

    @Override // mf.org.w3c.dom.html.HTMLUListElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLUListElement
    public void setType(String type) {
        setAttribute("type", type);
    }

    public HTMLUListElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
