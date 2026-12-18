package com.mintegral.msdk.base.common.e;

import android.content.Context;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CommonTaskLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    ThreadPoolExecutor a;
    HashMap<Long, a> b;
    WeakReference<Context> c;

    public b(Context context, int i) {
        if (i == 0) {
            this.a = new ThreadPoolExecutor(1, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        } else {
            this.a = new ThreadPoolExecutor(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        }
        this.a.allowCoreThreadTimeOut(true);
        this.b = new HashMap<>();
        this.c = new WeakReference<>(context);
    }

    public b(Context context) {
        this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, new SynchronousQueue());
        this.a.allowCoreThreadTimeOut(true);
        this.b = new HashMap<>();
        this.c = new WeakReference<>(context);
    }

    public b(Context context, byte b) {
        int iAvailableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        this.a = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 1L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        this.a.allowCoreThreadTimeOut(true);
        this.b = new HashMap<>();
        this.c = new WeakReference<>(context);
    }

    public final synchronized void a(a aVar) {
        if (aVar != null) {
            if (this.b.containsKey(Long.valueOf(a.c()))) {
                a aVar2 = this.b.get(Long.valueOf(a.c()));
                if (aVar2 != null) {
                    aVar2.d();
                }
                this.b.remove(Long.valueOf(a.c()));
            }
        }
    }

    private synchronized void b(final a aVar, final a.b bVar) {
        this.b.put(Long.valueOf(a.c()), aVar);
        aVar.j = new a.b() { // from class: com.mintegral.msdk.base.common.e.b.1
            @Override // com.mintegral.msdk.base.common.e.a.b
            public final void a(int i) {
                if (i == a.EnumC0110a.d || i == a.EnumC0110a.e) {
                    b.this.b.remove(Long.valueOf(a.c()));
                } else if (i == a.EnumC0110a.b && b.this.c.get() == null) {
                    b.this.a();
                }
                if (bVar != null) {
                    bVar.a(i);
                }
            }
        };
    }

    public final synchronized void a() {
        try {
            Iterator<Map.Entry<Long, a>> it = this.b.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().d();
            }
            this.b.clear();
        } catch (Exception e) {
        }
    }

    public final void b(a aVar) {
        b(aVar, null);
        MintegralThreadBridge.executorExecute(this.a, aVar);
    }

    public final void a(a aVar, a.b bVar) {
        b(aVar, bVar);
        MintegralThreadBridge.executorExecute(this.a, aVar);
    }
}
