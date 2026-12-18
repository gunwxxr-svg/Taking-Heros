package com.vungle.warren;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkStateReceiver extends BroadcastReceiver {
    private static final String TAG = "NetworkStateReceiver";

    /* JADX WARN: Illegal instructions before constructor call */
    public NetworkStateReceiver() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/NetworkStateReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/vungle/warren/NetworkStateReceiver;-><init>()V");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/NetworkStateReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/NetworkStateReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_NetworkStateReceiver_onReceive_f83be3390e76568416ad44340cc1344a(context, intent);
            startTimeStats.stopMeasure("Lcom/vungle/warren/NetworkStateReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private NetworkStateReceiver(StartTimeStats p1) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/NetworkStateReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.vungle|Lcom/vungle/warren/NetworkStateReceiver;-><init>()V")) {
        }
    }

    public void safedk_NetworkStateReceiver_onReceive_f83be3390e76568416ad44340cc1344a(Context p0, Intent p1) {
        if (p0 != null) {
            if (!Vungle.isInitialized()) {
                enableBroadcastReceiver(p0, false);
            } else {
                Vungle.handleApkDirectDownloads(p0);
            }
        }
    }

    public static void enableBroadcastReceiver(Context context, boolean state) {
        PackageManager pm = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, (Class<?>) NetworkStateReceiver.class);
        pm.setComponentEnabledSetting(componentName, state ? 1 : 2, 1);
    }
}
