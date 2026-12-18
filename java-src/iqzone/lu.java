package iqzone;

/* JADX INFO: compiled from: ConverterConverter.java */
/* JADX INFO: loaded from: classes4.dex */
public class lu<Key, NewVal, OldVal> implements lt<Key, NewVal> {
    private final lt<Key, OldVal> a;
    private final lt<OldVal, NewVal> b;

    public lu(lt<Key, OldVal> oldConverter, lt<OldVal, NewVal> valConverter) {
        this.a = oldConverter;
        this.b = valConverter;
    }

    @Override // iqzone.lt
    public NewVal b(Key key) throws lp {
        return (NewVal) this.b.b(this.a.b(key));
    }

    @Override // iqzone.lt
    public Key a(NewVal newval) throws lp {
        return (Key) this.a.a(this.b.a(newval));
    }
}
