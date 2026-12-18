package mf.org.apache.html.dom;

/* JADX INFO: compiled from: HTMLCollectionImpl.java */
/* JADX INFO: loaded from: classes5.dex */
class CollectionIndex {
    private int _index;

    int getIndex() {
        return this._index;
    }

    void decrement() {
        this._index--;
    }

    boolean isZero() {
        return this._index <= 0;
    }

    CollectionIndex(int index) {
        this._index = index;
    }
}
