package com.outfit7.engine;

import android.app.Activity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SensorHandler implements SensorEventListener {
    private static final int SPEED_THRESHOLD = 700;
    private Activity activity;
    private float currentSpeed;
    private float current_x;
    private float current_y;
    private float current_z;
    private float last_x;
    private float last_y;
    private float last_z;
    private long lastUpdate = -1;
    private long currentTime = -1;

    public SensorHandler(Activity activity) {
        this.activity = activity;
        SensorManager sensorManager = (SensorManager) activity.getSystemService("sensor");
        List<Sensor> sensors = sensorManager.getSensorList(1);
        if (sensors.size() != 0 && sensors.get(0) != null) {
            sensorManager.registerListener(this, sensors.get(0), 1);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == 1 && event.values.length >= 3) {
            this.currentTime = System.currentTimeMillis();
            if (this.currentTime - this.lastUpdate > 100) {
                long diffTime = this.currentTime - this.lastUpdate;
                this.current_x = event.values[0];
                this.current_y = event.values[1];
                this.current_z = event.values[2];
                this.currentSpeed = (Math.abs(((((this.current_x + this.current_y) + this.current_z) - this.last_x) - this.last_y) - this.last_z) / diffTime) * 10000.0f;
                if (this.lastUpdate != -1 && this.currentSpeed > 700.0f) {
                    onShake();
                }
                this.lastUpdate = this.currentTime;
                this.last_x = this.current_x;
                this.last_y = this.current_y;
                this.last_z = this.current_z;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    public void unregister() {
        SensorManager sensorManager = (SensorManager) this.activity.getSystemService("sensor");
        sensorManager.unregisterListener(this);
    }

    public void onShake() {
    }
}
