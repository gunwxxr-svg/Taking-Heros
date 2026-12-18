package mf.org.apache.xerces.util;

import mf.org.apache.xerces.impl.Constants;
import mf.org.apache.xerces.xni.XMLAttributes;
import org.xml.sax.AttributeList;
import org.xml.sax.ext.Attributes2;

/* JADX INFO: loaded from: classes3.dex */
public final class AttributesProxy implements AttributeList, Attributes2 {
    private XMLAttributes fAttributes;

    public AttributesProxy(XMLAttributes attributes) {
        this.fAttributes = attributes;
    }

    public void setAttributes(XMLAttributes attributes) {
        this.fAttributes = attributes;
    }

    public XMLAttributes getAttributes() {
        return this.fAttributes;
    }

    @Override // org.xml.sax.AttributeList, org.xml.sax.Attributes
    public int getLength() {
        return this.fAttributes.getLength();
    }

    @Override // org.xml.sax.Attributes
    public String getQName(int index) {
        return this.fAttributes.getQName(index);
    }

    @Override // org.xml.sax.Attributes
    public String getURI(int index) {
        String uri = this.fAttributes.getURI(index);
        return uri != null ? uri : XMLSymbols.EMPTY_STRING;
    }

    @Override // org.xml.sax.Attributes
    public String getLocalName(int index) {
        return this.fAttributes.getLocalName(index);
    }

    @Override // org.xml.sax.AttributeList, org.xml.sax.Attributes
    public String getType(int i) {
        return this.fAttributes.getType(i);
    }

    @Override // org.xml.sax.AttributeList, org.xml.sax.Attributes
    public String getType(String name) {
        return this.fAttributes.getType(name);
    }

    @Override // org.xml.sax.Attributes
    public String getType(String uri, String localName) {
        if (uri.equals(XMLSymbols.EMPTY_STRING)) {
            return this.fAttributes.getType(null, localName);
        }
        return this.fAttributes.getType(uri, localName);
    }

    @Override // org.xml.sax.AttributeList, org.xml.sax.Attributes
    public String getValue(int i) {
        return this.fAttributes.getValue(i);
    }

    @Override // org.xml.sax.AttributeList, org.xml.sax.Attributes
    public String getValue(String name) {
        return this.fAttributes.getValue(name);
    }

    @Override // org.xml.sax.Attributes
    public String getValue(String uri, String localName) {
        if (uri.equals(XMLSymbols.EMPTY_STRING)) {
            return this.fAttributes.getValue(null, localName);
        }
        return this.fAttributes.getValue(uri, localName);
    }

    @Override // org.xml.sax.Attributes
    public int getIndex(String qName) {
        return this.fAttributes.getIndex(qName);
    }

    @Override // org.xml.sax.Attributes
    public int getIndex(String uri, String localPart) {
        if (uri.equals(XMLSymbols.EMPTY_STRING)) {
            return this.fAttributes.getIndex(null, localPart);
        }
        return this.fAttributes.getIndex(uri, localPart);
    }

    @Override // org.xml.sax.ext.Attributes2
    public boolean isDeclared(int index) {
        if (index < 0 || index >= this.fAttributes.getLength()) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        return Boolean.TRUE.equals(this.fAttributes.getAugmentations(index).getItem(Constants.ATTRIBUTE_DECLARED));
    }

    @Override // org.xml.sax.ext.Attributes2
    public boolean isDeclared(String qName) {
        int index = getIndex(qName);
        if (index == -1) {
            throw new IllegalArgumentException(qName);
        }
        return Boolean.TRUE.equals(this.fAttributes.getAugmentations(index).getItem(Constants.ATTRIBUTE_DECLARED));
    }

    @Override // org.xml.sax.ext.Attributes2
    public boolean isDeclared(String uri, String localName) {
        int index = getIndex(uri, localName);
        if (index == -1) {
            throw new IllegalArgumentException(localName);
        }
        return Boolean.TRUE.equals(this.fAttributes.getAugmentations(index).getItem(Constants.ATTRIBUTE_DECLARED));
    }

    @Override // org.xml.sax.ext.Attributes2
    public boolean isSpecified(int index) {
        if (index < 0 || index >= this.fAttributes.getLength()) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        return this.fAttributes.isSpecified(index);
    }

    @Override // org.xml.sax.ext.Attributes2
    public boolean isSpecified(String qName) {
        int index = getIndex(qName);
        if (index == -1) {
            throw new IllegalArgumentException(qName);
        }
        return this.fAttributes.isSpecified(index);
    }

    @Override // org.xml.sax.ext.Attributes2
    public boolean isSpecified(String uri, String localName) {
        int index = getIndex(uri, localName);
        if (index == -1) {
            throw new IllegalArgumentException(localName);
        }
        return this.fAttributes.isSpecified(index);
    }

    @Override // org.xml.sax.AttributeList
    public String getName(int i) {
        return this.fAttributes.getQName(i);
    }
}
