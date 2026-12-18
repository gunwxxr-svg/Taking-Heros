package com.my.target;

import android.support.annotation.Nullable;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: Tracer.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final String TAG = "[myTarget]";
    public static boolean enabled;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/g;-><clinit>()V");
            safedk_g_clinit_2e485c11983dcbb93ea5a229831a0260();
            startTimeStats.stopMeasure("Lcom/my/target/g;-><clinit>()V");
        }
    }

    static void safedk_g_clinit_2e485c11983dcbb93ea5a229831a0260() {
        enabled = false;
    }

    public static void a(@Nullable String str) {
        if (enabled) {
            if (str == null) {
                str = "null";
            }
            Log.d(TAG, str);
        }
    }

    public static void b(@Nullable String str) {
        if (enabled) {
            if (str == null) {
                str = "null";
            }
            Log.e(TAG, str);
        }
    }

    public static void c(@Nullable String str) {
        if (str == null) {
            str = "null";
        }
        Log.i(TAG, str);
    }

    private g() {
    }
}
