package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: ConnectionFactoryLoader.java */
/* JADX INFO: loaded from: classes4.dex */
public class jf extends ms<jg.a, HttpURLConnection> {
    private static final Logger a = null;
    private final String b;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/jf;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/jf;-><clinit>()V");
            safedk_jf_clinit_823d27073efce3d4633f24df0aab0980();
            startTimeStats.stopMeasure("Liqzone/jf;-><clinit>()V");
        }
    }

    static void safedk_jf_clinit_823d27073efce3d4633f24df0aab0980() {
        a = LoggerFactory.getLogger(jf.class);
    }

    public jf(String buildType) {
        this.b = String.format("http://%spssvc.iqzone.com/e.asmx", buildType);
    }

    @Override // iqzone.mt
    public HttpURLConnection a(jg.a key) throws lp {
        try {
            URL url = new URL(this.b);
            a.info("making a connection " + url);
            HttpURLConnection connection = (HttpURLConnection) IQzoneNetworkBridge.urlOpenConnection(url);
            connection.setRequestMethod(Values.POST);
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", "text/xml");
            return connection;
        } catch (MalformedURLException e) {
            a.error("<ConnectionFactoryLoader><3>, error", (Throwable) e);
            throw new lp("<ConnectionFactoryLoader><4>, Malformed URL");
        } catch (ProtocolException e2) {
            a.error("<ConnectionFactoryLoader><1>, error", (Throwable) e2);
            throw new lp("<ConnectionFactoryLoader><2>, Protocol Exception");
        } catch (IOException e3) {
            a.error("<ConnectionFactoryLoader><5>, error", (Throwable) e3);
            throw new lp("<ConnectionFactoryLoader><6>, IOException");
        }
    }
}
