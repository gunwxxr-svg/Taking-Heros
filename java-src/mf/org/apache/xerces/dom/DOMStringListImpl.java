package mf.org.apache.xerces.dom;

import java.util.ArrayList;
import java.util.Vector;
import mf.org.w3c.dom.DOMStringList;

/* JADX INFO: loaded from: classes4.dex */
public class DOMStringListImpl implements DOMStringList {
    private final ArrayList fStrings;

    public DOMStringListImpl() {
        this.fStrings = new ArrayList();
    }

    public DOMStringListImpl(ArrayList params) {
        this.fStrings = params;
    }

    public DOMStringListImpl(Vector params) {
        this.fStrings = new ArrayList(params);
    }

    @Override // mf.org.w3c.dom.DOMStringList
    public String item(int index) {
        int length = getLength();
        if (index < 0 || index >= length) {
            return null;
        }
        return (String) this.fStrings.get(index);
    }

    @Override // mf.org.w3c.dom.DOMStringList
    public int getLength() {
        return this.fStrings.size();
    }

    @Override // mf.org.w3c.dom.DOMStringList
    public boolean contains(String param) {
        return this.fStrings.contains(param);
    }

    public void add(String param) {
        this.fStrings.add(param);
    }
}
