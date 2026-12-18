package com.safedk.android.internal.partials;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: compiled from: TapJoySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class TapJoyAccelerometerBridge {
    public static boolean sensorManagerRegisterListener(SensorManager targetInstance, SensorEventListener listener, Sensor sensor, int samplingPeriodUs) {
        Logger.d("TapJoyAccelerometer|SafeDK: Partial-Accelerometer> Lcom/safedk/android/internal/partials/TapJoyAccelerometerBridge;->sensorManagerRegisterListener(Landroid/hardware/SensorManager;Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        if (AccelerometerBridge.isAccelerometerEnabled(b.m) || !AccelerometerBridge.isSensorAccelerometer(sensor)) {
            return targetInstance.registerListener(listener, sensor, samplingPeriodUs);
        }
        return false;
    }
}
