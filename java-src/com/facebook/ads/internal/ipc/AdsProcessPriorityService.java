package com.facebook.ads.internal.ipc;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class AdsProcessPriorityService extends Service {
    private Messenger a;

    /* JADX WARN: Illegal instructions before constructor call */
    public AdsProcessPriorityService() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/ipc/AdsProcessPriorityService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/ipc/AdsProcessPriorityService;-><init>()V");
    }

    private AdsProcessPriorityService(StartTimeStats p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/ipc/AdsProcessPriorityService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/ipc/AdsProcessPriorityService;-><init>()V")) {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/ipc/AdsProcessPriorityService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/ipc/AdsProcessPriorityService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_AdsProcessPriorityService_onBind_d58e21b36055cf9aaeee45d04e364a41 = safedk_AdsProcessPriorityService_onBind_d58e21b36055cf9aaeee45d04e364a41(intent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/ipc/AdsProcessPriorityService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_AdsProcessPriorityService_onBind_d58e21b36055cf9aaeee45d04e364a41;
    }

    @Override // android.app.Service
    public void onCreate() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/ipc/AdsProcessPriorityService;->onCreate()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onCreate();
            stopSelf();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/ipc/AdsProcessPriorityService;->onCreate()V");
            safedk_AdsProcessPriorityService_onCreate_975f8e423601fd38f8de57f25d48f2ea();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/ipc/AdsProcessPriorityService;->onCreate()V");
        }
    }

    public IBinder safedk_AdsProcessPriorityService_onBind_d58e21b36055cf9aaeee45d04e364a41(Intent p0) {
        return this.a.getBinder();
    }

    public void safedk_AdsProcessPriorityService_onCreate_975f8e423601fd38f8de57f25d48f2ea() {
        super.onCreate();
        this.a = new Messenger(new Handler());
    }
}
