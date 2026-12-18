package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: NeverCrashingExecutor.java */
/* JADX INFO: loaded from: classes4.dex */
public class lb implements Executor {
    public static final Logger a = null;
    private final Executor b;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/lb;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/lb;-><clinit>()V");
            safedk_lb_clinit_f5ea4df2a72f6fec3e0b3205bd7e5ff9();
            startTimeStats.stopMeasure("Liqzone/lb;-><clinit>()V");
        }
    }

    static void safedk_lb_clinit_f5ea4df2a72f6fec3e0b3205bd7e5ff9() {
        a = LoggerFactory.getLogger(lb.class);
    }

    public lb(Executor internal) {
        this.b = internal;
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable command) {
        IQzoneThreadBridge.executorExecute(this.b, new Runnable() { // from class: iqzone.lb.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    command.run();
                } catch (Throwable t) {
                    lb.a.error("ERROR IN EXECUTOR ", t);
                }
            }
        });
    }
}
