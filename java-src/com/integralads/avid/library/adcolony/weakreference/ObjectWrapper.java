package com.integralads.avid.library.adcolony.weakreference;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class ObjectWrapper<T> {
    private WeakReference<T> a;

    public ObjectWrapper(T r) {
        this.a = new WeakReference<>(r);
    }

    public T get() {
        return this.a.get();
    }

    public void set(T value) {
        this.a = new WeakReference<>(value);
    }

    public boolean isEmpty() {
        return get() == null;
    }

    public boolean contains(Object obj) {
        T t = get();
        return (t == null || obj == null || !t.equals(obj)) ? false : true;
    }
}
