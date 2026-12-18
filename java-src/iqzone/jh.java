package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: SecureConnectionFactoryLoader.java */
/* JADX INFO: loaded from: classes4.dex */
public class jh extends ms<jg.a, HttpURLConnection> {
    private static final Logger a = null;
    private final String b;
    private mt<jg.a, HttpURLConnection> c;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/jh;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/jh;-><clinit>()V");
            safedk_jh_clinit_d9607f37b48f4077e220efc090029ad4();
            startTimeStats.stopMeasure("Liqzone/jh;-><clinit>()V");
        }
    }

    static void safedk_jh_clinit_d9607f37b48f4077e220efc090029ad4() {
        a = LoggerFactory.getLogger(jh.class);
    }

    public jh(String buildType) {
        this.b = String.format("https://%spssvc.iqzone.com/e.asmx", buildType);
        this.c = new jf(buildType);
    }

    @Override // iqzone.mt
    public HttpURLConnection a(jg.a key) throws lp {
        try {
            URL url = new URL(this.b);
            HttpsURLConnection connection = (HttpsURLConnection) IQzoneNetworkBridge.urlOpenConnection(url);
            connection.setRequestMethod(Values.POST);
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", "text/xml");
            return connection;
        } catch (Throwable e) {
            a.error("<ConnectionFactoryLoader><1>, error", e);
            return this.c.a(key);
        }
    }
}
