package org.codehaus.jackson.map.ser;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.codehaus.jackson.map.annotate.JacksonStdImpl;

/* JADX INFO: loaded from: classes.dex */
@JacksonStdImpl
@Deprecated
public final class ToStringSerializer extends org.codehaus.jackson.map.ser.std.ToStringSerializer {
    public static final ToStringSerializer instance = null;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/ser/ToStringSerializer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ser/ToStringSerializer;-><clinit>()V");
            safedk_ToStringSerializer_clinit_6ade4c6ccfb6d95e8f94101f8f8f2e1f();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ser/ToStringSerializer;-><clinit>()V");
        }
    }

    static void safedk_ToStringSerializer_clinit_6ade4c6ccfb6d95e8f94101f8f8f2e1f() {
        instance = new ToStringSerializer();
    }
}
