package mf.org.apache.xerces.impl.xs.opti;

import mf.org.w3c.dom.Attr;
import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.NamedNodeMap;
import mf.org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public class NamedNodeMapImpl implements NamedNodeMap {
    Attr[] attrs;

    public NamedNodeMapImpl(Attr[] attrs) {
        this.attrs = attrs;
    }

    @Override // mf.org.w3c.dom.NamedNodeMap
    public Node getNamedItem(String name) {
        for (int i = 0; i < this.attrs.length; i++) {
            if (this.attrs[i].getName().equals(name)) {
                return this.attrs[i];
            }
        }
        return null;
    }

    @Override // mf.org.w3c.dom.NamedNodeMap
    public Node item(int index) {
        if (index >= 0 || index <= getLength()) {
            return this.attrs[index];
        }
        return null;
    }

    @Override // mf.org.w3c.dom.NamedNodeMap
    public int getLength() {
        return this.attrs.length;
    }

    @Override // mf.org.w3c.dom.NamedNodeMap
    public Node getNamedItemNS(String namespaceURI, String localName) {
        for (int i = 0; i < this.attrs.length; i++) {
            if (this.attrs[i].getName().equals(localName) && this.attrs[i].getNamespaceURI().equals(namespaceURI)) {
                return this.attrs[i];
            }
        }
        return null;
    }

    @Override // mf.org.w3c.dom.NamedNodeMap
    public Node setNamedItemNS(Node arg) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.NamedNodeMap
    public Node setNamedItem(Node arg) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.NamedNodeMap
    public Node removeNamedItem(String name) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.NamedNodeMap
    public Node removeNamedItemNS(String namespaceURI, String localName) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }
}
