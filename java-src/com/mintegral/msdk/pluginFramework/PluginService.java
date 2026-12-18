package com.mintegral.msdk.pluginFramework;

import android.app.Service;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PluginService extends Service {
    protected a a;

    /* JADX WARN: Illegal instructions before constructor call */
    public PluginService() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/pluginFramework/PluginService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/pluginFramework/PluginService;-><init>()V");
    }

    public abstract a a();

    @Override // android.app.Service
    public void onCreate() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/pluginFramework/PluginService;->onCreate()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onCreate();
            stopSelf();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/pluginFramework/PluginService;->onCreate()V");
            safedk_PluginService_onCreate_925dbfa08336c6f91cca7797cfc71271();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/pluginFramework/PluginService;->onCreate()V");
        }
    }

    private PluginService(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/pluginFramework/PluginService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/pluginFramework/PluginService;-><init>()V")) {
            this.a = null;
        }
    }

    public void safedk_PluginService_onCreate_925dbfa08336c6f91cca7797cfc71271() {
        try {
            this.a = a();
            try {
                this.a.a.a.a(this);
            } catch (Exception e) {
                h.c("PluginServiceContext", "invoke onDestroy error", e);
            }
            super.onCreate();
        } catch (Exception e2) {
            h.c("Download", "", e2);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        if (this.a != null) {
            return null;
        }
        return super.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.a != null) {
            return null;
        }
        return super.getResources();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        return super.getTheme();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ClassLoader getClassLoader() {
        return null;
    }
}
