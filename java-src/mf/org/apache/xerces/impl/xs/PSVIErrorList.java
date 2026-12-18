package mf.org.apache.xerces.impl.xs;

import java.util.AbstractList;
import mf.org.apache.xerces.xs.StringList;

/* JADX INFO: loaded from: classes4.dex */
final class PSVIErrorList extends AbstractList implements StringList {
    private final String[] fArray;
    private final int fLength;
    private final int fOffset;

    public PSVIErrorList(String[] array, boolean even) {
        this.fArray = array;
        this.fLength = this.fArray.length >> 1;
        this.fOffset = even ? 0 : 1;
    }

    @Override // mf.org.apache.xerces.xs.StringList
    public boolean contains(String item) {
        if (item == null) {
            for (int i = 0; i < this.fLength; i++) {
                if (this.fArray[(i << 1) + this.fOffset] == null) {
                    return true;
                }
            }
        } else {
            for (int i2 = 0; i2 < this.fLength; i2++) {
                if (item.equals(this.fArray[(i2 << 1) + this.fOffset])) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // mf.org.apache.xerces.xs.StringList
    public int getLength() {
        return this.fLength;
    }

    @Override // mf.org.apache.xerces.xs.StringList
    public String item(int index) {
        if (index < 0 || index >= this.fLength) {
            return null;
        }
        return this.fArray[(index << 1) + this.fOffset];
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int index) {
        if (index >= 0 && index < this.fLength) {
            return this.fArray[(index << 1) + this.fOffset];
        }
        throw new IndexOutOfBoundsException("Index: " + index);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return getLength();
    }
}
