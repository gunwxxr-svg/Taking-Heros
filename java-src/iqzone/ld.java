package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.LinkedList;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: OneThroughLimitingExecutor.java */
/* JADX INFO: loaded from: classes4.dex */
public class ld implements Executor {
    private static final Logger a = null;
    private final Executor b;
    private final LinkedList<Runnable> c;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ld;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ld;-><clinit>()V");
            safedk_ld_clinit_540e27f12b59343afdfa43faa92bcdf2();
            startTimeStats.stopMeasure("Liqzone/ld;-><clinit>()V");
        }
    }

    static void safedk_ld_clinit_540e27f12b59343afdfa43faa92bcdf2() {
        a = LoggerFactory.getLogger(ld.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.c.size() > 0) {
            IQzoneThreadBridge.executorExecute(this.b, new Runnable() { // from class: iqzone.ld.1
                @Override // java.lang.Runnable
                public void run() {
                    Runnable toRun;
                    synchronized (ld.this.c) {
                        if (ld.this.c.size() != 0) {
                            toRun = (Runnable) ld.this.c.getFirst();
                        } else {
                            toRun = null;
                        }
                    }
                    if (toRun != null) {
                        try {
                            toRun.run();
                        } finally {
                            ld.this.c.removeFirst();
                            ld.this.a();
                        }
                    }
                }
            });
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        synchronized (this.c) {
            if (this.c.size() == 0 || this.c.size() == 1) {
                this.c.add(command);
                a();
            } else if (this.c.size() == 2) {
                this.c.removeLast();
                this.c.add(command);
                a();
            }
        }
    }
}
