package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: SchemaResourceLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class fu implements mt<String, Map<v, fy>> {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fu;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/fu;-><clinit>()V");
            safedk_fu_clinit_40cd464d727a6e19b0968c0f11d6670a();
            startTimeStats.stopMeasure("Liqzone/fu;-><clinit>()V");
        }
    }

    static void safedk_fu_clinit_40cd464d727a6e19b0968c0f11d6670a() {
        a = LoggerFactory.getLogger(fu.class);
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean b(String s) throws lp {
        return true;
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Map<v, fy> a(String schemaURL) throws lp {
        a.debug("root loader get " + schemaURL);
        Map<String, String> headers = new HashMap<>();
        headers.put("Connection", "close");
        try {
            InputStream schemaStream = ni.c(new URL(schemaURL), headers);
            return new gy().a(schemaStream);
        } catch (nc e) {
            a.error("ERROR", (Throwable) e);
            throw new lp("failed ", e);
        } catch (IOException e2) {
            a.error("ERROR", (Throwable) e2);
            throw new lp("failed ", e2);
        }
    }
}
