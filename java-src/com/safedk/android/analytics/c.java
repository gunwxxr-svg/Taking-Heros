package com.safedk.android.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class c extends BroadcastReceiver {
    private static final String a = "NetworkStateBroadcastReceiver";

    public c(Context context) {
        NetworkStateManager.a(a(context));
    }

    @Override // android.content.BroadcastReceiver
    public synchronized void onReceive(Context context, Intent intent) {
        NetworkStateManager.a(a(context));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014 A[Catch: Throwable -> 0x0037, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0037, blocks: (B:4:0x000e, B:10:0x001b, B:11:0x0026, B:12:0x0029, B:13:0x002c, B:14:0x002f, B:15:0x0032, B:6:0x0014), top: B:22:0x000e }] */
    private NetworkStateManager.NetworkTechnologyType a(Context context) {
        NetworkStateManager.NetworkTechnologyType networkTechnologyTypeA;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                networkTechnologyTypeA = NetworkStateManager.NetworkTechnologyType.Unknown;
            } else {
                try {
                    if (!activeNetworkInfo.isConnected()) {
                        networkTechnologyTypeA = NetworkStateManager.NetworkTechnologyType.Unknown;
                    } else {
                        NetworkStateManager.a(activeNetworkInfo.isRoaming());
                        switch (activeNetworkInfo.getType()) {
                            case 0:
                                networkTechnologyTypeA = a(activeNetworkInfo);
                                break;
                            case 1:
                                networkTechnologyTypeA = NetworkStateManager.NetworkTechnologyType.Wifi;
                                break;
                            case 7:
                                networkTechnologyTypeA = NetworkStateManager.NetworkTechnologyType.Bluetooth;
                                break;
                            default:
                                networkTechnologyTypeA = NetworkStateManager.NetworkTechnologyType.Unknown;
                                break;
                        }
                    }
                } catch (Throwable th) {
                    Logger.d(a, "failed to get current network state");
                    new com.safedk.android.analytics.a.c().b(th);
                    return NetworkStateManager.NetworkTechnologyType.Unknown;
                }
            }
            return networkTechnologyTypeA;
        } catch (Exception e) {
            return NetworkStateManager.NetworkTechnologyType.Unknown;
        }
    }

    private NetworkStateManager.NetworkTechnologyType a(NetworkInfo networkInfo) {
        NetworkStateManager.NetworkTechnologyType networkTechnologyType;
        try {
            switch (networkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    networkTechnologyType = NetworkStateManager.NetworkTechnologyType.Cellular_2G;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    networkTechnologyType = NetworkStateManager.NetworkTechnologyType.Cellular_3G;
                    break;
                case 13:
                    networkTechnologyType = NetworkStateManager.NetworkTechnologyType.Cellular_4G;
                    break;
                default:
                    networkTechnologyType = NetworkStateManager.NetworkTechnologyType.Cellular_Unknown;
                    break;
            }
            return networkTechnologyType;
        } catch (Throwable th) {
            new com.safedk.android.analytics.a.c().b(th);
            return NetworkStateManager.NetworkTechnologyType.Cellular_Unknown;
        }
    }
}
