package com.chartboost.sdk.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.chartboost.sdk.Libraries.CBLogging;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ChartboostNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Observable;

/* JADX INFO: loaded from: classes.dex */
public class ai extends Observable {
    private boolean a = true;
    private boolean b = false;
    private int c = -1;
    private final a d = new a(this);

    public int a() {
        return this.c;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class a extends BroadcastReceiver {
        final /* synthetic */ ai a;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(ai aiVar) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ai$a;-><init>(Lcom/chartboost/sdk/impl/ai;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(aiVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ai$a;-><init>(Lcom/chartboost/sdk/impl/ai;)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ai$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ai$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_ai$a_onReceive_cfed656e9f6fbc8ee0b92d079bdeedc0(context, intent);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ai$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private a(ai p1, StartTimeStats p2) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ai$a;-><init>(Lcom/chartboost/sdk/impl/ai;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/ai$a;-><init>(Lcom/chartboost/sdk/impl/ai;)V")) {
                this.a = p1;
            } else {
                this.a = p1;
            }
        }

        public void safedk_ai$a_onReceive_cfed656e9f6fbc8ee0b92d079bdeedc0(Context p0, Intent p1) {
            this.a.a(p0);
            this.a.notifyObservers();
        }
    }

    public void a(Context context) {
        try {
            NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = ChartboostNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if (networkInfoConnectivityManagerGetActiveNetworkInfo != null && ChartboostNetworkBridge.networkInfoIsConnectedOrConnecting(networkInfoConnectivityManagerGetActiveNetworkInfo)) {
                a(true);
                if (networkInfoConnectivityManagerGetActiveNetworkInfo.getType() == 1) {
                    this.c = 1;
                    CBLogging.a("CBReachability", "NETWORK TYPE: TYPE_WIFI");
                } else if (networkInfoConnectivityManagerGetActiveNetworkInfo.getType() == 0) {
                    this.c = 2;
                    CBLogging.a("CBReachability", "NETWORK TYPE: TYPE_MOBILE");
                }
            } else {
                a(false);
                this.c = 0;
                CBLogging.a("CBReachability", "NETWORK TYPE: NO Network");
            }
        } catch (SecurityException e) {
            this.c = -1;
            CBLogging.b("CBReachability", "Chartboost SDK requires 'android.permission.ACCESS_NETWORK_STATE' permission set in your AndroidManifest.xml");
        }
    }

    @Override // java.util.Observable
    public void notifyObservers() {
        if (this.a) {
            setChanged();
            super.notifyObservers(this);
        }
    }

    public void a(boolean z) {
        this.a = z;
    }

    public boolean b() {
        return this.a;
    }

    public Intent b(Context context) {
        if (context == null || this.b) {
            return null;
        }
        b(true);
        CBLogging.a("CBReachability", "Network broadcast successfully registered");
        return context.registerReceiver(this.d, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public void c(Context context) {
        if (context != null && this.b) {
            context.unregisterReceiver(this.d);
            b(false);
            CBLogging.a("CBReachability", "Network broadcast successfully unregistered");
        }
    }

    public void b(boolean z) {
        this.b = z;
    }

    public static Integer d(Context context) {
        TelephonyManager telephonyManager;
        try {
            NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = ChartboostNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
            if ((networkInfoConnectivityManagerGetActiveNetworkInfo != null && ChartboostNetworkBridge.networkInfoIsConnectedOrConnecting(networkInfoConnectivityManagerGetActiveNetworkInfo)) && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                return Integer.valueOf(telephonyManager.getNetworkType());
            }
        } catch (SecurityException e) {
            CBLogging.b("CBReachability", "Chartboost SDK requires 'android.permission.ACCESS_NETWORK_STATE' permission set in your AndroidManifest.xml");
        }
        return null;
    }
}
