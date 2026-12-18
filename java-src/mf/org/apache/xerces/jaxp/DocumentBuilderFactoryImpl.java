package mf.org.apache.xerces.jaxp;

import com.safedk.android.internal.special.SpecialsBridge;
import java.util.Hashtable;
import mf.javax.xml.XMLConstants;
import mf.javax.xml.parsers.DocumentBuilder;
import mf.javax.xml.parsers.DocumentBuilderFactory;
import mf.javax.xml.parsers.ParserConfigurationException;
import mf.javax.xml.validation.Schema;
import mf.org.apache.xerces.parsers.DOMParser;
import mf.org.apache.xerces.util.SAXMessageFormatter;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;

/* JADX INFO: loaded from: classes2.dex */
public class DocumentBuilderFactoryImpl extends DocumentBuilderFactory {
    private static final String CREATE_CDATA_NODES_FEATURE = "http://apache.org/xml/features/create-cdata-nodes";
    private static final String CREATE_ENTITY_REF_NODES_FEATURE = "http://apache.org/xml/features/dom/create-entity-ref-nodes";
    private static final String INCLUDE_COMMENTS_FEATURE = "http://apache.org/xml/features/include-comments";
    private static final String INCLUDE_IGNORABLE_WHITESPACE = "http://apache.org/xml/features/dom/include-ignorable-whitespace";
    private static final String NAMESPACES_FEATURE = "http://xml.org/sax/features/namespaces";
    private static final String VALIDATION_FEATURE = "http://xml.org/sax/features/validation";
    private static final String XINCLUDE_FEATURE = "http://apache.org/xml/features/xinclude";
    private Hashtable attributes;
    private boolean fSecureProcess = false;
    private Hashtable features;
    private Schema grammar;
    private boolean isXIncludeAware;

    @Override // mf.javax.xml.parsers.DocumentBuilderFactory
    public DocumentBuilder newDocumentBuilder() throws ParserConfigurationException {
        if (this.grammar != null && this.attributes != null) {
            if (this.attributes.containsKey(JAXPConstants.JAXP_SCHEMA_LANGUAGE)) {
                throw new ParserConfigurationException(SAXMessageFormatter.formatMessage(null, "schema-already-specified", new Object[]{JAXPConstants.JAXP_SCHEMA_LANGUAGE}));
            }
            if (this.attributes.containsKey(JAXPConstants.JAXP_SCHEMA_SOURCE)) {
                throw new ParserConfigurationException(SAXMessageFormatter.formatMessage(null, "schema-already-specified", new Object[]{JAXPConstants.JAXP_SCHEMA_SOURCE}));
            }
        }
        try {
            return new DocumentBuilderImpl(this, this.attributes, this.features, this.fSecureProcess);
        } catch (SAXException se) {
            throw new ParserConfigurationException(se.getMessage());
        }
    }

