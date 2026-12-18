package com.unity3d.ads.api;

import com.unity3d.ads.sensorinfo.SensorInfoError;
import com.unity3d.ads.sensorinfo.SensorInfoListener;
import com.unity3d.ads.webview.bridge.WebViewCallback;
import com.unity3d.ads.webview.bridge.WebViewExposed;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SensorInfo {
    @WebViewExposed
    public static void startAccelerometerUpdates(Integer sensorDelay, WebViewCallback callback) {
        callback.invoke(Boolean.valueOf(SensorInfoListener.startAccelerometerListener(sensorDelay.intValue())));
    }

    @WebViewExposed
    public static void stopAccelerometerUpdates(WebViewCallback callback) {
        SensorInfoListener.stopAccelerometerListener();
        callback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void isAccelerometerActive(WebViewCallback callback) {
        callback.invoke(Boolean.valueOf(SensorInfoListener.isAccelerometerListenerActive()));
    }

    @WebViewExposed
    public static void getAccelerometerData(WebViewCallback callback) {
        JSONObject accelerometerData = SensorInfoListener.getAccelerometerData();
        if (accelerometerData != null) {
            callback.invoke(accelerometerData);
        } else {
            callback.error(SensorInfoError.ACCELEROMETER_DATA_NOT_AVAILABLE, new Object[0]);
        }
    }
}
