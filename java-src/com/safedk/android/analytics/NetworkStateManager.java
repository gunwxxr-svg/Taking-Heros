package com.safedk.android.analytics;

/* JADX INFO: loaded from: classes.dex */
public class NetworkStateManager {
    private static NetworkTechnologyType a = NetworkTechnologyType.Unknown;
    private static boolean b = false;

    public enum NetworkTechnologyType {
        Wifi,
        Bluetooth,
        Cellular_2G,
        Cellular_3G,
        Cellular_4G,
        Cellular_Unknown,
        Unknown
    }

    public static void a(NetworkTechnologyType networkTechnologyType) {
        a = networkTechnologyType;
    }

    public static NetworkTechnologyType a() {
        return a;
    }

    public static void a(boolean z) {
        b = z;
    }

    public static boolean b() {
        return b;
    }
}
