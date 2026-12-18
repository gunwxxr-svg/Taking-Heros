package com.vungle.warren.tasks.runnable;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.tasks.Job;
import com.vungle.warren.tasks.JobCreator;
import com.vungle.warren.tasks.JobInfo;
import com.vungle.warren.tasks.JobRunner;

/* JADX INFO: loaded from: classes4.dex */
public class JobRunnable extends PriorityRunnable {
    private static final String TAG = null;
    private final JobCreator creator;
    private final JobRunner jobRunner;
    private final JobInfo jobinfo;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/tasks/runnable/JobRunnable;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/tasks/runnable/JobRunnable;-><clinit>()V");
            safedk_JobRunnable_clinit_1257d0db3b41aecbc889fa3d009dbaf4();
            startTimeStats.stopMeasure("Lcom/vungle/warren/tasks/runnable/JobRunnable;-><clinit>()V");
        }
    }

    static void safedk_JobRunnable_clinit_1257d0db3b41aecbc889fa3d009dbaf4() {
        TAG = JobRunnable.class.getSimpleName();
    }

    public JobRunnable(@NonNull JobInfo jobInfo, @NonNull JobCreator jobCreator, @NonNull JobRunner jobRunner) {
        this.jobinfo = jobInfo;
        this.creator = jobCreator;
        this.jobRunner = jobRunner;
    }

    @Override // com.vungle.warren.tasks.runnable.PriorityRunnable
    public Integer getPriority() {
        return Integer.valueOf(this.jobinfo.getPriority());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String jobTag = this.jobinfo.getJobTag();
            Bundle params = this.jobinfo.getExtras();
            Log.d(TAG, "Start job " + jobTag + "Thread " + Thread.currentThread().getName());
            Job job = this.creator.create(jobTag);
            int result = job.onRunJob(params, this.jobRunner);
            Log.d(TAG, "On job finished " + jobTag + " with result " + result);
            if (result == 2) {
                long nextReschedule = this.jobinfo.makeNextRescedule();
                if (nextReschedule > 0) {
                    this.jobinfo.setDelay(nextReschedule);
                    this.jobRunner.execute(this.jobinfo);
                    Log.d(TAG, "Rescheduling " + jobTag + " in " + nextReschedule);
                }
            }
        } catch (Throwable th) {
            Log.e(TAG, "Can't start job", th);
        }
    }
}
