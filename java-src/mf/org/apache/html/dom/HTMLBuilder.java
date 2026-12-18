package mf.org.apache.html.dom;

import java.util.Vector;
import mf.org.apache.xerces.dom.ElementImpl;
import mf.org.apache.xerces.dom.ProcessingInstructionImpl;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.html.HTMLDocument;
import org.xml.sax.AttributeList;
import org.xml.sax.DocumentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes2.dex */
public class HTMLBuilder implements DocumentHandler {
    protected ElementImpl _current;
    protected HTMLDocumentImpl _document;
    protected Vector _preRootNodes;
    private boolean _ignoreWhitespace = true;
    private boolean _done = true;

    @Override // org.xml.sax.DocumentHandler
    public void startDocument() throws SAXException {
        if (!this._done) {
            throw new SAXException("HTM001 State error: startDocument fired twice on one builder.");
        }
        this._document = null;
        this._done = false;
    }

    @Override // org.xml.sax.DocumentHandler
    public void endDocument() throws SAXException {
        if (this._document == null) {
            throw new SAXException("HTM002 State error: document never started or missing document element.");
        }
        if (this._current != null) {
            throw new SAXException("HTM003 State error: document ended before end of document element.");
        }
        this._current = null;
        this._done = true;
    }

    @Override // org.xml.sax.DocumentHandler
    public synchronized void startElement(String tagName, AttributeList attrList) throws SAXException {
        ElementImpl elem;
        try {
            if (tagName == null) {
                throw new SAXException("HTM004 Argument 'tagName' is null.");
            }
            if (this._document == null) {
                this._document = new HTMLDocumentImpl();
                elem = (ElementImpl) this._document.getDocumentElement();
                this._current = elem;
                if (this._current == null) {
                    throw new SAXException("HTM005 State error: Document.getDocumentElement returns null.");
                }
                if (this._preRootNodes != null) {
                    int i = this._preRootNodes.size();
                    int i2 = i;
                    while (true) {
                        int i3 = i2 - 1;
                        if (i2 <= 0) {
                            break;
                        }
                        this._document.insertBefore((Node) this._preRootNodes.elementAt(i3), elem);
                        i2 = i3;
                    }
                    this._preRootNodes = null;
                }
            } else {
                if (this._current == null) {
                    throw new SAXException("HTM006 State error: startElement called after end of document element.");
                }
                elem = (ElementImpl) this._document.createElement(tagName);
                this._current.appendChild(elem);
                this._current = elem;
            }
            if (attrList != null) {
                for (int i4 = 0; i4 < attrList.getLength(); i4++) {
                    elem.setAttribute(attrList.getName(i4), attrList.getValue(i4));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.xml.sax.DocumentHandler
    public void endElement(String tagName) throws SAXException {
        if (this._current == null) {
            throw new SAXException("HTM007 State error: endElement called with no current node.");
        }
        if (!this._current.getNodeName().equalsIgnoreCase(tagName)) {
            throw new SAXException("HTM008 State error: mismatch in closing tag name " + tagName + "\n" + tagName);
        }
        if (this._current.getParentNode() == this._current.getOwnerDocument()) {
            this._current = null;
        } else {
            this._current = (ElementImpl) this._current.getParentNode();
        }
    }

    public void characters(String text) throws SAXException {
        if (this._current == null) {
            throw new SAXException("HTM009 State error: character data found outside of root element.");
        }
        this._current.appendChild(this._document.createTextNode(text));
    }

    @Override // org.xml.sax.DocumentHandler
    public void characters(char[] text, int start, int length) throws SAXException {
        if (this._current == null) {
            throw new SAXException("HTM010 State error: character data found outside of root element.");
        }
        this._current.appendChild(this._document.createTextNode(new String(text, start, length)));
    }

    @Override // org.xml.sax.DocumentHandler
    public void ignorableWhitespace(char[] text, int start, int length) throws SAXException {
        if (!this._ignoreWhitespace) {
            this._current.appendChild(this._document.createTextNode(new String(text, start, length)));
        }
    }

    @Override // org.xml.sax.DocumentHandler
    public void processingInstruction(String target, String instruction) throws SAXException {
        if (this._current == null && this._document == null) {
            if (this._preRootNodes == null) {
                this._preRootNodes = new Vector();
            }
            this._preRootNodes.addElement(new ProcessingInstructionImpl(null, target, instruction));
        } else if (this._current == null && this._document != null) {
            this._document.appendChild(this._document.createProcessingInstruction(target, instruction));
        } else {
            this._current.appendChild(this._document.createProcessingInstruction(target, instruction));
        }
    }

    public HTMLDocument getHTMLDocument() {
        return this._document;
    }

    @Override // org.xml.sax.DocumentHandler
    public void setDocumentLocator(Locator locator) {
    }
}
