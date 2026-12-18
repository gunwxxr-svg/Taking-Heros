package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: SerializingConverter.java */
/* JADX INFO: loaded from: classes4.dex */
public class ma<Value> implements lt<Value, byte[]> {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ma;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ma;-><clinit>()V");
            safedk_ma_clinit_11ecf3c0218b7b135df229c8c98783b6();
            startTimeStats.stopMeasure("Liqzone/ma;-><clinit>()V");
        }
    }

    static void safedk_ma_clinit_11ecf3c0218b7b135df229c8c98783b6() {
        a = LoggerFactory.getLogger(ma.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public byte[] b(Value old) throws lp {
        try {
            return ne.a(old);
        } catch (IOException e) {
            a.error("ERROR", (Throwable) e);
            throw new lp("<SerializingConverter><1>, " + e, e);
        }
    }

    @Override // iqzone.lt
    public Value a(byte[] bArr) throws lp {
        try {
            return (Value) ne.a(bArr);
        } catch (IOException e) {
            a.error("ERROR", (Throwable) e);
            throw new lp("<SerializingConverter><2>, " + e, e);
        } catch (ClassNotFoundException e2) {
            a.error("ERROR", (Throwable) e2);
            throw new lp("<SerializingConverter><3>, " + e2, e2);
        }
    }
}
