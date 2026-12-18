package mf.org.apache.html.dom;

import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.html.HTMLCollection;
import mf.org.w3c.dom.html.HTMLMapElement;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLMapElementImpl extends HTMLElementImpl implements HTMLMapElement {
    private static final long serialVersionUID = 7520887584251976392L;
    private HTMLCollection _areas;

    @Override // mf.org.w3c.dom.html.HTMLMapElement
    public HTMLCollection getAreas() {
        if (this._areas == null) {
            this._areas = new HTMLCollectionImpl(this, (short) -1);
        }
        return this._areas;
    }

    @Override // mf.org.w3c.dom.html.HTMLMapElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLMapElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.apache.xerces.dom.ParentNode, mf.org.apache.xerces.dom.ChildNode, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public Node cloneNode(boolean deep) {
        HTMLMapElementImpl clonedNode = (HTMLMapElementImpl) super.cloneNode(deep);
        clonedNode._areas = null;
        return clonedNode;
    }

    public HTMLMapElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
