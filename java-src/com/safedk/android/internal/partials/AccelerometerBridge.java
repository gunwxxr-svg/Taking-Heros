package com.safedk.android.internal.partials;

import android.hardware.Sensor;
import android.os.Handler;
import android.os.Looper;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.a.c;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.f;

/* JADX INFO: loaded from: classes.dex */
public class AccelerometerBridge {
    private static final String b = "SafeDKAccelerometer";
    private static final String c = "";

    public static boolean isAccelerometerEnabled(String sdkPackageName) {
        try {
            boolean zO = SafeDK.getInstance() != null ? SafeDK.getInstance().a(sdkPackageName).o() : true;
            Logger.d(SdksMapping.getSdkNameByPackage(sdkPackageName) + "Accelerometer", "Accelerometer enabled = " + zO);
            if (!zO && SafeDK.getInstance().h()) {
                new Handler(Looper.getMainLooper()).post(new f(sdkPackageName, "accelerometer"));
                return zO;
            }
            return zO;
        } catch (Throwable th) {
            Logger.e(b, "Failed to retrieve accelerometer toggle", th);
            new c().b(th);
            return true;
        }
    }

    public static boolean isSensorAccelerometer(Sensor sensor) {
        return sensor.getType() == 1;
    }
}
