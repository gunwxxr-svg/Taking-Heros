package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: BatchedJobRunner.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class kv<Job> {
    private static final Logger a = null;
    private final Queue<Job> b;
    private final int c;
    private volatile boolean d;
    private final la e;
    private final int f;
    private final boolean g;
    private final int h;
    private String i;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/kv;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/kv;-><clinit>()V");
            safedk_kv_clinit_c09639c67a355d0e8b8a373a50522f7d();
            startTimeStats.stopMeasure("Liqzone/kv;-><clinit>()V");
        }
    }

    protected abstract void a() throws lo;

    protected abstract void a(List<Job> list) throws lo;

    protected abstract void b();

    protected abstract void b(List<Job> list);

    static void safedk_kv_clinit_c09639c67a355d0e8b8a373a50522f7d() {
        a = LoggerFactory.getLogger(kv.class);
    }

    public kv(Queue<Job> cache, int concurrentJobs, int maxSize, int batchSize, Executor bulkThreads, boolean waitForBatch) {
        this(cache, concurrentJobs, maxSize, batchSize, bulkThreads, waitForBatch, "default");
    }

    public kv(Queue<Job> cache, int concurrentJobs, int maxSize, int batchSize, Executor bulkThreads, boolean waitForBatch, String logTag) {
        this.d = true;
        this.i = logTag;
        this.e = new la(bulkThreads, concurrentJobs, maxSize);
        this.h = concurrentJobs;
        this.c = maxSize;
        this.f = batchSize;
        this.b = cache;
        this.g = waitForBatch;
        a(false);
    }

    public void a(Job job) {
        synchronized (this.b) {
            if (this.c >= 0 && this.b.size() < this.c) {
                this.b.add(job);
            }
            c(false);
        }
    }

    public void a(boolean force) {
        for (int i = 0; i < this.h; i++) {
            c(force);
        }
    }

    private void c(final boolean force) {
        synchronized (this.b) {
            if (!this.g || force || this.b.size() >= this.f) {
                if (this.b.size() > 0 && this.d) {
                    this.e.execute(new Runnable() { // from class: iqzone.kv.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ArrayList arrayList = new ArrayList();
                            synchronized (kv.this.b) {
                                for (int batchItemCount = 0; batchItemCount < kv.this.f; batchItemCount++) {
                                    Object objPoll = kv.this.b.poll();
                                    if (objPoll == null) {
                                        if (arrayList.size() != 0) {
                                            break;
                                        }
                                        kv.this.b();
                                        return;
                                    }
                                    arrayList.add(objPoll);
                                }
                                try {
                                    kv.this.a();
                                    while (true) {
                                        try {
                                            kv.this.a((List) arrayList);
                                            arrayList.clear();
                                            if (kv.this.d) {
                                                synchronized (kv.this.b) {
                                                    if (!kv.this.g || force || kv.this.b.size() >= kv.this.f) {
                                                        for (int batchItemCount2 = 0; batchItemCount2 < kv.this.f; batchItemCount2++) {
                                                            Object objPoll2 = kv.this.b.poll();
                                                            if (objPoll2 == null) {
                                                                if (arrayList.size() != 0) {
                                                                    break;
                                                                }
                                                                kv.this.b();
                                                                return;
                                                            }
                                                            arrayList.add(objPoll2);
                                                        }
                                                    } else {
                                                        return;
                                                    }
                                                }
                                            } else {
                                                return;
                                            }
                                        } catch (lo e) {
                                            kv.a.error(kv.this.i + " <SequentialJobRunner><2>, Error:", (Throwable) e);
                                            synchronized (kv.this.b) {
                                                kv.this.b.addAll(arrayList);
                                                kv.this.b(arrayList);
                                                return;
                                            }
                                        }
                                    }
                                } catch (lo e2) {
                                    kv.a.error(kv.this.i + " <SequentialJobRunner><1>, COULD NOT PREPARE:", (Throwable) e2);
                                    synchronized (kv.this.b) {
                                        kv.this.b.addAll(arrayList);
                                        kv.this.b(arrayList);
                                    }
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    public boolean c() {
        boolean z;
        synchronized (this.b) {
            z = this.b.size() > 0;
        }
        return z;
    }

    public boolean d() {
        boolean zA;
        synchronized (this.b) {
            zA = this.e.a();
        }
        return zA;
    }

    public void b(boolean enabled) {
        this.d = enabled;
    }
}
