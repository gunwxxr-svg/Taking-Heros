package iqzone;

import android.net.NetworkInfo;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PicassoExecutorService.java */
/* JADX INFO: loaded from: classes4.dex */
class kk extends ThreadPoolExecutor {
    kk() {
        super(3, 3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new kt.e());
    }

    void a(NetworkInfo info) {
        if (info == null || !IQzoneNetworkBridge.networkInfoIsConnectedOrConnecting(info)) {
            a(3);
        }
        switch (info.getType()) {
            case 0:
                switch (info.getSubtype()) {
                    case 1:
                    case 2:
                        a(1);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 12:
                        a(2);
                        break;
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    default:
                        a(3);
                        break;
                    case 13:
                    case 14:
                    case 15:
                        a(3);
                        break;
                }
                break;
            case 1:
            case 6:
            case 9:
                a(4);
                break;
            default:
                a(3);
                break;
        }
    }

    private void a(int threadCount) {
        setCorePoolSize(threadCount);
        setMaximumPoolSize(threadCount);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable task) {
        a ftask = new a((jq) task);
        IQzoneThreadBridge.executorExecute(this, ftask);
        return ftask;
    }

    /* JADX INFO: compiled from: PicassoExecutorService.java */
    /* JADX INFO: loaded from: classes2.dex */
    static final class a extends FutureTask<jq> implements Comparable<a> {
        private final jq a;

        public a(jq hunter) {
            super(hunter, null);
            this.a = hunter;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a other) {
            ki.e p1 = this.a.n();
            ki.e p2 = other.a.n();
            return p1 == p2 ? this.a.a - other.a.a : p2.ordinal() - p1.ordinal();
        }
    }
}
