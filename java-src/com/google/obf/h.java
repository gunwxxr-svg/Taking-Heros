package com.google.obf;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public interface h {

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a(int i, Object obj) throws g;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class b {
        public static h a(int i) {
            return new i(i, 2500, 5000);
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public interface c {
        void a();

        void a(g gVar);

        void a(boolean z, int i);
    }

    int a();

    void a(long j);

    void a(a aVar, int i, Object obj);

    void a(c cVar);

    void a(boolean z);

    void a(x... xVarArr);

    void b();

    void b(a aVar, int i, Object obj);

    void b(c cVar);

    void c();

    long d();

    long e();
}
