package mf.org.apache.xerces.util;

import mf.org.apache.xerces.xni.grammars.Grammar;
import mf.org.apache.xerces.xni.grammars.XMLGrammarDescription;
import mf.org.apache.xerces.xni.grammars.XMLGrammarPool;

/* JADX INFO: loaded from: classes.dex */
public class XMLGrammarPoolImpl implements XMLGrammarPool {
    private static final boolean DEBUG = false;
    protected static final int TABLE_SIZE = 11;
    protected Entry[] fGrammars;
    protected int fGrammarCount = 0;
    protected boolean fPoolIsLocked = false;

    public XMLGrammarPoolImpl() {
        this.fGrammars = null;
        this.fGrammars = new Entry[11];
    }

    public XMLGrammarPoolImpl(int initialCapacity) {
        this.fGrammars = null;
        this.fGrammars = new Entry[initialCapacity];
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public Grammar[] retrieveInitialGrammarSet(String grammarType) {
        Grammar[] toReturn;
        int pos;
        synchronized (this.fGrammars) {
            int grammarSize = this.fGrammars.length;
            Grammar[] tempGrammars = new Grammar[this.fGrammarCount];
            int pos2 = 0;
            int i = 0;
            while (i < grammarSize) {
                Entry e = this.fGrammars[i];
                int pos3 = pos2;
                while (e != null) {
                    if (e.desc.getGrammarType().equals(grammarType)) {
                        pos = pos3 + 1;
                        tempGrammars[pos3] = e.grammar;
                    } else {
                        pos = pos3;
                    }
                    e = e.next;
                    pos3 = pos;
                }
                i++;
                pos2 = pos3;
            }
            toReturn = new Grammar[pos2];
            System.arraycopy(tempGrammars, 0, toReturn, 0, pos2);
        }
        return toReturn;
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public void cacheGrammars(String grammarType, Grammar[] grammars) {
        if (!this.fPoolIsLocked) {
            for (Grammar grammar : grammars) {
                putGrammar(grammar);
            }
        }
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public Grammar retrieveGrammar(XMLGrammarDescription desc) {
        return getGrammar(desc);
    }

    public void putGrammar(Grammar grammar) {
        if (!this.fPoolIsLocked) {
            synchronized (this.fGrammars) {
                XMLGrammarDescription desc = grammar.getGrammarDescription();
                int hash = hashCode(desc);
                int index = (Integer.MAX_VALUE & hash) % this.fGrammars.length;
                for (Entry entry = this.fGrammars[index]; entry != null; entry = entry.next) {
                    if (entry.hash == hash && equals(entry.desc, desc)) {
                        entry.grammar = grammar;
                        return;
                    }
                }
                Entry entry2 = new Entry(hash, desc, grammar, this.fGrammars[index]);
                this.fGrammars[index] = entry2;
                this.fGrammarCount++;
            }
        }
    }

    public Grammar getGrammar(XMLGrammarDescription desc) {
        synchronized (this.fGrammars) {
            int hash = hashCode(desc);
            int index = (Integer.MAX_VALUE & hash) % this.fGrammars.length;
            for (Entry entry = this.fGrammars[index]; entry != null; entry = entry.next) {
                if (entry.hash == hash && equals(entry.desc, desc)) {
                    return entry.grammar;
                }
            }
            return null;
        }
    }

    public Grammar removeGrammar(XMLGrammarDescription desc) {
        Grammar grammar = null;
        synchronized (this.fGrammars) {
            int hash = hashCode(desc);
            int index = (Integer.MAX_VALUE & hash) % this.fGrammars.length;
            Entry prev = null;
            for (Entry entry = this.fGrammars[index]; entry != null; entry = entry.next) {
                if (entry.hash != hash || !equals(entry.desc, desc)) {
                    prev = entry;
                } else {
                    if (prev != null) {
                        prev.next = entry.next;
                    } else {
                        this.fGrammars[index] = entry.next;
                    }
                    grammar = entry.grammar;
                    entry.grammar = null;
                    this.fGrammarCount--;
                }
            }
        }
        return grammar;
    }

    public boolean containsGrammar(XMLGrammarDescription desc) {
        synchronized (this.fGrammars) {
            int hash = hashCode(desc);
            int index = (Integer.MAX_VALUE & hash) % this.fGrammars.length;
            for (Entry entry = this.fGrammars[index]; entry != null; entry = entry.next) {
                if (entry.hash == hash && equals(entry.desc, desc)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public void lockPool() {
        this.fPoolIsLocked = true;
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public void unlockPool() {
        this.fPoolIsLocked = false;
    }

    @Override // mf.org.apache.xerces.xni.grammars.XMLGrammarPool
    public void clear() {
        for (int i = 0; i < this.fGrammars.length; i++) {
            if (this.fGrammars[i] != null) {
                this.fGrammars[i].clear();
                this.fGrammars[i] = null;
            }
        }
        this.fGrammarCount = 0;
    }

    public boolean equals(XMLGrammarDescription desc1, XMLGrammarDescription desc2) {
        return desc1.equals(desc2);
    }

    public int hashCode(XMLGrammarDescription desc) {
        return desc.hashCode();
    }

    /* JADX INFO: loaded from: classes2.dex */
    protected static final class Entry {
        public XMLGrammarDescription desc;
        public Grammar grammar;
        public int hash;
        public Entry next;

        protected Entry(int hash, XMLGrammarDescription desc, Grammar grammar, Entry next) {
            this.hash = hash;
            this.desc = desc;
            this.grammar = grammar;
            this.next = next;
        }

        protected void clear() {
            this.desc = null;
            this.grammar = null;
            if (this.next != null) {
                this.next.clear();
                this.next = null;
            }
        }
    }
}
