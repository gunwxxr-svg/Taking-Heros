package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: MultiRunAndQueueExecutor.java */
/* JADX INFO: loaded from: classes4.dex */
public class la implements Executor {
    private static final Logger a = null;
    private final Executor b;
    private final Set<Runnable> c = new HashSet();
    private final LinkedList<Runnable> d = new LinkedList<>();
    private final int e;
    private final int f;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/la;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/la;-><clinit>()V");
            safedk_la_clinit_abdb933525661f409de7950a130e6b6f();
            startTimeStats.stopMeasure("Liqzone/la;-><clinit>()V");
        }
    }

    static void safedk_la_clinit_abdb933525661f409de7950a130e6b6f() {
        a = LoggerFactory.getLogger(ld.class);
    }

    public la(Executor executor, int runners, int queuers) {
        this.b = executor;
        this.e = runners;
        this.f = queuers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        IQzoneThreadBridge.executorExecute(this.b, new Runnable() { // from class: iqzone.la.1
            @Override // java.lang.Runnable
            public void run() {
                Runnable toRun;
                synchronized (la.this.c) {
                    if (la.this.c.size() >= la.this.e || la.this.d.size() <= 0) {
                        toRun = null;
                    } else {
                        toRun = (Runnable) la.this.d.pop();
                        la.this.c.add(toRun);
                    }
                }
                if (toRun != null) {
                    try {
                        toRun.run();
                        synchronized (la.this.c) {
                            la.this.c.remove(toRun);
                        }
                    } finally {
                        synchronized (la.this.c) {
                            la.this.c.remove(toRun);
                            la.this.b();
                        }
                    }
                }
            }
        });
    }

    public boolean a() {
        boolean z;
        synchronized (this.c) {
            z = this.c.size() > 0 || this.d.size() > 0;
        }
        return z;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        synchronized (this.c) {
            if (this.d.size() < this.f) {
                this.d.add(command);
                b();
            }
        }
    }
}
