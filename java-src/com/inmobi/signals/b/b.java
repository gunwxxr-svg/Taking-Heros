package com.inmobi.signals.b;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.inmobi.commons.core.utilities.e;
import com.inmobi.signals.p;
import com.inmobi.signals.q;

/* JADX INFO: compiled from: WifiInfoUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    static boolean a(int i) {
        return !a(i, 2);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    private static a a(boolean z, boolean z2) {
        a aVar;
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return null;
        }
        try {
            WifiInfo connectionInfo = ((WifiManager) contextB.getSystemService("wifi")).getConnectionInfo();
            if (connectionInfo != null) {
                String bssid = connectionInfo.getBSSID();
                String ssid = connectionInfo.getSSID();
                if (bssid == null || a(z, ssid)) {
                    aVar = null;
                } else {
                    aVar = new a();
                    try {
                        aVar.a = a(bssid);
                        if (ssid != null && ssid.startsWith("\"") && ssid.endsWith("\"")) {
                            ssid = ssid.substring(1, ssid.length() - 1);
                        }
                        aVar.b = z2 ? null : ssid;
                        aVar.c = connectionInfo.getRssi();
                        aVar.d = connectionInfo.getIpAddress();
                    } catch (Exception e) {
                        e = e;
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                    }
                }
            } else {
                aVar = null;
            }
        } catch (Exception e2) {
            e = e2;
            aVar = null;
        }
        return aVar;
    }

    static boolean a(boolean z, String str) {
        return z && str != null && str.endsWith("_nomap");
    }

    static long a(String str) {
        String[] strArrSplit = str.split("\\:");
        byte[] bArr = new byte[6];
        for (int i = 0; i < 6; i++) {
            try {
                bArr[i] = (byte) Integer.parseInt(strArrSplit[i], 16);
            } catch (NumberFormatException e) {
                return 0L;
            }
        }
        return ((((long) bArr[0]) & 255) << 40) | (((long) bArr[5]) & 255) | ((((long) bArr[4]) & 255) << 8) | ((((long) bArr[3]) & 255) << 16) | ((((long) bArr[2]) & 255) << 24) | ((((long) bArr[1]) & 255) << 32);
    }

    static boolean a(int i, int i2) {
        return (i & i2) == i2;
    }

    public static a a() {
        boolean z = false;
        if (com.inmobi.commons.a.a.a() && e.a(com.inmobi.commons.a.a.b(), "signals", "android.permission.ACCESS_WIFI_STATE")) {
            q.b bVar = p.a().a.a;
            if (bVar.l && bVar.a) {
                z = true;
            }
            if (z) {
                int i = p.a().a.a.j;
                return a(a(i), a(i, 1));
            }
        }
        return null;
    }
}
