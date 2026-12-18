package mf.org.apache.xerces.stax.events;

import mf.javax.xml.XMLConstants;
import mf.javax.xml.namespace.QName;
import mf.javax.xml.stream.Location;
import mf.javax.xml.stream.events.Namespace;

/* JADX INFO: loaded from: classes2.dex */
public final class NamespaceImpl extends AttributeImpl implements Namespace {
    private final String fNamespaceURI;
    private final String fPrefix;

    public NamespaceImpl(String prefix, String namespaceURI, Location location) {
        super(13, makeAttributeQName(prefix), namespaceURI, null, true, location);
        this.fPrefix = prefix == null ? "" : prefix;
        this.fNamespaceURI = namespaceURI;
    }

    private static QName makeAttributeQName(String prefix) {
        return (prefix == null || prefix.equals("")) ? new QName(XMLConstants.XMLNS_ATTRIBUTE_NS_URI, XMLConstants.XMLNS_ATTRIBUTE, "") : new QName(XMLConstants.XMLNS_ATTRIBUTE_NS_URI, prefix, XMLConstants.XMLNS_ATTRIBUTE);
    }

    @Override // mf.javax.xml.stream.events.Namespace
    public String getPrefix() {
        return this.fPrefix;
    }

    @Override // mf.javax.xml.stream.events.Namespace
    public String getNamespaceURI() {
        return this.fNamespaceURI;
    }

    @Override // mf.javax.xml.stream.events.Namespace
    public boolean isDefaultNamespaceDeclaration() {
        return this.fPrefix.length() == 0;
    }
}
