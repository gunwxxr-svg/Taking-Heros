package com.facebook.ads.internal.l;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkAccelerometerBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static SensorManager a;
    private static Sensor b;
    private static Sensor c;
    private static volatile float[] d;
    private static volatile float[] e;
    private static Map<String, String> f;
    private static String[] g;
    private static SensorEventListener h;
    private static SensorEventListener i;

    /* JADX INFO: renamed from: com.facebook.ads.internal.l.a$a, reason: collision with other inner class name */
    private static class C0049a implements SensorEventListener {
        private C0049a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            float[] unused = a.d = sensorEvent.values;
            a.d();
        }
    }

    private static class b implements SensorEventListener {
        private b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            float[] unused = a.e = sensorEvent.values;
            a.e();
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/l/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/l/a;-><clinit>()V");
            safedk_a_clinit_24a798c2670b29934121b7dbb4acbcb6();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/l/a;-><clinit>()V");
        }
    }

    public static Map<String, String> a() {
        HashMap map = new HashMap();
        map.putAll(f);
        a(map);
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c1 A[Catch: all -> 0x00b8, TryCatch #0 {, blocks: (B:4:0x0004, B:6:0x0027, B:7:0x0035, B:9:0x0066, B:11:0x006a, B:32:0x00c1, B:34:0x00c5, B:35:0x00ce, B:37:0x00d2, B:38:0x00db, B:40:0x00df, B:42:0x00eb, B:43:0x00f5, B:45:0x00f9, B:47:0x0105, B:15:0x007b, B:21:0x009b, B:22:0x00a1, B:25:0x00b4), top: B:49:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5 A[Catch: all -> 0x00b8, TryCatch #0 {, blocks: (B:4:0x0004, B:6:0x0027, B:7:0x0035, B:9:0x0066, B:11:0x006a, B:32:0x00c1, B:34:0x00c5, B:35:0x00ce, B:37:0x00d2, B:38:0x00db, B:40:0x00df, B:42:0x00eb, B:43:0x00f5, B:45:0x00f9, B:47:0x0105, B:15:0x007b, B:21:0x009b, B:22:0x00a1, B:25:0x00b4), top: B:49:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2 A[Catch: all -> 0x00b8, TryCatch #0 {, blocks: (B:4:0x0004, B:6:0x0027, B:7:0x0035, B:9:0x0066, B:11:0x006a, B:32:0x00c1, B:34:0x00c5, B:35:0x00ce, B:37:0x00d2, B:38:0x00db, B:40:0x00df, B:42:0x00eb, B:43:0x00f5, B:45:0x00f9, B:47:0x0105, B:15:0x007b, B:21:0x009b, B:22:0x00a1, B:25:0x00b4), top: B:49:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00df A[Catch: all -> 0x00b8, TryCatch #0 {, blocks: (B:4:0x0004, B:6:0x0027, B:7:0x0035, B:9:0x0066, B:11:0x006a, B:32:0x00c1, B:34:0x00c5, B:35:0x00ce, B:37:0x00d2, B:38:0x00db, B:40:0x00df, B:42:0x00eb, B:43:0x00f5, B:45:0x00f9, B:47:0x0105, B:15:0x007b, B:21:0x009b, B:22:0x00a1, B:25:0x00b4), top: B:49:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb A[Catch: all -> 0x00b8, TryCatch #0 {, blocks: (B:4:0x0004, B:6:0x0027, B:7:0x0035, B:9:0x0066, B:11:0x006a, B:32:0x00c1, B:34:0x00c5, B:35:0x00ce, B:37:0x00d2, B:38:0x00db, B:40:0x00df, B:42:0x00eb, B:43:0x00f5, B:45:0x00f9, B:47:0x0105, B:15:0x007b, B:21:0x009b, B:22:0x00a1, B:25:0x00b4), top: B:49:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f9 A[Catch: all -> 0x00b8, TryCatch #0 {, blocks: (B:4:0x0004, B:6:0x0027, B:7:0x0035, B:9:0x0066, B:11:0x006a, B:32:0x00c1, B:34:0x00c5, B:35:0x00ce, B:37:0x00d2, B:38:0x00db, B:40:0x00df, B:42:0x00eb, B:43:0x00f5, B:45:0x00f9, B:47:0x0105, B:15:0x007b, B:21:0x009b, B:22:0x00a1, B:25:0x00b4), top: B:49:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0105 A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0004, B:6:0x0027, B:7:0x0035, B:9:0x0066, B:11:0x006a, B:32:0x00c1, B:34:0x00c5, B:35:0x00ce, B:37:0x00d2, B:38:0x00db, B:40:0x00df, B:42:0x00eb, B:43:0x00f5, B:45:0x00f9, B:47:0x0105, B:15:0x007b, B:21:0x009b, B:22:0x00a1, B:25:0x00b4), top: B:49:0x0004 }] */
    public static synchronized void a(Context context) {
        boolean z = true;
        synchronized (a.class) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            f.put("available_memory", String.valueOf(memoryInfo.availMem));
            if (Build.VERSION.SDK_INT >= 16) {
                f.put("total_memory", String.valueOf(memoryInfo.totalMem));
            }
            StatFs statFs = new StatFs(FacebookAudienceNetworkFilesBridge.fileGetPath(Environment.getDataDirectory()));
            f.put("free_space", String.valueOf(((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks())));
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "level", -1);
                int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "scale", -1);
                int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a38 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intentRegisterReceiver, "status", -1);
                if (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a38 != 2 && iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a38 != 5) {
                    z = false;
                }
                f.put("battery", String.valueOf(iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37 > 0 ? (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 / iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37) * 100.0f : 0.0f));
                f.put("charging", z ? "1" : "0");
            }
            if (a == null) {
                a = (SensorManager) context.getSystemService("sensor");
                if (a != null) {
                    if (b == null) {
                        b = a.getDefaultSensor(1);
                    }
                    if (c == null) {
                        c = a.getDefaultSensor(4);
                    }
                    if (h == null) {
                        h = new C0049a();
                        if (b != null) {
                            FacebookAudienceNetworkAccelerometerBridge.sensorManagerRegisterListener(a, h, b, 3);
                        }
                    }
                    if (i == null) {
                        i = new b();
                        if (c != null) {
                            FacebookAudienceNetworkAccelerometerBridge.sensorManagerRegisterListener(a, i, c, 3);
                        }
                    }
                }
            } else {
                if (b == null) {
                    b = a.getDefaultSensor(1);
                }
                if (c == null) {
                    c = a.getDefaultSensor(4);
                }
                if (h == null) {
                    h = new C0049a();
                    if (b != null) {
                        FacebookAudienceNetworkAccelerometerBridge.sensorManagerRegisterListener(a, h, b, 3);
                    }
                }
                if (i == null) {
                    i = new b();
                    if (c != null) {
                        FacebookAudienceNetworkAccelerometerBridge.sensorManagerRegisterListener(a, i, c, 3);
                    }
                }
            }
        }
    }

    private static void a(Map<String, String> map) {
        float[] fArr = d;
        float[] fArr2 = e;
        if (fArr != null) {
            int iMin = Math.min(g.length, fArr.length);
            for (int i2 = 0; i2 < iMin; i2++) {
                map.put("accelerometer_" + g[i2], String.valueOf(fArr[i2]));
            }
        }
        if (fArr2 != null) {
            int iMin2 = Math.min(g.length, fArr2.length);
            for (int i3 = 0; i3 < iMin2; i3++) {
                map.put("rotation_" + g[i3], String.valueOf(fArr2[i3]));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void d() {
        if (a != null) {
            a.unregisterListener(h);
        }
        h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void e() {
        if (a != null) {
            a.unregisterListener(i);
        }
        i = null;
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    static void safedk_a_clinit_24a798c2670b29934121b7dbb4acbcb6() {
        a = null;
        b = null;
        c = null;
        f = new ConcurrentHashMap();
        g = new String[]{"x", "y", "z"};
    }
}
