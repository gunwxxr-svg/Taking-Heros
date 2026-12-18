package okhttp3.hyprmx;

import com.safedk.android.internal.partials.OkHttpThreadBridge;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;

/* JADX INFO: loaded from: classes.dex */
public final class Dispatcher {

    @Nullable
    private Runnable c;

    @Nullable
    private ExecutorService d;
    private int a = 64;
    private int b = 5;
    private final Deque<a.C0324a> e = new ArrayDeque();
    private final Deque<a.C0324a> f = new ArrayDeque();
    private final Deque<a> g = new ArrayDeque();

    public Dispatcher(ExecutorService executorService) {
        this.d = executorService;
    }

    public Dispatcher() {
    }

    public final synchronized ExecutorService executorService() {
        if (this.d == null) {
            this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp Dispatcher", false));
        }
        return this.d;
    }

    public final synchronized void setMaxRequests(int maxRequests) {
        try {
            if (maxRequests <= 0) {
                throw new IllegalArgumentException("max < 1: " + maxRequests);
            }
            this.a = maxRequests;
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int getMaxRequests() {
        return this.a;
    }

    public final synchronized void setMaxRequestsPerHost(int maxRequestsPerHost) {
        try {
            if (maxRequestsPerHost <= 0) {
                throw new IllegalArgumentException("max < 1: " + maxRequestsPerHost);
            }
            this.b = maxRequestsPerHost;
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int getMaxRequestsPerHost() {
        return this.b;
    }

    public final synchronized void setIdleCallback(@Nullable Runnable idleCallback) {
        this.c = idleCallback;
    }

    final synchronized void a(a.C0324a c0324a) {
        if (this.f.size() < this.a && c(c0324a) < this.b) {
            this.f.add(c0324a);
            OkHttpThreadBridge.executorExecute(executorService(), c0324a);
        } else {
            this.e.add(c0324a);
        }
    }

    public final synchronized void cancelAll() {
        Iterator<a.C0324a> it = this.e.iterator();
        while (it.hasNext()) {
            a.this.cancel();
        }
        Iterator<a.C0324a> it2 = this.f.iterator();
        while (it2.hasNext()) {
            a.this.cancel();
        }
        Iterator<a> it3 = this.g.iterator();
        while (it3.hasNext()) {
            it3.next().cancel();
        }
    }

    private void a() {
        if (this.f.size() < this.a && !this.e.isEmpty()) {
            Iterator<a.C0324a> it = this.e.iterator();
            while (it.hasNext()) {
                a.C0324a next = it.next();
                if (c(next) < this.b) {
                    it.remove();
                    this.f.add(next);
                    OkHttpThreadBridge.executorExecute(executorService(), next);
                }
                if (this.f.size() >= this.a) {
                    return;
                }
            }
        }
    }

    private int c(a.C0324a c0324a) {
        int i = 0;
        Iterator<a.C0324a> it = this.f.iterator();
        while (true) {
            int i2 = i;
            if (it.hasNext()) {
                i = it.next().a().equals(c0324a.a()) ? i2 + 1 : i2;
            } else {
                return i2;
            }
        }
    }

    final synchronized void a(a aVar) {
        this.g.add(aVar);
    }

    final void b(a.C0324a c0324a) {
        a(this.f, c0324a, true);
    }

    final void b(a aVar) {
        a(this.g, aVar, false);
    }

    private <T> void a(Deque<T> deque, T t, boolean z) {
        int iRunningCallsCount;
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            if (z) {
                a();
            }
            iRunningCallsCount = runningCallsCount();
            runnable = this.c;
        }
        if (iRunningCallsCount == 0 && runnable != null) {
            runnable.run();
        }
    }

    public final synchronized List<Call> queuedCalls() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<a.C0324a> it = this.e.iterator();
        while (it.hasNext()) {
            arrayList.add(a.this);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final synchronized List<Call> runningCalls() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.g);
        Iterator<a.C0324a> it = this.f.iterator();
        while (it.hasNext()) {
            arrayList.add(a.this);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final synchronized int queuedCallsCount() {
        return this.e.size();
    }

    public final synchronized int runningCallsCount() {
        return this.f.size() + this.g.size();
    }
}
