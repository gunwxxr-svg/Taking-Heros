package com.mintegral.msdk.mtgdownload;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: DeltaUpdate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private static boolean a;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgdownload/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgdownload/a;-><clinit>()V");
            safedk_a_clinit_8e9f7ce4ea4427ae59b7b3262e62100b();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgdownload/a;-><clinit>()V");
        }
    }

    public static String a(Context context) {
        return context.getApplicationInfo().sourceDir;
    }

    static void safedk_a_clinit_8e9f7ce4ea4427ae59b7b3262e62100b() {
        try {
            System.loadLibrary("bspatch");
            a = true;
        } catch (UnsatisfiedLinkError e) {
            a = false;
        }
    }
}
