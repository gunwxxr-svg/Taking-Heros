package mf.org.apache.xerces.impl.xs.util;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import mf.javax.xml.namespace.QName;
import mf.org.apache.xerces.util.SymbolHash;
import mf.org.apache.xerces.xs.XSNamedMap;
import mf.org.apache.xerces.xs.XSObject;

/* JADX INFO: loaded from: classes3.dex */
public class XSNamedMapImpl extends AbstractMap implements XSNamedMap {
    public static final XSNamedMapImpl EMPTY_MAP = new XSNamedMapImpl(new XSObject[0], 0);
    XSObject[] fArray;
    private Set fEntrySet;
    int fLength;
    final SymbolHash[] fMaps;
    final int fNSNum;
    final String[] fNamespaces;

    public XSNamedMapImpl(String namespace, SymbolHash map) {
        this.fArray = null;
        this.fLength = -1;
        this.fEntrySet = null;
        this.fNamespaces = new String[]{namespace};
        this.fMaps = new SymbolHash[]{map};
        this.fNSNum = 1;
    }

    public XSNamedMapImpl(String[] namespaces, SymbolHash[] maps, int num) {
        this.fArray = null;
        this.fLength = -1;
        this.fEntrySet = null;
        this.fNamespaces = namespaces;
        this.fMaps = maps;
        this.fNSNum = num;
    }

    public XSNamedMapImpl(XSObject[] array, int length) {
        this.fArray = null;
        this.fLength = -1;
        this.fEntrySet = null;
        if (length == 0) {
            this.fNamespaces = null;
            this.fMaps = null;
            this.fNSNum = 0;
            this.fArray = array;
            this.fLength = 0;
            return;
        }
        this.fNamespaces = new String[]{array[0].getNamespace()};
        this.fMaps = null;
        this.fNSNum = 1;
        this.fArray = array;
        this.fLength = length;
    }

    public synchronized int getLength() {
        if (this.fLength == -1) {
            this.fLength = 0;
            for (int i = 0; i < this.fNSNum; i++) {
                this.fLength += this.fMaps[i].getLength();
            }
        }
        return this.fLength;
    }

    public XSObject itemByName(String namespace, String localName) {
        for (int i = 0; i < this.fNSNum; i++) {
            if (isEqual(namespace, this.fNamespaces[i])) {
                if (this.fMaps != null) {
                    return (XSObject) this.fMaps[i].get(localName);
                }
                for (int j = 0; j < this.fLength; j++) {
                    XSObject ret = this.fArray[j];
                    if (ret.getName().equals(localName)) {
                        return ret;
                    }
                }
                return null;
            }
        }
        return null;
    }

    public synchronized XSObject item(int index) {
        XSObject xSObject;
        if (this.fArray == null) {
            getLength();
            this.fArray = new XSObject[this.fLength];
            int pos = 0;
            for (int i = 0; i < this.fNSNum; i++) {
                pos += this.fMaps[i].getValues(this.fArray, pos);
            }
        }
        if (index < 0 || index >= this.fLength) {
            xSObject = null;
        } else {
            xSObject = this.fArray[index];
        }
        return xSObject;
    }

    static boolean isEqual(String one, String two) {
        if (one != null) {
            return one.equals(two);
        }
        return two == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return get(key) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        if (!(key instanceof QName)) {
            return null;
        }
        QName name = (QName) key;
        String namespaceURI = name.getNamespaceURI();
        if ("".equals(namespaceURI)) {
            namespaceURI = null;
        }
        String localPart = name.getLocalPart();
        return itemByName(namespaceURI, localPart);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return getLength();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public synchronized Set entrySet() {
        if (this.fEntrySet == null) {
            final int length = getLength();
            final XSNamedMapEntry[] entries = new XSNamedMapEntry[length];
            for (int i = 0; i < length; i++) {
                XSObject xso = item(i);
                entries[i] = new XSNamedMapEntry(new QName(xso.getNamespace(), xso.getName()), xso);
            }
            this.fEntrySet = new AbstractSet() { // from class: mf.org.apache.xerces.impl.xs.util.XSNamedMapImpl.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator iterator() {
                    final int i2 = length;
                    final XSNamedMapEntry[] xSNamedMapEntryArr = entries;
                    return new Iterator() { // from class: mf.org.apache.xerces.impl.xs.util.XSNamedMapImpl.1.1
                        private int index = 0;

                        @Override // java.util.Iterator
                        public boolean hasNext() {
                            return this.index < i2;
                        }

                        @Override // java.util.Iterator
                        public Object next() {
                            if (this.index < i2) {
                                XSNamedMapEntry[] xSNamedMapEntryArr2 = xSNamedMapEntryArr;
                                int i3 = this.index;
                                this.index = i3 + 1;
                                return xSNamedMapEntryArr2[i3];
                            }
                            throw new NoSuchElementException();
                        }

                        @Override // java.util.Iterator
                        public void remove() {
                            throw new UnsupportedOperationException();
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return length;
                }
            };
        }
        return this.fEntrySet;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class XSNamedMapEntry implements Map.Entry {
        private final QName key;
        private final XSObject value;

        public XSNamedMapEntry(QName key, XSObject value) {
            this.key = key;
            this.value = value;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object value) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry e = (Map.Entry) o;
            Object otherKey = e.getKey();
            Object otherValue = e.getValue();
            if (this.key == null) {
                if (otherKey != null) {
                    return false;
                }
            } else if (!this.key.equals(otherKey)) {
                return false;
            }
            if (this.value == null) {
                if (otherValue != null) {
                    return false;
                }
            } else if (!this.value.equals(otherValue)) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return (this.key == null ? 0 : this.key.hashCode()) ^ (this.value != null ? this.value.hashCode() : 0);
        }

        public String toString() {
            StringBuffer buffer = new StringBuffer();
            buffer.append(String.valueOf(this.key));
            buffer.append('=');
            buffer.append(String.valueOf(this.value));
            return buffer.toString();
        }
    }
}
