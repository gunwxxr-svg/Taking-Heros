package mf.org.apache.xerces.jaxp.validation;

import mf.org.apache.xerces.xni.grammars.Grammar;
import mf.org.apache.xerces.xni.grammars.XMLGrammarDescription;
import mf.org.apache.xerces.xni.grammars.XMLGrammarPool;

/* JADX INFO: loaded from: classes2.dex */
final class ReadOnlyGrammarPool implements XMLGrammarPool {
    private final XMLGrammarPool core;

    public ReadOnlyGrammarPool(XMLGrammarPool pool) {
        this.core = pool;
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public void cacheGrammars(String grammarType, Grammar[] grammars) {
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public void clear() {
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public void lockPool() {
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public Grammar retrieveGrammar(XMLGrammarDescription desc) {
        return this.core.retrieveGrammar(desc);
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public Grammar[] retrieveInitialGrammarSet(String grammarType) {
        return this.core.retrieveInitialGrammarSet(grammarType);
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public void unlockPool() {
    }
}
