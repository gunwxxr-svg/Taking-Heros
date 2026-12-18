package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.RequiresPermission;
import com.google.android.gms.internal.measurement.zzcw;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes2.dex */
public final class AnalyticsReceiver extends BroadcastReceiver {
    private zzcw zzra;

    /* JADX WARN: Illegal instructions before constructor call */
    public AnalyticsReceiver() {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsReceiver;-><init>()V");
    }

    private AnalyticsReceiver(StartTimeStats p1) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.analytics|Lcom/google/android/gms/analytics/AnalyticsReceiver;-><init>()V")) {
        }
    }

    @Override // android.content.BroadcastReceiver
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public final void onReceive(Context context, Intent intent) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/AnalyticsReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/AnalyticsReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_AnalyticsReceiver_onReceive_bf480505eea92f57ff4e86dbfec7c0aa(context, intent);
            startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/AnalyticsReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void safedk_AnalyticsReceiver_onReceive_bf480505eea92f57ff4e86dbfec7c0aa(Context p0, Intent p1) {
        if (this.zzra == null) {
            this.zzra = new zzcw();
        }
        zzcw.onReceive(p0, p1);
    }
}
