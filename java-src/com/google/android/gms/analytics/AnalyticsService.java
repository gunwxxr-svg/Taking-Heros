package com.google.android.gms.analytics;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.support.annotation.RequiresPermission;
import com.google.android.gms.internal.measurement.zzcx;
import com.google.android.gms.internal.measurement.zzdb;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes3.dex */
public final class AnalyticsService extends Service implements zzdb {
    private zzcx<AnalyticsService> zzqz;

    /* JADX WARN: Illegal instructions before constructor call */
    public AnalyticsService() {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsService;-><init>()V");
    }

    private final zzcx<AnalyticsService> zzn() {
        if (this.zzqz == null) {
            this.zzqz = new zzcx<>(this);
        }
        return this.zzqz;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/AnalyticsService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_AnalyticsService_onBind_0562dc21bddf98b402d61bdf2a7acb8d = safedk_AnalyticsService_onBind_0562dc21bddf98b402d61bdf2a7acb8d(intent);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_AnalyticsService_onBind_0562dc21bddf98b402d61bdf2a7acb8d;
    }

    @Override // android.app.Service
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public final void onCreate() {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsService;->onCreate()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            super.onCreate();
            stopSelf();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/AnalyticsService;->onCreate()V");
            safedk_AnalyticsService_onCreate_56fae0922ebe1254cfa785dc2665c16e();
            startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsService;->onCreate()V");
        }
    }

    @Override // android.app.Service
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public final void onDestroy() {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsService;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/AnalyticsService;->onDestroy()V");
        safedk_AnalyticsService_onDestroy_26bc43d8cd6872530f312b4e24dc048a();
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsService;->onDestroy()V");
    }

    @Override // android.app.Service
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public final int onStartCommand(Intent intent, int i, int i2) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsService;->onStartCommand(Landroid/content/Intent;II)I");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            super.onStartCommand(intent, i, i2);
            stopSelf();
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/AnalyticsService;->onStartCommand(Landroid/content/Intent;II)I");
        int iSafedk_AnalyticsService_onStartCommand_bf3ccd0e2f6207d2b453456fab30f4fe = safedk_AnalyticsService_onStartCommand_bf3ccd0e2f6207d2b453456fab30f4fe(intent, i, i2);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsService;->onStartCommand(Landroid/content/Intent;II)I");
        return iSafedk_AnalyticsService_onStartCommand_bf3ccd0e2f6207d2b453456fab30f4fe;
    }

    private AnalyticsService(StartTimeStats p1) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.analytics|Lcom/google/android/gms/analytics/AnalyticsService;-><init>()V")) {
        }
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void safedk_AnalyticsService_onCreate_56fae0922ebe1254cfa785dc2665c16e() {
        super.onCreate();
        zzn().onCreate();
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void safedk_AnalyticsService_onDestroy_26bc43d8cd6872530f312b4e24dc048a() {
        zzn().onDestroy();
        super.onDestroy();
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public int safedk_AnalyticsService_onStartCommand_bf3ccd0e2f6207d2b453456fab30f4fe(Intent p0, int p1, int p2) {
        return zzn().onStartCommand(p0, p1, p2);
    }

    public IBinder safedk_AnalyticsService_onBind_0562dc21bddf98b402d61bdf2a7acb8d(Intent p0) {
        zzn();
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzdb
    public final boolean callServiceStopSelfResult(int i) {
        return stopSelfResult(i);
    }

    @Override // com.google.android.gms.internal.measurement.zzdb
    public final void zza(JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }
}
