package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public final class kl<L, R> extends km<L, R> {
    private static final kl c = a(null, null);
    public final L a;
    public final R b;

    public static <L, R> kl<L, R> a(L l, R r) {
        return new kl<>(l, r);
    }

    public kl(L l, R r) {
        this.a = l;
        this.b = r;
    }

    @Override // com.google.obf.km
    public L a() {
        return this.a;
    }

    @Override // com.google.obf.km
    public R b() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public R setValue(R r) {
        throw new UnsupportedOperationException();
    }
}
