package com.hyprmx.android.sdk.utility;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.ironsource.environment.ConnectivityService;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class HyprMXConnection {
    private static HyprMXConnection a;
    private ConnectionType b = ConnectionType.ACTUAL;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/HyprMXConnection;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/HyprMXConnection;-><clinit>()V");
            safedk_HyprMXConnection_clinit_3b5acf3e81eed4c9bd94bfc2cf781929();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/HyprMXConnection;-><clinit>()V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class ConnectionType {
        public static final ConnectionType ACTUAL = null;
        public static final ConnectionType THREE_G = null;
        public static final ConnectionType WIFI = null;
        private static final /* synthetic */ ConnectionType[] b = null;
        private final String a;

        static {
            Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/HyprMXConnection$ConnectionType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/HyprMXConnection$ConnectionType;-><clinit>()V");
            safedk_HyprMXConnection$ConnectionType_clinit_09e081278d78435ee07709a9815aeb2f();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/HyprMXConnection$ConnectionType;-><clinit>()V");
        }

        public static ConnectionType valueOf(String name) {
            return (ConnectionType) Enum.valueOf(ConnectionType.class, name);
        }

        public static ConnectionType[] values() {
            return (ConnectionType[]) b.clone();
        }

        static void safedk_HyprMXConnection$ConnectionType_clinit_09e081278d78435ee07709a9815aeb2f() {
            WIFI = new ConnectionType("WIFI", 0, "WIFI");
            THREE_G = new ConnectionType("THREE_G", 1, ConnectivityService.NETWORK_TYPE_3G);
            ACTUAL = new ConnectionType("ACTUAL", 2, "actual");
            b = new ConnectionType[]{WIFI, THREE_G, ACTUAL};
        }

        private ConnectionType(String str, int i, String name) {
            super(str, i);
            this.a = name;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.a;
        }
    }

    static void safedk_HyprMXConnection_clinit_3b5acf3e81eed4c9bd94bfc2cf781929() {
        a = null;
    }

    private HyprMXConnection() {
    }

    public static synchronized HyprMXConnection getInstance() {
        if (a == null) {
            a = new HyprMXConnection();
        }
        return a;
    }

    public synchronized ConnectionType getConnectionType() {
        return this.b;
    }

    public synchronized void setConnectionType(ConnectionType connectionType) {
        Utils.assertRunningOnMainThread();
        try {
            Class.forName("com.hyprmx.android.example.SettingsActivity");
            this.b = connectionType;
        } catch (ClassNotFoundException e) {
        }
    }

    public String getConnectionTypeForRequest(Context context) {
        String string;
        if (this.b.equals(ConnectionType.ACTUAL)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = HyprMXNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager);
                string = "WIFI";
                if (networkInfoConnectivityManagerGetActiveNetworkInfo != null && networkInfoConnectivityManagerGetActiveNetworkInfo.getType() != 1) {
                    if (telephonyManager != null && telephonyManager.isNetworkRoaming()) {
                        string = "roaming";
                    } else if (networkInfoConnectivityManagerGetActiveNetworkInfo.getSubtypeName() != null) {
                        string = networkInfoConnectivityManagerGetActiveNetworkInfo.getSubtypeName();
                    }
                }
            } else {
                string = "mockWebServer";
            }
        } else {
            string = this.b.toString();
        }
        HyprMXLog.d("Connection Type:" + string);
        return string;
    }
}
