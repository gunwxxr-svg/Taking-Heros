package mf.org.apache.xerces.impl.xs.traversers;

import com.safedk.android.internal.special.SpecialsBridge;
import java.util.Hashtable;

/* JADX INFO: compiled from: XSAttributeChecker.java */
/* JADX INFO: loaded from: classes4.dex */
class LargeContainer extends Container {
    Hashtable items;

    LargeContainer(int size) {
        this.items = new Hashtable((size * 2) + 1);
        this.values = new OneAttr[size];
    }

    @Override // mf.org.apache.xerces.impl.xs.traversers.Container
    void put(String key, OneAttr value) {
        SpecialsBridge.hashtablePut(this.items, key, value);
        OneAttr[] oneAttrArr = this.values;
        int i = this.pos;
        this.pos = i + 1;
        oneAttrArr[i] = value;
    }

    @Override // mf.org.apache.xerces.impl.xs.traversers.Container
    OneAttr get(String key) {
        OneAttr ret = (OneAttr) SpecialsBridge.hashtableGet(this.items, key);
        return ret;
    }
}
