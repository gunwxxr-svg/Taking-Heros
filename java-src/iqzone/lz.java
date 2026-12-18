package iqzone;

/* JADX INFO: compiled from: ReverseConverter.java */
/* JADX INFO: loaded from: classes4.dex */
public class lz<TKey, TValue> implements lt<TKey, TValue> {
    private final lt<TValue, TKey> a;

    public lz(lt<TValue, TKey> internal) {
        this.a = internal;
    }

    @Override // iqzone.lt
    public TValue b(TKey old) throws lp {
        return this.a.a(old);
    }

    @Override // iqzone.lt
    public TKey a(TValue newVal) throws lp {
        return this.a.b(newVal);
    }
}
