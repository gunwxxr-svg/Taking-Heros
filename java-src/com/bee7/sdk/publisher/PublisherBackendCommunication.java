package com.bee7.sdk.publisher;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bee7.sdk.common.AbstractBackendCommunication;
import com.bee7.sdk.common.ServerNetworkingException;
import com.bee7.sdk.common.communication.Bee7HttpClient;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.SharedPreferencesHelper;
import com.bee7.sdk.common.util.Utils;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.internal.partials.Bee7NetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class PublisherBackendCommunication extends AbstractBackendCommunication {
    private static final int MAX_REDIRECTS = 5;
    private static final String REST_DEV_FALLBACK_URL = "https://dev-proxy.bee7.com";
    private static final String REST_DEV_URL = "https://sdk-dot-publisher-dot-appetite-v1.appspot.com";
    private static final String REST_PROD_FALLBACK_URL = "https://api-proxy.bee7.com";
    private static final String REST_PROD_URL = "https://api.bee7.com";
    private static final String REST_TRACKER_DEV_FALLBACK_URL = "https://dev.tracker.appetite-v1.appspot.com";
    private static final String REST_TRACKER_DEV_URL = "https://sdk-dot-tracker-dot-appetite-v1.appspot.com";
    protected static final String STOP_REDIRECTING_MAGIC = "bee7stopdeeplinking";
    private final String advertisingId;
    private Boolean isVideoCapable;

    public PublisherBackendCommunication(Context c, String apiKey, String advertisingId, String userAgent, boolean advertisingOptOut) {
        super(Utils.getBackendUrl(c, REST_DEV_URL, REST_PROD_URL, 0), REST_PROD_FALLBACK_URL, REST_DEV_FALLBACK_URL, apiKey, userAgent, c, advertisingOptOut);
        this.isVideoCapable = null;
        this.advertisingId = advertisingId;
    }

    public JSONObject fetchConfig(Collection<String> installedAdvertiserIds, long lastConfigTimestamp, boolean urlFallback, Boolean ageGate, Integer birthYear, String testVar, Publisher.AppOffersType offerType, String storeId, Integer gender) throws Exception {
        String str;
        if (this.isVideoCapable == null) {
            this.isVideoCapable = new Boolean(Utils.isHardwareVideoCapable());
        }
        StringBuilder sb = new StringBuilder(getRestUrl());
        sb.append("/rest/publisher/v4/devices/?");
        boolean transitionedToADID = super.addCommonParams(sb, this.advertisingId, true);
        sb.append("&lastResponseTs=").append(lastConfigTimestamp);
        StringBuilder sbAppend = sb.append("&ag=");
        if (ageGate == null) {
            str = "0";
        } else {
            str = ageGate.booleanValue() ? "1" : "2";
        }
        sbAppend.append(str);
        if (birthYear != null) {
            sb.append("&agy=").append(birthYear.intValue());
        }
        if (gender != null) {
            sb.append("&agg=").append(gender.intValue());
        }
        sb.append("&vcd=").append(this.isVideoCapable);
        if (testVar != null) {
            sb.append("&eti=").append(URLEncoder.encode(testVar, "UTF-8"));
        }
        if (storeId != null && !TextUtils.isEmpty(storeId)) {
            sb.append("&storeId=").append(URLEncoder.encode(storeId, "UTF-8"));
        }
        if (offerType != null) {
            sb.append("&ot=").append(offerType.equals(Publisher.AppOffersType.ANY) ? "" : Integer.valueOf(offerType.getValue() - 1));
        }
        if (isTestModeEnabled()) {
            sb.append("&testVendorId=" + super.getTestVendorId());
        }
        sb.append("&dman=").append(URLEncoder.encode(Utils.getManufacturer(), "UTF-8"));
        sb.append("&dpi=").append(Utils.getDeviceDPI(this.context));
        sb.append("&dheight=").append(Utils.getDeviceDisplayH(this.context));
        sb.append("&dwidth=").append(Utils.getDeviceDisplayW(this.context));
        sb.append("&ug=").append(Utils.isAppUpgraded(this.context));
        String url = sb.toString();
        Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(url, Bee7HttpClient.HttpMethod.POST, getUserAgent());
        String jsonBody = null;
        if (installedAdvertiserIds != null && !installedAdvertiserIds.isEmpty()) {
            JSONArray installedAdvertisersJ = new JSONArray((Collection) installedAdvertiserIds);
            jsonBody = installedAdvertisersJ.toString();
        }
        setJsonBody(request, jsonBody);
        Logger.debug(this.TAG, "Fetching configuration from {0} with body {1}...", url, jsonBody);
        try {
            Bee7HttpClient.HttpResponse response = execute(request);
            JSONObject configJ = getJsonBody(response);
            String str2 = this.TAG;
            Object[] objArr = new Object[1];
            objArr[0] = configJ != null ? configJ.toString() : "";
            Logger.debug(str2, "Fetched configuration. Response: {0}", objArr);
            int responseCode = response.getStatusCode();
            if (responseCode >= 200 && responseCode < 300) {
                if (transitionedToADID) {
                    super.setTransitionedToADID(true);
                }
                configJ.put("bee7LibVersion", "5.0.4");
                return configJ;
            }
            return configJ;
        } catch (ServerNetworkingException e) {
            if (urlFallback) {
                throw new IOException();
            }
            Logger.debug(this.TAG, "Https exception, retrying with fallback url", new Object[0]);
            return fetchConfig(installedAdvertiserIds, lastConfigTimestamp, true, ageGate, birthYear, testVar, offerType, storeId, gender);
        }
    }

    public String resolveClickUrl(URL clickUrl, int origin, boolean allowApkMarketUrl, Boolean videoOffered, Pair<Integer, Integer> position, GameWallConfiguration.LayoutType layoutType, GameWallConfiguration.UnitType unitType, boolean resolveEnabled, boolean fallback, String storeId, String adUnitId) throws AppOfferStartException, IOException {
        if (clickUrl == null) {
            throw new IOException("Empty clickUrl");
        }
        Logger.debug(this.TAG, "resolveClickUrl({0})", clickUrl);
        StringBuilder sb = new StringBuilder(clickUrl.toString());
        super.addCommonParams(sb, this.advertisingId, false);
        sb.append("&cor=").append(origin);
        if (videoOffered != null) {
            sb.append("&cvo=").append(videoOffered.booleanValue());
        }
        if (position != null) {
            sb.append("&lx=").append(((Integer) position.first).intValue());
            sb.append("&ly=").append(((Integer) position.second).intValue());
        }
        if (layoutType != null) {
            sb.append("&lo=").append(layoutType.ordinal());
        }
        if (unitType != null) {
            sb.append("&lu=").append(unitType.ordinal());
        }
        if (isTestModeEnabled()) {
            sb.append("&testVendorId=" + super.getTestVendorId());
        }
        if (storeId != null && !TextUtils.isEmpty(storeId)) {
            sb.append("&storeId=").append(URLEncoder.encode(storeId, "UTF-8"));
        }
        if (adUnitId != null) {
            sb.append("&auId=").append(URLEncoder.encode(adUnitId, "UTF-8"));
        }
        String url = sb.toString();
        if (Utils.isDevBackendEnabled(this.context)) {
            if (url.startsWith("https://sdk-")) {
                if (url.startsWith(REST_TRACKER_DEV_URL)) {
                    if (SharedPreferencesHelper.isHttpFallbackUrlEnabled(this.context)) {
                        url = REST_TRACKER_DEV_FALLBACK_URL + url.substring(REST_TRACKER_DEV_URL.length());
                    }
                } else if (url.startsWith(REST_TRACKER_DEV_FALLBACK_URL) && !SharedPreferencesHelper.isHttpFallbackUrlEnabled(this.context)) {
                    url = REST_TRACKER_DEV_URL + url.substring(REST_TRACKER_DEV_FALLBACK_URL.length());
                }
            }
        } else if (url.startsWith(REST_PROD_URL)) {
            if (SharedPreferencesHelper.isHttpFallbackUrlEnabled(this.context)) {
                url = REST_PROD_FALLBACK_URL + url.substring(REST_PROD_URL.length());
            }
        } else if (url.startsWith(REST_PROD_FALLBACK_URL) && !SharedPreferencesHelper.isHttpFallbackUrlEnabled(this.context)) {
            url = REST_PROD_URL + url.substring(REST_PROD_FALLBACK_URL.length());
        }
        if (fallback) {
            return url;
        }
        try {
            return resolveDeepLink(url, allowApkMarketUrl, resolveEnabled);
        } catch (Exception ex) {
            Logger.debug(this.TAG, ex, "Error resolving click url", new Object[0]);
            if (ex instanceof AppOfferStartException) {
                throw ((AppOfferStartException) ex);
            }
            throw new AppOfferStartException(ex.getMessage(), 500, "Failed to resolve deep link", url);
        }
    }

    protected String resolveDeepLink(String url, boolean allowApkMarketUrl, boolean resolveEnabled) throws AppOfferStartException, IOException {
        int responseCode;
        String url2;
        int i = 0;
        URL prevUrl = null;
        while (i < 5) {
            URL prevUrl2 = new URL(prevUrl, url);
            if (i > 0 && !resolveEnabled) {
                Logger.debug(this.TAG, "Resolved our click url to: {0}", prevUrl2);
                return prevUrl2.toString();
            }
            URLConnection connection = Bee7NetworkBridge.urlOpenConnection(prevUrl2);
            if (!(connection instanceof HttpURLConnection)) {
                throw new MalformedURLException("Url is not http: " + url);
            }
            HttpURLConnection httpConnection = (HttpURLConnection) connection;
            httpConnection.setConnectTimeout(30000);
            httpConnection.setReadTimeout(30000);
            httpConnection.setInstanceFollowRedirects(false);
            httpConnection.addRequestProperty(Values.USER_AGENT, getUserAgent());
            try {
                Logger.debug(this.TAG, "Connecting to {0}...", url);
                try {
                    Bee7NetworkBridge.urlConnectionConnect(httpConnection);
                    responseCode = Bee7NetworkBridge.httpUrlConnectionGetResponseCode(httpConnection);
                } catch (IOException e) {
                    if (e.getMessage() == null || !e.getMessage().startsWith("Unknown protocol")) {
                        throw new AppOfferStartException(e.getMessage(), 0, "Error connecting to server", url);
                    }
                    responseCode = Bee7NetworkBridge.httpUrlConnectionGetResponseCode(httpConnection);
                }
                if (responseCode >= 400) {
                    throw new AppOfferStartException(Bee7NetworkBridge.httpUrlConnectionGetResponseMessage(httpConnection), responseCode, "Error on server side", url);
                }
                String nextUrl = httpConnection.getHeaderField("Location");
                Logger.debug(this.TAG, "Next URL: {0}", nextUrl);
                if (Utils.hasText(nextUrl)) {
                    String url3 = nextUrl.trim();
                    url2 = url3;
                } else {
                    if (responseCode >= 300 && responseCode < 400) {
                        throw new AppOfferStartException(Bee7NetworkBridge.httpUrlConnectionGetResponseMessage(httpConnection), responseCode, "Empty redirect URL", url);
                    }
                    Logger.debug(this.TAG, "No more redirection. Last URL: {0}", url);
                    url2 = url;
                }
                try {
                    if (url2.contains(STOP_REDIRECTING_MAGIC)) {
                        throw new IOException("Redirecting canceled");
                    }
                    try {
                        if (url2.startsWith("market://") || "play.google.com".equals(new URL(prevUrl2, url2).getHost())) {
                            Logger.debug(this.TAG, "Got known redirect URL: {0}", url2);
                            Bee7NetworkBridge.httpUrlConnectionDisconnect(httpConnection);
                            return url2;
                        }
                    } catch (Exception e2) {
                    }
                    try {
                        if (url2.startsWith("amzn://") || "www.amazon.com".equals(new URL(prevUrl2, url2).getHost())) {
                            Logger.debug(this.TAG, "Got known redirect URL: {0}", url2);
                            Bee7NetworkBridge.httpUrlConnectionDisconnect(httpConnection);
                            return url2;
                        }
                    } catch (Exception e3) {
                    }
                    if (responseCode < 300) {
                        if (allowApkMarketUrl && url2.endsWith(".apk")) {
                            Logger.debug(this.TAG, "Got known apk URL: {0}", url2);
                            String string = new URL(prevUrl2, url2).toString();
                            Bee7NetworkBridge.httpUrlConnectionDisconnect(httpConnection);
                            return string;
                        }
                        Logger.debug(this.TAG, "No more redirection for URL: {0}", url2);
                        try {
                            String string2 = new URL(prevUrl2, url2).toString();
                            Bee7NetworkBridge.httpUrlConnectionDisconnect(httpConnection);
                            return string2;
                        } catch (MalformedURLException e4) {
                            throw e4;
                        }
                    }
                    Bee7NetworkBridge.httpUrlConnectionDisconnect(httpConnection);
                    i++;
                    prevUrl = prevUrl2;
                    url = url2;
                } catch (Throwable th) {
                    th = th;
                    Bee7NetworkBridge.httpUrlConnectionDisconnect(httpConnection);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                Bee7NetworkBridge.httpUrlConnectionDisconnect(httpConnection);
                throw th;
            }
        }
        Logger.debug(this.TAG, "Max redirects {0} reached. Last URL: {1}", 5, url);
        return new URL(prevUrl, url).toString();
    }

    public Map<String, Integer> fetchServerRewards(boolean urlFallback, String storeId) throws Exception {
        return null;
    }

    public void sendQueriedAdvertisers(HashMap<String, Map<PublisherConfiguration.AdvertisersQuery.QueryAdvertiserFields, String>> advertisers, long lastConfigTimestamp, boolean urlFallback, String storeId) throws Exception {
        if (advertisers != null && !advertisers.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            for (String appId : advertisers.keySet()) {
                Map<PublisherConfiguration.AdvertisersQuery.QueryAdvertiserFields, String> fields = advertisers.get(appId);
                JSONObject jSONObject2 = new JSONObject();
                for (PublisherConfiguration.AdvertisersQuery.QueryAdvertiserFields field : fields.keySet()) {
                    try {
                        if (field == PublisherConfiguration.AdvertisersQuery.QueryAdvertiserFields.SESSIONS) {
                            String sessionsStr = fields.get(field);
                            String[] sessions = sessionsStr.split(";");
                            JSONArray sessionsJ = new JSONArray();
                            if (sessions != null) {
                                for (String session : sessions) {
                                    String[] info = session.split(",");
                                    JSONObject sessionJ = new JSONObject();
                                    sessionJ.put("startTime", Long.parseLong(info[0]));
                                    sessionJ.put("durationSecs", Long.parseLong(info[1]));
                                    sessionsJ.put(sessionJ);
                                }
                                jSONObject2.put(field.toString().toLowerCase(), sessionsJ);
                            }
                        }
                    } catch (JSONException e) {
                        Logger.debug(this.TAG, "Failed to add to JSON " + field + fields.get(field), new Object[0]);
                    }
                }
                try {
                    jSONObject.put(appId, jSONObject2);
                } catch (JSONException e2) {
                    Logger.debug(this.TAG, "Failed to pack advertiser", new Object[0]);
                }
            }
            StringBuilder sb = new StringBuilder(getRestUrl());
            sb.append("/rest/publisher/v1/advertisersQueryResults/?");
            super.addCommonParams(sb, this.advertisingId, false);
            sb.append("&lastResponseTs=").append(lastConfigTimestamp);
            if (isTestModeEnabled()) {
                sb.append("&testVendorId=" + super.getTestVendorId());
            }
            if (storeId != null && !TextUtils.isEmpty(storeId)) {
                sb.append("&storeId=").append(URLEncoder.encode(storeId, "UTF-8"));
            }
            String url = sb.toString();
            Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(url, Bee7HttpClient.HttpMethod.POST, getUserAgent());
            String jsonBody = jSONObject.toString();
            setJsonBody(request, jsonBody);
            Logger.debug(this.TAG, "Sending query advertisers to {0} with body {1}...", url, jsonBody);
            try {
                Bee7HttpClient.HttpResponse response = execute(request);
                if (response != null) {
                    Logger.debug(this.TAG, "Sent query advertisers. Response: {0}", response);
                }
            } catch (ServerNetworkingException e3) {
                if (urlFallback) {
                    throw new IOException();
                }
                Logger.debug(this.TAG, "Https exception, retrying with fallback url", new Object[0]);
                sendQueriedAdvertisers(advertisers, lastConfigTimestamp, true, storeId);
            }
        }
    }

    public void sendConversionsInfo(Collection<String> installedAdvertiserIds, String startedApp, boolean urlFallback, String storeId) throws Exception {
        if ((installedAdvertiserIds == null || installedAdvertiserIds.isEmpty()) && !Utils.hasText(startedApp)) {
            Logger.debug(this.TAG, "No conversions info provided", new Object[0]);
            return;
        }
        StringBuilder sb = new StringBuilder(getRestUrl());
        sb.append("/rest/publisher/v1/installs/?");
        super.addCommonParams(sb, this.advertisingId, false);
        if (isTestModeEnabled()) {
            sb.append("&testVendorId=" + super.getTestVendorId());
        }
        if (storeId != null && !TextUtils.isEmpty(storeId)) {
            sb.append("&storeId=" + storeId);
        }
        String url = sb.toString();
        Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(url, Bee7HttpClient.HttpMethod.POST, getUserAgent());
        JSONObject info = new JSONObject();
        if (installedAdvertiserIds != null && !installedAdvertiserIds.isEmpty()) {
            JSONArray installedAdvertisersJ = new JSONArray((Collection) installedAdvertiserIds);
            info.put(TapjoyConstants.TJC_INSTALLED, installedAdvertisersJ);
        }
        if (Utils.hasText(startedApp)) {
            JSONArray startedAdvertisersJ = new JSONArray();
            startedAdvertisersJ.put(startedApp);
            info.put(Constants.ParametersKeys.VIDEO_STATUS_STARTED, startedAdvertisersJ);
        }
        String jsonBody = info.toString();
        setJsonBody(request, jsonBody);
        Logger.debug(this.TAG, "Sending conversion to {0} with body {1}...", url, jsonBody);
        try {
            Bee7HttpClient.HttpResponse response = execute(request);
            if (response != null) {
                Logger.debug(this.TAG, "Sent conversions. Response: {0}", response);
            }
        } catch (ServerNetworkingException e) {
            if (urlFallback) {
                throw new IOException();
            }
            Logger.debug(this.TAG, "Https exception, retrying with fallback url", new Object[0]);
            sendConversionsInfo(installedAdvertiserIds, startedApp, true, storeId);
        }
    }

    public void sendAppMetricsResults(Map<String, AppMetricsHelper.Result> data, boolean urlFallback, String storeId) throws Exception {
        if (data == null || data.isEmpty()) {
            Logger.debug(this.TAG, "No AppMetrics data provided", new Object[0]);
            return;
        }
        StringBuilder sb = new StringBuilder(getRestUrl());
        sb.append("/rest/publisher/v1/appMetrics/?");
        super.addCommonParams(sb, this.advertisingId, false);
        if (isTestModeEnabled()) {
            sb.append("&testVendorId=" + super.getTestVendorId());
        }
        if (storeId != null && !TextUtils.isEmpty(storeId)) {
            sb.append("&storeId=" + storeId);
        }
        String url = sb.toString();
        Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(url, Bee7HttpClient.HttpMethod.POST, getUserAgent());
        JSONObject allMetrics = new JSONObject();
        for (Map.Entry<String, AppMetricsHelper.Result> metric : data.entrySet()) {
            if (metric != null) {
                JSONObject aMetricData = new JSONObject();
                aMetricData.put("sessionCount", metric.getValue().sessionCount);
                aMetricData.put("sessionDuration", metric.getValue().sessionDuration);
                aMetricData.put("daysAvailable", metric.getValue().daysAvailable);
                allMetrics.put(metric.getKey(), aMetricData);
            }
        }
        JSONObject dto = new JSONObject();
        dto.put("deviceAppMetrics", allMetrics);
        String jsonBody = dto.toString();
        setJsonBody(request, jsonBody);
        Logger.debug(this.TAG, "Sending AppMetrics data to {0} with body {1}...", url, jsonBody);
        try {
            Bee7HttpClient.HttpResponse response = execute(request);
            if (response != null) {
                Logger.debug(this.TAG, "Sent AppMetrics data. Response: {0}", response);
            }
        } catch (ServerNetworkingException e) {
            if (urlFallback) {
                throw new IOException();
            }
            Logger.debug(this.TAG, "Https exception, retrying with fallback url", new Object[0]);
            sendAppMetricsResults(data, true, storeId);
        }
    }

    public JSONObject fetchSvcConfig(boolean urlFallback, long lastResponseTs, String reengageData, String storeId) throws Exception {
        StringBuilder sb = new StringBuilder(getRestUrl());
        sb.append("/rest/publisher/v3/svc/?");
        super.addCommonParams(sb, this.advertisingId, false);
        sb.append("&lastResponseTs=").append(lastResponseTs);
        if (isTestModeEnabled()) {
            sb.append("&testVendorId=" + super.getTestVendorId());
        }
        if (storeId != null && !TextUtils.isEmpty(storeId)) {
            sb.append("&storeId=" + storeId);
        }
        sb.append("&ug=").append(Utils.isAppUpgraded(this.context));
        String url = sb.toString();
        Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(url, Bee7HttpClient.HttpMethod.POST, getUserAgent());
        JSONObject dataJ = null;
        if (Utils.hasText(reengageData)) {
            dataJ = new JSONObject();
            dataJ.put("reengage", new JSONObject(reengageData));
            setJsonBody(request, dataJ.toString());
        }
        Logger.debug(this.TAG, "Fetching svc configuration from {0} with body {1} ...", url, dataJ);
        try {
            Bee7HttpClient.HttpResponse response = execute(request);
            if (response == null) {
                return null;
            }
            JSONObject configJ = getJsonBody(response);
            String str = this.TAG;
            Object[] objArr = new Object[1];
            objArr[0] = configJ != null ? configJ.toString() : "";
            Logger.debug(str, "Fetched configuration. Response: {0}", objArr);
            return configJ;
        } catch (ServerNetworkingException e) {
            if (urlFallback) {
                throw new IOException();
            }
            Logger.debug(this.TAG, "Https exception, retrying with fallback url", new Object[0]);
            return fetchSvcConfig(true, lastResponseTs, reengageData, storeId);
        }
    }

    public byte[] fetchAppMetricsList(String listUrl) throws Exception {
        Logger.debug(this.TAG, "Fetching AppMetricsList from {0}...", listUrl);
        try {
            Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(listUrl, Bee7HttpClient.HttpMethod.GET, getUserAgent());
            Bee7HttpClient.HttpResponse response = execute(request);
            if (response == null) {
                return null;
            }
            Logger.debug(this.TAG, "Fetched AppMetricsList", new Object[0]);
            return response.getByteArray();
        } catch (Exception e) {
            Logger.debug(this.TAG, e, "Failed to fetch AppMetricsList", new Object[0]);
            return null;
        }
    }

    public void sendPromoImpressions(String url, JSONArray payload) {
        Bee7HttpClient.HttpRequest request;
        try {
            if (payload != null) {
                request = new Bee7HttpClient.HttpRequest(url, Bee7HttpClient.HttpMethod.POST, getUserAgent());
                setJsonBody(request, payload.toString());
            } else {
                request = new Bee7HttpClient.HttpRequest(url, Bee7HttpClient.HttpMethod.GET, getUserAgent());
            }
            Logger.debug(this.TAG, "Sending promo imps {0} with body {1} ...", url, payload);
            Bee7HttpClient.HttpResponse response = execute(request);
            Logger.debug(this.TAG, "Sent imps {0}", response);
        } catch (Exception e) {
            Logger.debug(this.TAG, e, "Exception failed to send imps", new Object[0]);
        }
    }

    void clearDeviceState(String bee7VendorKey, String bee7VendorId, boolean urlFallback, String storeId) throws IOException {
    }

    public void forceRefresheUrls() {
        super.forceRefresheUrls(REST_DEV_URL, REST_PROD_URL, REST_PROD_FALLBACK_URL, REST_DEV_FALLBACK_URL);
    }
}
