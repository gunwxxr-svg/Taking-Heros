package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinLogger;
import com.ironsource.sdk.constants.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class fh {
    private final AppLovinSdkImpl b;
    private final AppLovinLogger c;
    private boolean i;
    private final String a = "TaskManager";
    private final List<fl> g = new ArrayList(5);
    private final Object h = new Object();
    private final ScheduledThreadPoolExecutor d = a(Constants.ParametersKeys.MAIN);
    private final ScheduledThreadPoolExecutor e = a("back");
    private final ScheduledThreadPoolExecutor f = a("postbacks");

    fh(AppLovinSdkImpl appLovinSdkImpl) {
        this.b = appLovinSdkImpl;
        this.c = appLovinSdkImpl.getLogger();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(fi fiVar) {
        if (fiVar == fi.a) {
            return this.d.getTaskCount() - this.d.getCompletedTaskCount();
        }
        if (fiVar == fi.b) {
            return this.e.getTaskCount() - this.e.getCompletedTaskCount();
        }
        if (fiVar == fi.c) {
            return this.f.getTaskCount() - this.f.getCompletedTaskCount();
        }
        return 0L;
    }

    private ScheduledThreadPoolExecutor a(String str) {
        return new ScheduledThreadPoolExecutor(1, new fj(this, str));
    }

    private static void a(Runnable runnable, long j, ScheduledExecutorService scheduledExecutorService) {
        if (j > 0) {
            scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } else {
            scheduledExecutorService.submit(runnable);
        }
    }

    private boolean a(fl flVar) {
        boolean z = false;
        if (!flVar.c.g) {
            synchronized (this.h) {
                if (!this.i) {
                    this.g.add(flVar);
                    z = true;
                }
            }
        }
        return z;
    }

    void a() {
        synchronized (this.h) {
            this.i = false;
        }
    }

    void a(eb ebVar) {
        if (ebVar == null) {
            this.c.e("TaskManager", "Attempted to execute null task immediately");
            return;
        }
        try {
            this.c.i("TaskManager", "Executing " + ebVar.a() + " immediately...");
            ebVar.run();
            this.c.i("TaskManager", ebVar.a() + " finished executing...");
        } catch (Throwable th) {
            this.c.e("TaskManager", "Task failed execution", th);
        }
    }

    public void a(eb ebVar, fi fiVar) {
        a(ebVar, fiVar, 0L);
    }

    void a(eb ebVar, fi fiVar, long j) {
        if (ebVar == null) {
            throw new IllegalArgumentException("No task specified");
        }
        if (j < 0) {
            throw new IllegalArgumentException("Invalid delay specified: " + j);
        }
        if (fiVar != fi.a && fiVar != fi.b && fiVar != fi.c) {
            throw new IllegalArgumentException("Invalid queue specified");
        }
        fl flVar = new fl(this, ebVar, fiVar);
        if (a(flVar)) {
            this.c.i(ebVar.a(), "Task " + ebVar.a() + " execution delayed until after init");
            return;
        }
        this.c.d("TaskManager", "Scheduling " + ebVar.c + " on " + fiVar + " queue in " + j + "ms with new queue size " + (a(fiVar) + 1));
        if (fiVar == fi.a) {
            a(flVar, j, this.d);
        } else if (fiVar == fi.b) {
            a(flVar, j, this.e);
        } else if (fiVar == fi.c) {
            a(flVar, j, this.f);
        }
    }

    void b() {
        synchronized (this.h) {
            this.i = true;
            for (fl flVar : this.g) {
                a(flVar.c, flVar.d);
            }
            this.g.clear();
        }
    }
}
