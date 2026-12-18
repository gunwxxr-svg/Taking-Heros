package org.codehaus.jackson.map.ser;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class StdKeySerializer extends org.codehaus.jackson.map.ser.std.StdKeySerializer {
    static final StdKeySerializer instace = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/StdKeySerializer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/StdKeySerializer;-><clinit>()V");
            safedk_StdKeySerializer_clinit_b7b9c7e855e0535300d084968cd6b99a();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/StdKeySerializer;-><clinit>()V");
        }
    }

    static void safedk_StdKeySerializer_clinit_b7b9c7e855e0535300d084968cd6b99a() {
        instace = new StdKeySerializer();
    }
}
