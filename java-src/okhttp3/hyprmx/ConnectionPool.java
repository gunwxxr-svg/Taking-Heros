package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.connection.RealConnection;
import okhttp3.hyprmx.internal.connection.RouteDatabase;
import okhttp3.hyprmx.internal.connection.StreamAllocation;
import okhttp3.hyprmx.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class ConnectionPool {
    static final Executor a = null;
    static final /* synthetic */ boolean g = false;
    final int b;
    final Runnable c;
    final Deque<RealConnection> d;
    final RouteDatabase e;
    boolean f;
    private final long h;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/ConnectionPool;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/ConnectionPool;-><clinit>()V");
            safedk_ConnectionPool_clinit_ea612ee81a2e9f4775a50b72f5e2af1b();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/ConnectionPool;-><clinit>()V");
        }
    }

    static void safedk_ConnectionPool_clinit_ea612ee81a2e9f4775a50b72f5e2af1b() {
        g = !ConnectionPool.class.desiredAssertionStatus();
        a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp ConnectionPool", true));
    }

    public ConnectionPool() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public ConnectionPool(int maxIdleConnections, long keepAliveDuration, TimeUnit timeUnit) {
        this.c = new Runnable() { // from class: okhttp3.hyprmx.ConnectionPool.1
            @Override // java.lang.Runnable
            public final void run() {
                while (true) {
                    long jA = ConnectionPool.this.a(System.nanoTime());
                    if (jA == -1) {
                        return;
                    }
                    if (jA > 0) {
                        long j = jA / 1000000;
                        long j2 = jA - (j * 1000000);
                        synchronized (ConnectionPool.this) {
                            try {
                                ConnectionPool.this.wait(j, (int) j2);
                            } catch (InterruptedException e) {
                            }
                        }
                    }
                }
            }
        };
        this.d = new ArrayDeque();
        this.e = new RouteDatabase();
        this.b = maxIdleConnections;
        this.h = timeUnit.toNanos(keepAliveDuration);
        if (keepAliveDuration <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: " + keepAliveDuration);
        }
    }

    public final synchronized int idleConnectionCount() {
        int i;
        i = 0;
        Iterator<RealConnection> it = this.d.iterator();
        while (it.hasNext()) {
            i = it.next().allocations.isEmpty() ? i + 1 : i;
        }
        return i;
    }

    public final synchronized int connectionCount() {
        return this.d.size();
    }

    public final void evictAll() {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<RealConnection> it = this.d.iterator();
            while (it.hasNext()) {
                RealConnection next = it.next();
                if (next.allocations.isEmpty()) {
                    next.noNewStreams = true;
                    arrayList.add(next);
                    it.remove();
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Util.closeQuietly(((RealConnection) it2.next()).socket());
        }
    }

    final long a(long j) {
        int size;
        RealConnection realConnection = null;
        long j2 = Long.MIN_VALUE;
        synchronized (this) {
            int i = 0;
            int i2 = 0;
            for (RealConnection realConnection2 : this.d) {
                List<Reference<StreamAllocation>> list = realConnection2.allocations;
                int i3 = 0;
                while (true) {
                    if (i3 < list.size()) {
                        Reference<StreamAllocation> reference = list.get(i3);
                        if (reference.get() != null) {
                            i3++;
                        } else {
                            Platform.get().logCloseableLeak("A connection to " + realConnection2.route().address().url() + " was leaked. Did you forget to close a response body?", ((StreamAllocation.StreamAllocationReference) reference).callStackTrace);
                            list.remove(i3);
                            realConnection2.noNewStreams = true;
                            if (list.isEmpty()) {
                                realConnection2.idleAtNanos = j - this.h;
                                size = 0;
                                break;
                            }
                        }
                    } else {
                        size = list.size();
                        break;
                    }
                }
                if (size > 0) {
                    i2++;
                } else {
                    int i4 = i + 1;
                    long j3 = j - realConnection2.idleAtNanos;
                    if (j3 <= j2) {
                        j3 = j2;
                        realConnection2 = realConnection;
                    }
                    j2 = j3;
                    realConnection = realConnection2;
                    i = i4;
                }
            }
            if (j2 >= this.h || i > this.b) {
                this.d.remove(realConnection);
                Util.closeQuietly(realConnection.socket());
                return 0L;
            }
            if (i > 0) {
                return this.h - j2;
            }
            if (i2 > 0) {
                return this.h;
            }
            this.f = false;
            return -1L;
        }
    }
}
