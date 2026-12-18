package mf.org.apache.xerces.impl.dv.dtd;

import com.safedk.android.internal.special.SpecialsBridge;
import java.util.Hashtable;
import mf.org.apache.xerces.impl.dv.DTDDVFactory;
import mf.org.apache.xerces.impl.dv.DatatypeValidator;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes3.dex */
public class DTDDVFactoryImpl extends DTDDVFactory {
    static final Hashtable fBuiltInTypes = new Hashtable();

    static {
        createBuiltInTypes();
    }

    @Override // mf.org.apache.xerces.impl.dv.DTDDVFactory
    public DatatypeValidator getBuiltInDV(String name) {
        return (DatatypeValidator) SpecialsBridge.hashtableGet(fBuiltInTypes, name);
    }

    @Override // mf.org.apache.xerces.impl.dv.DTDDVFactory
    public Hashtable getBuiltInTypes() {
        return (Hashtable) fBuiltInTypes.clone();
    }

    static void createBuiltInTypes() {
        SpecialsBridge.hashtablePut(fBuiltInTypes, SchemaSymbols.ATTVAL_STRING, new StringDatatypeValidator());
        SpecialsBridge.hashtablePut(fBuiltInTypes, SchemaSymbols.ATTVAL_ID, new IDDatatypeValidator());
        DatatypeValidator dvTemp = new IDREFDatatypeValidator();
        SpecialsBridge.hashtablePut(fBuiltInTypes, SchemaSymbols.ATTVAL_IDREF, dvTemp);
        SpecialsBridge.hashtablePut(fBuiltInTypes, SchemaSymbols.ATTVAL_IDREFS, new ListDatatypeValidator(dvTemp));
        DatatypeValidator dvTemp2 = new ENTITYDatatypeValidator();
        SpecialsBridge.hashtablePut(fBuiltInTypes, SchemaSymbols.ATTVAL_ENTITY, new ENTITYDatatypeValidator());
        SpecialsBridge.hashtablePut(fBuiltInTypes, SchemaSymbols.ATTVAL_ENTITIES, new ListDatatypeValidator(dvTemp2));
        SpecialsBridge.hashtablePut(fBuiltInTypes, SchemaSymbols.ATTVAL_NOTATION, new NOTATIONDatatypeValidator());
        DatatypeValidator dvTemp3 = new NMTOKENDatatypeValidator();
        SpecialsBridge.hashtablePut(fBuiltInTypes, SchemaSymbols.ATTVAL_NMTOKEN, dvTemp3);
        SpecialsBridge.hashtablePut(fBuiltInTypes, SchemaSymbols.ATTVAL_NMTOKENS, new ListDatatypeValidator(dvTemp3));
    }
}
