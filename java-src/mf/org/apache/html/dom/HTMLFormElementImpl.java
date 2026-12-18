package mf.org.apache.html.dom;

import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.NodeList;
import mf.org.w3c.dom.html.HTMLCollection;
import mf.org.w3c.dom.html.HTMLFormElement;

/* JADX INFO: loaded from: classes4.dex */
public class HTMLFormElementImpl extends HTMLElementImpl implements HTMLFormElement {
    private static final long serialVersionUID = -7324749629151493210L;
    private HTMLCollectionImpl _elements;

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public HTMLCollection getElements() {
        if (this._elements == null) {
            this._elements = new HTMLCollectionImpl(this, (short) 8);
        }
        return this._elements;
    }

    @Override // mf.org.apache.xerces.dom.ParentNode, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.NodeList, mf.org.w3c.dom.html.HTMLFormElement
    public int getLength() {
        return getElements().getLength();
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public String getName() {
        return getAttribute("name");
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public void setName(String name) {
        setAttribute("name", name);
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public String getAcceptCharset() {
        return getAttribute("accept-charset");
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public void setAcceptCharset(String acceptCharset) {
        setAttribute("accept-charset", acceptCharset);
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public String getAction() {
        return getAttribute("action");
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public void setAction(String action) {
        setAttribute("action", action);
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public String getEnctype() {
        return getAttribute("enctype");
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public void setEnctype(String enctype) {
        setAttribute("enctype", enctype);
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public String getMethod() {
        return capitalize(getAttribute("method"));
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public void setMethod(String method) {
        setAttribute("method", method);
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public String getTarget() {
        return getAttribute("target");
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public void setTarget(String target) {
        setAttribute("target", target);
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public void submit() {
    }

    @Override // mf.org.w3c.dom.html.HTMLFormElement
    public void reset() {
    }

    @Override // mf.org.apache.xerces.dom.ParentNode, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public NodeList getChildNodes() {
        return getChildNodesUnoptimized();
    }

    @Override // mf.org.apache.xerces.dom.ElementImpl, mf.org.apache.xerces.dom.ParentNode, mf.org.apache.xerces.dom.ChildNode, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public Node cloneNode(boolean deep) {
        HTMLFormElementImpl clonedNode = (HTMLFormElementImpl) super.cloneNode(deep);
        clonedNode._elements = null;
        return clonedNode;
    }

    public HTMLFormElementImpl(HTMLDocumentImpl owner, String name) {
        super(owner, name);
    }
}
