package com.google.obf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class ej extends em implements Iterable<em> {
    private final List<em> a = new ArrayList();

    public void a(em emVar) {
        if (emVar == null) {
            emVar = eo.a;
        }
        this.a.add(emVar);
    }

    @Override // java.lang.Iterable
    public Iterator<em> iterator() {
        return this.a.iterator();
    }

    @Override // com.google.obf.em
    public Number a() {
        if (this.a.size() == 1) {
            return this.a.get(0).a();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.obf.em
    public String b() {
        if (this.a.size() == 1) {
            return this.a.get(0).b();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.obf.em
    public double c() {
        if (this.a.size() == 1) {
            return this.a.get(0).c();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.obf.em
    public long d() {
        if (this.a.size() == 1) {
            return this.a.get(0).d();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.obf.em
    public int e() {
        if (this.a.size() == 1) {
            return this.a.get(0).e();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.obf.em
    public boolean f() {
        if (this.a.size() == 1) {
            return this.a.get(0).f();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof ej) && ((ej) obj).a.equals(this.a));
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
