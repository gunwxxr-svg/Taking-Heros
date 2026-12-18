package com.bee7.sdk.common;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bee7.sdk.common.communication.Bee7HttpClient;
import com.bee7.sdk.common.communication.Bee7HttpClientException;
import com.bee7.sdk.common.event.TrackingEvent;
import com.bee7.sdk.common.event.TrackingEventHelper;
import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.SharedPreferencesHelper;
import com.bee7.sdk.common.util.Utils;
import com.google.android.gms.dynamite.ProviderConstants;
import com.mopub.common.GpsHelper;
import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.c;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBackendCommunication {
    protected static final String REST_1_ENV = "https://1-";
    private static final String REST_EVENT_DEV_FALLBACK_URL = "https://dev-proxy.bee7.com";
    private static final String REST_EVENT_DEV_URL = "https://sdk-dot-event-dot-appetite-v1.appspot.com";
    protected static final String REST_EVENT_EVENTS_URL = "/rest/event/v3/events/?";
    private static final String REST_EVENT_PROD_FALLBACK_URL = "https://api-proxy.bee7.com";
    private static final String REST_EVENT_PROD_URL = "https://api.bee7.com";
    protected static final String REST_PUBLISHER_DEVICES_URL = "/rest/publisher/v4/devices/?";
    protected static final String REST_PUBLISHER_SVC_URL = "/rest/publisher/v3/svc/?";
    protected static final String REST_SDK_ENV = "https://sdk-";
    protected static final int SEND_TIMEOUT_MS = 30000;
    private static Map<String, String> xBee7TargetMap;
    protected boolean advertisingOptOut;
    private final String apiKey;
    private final String appId;
    protected String appVersion;
    private final Bee7HttpClient bee7HttpClient;
    protected Context context;
    private String devFallbackRestUrl;
    private String eventBaseUrl;
    private boolean eventBaseUrlUsed;
    private String eventUrl;
    private String fallbackRestUrl;
    private final boolean isDevBackend;
    private String restUrl;
    private String testVendorId;
    private final String userAgent;
    protected final String TAG = getClass().getName();
    protected String platform = Utils.getPlatform();
    private boolean proxyEnabled = false;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/AbstractBackendCommunication;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/AbstractBackendCommunication;-><clinit>()V");
            safedk_AbstractBackendCommunication_clinit_b42bd69ab14c9cc1a59e33dbc3edc0d2();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/AbstractBackendCommunication;-><clinit>()V");
        }
    }

    static void safedk_AbstractBackendCommunication_clinit_b42bd69ab14c9cc1a59e33dbc3edc0d2() {
        xBee7TargetMap = new HashMap();
    }

    public AbstractBackendCommunication(String restUrl, String fallbackRestUrl, String devFallbackRestUrl, String apiKey, String userAgent, Context context, boolean advertisingOptOut) {
        Assert.hasText(apiKey, "apiKey must not be empty");
        Assert.hasText(userAgent, "userAgent must not be empty");
        this.context = context;
        this.restUrl = restUrl;
        this.fallbackRestUrl = fallbackRestUrl;
        this.devFallbackRestUrl = devFallbackRestUrl;
        this.appId = context.getPackageName();
        this.apiKey = apiKey;
        this.userAgent = userAgent;
        this.isDevBackend = Utils.isDevBackendEnabled(context);
        this.advertisingOptOut = advertisingOptOut;
        this.eventUrl = Utils.getBackendUrl(context, REST_EVENT_DEV_URL, REST_EVENT_PROD_URL, 2);
        this.eventBaseUrl = "";
        this.eventBaseUrlUsed = false;
        try {
            this.appVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Failed to get app version" + e.getMessage(), new Object[0]);
            this.appVersion = "";
        }
        xBee7TargetMap.put(ProviderConstants.API_PATH, "1");
        xBee7TargetMap.put("api-proxy", "1");
        xBee7TargetMap.put("1", "1");
        xBee7TargetMap.put("sdk", "sdk");
        xBee7TargetMap.put("dev-proxy", "sdk");
        this.bee7HttpClient = new Bee7HttpClient();
        this.bee7HttpClient.setConnectionTimeout(30000);
        this.bee7HttpClient.setSoTimeout(30000);
    }

    protected boolean addCommonParams(StringBuilder sb, String advertisingId, boolean doTransition) throws UnsupportedEncodingException {
        boolean res = false;
        long timestamp = System.currentTimeMillis();
        String adId = advertisingId;
        String androidId = "";
        StringBuilder valueToSign = new StringBuilder(100);
        valueToSign.append(this.appId);
        valueToSign.append(this.apiKey);
        valueToSign.append(timestamp);
        if (doTransition) {
            if (isTransitionedToADID()) {
                if (Utils.hasText(adId)) {
                    valueToSign.append(adId);
                } else {
                    androidId = Utils.getAndroidId(this.context);
                    valueToSign.append(androidId);
                    setTransitionedToADID(false);
                }
            } else if (Utils.hasText(adId)) {
                valueToSign.append(adId);
                androidId = Utils.getAndroidId(this.context);
                res = true;
            } else {
                androidId = Utils.getAndroidId(this.context);
                valueToSign.append(androidId);
                setTransitionedToADID(false);
            }
        } else if (isTransitionedToADID()) {
            if (Utils.hasText(adId)) {
                valueToSign.append(adId);
            } else {
                adId = Utils.getAndroidId(this.context);
                valueToSign.append(adId);
            }
        } else {
            adId = Utils.getAndroidId(this.context);
            valueToSign.append(adId);
        }
        if (!Utils.hasText(adId) && !Utils.hasText(androidId)) {
            throw new RuntimeException("Failed to get A id");
        }
        String signature = Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.SHA1, valueToSign.toString());
        sb.append("&ts=").append(timestamp);
        sb.append("&s=").append(signature);
        sb.append("&appId=").append(this.appId);
        sb.append("&appVersion=").append(this.appVersion);
        sb.append("&platform=").append(this.platform);
        sb.append("&lv=").append("5.0.4");
        sb.append("&lc=").append(Utils.getLanguageCode());
        sb.append("&osv=").append(Build.VERSION.RELEASE);
        sb.append("&osl=").append(Build.VERSION.SDK_INT);
        sb.append("&dm=").append(URLEncoder.encode(Build.MODEL, "UTF-8"));
        if (Utils.hasText(adId)) {
            sb.append("&advertisingId=").append(adId);
            sb.append("&advertisingOptOut=").append(this.advertisingOptOut);
        }
        if (Utils.hasText(androidId)) {
            sb.append("&androidId=").append(androidId);
        }
        int ns = Utils.networkState(this.context);
        sb.append("&wifi=").append(ns);
        sb.append("&jb=").append(Utils.isRooted());
        String imsi = Utils.getIMSI(this.context);
        if (Utils.hasText(imsi)) {
            sb.append("&imsi=").append(URLEncoder.encode(imsi, "UTF-8"));
            if (Utils.hasText(Utils.getCarrier())) {
                sb.append("&crr=").append(URLEncoder.encode(Utils.getCarrier(), "UTF-8"));
            }
            if (ns == 1) {
                String nt = Utils.getMPT(this.context);
                if (Utils.hasText(nt)) {
                    sb.append("&mpt=").append(nt);
                }
            }
        }
        return res;
    }

    protected boolean isTransitionedToADID() {
        return this.context.getSharedPreferences("Bee7CommConf", Utils.getMultiProcessPrefMode()).getBoolean("Bee7_TransitionToADID_Done", true);
    }

    protected void setTransitionedToADID(boolean transitioned) {
        this.context.getSharedPreferences("Bee7CommConf", Utils.getMultiProcessPrefMode()).edit().putBoolean("Bee7_TransitionToADID_Done", transitioned).commit();
    }

    public void sendPingRequest(int timeoutSecs) {
        if (!SharedPreferencesHelper.isHttpFallbackUrlEnabled(this.context)) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Skip ping, no fallback", new Object[0]);
            return;
        }
        long httpRetryTimestamp = SharedPreferencesHelper.getDefaultHttpRetryIntervalTimestamp(this.context);
        if (TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - httpRetryTimestamp) < timeoutSecs) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Skip ping, not yet", new Object[0]);
            return;
        }
        String url = this.restUrl + "/rest/event/ping/default";
        SharedPreferencesHelper.saveDefaultHttpRetryIntervalTimestamp(this.context);
        try {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Sending ping request", new Object[0]);
            Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(url, Bee7HttpClient.HttpMethod.GET, getUserAgent());
            Bee7HttpClient.HttpResponse response = execute(request);
            if (response != null) {
                String result = response.getContentString();
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Ping response: " + result, new Object[0]);
                if (result.equalsIgnoreCase("OK")) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Ping: Resetting to https url", new Object[0]);
                    SharedPreferencesHelper.setHttpFallbackUrlEnabled(this.context, false);
                } else {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Ping: Response was not OK, setting fallback url flag", new Object[0]);
                    SharedPreferencesHelper.setHttpFallbackUrlEnabled(this.context, true);
                }
            }
        } catch (ServerNetworkingException e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "ping: Https exception", new Object[0]);
        } catch (IOException e2) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "ping: IO exception", new Object[0]);
        }
    }

    public void sendTrackingEvents(Collection<TrackingEvent> events, String advertisingId, String appType, boolean urlFallback, String storeId) throws JSONException, IOException {
        long timestamp = System.currentTimeMillis();
        String adId = advertisingId;
        if (!isTransitionedToADID() || !Utils.hasText(adId)) {
            adId = Utils.getAndroidId(this.context);
        }
        JSONArray eventsJ = new JSONArray();
        for (TrackingEvent te : events) {
            if (te.getLv() != null && !te.getLv().isEmpty()) {
                JSONObject eventJ = new JSONObject();
                eventJ.put("seqNum", te.getSequenceNumber());
                if (Utils.hasText(te.getReportingId())) {
                    eventJ.put("reportingId", te.getReportingId());
                }
                eventJ.put(GpsHelper.ADVERTISING_ID_KEY, adId);
                eventJ.put("publisherId", te.getPublisherId());
                eventJ.put("advertiserId", te.getAdvertiserId());
                eventJ.put("appVersion", te.getAppVersion());
                eventJ.put("lv", te.getLv());
                eventJ.put("osv", te.getOsv());
                eventJ.put("dm", te.getDm());
                eventJ.put("type", te.getType());
                eventJ.put("wifi", te.getNetwork());
                eventJ.put("jb", te.isRooted());
                eventJ.put("offset", te.getTimestamp() - timestamp);
                if (Utils.hasText(te.getParameter1())) {
                    eventJ.put("p1", te.getParameter1());
                }
                if (Utils.hasText(te.getParameter2())) {
                    eventJ.put("p2", te.getParameter2());
                }
                if (te.getType().equals(TrackingEventHelper.EventType.CLIENT_PUBLISHER_SESSION.toString()) || te.getType().equals(TrackingEventHelper.EventType.CLIENT_ADVERTISER_SESSION.toString())) {
                    eventJ.put("p3", te.getParameter3() - timestamp);
                    eventJ.put("p4", te.getParameter4() - timestamp);
                } else {
                    eventJ.put("p3", te.getParameter3());
                    eventJ.put("p4", te.getParameter4());
                }
                if (Utils.hasText(te.getParameter5())) {
                    eventJ.put("p5", te.getParameter5());
                }
                if (Utils.hasText(te.getParameter6())) {
                    eventJ.put("p6", te.getParameter6());
                }
                if (Utils.hasText(te.getData())) {
                    eventJ.put("data", te.getData());
                }
                if (Utils.hasText(te.getServingId())) {
                    eventJ.put("servingId", te.getServingId());
                }
                if (te.getCampaignId() > 0) {
                    eventJ.put("campaignId", te.getCampaignId());
                }
                if (te.getLo() > -1) {
                    eventJ.put("lo", te.getLo());
                }
                if (te.getLu() > -1) {
                    eventJ.put("lu", te.getLu());
                }
                if (te.getLx() > -1) {
                    eventJ.put("lx", te.getLx());
                }
                if (te.getLy() > -1) {
                    eventJ.put("ly", te.getLy());
                }
                if (Utils.hasText(te.getAdunitId())) {
                    eventJ.put("adUnitId", te.getAdunitId());
                }
                if (Utils.hasText(te.getPt())) {
                    eventJ.put("pt", te.getPt());
                }
                eventsJ.put(eventJ);
            }
        }
        String jsonBody = eventsJ.toString();
        String restUrl = getEventRestUrl();
        StringBuilder sb = new StringBuilder(c.a);
        sb.append(restUrl);
        sb.append(REST_EVENT_EVENTS_URL);
        addCommonParams(sb, advertisingId, false);
        sb.append("&appType=").append(appType);
        if (storeId != null && !TextUtils.isEmpty(storeId)) {
            sb.append("&storeId=").append(URLEncoder.encode(storeId, "UTF-8"));
        }
        String url = sb.toString();
        Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(url, Bee7HttpClient.HttpMethod.POST, getUserAgent());
        setJsonBody(request, jsonBody);
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Sending tracking events to {0} with body {1}", url, jsonBody);
        try {
            execute(request);
            this.eventBaseUrlUsed = false;
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Sent tracking events to {0}", url);
        } catch (ServerNetworkingException e) {
            if (urlFallback || this.eventBaseUrlUsed) {
                this.eventBaseUrlUsed = false;
                throw new IOException();
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Https exception, retrying with fallback url", new Object[0]);
            sendTrackingEvents(events, advertisingId, appType, true, storeId);
        } catch (Exception e2) {
            if (this.eventBaseUrlUsed) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, e2, "Http response exception retrying with url", new Object[0]);
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Https exception, retrying with fallback url", new Object[0]);
                sendTrackingEvents(events, advertisingId, appType, true, storeId);
                return;
            }
            throw e2;
        }
    }

    protected void addBee7Target(Bee7HttpClient.HttpRequest request) {
        if (request != null && !TextUtils.isEmpty(request.getUrl().getHost())) {
            String uri = request.getUrl().getHost();
            String target = null;
            for (String key : xBee7TargetMap.keySet()) {
                if (uri.startsWith(key)) {
                    String target2 = xBee7TargetMap.get(key);
                    target = target2;
                    break;
                }
            }
            if (target == null) {
                String[] prefix = uri.split("[\\.]");
                if (prefix.length > 0 && prefix[0].contains("-")) {
                    String[] prefixParts = prefix[0].split("[\\-]");
                    if (prefixParts.length > 0) {
                        target = prefixParts[0];
                    }
                }
            }
            if (target != null) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Adding X-Bee7-Target to request: " + target, new Object[0]);
                request.setHeader("X-Bee7-Target", target);
            }
        }
    }

    protected void setJsonContentType(Bee7HttpClient.HttpRequest request) {
        request.setHeader("Content-Type", "application/json");
    }

    protected void setJsonBody(Bee7HttpClient.HttpRequest request, String json) throws UnsupportedEncodingException {
        setJsonContentType(request);
        if (Utils.hasText(json)) {
            request.setEntity(json);
        }
    }

    protected String getTestVendorId() {
        return this.testVendorId;
    }

    protected Bee7HttpClient.HttpResponse execute(Bee7HttpClient.HttpRequest request) throws ServerNetworkingException, IOException {
        return execute(request, true);
    }

    protected Bee7HttpClient.HttpResponse execute(Bee7HttpClient.HttpRequest request, boolean checkResponseCodeAndThrow) throws ServerNetworkingException, IOException {
        addBee7Target(request);
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "REST {0}...", request.getMethod());
        try {
            Bee7HttpClient.HttpResponse response = this.bee7HttpClient.execute(request);
            int responseCode = response.getStatusCode();
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "REST {0} response code {1} with reason: {2}", request.getMethod(), Integer.valueOf(responseCode), Integer.valueOf(response.getStatusCode()));
            if (checkResponseCodeAndThrow && (responseCode < 200 || responseCode >= 300)) {
                throw new Bee7HttpClientException(responseCode, "Error in response: " + response.getStatusCode());
            }
            return response;
        } catch (Error error) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, error, "Error: {0}", error.getMessage());
            throw new IOException(error);
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Exception: {0}", e.getMessage());
            if (e.getClass().getName().toLowerCase().contains(be.a.eD)) {
            }
            if (Utils.isOnline(this.context) && isProxyEnabled()) {
                SharedPreferencesHelper.setHttpFallbackUrlEnabled(this.context, true);
                throw new ServerNetworkingException(e);
            }
            throw new IOException(e);
        }
    }

    protected JSONObject getJsonBody(Bee7HttpClient.HttpResponse response) throws JSONException, IOException {
        return new JSONObject(response.getContentString());
    }

    public String getRestUrl() {
        if (SharedPreferencesHelper.isHttpFallbackUrlEnabled(this.context)) {
            if (this.isDevBackend) {
                if (this.restUrl.startsWith(REST_SDK_ENV)) {
                    return this.devFallbackRestUrl;
                }
                if (this.restUrl.startsWith(REST_1_ENV)) {
                    return this.fallbackRestUrl;
                }
                return this.restUrl;
            }
            return this.fallbackRestUrl;
        }
        return this.restUrl;
    }

    public String getEventRestUrl() {
        if (this.eventBaseUrlUsed) {
            this.eventBaseUrlUsed = false;
            return resolveEventRestUrl();
        }
        if (Utils.hasText(this.eventBaseUrl)) {
            this.eventBaseUrlUsed = true;
            return this.eventBaseUrl;
        }
        return resolveEventRestUrl();
    }

    private String resolveEventRestUrl() {
        if (SharedPreferencesHelper.isHttpFallbackUrlEnabled(this.context)) {
            if (this.isDevBackend) {
                if (this.eventUrl.startsWith(REST_SDK_ENV)) {
                    return REST_EVENT_DEV_FALLBACK_URL;
                }
                if (this.eventUrl.startsWith(REST_1_ENV)) {
                    return REST_EVENT_PROD_FALLBACK_URL;
                }
                return this.eventUrl;
            }
            return REST_EVENT_PROD_FALLBACK_URL;
        }
        return this.eventUrl;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getApiKey() {
        return this.apiKey;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public boolean isTestModeEnabled() {
        return Utils.hasText(this.testVendorId);
    }

    public void setTestVendorId(String testVendorId) {
        this.testVendorId = testVendorId;
    }

    public String getPlatform() {
        return this.platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public boolean isProxyEnabled() {
        return this.proxyEnabled;
    }

    public void setProxyEnabled(boolean proxyEnabled) {
        this.proxyEnabled = proxyEnabled;
    }

    public void setEventBaseUrl(String eventBaseUrl) {
        this.eventBaseUrl = eventBaseUrl;
    }

    public void forceRefresheUrls(String REST_DEV_URL, String REST_PROD_URL, String REST_PROD_FALLBACK_URL, String REST_DEV_FALLBACK_URL) {
        this.restUrl = Utils.getBackendUrl(this.context, REST_DEV_URL, REST_PROD_URL, 0);
        this.fallbackRestUrl = REST_PROD_FALLBACK_URL;
        this.devFallbackRestUrl = REST_DEV_FALLBACK_URL;
        this.eventUrl = Utils.getBackendUrl(this.context, REST_EVENT_DEV_URL, REST_EVENT_PROD_URL, 2);
    }
}
