package com.inmobi.ads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.rendering.RenderView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ViewableAd.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class bw {

    @NonNull
    AdContainer a;

    @Nullable
    a b;

    @Nullable
    protected WeakReference<View> c;

    @Nullable
    public abstract View a(View view, ViewGroup viewGroup, boolean z);

    public abstract void a(int i);

    public abstract void a(Context context, int i);

    public abstract void a(@Nullable View... viewArr);

    public abstract void d();

    /* JADX INFO: compiled from: ViewableAd.java */
    /* JADX INFO: loaded from: classes5.dex */
    static abstract class a {
        private boolean a;

        public abstract View a(View view, ViewGroup viewGroup, boolean z, RenderView renderView);

        a() {
        }

        public boolean b() {
            return this.a;
        }

        public void a() {
            if (!this.a) {
                this.a = true;
            }
        }
    }

    public bw() {
    }

    public bw(@NonNull AdContainer adContainer) {
        this.a = adContainer;
    }

    @Nullable
    public a f() {
        return this.b;
    }

    protected final void a(View view) {
        this.c = new WeakReference<>(view);
    }

    @NonNull
    b c() {
        return new b();
    }

    @Nullable
    public View b() {
        if (this.c == null) {
            return null;
        }
        return this.c.get();
    }

    @Nullable
    public View a() {
        return null;
    }

    public void e() {
        if (this.c != null) {
            this.c.clear();
        }
    }
}
