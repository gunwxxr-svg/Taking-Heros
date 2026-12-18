package com.tapjoy.internal;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class dt extends AbstractList implements Serializable, RandomAccess {
    List a;
    private final List b;

    dt(List list) {
        this.b = list;
        this.a = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int index) {
        return this.a.get(index);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int index, Object obj) {
        if (this.a == this.b) {
            this.a = new ArrayList(this.b);
        }
        return this.a.set(index, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int index, Object obj) {
        if (this.a == this.b) {
            this.a = new ArrayList(this.b);
        }
        this.a.add(index, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int index) {
        if (this.a == this.b) {
            this.a = new ArrayList(this.b);
        }
        return this.a.remove(index);
    }
}
