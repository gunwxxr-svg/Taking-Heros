package com.facebook.ads.internal.ipc;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.support.annotation.UiThread;
import android.support.annotation.VisibleForTesting;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
@UiThread
public class AdsMessengerService extends Service {
    private Messenger a;
    private boolean b;
    private final ServiceConnection c;

    /* JADX INFO: loaded from: classes.dex */
    @VisibleForTesting
    public static class a extends Handler {
        private final com.facebook.ads.internal.ipc.a a;

        private a(Context context) {
            this.a = new com.facebook.ads.internal.ipc.a(context);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String string = message.getData().getString("STR_AD_ID_KEY");
            switch (message.what) {
                case 1:
                    com.facebook.ads.internal.e.a.a().a(string, message.replyTo);
                    break;
                case 2:
                    com.facebook.ads.internal.e.a.a().d(string);
                    break;
                default:
                    if (!this.a.a(message)) {
                        super.handleMessage(message);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdsMessengerService() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/ipc/AdsMessengerService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/ipc/AdsMessengerService;-><init>()V");
    }

    private AdsMessengerService(StartTimeStats p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/ipc/AdsMessengerService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/ipc/AdsMessengerService;-><init>()V")) {
            this.c = new ServiceConnection() { // from class: com.facebook.ads.internal.ipc.AdsMessengerService.1
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    AdsMessengerService.this.b = true;
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    AdsMessengerService.this.b = false;
                    AdsMessengerService.this.unbindService(AdsMessengerService.this.c);
                }
            };
        }
    }

    public static boolean safedk_AdsMessengerService_bindService_8bd4004e28791cd988c33c8204631ae7(AdsMessengerService p0, Intent p1, ServiceConnection p2, int p3) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/facebook/ads/internal/ipc/AdsMessengerService;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
        if (p1 == null) {
            return false;
        }
        return p0.bindService(p1, p2, p3);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/ipc/AdsMessengerService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/ipc/AdsMessengerService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_AdsMessengerService_onBind_11cde6ac53ba24bca78717f768aef0d5 = safedk_AdsMessengerService_onBind_11cde6ac53ba24bca78717f768aef0d5(intent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/ipc/AdsMessengerService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_AdsMessengerService_onBind_11cde6ac53ba24bca78717f768aef0d5;
    }

    @Override // android.app.Service
    public void onCreate() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/ipc/AdsMessengerService;->onCreate()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onCreate();
            stopSelf();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/ipc/AdsMessengerService;->onCreate()V");
            safedk_AdsMessengerService_onCreate_002a93e6e36cb73a2359df8b69764f29();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/ipc/AdsMessengerService;->onCreate()V");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/ipc/AdsMessengerService;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/ipc/AdsMessengerService;->onDestroy()V");
        safedk_AdsMessengerService_onDestroy_bb914ecf1b14643c7353e72f29e64d21();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/ipc/AdsMessengerService;->onDestroy()V");
    }

    public IBinder safedk_AdsMessengerService_onBind_11cde6ac53ba24bca78717f768aef0d5(Intent p0) {
        return this.a.getBinder();
    }

    public void safedk_AdsMessengerService_onCreate_002a93e6e36cb73a2359df8b69764f29() {
        AdInternalSettings.d = true;
        com.facebook.ads.internal.n.a.a(this);
        com.facebook.ads.internal.n.a.b(this);
        this.a = new Messenger(new a(getApplicationContext()));
        if (com.facebook.ads.internal.r.a.Y(getApplicationContext())) {
            safedk_AdsMessengerService_bindService_8bd4004e28791cd988c33c8204631ae7(this, new Intent(getApplicationContext(), (Class<?>) AdsProcessPriorityService.class), this.c, 1);
        }
    }

    public void safedk_AdsMessengerService_onDestroy_bb914ecf1b14643c7353e72f29e64d21() {
        com.facebook.ads.internal.e.a.a().b();
        if (this.b) {
            unbindService(this.c);
        }
    }
}
