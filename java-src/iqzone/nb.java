package iqzone;

/* JADX INFO: compiled from: SynchronizedPushProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class nb<T> implements my<T> {
    private final my<T> a;

    public nb(my<T> internal) {
        this.a = internal;
    }

    @Override // iqzone.mz
    public synchronized T b() throws lp {
        return this.a.b();
    }

    @Override // iqzone.my
    public synchronized void a(T value) throws lp {
        this.a.a(value);
    }
}
