package com.facebook.ads.internal.w.g;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.widget.Toast;
import com.safedk.android.internal.partials.FacebookAudienceNetworkAccelerometerBridge;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public class b implements SensorEventListener {
    private final Context a;

    @Nullable
    private SensorManager b;
    private long d;
    private long e;
    private long f;
    private int c = 0;
    private float g = -1.0f;
    private float h = -1.0f;
    private float i = -1.0f;
    private final Set<a> j = new CopyOnWriteArraySet();

    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        void a();
    }

    public b(Context context) {
        this.a = context;
    }

    public void a(a aVar) {
        if (this.j.isEmpty()) {
            this.b = (SensorManager) this.a.getSystemService("sensor");
            if (this.b == null) {
                Toast.makeText(this.a, "Sensors not supported", 1).show();
            }
            boolean zSensorManagerRegisterListener = false;
            try {
                zSensorManagerRegisterListener = FacebookAudienceNetworkAccelerometerBridge.sensorManagerRegisterListener(this.b, this, this.b.getDefaultSensor(1), 3);
            } catch (Exception e) {
                Toast.makeText(this.a, "Shaking not supported", 1).show();
            }
            if (!zSensorManagerRegisterListener && this.b != null) {
                this.b.unregisterListener(this);
            }
        } else if (this.j.contains(aVar)) {
            return;
        }
        this.j.add(aVar);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f > 500) {
            this.c = 0;
        }
        if (jElapsedRealtime - this.d > 100) {
            if ((Math.abs(((((sensorEvent.values[0] + sensorEvent.values[1]) + sensorEvent.values[2]) - this.g) - this.h) - this.i) / (jElapsedRealtime - this.d)) * 10000.0f > 800.0f) {
                int i = this.c + 1;
                this.c = i;
                if (i >= 3 && jElapsedRealtime - this.e > 1000) {
                    this.e = jElapsedRealtime;
                    this.c = 0;
                    Iterator<a> it = this.j.iterator();
                    while (it.hasNext()) {
                        it.next().a();
                    }
                }
                this.f = jElapsedRealtime;
            }
            this.d = jElapsedRealtime;
            this.g = sensorEvent.values[0];
            this.h = sensorEvent.values[1];
            this.i = sensorEvent.values[2];
        }
    }
}
