package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import iqzone.gb;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: DefaultSolicitEngine.java */
/* JADX INFO: loaded from: classes4.dex */
public class gf<T extends gb> implements gg<T> {
    private static final Logger d = null;
    protected final Executor a;
    public final fj b;
    protected final gt c;
    private final Map<String, String> e;
    private final T f;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/gf;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/gf;-><clinit>()V");
            safedk_gf_clinit_162034e742edba2ac415b42b9c09cdd8();
            startTimeStats.stopMeasure("Liqzone/gf;-><clinit>()V");
        }
    }

    static void safedk_gf_clinit_162034e742edba2ac415b42b9c09cdd8() {
        d = LoggerFactory.getLogger(gf.class);
    }

    public gf(fj context, Map<String, String> propertiesIn, gt renderEngineProvider, T schema, Executor bulkThreads) {
        String composite;
        String key;
        String value;
        this.c = renderEngineProvider;
        this.b = context;
        this.e = new HashMap(propertiesIn);
        this.a = new lf(bulkThreads);
        this.f = schema;
        Map<String, String> requestProperties = schema.d().c();
        requestProperties.putAll(a());
        a().putAll(requestProperties);
        String androidIDParamName = a("ANDROID_ID_PARAMETER_NAME", "", a());
        String androidID = a("ANDROID_ID", "", a());
        String androidIDMD5ParamName = a("ANDROID_ID_MD5_PARAMETER_NAME", "", a());
        String androidIDMD5 = a("ANDROID_ID_MD5", "", a());
        String googleIDParamName = a("GOOGLE_ID_PARAMETER_NAME", "", a());
        String googleID = a("GOOGLE_ID", "", a());
        if (googleID.trim().equals("") || googleIDParamName.trim().equals("")) {
            if (androidID.trim().equals("") || androidIDParamName.trim().equals("")) {
                composite = androidIDMD5ParamName + androidIDMD5;
                key = androidIDMD5ParamName;
                value = androidIDMD5;
            } else {
                composite = androidIDParamName + androidID;
                key = androidIDParamName;
                value = androidID;
            }
        } else {
            composite = googleIDParamName + googleID;
            key = googleIDParamName;
            value = googleID;
        }
        a().put("COMPOSITE_PARAMETER_VALUE_IDENTIFIER", composite);
        a().put("COMPOSITE_PARAMETER_VALUE", value);
        a().put("COMPOSITE_PARAMETER_KEY", key);
    }

    private String a(String key, String defaultValue, Map<String, String> props) {
        String value = props.get(key);
        return value == null ? defaultValue : value;
    }

    @Override // iqzone.gg
    public ge a(T schema, gi listener) throws gv, IllegalArgumentException {
        Map<String, String> loaded = a(schema.d(), a());
        String noAds = loaded.get("ERROR_NO_ADS");
        if (noAds != null && !noAds.isEmpty()) {
            throw new gv("NO ADS");
        }
        d.debug("Loadad got ad propes making render engine");
        gq renderEngine = this.c.a(loaded, listener);
        return new gs(renderEngine, loaded);
    }

    protected Map<String, String> a(fz request, Map<String, String> inputProperties) throws gv {
        int numGuids;
        String delimiter;
        String responseString;
        d.info("solicit engine loading ad");
        try {
            Map<String, String> headers = new HashMap<>();
            Map<String, String> properties = new HashMap<>(inputProperties);
            a(properties);
            if (properties.get("QUERY_IMEI") != null && properties.get("QUERY_IMEI").equals("true")) {
                properties.put("IMEI", this.b.D());
            } else {
                properties.put("IMEI", "");
            }
            String guidCount = properties.get("NEEDS_GUID_COUNT");
            if (guidCount == null) {
                numGuids = 0;
            } else {
                numGuids = Integer.parseInt(guidCount);
            }
            for (int i = 1; i <= numGuids; i++) {
                properties.put("GUID_" + i, UUID.randomUUID().toString());
            }
            String guidCount2 = properties.get("NEEDS_PACKAGES");
            if (guidCount2 != null && guidCount2.equalsIgnoreCase("true")) {
                properties.put("SYSTEM_PACKAGES", nh.a(this.b.G(), ";"));
            }
            if (properties.containsKey("CONDITIONAL_DELIMITER")) {
                delimiter = properties.get("CONDITIONAL_DELIMITER");
            } else {
                delimiter = "<-!.*?->";
            }
            for (Map.Entry<String, String> entry : this.f.e().entrySet()) {
                if ("true".equals(properties.get("SHOW_LOGS"))) {
                    d.debug("Adding stripped " + entry.getKey().toUpperCase());
                }
                properties.put(entry.getKey().toUpperCase(), entry.getValue());
            }
            if ("true".equals(properties.get("SHOW_LOGS"))) {
                for (Map.Entry<String, String> entry2 : properties.entrySet()) {
                    d.debug("INPUT PROPERTY: " + entry2.getKey() + " : " + entry2.getValue());
                }
            }
            gc engine = new gc("PRE_REQUEST_IDENTIFIERS", properties, delimiter);
            Map<String, String> processed = engine.a();
            properties.putAll(processed);
            if ("true".equals(properties.get("SHOW_LOGS"))) {
                for (Map.Entry<String, String> entry3 : properties.entrySet()) {
                    d.debug("POST PRE REQUEST CONDITIONAL PROPERTY: " + entry3.getKey() + " : " + entry3.getValue());
                }
            }
            for (Map.Entry<String, String> entry4 : request.b().entrySet()) {
                if ("true".equals(properties.get("SHOW_LOGS"))) {
                    d.debug("Adding header: " + gx.a(entry4.getKey(), properties) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + gx.a(entry4.getValue(), properties));
                }
                headers.put(gx.a(entry4.getKey(), properties), gx.a(entry4.getValue(), properties));
            }
            if ("true".equals(properties.get("ABORT_REQUEST"))) {
                throw new gv("aborted");
            }
            Set<String> propKeys = new HashSet<>(properties.keySet());
            for (String key : propKeys) {
                properties.put(key, gx.a(properties.get(key), properties));
            }
            String url = gx.a(request.a(), properties).replaceAll("\n", "");
            String requestMethod = gx.a(request.e(), properties);
            String requestBody = gx.a(request.d(), properties);
            if ("true".equals(properties.get("SHOW_LOGS"))) {
                d.info("url: " + url);
                d.info("requestMethod: " + requestMethod);
                d.info("requestBody: " + requestBody);
            }
            if (url.equals("")) {
                responseString = "";
            } else {
                if (!headers.containsKey("Connection")) {
                    headers.put("Connection", "close");
                }
                ni.a responseOb = ni.a(new URL(url), headers, requestMethod, requestBody, 10000);
                byte[] response = responseOb.a();
                responseString = new String(response, "UTF-8");
                if ("true".equals(properties.get("MAP_HEADERS"))) {
                    for (Map.Entry<String, List<String>> header : responseOb.b().entrySet()) {
                        List<String> value = header.getValue();
                        String headerName = header.getKey();
                        if (headerName != null && value != null) {
                            if (value.size() > 0 && value.get(0) != null) {
                                properties.put("RESPONSE_HEADER_" + headerName, value.get(0));
                                properties.put("RESPONSE_HEADER_UPPER_" + headerName.toUpperCase(), value.get(0));
                            }
                            if (value.size() > 1) {
                                for (int i2 = 1; i2 < value.size(); i2++) {
                                    if (value.get(i2) != null) {
                                        properties.put("RESPONSE_HEADER_" + i2 + "_" + headerName, value.get(i2));
                                        properties.put("RESPONSE_HEADER_UPPER_" + i2 + "_" + headerName.toUpperCase(), value.get(i2));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            properties.put("SOLICIT_RESPONSE", responseString);
            if ("true".equals(properties.get("SHOW_LOGS"))) {
                a("ad request response: ", responseString);
                d.debug("SOLICIT_RESPONSE " + responseString);
            }
            gc engine2 = new gc("POST_REQUEST_IDENTIFIERS", properties, delimiter);
            Map<String, String> processed2 = engine2.a();
            properties.putAll(processed2);
            if ("true".equals(properties.get("SHOW_LOGS"))) {
                d.debug("SOLICIT_RESPONSE " + responseString);
                for (Map.Entry<String, String> entry5 : properties.entrySet()) {
                    d.debug("POST POST REQUEST CONDITIONAL PROPERTY: " + entry5.getKey() + " : " + entry5.getValue());
                }
            }
            if ("true".equals(properties.get("DUMP_PROPERTIES"))) {
                a(this.b, properties);
            }
            return properties;
        } catch (nc e) {
            d.error("FourOhOneException", (Throwable) e);
            throw new gv("FourOhOneException ", e);
        } catch (MalformedURLException e2) {
            d.error("MALFORMED", (Throwable) e2);
            throw new gv("MALFORMED", e2);
        } catch (IOException e3) {
            d.error("IOException " + e3.getMessage(), (Throwable) e3);
            throw new gv("IOException ", e3);
        } catch (Throwable t) {
            d.error("FourOhOneException", t);
            throw new gv("FourOhOneException ", t);
        }
    }

    public void a(final fj context, final Map<String, String> map) {
        IQzoneThreadBridge.threadStart(new Thread(new Runnable() { // from class: iqzone.gf.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ms<jg.a, HttpURLConnection> loader = new jh("");
                    ms<jg.a, HttpURLConnection> loaderUnsecure = new jf("");
                    try {
                        int devicePlatformID = map.containsKey("PI") ? Integer.parseInt((String) map.get("PI")) : -1;
                        String clientVersion = map.containsKey("CV") ? (String) map.get("CV") : "0";
                        Set<String> props = new HashSet<>();
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            props.add(entry.getKey() + "===" + entry.getValue());
                        }
                        String joined = nh.a(props, "!!!");
                        String encoded = "error encoding";
                        try {
                            encoded = URLEncoder.encode(joined, "UTF-8");
                        } catch (UnsupportedEncodingException e1) {
                            gf.d.error("<Postitial><11>, ERrror encoding", (Throwable) e1);
                        }
                        String idFinal = context.g();
                        mw<String> provider = new mw<>();
                        provider.a(idFinal);
                        ji serviceDAO = new ji(loader, loaderUnsecure, new kw<Void, j>() { // from class: iqzone.gf.1.1
                            @Override // iqzone.kw
                            public Void a(j value) {
                                return null;
                            }
                        }, provider);
                        c errorReq = new c("0", "", devicePlatformID, clientVersion, "0", "PropertiesDump", 3, encoded, "2");
                        try {
                            serviceDAO.a(errorReq);
                        } catch (Throwable e) {
                            gf.d.error("<Postitial><22>, Couldn't send logError", e);
                        }
                    } catch (Throwable th) {
                    }
                } catch (Throwable t2) {
                    t2.printStackTrace();
                }
            }
        }));
    }

    public static void a(String string, String responseString) {
        int endIndex;
        for (int i = 0; i < responseString.length(); i += 3500) {
            if (responseString.length() < i + 3500) {
                endIndex = responseString.length();
            } else {
                endIndex = i + 3500;
            }
            d.info(string + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + responseString.substring(i, endIndex));
        }
    }

    public Map<String, String> a() {
        return this.e;
    }

    public static void a(Map<String, String> properties) {
        if (properties.get("BLANK_GDPR_VALUES") != null && Boolean.parseBoolean(properties.get("BLANK_GDPR_VALUES")) && Boolean.parseBoolean(properties.get("GDPR_APPLIES")) && !Boolean.parseBoolean(properties.get("GDPR_CONSENT_AVAILABLE"))) {
            Set<String> toBlank = new HashSet<>();
            toBlank.add("DEVICE_IP_ADDRESS");
            toBlank.add("DEVICE_IP_ADDRESS_SECONDARY");
            toBlank.add("COUNTRY_THREE_DIGIT");
            toBlank.add("GPS_LAT");
            toBlank.add("GPS_LONG");
            toBlank.add("GPS_FOUND");
            toBlank.add("GPS_COUNTRY");
            toBlank.add("COUNTRY");
            toBlank.add("LOCALE_COUNTRY");
            toBlank.add("IMEI");
            toBlank.add("UNHASHED_APPLE_IDFA_OR_GOOGLE_ADID");
            toBlank.add("GOOGLE_ID");
            toBlank.add("LOCALE");
            toBlank.add("IOS_IDA");
            toBlank.add("IOS_IDV");
            toBlank.add("ANDROID_ID");
            toBlank.add("ANDROID_ID_SHA1");
            toBlank.add("ANDROID_ID_MD5");
            toBlank.add("ENCODED_USER_AGENT");
            toBlank.add("ENCODED_USER_AGENT_ALT");
            toBlank.add("USER_AGENT");
            for (String key : properties.keySet()) {
                if (key.startsWith("USER_DATA_")) {
                    toBlank.add(key);
                }
            }
            Iterator<String> it = toBlank.iterator();
            while (it.hasNext()) {
                properties.put(it.next(), "");
            }
        }
    }
}
