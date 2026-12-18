package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
abstract class av {
    protected final ar a;
    private long b = -1;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a extends s {
        public a(String str) {
            super(str);
        }
    }

    protected av(ar arVar) {
        this.a = arVar;
    }

    protected abstract void a(dw dwVar, long j) throws s;

    protected abstract boolean a(dw dwVar) throws s;

    public final void a(long j) {
        this.b = j;
    }

    public final long a() {
        return this.b;
    }

    public final void b(dw dwVar, long j) throws s {
        if (a(dwVar)) {
            a(dwVar, j);
        }
    }
}
