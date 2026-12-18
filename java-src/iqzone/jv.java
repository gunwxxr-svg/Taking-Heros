package iqzone;

import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: DeferredRequestCreator.java */
/* JADX INFO: loaded from: classes3.dex */
class jv implements ViewTreeObserver.OnPreDrawListener {
    final km a;
    final WeakReference<ImageView> b;
    js c;

    jv(km creator, ImageView target, js callback) {
        this.a = creator;
        this.b = new WeakReference<>(target);
        this.c = callback;
        target.getViewTreeObserver().addOnPreDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ImageView target = this.b.get();
        if (target != null) {
            ViewTreeObserver vto = target.getViewTreeObserver();
            if (vto.isAlive()) {
                int width = target.getWidth();
                int height = target.getHeight();
                if (width > 0 && height > 0) {
                    vto.removeOnPreDrawListener(this);
                    this.a.a().a(width, height).a(target, this.c);
                }
            }
        }
        return true;
    }

    void a() {
        this.c = null;
        ImageView target = this.b.get();
        if (target != null) {
            ViewTreeObserver vto = target.getViewTreeObserver();
            if (vto.isAlive()) {
                vto.removeOnPreDrawListener(this);
            }
        }
    }
}
