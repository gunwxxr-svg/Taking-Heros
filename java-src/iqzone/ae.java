package iqzone;

import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AdShownRunner.java */
/* JADX INFO: loaded from: classes3.dex */
public class ae {
    private final Set<Runnable> a = new HashSet();
    private final Executor b;
    private boolean c;

    public ae(Executor runnerExecutor) {
        this.b = runnerExecutor;
    }

    public synchronized void a(Runnable runnable) {
        if (!this.c) {
            this.a.add(runnable);
        } else {
            IQzoneThreadBridge.executorExecute(this.b, runnable);
        }
    }

    public synchronized void a() {
        this.c = true;
        for (Runnable runnable : this.a) {
            IQzoneThreadBridge.executorExecute(this.b, runnable);
        }
        this.a.clear();
    }

    public boolean b() {
        return this.c;
    }
}
