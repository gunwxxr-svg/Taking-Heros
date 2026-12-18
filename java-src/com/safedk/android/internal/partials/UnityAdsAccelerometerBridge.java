package com.safedk.android.internal.partials;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: UnityAdsSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class UnityAdsAccelerometerBridge {
    public static boolean sensorManagerRegisterListener(SensorManager targetInstance, SensorEventListener listener, Sensor sensor, int samplingPeriodUs) {
        Logger.d("UnityAdsAccelerometer|SafeDK: Partial-Accelerometer> Lcom/safedk/android/internal/partials/UnityAdsAccelerometerBridge;->sensorManagerRegisterListener(Landroid/hardware/SensorManager;Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        if (AccelerometerBridge.isAccelerometerEnabled("com.unity3d.ads") || !AccelerometerBridge.isSensorAccelerometer(sensor)) {
            return targetInstance.registerListener(listener, sensor, samplingPeriodUs);
        }
        return false;
    }
}
