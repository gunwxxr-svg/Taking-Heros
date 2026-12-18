package com.hyprmx.android.sdk.utility;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class BaseThreadPoolExecutor extends ThreadPoolExecutor {
    private String a;

    public static BaseThreadPoolExecutor newFixedThreadPool(String poolName, int numberOfThreads) {
        return new BaseThreadPoolExecutor(poolName, numberOfThreads, numberOfThreads, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    }

    protected BaseThreadPoolExecutor(final String poolName, int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit timeUnit, BlockingQueue<Runnable> workQueue) {
        super(corePoolSize, maximumPoolSize, keepAliveTime, timeUnit, workQueue, new ThreadFactory() { // from class: com.hyprmx.android.sdk.utility.BaseThreadPoolExecutor.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                threadNewThread.setName(poolName);
                return threadNewThread;
            }
        });
        this.a = poolName;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable throwable) {
        super.afterExecute(runnable, throwable);
        if (throwable == null && (runnable instanceof Future)) {
            try {
                ((Future) runnable).get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (CancellationException e2) {
                HyprMXLog.i("HyprMX Thread - " + this.a, e2);
            } catch (ExecutionException e3) {
                throwable = e3.getCause();
            }
        }
        if (throwable != null) {
            HyprMXLog.e("HyprMX Thread - " + this.a, throwable);
            DependencyHolder.getInstance().getApiHelper().sendClientError(HyprMXErrorType.HYPRErrorTypeThreadError, "Exception in " + this.a + ", throwable: " + throwable, 4);
        }
    }
}
