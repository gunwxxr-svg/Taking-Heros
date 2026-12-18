package mf.org.apache.xerces.dom;

import com.outfit7.talkingfriends.InterstitialTransitionScene;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;
import mf.org.apache.xerces.impl.Constants;
import mf.org.apache.xerces.impl.RevalidationHandler;
import mf.org.apache.xerces.impl.dtd.XMLDTDLoader;
import mf.org.apache.xerces.impl.dtd.XMLDTDValidator;
import mf.org.apache.xerces.impl.dv.XSSimpleType;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import mf.org.apache.xerces.impl.xs.util.SimpleLocator;
import mf.org.apache.xerces.jaxp.JAXPConstants;
import mf.org.apache.xerces.util.AugmentationsImpl;
import mf.org.apache.xerces.util.NamespaceSupport;
import mf.org.apache.xerces.util.SymbolTable;
import mf.org.apache.xerces.util.XML11Char;
import mf.org.apache.xerces.util.XMLChar;
import mf.org.apache.xerces.util.XMLSymbols;
import mf.org.apache.xerces.xni.Augmentations;
import mf.org.apache.xerces.xni.NamespaceContext;
import mf.org.apache.xerces.xni.QName;
import mf.org.apache.xerces.xni.XMLAttributes;
import mf.org.apache.xerces.xni.XMLDocumentHandler;
import mf.org.apache.xerces.xni.XMLLocator;
import mf.org.apache.xerces.xni.XMLResourceIdentifier;
import mf.org.apache.xerces.xni.XMLString;
import mf.org.apache.xerces.xni.XNIException;
import mf.org.apache.xerces.xni.parser.XMLComponent;
import mf.org.apache.xerces.xni.parser.XMLDocumentSource;
import mf.org.apache.xerces.xs.AttributePSVI;
import mf.org.apache.xerces.xs.ElementPSVI;
import mf.org.apache.xerces.xs.XSSimpleTypeDefinition;
import mf.org.apache.xerces.xs.XSTypeDefinition;
import mf.org.w3c.dom.Attr;
import mf.org.w3c.dom.Comment;
import mf.org.w3c.dom.DOMErrorHandler;
import mf.org.w3c.dom.Document;
import mf.org.w3c.dom.DocumentType;
import mf.org.w3c.dom.Element;
import mf.org.w3c.dom.Entity;
import mf.org.w3c.dom.NamedNodeMap;
import mf.org.w3c.dom.Node;
import mf.org.w3c.dom.NodeList;
import mf.org.w3c.dom.ProcessingInstruction;
import mf.org.w3c.dom.Text;

/* JADX INFO: loaded from: classes5.dex */
public class DOMNormalizer implements XMLDocumentHandler {
    protected static final boolean DEBUG = false;
    protected static final boolean DEBUG_EVENTS = false;
    protected static final boolean DEBUG_ND = false;
    protected static final String PREFIX = "NS";
    protected DOMErrorHandler fErrorHandler;
    protected SymbolTable fSymbolTable;
    protected RevalidationHandler fValidationHandler;
    public static final RuntimeException abort = new RuntimeException();
    public static final XMLString EMPTY_STRING = new XMLString();
    protected DOMConfigurationImpl fConfiguration = null;
    protected CoreDocumentImpl fDocument = null;
    protected final XMLAttributesProxy fAttrProxy = new XMLAttributesProxy();
    protected final QName fQName = new QName();
    private final DOMErrorImpl fError = new DOMErrorImpl();
    protected boolean fNamespaceValidation = false;
    protected boolean fPSVI = false;
    protected final NamespaceContext fNamespaceContext = new NamespaceSupport();
    protected final NamespaceContext fLocalNSBinder = new NamespaceSupport();
    protected final ArrayList fAttributeList = new ArrayList(5);
    protected final DOMLocatorImpl fLocator = new DOMLocatorImpl();
    protected Node fCurrentNode = null;
    private final QName fAttrQName = new QName();
    final XMLString fNormalizedValue = new XMLString(new char[16], 0, 0);
    private boolean fAllWhitespace = false;

    protected void normalizeDocument(CoreDocumentImpl document, DOMConfigurationImpl config) {
        String str;
        this.fDocument = document;
        this.fConfiguration = config;
        this.fAllWhitespace = false;
        this.fNamespaceValidation = false;
        String xmlVersion = this.fDocument.getXmlVersion();
        String schemaType = null;
        String[] schemaLocations = null;
        this.fSymbolTable = (SymbolTable) this.fConfiguration.getProperty("http://apache.org/xml/properties/internal/symbol-table");
        this.fNamespaceContext.reset();
        this.fNamespaceContext.declarePrefix(XMLSymbols.EMPTY_STRING, null);
        if ((this.fConfiguration.features & 64) != 0) {
            String schemaLang = (String) this.fConfiguration.getProperty(JAXPConstants.JAXP_SCHEMA_LANGUAGE);
            if (schemaLang != null && schemaLang.equals(Constants.NS_XMLSCHEMA)) {
                schemaType = "http://www.w3.org/2001/XMLSchema";
                this.fValidationHandler = CoreDOMImplementationImpl.singleton.getValidator("http://www.w3.org/2001/XMLSchema", xmlVersion);
                this.fConfiguration.setFeature("http://apache.org/xml/features/validation/schema", true);
                this.fConfiguration.setFeature("http://apache.org/xml/features/validation/schema-full-checking", true);
                this.fNamespaceValidation = true;
                this.fPSVI = (this.fConfiguration.features & XSSimpleTypeDefinition.FACET_MINEXCLUSIVE) != 0;
            } else {
                schemaType = "http://www.w3.org/TR/REC-xml";
                if (schemaLang != null) {
                    schemaLocations = (String[]) this.fConfiguration.getProperty(JAXPConstants.JAXP_SCHEMA_SOURCE);
                }
                this.fConfiguration.setDTDValidatorFactory(xmlVersion);
                this.fValidationHandler = CoreDOMImplementationImpl.singleton.getValidator("http://www.w3.org/TR/REC-xml", xmlVersion);
                this.fPSVI = false;
            }
            this.fConfiguration.setFeature("http://xml.org/sax/features/validation", true);
            this.fDocument.clearIdentifiers();
            if (this.fValidationHandler != null) {
                ((XMLComponent) this.fValidationHandler).reset(this.fConfiguration);
            }
        } else {
            this.fValidationHandler = null;
        }
        this.fErrorHandler = (DOMErrorHandler) this.fConfiguration.getParameter(Constants.DOM_ERROR_HANDLER);
        if (this.fValidationHandler != null) {
            this.fValidationHandler.setDocumentHandler(this);
            this.fValidationHandler.startDocument(new SimpleLocator(this.fDocument.fDocumentURI, this.fDocument.fDocumentURI, -1, -1), this.fDocument.encoding, this.fNamespaceContext, null);
            this.fValidationHandler.xmlDecl(this.fDocument.getXmlVersion(), this.fDocument.getXmlEncoding(), this.fDocument.getXmlStandalone() ? "yes" : "no", null);
        }
        if (schemaType == "http://www.w3.org/TR/REC-xml") {
            if (schemaLocations != null) {
                try {
                    str = schemaLocations[0];
                } catch (RuntimeException e) {
                    if (this.fValidationHandler != null) {
                        this.fValidationHandler.setDocumentHandler(null);
                        CoreDOMImplementationImpl.singleton.releaseValidator(schemaType, xmlVersion, this.fValidationHandler);
                        this.fValidationHandler = null;
                    }
                    if (e != abort) {
                        throw e;
                    }
                    return;
                }
            } else {
                str = null;
            }
            processDTD(xmlVersion, str);
        }
        Node kid = this.fDocument.getFirstChild();
        while (kid != null) {
            Node next = kid.getNextSibling();
            Node kid2 = normalizeNode(kid);
            if (kid2 != null) {
                next = kid2;
            }
            kid = next;
        }
        if (this.fValidationHandler != null) {
            this.fValidationHandler.endDocument(null);
            this.fValidationHandler.setDocumentHandler(null);
            CoreDOMImplementationImpl.singleton.releaseValidator(schemaType, xmlVersion, this.fValidationHandler);
            this.fValidationHandler = null;
        }
    }

