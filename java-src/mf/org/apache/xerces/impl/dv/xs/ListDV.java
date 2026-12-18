package mf.org.apache.xerces.impl.dv.xs;

import java.util.AbstractList;
import mf.org.apache.xerces.impl.dv.InvalidDatatypeValueException;
import mf.org.apache.xerces.impl.dv.ValidationContext;
import mf.org.apache.xerces.xs.datatypes.ObjectList;

/* JADX INFO: loaded from: classes2.dex */
public class ListDV extends TypeValidator {
    @Override // mf.org.apache.xerces.impl.dv.xs.TypeValidator
    public short getAllowedFacets() {
        return (short) 2079;
    }

    @Override // mf.org.apache.xerces.impl.dv.xs.TypeValidator
    public Object getActualValue(String content, ValidationContext context) throws InvalidDatatypeValueException {
        return content;
    }

    @Override // mf.org.apache.xerces.impl.dv.xs.TypeValidator
    public int getDataLength(Object value) {
        return ((ListData) value).getLength();
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class ListData extends AbstractList implements ObjectList {
        private String canonical;
        final Object[] data;

        public ListData(Object[] data) {
            this.data = data;
        }

        @Override // java.util.AbstractCollection
        public synchronized String toString() {
            if (this.canonical == null) {
                int len = this.data.length;
                StringBuffer buf = new StringBuffer();
                if (len > 0) {
                    buf.append(this.data[0].toString());
                }
                for (int i = 1; i < len; i++) {
                    buf.append(' ');
                    buf.append(this.data[i].toString());
                }
                this.canonical = buf.toString();
            }
            return this.canonical;
        }

        @Override // mf.org.apache.xerces.xs.datatypes.ObjectList
        public int getLength() {
            return this.data.length;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (!(obj instanceof ListData)) {
                return false;
            }
            Object[] odata = ((ListData) obj).data;
            int count = this.data.length;
            if (count != odata.length) {
                return false;
            }
            for (int i = 0; i < count; i++) {
                if (!this.data[i].equals(odata[i])) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int hash = 0;
            for (int i = 0; i < this.data.length; i++) {
                hash ^= this.data[i].hashCode();
            }
            return hash;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List, mf.org.apache.xerces.xs.datatypes.ObjectList
        public boolean contains(Object item) {
            for (int i = 0; i < this.data.length; i++) {
                if (item == this.data[i]) {
                    return true;
                }
            }
            return false;
        }

        @Override // mf.org.apache.xerces.xs.datatypes.ObjectList
        public Object item(int index) {
            if (index < 0 || index >= this.data.length) {
                return null;
            }
            return this.data[index];
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int index) {
            if (index >= 0 && index < this.data.length) {
                return this.data[index];
            }
            throw new IndexOutOfBoundsException("Index: " + index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return getLength();
        }
    }
}
