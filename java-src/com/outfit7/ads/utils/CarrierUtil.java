package com.outfit7.ads.utils;

import android.content.Context;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes4.dex */
public class CarrierUtil {
    private static String carrier;
    private static Object carrierMonitor = new Object();

    public static String getCarrier(Context context) {
        synchronized (carrierMonitor) {
            if (carrier == null) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    carrier = telephonyManager.getNetworkOperatorName();
                } catch (Throwable th) {
                }
                if (carrier == null) {
                    carrier = "";
                }
            }
        }
        return carrier;
    }
}
