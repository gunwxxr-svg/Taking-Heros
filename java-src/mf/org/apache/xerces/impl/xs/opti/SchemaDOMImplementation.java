package mf.org.apache.xerces.impl.xs.opti;

import com.mintegral.msdk.MIntegralConstans;
import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.DOMImplementation;
import mf.org.w3c.dom.Document;
import mf.org.w3c.dom.DocumentType;

/* JADX INFO: loaded from: classes4.dex */
final class SchemaDOMImplementation implements DOMImplementation {
    private static final SchemaDOMImplementation singleton = new SchemaDOMImplementation();

    public static DOMImplementation getDOMImplementation() {
        return singleton;
    }

    private SchemaDOMImplementation() {
    }

    @Override // mf.org.w3c.dom.DOMImplementation
    public Document createDocument(String namespaceURI, String qualifiedName, DocumentType doctype) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.DOMImplementation
    public DocumentType createDocumentType(String qualifiedName, String publicId, String systemId) throws DOMException {
        throw new DOMException((short) 9, "Method not supported");
    }

    @Override // mf.org.w3c.dom.DOMImplementation
    public Object getFeature(String feature, String version) {
        if (singleton.hasFeature(feature, version)) {
            return singleton;
        }
        return null;
    }

    @Override // mf.org.w3c.dom.DOMImplementation
    public boolean hasFeature(String feature, String version) {
        boolean anyVersion = version == null || version.length() == 0;
        if (feature.equalsIgnoreCase("Core") || feature.equalsIgnoreCase("XML")) {
            return anyVersion || version.equals("1.0") || version.equals(MIntegralConstans.NATIVE_VIDEO_VERSION) || version.equals("3.0");
        }
        return false;
    }
}
