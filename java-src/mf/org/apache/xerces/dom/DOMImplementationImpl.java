package mf.org.apache.xerces.dom;

import com.mintegral.msdk.MIntegralConstans;
import mf.org.w3c.dom.DOMImplementation;
import mf.org.w3c.dom.DocumentType;

/* JADX INFO: loaded from: classes3.dex */
public class DOMImplementationImpl extends CoreDOMImplementationImpl implements DOMImplementation {
    static final DOMImplementationImpl singleton = new DOMImplementationImpl();

    public static DOMImplementation getDOMImplementation() {
        return singleton;
    }

    @Override // mf.org.apache.xerces.dom.CoreDOMImplementationImpl, mf.org.w3c.dom.DOMImplementation
    public boolean hasFeature(String feature, String version) {
        boolean result = super.hasFeature(feature, version);
        if (result) {
            return result;
        }
        boolean anyVersion = version == null || version.length() == 0;
        if (feature.startsWith("+")) {
            feature = feature.substring(1);
        }
        if ((!feature.equalsIgnoreCase("Events") || (!anyVersion && !version.equals(MIntegralConstans.NATIVE_VIDEO_VERSION))) && ((!feature.equalsIgnoreCase("MutationEvents") || (!anyVersion && !version.equals(MIntegralConstans.NATIVE_VIDEO_VERSION))) && ((!feature.equalsIgnoreCase("Traversal") || (!anyVersion && !version.equals(MIntegralConstans.NATIVE_VIDEO_VERSION))) && (!feature.equalsIgnoreCase("Range") || (!anyVersion && !version.equals(MIntegralConstans.NATIVE_VIDEO_VERSION)))))) {
            if (!feature.equalsIgnoreCase("MutationEvents")) {
                return false;
            }
            if (!anyVersion && !version.equals(MIntegralConstans.NATIVE_VIDEO_VERSION)) {
                return false;
            }
        }
        return true;
    }

    @Override // mf.org.apache.xerces.dom.CoreDOMImplementationImpl
    protected CoreDocumentImpl createDocument(DocumentType doctype) {
        return new DocumentImpl(doctype);
    }
}
