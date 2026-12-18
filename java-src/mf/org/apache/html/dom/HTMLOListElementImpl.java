package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLOListElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLOListElementImpl extends HTMLElementImpl implements HTMLOListElement {
    private static final long serialVersionUID = 1293750546025862146L;

    @Override // mf.org.w3c.dom.html.HTMLOListElement
    public boolean getCompact() {
        return getBinary("compact");
    }

    @Override // mf.org.w3c.dom.html.HTMLOListElement
    public void setCompact(boolean compact) {
        setAttribute("compact", compact);
    }

    @Override // mf.org.w3c.dom.html.HTMLOListElement
    public int getStart() {
        return getInteger(getAttribute("start"));
    }

    @Override // mf.org.w3c.dom.html.HTMLOListElement
    public void setStart(int start) {
        setAttribute("start", String.valueOf(start));
    }

    @Override // mf.org.w3c.dom.html.HTMLOListElement
    public String getType() {
        return getAttribute("type");
    }

    @Override // mf.org.w3c.dom.html.HTMLOListElement
    public void setType(String type) {
        setAttribute("type", type);
    }

    public HTMLOListElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
