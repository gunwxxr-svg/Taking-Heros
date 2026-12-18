package com.unity3d.ads.connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.UnityAdsNetworkBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.properties.ClientProperties;

/* JADX INFO: loaded from: classes.dex */
public class ConnectivityChangeReceiver extends BroadcastReceiver {
    private static ConnectivityChangeReceiver _receiver;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/connectivity/ConnectivityChangeReceiver;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/connectivity/ConnectivityChangeReceiver;-><clinit>()V");
            safedk_ConnectivityChangeReceiver_clinit_0446c6c80755fe06be378d05c9cce31e();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/connectivity/ConnectivityChangeReceiver;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ConnectivityChangeReceiver() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/connectivity/ConnectivityChangeReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/connectivity/ConnectivityChangeReceiver;-><init>()V");
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/connectivity/ConnectivityChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/connectivity/ConnectivityChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_ConnectivityChangeReceiver_onReceive_31b2675ffca633cc28b6b7bd8d98a37e(context, intent);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/connectivity/ConnectivityChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private ConnectivityChangeReceiver(StartTimeStats p1) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/connectivity/ConnectivityChangeReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/connectivity/ConnectivityChangeReceiver;-><init>()V")) {
        }
    }

    static void safedk_ConnectivityChangeReceiver_clinit_0446c6c80755fe06be378d05c9cce31e() {
        _receiver = null;
    }

    public static void register() {
        if (_receiver == null) {
            _receiver = new ConnectivityChangeReceiver();
            ClientProperties.getApplicationContext().registerReceiver(_receiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    public static void unregister() {
        if (_receiver != null) {
            ClientProperties.getApplicationContext().unregisterReceiver(_receiver);
            _receiver = null;
        }
    }

    public void safedk_ConnectivityChangeReceiver_onReceive_31b2675ffca633cc28b6b7bd8d98a37e(Context p0, Intent p1) {
        NetworkInfo ni;
        if (safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(p1, "noConnectivity", false)) {
            ConnectivityMonitor.disconnected();
            return;
        }
        ConnectivityManager cm = (ConnectivityManager) p0.getSystemService("connectivity");
        if (cm != null && (ni = UnityAdsNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm)) != null && UnityAdsNetworkBridge.networkInfoIsConnected(ni)) {
            ConnectivityMonitor.connected();
        }
    }
}
