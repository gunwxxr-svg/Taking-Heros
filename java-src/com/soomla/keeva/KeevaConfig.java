package com.soomla.keeva;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class KeevaConfig {
    public static final boolean DB_DELETE = false;
    public static boolean logDebug;
    public static final byte[] obfuscationSalt = null;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/keeva/KeevaConfig;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/keeva/KeevaConfig;-><clinit>()V");
            safedk_KeevaConfig_clinit_6be24312848231d1b405a7ad537870b1();
            startTimeStats.stopMeasure("Lcom/soomla/keeva/KeevaConfig;-><clinit>()V");
        }
    }

    static void safedk_KeevaConfig_clinit_6be24312848231d1b405a7ad537870b1() {
        logDebug = false;
        obfuscationSalt = new byte[]{64, -54, -113, -47, 98, -52, 87, -102, -65, -127, 89, 51, -11, -35, 30, 77, -45, 75, -26, 3};
    }
}
