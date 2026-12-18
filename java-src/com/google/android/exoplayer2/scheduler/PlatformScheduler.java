package com.google.android.exoplayer2.scheduler;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import android.support.annotation.RequiresPermission;
import com.google.android.exoplayer2.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(21)
public final class PlatformScheduler implements Scheduler {
    private static final String KEY_REQUIREMENTS = "requirements";
    private static final String KEY_SERVICE_ACTION = "service_action";
    private static final String KEY_SERVICE_PACKAGE = "service_package";
    private static final String TAG = "PlatformScheduler";
    private final int jobId;
    private final JobScheduler jobScheduler;
    private final ComponentName jobServiceComponentName;

    @RequiresPermission("android.permission.RECEIVE_BOOT_COMPLETED")
    public PlatformScheduler(Context context, int jobId) {
        this.jobId = jobId;
        this.jobServiceComponentName = new ComponentName(context, (Class<?>) PlatformSchedulerService.class);
        this.jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.google.android.exoplayer2.scheduler.Scheduler
    public boolean schedule(Requirements requirements, String servicePackage, String serviceAction) {
        JobInfo jobInfo = buildJobInfo(this.jobId, this.jobServiceComponentName, requirements, serviceAction, servicePackage);
        int result = this.jobScheduler.schedule(jobInfo);
        logd("Scheduling job: " + this.jobId + " result: " + result);
        return result == 1;
    }

    @Override // com.google.android.exoplayer2.scheduler.Scheduler
    public boolean cancel() {
        logd("Canceling job: " + this.jobId);
        this.jobScheduler.cancel(this.jobId);
        return true;
    }

    private static JobInfo buildJobInfo(int jobId, ComponentName jobServiceComponentName, Requirements requirements, String serviceAction, String servicePackage) {
        int networkType;
        JobInfo.Builder builder = new JobInfo.Builder(jobId, jobServiceComponentName);
        switch (requirements.getRequiredNetworkType()) {
            case 0:
                networkType = 0;
                break;
            case 1:
                networkType = 1;
                break;
            case 2:
                networkType = 2;
                break;
            case 3:
                if (Util.SDK_INT >= 24) {
                    networkType = 3;
                } else {
                    throw new UnsupportedOperationException();
                }
                break;
            case 4:
                if (Util.SDK_INT >= 26) {
                    networkType = 4;
                } else {
                    throw new UnsupportedOperationException();
                }
                break;
            default:
                throw new UnsupportedOperationException();
        }
        builder.setRequiredNetworkType(networkType);
        builder.setRequiresDeviceIdle(requirements.isIdleRequired());
        builder.setRequiresCharging(requirements.isChargingRequired());
        builder.setPersisted(true);
        PersistableBundle extras = new PersistableBundle();
        extras.putString(KEY_SERVICE_ACTION, serviceAction);
        extras.putString(KEY_SERVICE_PACKAGE, servicePackage);
        extras.putInt(KEY_REQUIREMENTS, requirements.getRequirementsData());
        builder.setExtras(extras);
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logd(String message) {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class PlatformSchedulerService extends JobService {
        /* JADX WARN: Illegal instructions before constructor call */
        public PlatformSchedulerService() {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/scheduler/PlatformScheduler$PlatformSchedulerService;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/scheduler/PlatformScheduler$PlatformSchedulerService;-><init>()V");
        }

        public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters params) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/scheduler/PlatformScheduler$PlatformSchedulerService;->onStartJob(Landroid/app/job/JobParameters;)Z");
            if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/scheduler/PlatformScheduler$PlatformSchedulerService;->onStartJob(Landroid/app/job/JobParameters;)Z");
            boolean zSafedk_PlatformScheduler$PlatformSchedulerService_onStartJob_39fb111af6eb2c2b06a342e674c323c4 = safedk_PlatformScheduler$PlatformSchedulerService_onStartJob_39fb111af6eb2c2b06a342e674c323c4(params);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/scheduler/PlatformScheduler$PlatformSchedulerService;->onStartJob(Landroid/app/job/JobParameters;)Z");
            return zSafedk_PlatformScheduler$PlatformSchedulerService_onStartJob_39fb111af6eb2c2b06a342e674c323c4;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters params) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/scheduler/PlatformScheduler$PlatformSchedulerService;->onStopJob(Landroid/app/job/JobParameters;)Z");
            if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/scheduler/PlatformScheduler$PlatformSchedulerService;->onStopJob(Landroid/app/job/JobParameters;)Z");
            boolean zSafedk_PlatformScheduler$PlatformSchedulerService_onStopJob_1cd25c0ab45a907f0fe35df0cc040ec8 = safedk_PlatformScheduler$PlatformSchedulerService_onStopJob_1cd25c0ab45a907f0fe35df0cc040ec8(params);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/scheduler/PlatformScheduler$PlatformSchedulerService;->onStopJob(Landroid/app/job/JobParameters;)Z");
            return zSafedk_PlatformScheduler$PlatformSchedulerService_onStopJob_1cd25c0ab45a907f0fe35df0cc040ec8;
        }

        private PlatformSchedulerService(StartTimeStats p1) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/scheduler/PlatformScheduler$PlatformSchedulerService;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/scheduler/PlatformScheduler$PlatformSchedulerService;-><init>()V")) {
            }
        }

        public boolean safedk_PlatformScheduler$PlatformSchedulerService_onStartJob_39fb111af6eb2c2b06a342e674c323c4(JobParameters p0) {
            PlatformScheduler.logd("PlatformSchedulerService started");
            PersistableBundle extras = p0.getExtras();
            Requirements requirements = new Requirements(extras.getInt(PlatformScheduler.KEY_REQUIREMENTS));
            if (requirements.checkRequirements(this)) {
                PlatformScheduler.logd("Requirements are met");
                String serviceAction = extras.getString(PlatformScheduler.KEY_SERVICE_ACTION);
                String servicePackage = extras.getString(PlatformScheduler.KEY_SERVICE_PACKAGE);
                Intent intent = safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(new Intent(serviceAction), servicePackage);
                PlatformScheduler.logd("Starting service action: " + serviceAction + " package: " + servicePackage);
                Util.startForegroundService(this, intent);
                return false;
            }
            PlatformScheduler.logd("Requirements are not met");
            jobFinished(p0, true);
            return false;
        }

        public boolean safedk_PlatformScheduler$PlatformSchedulerService_onStopJob_1cd25c0ab45a907f0fe35df0cc040ec8(JobParameters p0) {
            return false;
        }
    }
}
