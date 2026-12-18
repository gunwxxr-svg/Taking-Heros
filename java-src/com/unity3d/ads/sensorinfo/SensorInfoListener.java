package com.unity3d.ads.sensorinfo;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.UnityAdsAccelerometerBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.properties.ClientProperties;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SensorInfoListener implements SensorEventListener {
    private static SensorInfoListener _accelerometerListener;
    private static Sensor _accelerometerSensor;
    private static SensorEvent _latestAccelerometerEvent;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/sensorinfo/SensorInfoListener;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/sensorinfo/SensorInfoListener;-><clinit>()V");
            safedk_SensorInfoListener_clinit_27b2ef3dabeecebf68c3fe336d1475a9();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/sensorinfo/SensorInfoListener;-><clinit>()V");
        }
    }

    static void safedk_SensorInfoListener_clinit_27b2ef3dabeecebf68c3fe336d1475a9() {
        _accelerometerListener = null;
        _accelerometerSensor = null;
        _latestAccelerometerEvent = null;
    }

    public static boolean startAccelerometerListener(int sensorDelay) {
        if (_accelerometerListener == null) {
            _accelerometerListener = new SensorInfoListener();
        }
        SensorManager sensorManager = (SensorManager) ClientProperties.getApplicationContext().getSystemService("sensor");
        _accelerometerSensor = sensorManager.getDefaultSensor(1);
        return UnityAdsAccelerometerBridge.sensorManagerRegisterListener(sensorManager, _accelerometerListener, _accelerometerSensor, sensorDelay);
    }

    public static void stopAccelerometerListener() {
        if (_accelerometerListener != null) {
            SensorManager sensorManager = (SensorManager) ClientProperties.getApplicationContext().getSystemService("sensor");
            sensorManager.unregisterListener(_accelerometerListener);
            _accelerometerListener = null;
        }
    }

    public static boolean isAccelerometerListenerActive() {
        return _accelerometerListener != null;
    }

    public static JSONObject getAccelerometerData() {
        JSONObject accelerometerData = null;
        if (_latestAccelerometerEvent != null) {
            accelerometerData = new JSONObject();
            try {
                accelerometerData.put("x", _latestAccelerometerEvent.values[0]);
                accelerometerData.put("y", _latestAccelerometerEvent.values[1]);
                accelerometerData.put("z", _latestAccelerometerEvent.values[2]);
            } catch (JSONException e) {
                DeviceLog.exception("JSON error while constructing accelerometer data", e);
            }
        }
        return accelerometerData;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            _latestAccelerometerEvent = sensorEvent;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }
}
