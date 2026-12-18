package com.facebook.ads.internal.o;

import android.support.annotation.Nullable;
import com.facebook.ads.internal.o.d;
import com.facebook.ads.internal.o.f;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class e<T extends f, E extends d> {
    private final Map<Class<E>, List<WeakReference<T>>> a = new HashMap();
    private final Queue<E> b = new ArrayDeque();

    private void a(List<WeakReference<T>> list) {
        if (list != null) {
            int i = 0;
            for (int i2 = 0; i2 < list.size(); i2++) {
                WeakReference<T> weakReference = list.get(i2);
                if (weakReference.get() != null) {
                    list.set(i, weakReference);
                    i++;
                }
            }
            for (int size = list.size() - 1; size >= i; size--) {
                list.remove(size);
            }
        }
    }

    public synchronized void a(E e) {
        List<WeakReference<T>> list;
        if (this.b.isEmpty()) {
            this.b.add(e);
            while (!this.b.isEmpty()) {
                E ePeek = this.b.peek();
                if (this.a != null && (list = this.a.get(ePeek.getClass())) != null) {
                    a(list);
                    if (!list.isEmpty()) {
                        Iterator it = new ArrayList(list).iterator();
                        while (it.hasNext()) {
                            f fVar = (f) ((WeakReference) it.next()).get();
                            if (fVar != null && fVar.b(ePeek)) {
                                fVar.a(ePeek);
                            }
                        }
                    }
                }
                this.b.remove();
            }
        } else {
            this.b.add(e);
        }
    }

    public synchronized void a(T... tArr) {
        if (tArr != null) {
            for (T t : tArr) {
                a(t);
            }
        }
    }

    public synchronized boolean a(T t) {
        boolean zAdd;
        if (t == null) {
            zAdd = false;
        } else {
            Class<E> clsA = t.a();
            if (this.a.get(clsA) == null) {
                this.a.put(clsA, new ArrayList());
            }
            List<WeakReference<T>> list = this.a.get(clsA);
            a(list);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).get() == t) {
                    zAdd = false;
                }
            }
            zAdd = list.add(new WeakReference<>(t));
        }
        return zAdd;
    }

    public synchronized void b(T... tArr) {
        if (tArr != null) {
            for (T t : tArr) {
                b(t);
            }
        }
    }

    public synchronized boolean b(@Nullable T t) {
        boolean z;
        if (t == null) {
            z = false;
        } else {
            List<WeakReference<T>> list = this.a.get(t.a());
            if (list == null) {
                z = false;
            } else {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (list.get(i).get() == t) {
                        list.get(i).clear();
                        z = true;
                    }
                }
                z = false;
            }
        }
        return z;
    }
}
