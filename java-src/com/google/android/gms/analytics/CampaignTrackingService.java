package com.google.android.gms.analytics;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
@Deprecated
public class CampaignTrackingService extends Service {
    /* JADX WARN: Illegal instructions before constructor call */
    public CampaignTrackingService() {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/CampaignTrackingService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/CampaignTrackingService;-><init>()V");
    }

    private CampaignTrackingService(StartTimeStats p1) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/CampaignTrackingService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.analytics|Lcom/google/android/gms/analytics/CampaignTrackingService;-><init>()V")) {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        com.safedk.android.utils.Logger.d("GooglePlayAnalytics|SafeDK: Execution> Lcom/google/android/gms/analytics/CampaignTrackingService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/CampaignTrackingService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_CampaignTrackingService_onBind_fbf9b160d1b202f552a6715a538430b4 = safedk_CampaignTrackingService_onBind_fbf9b160d1b202f552a6715a538430b4(intent);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/CampaignTrackingService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_CampaignTrackingService_onBind_fbf9b160d1b202f552a6715a538430b4;
    }

    public IBinder safedk_CampaignTrackingService_onBind_fbf9b160d1b202f552a6715a538430b4(Intent p0) {
        return null;
    }
}
