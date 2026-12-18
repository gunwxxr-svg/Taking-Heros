package com.my.target;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.AnyThread;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import com.my.target.ak;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: AdFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c<T extends ak> {

    @NonNull
    protected final com.my.target.b adConfig;

    @NonNull
    protected final a<T> r;

    @Nullable
    protected String s;

    @Nullable
    private b<T> u;

    /* JADX INFO: compiled from: AdFactory.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a<T extends ak> {
        boolean a();

        @NonNull
        d<T> b();

        @Nullable
        e<T> c();

        @NonNull
        f d();
    }

    /* JADX INFO: compiled from: AdFactory.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface b<T extends ak> {
        void b(@Nullable T t, @Nullable String str);
    }

    public c(@NonNull a<T> aVar, @NonNull com.my.target.b bVar) {
        this.r = aVar;
        this.adConfig = bVar;
    }

    @NonNull
    @AnyThread
    public final c<T> a(@NonNull b<T> bVar) {
        this.u = bVar;
        return this;
    }

    @NonNull
    @AnyThread
    public final c<T> a(@NonNull Context context) {
        final Context applicationContext = context.getApplicationContext();
        h.a(new Runnable() { // from class: com.my.target.c.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                c.this.a(c.this.c(applicationContext), c.this.s);
            }
        });
        return this;
    }

    @WorkerThread
    @Nullable
    public final T b(@NonNull Context context) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            g.b("[AdFactory] method getAdSync called from main thread");
            return null;
        }
        return (T) c(context.getApplicationContext());
    }

    @Nullable
    protected T c(@NonNull Context context) {
        e<T> eVarC;
        ae aeVarA = this.r.d().a(this.adConfig, context);
        at atVarAh = at.ah();
        String strA = a(aeVarA, atVarAh, context);
        if (strA == null) {
            return null;
        }
        d<T> dVarB = this.r.b();
        ak akVarA = dVarB.a(strA, aeVarA, null, this.adConfig, context);
        ak akVarA2 = this.r.a() ? a(aeVarA.D(), akVarA, dVarB, atVarAh, context) : akVarA;
        if (akVarA2 != null && (eVarC = this.r.c()) != null) {
            akVarA2 = eVarC.a(akVarA2, this.adConfig, context);
        }
        return (T) akVarA2;
    }

    @Nullable
    protected String a(@NonNull ae aeVar, @NonNull at atVar, @NonNull Context context) {
        atVar.f(aeVar.getUrl(), context);
        if (atVar.ak()) {
            return atVar.al();
        }
        this.s = atVar.j();
        return null;
    }

    @Nullable
    protected T a(@NonNull List<ae> list, @Nullable T t, @NonNull d<T> dVar, @NonNull at atVar, @NonNull Context context) {
        if (list.size() <= 0) {
            return t;
        }
        Iterator<ae> it = list.iterator();
        T t2 = t;
        while (it.hasNext()) {
            t2 = (T) a(it.next(), t2, dVar, atVar, context);
        }
        return t2;
    }

    @Nullable
    protected T a(@NonNull ae aeVar, @Nullable T t, @NonNull d<T> dVar, @NonNull at atVar, @NonNull Context context) {
        ak akVarA;
        atVar.f(aeVar.getUrl(), context);
        if (atVar.ak()) {
            cl.a(aeVar.n(aq.a.dF), context);
            int bannersCount = t != null ? t.getBannersCount() : 0;
            String strAl = atVar.al();
            if (strAl != null) {
                akVarA = a(aeVar.D(), dVar.a(strAl, aeVar, t, this.adConfig, context), dVar, atVar, context);
            } else {
                akVarA = t;
            }
            if (bannersCount == (akVarA != null ? akVarA.getBannersCount() : 0)) {
                cl.a(aeVar.n(aq.a.dG), context);
                ae aeVarB = aeVar.B();
                if (aeVarB != null) {
                    akVarA = a(aeVarB, akVarA, dVar, atVar, context);
                }
            }
            return (T) akVarA;
        }
        return t;
    }

    protected void a(@Nullable final T t, @Nullable final String str) {
        if (this.u != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.u.b(t, str);
                this.u = null;
            } else {
                h.c(new Runnable() { // from class: com.my.target.c.2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public void run() {
                        if (c.this.u != null) {
                            c.this.u.b(t, str);
                            c.this.u = null;
                        }
                    }
                });
            }
        }
    }
}
