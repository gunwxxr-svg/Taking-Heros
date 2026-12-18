package mf.org.apache.xerces.util;

import mf.org.apache.xerces.xni.XMLLocator;

/* JADX INFO: loaded from: classes3.dex */
public final class XMLLocatorWrapper implements XMLLocator {
    private XMLLocator fLocator = null;

    public void setLocator(XMLLocator locator) {
        this.fLocator = locator;
    }

    public XMLLocator getLocator() {
        return this.fLocator;
    }

    @Override // mf.org.apache.xerces.xni.XMLLocator
    public String getPublicId() {
        if (this.fLocator != null) {
            return this.fLocator.getPublicId();
        }
        return null;
    }

    @Override // mf.org.apache.xerces.xni.XMLLocator
    public String getLiteralSystemId() {
        if (this.fLocator != null) {
            return this.fLocator.getLiteralSystemId();
        }
        return null;
    }

    @Override // mf.org.apache.xerces.xni.XMLLocator
    public String getBaseSystemId() {
        if (this.fLocator != null) {
            return this.fLocator.getBaseSystemId();
        }
        return null;
    }

    @Override // mf.org.apache.xerces.xni.XMLLocator
    public String getExpandedSystemId() {
        if (this.fLocator != null) {
            return this.fLocator.getExpandedSystemId();
        }
        return null;
    }

    @Override // mf.org.apache.xerces.xni.XMLLocator
    public int getLineNumber() {
        if (this.fLocator != null) {
            return this.fLocator.getLineNumber();
        }
        return -1;
    }

    @Override // mf.org.apache.xerces.xni.XMLLocator
    public int getColumnNumber() {
        if (this.fLocator != null) {
            return this.fLocator.getColumnNumber();
        }
        return -1;
    }

    @Override // mf.org.apache.xerces.xni.XMLLocator
    public int getCharacterOffset() {
        if (this.fLocator != null) {
            return this.fLocator.getCharacterOffset();
        }
        return -1;
    }

    @Override // mf.org.apache.xerces.xni.XMLLocator
    public String getEncoding() {
        if (this.fLocator != null) {
            return this.fLocator.getEncoding();
        }
        return null;
    }

    @Override // mf.org.apache.xerces.xni.XMLLocator
    public String getXMLVersion() {
        if (this.fLocator != null) {
            return this.fLocator.getXMLVersion();
        }
        return null;
    }
}
