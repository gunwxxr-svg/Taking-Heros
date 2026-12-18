package com.bee7.sdk.advertiser;

import android.content.Context;
import android.text.TextUtils;
import com.bee7.sdk.common.AbstractBackendCommunication;
import com.bee7.sdk.common.ServerNetworkingException;
import com.bee7.sdk.common.communication.Bee7HttpClient;
import com.bee7.sdk.common.communication.Bee7HttpClientException;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class AdvertiserBackendCommunication extends AbstractBackendCommunication {
    private static final String REST_DEV_FALLBACK_URL = "https://dev-proxy.bee7.com";
    private static final String REST_DEV_URL = "https://sdk-dot-advertiser-dot-appetite-v1.appspot.com";
    private static final String REST_PROD_FALLBACK_URL = "https://api-proxy.bee7.com";
    private static final String REST_PROD_URL = "https://api.bee7.com";

    /* JADX INFO: loaded from: classes4.dex */
    public static class RejectedException extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        public RejectedException() {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/advertiser/AdvertiserBackendCommunication$RejectedException;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/bee7/sdk/advertiser/AdvertiserBackendCommunication$RejectedException;-><init>()V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private RejectedException(StartTimeStats p1) {
            super("SafeDK: SDK com.bee7 has been disabled");
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/advertiser/AdvertiserBackendCommunication$RejectedException;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/advertiser/AdvertiserBackendCommunication$RejectedException;-><init>()V")) {
                return;
            }
        }
    }

    public AdvertiserBackendCommunication(Context c, String apiKey, String userAgent, boolean advertisingOptOut) {
        super(Utils.getBackendUrl(c, REST_DEV_URL, REST_PROD_URL, 1), REST_PROD_FALLBACK_URL, REST_DEV_FALLBACK_URL, apiKey, userAgent, c, advertisingOptOut);
    }

    public JSONObject fetchConfig(String advertisingId, long lastConfigTimestamp, boolean urlFallback, String storeId) throws JSONException, IOException, RejectedException {
        StringBuilder sb = new StringBuilder(getRestUrl());
        sb.append("/rest/advertiser/v1/devices/?");
        boolean transitionedToADID = super.addCommonParams(sb, advertisingId, true);
        sb.append("&lastResponseTs=").append(lastConfigTimestamp);
        if (isTestModeEnabled()) {
            sb.append("&testVendorId=" + super.getTestVendorId());
        }
        if (storeId != null && !TextUtils.isEmpty(storeId)) {
            sb.append("&storeId=").append(URLEncoder.encode(storeId, "UTF-8"));
        }
        String url = sb.toString();
        Bee7HttpClient.HttpRequest request = new Bee7HttpClient.HttpRequest(url, Bee7HttpClient.HttpMethod.POST, getUserAgent());
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Fetching configuration from {0}...", url);
        try {
            Bee7HttpClient.HttpResponse response = execute(request);
            if (response == null) {
                return null;
            }
            int responseCode = response.getStatusCode();
            if (responseCode >= 200 && responseCode < 300 && transitionedToADID) {
                super.setTransitionedToADID(true);
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Fetched configuration. Response: {0}", response);
            JSONObject configJ = getJsonBody(response);
            configJ.put("bee7LibVersion", "5.0.4");
            return configJ;
        } catch (ServerNetworkingException e) {
            if (urlFallback) {
                throw new IOException();
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Https exception, retrying with fallback url", new Object[0]);
            return fetchConfig(advertisingId, lastConfigTimestamp, true, storeId);
        } catch (Bee7HttpClientException e2) {
            if (e2.getStatusCode() == 404) {
                throw new RejectedException();
            }
            throw e2;
        }
    }
}
