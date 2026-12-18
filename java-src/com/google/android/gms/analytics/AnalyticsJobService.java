package com.google.android.gms.analytics;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.support.annotation.RequiresPermission;
import com.google.android.gms.internal.measurement.zzcx;
import com.google.android.gms.internal.measurement.zzdb;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
public final class AnalyticsJobService extends JobService implements zzdb {
    private zzcx<AnalyticsJobService> zzqz;

    /* JADX WARN: Illegal instructions before constructor call */
    public AnalyticsJobService() {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsJobService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsJobService;-><init>()V");
    }

    private final zzcx<AnalyticsJobService> zzn() {
        if (this.zzqz == null) {
            this.zzqz = new zzcx<>(this);
        }
        return this.zzqz;
    }

    @Override // android.app.Service
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public final void onCreate() {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsJobService;->onCreate()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            super.onCreate();
            stopSelf();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/AnalyticsJobService;->onCreate()V");
            safedk_AnalyticsJobService_onCreate_aad1e19ea07defb8a913d0a887719bc3();
            startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsJobService;->onCreate()V");
        }
    }

    @Override // android.app.Service
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public final void onDestroy() {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsJobService;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/AnalyticsJobService;->onDestroy()V");
        safedk_AnalyticsJobService_onDestroy_1d3b94fb49d738a4de7328cab0d426a9();
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsJobService;->onDestroy()V");
    }

    @Override // android.app.Service
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public final int onStartCommand(Intent intent, int i, int i2) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsJobService;->onStartCommand(Landroid/content/Intent;II)I");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            super.onStartCommand(intent, i, i2);
            stopSelf();
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/AnalyticsJobService;->onStartCommand(Landroid/content/Intent;II)I");
        int iSafedk_AnalyticsJobService_onStartCommand_77a539af8dbc79969c66bf7881da2a7e = safedk_AnalyticsJobService_onStartCommand_77a539af8dbc79969c66bf7881da2a7e(intent, i, i2);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsJobService;->onStartCommand(Landroid/content/Intent;II)I");
        return iSafedk_AnalyticsJobService_onStartCommand_77a539af8dbc79969c66bf7881da2a7e;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsJobService;->onStartJob(Landroid/app/job/JobParameters;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/AnalyticsJobService;->onStartJob(Landroid/app/job/JobParameters;)Z");
        boolean zSafedk_AnalyticsJobService_onStartJob_dbb337df1d00589713db4fc471795347 = safedk_AnalyticsJobService_onStartJob_dbb337df1d00589713db4fc471795347(jobParameters);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsJobService;->onStartJob(Landroid/app/job/JobParameters;)Z");
        return zSafedk_AnalyticsJobService_onStartJob_dbb337df1d00589713db4fc471795347;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsJobService;->onStopJob(Landroid/app/job/JobParameters;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/AnalyticsJobService;->onStopJob(Landroid/app/job/JobParameters;)Z");
        boolean zSafedk_AnalyticsJobService_onStopJob_fc78ccd372e8ad4a5de0cb28e01f0085 = safedk_AnalyticsJobService_onStopJob_fc78ccd372e8ad4a5de0cb28e01f0085(jobParameters);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsJobService;->onStopJob(Landroid/app/job/JobParameters;)Z");
        return zSafedk_AnalyticsJobService_onStopJob_fc78ccd372e8ad4a5de0cb28e01f0085;
    }

    private AnalyticsJobService(StartTimeStats p1) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsJobService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.analytics|Lcom/google/android/gms/analytics/AnalyticsJobService;-><init>()V")) {
        }
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void safedk_AnalyticsJobService_onCreate_aad1e19ea07defb8a913d0a887719bc3() {
        super.onCreate();
        zzn().onCreate();
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void safedk_AnalyticsJobService_onDestroy_1d3b94fb49d738a4de7328cab0d426a9() {
        zzn().onDestroy();
        super.onDestroy();
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public int safedk_AnalyticsJobService_onStartCommand_77a539af8dbc79969c66bf7881da2a7e(Intent p0, int p1, int p2) {
        return zzn().onStartCommand(p0, p1, p2);
    }

    public boolean safedk_AnalyticsJobService_onStartJob_dbb337df1d00589713db4fc471795347(JobParameters p0) {
        return zzn().onStartJob(p0);
    }

    public boolean safedk_AnalyticsJobService_onStopJob_fc78ccd372e8ad4a5de0cb28e01f0085(JobParameters p0) {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzdb
    public final boolean callServiceStopSelfResult(int i) {
        return stopSelfResult(i);
    }

    @Override // com.google.android.gms.internal.measurement.zzdb
    @TargetApi(24)
    public final void zza(JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }
}
