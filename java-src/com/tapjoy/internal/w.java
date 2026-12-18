package com.tapjoy.internal;

import android.content.Context;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final class w {
    private static String a;
    private static String b;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/w;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/w;-><clinit>()V");
            safedk_w_clinit_2223bbb0c6ed050ab92be3f2020636ae();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/w;-><clinit>()V");
        }
    }

    static void safedk_w_clinit_2223bbb0c6ed050ab92be3f2020636ae() {
        a = Constants.JAVASCRIPT_INTERFACE_NAME;
        b = "data";
    }

    public static File a(Context context) {
        try {
            File externalFilesDir = context.getExternalFilesDir(null);
            for (int i = 0; externalFilesDir != null && i < 2; i++) {
                externalFilesDir = externalFilesDir.getParentFile();
            }
            return externalFilesDir;
        } catch (RuntimeException e) {
            return null;
        }
    }
}
