package iqzone;

/* JADX INFO: compiled from: SynchronizedResourceLoader.java */
/* JADX INFO: loaded from: classes4.dex */
public class mu<Key, Value> implements mt<Key, Value> {
    private final mt<Key, Value> a;

    public mu(mt<Key, Value> internal) {
        this.a = internal;
    }

    @Override // iqzone.mt
    public synchronized boolean b(Key key) throws lp {
        return this.a.b(key);
    }

    @Override // iqzone.mt
    public synchronized Value a(Key key) throws lp {
        return this.a.a(key);
    }
}
