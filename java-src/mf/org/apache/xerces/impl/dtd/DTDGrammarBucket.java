package mf.org.apache.xerces.impl.dtd;

import com.safedk.android.internal.special.SpecialsBridge;
import java.util.Hashtable;
import mf.org.apache.xerces.xni.grammars.XMLGrammarDescription;

/* JADX INFO: loaded from: classes3.dex */
public class DTDGrammarBucket {
    protected DTDGrammar fActiveGrammar;
    protected final Hashtable fGrammars = new Hashtable();
    protected boolean fIsStandalone;

    public void putGrammar(DTDGrammar grammar) {
        XMLDTDDescription desc = (XMLDTDDescription) grammar.getGrammarDescription();
        SpecialsBridge.hashtablePut(this.fGrammars, desc, grammar);
    }

    public DTDGrammar getGrammar(XMLGrammarDescription desc) {
        return (DTDGrammar) SpecialsBridge.hashtableGet(this.fGrammars, (XMLDTDDescription) desc);
    }

    public void clear() {
        this.fGrammars.clear();
        this.fActiveGrammar = null;
        this.fIsStandalone = false;
    }

    void setStandalone(boolean standalone) {
        this.fIsStandalone = standalone;
    }

    boolean getStandalone() {
        return this.fIsStandalone;
    }

    void setActiveGrammar(DTDGrammar grammar) {
        this.fActiveGrammar = grammar;
    }

    DTDGrammar getActiveGrammar() {
        return this.fActiveGrammar;
    }
}
