package com.mintegral.msdk.shell;

import android.content.Intent;
import android.os.IBinder;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.mtgdownload.c;
import com.mintegral.msdk.pluginFramework.PluginService;
import com.mintegral.msdk.pluginFramework.a;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class MTGService extends PluginService {
    /* JADX WARN: Illegal instructions before constructor call */
    public MTGService() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/shell/MTGService;-><init>()V");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/shell/MTGService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_MTGService_onBind_570220577d96a28f6f6b3123ccbb54fd = safedk_MTGService_onBind_570220577d96a28f6f6b3123ccbb54fd(intent);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/shell/MTGService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_MTGService_onBind_570220577d96a28f6f6b3123ccbb54fd;
    }

    @Override // com.mintegral.msdk.pluginFramework.PluginService, android.app.Service
    public void onCreate() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGService;->onCreate()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onCreate();
            stopSelf();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/shell/MTGService;->onCreate()V");
            safedk_MTGService_onCreate_dca3d5f9e3e56878fc0e4fb64b4f1245();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/shell/MTGService;->onCreate()V");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGService;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/shell/MTGService;->onDestroy()V");
        safedk_MTGService_onDestroy_ae19b3ec6b6a540cd5235971226ec777();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/shell/MTGService;->onDestroy()V");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGService;->onStartCommand(Landroid/content/Intent;II)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onStartCommand(intent, i, i2);
            stopSelf();
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/shell/MTGService;->onStartCommand(Landroid/content/Intent;II)I");
        int iSafedk_MTGService_onStartCommand_dbe22e94bc12de196a4946ebfceb637e = safedk_MTGService_onStartCommand_dbe22e94bc12de196a4946ebfceb637e(intent, i, i2);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/shell/MTGService;->onStartCommand(Landroid/content/Intent;II)I");
        return iSafedk_MTGService_onStartCommand_dbe22e94bc12de196a4946ebfceb637e;
    }

    private MTGService(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/shell/MTGService;-><init>()V")) {
        }
    }

    public void safedk_MTGService_onCreate_dca3d5f9e3e56878fc0e4fb64b4f1245() {
        super.onCreate();
        this.a.a.b();
    }

    @Override // com.mintegral.msdk.pluginFramework.PluginService
    public final a a() {
        try {
            return new a(new a.C0124a(new c()));
        } catch (Exception e) {
            h.c("Download", "Find Provider Error", e);
            return null;
        }
    }

    public IBinder safedk_MTGService_onBind_570220577d96a28f6f6b3123ccbb54fd(Intent p0) {
        return this.a.a.a();
    }

    public int safedk_MTGService_onStartCommand_dbe22e94bc12de196a4946ebfceb637e(Intent p0, int p1, int p2) {
        return this.a.a.a(p0);
    }

    public void safedk_MTGService_onDestroy_ae19b3ec6b6a540cd5235971226ec777() {
        this.a.a.c();
    }
}
