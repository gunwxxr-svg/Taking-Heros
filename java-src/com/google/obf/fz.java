package com.google.obf;

import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fz<T> extends ew<T> {
    private final et<T> a;
    private final el<T> b;
    private final eg c;
    private final gd<T> d;
    private final ex e;
    private final a f = new a();
    private ew<T> g;

    /* JADX INFO: compiled from: IMASDK */
    private final class a implements ek, es {
        private a() {
        }
    }

    public fz(et<T> etVar, el<T> elVar, eg egVar, gd<T> gdVar, ex exVar) {
        this.a = etVar;
        this.b = elVar;
        this.c = egVar;
        this.d = gdVar;
        this.e = exVar;
    }

    /* JADX INFO: compiled from: IMASDK */
    private static final class b implements ex {
        private final gd<?> a;
        private final boolean b;
        private final Class<?> c;
        private final et<?> d;
        private final el<?> e;

        b(Object obj, gd<?> gdVar, boolean z, Class<?> cls) {
            this.d = obj instanceof et ? (et) obj : null;
            this.e = obj instanceof el ? (el) obj : null;
            fd.a((this.d == null && this.e == null) ? false : true);
            this.a = gdVar;
            this.b = z;
            this.c = cls;
        }

        @Override // com.google.obf.ex
        public <T> ew<T> a(eg egVar, gd<T> gdVar) {
            boolean zIsAssignableFrom;
            if (this.a != null) {
                zIsAssignableFrom = this.a.equals(gdVar) || (this.b && this.a.b() == gdVar.a());
            } else {
                zIsAssignableFrom = this.c.isAssignableFrom(gdVar.a());
            }
            if (zIsAssignableFrom) {
                return new fz(this.d, this.e, egVar, gdVar, this);
            }
            return null;
        }
    }

    @Override // com.google.obf.ew
    public T read(ge geVar) throws IOException {
        if (this.b == null) {
            return a().read(geVar);
        }
        em emVarA = fm.a(geVar);
        if (emVarA.j()) {
            return null;
        }
        try {
            return this.b.b(emVarA, this.d.b(), this.f);
        } catch (eq e) {
            throw e;
        } catch (Exception e2) {
            throw new eq(e2);
        }
    }

    @Override // com.google.obf.ew
    public void write(gg ggVar, T t) throws IOException {
        if (this.a == null) {
            a().write(ggVar, t);
        } else if (t == null) {
            ggVar.f();
        } else {
            fm.a(this.a.a(t, this.d.b(), this.f), ggVar);
        }
    }

    private ew<T> a() {
        ew<T> ewVar = this.g;
        if (ewVar != null) {
            return ewVar;
        }
        ew<T> ewVarA = this.c.a(this.e, this.d);
        this.g = ewVarA;
        return ewVarA;
    }

    public static ex a(gd<?> gdVar, Object obj) {
        return new b(obj, gdVar, false, null);
    }

    public static ex b(gd<?> gdVar, Object obj) {
        return new b(obj, gdVar, gdVar.b() == gdVar.a(), null);
    }
}
