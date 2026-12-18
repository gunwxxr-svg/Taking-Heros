package iqzone;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Action.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class jo<T> {
    final ki a;
    final kl b;
    final WeakReference<T> c;
    final boolean d;
    final int e;
    final int f;
    final int g;
    final Drawable h;
    final String i;
    final Object j;
    boolean k;
    boolean l;

    abstract void a();

    abstract void a(Bitmap bitmap, ki.d dVar);

    /* JADX INFO: compiled from: Action.java */
    static class a<M> extends WeakReference<M> {
        final jo a;

        public a(jo action, M referent, ReferenceQueue<? super M> q) {
            super(referent, q);
            this.a = action;
        }
    }

    jo(ki picasso, T target, kl request, int memoryPolicy, int networkPolicy, int errorResId, Drawable errorDrawable, String key, Object tag, boolean noFade) {
        this.a = picasso;
        this.b = request;
        this.c = target == null ? null : new a(this, target, picasso.i);
        this.e = memoryPolicy;
        this.f = networkPolicy;
        this.d = noFade;
        this.g = errorResId;
        this.h = errorDrawable;
        this.i = key;
        this.j = tag == null ? this : tag;
    }

    void b() {
        this.l = true;
    }

    kl c() {
        return this.b;
    }

    T d() {
        if (this.c == null) {
            return null;
        }
        return this.c.get();
    }

    String e() {
        return this.i;
    }

    boolean f() {
        return this.l;
    }

    boolean g() {
        return this.k;
    }

    int h() {
        return this.e;
    }

    int i() {
        return this.f;
    }

    ki j() {
        return this.a;
    }

    ki.e k() {
        return this.b.r;
    }

    Object l() {
        return this.j;
    }
}
