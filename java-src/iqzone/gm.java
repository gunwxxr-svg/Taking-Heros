package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: OAuthSolicitEngine.java */
/* JADX INFO: loaded from: classes4.dex */
public class gm extends gf<fw> {
    private static final Logger d = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/gm;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/gm;-><clinit>()V");
            safedk_gm_clinit_b9b531bd8f7ba8309c0aba4fa09582cd();
            startTimeStats.stopMeasure("Liqzone/gm;-><clinit>()V");
        }
    }

    static void safedk_gm_clinit_b9b531bd8f7ba8309c0aba4fa09582cd() {
        d = LoggerFactory.getLogger(gm.class);
    }

    public gm(fj context, Map<String, String> propertiesIn, gt renderEngineProvider, fw schema, ExecutorService bulkThreads) {
        super(context, propertiesIn, renderEngineProvider, schema, bulkThreads);
    }

    @Override // iqzone.gf
    public ge a(fw schema, gi listener) throws gv, IllegalArgumentException {
        Map<String, String> properties = a();
        String oAuthTokenBeforeRequest = properties.get("OAUTH_ACCESS_TOKEN");
        if (oAuthTokenBeforeRequest != null) {
            return a(schema, listener, properties);
        }
        Map<? extends String, ? extends String> value = a(schema.b(), properties);
        String oAuthToken = value.get("OAUTH_ACCESS_TOKEN");
        if (oAuthToken != null) {
            Map<String, String> secondRequestProperties = new HashMap<>(properties);
            secondRequestProperties.putAll(value);
            return a(schema, listener, secondRequestProperties);
        }
        throw new gv("Failed to load OAUTH");
    }

    private ge a(fw schema, gi listener, Map<String, String> requestProperties) throws gv {
        Map<String, String> responseProperties = a(schema.d(), a());
        String noAds = responseProperties.get("ERROR_NO_ADS");
        if (noAds != null && !noAds.isEmpty()) {
            throw new gv("NO ADS");
        }
        responseProperties.put("OAUTH_ACCESS_TOKEN", requestProperties.get("OAUTH_ACCESS_TOKEN"));
        responseProperties.put("OAUTH_TOKEN_TYPE", requestProperties.get("OAUTH_TOKEN_TYPE"));
        responseProperties.put("OAUTH_TOKEN_EXPIRES", requestProperties.get("OAUTH_TOKEN_EXPIRES"));
        responseProperties.put("OAUTH_TOKEN_REFRESH", requestProperties.get("OAUTH_TOKEN_REFRESH"));
        gq renderEngine = this.c.a(responseProperties, listener);
        return new gs(renderEngine, responseProperties);
    }
}
