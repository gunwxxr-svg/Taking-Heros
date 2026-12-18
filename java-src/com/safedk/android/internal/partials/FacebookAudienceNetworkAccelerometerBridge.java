package com.safedk.android.internal.partials;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: FacebookAudienceNetworkSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class FacebookAudienceNetworkAccelerometerBridge {
    public static boolean sensorManagerRegisterListener(SensorManager targetInstance, SensorEventListener listener, Sensor sensor, int samplingPeriodUs) {
        Logger.d("FacebookAudienceNetworkAccelerometer|SafeDK: Partial-Accelerometer> Lcom/safedk/android/internal/partials/FacebookAudienceNetworkAccelerometerBridge;->sensorManagerRegisterListener(Landroid/hardware/SensorManager;Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        if (AccelerometerBridge.isAccelerometerEnabled("com.facebook.ads") || !AccelerometerBridge.isSensorAccelerometer(sensor)) {
            return targetInstance.registerListener(listener, sensor, samplingPeriodUs);
        }
        return false;
    }
}
