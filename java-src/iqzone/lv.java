package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: EncodingConverter.java */
/* JADX INFO: loaded from: classes4.dex */
public class lv implements lt<String, String> {
    private static final Logger a = null;
    private final String b = "UTF-8";

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/lv;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/lv;-><clinit>()V");
            safedk_lv_clinit_6a057a0499bc16bde96b2670c07de901();
            startTimeStats.stopMeasure("Liqzone/lv;-><clinit>()V");
        }
    }

    static void safedk_lv_clinit_6a057a0499bc16bde96b2670c07de901() {
        a = LoggerFactory.getLogger(lv.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public String b(String old) throws lp {
        try {
            return URLEncoder.encode(old, this.b);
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
