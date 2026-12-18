package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: EncodingConverterMikesWay.java */
/* JADX INFO: loaded from: classes4.dex */
public class lw implements lt<String, String> {
    private static final Logger a = null;
    private final String b = "UTF-8";

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/lw;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/lw;-><clinit>()V");
            safedk_lw_clinit_a0a8535df7c465f9841d9242414aed64();
            startTimeStats.stopMeasure("Liqzone/lw;-><clinit>()V");
        }
    }

    static void safedk_lw_clinit_a0a8535df7c465f9841d9242414aed64() {
        a = LoggerFactory.getLogger(lw.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public String b(String old) throws lp {
        try {
            return new URI(null, old, null).toASCIIString();
        } catch (Exception e) {
            a.error("ERROR ENCODING", (Throwable) e);
            throw new lp("Cannot encode", e);
        }
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public String a(String newVal) throws lp {
        try {
            return URLDecoder.decode(newVal, this.b);
        } catch (UnsupportedEncodingException e) {
            a.error("ERROR ENCODING", (Throwable) e);
            throw new lp("Cannot encode", e);
        }
    }
}
