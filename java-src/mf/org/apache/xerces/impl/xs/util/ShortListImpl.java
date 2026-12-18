package mf.org.apache.xerces.impl.xs.util;

import java.util.AbstractList;
import mf.org.apache.xerces.xs.ShortList;
import mf.org.apache.xerces.xs.XSException;

/* JADX INFO: loaded from: classes4.dex */
public final class ShortListImpl extends AbstractList implements ShortList {
    public static final ShortListImpl EMPTY_LIST = new ShortListImpl(new short[0], 0);
    private final short[] fArray;
    private final int fLength;

    public ShortListImpl(short[] array, int length) {
        this.fArray = array;
        this.fLength = length;
    }

    @Override // mf.org.apache.xerces.xs.ShortList
    public int getLength() {
        return this.fLength;
    }

    @Override // mf.org.apache.xerces.xs.ShortList
    public boolean contains(short item) {
        for (int i = 0; i < this.fLength; i++) {
            if (this.fArray[i] == item) {
                return true;
            }
        }
        return false;
    }

    @Override // mf.org.apache.xerces.xs.ShortList
    public short item(int index) throws XSException {
        if (index < 0 || index >= this.fLength) {
            throw new XSException((short) 2, null);
        }
        return this.fArray[index];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ShortList)) {
            return false;
        }
        ShortList rhs = (ShortList) obj;
        if (this.fLength != rhs.getLength()) {
            return false;
        }
        for (int i = 0; i < this.fLength; i++) {
            if (this.fArray[i] != rhs.item(i)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int index) {
        if (index >= 0 && index < this.fLength) {
            return new Short(this.fArray[index]);
        }
        throw new IndexOutOfBoundsException("Index: " + index);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return getLength();
    }
}
