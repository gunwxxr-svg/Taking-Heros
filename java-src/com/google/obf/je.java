package com.google.obf;

import java.io.Serializable;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
final class je<F, T> extends jr<F> implements Serializable {
    final ix<F, ? extends T> a;
    final jr<T> b;

    je(ix<F, ? extends T> ixVar, jr<T> jrVar) {
        this.a = (ix) jb.a(ixVar);
        this.b = (jr) jb.a(jrVar);
    }

    @Override // com.google.obf.jr, java.util.Comparator
    public int compare(F f, F f2) {
        return this.b.compare(this.a.a(f), this.a.a(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof je)) {
            return false;
        }
        je jeVar = (je) obj;
        return this.a.equals(jeVar.a) && this.b.equals(jeVar.b);
    }

    public int hashCode() {
        return iy.a(this.a, this.b);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.a);
        return new StringBuilder(String.valueOf(strValueOf).length() + 13 + String.valueOf(strValueOf2).length()).append(strValueOf).append(".onResultOf(").append(strValueOf2).append(")").toString();
    }
}
