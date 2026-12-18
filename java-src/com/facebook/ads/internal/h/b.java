package com.facebook.ads.internal.h;

import android.content.Context;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    private static final String a = null;
    private static final ExecutorService b = null;
    private static final ExecutorService c = null;
    private final d e;
    private final e f;
    private final com.facebook.ads.internal.h.c g;
    private final Handler d = new Handler();
    private final List<Callable<Boolean>> h = new ArrayList();

    /* JADX INFO: loaded from: classes2.dex */
    private class a implements Callable<Boolean> {
        private final String b;

        public a(String str) {
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(b.this.g.a(this.b));
        }
    }

    /* JADX INFO: renamed from: com.facebook.ads.internal.h.b$b, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    private class CallableC0048b implements Callable<Boolean> {
        private final String b;
        private final int c;
        private final int d;

        public CallableC0048b(String str, int i, int i2) {
            this.b = str;
            this.c = i;
            this.d = i2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(b.this.e.a(this.b, this.c, this.d) != null);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class c implements Callable<Boolean> {
        private final String b;

        public c(String str) {
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(b.this.f.a(this.b));
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/h/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/h/b;-><clinit>()V");
            safedk_b_clinit_841a2bd3d1bef0e40f36b86dc069b70f();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/h/b;-><clinit>()V");
        }
    }

    public b(Context context) {
        this.e = d.a(context);
        this.f = e.a(context);
        this.g = com.facebook.ads.internal.h.c.a(context);
    }

    static void safedk_b_clinit_841a2bd3d1bef0e40f36b86dc069b70f() {
        a = b.class.getSimpleName();
        b = Executors.newSingleThreadExecutor();
        c = Executors.newFixedThreadPool(5);
    }

    public void a(@Nullable final com.facebook.ads.internal.h.a aVar) {
        final ArrayList arrayList = new ArrayList(this.h);
        FacebookAudienceNetworkThreadBridge.executorExecute(b, new Runnable() { // from class: com.facebook.ads.internal.h.b.1
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<Future> arrayList2 = new ArrayList(arrayList.size());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(b.c.submit((Callable) it.next()));
                }
                final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                try {
                    for (Future future : arrayList2) {
                        atomicBoolean.set(((Boolean) future.get()).booleanValue() & atomicBoolean.get());
                    }
                } catch (InterruptedException | ExecutionException e) {
                    Log.e(b.a, "Exception while executing cache downloads.", e);
                    atomicBoolean.set(false);
                }
                b.this.d.post(new Runnable() { // from class: com.facebook.ads.internal.h.b.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (aVar != null) {
                            if (atomicBoolean.get()) {
                                aVar.a();
                            } else {
                                aVar.b();
                            }
                        }
                    }
                });
            }
        });
        this.h.clear();
    }

    public void a(String str) {
        this.h.add(new c(str));
    }

    public void a(String str, int i, int i2) {
        this.h.add(new CallableC0048b(str, i, i2));
    }

    public void b(String str) {
        this.h.add(new a(str));
    }

    public String c(String str) {
        return this.f.b(str);
    }

    public String d(String str) {
        return this.g.b(str);
    }
}
