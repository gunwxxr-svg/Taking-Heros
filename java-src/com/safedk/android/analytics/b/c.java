package com.safedk.android.analytics.b;

import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.d;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final String a = c.class.getSimpleName();
    protected boolean b;
    protected d c;
    protected Set<StatsEvent> d;
    protected AtomicLong e;
    protected StatsReporter f;
    private boolean g;
    private List<StatsCollector.EventType> h = new ArrayList();

    public c(boolean z, boolean z2, d dVar, Set<StatsEvent> set, AtomicLong atomicLong, StatsReporter statsReporter) {
        this.g = z;
        this.b = z2;
        this.c = dVar;
        this.d = set;
        this.e = atomicLong;
        this.f = statsReporter;
        this.h.add(StatsCollector.EventType.BrandSafety);
        this.h.add(StatsCollector.EventType.ANR);
    }

    public void a(Set<StatsEvent> set) {
        try {
            if (set.size() > 0) {
                if (this.g) {
                    try {
                        Logger.d(a, "sendEvents(): #" + set.size() + " events");
                    } catch (Throwable th) {
                        Logger.e(a, "exception while logging statsEvents");
                    }
                    Set<StatsEvent> setA = this.c.a(set, g.b(), this.b, this.h);
                    if (setA.size() > 0) {
                        this.d.addAll(setA);
                        d.a(this.d);
                        this.c.b();
                        JSONArray jSONArrayA = this.f.a(this.d);
                        if (jSONArrayA.length() > 0) {
                            this.e.set(g.b(System.currentTimeMillis()));
                            this.f.a(jSONArrayA);
                            return;
                        } else {
                            Logger.d(a, "sendEvents() empty array");
                            return;
                        }
                    }
                    Logger.d(a, "removed all events from last minute. stopped sending");
                    return;
                }
                Logger.d(a, "in sendEvent() before init");
                return;
            }
            Logger.d(a, "sendEvents(): received #0 events");
        } catch (Exception e) {
            Logger.e(a, "failed during sendEvents()", e);
            new com.safedk.android.analytics.a.c().b(e);
        }
    }
}
