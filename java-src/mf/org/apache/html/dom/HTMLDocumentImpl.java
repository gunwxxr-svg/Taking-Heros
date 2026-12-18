package mf.org.apache.html.dom;

import com.safedk.android.internal.special.SpecialsBridge;
import java.io.StringWriter;
import java.lang.reflect.Constructor;
import java.util.Hashtable;
import java.util.Locale;
import mf.org.apache.xerces.dom.CoreDocumentImpl;
import mf.org.apache.xerces.dom.DocumentImpl;
import mf.org.apache.xerces.dom.ElementImpl;
import mf.org.w3c.dom.Attr;
import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.Element;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.NodeList;
import mf.org.w3c.dom.html.HTMLBodyElement;
import mf.org.w3c.dom.html.HTMLCollection;
import mf.org.w3c.dom.html.HTMLDocument;
import mf.org.w3c.dom.html.HTMLElement;
import mf.org.w3c.dom.html.HTMLFrameSetElement;
import mf.org.w3c.dom.html.HTMLHeadElement;
import mf.org.w3c.dom.html.HTMLHtmlElement;
import mf.org.w3c.dom.html.HTMLTitleElement;

/* JADX INFO: loaded from: classes3.dex */
public class HTMLDocumentImpl extends DocumentImpl implements HTMLDocument {
    private static final Class[] _elemClassSigHTML = {HTMLDocumentImpl.class, String.class};
    private static Hashtable _elementTypesHTML = null;
    private static final long serialVersionUID = 4285791750126227180L;
    private HTMLCollectionImpl _anchors;
    private HTMLCollectionImpl _applets;
    private HTMLCollectionImpl _forms;
    private HTMLCollectionImpl _images;
    private HTMLCollectionImpl _links;
    private StringWriter _writer;

    public HTMLDocumentImpl() {
        populateElementTypes();
    }

    @Override // mf.org.apache.xerces.dom.CoreDocumentImpl, mf.org.w3c.dom.Document
    public synchronized Element getDocumentElement() {
        HTMLElement hTMLElement;
        for (Node html = getFirstChild(); html != null; html = html.getNextSibling()) {
            if (html instanceof HTMLHtmlElement) {
                hTMLElement = (HTMLElement) html;
            }
        }
        Node html2 = new HTMLHtmlElementImpl(this, "HTML");
        Node child = getFirstChild();
        while (child != null) {
            Node next = child.getNextSibling();
            html2.appendChild(child);
            child = next;
        }
        appendChild(html2);
        hTMLElement = (HTMLElement) html2;
        return hTMLElement;
    }