    protected Node normalizeNode(Node node) {
        boolean wellformed;
        Node nextSibling;
        boolean wellformed2;
        boolean wellformed3;
        int type = node.getNodeType();
        this.fLocator.fRelatedNode = node;
        switch (type) {
            case 1:
                if (this.fDocument.errorChecking && (this.fConfiguration.features & XSSimpleTypeDefinition.FACET_MININCLUSIVE) != 0 && this.fDocument.isXMLVersionChanged()) {
                    if (this.fNamespaceValidation) {
                        wellformed3 = CoreDocumentImpl.isValidQName(node.getPrefix(), node.getLocalName(), this.fDocument.isXML11Version());
                    } else {
                        wellformed3 = CoreDocumentImpl.isXMLName(node.getNodeName(), this.fDocument.isXML11Version());
                    }
                    if (!wellformed3) {
                        String msg = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "wf-invalid-character-in-node-name", new Object[]{"Element", node.getNodeName()});
                        reportDOMError(this.fErrorHandler, this.fError, this.fLocator, msg, (short) 2, "wf-invalid-character-in-node-name");
                    }
                }
                this.fNamespaceContext.pushContext();
                this.fLocalNSBinder.reset();
                ElementImpl elem = (ElementImpl) node;
                if (elem.needsSyncChildren()) {
                    elem.synchronizeChildren();
                }
                AttributeMap attributes = elem.hasAttributes() ? (AttributeMap) elem.getAttributes() : null;
                if ((this.fConfiguration.features & 1) != 0) {
                    namespaceFixUp(elem, attributes);
                    if ((this.fConfiguration.features & XSSimpleTypeDefinition.FACET_TOTALDIGITS) == 0 && attributes != null) {
                        int i = 0;
                        while (i < attributes.getLength()) {
                            Attr att = (Attr) attributes.getItem(i);
                            if (XMLSymbols.PREFIX_XMLNS.equals(att.getPrefix()) || XMLSymbols.PREFIX_XMLNS.equals(att.getName())) {
                                elem.removeAttributeNode(att);
                                i--;
                            }
                            i++;
                        }
                    }
                } else if (attributes != null) {
                    for (int i2 = 0; i2 < attributes.getLength(); i2++) {
                        Attr attr = (Attr) attributes.item(i2);
                        attr.normalize();
                        if (this.fDocument.errorChecking && (this.fConfiguration.features & XSSimpleTypeDefinition.FACET_MININCLUSIVE) != 0) {
                            isAttrValueWF(this.fErrorHandler, this.fError, this.fLocator, attributes, attr, attr.getValue(), this.fDocument.isXML11Version());
                            if (this.fDocument.isXMLVersionChanged()) {
                                if (this.fNamespaceValidation) {
                                    wellformed2 = CoreDocumentImpl.isValidQName(node.getPrefix(), node.getLocalName(), this.fDocument.isXML11Version());
                                } else {
                                    wellformed2 = CoreDocumentImpl.isXMLName(node.getNodeName(), this.fDocument.isXML11Version());
                                }
                                if (!wellformed2) {
                                    String msg2 = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "wf-invalid-character-in-node-name", new Object[]{"Attr", node.getNodeName()});
                                    reportDOMError(this.fErrorHandler, this.fError, this.fLocator, msg2, (short) 2, "wf-invalid-character-in-node-name");
                                }
                            }
                        }
                    }
                }
                if (this.fValidationHandler != null) {
                    this.fAttrProxy.setAttributes(attributes, this.fDocument, elem);
                    updateQName(elem, this.fQName);
                    this.fConfiguration.fErrorHandlerWrapper.fCurrentNode = node;
                    this.fCurrentNode = node;
                    this.fValidationHandler.startElement(this.fQName, this.fAttrProxy, null);
                }
                Node kid = elem.getFirstChild();
                while (kid != null) {
                    Node next = kid.getNextSibling();
                    Node kid2 = normalizeNode(kid);
                    if (kid2 != null) {
                        next = kid2;
                    }
                    kid = next;
                }
                if (this.fValidationHandler != null) {
                    updateQName(elem, this.fQName);
                    this.fConfiguration.fErrorHandlerWrapper.fCurrentNode = node;
                    this.fCurrentNode = node;
                    this.fValidationHandler.endElement(this.fQName, null);
                }
                this.fNamespaceContext.popContext();
                break;
            case 3:
                Node next2 = node.getNextSibling();
                if (next2 != null && next2.getNodeType() == 3) {
                    ((Text) node).appendData(next2.getNodeValue());
                    node.getParentNode().removeChild(next2);
                    return node;
                }
                if (node.getNodeValue().length() == 0) {
                    node.getParentNode().removeChild(node);
                } else {
                    short nextType = next2 != null ? next2.getNodeType() : (short) -1;
                    if (nextType == -1 || (((this.fConfiguration.features & 4) != 0 || nextType != 6) && (((this.fConfiguration.features & 32) != 0 || nextType != 8) && ((this.fConfiguration.features & 8) != 0 || nextType != 4)))) {
                        if (this.fDocument.errorChecking && (this.fConfiguration.features & XSSimpleTypeDefinition.FACET_MININCLUSIVE) != 0) {
                            isXMLCharWF(this.fErrorHandler, this.fError, this.fLocator, node.getNodeValue(), this.fDocument.isXML11Version());
                        }
                        if (this.fValidationHandler != null) {
                            this.fConfiguration.fErrorHandlerWrapper.fCurrentNode = node;
                            this.fCurrentNode = node;
                            this.fValidationHandler.characterData(node.getNodeValue(), null);
                            if (!this.fNamespaceValidation) {
                                if (this.fAllWhitespace) {
                                    this.fAllWhitespace = false;
                                    ((TextImpl) node).setIgnorableWhitespace(true);
                                } else {
                                    ((TextImpl) node).setIgnorableWhitespace(false);
                                }
                            }
                        }
                    }
                }
                break;
                break;
            case 4:
                if ((this.fConfiguration.features & 8) == 0) {
                    Node prevSibling = node.getPreviousSibling();
                    if (prevSibling != null && prevSibling.getNodeType() == 3) {
                        ((Text) prevSibling).appendData(node.getNodeValue());
                        node.getParentNode().removeChild(node);
                        return prevSibling;
                    }
                    Text text = this.fDocument.createTextNode(node.getNodeValue());
                    Node parent = node.getParentNode();
                    parent.replaceChild(text, node);
                    return text;
                }
                if (this.fValidationHandler != null) {
                    this.fConfiguration.fErrorHandlerWrapper.fCurrentNode = node;
                    this.fCurrentNode = node;
                    this.fValidationHandler.startCDATA(null);
                    this.fValidationHandler.characterData(node.getNodeValue(), null);
                    this.fValidationHandler.endCDATA(null);
                }
                String value = node.getNodeValue();
                if ((this.fConfiguration.features & 16) != 0) {
                    Node parent2 = node.getParentNode();
                    if (this.fDocument.errorChecking) {
                        isXMLCharWF(this.fErrorHandler, this.fError, this.fLocator, node.getNodeValue(), this.fDocument.isXML11Version());
                    }
                    while (true) {
                        int index = value.indexOf("]]>");
                        if (index >= 0) {
                            node.setNodeValue(value.substring(0, index + 2));
                            value = value.substring(index + 2);
                            Node firstSplitNode = node;
                            Node newChild = this.fDocument.createCDATASection(value);
                            parent2.insertBefore(newChild, node.getNextSibling());
                            node = newChild;
                            this.fLocator.fRelatedNode = firstSplitNode;
                            String msg3 = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "cdata-sections-splitted", null);
                            reportDOMError(this.fErrorHandler, this.fError, this.fLocator, msg3, (short) 1, "cdata-sections-splitted");
                        }
                    }
                } else if (this.fDocument.errorChecking) {
                    isCDataWF(this.fErrorHandler, this.fError, this.fLocator, value, this.fDocument.isXML11Version());
                }
                break;
                break;
            case 5:
                if ((this.fConfiguration.features & 4) == 0) {
                    Node prevSibling2 = node.getPreviousSibling();
                    Node parent3 = node.getParentNode();
                    ((EntityReferenceImpl) node).setReadOnly(false, true);
                    expandEntityRef(parent3, node);
                    parent3.removeChild(node);
                    Node next3 = prevSibling2 != null ? prevSibling2.getNextSibling() : parent3.getFirstChild();
                    return (prevSibling2 == null || next3 == null || prevSibling2.getNodeType() != 3 || next3.getNodeType() != 3) ? next3 : prevSibling2;
                }
                if (this.fDocument.errorChecking && (this.fConfiguration.features & XSSimpleTypeDefinition.FACET_MININCLUSIVE) != 0 && this.fDocument.isXMLVersionChanged()) {
                    CoreDocumentImpl.isXMLName(node.getNodeName(), this.fDocument.isXML11Version());
                }
                break;
                break;
            case 7:
                if (this.fDocument.errorChecking && (this.fConfiguration.features & XSSimpleTypeDefinition.FACET_MININCLUSIVE) != 0) {
                    ProcessingInstruction pinode = (ProcessingInstruction) node;
                    String target = pinode.getTarget();
                    if (this.fDocument.isXML11Version()) {
                        wellformed = XML11Char.isXML11ValidName(target);
                    } else {
                        wellformed = XMLChar.isValidName(target);
                    }
                    if (!wellformed) {
                        String msg4 = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "wf-invalid-character-in-node-name", new Object[]{"Element", node.getNodeName()});
                        reportDOMError(this.fErrorHandler, this.fError, this.fLocator, msg4, (short) 2, "wf-invalid-character-in-node-name");
                    }
                    isXMLCharWF(this.fErrorHandler, this.fError, this.fLocator, pinode.getData(), this.fDocument.isXML11Version());
                }
                if (this.fValidationHandler != null) {
                    this.fValidationHandler.processingInstruction(((ProcessingInstruction) node).getTarget(), EMPTY_STRING, null);
                }
                break;
            case 8:
                if ((this.fConfiguration.features & 32) == 0) {
                    Node prevSibling3 = node.getPreviousSibling();
                    Node parent4 = node.getParentNode();
                    parent4.removeChild(node);
                    if (prevSibling3 != null && prevSibling3.getNodeType() == 3 && (nextSibling = prevSibling3.getNextSibling()) != null && nextSibling.getNodeType() == 3) {
                        ((TextImpl) nextSibling).insertData(0, prevSibling3.getNodeValue());
                        parent4.removeChild(prevSibling3);
                        return nextSibling;
                    }
                } else {
                    if (this.fDocument.errorChecking && (this.fConfiguration.features & XSSimpleTypeDefinition.FACET_MININCLUSIVE) != 0) {
                        String commentdata = ((Comment) node).getData();
                        isCommentWF(this.fErrorHandler, this.fError, this.fLocator, commentdata, this.fDocument.isXML11Version());
                    }
                    if (this.fValidationHandler != null) {
                        this.fValidationHandler.comment(EMPTY_STRING, null);
                    }
                }
                break;
        }
        return null;
    }

    private void processDTD(String xmlVersion, String schemaLocation) {
        String rootName;
        String publicId = null;
        String systemId = schemaLocation;
        String baseSystemId = this.fDocument.getDocumentURI();
        String internalSubset = null;
        DocumentType docType = this.fDocument.getDoctype();
        if (docType != null) {
            rootName = docType.getName();
            publicId = docType.getPublicId();
            if (systemId == null || systemId.length() == 0) {
                systemId = docType.getSystemId();
            }
            internalSubset = docType.getInternalSubset();
        } else {
            Element elem = this.fDocument.getDocumentElement();
            if (elem != null) {
                rootName = elem.getNodeName();
                if (systemId == null || systemId.length() == 0) {
                    return;
                }
            } else {
                return;
            }
        }
        XMLDTDLoader loader = null;
        try {
            this.fValidationHandler.doctypeDecl(rootName, publicId, systemId, null);
            loader = CoreDOMImplementationImpl.singleton.getDTDLoader(xmlVersion);
            loader.setFeature("http://xml.org/sax/features/validation", true);
            loader.setEntityResolver(this.fConfiguration.getEntityResolver());
            loader.setErrorHandler(this.fConfiguration.getErrorHandler());
            loader.loadGrammarWithContext((XMLDTDValidator) this.fValidationHandler, rootName, publicId, systemId, baseSystemId, internalSubset);
        } catch (IOException e) {
        } finally {
            if (loader != null) {
                CoreDOMImplementationImpl.singleton.releaseDTDLoader(xmlVersion, loader);
            }
        }
    }

    protected final void expandEntityRef(Node parent, Node reference) {
        Node kid = reference.getFirstChild();
        while (kid != null) {
            Node next = kid.getNextSibling();
            parent.insertBefore(kid, reference);
            kid = next;
        }
    }

    protected final void namespaceFixUp(ElementImpl element, AttributeMap attributes) {
        boolean wellformed;
        if (attributes != null) {
            for (int k = 0; k < attributes.getLength(); k++) {
                Attr attr = (Attr) attributes.getItem(k);
                String uri = attr.getNamespaceURI();
                if (uri != null && uri.equals(NamespaceContext.XMLNS_URI)) {
                    String value = attr.getNodeValue();
                    if (value == null) {
                        value = XMLSymbols.EMPTY_STRING;
                    }
                    if (this.fDocument.errorChecking && value.equals(NamespaceContext.XMLNS_URI)) {
                        this.fLocator.fRelatedNode = attr;
                        String msg = DOMMessageFormatter.formatMessage("http://www.w3.org/TR/1998/REC-xml-19980210", "CantBindXMLNS", null);
                        reportDOMError(this.fErrorHandler, this.fError, this.fLocator, msg, (short) 2, "CantBindXMLNS");
                    } else {
                        String prefix = attr.getPrefix();
                        String prefix2 = (prefix == null || prefix.length() == 0) ? XMLSymbols.EMPTY_STRING : this.fSymbolTable.addSymbol(prefix);
                        String localpart = this.fSymbolTable.addSymbol(attr.getLocalName());
                        if (prefix2 == XMLSymbols.PREFIX_XMLNS) {
                            String value2 = this.fSymbolTable.addSymbol(value);
                            if (value2.length() != 0) {
                                this.fNamespaceContext.declarePrefix(localpart, value2);
                            }
                        } else {
                            String value3 = this.fSymbolTable.addSymbol(value);
                            NamespaceContext namespaceContext = this.fNamespaceContext;
                            String str = XMLSymbols.EMPTY_STRING;
                            if (value3.length() == 0) {
                                value3 = null;
                            }
                            namespaceContext.declarePrefix(str, value3);
                        }
                    }
                }
            }
        }
        String uri2 = element.getNamespaceURI();
        String prefix3 = element.getPrefix();
        if (uri2 != null) {
            String uri3 = this.fSymbolTable.addSymbol(uri2);
            String prefix4 = (prefix3 == null || prefix3.length() == 0) ? XMLSymbols.EMPTY_STRING : this.fSymbolTable.addSymbol(prefix3);
            if (this.fNamespaceContext.getURI(prefix4) != uri3) {
                addNamespaceDecl(prefix4, uri3, element);
                this.fLocalNSBinder.declarePrefix(prefix4, uri3);
                this.fNamespaceContext.declarePrefix(prefix4, uri3);
            }
        } else if (element.getLocalName() == null) {
            if (this.fNamespaceValidation) {
                String msg2 = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "NullLocalElementName", new Object[]{element.getNodeName()});
                reportDOMError(this.fErrorHandler, this.fError, this.fLocator, msg2, (short) 3, "NullLocalElementName");
            } else {
                String msg3 = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "NullLocalElementName", new Object[]{element.getNodeName()});
                reportDOMError(this.fErrorHandler, this.fError, this.fLocator, msg3, (short) 2, "NullLocalElementName");
            }
        } else {
            String uri4 = this.fNamespaceContext.getURI(XMLSymbols.EMPTY_STRING);
            if (uri4 != null && uri4.length() > 0) {
                addNamespaceDecl(XMLSymbols.EMPTY_STRING, XMLSymbols.EMPTY_STRING, element);
                this.fLocalNSBinder.declarePrefix(XMLSymbols.EMPTY_STRING, null);
                this.fNamespaceContext.declarePrefix(XMLSymbols.EMPTY_STRING, null);
            }
        }
        if (attributes != null) {
            attributes.cloneMap(this.fAttributeList);
            for (int i = 0; i < this.fAttributeList.size(); i++) {
                Attr attr2 = (Attr) this.fAttributeList.get(i);
                this.fLocator.fRelatedNode = attr2;
                attr2.normalize();
                String value4 = attr2.getValue();
                String uri5 = attr2.getNamespaceURI();
                if (value4 == null) {
                    value4 = XMLSymbols.EMPTY_STRING;
                }
                if (this.fDocument.errorChecking && (this.fConfiguration.features & XSSimpleTypeDefinition.FACET_MININCLUSIVE) != 0) {
                    isAttrValueWF(this.fErrorHandler, this.fError, this.fLocator, attributes, attr2, value4, this.fDocument.isXML11Version());
                    if (this.fDocument.isXMLVersionChanged()) {
                        if (this.fNamespaceValidation) {
                            wellformed = CoreDocumentImpl.isValidQName(attr2.getPrefix(), attr2.getLocalName(), this.fDocument.isXML11Version());
                        } else {
                            wellformed = CoreDocumentImpl.isXMLName(attr2.getNodeName(), this.fDocument.isXML11Version());
                        }
                        if (!wellformed) {
                            String msg4 = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "wf-invalid-character-in-node-name", new Object[]{"Attr", attr2.getNodeName()});
                            reportDOMError(this.fErrorHandler, this.fError, this.fLocator, msg4, (short) 2, "wf-invalid-character-in-node-name");
                        }
                    }
                }
                if (uri5 != null) {
                    String prefix5 = attr2.getPrefix();
                    String prefix6 = (prefix5 == null || prefix5.length() == 0) ? XMLSymbols.EMPTY_STRING : this.fSymbolTable.addSymbol(prefix5);
                    this.fSymbolTable.addSymbol(attr2.getLocalName());
                    if (uri5 == null || !uri5.equals(NamespaceContext.XMLNS_URI)) {
                        ((AttrImpl) attr2).setIdAttribute(false);
                        String uri6 = this.fSymbolTable.addSymbol(uri5);
                        String declaredURI = this.fNamespaceContext.getURI(prefix6);
                        if (prefix6 == XMLSymbols.EMPTY_STRING || declaredURI != uri6) {
                            String declaredPrefix = this.fNamespaceContext.getPrefix(uri6);
                            if (declaredPrefix != null && declaredPrefix != XMLSymbols.EMPTY_STRING) {
                                prefix6 = declaredPrefix;
                            } else {
                                if (prefix6 == XMLSymbols.EMPTY_STRING || this.fLocalNSBinder.getURI(prefix6) != null) {
                                    int counter = 1 + 1;
                                    prefix6 = this.fSymbolTable.addSymbol(PREFIX + 1);
                                    while (true) {
                                        int counter2 = counter;
                                        if (this.fLocalNSBinder.getURI(prefix6) == null) {
                                            break;
                                        }
                                        counter = counter2 + 1;
                                        prefix6 = this.fSymbolTable.addSymbol(PREFIX + counter2);
                                    }
                                }
                                addNamespaceDecl(prefix6, uri6, element);
                                this.fLocalNSBinder.declarePrefix(prefix6, this.fSymbolTable.addSymbol(value4));
                                this.fNamespaceContext.declarePrefix(prefix6, uri6);
                            }
                            attr2.setPrefix(prefix6);
                        }
                    }
                } else {
                    ((AttrImpl) attr2).setIdAttribute(false);
                    if (attr2.getLocalName() == null) {
                        if (this.fNamespaceValidation) {
                            String msg5 = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "NullLocalAttrName", new Object[]{attr2.getNodeName()});
                            reportDOMError(this.fErrorHandler, this.fError, this.fLocator, msg5, (short) 3, "NullLocalAttrName");
                        } else {
                            String msg6 = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "NullLocalAttrName", new Object[]{attr2.getNodeName()});
                            reportDOMError(this.fErrorHandler, this.fError, this.fLocator, msg6, (short) 2, "NullLocalAttrName");
                        }
                    }
                }
            }
        }
    }

    protected final void addNamespaceDecl(String prefix, String uri, ElementImpl element) {
        if (prefix == XMLSymbols.EMPTY_STRING) {
            element.setAttributeNS(NamespaceContext.XMLNS_URI, XMLSymbols.PREFIX_XMLNS, uri);
        } else {
            element.setAttributeNS(NamespaceContext.XMLNS_URI, "xmlns:" + prefix, uri);
        }
    }

    public static final void isCDataWF(DOMErrorHandler errorHandler, DOMErrorImpl error, DOMLocatorImpl locator, String datavalue, boolean isXML11Version) {
        int count;
        int count2;
        if (datavalue != null && datavalue.length() != 0) {
            char[] dataarray = datavalue.toCharArray();
            int datalength = dataarray.length;
            if (isXML11Version) {
                int i = 0;
                while (i < datalength) {
                    int i2 = i + 1;
                    char c = dataarray[i];
                    if (XML11Char.isXML11Invalid(c)) {
                        if (XMLChar.isHighSurrogate(c) && i2 < datalength) {
                            i = i2 + 1;
                            char c2 = dataarray[i2];
                            if (!XMLChar.isLowSurrogate(c2) || !XMLChar.isSupplemental(XMLChar.supplemental(c, c2))) {
                                i2 = i;
                            }
                        }
                        String msg = DOMMessageFormatter.formatMessage("http://www.w3.org/TR/1998/REC-xml-19980210", "InvalidCharInCDSect", new Object[]{Integer.toString(c, 16)});
                        reportDOMError(errorHandler, error, locator, msg, (short) 2, "wf-invalid-character");
                        i = i2;
                    } else {
                        if (c == ']' && (count2 = i2) < datalength && dataarray[count2] == ']') {
                            do {
                                count2++;
                                if (count2 >= datalength) {
                                    break;
                                }
                            } while (dataarray[count2] == ']');
                            if (count2 < datalength && dataarray[count2] == '>') {
                                String msg2 = DOMMessageFormatter.formatMessage("http://www.w3.org/TR/1998/REC-xml-19980210", "CDEndInContent", null);
                                reportDOMError(errorHandler, error, locator, msg2, (short) 2, "wf-invalid-character");
                            }
                        }
                        i = i2;
                    }
                }
                return;
            }
            int i3 = 0;
            while (i3 < datalength) {
                int i4 = i3 + 1;
                char c3 = dataarray[i3];
                if (XMLChar.isInvalid(c3)) {
                    if (XMLChar.isHighSurrogate(c3) && i4 < datalength) {
                        i3 = i4 + 1;
                        char c4 = dataarray[i4];
                        if (!XMLChar.isLowSurrogate(c4) || !XMLChar.isSupplemental(XMLChar.supplemental(c3, c4))) {
                            i4 = i3;
                        }
                    }
                    String msg3 = DOMMessageFormatter.formatMessage("http://www.w3.org/TR/1998/REC-xml-19980210", "InvalidCharInCDSect", new Object[]{Integer.toString(c3, 16)});
                    reportDOMError(errorHandler, error, locator, msg3, (short) 2, "wf-invalid-character");
                    i3 = i4;
                } else {
                    if (c3 == ']' && (count = i4) < datalength && dataarray[count] == ']') {
                        do {
                            count++;
                            if (count >= datalength) {
                                break;
                            }
                        } while (dataarray[count] == ']');
                        if (count < datalength && dataarray[count] == '>') {
                            String msg4 = DOMMessageFormatter.formatMessage("http://www.w3.org/TR/1998/REC-xml-19980210", "CDEndInContent", null);
                            reportDOMError(errorHandler, error, locator, msg4, (short) 2, "wf-invalid-character");
                        }
                    }
                    i3 = i4;
                }
            }
        }
    }

    public static final void isXMLCharWF(DOMErrorHandler errorHandler, DOMErrorImpl error, DOMLocatorImpl locator, String datavalue, boolean isXML11Version) {
        if (datavalue != null && datavalue.length() != 0) {
            char[] dataarray = datavalue.toCharArray();
            int datalength = dataarray.length;
            if (isXML11Version) {
                int i = 0;
                while (i < datalength) {
                    int i2 = i + 1;
                    if (XML11Char.isXML11Invalid(dataarray[i])) {
                        char ch = dataarray[i2 - 1];
                        if (XMLChar.isHighSurrogate(ch) && i2 < datalength) {
                            i = i2 + 1;
                            char ch2 = dataarray[i2];
                            if (!XMLChar.isLowSurrogate(ch2) || !XMLChar.isSupplemental(XMLChar.supplemental(ch, ch2))) {
                                i2 = i;
                            }
                        }
                        String msg = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "InvalidXMLCharInDOM", new Object[]{Integer.toString(dataarray[i2 - 1], 16)});
                        reportDOMError(errorHandler, error, locator, msg, (short) 2, "wf-invalid-character");
                    }
                    i = i2;
                }
                return;
            }
            int i3 = 0;
            while (i3 < datalength) {
                int i4 = i3 + 1;
                if (XMLChar.isInvalid(dataarray[i3])) {
                    char ch3 = dataarray[i4 - 1];
                    if (XMLChar.isHighSurrogate(ch3) && i4 < datalength) {
                        i3 = i4 + 1;
                        char ch4 = dataarray[i4];
                        if (!XMLChar.isLowSurrogate(ch4) || !XMLChar.isSupplemental(XMLChar.supplemental(ch3, ch4))) {
                            i4 = i3;
                        }
                    }
                    String msg2 = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "InvalidXMLCharInDOM", new Object[]{Integer.toString(dataarray[i4 - 1], 16)});
                    reportDOMError(errorHandler, error, locator, msg2, (short) 2, "wf-invalid-character");
                }
                i3 = i4;
            }
        }
    }

    public static final void isCommentWF(DOMErrorHandler errorHandler, DOMErrorImpl error, DOMLocatorImpl locator, String datavalue, boolean isXML11Version) {
        if (datavalue != null && datavalue.length() != 0) {
            char[] dataarray = datavalue.toCharArray();
            int datalength = dataarray.length;
            if (isXML11Version) {
                int i = 0;
                while (i < datalength) {
                    int i2 = i + 1;
                    char c = dataarray[i];
                    if (XML11Char.isXML11Invalid(c)) {
                        if (XMLChar.isHighSurrogate(c) && i2 < datalength) {
                            i = i2 + 1;
                            char c2 = dataarray[i2];
                            if (!XMLChar.isLowSurrogate(c2) || !XMLChar.isSupplemental(XMLChar.supplemental(c, c2))) {
                                i2 = i;
                            }
                        }
                        String msg = DOMMessageFormatter.formatMessage("http://www.w3.org/TR/1998/REC-xml-19980210", "InvalidCharInComment", new Object[]{Integer.toString(dataarray[i2 - 1], 16)});
                        reportDOMError(errorHandler, error, locator, msg, (short) 2, "wf-invalid-character");
                        i = i2;
                    } else {
                        if (c == '-' && i2 < datalength && dataarray[i2] == '-') {
                            String msg2 = DOMMessageFormatter.formatMessage("http://www.w3.org/TR/1998/REC-xml-19980210", "DashDashInComment", null);
                            reportDOMError(errorHandler, error, locator, msg2, (short) 2, "wf-invalid-character");
                        }
                        i = i2;
                    }
                }
                return;
            }
            int i3 = 0;
            while (i3 < datalength) {
                int i4 = i3 + 1;
                char c3 = dataarray[i3];
                if (XMLChar.isInvalid(c3)) {
                    if (XMLChar.isHighSurrogate(c3) && i4 < datalength) {
                        i3 = i4 + 1;
                        char c4 = dataarray[i4];
                        if (!XMLChar.isLowSurrogate(c4) || !XMLChar.isSupplemental(XMLChar.supplemental(c3, c4))) {
                            i4 = i3;
                        }
                    }
                    String msg3 = DOMMessageFormatter.formatMessage("http://www.w3.org/TR/1998/REC-xml-19980210", "InvalidCharInComment", new Object[]{Integer.toString(dataarray[i4 - 1], 16)});
                    reportDOMError(errorHandler, error, locator, msg3, (short) 2, "wf-invalid-character");
                    i3 = i4;
                } else {
                    if (c3 == '-' && i4 < datalength && dataarray[i4] == '-') {
                        String msg4 = DOMMessageFormatter.formatMessage("http://www.w3.org/TR/1998/REC-xml-19980210", "DashDashInComment", null);
                        reportDOMError(errorHandler, error, locator, msg4, (short) 2, "wf-invalid-character");
                    }
                    i3 = i4;
                }
            }
        }
    }

    public static final void isAttrValueWF(DOMErrorHandler errorHandler, DOMErrorImpl error, DOMLocatorImpl locator, NamedNodeMap attributes, Attr a, String value, boolean xml11Version) {
        DocumentType docType;
        if ((a instanceof AttrImpl) && ((AttrImpl) a).hasStringValue()) {
            isXMLCharWF(errorHandler, error, locator, value, xml11Version);
            return;
        }
        NodeList children = a.getChildNodes();
        for (int j = 0; j < children.getLength(); j++) {
            Node child = children.item(j);
            if (child.getNodeType() == 5) {
                Document owner = a.getOwnerDocument();
                Entity ent = null;
                if (owner != null && (docType = owner.getDoctype()) != null) {
                    NamedNodeMap entities = docType.getEntities();
                    ent = (Entity) entities.getNamedItemNS(InterstitialTransitionScene.SCENE_WILDCARD, child.getNodeName());
                }
                if (ent == null) {
                    String msg = DOMMessageFormatter.formatMessage(DOMMessageFormatter.DOM_DOMAIN, "UndeclaredEntRefInAttrValue", new Object[]{a.getNodeName()});
                    reportDOMError(errorHandler, error, locator, msg, (short) 2, "UndeclaredEntRefInAttrValue");
                }
            } else {
                isXMLCharWF(errorHandler, error, locator, child.getNodeValue(), xml11Version);
            }
        }
    }

    public static final void reportDOMError(DOMErrorHandler errorHandler, DOMErrorImpl error, DOMLocatorImpl locator, String message, short severity, String type) {
        if (errorHandler != null) {
            error.reset();
            error.fMessage = message;
            error.fSeverity = severity;
            error.fLocator = locator;
            error.fType = type;
            error.fRelatedData = locator.fRelatedNode;
            if (!errorHandler.handleError(error)) {
                throw abort;
            }
        }
        if (severity == 3) {
            throw abort;
        }
    }

    protected final void updateQName(Node node, QName qname) {
        String prefix = node.getPrefix();
        String namespace = node.getNamespaceURI();
        String localName = node.getLocalName();
        qname.prefix = (prefix == null || prefix.length() == 0) ? null : this.fSymbolTable.addSymbol(prefix);
        qname.localpart = localName != null ? this.fSymbolTable.addSymbol(localName) : null;
        qname.rawname = this.fSymbolTable.addSymbol(node.getNodeName());
        qname.uri = namespace != null ? this.fSymbolTable.addSymbol(namespace) : null;
    }

    final String normalizeAttributeValue(String value, Attr attr) {
        if (!attr.getSpecified()) {
            return value;
        }
        int end = value.length();
        if (this.fNormalizedValue.ch.length < end) {
            this.fNormalizedValue.ch = new char[end];
        }
        this.fNormalizedValue.length = 0;
        boolean normalized = false;
        int i = 0;
        while (i < end) {
            char c = value.charAt(i);
            if (c == '\t' || c == '\n') {
                char[] cArr = this.fNormalizedValue.ch;
                XMLString xMLString = this.fNormalizedValue;
                int i2 = xMLString.length;
                xMLString.length = i2 + 1;
                cArr[i2] = ' ';
                normalized = true;
            } else if (c == '\r') {
                normalized = true;
                char[] cArr2 = this.fNormalizedValue.ch;
                XMLString xMLString2 = this.fNormalizedValue;
                int i3 = xMLString2.length;
                xMLString2.length = i3 + 1;
                cArr2[i3] = ' ';
                int next = i + 1;
                if (next < end && value.charAt(next) == '\n') {
                    i = next;
                }
            } else {
                char[] cArr3 = this.fNormalizedValue.ch;
                XMLString xMLString3 = this.fNormalizedValue;
                int i4 = xMLString3.length;
                xMLString3.length = i4 + 1;
                cArr3[i4] = c;
            }
            i++;
        }
        if (normalized) {
            value = this.fNormalizedValue.toString();
            attr.setValue(value);
        }
        return value;
    }

    /* JADX INFO: loaded from: classes3.dex */
    protected final class XMLAttributesProxy implements XMLAttributes {
        protected AttributeMap fAttributes;
        protected CoreDocumentImpl fDocument;
        protected ElementImpl fElement;
        protected final Vector fDTDTypes = new Vector(5);
        protected final Vector fAugmentations = new Vector(5);

        protected XMLAttributesProxy() {
        }

        public void setAttributes(AttributeMap attributes, CoreDocumentImpl doc, ElementImpl elem) {
            this.fDocument = doc;
            this.fAttributes = attributes;
            this.fElement = elem;
            if (attributes != null) {
                int length = attributes.getLength();
                this.fDTDTypes.setSize(length);
                this.fAugmentations.setSize(length);
                for (int i = 0; i < length; i++) {
                    this.fAugmentations.setElementAt(new AugmentationsImpl(), i);
                }
                return;
            }
            this.fDTDTypes.setSize(0);
            this.fAugmentations.setSize(0);
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public int addAttribute(QName qname, String attrType, String attrValue) {
            int index = this.fElement.getXercesAttribute(qname.uri, qname.localpart);
            if (index < 0) {
                AttrImpl attr = (AttrImpl) ((CoreDocumentImpl) this.fElement.getOwnerDocument()).createAttributeNS(qname.uri, qname.rawname, qname.localpart);
                attr.setNodeValue(attrValue);
                int index2 = this.fElement.setXercesAttributeNode(attr);
                this.fDTDTypes.insertElementAt(attrType, index2);
                this.fAugmentations.insertElementAt(new AugmentationsImpl(), index2);
                attr.setSpecified(false);
                return index2;
            }
            return index;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public void removeAllAttributes() {
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public void removeAttributeAt(int attrIndex) {
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public int getLength() {
            if (this.fAttributes != null) {
                return this.fAttributes.getLength();
            }
            return 0;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public int getIndex(String qName) {
            return -1;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public int getIndex(String uri, String localPart) {
            return -1;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public void setName(int attrIndex, QName attrName) {
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public void getName(int attrIndex, QName attrName) {
            if (this.fAttributes != null) {
                DOMNormalizer.this.updateQName((Node) this.fAttributes.getItem(attrIndex), attrName);
            }
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getPrefix(int index) {
            if (this.fAttributes == null) {
                return null;
            }
            Node node = (Node) this.fAttributes.getItem(index);
            String prefix = node.getPrefix();
            if (prefix == null || prefix.length() == 0) {
                return null;
            }
            return DOMNormalizer.this.fSymbolTable.addSymbol(prefix);
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getURI(int index) {
            if (this.fAttributes == null) {
                return null;
            }
            Node node = (Node) this.fAttributes.getItem(index);
            String namespace = node.getNamespaceURI();
            if (namespace != null) {
                return DOMNormalizer.this.fSymbolTable.addSymbol(namespace);
            }
            return null;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getLocalName(int index) {
            if (this.fAttributes == null) {
                return null;
            }
            Node node = (Node) this.fAttributes.getItem(index);
            String localName = node.getLocalName();
            if (localName != null) {
                return DOMNormalizer.this.fSymbolTable.addSymbol(localName);
            }
            return null;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getQName(int index) {
            if (this.fAttributes == null) {
                return null;
            }
            Node node = (Node) this.fAttributes.getItem(index);
            return DOMNormalizer.this.fSymbolTable.addSymbol(node.getNodeName());
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public void setType(int attrIndex, String attrType) {
            this.fDTDTypes.setElementAt(attrType, attrIndex);
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getType(int index) {
            String type = (String) this.fDTDTypes.elementAt(index);
            return type != null ? getReportableType(type) : "CDATA";
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getType(String qName) {
            return "CDATA";
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getType(String uri, String localName) {
            return "CDATA";
        }

        private String getReportableType(String type) {
            if (type.charAt(0) == '(') {
                return SchemaSymbols.ATTVAL_NMTOKEN;
            }
            return type;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public void setValue(int attrIndex, String attrValue) {
            if (this.fAttributes != null) {
                AttrImpl attr = (AttrImpl) this.fAttributes.getItem(attrIndex);
                boolean specified = attr.getSpecified();
                attr.setValue(attrValue);
                attr.setSpecified(specified);
            }
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getValue(int index) {
            return this.fAttributes != null ? this.fAttributes.item(index).getNodeValue() : "";
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getValue(String qName) {
            return null;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getValue(String uri, String localName) {
            Node node;
            if (this.fAttributes == null || (node = this.fAttributes.getNamedItemNS(uri, localName)) == null) {
                return null;
            }
            return node.getNodeValue();
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public void setNonNormalizedValue(int attrIndex, String attrValue) {
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public String getNonNormalizedValue(int attrIndex) {
            return null;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public void setSpecified(int attrIndex, boolean specified) {
            AttrImpl attr = (AttrImpl) this.fAttributes.getItem(attrIndex);
            attr.setSpecified(specified);
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public boolean isSpecified(int attrIndex) {
            return ((Attr) this.fAttributes.getItem(attrIndex)).getSpecified();
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public Augmentations getAugmentations(int attributeIndex) {
            return (Augmentations) this.fAugmentations.elementAt(attributeIndex);
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public Augmentations getAugmentations(String uri, String localPart) {
            return null;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public Augmentations getAugmentations(String qName) {
            return null;
        }

        @Override // mf.org.apache.xerces.xni.XMLAttributes
        public void setAugmentations(int attrIndex, Augmentations augs) {
            this.fAugmentations.setElementAt(augs, attrIndex);
        }
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void startDocument(XMLLocator locator, String encoding, NamespaceContext namespaceContext, Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void xmlDecl(String version, String encoding, String standalone, Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void doctypeDecl(String rootElement, String publicId, String systemId, Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void comment(XMLString text, Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void processingInstruction(String target, XMLString data, Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void startElement(QName element, XMLAttributes attributes, Augmentations augs) throws XNIException {
        String normalizedValue;
        Element currentElement = (Element) this.fCurrentNode;
        int attrCount = attributes.getLength();
        for (int i = 0; i < attrCount; i++) {
            attributes.getName(i, this.fAttrQName);
            Attr attr = currentElement.getAttributeNodeNS(this.fAttrQName.uri, this.fAttrQName.localpart);
            if (attr == null) {
                attr = currentElement.getAttributeNode(this.fAttrQName.rawname);
            }
            AttributePSVI attrPSVI = (AttributePSVI) attributes.getAugmentations(i).getItem(Constants.ATTRIBUTE_PSVI);
            if (attrPSVI != null) {
                XSTypeDefinition decl = attrPSVI.getMemberTypeDefinition();
                boolean id = false;
                if (decl != null) {
                    id = ((XSSimpleType) decl).isIDType();
                } else {
                    decl = attrPSVI.getTypeDefinition();
                    if (decl != null) {
                        id = ((XSSimpleType) decl).isIDType();
                    }
                }
                if (id) {
                    ((ElementImpl) currentElement).setIdAttributeNode(attr, true);
                }
                if (this.fPSVI) {
                    ((PSVIAttrNSImpl) attr).setPSVI(attrPSVI);
                }
                ((AttrImpl) attr).setType(decl);
                if ((this.fConfiguration.features & 2) != 0 && (normalizedValue = attrPSVI.getSchemaNormalizedValue()) != null) {
                    boolean specified = attr.getSpecified();
                    attr.setValue(normalizedValue);
                    if (!specified) {
                        ((AttrImpl) attr).setSpecified(specified);
                    }
                }
            } else {
                String type = null;
                boolean isDeclared = Boolean.TRUE.equals(attributes.getAugmentations(i).getItem(Constants.ATTRIBUTE_DECLARED));
                if (isDeclared) {
                    type = attributes.getType(i);
                    if (SchemaSymbols.ATTVAL_ID.equals(type)) {
                        ((ElementImpl) currentElement).setIdAttributeNode(attr, true);
                    }
                }
                ((AttrImpl) attr).setType(type);
            }
        }
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void emptyElement(QName element, XMLAttributes attributes, Augmentations augs) throws XNIException {
        startElement(element, attributes, augs);
        endElement(element, augs);
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void startGeneralEntity(String name, XMLResourceIdentifier identifier, String encoding, Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void textDecl(String version, String encoding, Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void endGeneralEntity(String name, Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void characters(XMLString text, Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void ignorableWhitespace(XMLString text, Augmentations augs) throws XNIException {
        this.fAllWhitespace = true;
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void endElement(QName element, Augmentations augs) throws XNIException {
        ElementPSVI elementPSVI;
        if (augs != null && (elementPSVI = (ElementPSVI) augs.getItem(Constants.ELEMENT_PSVI)) != null) {
            ElementImpl elementNode = (ElementImpl) this.fCurrentNode;
            if (this.fPSVI) {
                ((PSVIElementNSImpl) this.fCurrentNode).setPSVI(elementPSVI);
            }
            if (elementNode instanceof ElementNSImpl) {
                XSTypeDefinition type = elementPSVI.getMemberTypeDefinition();
                if (type == null) {
                    type = elementPSVI.getTypeDefinition();
                }
                ((ElementNSImpl) elementNode).setType(type);
            }
            String normalizedValue = elementPSVI.getSchemaNormalizedValue();
            if ((this.fConfiguration.features & 2) != 0) {
                if (normalizedValue != null) {
                    elementNode.setTextContent(normalizedValue);
                    return;
                }
                return;
            } else {
                String text = elementNode.getTextContent();
                if (text.length() == 0 && normalizedValue != null) {
                    elementNode.setTextContent(normalizedValue);
                    return;
                }
                return;
            }
        }
        if (this.fCurrentNode instanceof ElementNSImpl) {
            ((ElementNSImpl) this.fCurrentNode).setType(null);
        }
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void startCDATA(Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void endCDATA(Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void endDocument(Augmentations augs) throws XNIException {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public void setDocumentSource(XMLDocumentSource source) {
    }

    @Override // mf.org.apache.xerces.xni.XMLDocumentHandler
    public XMLDocumentSource getDocumentSource() {
        return null;
    }
}
