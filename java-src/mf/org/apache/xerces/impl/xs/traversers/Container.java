package mf.org.apache.xerces.impl.xs.traversers;

/* JADX INFO: compiled from: XSAttributeChecker.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class Container {
    static final int THRESHOLD = 5;
    int pos = 0;
    OneAttr[] values;

    abstract OneAttr get(String str);

    abstract void put(String str, OneAttr oneAttr);

    Container() {
    }

    static Container getContainer(int size) {
        return size > 5 ? new LargeContainer(size) : new SmallContainer(size);
    }
}
