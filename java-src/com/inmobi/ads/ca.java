package com.inmobi.ads;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: VisibilityTracker.java */
/* JADX INFO: loaded from: classes.dex */
abstract class ca {
    private static final String d = null;
    boolean a;

    @NonNull
    final Map<View, d> b;

    @Nullable
    c c;

    @NonNull
    private final ArrayList<View> e;
    private long f;

    @NonNull
    private final a g;

    @NonNull
    private final b h;

    @NonNull
    private final Handler i;
    private boolean j;

    /* JADX INFO: compiled from: VisibilityTracker.java */
    /* JADX INFO: loaded from: classes3.dex */
    interface a {
        boolean a(@Nullable View view, @Nullable View view2, int i, Object obj);
    }

    /* JADX INFO: compiled from: VisibilityTracker.java */
    /* JADX INFO: loaded from: classes3.dex */
    interface c {
        void a(List<View> list, List<View> list2);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/ca;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/ca;-><clinit>()V");
            safedk_ca_clinit_919d2754bbd5c26b667252ab344302f4();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/ca;-><clinit>()V");
        }
    }

    protected abstract int a();

    protected abstract void b();

    static /* synthetic */ boolean a(ca caVar) {
        caVar.j = false;
        return false;
    }

    static void safedk_ca_clinit_919d2754bbd5c26b667252ab344302f4() {
        d = ca.class.getSimpleName();
    }

    /* JADX INFO: compiled from: VisibilityTracker.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class d {
        int a;
        long b;
        View c;
        Object d;

        d() {
        }
    }

    ca(a aVar) {
        this(new WeakHashMap(10), aVar, new Handler(Looper.getMainLooper()));
    }

    private ca(@NonNull Map<View, d> map, @NonNull a aVar, @NonNull Handler handler) {
        this.f = 0L;
        this.a = true;
        this.b = map;
        this.g = aVar;
        this.i = handler;
        this.h = new b(this);
        this.e = new ArrayList<>(50);
    }

    public void c() {
        this.h.run();
        this.i.removeCallbacksAndMessages(null);
        this.j = false;
        this.a = true;
    }

    public void d() {
        this.a = false;
        g();
    }

    protected final void a(@NonNull View view) {
        if (this.b.remove(view) != null) {
            this.f--;
            if (this.b.size() == 0) {
                c();
            }
        }
    }

    protected final void f() {
        this.b.clear();
        this.i.removeMessages(0);
        this.j = false;
    }

    final View a(@Nullable Object obj) {
        View key;
        if (obj == null) {
            return null;
        }
        Iterator<Map.Entry<View, d>> it = this.b.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                key = null;
                break;
            }
            Map.Entry<View, d> next = it.next();
            if (next.getValue().d.equals(obj)) {
                key = next.getKey();
                break;
            }
        }
        if (key != null) {
            a(key);
            return key;
        }
        return key;
    }

    protected void e() {
        f();
        this.c = null;
        this.a = true;
    }

    final void g() {
        if (!this.j && !this.a) {
            this.j = true;
            this.i.postDelayed(this.h, a());
        }
    }

    /* JADX INFO: compiled from: VisibilityTracker.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class b implements Runnable {
        private WeakReference<ca> c;

        @NonNull
        private final ArrayList<View> b = new ArrayList<>();

        @NonNull
        private final ArrayList<View> a = new ArrayList<>();

        b(ca caVar) {
            this.c = new WeakReference<>(caVar);
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar;
            ca caVar = this.c.get();
            if (caVar != null) {
                ca.a(caVar);
                for (Map.Entry entry : caVar.b.entrySet()) {
                    View view = (View) entry.getKey();
                    if (caVar.g.a(((d) entry.getValue()).c, view, ((d) entry.getValue()).a, ((d) entry.getValue()).d)) {
                        this.a.add(view);
                    } else {
                        this.b.add(view);
                    }
                }
            }
            if (caVar != null && (cVar = caVar.c) != null) {
                cVar.a(this.a, this.b);
            }
            this.a.clear();
            this.b.clear();
            if (caVar != null) {
                caVar.b();
            }
        }
    }

    protected final void a(@NonNull View view, @Nullable Object obj, int i) {
        d dVar = this.b.get(view);
        if (dVar == null) {
            dVar = new d();
            this.b.put(view, dVar);
            this.f++;
        }
        dVar.a = i;
        dVar.b = this.f;
        dVar.c = view;
        dVar.d = obj;
        if (this.f % 50 == 0) {
            long j = this.f - 50;
            for (Map.Entry<View, d> entry : this.b.entrySet()) {
                if (entry.getValue().b < j) {
                    this.e.add(entry.getKey());
                }
            }
            Iterator<View> it = this.e.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            this.e.clear();
        }
        if (1 != this.b.size()) {
            return;
        }
        d();
    }
}
