package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: RedirectSolicitEngine.java */
/* JADX INFO: loaded from: classes4.dex */
public class gn extends gf<gb> {
    private static final Logger d = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/gn;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/gn;-><clinit>()V");
            safedk_gn_clinit_71fb6ca4a9f9613488db6760b98ce6e4();
            startTimeStats.stopMeasure("Liqzone/gn;-><clinit>()V");
        }
    }

    static void safedk_gn_clinit_71fb6ca4a9f9613488db6760b98ce6e4() {
        d = LoggerFactory.getLogger(gn.class);
    }

    public gn(fj context, Map<String, String> propertiesIn, gt renderEngineProvider, gb schema, ExecutorService bulkThreads) {
        super(context, propertiesIn, renderEngineProvider, schema, bulkThreads);
    }

    @Override // iqzone.gf, iqzone.gg
    public ge a(gb schema, gi listener) throws gv, IllegalArgumentException {
        String delimiter;
        Map<String, String> responseProperties = a(schema.d(), a());
        String noAds = responseProperties.get("ERROR_NO_ADS");
        if (noAds != null && !noAds.isEmpty()) {
            throw new gv("NO ADS");
        }
        try {
            if (!"true".equals(responseProperties.get("SKIP_REDIRECT"))) {
                Map<String, String> headers = new HashMap<>();
                headers.put("Connection", "close");
                String redirectResponse = ni.a(new URL(responseProperties.get("REDIRECT")), headers);
                responseProperties.put("REDIRECT_RESPONSE", redirectResponse);
                if (responseProperties.containsKey("CONDITIONAL_DELIMITER")) {
                    delimiter = responseProperties.get("CONDITIONAL_DELIMITER");
                } else {
                    delimiter = "<-!.*?->";
                }
                for (Map.Entry<String, String> entry : responseProperties.entrySet()) {
                    d.debug("INPUT PROPERTY: " + entry.getKey() + " : " + entry.getValue());
                }
                gc engine = new gc("REDIRECT_IDENTIFIERS", responseProperties, delimiter);
                Map<String, String> processed = engine.a();
                responseProperties.putAll(processed);
                for (Map.Entry<String, String> entry2 : responseProperties.entrySet()) {
                    d.debug("POST REDIRECT CONDITIONAL PROPERTY: " + entry2.getKey() + " : " + entry2.getValue());
                }
            }
            gq renderEngine = this.c.a(responseProperties, listener);
            return new gs(renderEngine, responseProperties);
        } catch (nc e) {
            d.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new gv("FourOhOneException");
        } catch (MalformedURLException e2) {
            d.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
            throw new gv("malformed");
        } catch (IOException e3) {
            d.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
            throw new gv("FourOhOneException 2");
        }
    }
}
