package com.ironsource.environment;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.safedk.android.internal.partials.ironSourceNetworkBridge;

/* JADX INFO: loaded from: classes2.dex */
public class ConnectivityService {
    public static final String NETWORK_TYPE_3G = "3g";
    public static final String NETWORK_TYPE_WIFI = "wifi";

    public static String getConnectionType(Context context) {
        StringBuilder connectionType = new StringBuilder();
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetwork = ironSourceNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm);
        if (activeNetwork != null && ironSourceNetworkBridge.networkInfoIsConnected(activeNetwork)) {
            String typeName = activeNetwork.getTypeName();
            int typeId = activeNetwork.getType();
            if (typeId == 0) {
                connectionType.append(NETWORK_TYPE_3G);
            } else if (typeId == 1) {
                connectionType.append("wifi");
            } else {
                connectionType.append(typeName);
            }
        }
        return connectionType.toString();
    }

    public static boolean isConnectedWifi(Context context) {
        ConnectivityManager connMgr = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo networkInfo = ironSourceNetworkBridge.connectivityManagerGetNetworkInfo(connMgr, 1);
        return networkInfo != null && ironSourceNetworkBridge.networkInfoIsConnected(networkInfo);
    }

    public static boolean isConnectedMobile(Context context) {
        ConnectivityManager connMgr = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo networkInfo = ironSourceNetworkBridge.connectivityManagerGetNetworkInfo(connMgr, 0);
        return networkInfo != null && ironSourceNetworkBridge.networkInfoIsConnected(networkInfo);
    }

    public static boolean isConnected(Context context) {
        ConnectivityManager connMgr = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo networkInfo = ironSourceNetworkBridge.connectivityManagerGetActiveNetworkInfo(connMgr);
        return networkInfo != null && ironSourceNetworkBridge.networkInfoIsConnected(networkInfo);
    }

    public static String getNetworkOperator(Context context) {
        try {
            TelephonyManager tm = (TelephonyManager) context.getSystemService("phone");
            return tm.getNetworkOperator();
        } catch (Exception ex) {
            ex.printStackTrace();
            return "";
        }
    }

    public static int getNetworkMCC(Context context) {
        try {
            return context.getResources().getConfiguration().mcc;
        } catch (Exception ex) {
            ex.printStackTrace();
            return -1;
        }
    }

    public static int getNetworkMNC(Context context) {
        try {
            return context.getResources().getConfiguration().mnc;
        } catch (Exception ex) {
            ex.printStackTrace();
            return -1;
        }
    }

    public static String getSimOperator(Context context) {
        try {
            TelephonyManager tm = (TelephonyManager) context.getSystemService("phone");
            return tm.getSimOperator();
        } catch (Exception ex) {
            ex.printStackTrace();
            return "";
        }
    }

    public static int getPhoneType(Context context) {
        try {
            TelephonyManager tm = (TelephonyManager) context.getSystemService("phone");
            int result = tm.getPhoneType();
            return result;
        } catch (Exception ex) {
            ex.printStackTrace();
            return -1;
        }
    }
}
