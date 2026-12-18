package mf.org.apache.html.dom;

import mf.org.w3c.dom.html.HTMLFrameSetElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLFrameSetElementImpl extends HTMLElementImpl implements HTMLFrameSetElement {
    private static final long serialVersionUID = 8403143821972586708L;

    @Override // mf.org.w3c.dom.html.HTMLFrameSetElement
    public String getCols() {
        return getAttribute("cols");
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameSetElement
    public void setCols(String cols) {
        setAttribute("cols", cols);
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameSetElement
    public String getRows() {
        return getAttribute("rows");
    }

    @Override // mf.org.w3c.dom.html.HTMLFrameSetElement
    public void setRows(String rows) {
        setAttribute("rows", rows);
    }

    public HTMLFrameSetElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
