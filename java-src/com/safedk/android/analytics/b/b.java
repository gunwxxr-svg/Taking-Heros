package com.safedk.android.analytics.b;

import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.d;
import com.safedk.android.analytics.events.ActiveUserEvent;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.g;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class b extends c implements Runnable {
    private static final String a = b.class.getSimpleName();
    private final AtomicLong g;
    private final AtomicLong h;
    private final boolean i;
    private Set<StatsEvent> j;
    private int k;

    public b(boolean z, Set<StatsEvent> set, d dVar, AtomicLong atomicLong, AtomicLong atomicLong2, AtomicLong atomicLong3, boolean z2, Set<StatsEvent> set2, StatsReporter statsReporter, boolean z3, int i) {
        super(z3, z, dVar, set2, atomicLong, statsReporter);
        this.j = new HashSet();
        this.j.addAll(set);
        this.g = atomicLong2;
        this.h = atomicLong3;
        this.i = z2;
        this.k = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zA = StatsCollector.a(this.e.get(), jCurrentTimeMillis, this.k);
            try {
                Logger.d(a, "received #" + this.j.size());
            } catch (Throwable th) {
                Logger.e(a, "exception while logging");
            }
            if (this.b) {
                b(jCurrentTimeMillis, this.j);
                this.c.a(this.j, this.b, true);
                if (zA) {
                    a(this.c.a(this.b));
                }
            } else {
                a(jCurrentTimeMillis, this.j);
                this.c.a(this.j, this.b, true);
                if (zA) {
                    a(this.c.a());
                }
            }
        } catch (Throwable th2) {
            Logger.e(a, "failed during addStatsEvents()", th2);
            new com.safedk.android.analytics.a.c().b(th2);
        }
        Logger.d(a, "end run()");
    }

    protected void a(long j, Set<StatsEvent> set) {
        if (!this.b) {
            StatsCollector.b().b(set);
            this.h.set(j);
        }
    }

    protected void b(long j, Set<StatsEvent> set) {
        ActiveUserEvent activeUserEventA = a(j);
        if (activeUserEventA != null) {
            set.add(activeUserEventA);
        }
    }

    protected ActiveUserEvent a(long j) {
        if (!StatsCollector.a(this.g.get(), j, this.i)) {
            return null;
        }
        this.g.set(g.a(j) + 60);
        return new ActiveUserEvent(g.b(j));
    }
}
