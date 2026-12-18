package com.google.obf;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
final class jh<T> extends jr<T> implements Serializable {
    final Comparator<T> a;

    jh(Comparator<T> comparator) {
        this.a = (Comparator) jb.a(comparator);
    }

    @Override // com.google.obf.jr, java.util.Comparator
    public int compare(T t, T t2) {
        return this.a.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jh) {
            return this.a.equals(((jh) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
