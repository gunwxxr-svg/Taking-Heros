package com.vungle.warren;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.VungleThreadBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.tasks.JobCreator;
import com.vungle.warren.tasks.JobInfo;
import com.vungle.warren.tasks.JobRunner;
import com.vungle.warren.tasks.runnable.JobRunnable;
import com.vungle.warren.tasks.runnable.PriorityRunnable;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
class VungleJobRunner implements JobRunner {
    private static int NUMBER_OF_CORES;
    private static final String TAG = null;
    private static Handler handler;
    private JobCreator creator;
    private Executor executor;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/VungleJobRunner;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/VungleJobRunner;-><clinit>()V");
            safedk_VungleJobRunner_clinit_06fbe92971d1ee84f47cdd8241419ac3();
            startTimeStats.stopMeasure("Lcom/vungle/warren/VungleJobRunner;-><clinit>()V");
        }
    }

    static void safedk_VungleJobRunner_clinit_06fbe92971d1ee84f47cdd8241419ac3() {
        handler = new Handler(Looper.getMainLooper());
        TAG = VungleJobRunner.class.getSimpleName();
        NUMBER_OF_CORES = Runtime.getRuntime().availableProcessors();
    }

    VungleJobRunner(@NonNull JobCreator jobCreator) {
        this(jobCreator, new ThreadPoolExecutor(NUMBER_OF_CORES, NUMBER_OF_CORES, 1L, TimeUnit.SECONDS, new PriorityBlockingQueue()));
    }

    VungleJobRunner(@NonNull JobCreator jobCreator, @NonNull Executor executor) {
        this.creator = jobCreator;
        this.executor = executor;
    }

    @Override // com.vungle.warren.tasks.JobRunner
    public void execute(@NonNull JobInfo jobInfo) {
        JobInfo jobInfoCopy = jobInfo.copy();
        String jobTag = jobInfoCopy.getJobTag();
        long delay = jobInfoCopy.getDelay();
        jobInfoCopy.setDelay(0L);
        final PriorityRunnable jobRunnable = new JobRunnable(jobInfoCopy, this.creator, this);
        if (delay <= 0) {
            VungleThreadBridge.executorExecute(this.executor, jobRunnable);
            return;
        }
        if (jobInfoCopy.getUpdateCurrent()) {
            Log.d(TAG, "replacing pending job with new " + jobTag);
            handler.removeCallbacksAndMessages(jobTag);
        }
        long delayMillis = SystemClock.uptimeMillis() + delay;
        handler.postAtTime(new Runnable() { // from class: com.vungle.warren.VungleJobRunner.1
            @Override // java.lang.Runnable
            public void run() {
                VungleThreadBridge.executorExecute(VungleJobRunner.this.executor, jobRunnable);
            }
        }, jobTag, delayMillis);
    }
}
