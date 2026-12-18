package mf.org.apache.xerces.dom;

import com.safedk.android.internal.special.SpecialsBridge;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes3.dex */
class LCount {
    static Hashtable lCounts = new Hashtable();
    public int defaults;
    public int captures = 0;
    public int bubbles = 0;
    public int total = 0;

    LCount() {
    }

    static LCount lookup(String evtName) {
        LCount lc = (LCount) SpecialsBridge.hashtableGet(lCounts, evtName);
        if (lc == null) {
            Hashtable hashtable = lCounts;
            LCount lc2 = new LCount();
            SpecialsBridge.hashtablePut(hashtable, evtName, lc2);
            return lc2;
        }
        return lc;
    }
}
