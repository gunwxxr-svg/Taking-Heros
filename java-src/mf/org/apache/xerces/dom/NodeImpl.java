package mf.org.apache.xerces.dom;

import com.ironsource.sdk.constants.Constants;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Hashtable;
import mf.javax.xml.XMLConstants;
import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.Document;
import mf.org.w3c.dom.DocumentType;
import mf.org.w3c.dom.NamedNodeMap;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.NodeList;
import mf.org.w3c.dom.UserDataHandler;
import mf.org.w3c.dom.events.Event;
import mf.org.w3c.dom.events.EventListener;
import mf.org.w3c.dom.events.EventTarget;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NodeImpl implements Node, NodeList, EventTarget, Cloneable, Serializable {
    public static final short DOCUMENT_POSITION_CONTAINS = 8;
    public static final short DOCUMENT_POSITION_DISCONNECTED = 1;
    public static final short DOCUMENT_POSITION_FOLLOWING = 4;
    public static final short DOCUMENT_POSITION_IMPLEMENTATION_SPECIFIC = 32;
    public static final short DOCUMENT_POSITION_IS_CONTAINED = 16;
    public static final short DOCUMENT_POSITION_PRECEDING = 2;
    public static final short ELEMENT_DEFINITION_NODE = 21;
    protected static final short FIRSTCHILD = 16;
    protected static final short HASSTRING = 128;
    protected static final short ID = 512;
    protected static final short IGNORABLEWS = 64;
    protected static final short NORMALIZED = 256;
    protected static final short OWNED = 8;
    protected static final short READONLY = 1;
    protected static final short SPECIFIED = 32;
    protected static final short SYNCCHILDREN = 4;
    protected static final short SYNCDATA = 2;
    public static final short TREE_POSITION_ANCESTOR = 4;
    public static final short TREE_POSITION_DESCENDANT = 8;
    public static final short TREE_POSITION_DISCONNECTED = 0;
    public static final short TREE_POSITION_EQUIVALENT = 16;
    public static final short TREE_POSITION_FOLLOWING = 2;
    public static final short TREE_POSITION_PRECEDING = 1;
    public static final short TREE_POSITION_SAME_NODE = 32;
    static final long serialVersionUID = -6316591992167219696L;
    protected short flags;
    protected NodeImpl ownerNode;

    @Override // mf.org.w3c.dom.Node
    public abstract String getNodeName();

    @Override // mf.org.w3c.dom.Node
    public abstract short getNodeType();

    protected NodeImpl(CoreDocumentImpl ownerDocument) {
        this.ownerNode = ownerDocument;
    }

    public NodeImpl() {
    }

    @Override // mf.org.w3c.dom.Node
    public String getNodeValue() throws DOMException {
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public void setNodeValue(String x) throws DOMException {
    }

    @Override // mf.org.w3c.dom.Node
    public Node appendChild(Node newChild) throws DOMException {
        return insertBefore(newChild, null);
    }

    @Override // mf.org.w3c.dom.Node
    public Node cloneNode(boolean deep) {
        if (needsSyncData()) {
            synchronizeData();
        }
        try {
            NodeImpl newnode = (NodeImpl) clone();
            newnode.ownerNode = ownerDocument();
            newnode.isOwned(false);
            newnode.isReadOnly(false);
            ownerDocument().callUserDataHandlers(this, newnode, (short) 1);
            return newnode;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("**Internal Error**" + e);
        }
    }

    @Override // mf.org.w3c.dom.Node
    public Document getOwnerDocument() {
        return isOwned() ? this.ownerNode.ownerDocument() : (Document) this.ownerNode;
    }

    CoreDocumentImpl ownerDocument() {
        return isOwned() ? this.ownerNode.ownerDocument() : (CoreDocumentImpl) this.ownerNode;
    }

    protected void setOwnerDocument(CoreDocumentImpl doc) {
        if (needsSyncData()) {
            synchronizeData();
        }
        if (!isOwned()) {
            this.ownerNode = doc;
        }
    }

    protected int getNodeNumber() {
        CoreDocumentImpl cd = (CoreDocumentImpl) getOwnerDocument();
        int nodeNumber = cd.getNodeNumber(this);
        return nodeNumber;
    }

    @Override // mf.org.w3c.dom.Node
    public Node getParentNode() {
        return null;
    }

    NodeImpl parentNode() {
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public Node getNextSibling() {
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public Node getPreviousSibling() {
        return null;
    }

    ChildNode previousSibling() {
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public boolean hasAttributes() {
        return false;
    }

    @Override // mf.org.w3c.dom.Node
    public boolean hasChildNodes() {
        return false;
    }

    @Override // mf.org.w3c.dom.Node
    public NodeList getChildNodes() {
        return this;
    }

    @Override // mf.org.w3c.dom.Node
    public Node getFirstChild() {
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public Node getLastChild() {
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public Node insertBefore(Node newChild, Node refChild) throws DOMException {
        throw new DOMException((short) 3, DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "HIERARCHY_REQUEST_ERR", null));
    }

    @Override // mf.org.w3c.dom.Node
    public Node removeChild(Node oldChild) throws DOMException {
        throw new DOMException((short) 8, DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "NOT_FOUND_ERR", null));
    }

    @Override // mf.org.w3c.dom.Node
    public Node replaceChild(Node newChild, Node oldChild) throws DOMException {
        throw new DOMException((short) 3, DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "HIERARCHY_REQUEST_ERR", null));
    }

    public int getLength() {
        return 0;
    }

    public Node item(int index) {
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public void normalize() {
    }

    @Override // mf.org.w3c.dom.Node
    public boolean isSupported(String feature, String version) {
        return ownerDocument().getImplementation().hasFeature(feature, version);
    }

    @Override // mf.org.w3c.dom.Node
    public String getNamespaceURI() {
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public String getPrefix() {
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public void setPrefix(String prefix) throws DOMException {
        throw new DOMException((short) 14, DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "NAMESPACE_ERR", null));
    }

    @Override // mf.org.w3c.dom.Node
    public String getLocalName() {
        return null;
    }

    @Override // mf.org.w3c.dom.events.EventTarget
    public void addEventListener(String type, EventListener listener, boolean useCapture) {
        ownerDocument().addEventListener(this, type, listener, useCapture);
    }

    @Override // mf.org.w3c.dom.events.EventTarget
    public void removeEventListener(String type, EventListener listener, boolean useCapture) {
        ownerDocument().removeEventListener(this, type, listener, useCapture);
    }

    @Override // mf.org.w3c.dom.events.EventTarget
    public boolean dispatchEvent(Event event) {
        return ownerDocument().dispatchEvent(this, event);
    }

    @Override // mf.org.w3c.dom.Node
    public String getBaseURI() {
        return null;
    }

    public short compareTreePosition(Node other) {
        if (this == other) {
            return (short) 48;
        }
        short thisType = getNodeType();
        short otherType = other.getNodeType();
        if (thisType == 6 || thisType == 12 || otherType == 6 || otherType == 12) {
            return (short) 0;
        }
        Node thisAncestor = this;
        Node otherAncestor = other;
        int thisDepth = 0;
        int otherDepth = 0;
        for (Node node = this; node != null; node = node.getParentNode()) {
            thisDepth++;
            if (node == other) {
                return (short) 5;
            }
            thisAncestor = node;
        }
        for (Node node2 = other; node2 != null; node2 = node2.getParentNode()) {
            otherDepth++;
            if (node2 == this) {
                return (short) 10;
            }
            otherAncestor = node2;
        }
        Node thisNode = this;
        Node otherNode = other;
        int thisAncestorType = thisAncestor.getNodeType();
        int otherAncestorType = otherAncestor.getNodeType();
        if (thisAncestorType == 2) {
            thisNode = ((AttrImpl) thisAncestor).getOwnerElement();
        }
        if (otherAncestorType == 2) {
            otherNode = ((AttrImpl) otherAncestor).getOwnerElement();
        }
        if (thisAncestorType == 2 && otherAncestorType == 2 && thisNode == otherNode) {
            return (short) 16;
        }
        if (thisAncestorType == 2) {
            thisDepth = 0;
            for (Node node3 = thisNode; node3 != null; node3 = node3.getParentNode()) {
                thisDepth++;
                if (node3 == otherNode) {
                    return (short) 1;
                }
                thisAncestor = node3;
            }
        }
        if (otherAncestorType == 2) {
            otherDepth = 0;
            for (Node node4 = otherNode; node4 != null; node4 = node4.getParentNode()) {
                otherDepth++;
                if (node4 == thisNode) {
                    return (short) 2;
                }
                otherAncestor = node4;
            }
        }
        if (thisAncestor != otherAncestor) {
            return (short) 0;
        }
        if (thisDepth > otherDepth) {
            for (int i = 0; i < thisDepth - otherDepth; i++) {
                thisNode = thisNode.getParentNode();
            }
            if (thisNode == otherNode) {
                return (short) 1;
            }
        } else {
            for (int i2 = 0; i2 < otherDepth - thisDepth; i2++) {
                otherNode = otherNode.getParentNode();
            }
            if (otherNode == thisNode) {
                return (short) 2;
            }
        }
        Node thisNodeP = thisNode.getParentNode();
        for (Node otherNodeP = otherNode.getParentNode(); thisNodeP != otherNodeP; otherNodeP = otherNodeP.getParentNode()) {
            thisNode = thisNodeP;
            otherNode = otherNodeP;
            thisNodeP = thisNodeP.getParentNode();
        }
        for (Node current = thisNodeP.getFirstChild(); current != null; current = current.getNextSibling()) {
            if (current == otherNode) {
                return (short) 1;
            }
            if (current == thisNode) {
                return (short) 2;
            }
        }
        return (short) 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [mf.org.w3c.dom.Node] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v5, types: [mf.org.w3c.dom.Node] */
    /* JADX WARN: Type inference failed for: r1v6, types: [mf.org.w3c.dom.Node] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [mf.org.w3c.dom.Element, mf.org.w3c.dom.Node] */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4, types: [mf.org.w3c.dom.Node] */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7, types: [mf.org.w3c.dom.Node] */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r24v17, types: [mf.org.apache.xerces.dom.NamedNodeMapImpl] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v22, types: [mf.org.apache.xerces.dom.NamedNodeMapImpl] */
    /* JADX WARN: Type inference failed for: r27v0, types: [mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [mf.org.w3c.dom.Node] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [mf.org.w3c.dom.Node] */
    @Override // mf.org.w3c.dom.Node
    public short compareDocumentPosition(Node node) throws DOMException {
        Document ownerDocument;
        Document ownerDocument2;
        ?? r21;
        if (this == node) {
            return (short) 0;
        }
        if (node != null && !(node instanceof NodeImpl)) {
            throw new DOMException((short) 9, DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "NOT_SUPPORTED_ERR", null));
        }
        if (getNodeType() == 9) {
            ownerDocument = (Document) this;
        } else {
            ownerDocument = getOwnerDocument();
        }
        if (node.getNodeType() == 9) {
            ownerDocument2 = (Document) node;
        } else {
            ownerDocument2 = node.getOwnerDocument();
        }
        if (ownerDocument != ownerDocument2 && ownerDocument != null && ownerDocument2 != null) {
            if (((CoreDocumentImpl) ownerDocument2).getNodeNumber() > ((CoreDocumentImpl) ownerDocument).getNodeNumber()) {
                return (short) 37;
            }
            return (short) 35;
        }
        ?? r16 = this;
        Node node2 = node;
        int i = 0;
        int i2 = 0;
        for (?? parentNode = this; parentNode != 0; parentNode = parentNode.getParentNode()) {
            i++;
            if (parentNode == node) {
                return (short) 10;
            }
            r16 = parentNode;
        }
        for (Node parentNode2 = node; parentNode2 != null; parentNode2 = parentNode2.getParentNode()) {
            i2++;
            if (parentNode2 == this) {
                return (short) 20;
            }
            node2 = parentNode2;
        }
        short nodeType = r16.getNodeType();
        short nodeType2 = node2.getNodeType();
        ?? ownerElement = this;
        Node ownerElement2 = node;
        switch (nodeType) {
            case 2:
                ownerElement = ((AttrImpl) r16).getOwnerElement();
                if (nodeType2 == 2 && (ownerElement2 = ((AttrImpl) node2).getOwnerElement()) == ownerElement) {
                    if (((NamedNodeMapImpl) ownerElement.getAttributes()).precedes(node, this)) {
                        return (short) 34;
                    }
                    return (short) 36;
                }
                i = 0;
                r16 = r16;
                for (?? parentNode3 = ownerElement; parentNode3 != 0; parentNode3 = parentNode3.getParentNode()) {
                    i++;
                    if (parentNode3 == ownerElement2) {
                        return (short) 10;
                    }
                    r16 = parentNode3;
                }
                break;
                break;
            case 6:
            case 12:
                DocumentType doctype = ownerDocument.getDoctype();
                if (doctype == node2) {
                    return (short) 10;
                }
                switch (nodeType2) {
                    case 6:
                    case 12:
                        if (nodeType != nodeType2) {
                            return nodeType > nodeType2 ? (short) 2 : (short) 4;
                        }
                        if (nodeType == 12) {
                            if (((NamedNodeMapImpl) doctype.getNotations()).precedes(node2, r16)) {
                                return (short) 34;
                            }
                            return (short) 36;
                        }
                        if (((NamedNodeMapImpl) doctype.getEntities()).precedes(node2, r16)) {
                            return (short) 34;
                        }
                        return (short) 36;
                    default:
                        r16 = ownerDocument;
                        ownerElement = ownerDocument;
                        break;
                }
                break;
            case 10:
                if (ownerElement2 == ownerDocument) {
                    return (short) 10;
                }
                if (ownerDocument != null && ownerDocument == ownerDocument2) {
                    return (short) 4;
                }
                break;
        }
        switch (nodeType2) {
            case 2:
                i2 = 0;
                ownerElement2 = ((AttrImpl) node2).getOwnerElement();
                for (Node parentNode4 = ownerElement2; parentNode4 != null; parentNode4 = parentNode4.getParentNode()) {
                    i2++;
                    if (parentNode4 == ownerElement) {
                        return (short) 20;
                    }
                    node2 = parentNode4;
                }
                break;
            case 6:
            case 12:
                if (ownerDocument.getDoctype() == this) {
                    return (short) 20;
                }
                node2 = ownerDocument;
                ownerElement2 = ownerDocument;
                break;
                break;
            case 10:
                if (ownerElement == ownerDocument2) {
                    return (short) 20;
                }
                if (ownerDocument2 != null && ownerDocument == ownerDocument2) {
                    return (short) 2;
                }
                break;
        }
        if (r16 != node2) {
            if (((NodeImpl) r16).getNodeNumber() > ((NodeImpl) node2).getNodeNumber()) {
                return (short) 37;
            }
            return (short) 35;
        }
        if (i > i2) {
            int i3 = 0;
            ?? parentNode5 = ownerElement;
            while (i3 < i - i2) {
                i3++;
                parentNode5 = parentNode5.getParentNode();
            }
            ?? r0 = parentNode5;
            r21 = parentNode5;
            if (r0 == ownerElement2) {
                return (short) 2;
            }
        } else {
            for (int i4 = 0; i4 < i2 - i; i4++) {
                ownerElement2 = ownerElement2.getParentNode();
            }
            ?? r1 = ownerElement;
            r21 = ownerElement;
            if (ownerElement2 == r1) {
                return (short) 4;
            }
        }
        Node parentNode6 = r21.getParentNode();
        ?? r22 = r21;
        for (Node parentNode7 = ownerElement2.getParentNode(); parentNode6 != parentNode7; parentNode7 = parentNode7.getParentNode()) {
            r22 = parentNode6;
            ownerElement2 = parentNode7;
            parentNode6 = parentNode6.getParentNode();
        }
        for (Node firstChild = parentNode6.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (firstChild == ownerElement2) {
                return (short) 2;
            }
            if (firstChild == r22) {
                return (short) 4;
            }
        }
        return (short) 0;
    }

    @Override // mf.org.w3c.dom.Node
    public String getTextContent() throws DOMException {
        return getNodeValue();
    }

    void getTextContent(StringBuffer buf) throws DOMException {
        String content = getNodeValue();
        if (content != null) {
            buf.append(content);
        }
    }

    @Override // mf.org.w3c.dom.Node
    public void setTextContent(String textContent) throws DOMException {
        setNodeValue(textContent);
    }

    @Override // mf.org.w3c.dom.Node
    public boolean isSameNode(Node other) {
        return this == other;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf.org.w3c.dom.Node
    public boolean isDefaultNamespace(String namespaceURI) {
        short type = getNodeType();
        switch (type) {
            case 1:
                String namespace = getNamespaceURI();
                String prefix = getPrefix();
                if (prefix == null || prefix.length() == 0) {
                    if (namespaceURI == null) {
                        return namespace == namespaceURI;
                    }
                    return namespaceURI.equals(namespace);
                }
                if (hasAttributes()) {
                    ElementImpl elem = (ElementImpl) this;
                    NodeImpl attr = (NodeImpl) elem.getAttributeNodeNS(XMLConstants.XMLNS_ATTRIBUTE_NS_URI, XMLConstants.XMLNS_ATTRIBUTE);
                    if (attr != null) {
                        String value = attr.getNodeValue();
                        if (namespaceURI == null) {
                            return namespace == value;
                        }
                        return namespaceURI.equals(value);
                    }
                }
                NodeImpl ancestor = (NodeImpl) getElementAncestor(this);
                if (ancestor != null) {
                    return ancestor.isDefaultNamespace(namespaceURI);
                }
                return false;
            case 2:
                if (this.ownerNode.getNodeType() == 1) {
                    return this.ownerNode.isDefaultNamespace(namespaceURI);
                }
                return false;
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            default:
                NodeImpl ancestor2 = (NodeImpl) getElementAncestor(this);
                if (ancestor2 != null) {
                    return ancestor2.isDefaultNamespace(namespaceURI);
                }
                return false;
            case 6:
            case 10:
            case 11:
            case 12:
                return false;
            case 9:
                return ((NodeImpl) ((Document) this).getDocumentElement()).isDefaultNamespace(namespaceURI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf.org.w3c.dom.Node
    public String lookupPrefix(String namespaceURI) {
        if (namespaceURI == null) {
            return null;
        }
        short type = getNodeType();
        switch (type) {
            case 1:
                getNamespaceURI();
                return lookupNamespacePrefix(namespaceURI, (ElementImpl) this);
            case 2:
                if (this.ownerNode.getNodeType() == 1) {
                    return this.ownerNode.lookupPrefix(namespaceURI);
                }
                return null;
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            default:
                NodeImpl ancestor = (NodeImpl) getElementAncestor(this);
                if (ancestor != null) {
                    return ancestor.lookupPrefix(namespaceURI);
                }
                return null;
            case 6:
            case 10:
            case 11:
            case 12:
                return null;
            case 9:
                return ((NodeImpl) ((Document) this).getDocumentElement()).lookupPrefix(namespaceURI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf.org.w3c.dom.Node
    public String lookupNamespaceURI(String specifiedPrefix) {
        short type = getNodeType();
        switch (type) {
            case 1:
                String namespace = getNamespaceURI();
                String prefix = getPrefix();
                if (namespace != null) {
                    if (specifiedPrefix == null && prefix == specifiedPrefix) {
                        return namespace;
                    }
                    if (prefix != null && prefix.equals(specifiedPrefix)) {
                        return namespace;
                    }
                }
                if (hasAttributes()) {
                    NamedNodeMap map = getAttributes();
                    int length = map.getLength();
                    for (int i = 0; i < length; i++) {
                        Node attr = map.item(i);
                        String attrPrefix = attr.getPrefix();
                        String value = attr.getNodeValue();
                        String namespace2 = attr.getNamespaceURI();
                        if (namespace2 != null && namespace2.equals(XMLConstants.XMLNS_ATTRIBUTE_NS_URI)) {
                            if (specifiedPrefix == null && attr.getNodeName().equals(XMLConstants.XMLNS_ATTRIBUTE)) {
                                if (value.length() <= 0) {
                                    value = null;
                                }
                                return value;
                            }
                            if (attrPrefix != null && attrPrefix.equals(XMLConstants.XMLNS_ATTRIBUTE) && attr.getLocalName().equals(specifiedPrefix)) {
                                if (value.length() <= 0) {
                                    value = null;
                                }
                                return value;
                            }
                        }
                    }
                }
                NodeImpl ancestor = (NodeImpl) getElementAncestor(this);
                if (ancestor != null) {
                    return ancestor.lookupNamespaceURI(specifiedPrefix);
                }
                return null;
            case 2:
                if (this.ownerNode.getNodeType() == 1) {
                    return this.ownerNode.lookupNamespaceURI(specifiedPrefix);
                }
                return null;
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            default:
                NodeImpl ancestor2 = (NodeImpl) getElementAncestor(this);
                if (ancestor2 != null) {
                    return ancestor2.lookupNamespaceURI(specifiedPrefix);
                }
                return null;
            case 6:
            case 10:
            case 11:
            case 12:
                return null;
            case 9:
                return ((NodeImpl) ((Document) this).getDocumentElement()).lookupNamespaceURI(specifiedPrefix);
        }
    }

    Node getElementAncestor(Node currentNode) {
        for (Node parent = currentNode.getParentNode(); parent != null; parent = parent.getParentNode()) {
            short type = parent.getNodeType();
            if (type == 1) {
                return parent;
            }
        }
        return null;
    }

    String lookupNamespacePrefix(String namespaceURI, ElementImpl el) {
        String localname;
        String foundNamespace;
        String foundNamespace2;
        String namespace = getNamespaceURI();
        String prefix = getPrefix();
        if (namespace == null || !namespace.equals(namespaceURI) || prefix == null || (foundNamespace2 = el.lookupNamespaceURI(prefix)) == null || !foundNamespace2.equals(namespaceURI)) {
            if (hasAttributes()) {
                NamedNodeMap map = getAttributes();
                int length = map.getLength();
                for (int i = 0; i < length; i++) {
                    Node attr = map.item(i);
                    String attrPrefix = attr.getPrefix();
                    String value = attr.getNodeValue();
                    String namespace2 = attr.getNamespaceURI();
                    if (namespace2 != null && namespace2.equals(XMLConstants.XMLNS_ATTRIBUTE_NS_URI) && ((attr.getNodeName().equals(XMLConstants.XMLNS_ATTRIBUTE) || (attrPrefix != null && attrPrefix.equals(XMLConstants.XMLNS_ATTRIBUTE) && value.equals(namespaceURI))) && (foundNamespace = el.lookupNamespaceURI((localname = attr.getLocalName()))) != null && foundNamespace.equals(namespaceURI))) {
                        return localname;
                    }
                }
            }
            NodeImpl ancestor = (NodeImpl) getElementAncestor(this);
            if (ancestor != null) {
                return ancestor.lookupNamespacePrefix(namespaceURI, el);
            }
            return null;
        }
        return prefix;
    }

    @Override // mf.org.w3c.dom.Node
    public boolean isEqualNode(Node arg) {
        if (arg == this) {
            return true;
        }
        if (arg.getNodeType() != getNodeType()) {
            return false;
        }
        if (getNodeName() == null) {
            if (arg.getNodeName() != null) {
                return false;
            }
        } else if (!getNodeName().equals(arg.getNodeName())) {
            return false;
        }
        if (getLocalName() == null) {
            if (arg.getLocalName() != null) {
                return false;
            }
        } else if (!getLocalName().equals(arg.getLocalName())) {
            return false;
        }
        if (getNamespaceURI() == null) {
            if (arg.getNamespaceURI() != null) {
                return false;
            }
        } else if (!getNamespaceURI().equals(arg.getNamespaceURI())) {
            return false;
        }
        if (getPrefix() == null) {
            if (arg.getPrefix() != null) {
                return false;
            }
        } else if (!getPrefix().equals(arg.getPrefix())) {
            return false;
        }
        if (getNodeValue() == null) {
            return arg.getNodeValue() == null;
        }
        return getNodeValue().equals(arg.getNodeValue());
    }

    @Override // mf.org.w3c.dom.Node
    public Object getFeature(String feature, String version) {
        if (isSupported(feature, version)) {
            return this;
        }
        return null;
    }

    @Override // mf.org.w3c.dom.Node
    public Object setUserData(String key, Object data, UserDataHandler handler) {
        return ownerDocument().setUserData(this, key, data, handler);
    }

    @Override // mf.org.w3c.dom.Node
    public Object getUserData(String key) {
        return ownerDocument().getUserData(this, key);
    }

    protected Hashtable getUserDataRecord() {
        return ownerDocument().getUserDataRecord(this);
    }

    public void setReadOnly(boolean readOnly, boolean deep) {
        if (needsSyncData()) {
            synchronizeData();
        }
        isReadOnly(readOnly);
    }

    public boolean getReadOnly() {
        if (needsSyncData()) {
            synchronizeData();
        }
        return isReadOnly();
    }

    public void setUserData(Object data) {
        ownerDocument().setUserData(this, data);
    }

    public Object getUserData() {
        return ownerDocument().getUserData(this);
    }

    protected void changed() {
        ownerDocument().changed();
    }

    protected int changes() {
        return ownerDocument().changes();
    }

    protected void synchronizeData() {
        needsSyncData(false);
    }

    protected Node getContainer() {
        return null;
    }

    final boolean isReadOnly() {
        return (this.flags & 1) != 0;
    }

    final void isReadOnly(boolean value) {
        this.flags = (short) (value ? this.flags | 1 : this.flags & (-2));
    }

    final boolean needsSyncData() {
        return (this.flags & 2) != 0;
    }

    final void needsSyncData(boolean value) {
        this.flags = (short) (value ? this.flags | 2 : this.flags & (-3));
    }

    final boolean needsSyncChildren() {
        return (this.flags & 4) != 0;
    }

    public final void needsSyncChildren(boolean value) {
        this.flags = (short) (value ? this.flags | 4 : this.flags & (-5));
    }

    final boolean isOwned() {
        return (this.flags & 8) != 0;
    }

    final void isOwned(boolean value) {
        this.flags = (short) (value ? this.flags | 8 : this.flags & (-9));
    }

    final boolean isFirstChild() {
        return (this.flags & 16) != 0;
    }

    final void isFirstChild(boolean value) {
        this.flags = (short) (value ? this.flags | 16 : this.flags & (-17));
    }

    final boolean isSpecified() {
        return (this.flags & 32) != 0;
    }

    final void isSpecified(boolean value) {
        this.flags = (short) (value ? this.flags | 32 : this.flags & (-33));
    }

    final boolean internalIsIgnorableWhitespace() {
        return (this.flags & 64) != 0;
    }

    final void isIgnorableWhitespace(boolean value) {
        this.flags = (short) (value ? this.flags | 64 : this.flags & (-65));
    }

    final boolean hasStringValue() {
        return (this.flags & 128) != 0;
    }

    final void hasStringValue(boolean value) {
        this.flags = (short) (value ? this.flags | 128 : this.flags & (-129));
    }

    final boolean isNormalized() {
        return (this.flags & 256) != 0;
    }

    final void isNormalized(boolean value) {
        if (!value && isNormalized() && this.ownerNode != null) {
            this.ownerNode.isNormalized(false);
        }
        this.flags = (short) (value ? this.flags | 256 : this.flags & (-257));
    }

    final boolean isIdAttribute() {
        return (this.flags & 512) != 0;
    }

    final void isIdAttribute(boolean value) {
        this.flags = (short) (value ? this.flags | 512 : this.flags & (-513));
    }

    public String toString() {
        return Constants.RequestParameters.LEFT_BRACKETS + getNodeName() + ": " + getNodeValue() + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        if (needsSyncData()) {
            synchronizeData();
        }
        out.defaultWriteObject();
    }
}
