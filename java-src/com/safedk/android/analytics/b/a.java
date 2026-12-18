package com.safedk.android.analytics.b;

import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.d;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class a extends c implements Runnable {
    private static final String g = a.class.getSimpleName();
    protected final Set<StatsEvent> a;
    private long h;

    public a(boolean z, Set<StatsEvent> set, d dVar, Set<StatsEvent> set2, AtomicLong atomicLong, StatsReporter statsReporter, int i) {
        super(z, false, dVar, set2, atomicLong, statsReporter);
        this.a = new HashSet();
        this.a.addAll(set);
        this.h = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        Logger.d(g, "run()");
        this.c.a(this.a, false, false);
        if (StatsCollector.a(this.e.get(), System.currentTimeMillis(), this.h)) {
            a(this.c.a());
        }
    }
}
