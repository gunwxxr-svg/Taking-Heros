package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: InputStreamConverter.java */
/* JADX INFO: loaded from: classes4.dex */
public class lx implements lt<InputStream, byte[]> {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/lx;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/lx;-><clinit>()V");
            safedk_lx_clinit_4d105b6850420809568d10edc0abf330();
            startTimeStats.stopMeasure("Liqzone/lx;-><clinit>()V");
        }
    }

    static void safedk_lx_clinit_4d105b6850420809568d10edc0abf330() {
        a = LoggerFactory.getLogger(lx.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] b(InputStream old) throws lp {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            try {
                ng.a(old, out);
                out.flush();
                try {
                    old.close();
                    return out.toByteArray();
                } catch (IOException e) {
                    throw new lp("<InputStreamConverter><3>, Couldn't convert", e);
                }
            } catch (IOException e2) {
                a.error("<InputStreamConverter><1>, ERROR:", (Throwable) e2);
                throw new lp("<InputStreamConverter><2>, Couldn't convert", e2);
            }
        } catch (Throwable th) {
            try {
                old.close();
                throw th;
            } catch (IOException e3) {
                throw new lp("<InputStreamConverter><3>, Couldn't convert", e3);
            }
        }
    }

    @Override // iqzone.lt
    public InputStream a(byte[] newVal) throws lp {
        return new ByteArrayInputStream(newVal);
    }
}
