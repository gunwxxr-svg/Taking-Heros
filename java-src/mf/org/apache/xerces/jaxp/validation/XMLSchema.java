package mf.org.apache.xerces.jaxp.validation;

import mf.org.apache.xerces.xni.grammars.XMLGrammarPool;

/* JADX INFO: loaded from: classes3.dex */
final class XMLSchema extends AbstractXMLSchema {
    private final boolean fFullyComposed;
    private final XMLGrammarPool fGrammarPool;

    public XMLSchema(XMLGrammarPool grammarPool) {
        this(grammarPool, true);
    }

    public XMLSchema(XMLGrammarPool grammarPool, boolean fullyComposed) {
        this.fGrammarPool = grammarPool;
        this.fFullyComposed = fullyComposed;
    }

    @Override // mf.org.apache.xerces.jaxp.validation.XSGrammarPoolContainer
    public XMLGrammarPool getGrammarPool() {
        return this.fGrammarPool;
    }

    @Override // mf.org.apache.xerces.jaxp.validation.XSGrammarPoolContainer
    public boolean isFullyComposed() {
        return this.fFullyComposed;
    }
}
