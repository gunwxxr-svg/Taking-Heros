package mf.org.apache.xerces.impl.xs.opti;

import mf.org.w3c.dom.Attr;
import mf.org.w3c.dom.CDATASection;
import mf.org.w3c.dom.Comment;
import mf.org.w3c.dom.DOMConfiguration;
import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.DOMImplementation;
import mf.org.w3c.dom.Document;
import mf.org.w3c.dom.DocumentFragment;
import mf.org.w3c.dom.DocumentType;
import mf.org.w3c.dom.Element;
import mf.org.w3c.dom.EntityReference;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.NodeList;
import mf.org.w3c.dom.ProcessingInstruction;
import mf.org.w3c.dom.Text;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultDocument extends NodeImpl implements Document {
    private String fDocumentURI = null;

    public DefaultDocument() {
        this.nodeType = (short) 9;
    }

    @Override // mf.org.apache.xerces.impl.xs.opti.NodeImpl, mf.org.apache.xerces.impl.xs.opti.DefaultNode, mf.org.w3c.dom.Node
    public String getNodeName() {
        return "#document";
    }

    @Override // mf.org.w3c.dom.Document
    public DocumentType getDoctype() {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public DOMImplementation getImplementation() {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public Element getDocumentElement() {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public NodeList getElementsByTagName(String tagname) {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public NodeList getElementsByTagNameNS(String namespaceURI, String localName) {
        return null;
    }

    @Override // mf.org.w3c.dom.Document, mf.org.w3c.dom.html.HTMLDocument
    public Element getElementById(String elementId) {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public Node importNode(Node importedNode, boolean deep) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public Element createElement(String tagName) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public DocumentFragment createDocumentFragment() {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public Text createTextNode(String data) {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public Comment createComment(String data) {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public CDATASection createCDATASection(String data) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public ProcessingInstruction createProcessingInstruction(String target, String data) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public Attr createAttribute(String name) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public EntityReference createEntityReference(String name) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public Element createElementNS(String namespaceURI, String qualifiedName) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public Attr createAttributeNS(String namespaceURI, String qualifiedName) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public String getInputEncoding() {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public String getXmlEncoding() {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public boolean getXmlStandalone() {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public void setXmlStandalone(boolean standalone) {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public String getXmlVersion() {
        return null;
    }

    @Override // mf.org.w3c.dom.Document
    public void setXmlVersion(String version) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public boolean getStrictErrorChecking() {
        return false;
    }

    @Override // mf.org.w3c.dom.Document
    public void setStrictErrorChecking(boolean strictErrorChecking) {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public String getDocumentURI() {
        return this.fDocumentURI;
    }

    @Override // mf.org.w3c.dom.Document
    public void setDocumentURI(String documentURI) {
        this.fDocumentURI = documentURI;
    }

    @Override // mf.org.w3c.dom.Document
    public Node adoptNode(Node source) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public void normalizeDocument() {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public DOMConfiguration getDomConfig() {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.Document
    public Node renameNode(Node n, String namespaceURI, String name) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }
}
