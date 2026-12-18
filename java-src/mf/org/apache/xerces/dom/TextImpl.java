package mf.org.apache.xerces.dom;

import mf.org.w3c.dom.CharacterData;
import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.Text;

/* JADX INFO: loaded from: classes.dex */
public class TextImpl extends CharacterDataImpl implements CharacterData, Text {
    static final long serialVersionUID = -5294980852957403469L;

    public TextImpl() {
    }

    public TextImpl(CoreDocumentImpl ownerDoc, String data) {
        super(ownerDoc, data);
    }

    public void setValues(CoreDocumentImpl ownerDoc, String data) {
        this.flags = (short) 0;
        this.nextSibling = null;
        this.previousSibling = null;
        setOwnerDocument(ownerDoc);
        this.data = data;
    }

    @Override // mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public short getNodeType() {
        return (short) 3;
    }

    @Override // mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public String getNodeName() {
        return "#text";
    }

    public void setIgnorableWhitespace(boolean ignore) {
        if (needsSyncData()) {
            synchronizeData();
        }
        isIgnorableWhitespace(ignore);
    }

    @Override // mf.org.w3c.dom.Text
    public boolean isElementContentWhitespace() {
        if (needsSyncData()) {
            synchronizeData();
        }
        return internalIsIgnorableWhitespace();
    }

    @Override // mf.org.w3c.dom.Text
    public String getWholeText() {
        if (needsSyncData()) {
            synchronizeData();
        }
        StringBuffer buffer = new StringBuffer();
        if (this.data != null && this.data.length() != 0) {
            buffer.append(this.data);
        }
        getWholeTextBackward(getPreviousSibling(), buffer, getParentNode());
        String temp = buffer.toString();
        buffer.setLength(0);
        getWholeTextForward(getNextSibling(), buffer, getParentNode());
        return String.valueOf(temp) + buffer.toString();
    }

    protected void insertTextContent(StringBuffer buf) throws DOMException {
        String content = getNodeValue();
        if (content != null) {
            buf.insert(0, content);
        }
    }

    private boolean getWholeTextForward(Node node, StringBuffer buffer, Node parent) {
        boolean inEntRef = false;
        if (parent != null) {
            inEntRef = parent.getNodeType() == 5;
        }
        while (node != null) {
            short type = node.getNodeType();
            if (type == 5) {
                if (getWholeTextForward(node.getFirstChild(), buffer, node)) {
                    return true;
                }
            } else {
                if (type != 3 && type != 4) {
                    return true;
                }
                ((NodeImpl) node).getTextContent(buffer);
            }
            node = node.getNextSibling();
        }
        if (!inEntRef) {
            return false;
        }
        getWholeTextForward(parent.getNextSibling(), buffer, parent.getParentNode());
        return true;
    }

    private boolean getWholeTextBackward(Node node, StringBuffer buffer, Node parent) {
        boolean inEntRef = false;
        if (parent != null) {
            inEntRef = parent.getNodeType() == 5;
        }
        while (node != null) {
            short type = node.getNodeType();
            if (type == 5) {
                if (getWholeTextBackward(node.getLastChild(), buffer, node)) {
                    return true;
                }
            } else {
                if (type != 3 && type != 4) {
                    return true;
                }
                ((TextImpl) node).insertTextContent(buffer);
            }
            node = node.getPreviousSibling();
        }
        if (!inEntRef) {
            return false;
        }
        getWholeTextBackward(parent.getPreviousSibling(), buffer, parent.getParentNode());
        return true;
    }

    @Override // mf.org.w3c.dom.Text
    public Text replaceWholeText(String content) throws DOMException {
        Text currentNode;
        if (needsSyncData()) {
            synchronizeData();
        }
        Node parent = getParentNode();
        if (content == null || content.length() == 0) {
            if (parent == null) {
                return null;
            }
            parent.removeChild(this);
            return null;
        }
        if (ownerDocument().errorChecking) {
            if (!canModifyPrev(this)) {
                throw new DOMException((short) 7, DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (!canModifyNext(this)) {
                throw new DOMException((short) 7, DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "NO_MODIFICATION_ALLOWED_ERR", null));
            }
        }
        if (isReadOnly()) {
            Text newNode = ownerDocument().createTextNode(content);
            if (parent != null) {
                parent.insertBefore(newNode, this);
                parent.removeChild(this);
                currentNode = newNode;
            } else {
                return newNode;
            }
        } else {
            setData(content);
            currentNode = this;
        }
        Node prev = currentNode.getPreviousSibling();
        while (prev != null && (prev.getNodeType() == 3 || prev.getNodeType() == 4 || (prev.getNodeType() == 5 && hasTextOnlyChildren(prev)))) {
            parent.removeChild(prev);
            Node prev2 = currentNode;
            prev = prev2.getPreviousSibling();
        }
        Node next = currentNode.getNextSibling();
        while (next != null && (next.getNodeType() == 3 || next.getNodeType() == 4 || (next.getNodeType() == 5 && hasTextOnlyChildren(next)))) {
            parent.removeChild(next);
            Node next2 = currentNode;
            next = next2.getNextSibling();
        }
        return currentNode;
    }

    private boolean canModifyPrev(Node node) {
        boolean textLastChild = false;
        for (Node prev = node.getPreviousSibling(); prev != null; prev = prev.getPreviousSibling()) {
            short type = prev.getNodeType();
            if (type == 5) {
                Node lastChild = prev.getLastChild();
                if (lastChild == null) {
                    return false;
                }
                while (lastChild != null) {
                    short lType = lastChild.getNodeType();
                    if (lType != 3 && lType != 4) {
                        if (lType != 5) {
                            return !textLastChild;
                        }
                        if (!canModifyPrev(lastChild)) {
                            return false;
                        }
                    }
                    textLastChild = true;
                    lastChild = lastChild.getPreviousSibling();
                }
            } else if (type != 3 && type != 4) {
                return true;
            }
        }
        return true;
    }

    private boolean canModifyNext(Node node) {
        boolean textFirstChild = false;
        for (Node next = node.getNextSibling(); next != null; next = next.getNextSibling()) {
            short type = next.getNodeType();
            if (type == 5) {
                Node firstChild = next.getFirstChild();
                if (firstChild == null) {
                    return false;
                }
                while (firstChild != null) {
                    short lType = firstChild.getNodeType();
                    if (lType != 3 && lType != 4) {
                        if (lType != 5) {
                            return !textFirstChild;
                        }
                        if (!canModifyNext(firstChild)) {
                            return false;
                        }
                    }
                    textFirstChild = true;
                    firstChild = firstChild.getNextSibling();
                }
            } else if (type != 3 && type != 4) {
                return true;
            }
        }
        return true;
    }

    private boolean hasTextOnlyChildren(Node node) {
        if (node == null) {
            return false;
        }
        for (Node child = node.getFirstChild(); child != null; child = child.getNextSibling()) {
            int type = child.getNodeType();
            if (type == 5) {
                return hasTextOnlyChildren(child);
            }
            if (type != 3 && type != 4 && type != 5) {
                return false;
            }
        }
        return true;
    }

    public boolean isIgnorableWhitespace() {
        if (needsSyncData()) {
            synchronizeData();
        }
        return internalIsIgnorableWhitespace();
    }

    @Override // mf.org.w3c.dom.Text
    public Text splitText(int offset) throws DOMException {
        if (isReadOnly()) {
            throw new DOMException((short) 7, DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "NO_MODIFICATION_ALLOWED_ERR", null));
        }
        if (needsSyncData()) {
            synchronizeData();
        }
        if (offset < 0 || offset > this.data.length()) {
            throw new DOMException((short) 1, DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "INDEX_SIZE_ERR", null));
        }
        Text newText = getOwnerDocument().createTextNode(this.data.substring(offset));
        setNodeValue(this.data.substring(0, offset));
        Node parentNode = getParentNode();
        if (parentNode != null) {
            parentNode.insertBefore(newText, this.nextSibling);
        }
        return newText;
    }

    public void replaceData(String value) {
        this.data = value;
    }

    public String removeData() {
        String olddata = this.data;
        this.data = "";
        return olddata;
    }
}
