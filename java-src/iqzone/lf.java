package iqzone;

import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SerialExecutor.java */
/* JADX INFO: loaded from: classes4.dex */
public class lf implements Executor {
    private final Executor b;
    private Runnable c;
    private final Queue<Runnable> a = new LinkedList();
    private final boolean d = false;

    public lf(Executor executor) {
        this.b = executor;
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(final Runnable r) {
        if (!this.d || this.c == null) {
            this.a.offer(new Runnable() { // from class: iqzone.lf.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        r.run();
                    } finally {
                        lf.this.a();
                    }
                }
            });
        }
        if (this.c == null) {
            a();
        }
    }

    protected synchronized void a() {
        Runnable runnablePoll = this.a.poll();
        this.c = runnablePoll;
        if (runnablePoll != null) {
            IQzoneThreadBridge.executorExecute(this.b, this.c);
        }
    }
}