    @Override // mf.javax.xml.parsers.DocumentBuilderFactory
    public void setAttribute(String name, Object value) throws IllegalArgumentException {
        if (value == null) {
            if (this.attributes != null) {
                SpecialsBridge.hashtableRemove(this.attributes, name);
                return;
            }
            return;
        }
        if (this.attributes == null) {
            this.attributes = new Hashtable();
        }
        SpecialsBridge.hashtablePut(this.attributes, name, value);
        try {
            new DocumentBuilderImpl(this, this.attributes, this.features);
        } catch (Exception e) {
            SpecialsBridge.hashtableRemove(this.attributes, name);
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    @Override // mf.javax.xml.parsers.DocumentBuilderFactory
    public Object getAttribute(String name) throws IllegalArgumentException {
        Object val;
        if (this.attributes == null || (val = SpecialsBridge.hashtableGet(this.attributes, name)) == null) {
            DOMParser domParser = null;
            try {
                domParser = new DocumentBuilderImpl(this, this.attributes, this.features).getDOMParser();
                Object val2 = domParser.getProperty(name);
                return val2;
            } catch (SAXException se1) {
                try {
                    boolean result = domParser.getFeature(name);
                    Object val3 = result ? Boolean.TRUE : Boolean.FALSE;
                    return val3;
                } catch (SAXException e) {
                    throw new IllegalArgumentException(se1.getMessage());
                }
            }
        }
        return val;
    }

    @Override // mf.javax.xml.parsers.DocumentBuilderFactory
    public Schema getSchema() {
        return this.grammar;
    }

    @Override // mf.javax.xml.parsers.DocumentBuilderFactory
    public void setSchema(Schema grammar) {
        this.grammar = grammar;
    }

    @Override // mf.javax.xml.parsers.DocumentBuilderFactory
    public boolean isXIncludeAware() {
        return this.isXIncludeAware;
    }

    @Override // mf.javax.xml.parsers.DocumentBuilderFactory
    public void setXIncludeAware(boolean state) {
        this.isXIncludeAware = state;
    }

    @Override // mf.javax.xml.parsers.DocumentBuilderFactory
    public boolean getFeature(String name) throws ParserConfigurationException {
        Object val;
        if (name.equals(XMLConstants.FEATURE_SECURE_PROCESSING)) {
            return this.fSecureProcess;
        }
        if (name.equals(NAMESPACES_FEATURE)) {
            return isNamespaceAware();
        }
        if (name.equals(VALIDATION_FEATURE)) {
            return isValidating();
        }
        if (name.equals(XINCLUDE_FEATURE)) {
            return isXIncludeAware();
        }
        if (name.equals(INCLUDE_IGNORABLE_WHITESPACE)) {
            return !isIgnoringElementContentWhitespace();
        }
        if (name.equals(CREATE_ENTITY_REF_NODES_FEATURE)) {
            return !isExpandEntityReferences();
        }
        if (name.equals(INCLUDE_COMMENTS_FEATURE)) {
            return !isIgnoringComments();
        }
        if (name.equals(CREATE_CDATA_NODES_FEATURE)) {
            return !isCoalescing();
        }
        if (this.features != null && (val = SpecialsBridge.hashtableGet(this.features, name)) != null) {
            return ((Boolean) val).booleanValue();
        }
        try {
            DOMParser domParser = new DocumentBuilderImpl(this, this.attributes, this.features).getDOMParser();
            return domParser.getFeature(name);
        } catch (SAXException e) {
            throw new ParserConfigurationException(e.getMessage());
        }
    }

    @Override // mf.javax.xml.parsers.DocumentBuilderFactory
    public void setFeature(String name, boolean value) throws ParserConfigurationException {
        if (name.equals(XMLConstants.FEATURE_SECURE_PROCESSING)) {
            this.fSecureProcess = value;
            return;
        }
        if (name.equals(NAMESPACES_FEATURE)) {
            setNamespaceAware(value);
            return;
        }
        if (name.equals(VALIDATION_FEATURE)) {
            setValidating(value);
            return;
        }
        if (name.equals(XINCLUDE_FEATURE)) {
            setXIncludeAware(value);
            return;
        }
        if (name.equals(INCLUDE_IGNORABLE_WHITESPACE)) {
            setIgnoringElementContentWhitespace(value ? false : true);
            return;
        }
        if (name.equals(CREATE_ENTITY_REF_NODES_FEATURE)) {
            setExpandEntityReferences(value ? false : true);
            return;
        }
        if (name.equals(INCLUDE_COMMENTS_FEATURE)) {
            setIgnoringComments(value ? false : true);
            return;
        }
        if (name.equals(CREATE_CDATA_NODES_FEATURE)) {
            setCoalescing(value ? false : true);
            return;
        }
        if (this.features == null) {
            this.features = new Hashtable();
        }
        SpecialsBridge.hashtablePut(this.features, name, value ? Boolean.TRUE : Boolean.FALSE);
        try {
            new DocumentBuilderImpl(this, this.attributes, this.features);
        } catch (SAXNotRecognizedException e) {
            SpecialsBridge.hashtableRemove(this.features, name);
            throw new ParserConfigurationException(e.getMessage());
        } catch (SAXNotSupportedException e2) {
            SpecialsBridge.hashtableRemove(this.features, name);
            throw new ParserConfigurationException(e2.getMessage());
        }
    }
}