    public synchronized HTMLElement getHead() {
        HTMLElement hTMLElement;
        Node html = getDocumentElement();
        synchronized (html) {
            Node head = html.getFirstChild();
            while (head != null && !(head instanceof HTMLHeadElement)) {
                head = head.getNextSibling();
            }
            if (head != null) {
                synchronized (head) {
                    Node child = html.getFirstChild();
                    while (child != null && child != head) {
                        Node next = child.getNextSibling();
                        head.insertBefore(child, head.getFirstChild());
                        child = next;
                    }
                }
                hTMLElement = (HTMLElement) head;
            } else {
                Node head2 = new HTMLHeadElementImpl(this, "HEAD");
                html.insertBefore(head2, html.getFirstChild());
                hTMLElement = (HTMLElement) head2;
            }
        }
        return hTMLElement;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public synchronized String getTitle() {
        String text;
        HTMLElement head = getHead();
        NodeList list = head.getElementsByTagName("TITLE");
        if (list.getLength() > 0) {
            Node title = list.item(0);
            text = ((HTMLTitleElement) title).getText();
        } else {
            text = "";
        }
        return text;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public synchronized void setTitle(String newTitle) {
        HTMLElement head = getHead();
        NodeList list = head.getElementsByTagName("TITLE");
        if (list.getLength() > 0) {
            Node title = list.item(0);
            if (title.getParentNode() != head) {
                head.appendChild(title);
            }
            ((HTMLTitleElement) title).setText(newTitle);
        } else {
            Node title2 = new HTMLTitleElementImpl(this, "TITLE");
            ((HTMLTitleElement) title2).setText(newTitle);
            head.appendChild(title2);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public synchronized HTMLElement getBody() {
        HTMLElement hTMLElement;
        Node html = getDocumentElement();
        Node head = getHead();
        synchronized (html) {
            Node body = head.getNextSibling();
            while (body != null && !(body instanceof HTMLBodyElement) && !(body instanceof HTMLFrameSetElement)) {
                body = body.getNextSibling();
            }
            if (body != null) {
                synchronized (body) {
                    Node child = head.getNextSibling();
                    while (child != null && child != body) {
                        Node next = child.getNextSibling();
                        body.insertBefore(child, body.getFirstChild());
                        child = next;
                    }
                }
                hTMLElement = (HTMLElement) body;
            } else {
                Node body2 = new HTMLBodyElementImpl(this, "BODY");
                html.appendChild(body2);
                hTMLElement = (HTMLElement) body2;
            }
        }
        return hTMLElement;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public synchronized void setBody(HTMLElement newBody) {
        synchronized (newBody) {
            Node html = getDocumentElement();
            Node head = getHead();
            synchronized (html) {
                try {
                    NodeList list = getElementsByTagName("BODY");
                    if (list.getLength() > 0) {
                        Node body = list.item(0);
                        synchronized (body) {
                            for (Node child = head; child != null; child = child.getNextSibling()) {
                                if (child instanceof Element) {
                                    if (child != body) {
                                        html.insertBefore(newBody, child);
                                    } else {
                                        html.replaceChild(newBody, body);
                                    }
                                }
                            }
                            html.appendChild(newBody);
                        }
                    } else {
                        html.appendChild(newBody);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // mf.org.apache.xerces.dom.CoreDocumentImpl, mf.org.w3c.dom.Document, mf.org.w3c.dom.html.HTMLDocument
    public synchronized Element getElementById(String elementId) {
        Element idElement;
        idElement = super.getElementById(elementId);
        if (idElement == null) {
            idElement = getElementById(elementId, this);
        }
        return idElement;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public NodeList getElementsByName(String elementName) {
        return new NameNodeListImpl(this, elementName);
    }

    @Override // mf.org.apache.xerces.dom.CoreDocumentImpl, mf.org.w3c.dom.Document
    public final NodeList getElementsByTagName(String tagName) {
        return super.getElementsByTagName(tagName.toUpperCase(Locale.ENGLISH));
    }

    @Override // mf.org.apache.xerces.dom.CoreDocumentImpl, mf.org.w3c.dom.Document
    public final NodeList getElementsByTagNameNS(String namespaceURI, String localName) {
        return (namespaceURI == null || namespaceURI.length() <= 0) ? super.getElementsByTagName(localName.toUpperCase(Locale.ENGLISH)) : super.getElementsByTagNameNS(namespaceURI, localName.toUpperCase(Locale.ENGLISH));
    }

    @Override // mf.org.apache.xerces.dom.CoreDocumentImpl
    public Element createElementNS(String namespaceURI, String qualifiedName, String localpart) throws DOMException {
        return createElementNS(namespaceURI, qualifiedName);
    }

    @Override // mf.org.apache.xerces.dom.CoreDocumentImpl, mf.org.w3c.dom.Document
    public Element createElementNS(String namespaceURI, String qualifiedName) {
        return (namespaceURI == null || namespaceURI.length() == 0) ? createElement(qualifiedName) : super.createElementNS(namespaceURI, qualifiedName);
    }

    @Override // mf.org.apache.xerces.dom.CoreDocumentImpl, mf.org.w3c.dom.Document
    public Element createElement(String tagName) throws DOMException {
        String tagName2 = tagName.toUpperCase(Locale.ENGLISH);
        Class elemClass = (Class) SpecialsBridge.hashtableGet(_elementTypesHTML, tagName2);
        if (elemClass != null) {
            try {
                Constructor cnst = elemClass.getConstructor(_elemClassSigHTML);
                return (Element) cnst.newInstance(this, tagName2);
            } catch (Exception e) {
                throw new IllegalStateException("HTM15 Tag '" + tagName2 + "' associated with an Element class that failed to construct.\n" + tagName2);
            }
        }
        return new HTMLElementImpl(this, tagName2);
    }

    @Override // mf.org.apache.xerces.dom.CoreDocumentImpl, mf.org.w3c.dom.Document
    public Attr createAttribute(String name) throws DOMException {
        return super.createAttribute(name.toLowerCase(Locale.ENGLISH));
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public String getReferrer() {
        return null;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public String getDomain() {
        return null;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public String getURL() {
        return null;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public String getCookie() {
        return null;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public void setCookie(String cookie) {
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public HTMLCollection getImages() {
        if (this._images == null) {
            this._images = new HTMLCollectionImpl(getBody(), (short) 3);
        }
        return this._images;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public HTMLCollection getApplets() {
        if (this._applets == null) {
            this._applets = new HTMLCollectionImpl(getBody(), (short) 4);
        }
        return this._applets;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public HTMLCollection getLinks() {
        if (this._links == null) {
            this._links = new HTMLCollectionImpl(getBody(), (short) 5);
        }
        return this._links;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public HTMLCollection getForms() {
        if (this._forms == null) {
            this._forms = new HTMLCollectionImpl(getBody(), (short) 2);
        }
        return this._forms;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public HTMLCollection getAnchors() {
        if (this._anchors == null) {
            this._anchors = new HTMLCollectionImpl(getBody(), (short) 1);
        }
        return this._anchors;
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public void open() {
        if (this._writer == null) {
            this._writer = new StringWriter();
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public void close() {
        if (this._writer != null) {
            this._writer = null;
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public void write(String text) {
        if (this._writer != null) {
            this._writer.write(text);
        }
    }

    @Override // mf.org.w3c.dom.html.HTMLDocument
    public void writeln(String text) {
        if (this._writer != null) {
            this._writer.write(String.valueOf(text) + "\n");
        }
    }

    @Override // mf.org.apache.xerces.dom.DocumentImpl, mf.org.apache.xerces.dom.CoreDocumentImpl, mf.org.apache.xerces.dom.ParentNode, mf.org.apache.xerces.dom.ChildNode, mf.org.apache.xerces.dom.NodeImpl, mf.org.w3c.dom.Node
    public Node cloneNode(boolean deep) {
        CoreDocumentImpl newdoc = new HTMLDocumentImpl();
        callUserDataHandlers(this, newdoc, (short) 1);
        cloneNode(newdoc, deep);
        return newdoc;
    }

    @Override // mf.org.apache.xerces.dom.CoreDocumentImpl
    protected boolean canRenameElements(String newNamespaceURI, String newNodeName, ElementImpl el) {
        if (el.getNamespaceURI() != null) {
            return newNamespaceURI != null;
        }
        Class newClass = (Class) SpecialsBridge.hashtableGet(_elementTypesHTML, newNodeName.toUpperCase(Locale.ENGLISH));
        Class oldClass = (Class) SpecialsBridge.hashtableGet(_elementTypesHTML, el.getTagName());
        return newClass == oldClass;
    }

    private Element getElementById(String elementId, Node node) {
        for (Node child = node.getFirstChild(); child != null; child = child.getNextSibling()) {
            if (child instanceof Element) {
                if (elementId.equals(((Element) child).getAttribute("id"))) {
                    return (Element) child;
                }
                Element result = getElementById(elementId, child);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }

    private static synchronized void populateElementTypes() {
        if (_elementTypesHTML == null) {
            _elementTypesHTML = new Hashtable(63);
            populateElementType("A", "HTMLAnchorElementImpl");
            populateElementType("APPLET", "HTMLAppletElementImpl");
            populateElementType("AREA", "HTMLAreaElementImpl");
            populateElementType("BASE", "HTMLBaseElementImpl");
            populateElementType("BASEFONT", "HTMLBaseFontElementImpl");
            populateElementType("BLOCKQUOTE", "HTMLQuoteElementImpl");
            populateElementType("BODY", "HTMLBodyElementImpl");
            populateElementType("BR", "HTMLBRElementImpl");
            populateElementType("BUTTON", "HTMLButtonElementImpl");
            populateElementType("DEL", "HTMLModElementImpl");
            populateElementType("DIR", "HTMLDirectoryElementImpl");
            populateElementType("DIV", "HTMLDivElementImpl");
            populateElementType("DL", "HTMLDListElementImpl");
            populateElementType("FIELDSET", "HTMLFieldSetElementImpl");
            populateElementType("FONT", "HTMLFontElementImpl");
            populateElementType("FORM", "HTMLFormElementImpl");
            populateElementType("FRAME", "HTMLFrameElementImpl");
            populateElementType("FRAMESET", "HTMLFrameSetElementImpl");
            populateElementType("HEAD", "HTMLHeadElementImpl");
            populateElementType("H1", "HTMLHeadingElementImpl");
            populateElementType("H2", "HTMLHeadingElementImpl");
            populateElementType("H3", "HTMLHeadingElementImpl");
            populateElementType("H4", "HTMLHeadingElementImpl");
            populateElementType("H5", "HTMLHeadingElementImpl");
            populateElementType("H6", "HTMLHeadingElementImpl");
            populateElementType("HR", "HTMLHRElementImpl");
            populateElementType("HTML", "HTMLHtmlElementImpl");
            populateElementType("IFRAME", "HTMLIFrameElementImpl");
            populateElementType("IMG", "HTMLImageElementImpl");
            populateElementType("INPUT", "HTMLInputElementImpl");
            populateElementType("INS", "HTMLModElementImpl");
            populateElementType("ISINDEX", "HTMLIsIndexElementImpl");
            populateElementType("LABEL", "HTMLLabelElementImpl");
            populateElementType("LEGEND", "HTMLLegendElementImpl");
            populateElementType("LI", "HTMLLIElementImpl");
            populateElementType("LINK", "HTMLLinkElementImpl");
            populateElementType("MAP", "HTMLMapElementImpl");
            populateElementType("MENU", "HTMLMenuElementImpl");
            populateElementType("META", "HTMLMetaElementImpl");
            populateElementType("OBJECT", "HTMLObjectElementImpl");
            populateElementType("OL", "HTMLOListElementImpl");
            populateElementType("OPTGROUP", "HTMLOptGroupElementImpl");
            populateElementType("OPTION", "HTMLOptionElementImpl");
            populateElementType("P", "HTMLParagraphElementImpl");
            populateElementType("PARAM", "HTMLParamElementImpl");
            populateElementType("PRE", "HTMLPreElementImpl");
            populateElementType("Q", "HTMLQuoteElementImpl");
            populateElementType("SCRIPT", "HTMLScriptElementImpl");
            populateElementType("SELECT", "HTMLSelectElementImpl");
            populateElementType("STYLE", "HTMLStyleElementImpl");
            populateElementType("TABLE", "HTMLTableElementImpl");
            populateElementType("CAPTION", "HTMLTableCaptionElementImpl");
            populateElementType("TD", "HTMLTableCellElementImpl");
            populateElementType("TH", "HTMLTableCellElementImpl");
            populateElementType("COL", "HTMLTableColElementImpl");
            populateElementType("COLGROUP", "HTMLTableColElementImpl");
            populateElementType("TR", "HTMLTableRowElementImpl");
            populateElementType("TBODY", "HTMLTableSectionElementImpl");
            populateElementType("THEAD", "HTMLTableSectionElementImpl");
            populateElementType("TFOOT", "HTMLTableSectionElementImpl");
            populateElementType("TEXTAREA", "HTMLTextAreaElementImpl");
            populateElementType("TITLE", "HTMLTitleElementImpl");
            populateElementType("UL", "HTMLUListElementImpl");
        }
    }

    private static void populateElementType(String tagName, String className) {
        try {
            SpecialsBridge.hashtablePut(_elementTypesHTML, tagName, ObjectFactory.findProviderClass("org.apache.html.dom." + className, HTMLDocumentImpl.class.getClassLoader(), true));
        } catch (Exception e) {
            throw new RuntimeException("HTM019 OpenXML Error: Could not find or execute class " + className + " implementing HTML element " + tagName + "\n" + className + "\t" + tagName);
        }
    }
}
