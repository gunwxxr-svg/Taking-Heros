package mf.org.apache.xerces.impl.dv.dtd;

import com.safedk.android.internal.special.SpecialsBridge;
import java.util.Hashtable;
import java.util.Map;
import mf.org.apache.xerces.impl.dv.DatatypeValidator;

/* JADX INFO: loaded from: classes2.dex */
public class XML11DTDDVFactoryImpl extends DTDDVFactoryImpl {
    static final Hashtable fXML11BuiltInTypes = new Hashtable();

    static {
        SpecialsBridge.hashtablePut(fXML11BuiltInTypes, "XML11ID", new XML11IDDatatypeValidator());
        DatatypeValidator dvTemp = new XML11IDREFDatatypeValidator();
        SpecialsBridge.hashtablePut(fXML11BuiltInTypes, "XML11IDREF", dvTemp);
        SpecialsBridge.hashtablePut(fXML11BuiltInTypes, "XML11IDREFS", new ListDatatypeValidator(dvTemp));
        DatatypeValidator dvTemp2 = new XML11NMTOKENDatatypeValidator();
        SpecialsBridge.hashtablePut(fXML11BuiltInTypes, "XML11NMTOKEN", dvTemp2);
        SpecialsBridge.hashtablePut(fXML11BuiltInTypes, "XML11NMTOKENS", new ListDatatypeValidator(dvTemp2));
    }

    @Override // mf.org.apache.xerces.impl.dv.dtd.DTDDVFactoryImpl, mf.org.apache.xerces.impl.dv.DTDDVFactory
    public DatatypeValidator getBuiltInDV(String name) {
        return SpecialsBridge.hashtableGet(fXML11BuiltInTypes, name) != null ? (DatatypeValidator) SpecialsBridge.hashtableGet(fXML11BuiltInTypes, name) : (DatatypeValidator) SpecialsBridge.hashtableGet(fBuiltInTypes, name);
    }

    @Override // mf.org.apache.xerces.impl.dv.dtd.DTDDVFactoryImpl, mf.org.apache.xerces.impl.dv.DTDDVFactory
    public Hashtable getBuiltInTypes() {
        Hashtable toReturn = (Hashtable) fBuiltInTypes.clone();
        for (Map.Entry entry : fXML11BuiltInTypes.entrySet()) {
            Object key = entry.getKey();
            Object dv = entry.getValue();
            SpecialsBridge.hashtablePut(toReturn, key, dv);
        }
        return toReturn;
    }
}
