package iqzone;

/* JADX INFO: compiled from: SynchronizedCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class mo<Key, Value> implements mb<Key, Value> {
    private final mb<Key, Value> a;

    public mo(mb<Key, Value> internal) {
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

    @Override // iqzone.mb
    public synchronized void a() throws lp {
        this.a.a();
    }

    @Override // iqzone.mb
    public synchronized void c(Key key) throws lp {
        this.a.c(key);
    }

    @Override // iqzone.mb
    public synchronized void a(Key key, Value value) throws lp {
        this.a.a(key, value);
    }
}
