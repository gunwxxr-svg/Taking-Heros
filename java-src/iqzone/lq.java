package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.nio.ByteBuffer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: ByteArrayIntegerConverter.java */
/* JADX INFO: loaded from: classes4.dex */
public class lq implements lt<byte[], Integer> {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/lq;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/lq;-><clinit>()V");
            safedk_lq_clinit_9be69d3c0ed8d6be5da8bbd119bd82e6();
            startTimeStats.stopMeasure("Liqzone/lq;-><clinit>()V");
        }
    }

    static void safedk_lq_clinit_9be69d3c0ed8d6be5da8bbd119bd82e6() {
        a = LoggerFactory.getLogger(lq.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer b(byte[] value) throws lp {
        int returnVal = 0;
        for (byte b : value) {
            returnVal = (returnVal << 8) + (b & 255);
        }
        return Integer.valueOf(returnVal);
    }

    @Override // iqzone.lt
    public byte[] a(Integer newVal) throws lp {
        byte[] returnVal = ByteBuffer.allocate(4).putInt(newVal.intValue()).array();
        return returnVal;
    }
}
