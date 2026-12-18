package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLMenuElement;

/* JADX INFO: loaded from: classes5.dex */
public class HTMLMenuElementImpl extends HTMLElementImpl implements HTMLMenuElement {
    private static final long serialVersionUID = -1489696654903916901L;

    @Override // mf.org.w3c.dom.html.HTMLMenuElement
    public boolean getCompact() {
        return getBinary("compact");
    }

    @Override // mf.org.w3c.dom.html.HTMLMenuElement
    public void setCompact(boolean compact) {
        setAttribute("compact", compact);
    }

    public HTMLMenuElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
