package com.google.obf;

import java.util.Set;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jm<E> extends jj<E> implements Set<E> {
    private transient jk<E> a;

    static int a(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            jb.a(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit <<= 1;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    @Override // com.google.obf.jj, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public abstract jx<E> iterator();

    jm() {
    }

    boolean d() {
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof jm) && d() && ((jm) obj).d() && hashCode() != obj.hashCode()) {
            return false;
        }
        return jv.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return jv.a(this);
    }

    @Override // com.google.obf.jj
    public jk<E> b() {
        jk<E> jkVar = this.a;
        if (jkVar != null) {
            return jkVar;
        }
        jk<E> jkVarE = e();
        this.a = jkVarE;
        return jkVarE;
    }

    jk<E> e() {
        return jk.a(toArray());
    }
}
