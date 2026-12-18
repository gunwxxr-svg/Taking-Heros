package mf.org.apache.xerces.impl.dtd;

import mf.org.apache.xerces.xni.parser.XMLDocumentFilter;

/* JADX INFO: loaded from: classes3.dex */
public interface XMLDTDValidatorFilter extends XMLDocumentFilter {
    boolean hasGrammar();

    boolean validate();
}
