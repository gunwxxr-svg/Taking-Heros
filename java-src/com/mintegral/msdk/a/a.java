package com.mintegral.msdk.a;

import com.mintegral.msdk.out.AdMobClickListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: compiled from: PreloadController.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final String a = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/a/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/a/a;-><clinit>()V");
            safedk_a_clinit_db975c114d17b18501e59683eef64369();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/a/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_db975c114d17b18501e59683eef64369() {
        a = a.class.getSimpleName();
    }

    public static void a(Map<String, Object> map, int i, AdMobClickListener adMobClickListener) {
        try {
            Class<?> cls = Class.forName("com.mintegral.msdk.mtgnative.d.a");
            cls.getMethod("preload", Map.class, Integer.TYPE, AdMobClickListener.class).invoke(cls.newInstance(), map, Integer.valueOf(i), adMobClickListener);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a() {
    }

    public static void b() {
    }

    public static void a(Map<String, Object> map) {
        try {
            Class<?> cls = Class.forName("com.mintegral.msdk.appwall.service.HandlerProvider");
            cls.getMethod("preload", Map.class).invoke(cls.newInstance(), map);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
