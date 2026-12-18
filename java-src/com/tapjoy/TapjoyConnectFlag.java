package com.tapjoy;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.special.SpecialsBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public class TapjoyConnectFlag {
    public static final Hashtable CONNECT_FLAG_DEFAULTS = null;
    public static final String DISABLE_ADVERTISING_ID_CHECK = "TJC_OPTION_DISABLE_ADVERTISING_ID_CHECK";
    public static final String DISABLE_ANDROID_ID_AS_ANALYTICS_ID = "TJC_OPTION_DISABLE_ANDROID_ID_AS_ANALYTICS_ID";
    public static final String DISABLE_AUTOMATIC_SESSION_TRACKING = "TJC_OPTION_DISABLE_AUTOMATIC_SESSION_TRACKING";
    public static final String DISABLE_PERSISTENT_IDS = "TJC_OPTION_DISABLE_PERSISTENT_IDS";
    public static final String ENABLE_LOGGING = "TJC_OPTION_ENABLE_LOGGING";
    public static final String[] FLAG_ARRAY = null;
    public static final String MEDIATION_CONFIGS = "TJC_OPTION_MEDIATION_CONFIGS";
    public static final String PLACEMENT_URL = "TJC_OPTION_PLACEMENT_SERVICE_URL";
    public static final String SERVICE_URL = "TJC_OPTION_SERVICE_URL";
    public static final String[] STORE_ARRAY = null;
    public static final String STORE_GFAN = "gfan";
    public static final String STORE_NAME = "TJC_OPTION_STORE_NAME";
    public static final String STORE_SKT = "skt";
    public static final String USER_ID = "TJC_OPTION_USER_ID";

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TapjoyConnectFlag;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TapjoyConnectFlag;-><clinit>()V");
            safedk_TapjoyConnectFlag_clinit_97f3743f0a3c9fbfd2fe3952b6dc365f();
            startTimeStats.stopMeasure("Lcom/tapjoy/TapjoyConnectFlag;-><clinit>()V");
        }
    }

    static void safedk_TapjoyConnectFlag_clinit_97f3743f0a3c9fbfd2fe3952b6dc365f() {
        FLAG_ARRAY = new String[]{USER_ID, ENABLE_LOGGING, SERVICE_URL, PLACEMENT_URL, STORE_NAME};
        STORE_ARRAY = new String[]{STORE_GFAN, STORE_SKT};
        CONNECT_FLAG_DEFAULTS = new Hashtable() { // from class: com.tapjoy.TapjoyConnectFlag.1
            {
                SpecialsBridge.hashtablePut(this, TapjoyConnectFlag.SERVICE_URL, TapjoyConfig.TJC_SERVICE_URL);
                SpecialsBridge.hashtablePut(this, TapjoyConnectFlag.PLACEMENT_URL, TapjoyConfig.TJC_PLACEMENT_SERVICE_URL);
            }
        };
    }
}
