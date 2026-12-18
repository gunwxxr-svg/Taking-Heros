package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: RunnableStates.java */
/* JADX INFO: loaded from: classes4.dex */
public class le {
    private static final Logger b = null;
    private final int f;
    private final mz<Integer> j;
    private final Executor l;
    private int m;
    private final SortedSet<a> c = new TreeSet();
    private final List<a> d = new LinkedList();
    private final SortedSet<a> e = new TreeSet();
    final SortedSet<a> a = new TreeSet();
    private final Map<Integer, Future> g = new HashMap();
    private final Map<a, Integer> h = new HashMap();
    private final Map<Integer, a> i = new HashMap();
    private final Map<a, kw<Void, Void>> k = new HashMap();

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/le;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/le;-><clinit>()V");
            safedk_le_clinit_479c383d2c106e165de007529ee58d10();
            startTimeStats.stopMeasure("Liqzone/le;-><clinit>()V");
        }
    }

    static void safedk_le_clinit_479c383d2c106e165de007529ee58d10() {
        b = LoggerFactory.getLogger(le.class);
    }

    public le(Executor callbackThreads, int limit, mz<Integer> idProvider) {
        this.l = callbackThreads;
        this.f = limit;
        this.j = idProvider;
    }

    public synchronized void a(Future future, a runnable) {
        try {
            Integer id = this.j.b();
            if (this.a.contains(runnable)) {
                this.g.put(id, future);
                this.h.put(runnable, id);
                this.i.put(id, runnable);
                notifyAll();
            } else {
                future.cancel(true);
            }
        } catch (lp e) {
            throw new RuntimeException("<RunnableStates><1>, This should never happen");
        }
    }

    public synchronized Future a(a runnable) {
        Integer id;
        id = this.h.get(runnable);
        return this.g.get(id);
    }

    public synchronized void a() {
        if (this.a.size() > this.f) {
            throw new RuntimeException("<RunnableStates><2>, Should never have more than limit runing");
        }
        if (this.a.size() == this.f && this.d.size() != 0) {
            a returnVal = this.a.first();
            if (this.c.contains(returnVal)) {
                Future task = a(returnVal);
                task.cancel(true);
            } else if (this.e.contains(returnVal)) {
                final kw<Void, Void> onCanceledBeforeStart = this.k.get(returnVal);
                if (onCanceledBeforeStart != null) {
                    try {
                        IQzoneThreadBridge.executorExecute(this.l, new Runnable() { // from class: iqzone.le.1
                            @Override // java.lang.Runnable
                            public void run() {
                                onCanceledBeforeStart.a(null);
                            }
                        });
                    } catch (Throwable t) {
                        b.error("ERROR IN CANCEL:", t);
                    }
                }
                c(returnVal);
                notifyAll();
            } else {
                throw new RuntimeException("<RunnableStates><3>, should not get here");
            }
        } else {
            while (this.d.size() > this.f) {
                a runnable = this.d.get(0);
                final kw<Void, Void> onCanceledBeforeStart2 = this.k.get(runnable);
                if (onCanceledBeforeStart2 != null) {
                    try {
                        IQzoneThreadBridge.executorExecute(this.l, new Runnable() { // from class: iqzone.le.2
                            @Override // java.lang.Runnable
                            public void run() {
                                onCanceledBeforeStart2.a(null);
                            }
                        });
                    } catch (Throwable t2) {
                        b.error("ERROR IN CANCEL:", t2);
                    }
                }
                c(runnable);
            }
        }
    }

    public synchronized boolean b(a runnable) throws InterruptedException {
        boolean z = false;
        synchronized (this) {
            if (!this.e.contains(runnable)) {
                c(runnable);
            } else if (this.e.contains(runnable)) {
                while (!this.h.containsKey(runnable) && this.e.contains(runnable)) {
                    wait(100L);
                }
                if (!this.e.contains(runnable)) {
                    c(runnable);
                } else {
                    this.e.remove(runnable);
                    this.c.add(runnable);
                    if (this.a.size() > this.f) {
                        throw new RuntimeException("<RunnableStates><4>, what the fuck");
                    }
                    notifyAll();
                    z = true;
                }
            } else {
                throw new RuntimeException("<RunnableStates><5>, shouldn't get here");
            }
        }
        return z;
    }

    public synchronized a b() throws InterruptedException {
        a waited;
        while (true) {
            if (this.a.size() >= this.f || this.d.size() == 0) {
                wait();
            } else {
                waited = this.d.remove(0);
                this.e.add(waited);
                this.a.add(waited);
            }
        }
        return waited;
    }

    public synchronized void c(a runnable) {
        Integer id = this.h.remove(runnable);
        if (id != null) {
            this.g.remove(id);
            this.i.remove(id);
        }
        this.k.remove(runnable);
        this.c.remove(runnable);
        this.e.remove(runnable);
        this.d.remove(runnable);
        this.a.remove(runnable);
        notifyAll();
    }

    public synchronized mr a(Runnable runnable, kw<Void, Void> onCanceledBeforeStart) {
        mr returnVal;
        int i = this.m;
        this.m = i + 1;
        final a sequenced = new a(i, runnable);
        this.k.put(sequenced, onCanceledBeforeStart);
        this.d.add(sequenced);
        returnVal = new mr() { // from class: iqzone.le.3
        };
        notifyAll();
        return returnVal;
    }

    /* JADX INFO: compiled from: RunnableStates.java */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a implements Comparable<a> {
        private final Runnable a;
        private final int b;

        public a(int sequence, Runnable runnable) {
            this.a = runnable;
            this.b = sequence;
        }

        public Runnable a() {
            return this.a;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a toCompare) {
            return this.b - toCompare.b;
        }
    }
}
