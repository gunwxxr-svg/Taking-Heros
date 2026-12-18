package com.hyprmx.android.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import com.hyprmx.android.sdk.api.data.AssetCacheEntity;
import com.hyprmx.android.sdk.api.data.OfferCacheEntity;
import com.hyprmx.android.sdk.api.data.OffersAvailableResponse;
import com.hyprmx.android.sdk.utility.FetchGAIDTask;
import com.hyprmx.android.sdk.utility.HttpRequest;
import com.hyprmx.android.sdk.utility.HyprMXConnection;
import com.hyprmx.android.sdk.utility.HyprMXErrorType;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXProperties;
import com.hyprmx.android.sdk.utility.OnOffersAvailableBaseImpl;
import com.hyprmx.android.sdk.utility.QueryStringPair;
import com.hyprmx.android.sdk.utility.Utils;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.Callback;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ApiHelperImpl implements ApiHelper {
    public static final String CLIENT_ERROR_CAPTURE_SERVER_PATH = "client_error_captures/create";
    public static final String IMPRESSION_TYPE_OFFER_IMPRESSION_ATTEMPT = "offerImpressionAttempt";
    public static final String IMPRESSION_TYPE_USER_INFO = "userInfo";
    public static final String INVENTORY_CHECK = "inventoryCheck";
    public static final String PARAM_AD_ID_OPTED_OUT = "ad_id_opted_out";
    public static final String PARAM_ANDROID_ID = "android_id";
    public static final String PARAM_BUNDLE_ID = "bundle_id";
    public static final String PARAM_CARRIER_DATA = "carrier_data";
    public static final String PARAM_CARRIER_DATA_MCC = "mobile_country_code";
    public static final String PARAM_CARRIER_DATA_MNC = "mobile_network_code";
    public static final String PARAM_CARRIER_DATA_NAME = "carrier_name";
    public static final String PARAM_CARRIER_DATA_TYPE = "cellular_radio_type";
    public static final String PARAM_CONNECTION_TYPE = "connection_type";
    public static final String PARAM_CONTEXT = "context";
    public static final String PARAM_DEVICE_MODEL = "device_model";
    public static final String PARAM_DEVICE_OS_VERSION = "device_os_version";
    public static final String PARAM_DEVICE_TYPE = "device_type";
    public static final String PARAM_DISTRIBUTORID = "distributorid";
    public static final String PARAM_GAID = "gaid";
    public static final String PARAM_IMAGE_HEIGHT = "image_height";
    public static final String PARAM_IMAGE_URL = "image_url";
    public static final String PARAM_IMAGE_WIDTH = "image_width";
    public static final String PARAM_IMAGE_X = "image_x";
    public static final String PARAM_IMAGE_Y = "image_y";
    public static final String PARAM_MSDKV = "msdkv";
    public static final String PARAM_OFFER = "offer";
    public static final String PARAM_PARTNER_CODE = "partner_code";
    public static final String PARAM_PERMISSIONS = "permissions";
    public static final String PARAM_PRELOADED_OFFERS = "preloaded_offers";
    public static final String PARAM_PRELOADED_OFFERS_ASSET_CACHING_FAILURES = "asset_caching_failures";
    public static final String PARAM_PRELOADED_OFFERS_ASSET_COMPLETE = "asset_complete";
    public static final String PARAM_PRELOADED_OFFERS_ASSET_SIZE = "asset_size";
    public static final String PARAM_PRELOADED_OFFERS_CACHED_ASSETS = "cached_assets";
    public static final String PARAM_PRELOADED_OFFERS_CACHED_ASSETS_CACHING_FAILURE = "asset_caching_failures";
    public static final String PARAM_PRELOADED_OFFERS_CACHED_ASSETS_COMPLETE = "asset_complete";
    public static final String PARAM_PRELOADED_OFFERS_CACHED_ASSETS_KEY = "asset_key";
    public static final String PARAM_PRELOADED_OFFERS_CACHED_ASSETS_SIZE = "asset_size";
    public static final String PARAM_PRELOADED_OFFERS_CACHED_ASSETS_URL = "asset_url";
    public static final String PARAM_PRELOADED_OFFERS_CLICK_THROUGH_URL = "vast_click_through";
    public static final String PARAM_PRELOADED_OFFERS_CLICK_TRACKING_URL = "vast_click_tracking";
    public static final String PARAM_PRELOADED_OFFERS_IDENTIFIER = "identifier";
    public static final String PARAM_PRELOADED_OFFERS_LAST_CACHE_DATE = "last_cache_date";
    public static final String PARAM_PRELOADED_OFFERS_LAST_PARSE_DATE = "last_parse_date";
    public static final String PARAM_PRELOADED_OFFERS_PARSED = "parsed";
    public static final String PARAM_PRELOADED_OFFERS_TAG_DOWNLOAD_FAILURES = "tag_download_failures";
    public static final String PARAM_PRELOADED_OFFERS_TAG_PARSE_FAILURES = "tag_parse_failures";
    public static final String PARAM_PRELOADED_OFFERS_VIDEO_DURATION = "dynamic_duration";
    public static final String PARAM_PRELOADED_OFFERS_VIDEO_SKIP_SECONDS = "dynamic_skip_seconds";
    public static final String PARAM_PRELOADED_OFFERS_XML_TAG = "vast_xml_data";
    public static final String PARAM_PROPERTYID = "propertyid";
    public static final String PARAM_REWARDS = "rewards";
    public static final String PARAM_REWARDS_MAX_QUANTITY = "max_quantity";
    public static final String PARAM_REWARDS_REWARD_ID = "reward_id";
    public static final String PARAM_REWARDS_TITLE = "title";
    public static final String PARAM_REWARDS_VALUE_IN_DOLLARS = "value_in_dollars";
    public static final String PARAM_REWARD_TOKEN = "reward_token";
    public static final String PARAM_SUPPORTS_MULTIWINDOW = "supports_multiwindow";
    public static final String PARAM_UID = "uid";
    public static final String PARAM_URL = "url";
    public static final String PARAM_VIEWING_ID = "viewing_id";
    public static final String PLAYER = "embedded_offers/player";
    public static final String POST_CACHE_REFRESH = "postCacheRefresh";
    public static final String POST_LAST_PROMISE_TOKEN = "last_promise_token";
    public static final String POST_VIEW_OFFER_ID_HASH = "post_view_offer_id_hash";
    public static final String POST_VIEW_RECHECK = "postViewRecheck";
    public static final String POST_VIEW_VIEWING_ID = "post_view_viewing_id";
    public static final String START = "start";
    public static final String TRACKINGS = "trackings/";
    public static final String USER_INFO_SUBMISSION = "userInfoSubmission";
    private final Handler b;
    private volatile String c;
    private volatile boolean d;
    private boolean e;
    private int f;
    private String h;
    private String g = HyprMXProperties.getBaseUrl() + CLIENT_ERROR_CAPTURE_SERVER_PATH;
    String a = HyprMXProperties.getBaseUrl() + TRACKINGS;

    public interface OnGaidFetchedListener {
        void onGaidFetched();
    }

    static /* synthetic */ boolean a(ApiHelperImpl apiHelperImpl) {
        apiHelperImpl.e = true;
        return true;
    }

    @SuppressLint({"HardwareIds"})
    ApiHelperImpl(Handler handler) {
        this.b = handler;
        String string = Settings.Secure.getString(HyprMXHelper.getContext().getContentResolver(), "android_id");
        this.h = string == null ? "" : string;
    }

    @Override // com.hyprmx.android.sdk.ApiHelper
    public void requestOffers(final Map<String, String> requestParams, final List<HyprMXReward> rewards, final String context, String offerId, String viewingId, String rewardToken, final ApiHelper.OnComplete<OffersAvailableResponse> listener, final OnOffersAvailableBaseImpl onOffersAvailableListener, final HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener) {
        Utils.assertRunningOnMainThread();
        if (offerId != null) {
            requestParams.put(POST_VIEW_OFFER_ID_HASH, offerId);
        }
        if (viewingId != null) {
            requestParams.put(POST_VIEW_VIEWING_ID, viewingId);
        }
        if (rewardToken != null) {
            requestParams.put(POST_LAST_PROMISE_TOKEN, rewardToken);
        }
        if (!this.e) {
            Context context2 = HyprMXHelper.getContext();
            final OnGaidFetchedListener onGaidFetchedListener = new OnGaidFetchedListener() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.1
                @Override // com.hyprmx.android.sdk.ApiHelperImpl.OnGaidFetchedListener
                public final void onGaidFetched() {
                    ApiHelperImpl.a(ApiHelperImpl.this);
                    ApiHelperImpl.this.a(requestParams, rewards, context, listener, onOffersAvailableListener, onCanShowAdListener);
                }
            };
            Utils.assertRunningOnMainThread();
            FetchGAIDTask fetchGAIDTask = new FetchGAIDTask(context2, new FetchGAIDTask.FetchGAIDListener() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.7
                @Override // com.hyprmx.android.sdk.utility.FetchGAIDTask.FetchGAIDListener
                public final void onResult(String googleAdsId, boolean limitAdTrackingEnabled) {
                    Utils.assertRunningOnMainThread();
                    if (googleAdsId != null) {
                        ApiHelperImpl.this.c = googleAdsId;
                        ApiHelperImpl.this.d = limitAdTrackingEnabled;
                    } else {
                        ApiHelperImpl.this.c = null;
                    }
                    onGaidFetchedListener.onGaidFetched();
                }
            });
            DependencyHolder dependencyHolderA = DependencyHolder.a();
            if (dependencyHolderA.e == null) {
                dependencyHolderA.e = Executors.newSingleThreadExecutor();
            }
            HyprMXThreadBridge.asyncTaskExecuteOnExecutor(fetchGAIDTask, dependencyHolderA.e, new Void[0]);
            return;
        }
        a(requestParams, rewards, context, listener, onOffersAvailableListener, onCanShowAdListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, String> map, List<HyprMXReward> list, String str, final ApiHelper.OnComplete<OffersAvailableResponse> onComplete, final OnOffersAvailableBaseImpl onOffersAvailableBaseImpl, final HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener) {
        Utils.assertRunningOnMainThread();
        try {
            JSONObject baseQueryJsonBodyBuilder = getBaseQueryJsonBodyBuilder();
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        baseQueryJsonBodyBuilder.put(entry.getKey(), entry.getValue());
                    }
                }
                if (list != null) {
                    JSONArray jSONArray = new JSONArray();
                    for (HyprMXReward hyprMXReward : list) {
                        JSONObject jSONObject = new JSONObject();
                        if (hyprMXReward.title != null) {
                            jSONObject.put("title", hyprMXReward.title);
                        }
                        jSONObject.put(PARAM_REWARDS_REWARD_ID, String.valueOf(hyprMXReward.a));
                        jSONObject.put(PARAM_REWARDS_VALUE_IN_DOLLARS, String.valueOf(hyprMXReward.b));
                        jSONObject.put(PARAM_REWARDS_MAX_QUANTITY, String.valueOf(hyprMXReward.c));
                        jSONArray.put(jSONObject);
                    }
                    baseQueryJsonBodyBuilder.put(PARAM_REWARDS, jSONArray);
                }
                try {
                    baseQueryJsonBodyBuilder.put(PARAM_PERMISSIONS, new JSONArray((Collection) Utils.getPermissionsListedInAndroidManifest(HyprMXHelper.getContext())));
                } catch (PackageManager.NameNotFoundException e) {
                    HyprMXLog.d("Unable to get list of permissions from Android Manifest");
                }
                a(baseQueryJsonBodyBuilder);
                if (str != null) {
                    baseQueryJsonBodyBuilder.put(PARAM_CONTEXT, str);
                }
                HyprMXLog.d("Requesting offer with: " + HyprMXProperties.getBaseUrl() + "embedded_offers/offers_available_json" + baseQueryJsonBodyBuilder.toString());
                HttpRequest.createPost(HyprMXProperties.getBaseUrl() + "embedded_offers/offers_available_json", baseQueryJsonBodyBuilder).enqueue(new Callback() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.2
                    public static String safedk_ResponseBody_string_fe33269ae07fd625aacf5c345e4ddced(ResponseBody p0) throws IOException {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/ResponseBody;->string()Ljava/lang/String;");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/ResponseBody;->string()Ljava/lang/String;");
                        String strString = p0.string();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/ResponseBody;->string()Ljava/lang/String;");
                        return strString;
                    }

                    public static ResponseBody safedk_Response_body_708483bc5944fb9604194b2b86407e17(Response p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
                        ResponseBody responseBodyBody = p0.body();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
                        return responseBodyBody;
                    }

                    public static boolean safedk_Response_isSuccessful_6fc8d56d1370403dabe22f6e910e73ae(Response p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return false;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                        boolean zIsSuccessful = p0.isSuccessful();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                        return zIsSuccessful;
                    }

                    @Override // okhttp3.hyprmx.Callback
                    public final void onFailure(Call call, final IOException error) {
                        Utils.assertRunningOnBackgroundThread();
                        HyprMXLog.e("Offers Available request failed.", error);
                        ApiHelperImpl.this.b.post(new Runnable() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.2.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                onComplete.onFailure(0, error, onOffersAvailableBaseImpl, onCanShowAdListener);
                            }
                        });
                    }

                    @Override // okhttp3.hyprmx.Callback
                    public final void onResponse(Call call, final Response response) throws IOException {
                        Utils.assertRunningOnBackgroundThread();
                        final String strSafedk_ResponseBody_string_fe33269ae07fd625aacf5c345e4ddced = safedk_ResponseBody_string_fe33269ae07fd625aacf5c345e4ddced(safedk_Response_body_708483bc5944fb9604194b2b86407e17(response));
                        if (!safedk_Response_isSuccessful_6fc8d56d1370403dabe22f6e910e73ae(response)) {
                            ApiHelperImpl.this.b.post(new Runnable() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.2.2
                                public static int safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(Response p0) {
                                    Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->code()I");
                                    if (!DexBridge.isSDKEnabled("okhttp3")) {
                                        return 0;
                                    }
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->code()I");
                                    int iCode = p0.code();
                                    startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->code()I");
                                    return iCode;
                                }

                                public static String safedk_Response_message_2dae59f4a46c3d14136fe1cbca9088a7(Response p0) {
                                    Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->message()Ljava/lang/String;");
                                    if (!DexBridge.isSDKEnabled("okhttp3")) {
                                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                                    }
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->message()Ljava/lang/String;");
                                    String strMessage = p0.message();
                                    startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->message()Ljava/lang/String;");
                                    return strMessage;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Exception exc = new Exception(safedk_Response_message_2dae59f4a46c3d14136fe1cbca9088a7(response));
                                    HyprMXLog.e("Offers Available response is NOT successful.", exc);
                                    onComplete.onFailure(safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(response), exc, onOffersAvailableBaseImpl, onCanShowAdListener);
                                }
                            });
                            return;
                        }
                        try {
                            final OffersAvailableResponse offersAvailableResponseFromJson = OffersAvailableResponse.fromJson(strSafedk_ResponseBody_string_fe33269ae07fd625aacf5c345e4ddced);
                            ApiHelperImpl.this.b.post(new Runnable() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.2.3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXLog.longDebugLog("Successfully received a response: " + strSafedk_ResponseBody_string_fe33269ae07fd625aacf5c345e4ddced);
                                    ApiHelperImpl.this.f = offersAvailableResponseFromJson.errorSeverityLevel;
                                    ApiHelperImpl.this.a = offersAvailableResponseFromJson.trackingUrl;
                                    ApiHelperImpl.this.g = offersAvailableResponseFromJson.errorReportingEndpoint;
                                    onComplete.onSuccess(offersAvailableResponseFromJson, response, onOffersAvailableBaseImpl, onCanShowAdListener);
                                }
                            });
                        } catch (JSONException e2) {
                            HyprMXLog.e(e2);
                            ApiHelperImpl.this.sendClientError(HyprMXErrorType.HYPRErrorTypeJSONParsingFailure, "There was an error parsing the JSON object", 4);
                            ApiHelperImpl.this.b.post(new Runnable() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.2.4
                                public static int safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(Response p0) {
                                    Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->code()I");
                                    if (!DexBridge.isSDKEnabled("okhttp3")) {
                                        return 0;
                                    }
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->code()I");
                                    int iCode = p0.code();
                                    startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->code()I");
                                    return iCode;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXLog.e("Offers Available response is NOT successful.", e2);
                                    onComplete.onFailure(safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(response), e2, onOffersAvailableBaseImpl, onCanShowAdListener);
                                }
                            });
                        }
                    }
                });
                return;
            }
            HyprMXLog.e("Error setting up request parameters for request");
        } catch (JSONException e2) {
            Utils.assertThisShouldNeverBeCalled(e2.getMessage());
        }
    }

    @Override // com.hyprmx.android.sdk.ApiHelper
    public void sendTrackImpression(String impressionType, String offer, String imageUrl, int width, int height, int x, int y) {
        Utils.assertRunningOnMainThread();
        try {
            JSONObject baseQueryJsonBodyBuilder = getBaseQueryJsonBodyBuilder();
            if (offer != null) {
                baseQueryJsonBodyBuilder.put(PARAM_OFFER, offer);
            }
            if (imageUrl != null) {
                baseQueryJsonBodyBuilder.put("image_url", imageUrl);
                baseQueryJsonBodyBuilder.put(PARAM_IMAGE_WIDTH, Integer.toString(width));
                baseQueryJsonBodyBuilder.put(PARAM_IMAGE_HEIGHT, Integer.toString(height));
                baseQueryJsonBodyBuilder.put(PARAM_IMAGE_X, Integer.toString(x));
                baseQueryJsonBodyBuilder.put(PARAM_IMAGE_Y, Integer.toString(y));
            }
            HttpRequest.createPost(this.a + impressionType, baseQueryJsonBodyBuilder).enqueue(new Callback() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.3
                @Override // okhttp3.hyprmx.Callback
                public final void onFailure(Call call, IOException error) {
                    HyprMXLog.e("Error sending tracking impression.", error);
                }

                @Override // okhttp3.hyprmx.Callback
                public final void onResponse(Call call, Response response) throws IOException {
                }
            });
        } catch (IllegalArgumentException | JSONException e) {
            Utils.assertThisShouldNeverBeCalled("Firing tracking url, " + this.a + ", failed with error msg - " + e.getMessage());
        }
    }

    @Override // com.hyprmx.android.sdk.ApiHelper
    public void sendTrackWebViewImpression(String url, String viewingId) {
        Utils.assertRunningOnMainThread();
        try {
            JSONObject baseQueryJsonBodyBuilder = getBaseQueryJsonBodyBuilder();
            baseQueryJsonBodyBuilder.put("url", url);
            baseQueryJsonBodyBuilder.put(PARAM_VIEWING_ID, viewingId);
            HttpRequest.createPost(HyprMXProperties.getBaseUrl() + "web_traffic_url_visits/create", baseQueryJsonBodyBuilder).enqueue(new Callback() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.4
                @Override // okhttp3.hyprmx.Callback
                public final void onFailure(Call call, IOException error) {
                    HyprMXLog.e("Error sending tracking webview impression.", error);
                }

                @Override // okhttp3.hyprmx.Callback
                public final void onResponse(Call call, Response response) throws IOException {
                    HyprMXLog.d("Successfully sent WebView impression pixel.");
                }
            });
        } catch (JSONException e) {
            Utils.assertThisShouldNeverBeCalled(e.getMessage());
        }
    }

    @Override // com.hyprmx.android.sdk.ApiHelper
    public JSONObject getPlayerRequestBody(String offerId, String transactionId, String rewardId) {
        OfferCacheEntity offerCacheEntity;
        Utils.assertRunningOnMainThread();
        try {
            HashMap<String, String> mapCloneRequiredInformation = DependencyHolder.a().a.cloneRequiredInformation();
            JSONObject baseQueryJsonBodyBuilder = getBaseQueryJsonBodyBuilder();
            if (offerId != null) {
                baseQueryJsonBodyBuilder.put(PARAM_OFFER, "video-" + offerId);
            }
            if (transactionId != null) {
                baseQueryJsonBodyBuilder.put(PARAM_PARTNER_CODE, transactionId);
            }
            if (rewardId != null) {
                baseQueryJsonBodyBuilder.put(PARAM_REWARD_TOKEN, rewardId);
            }
            Utils.assertRunningOnMainThread();
            Map<String, OfferCacheEntity> offerCacheMap = DependencyHolder.a().c.getOfferCacheMap();
            if (offerCacheMap != null && offerCacheMap.size() > 0 && offerCacheMap.containsKey(offerId) && (offerCacheEntity = offerCacheMap.get(offerId)) != null) {
                a(baseQueryJsonBodyBuilder, offerId, offerCacheEntity, false);
            }
            a(baseQueryJsonBodyBuilder, mapCloneRequiredInformation);
            return baseQueryJsonBodyBuilder;
        } catch (JSONException e) {
            Utils.assertThisShouldNeverBeCalled(e.getMessage());
            return null;
        }
    }

    @Override // com.hyprmx.android.sdk.ApiHelper
    public String getPlayerRequestBodyString(String offerId, String transactionId, String rewardId) {
        Utils.assertRunningOnMainThread();
        try {
            return TextUtils.join(Constants.RequestParameters.AMPERSAND, a((String) null, getPlayerRequestBody(offerId, transactionId, rewardId)));
        } catch (JSONException e) {
            Utils.assertThisShouldNeverBeCalled(e.getMessage());
            return null;
        }
    }

    private List<String> a(String str, Object obj) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj2 = jSONObject.get(next);
                if (str != null) {
                    next = String.format("%s[%s]", str, next);
                }
                arrayList.addAll(a(next, obj2));
            }
        } else if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.addAll(a(String.format("%s[]", str), jSONArray.get(i)));
            }
        } else {
            arrayList.add(new QueryStringPair(str, String.valueOf(obj)).getURLEncodedValueWithEncoding());
        }
        return arrayList;
    }

    public JSONObject getBaseQueryJsonBodyBuilder() throws JSONException {
        String strSubstring;
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(PARAM_DISTRIBUTORID, HyprMXHelper.getInstance().getDistributorId());
        jSONObject.put(PARAM_PROPERTYID, HyprMXHelper.getInstance().getPropertyId());
        jSONObject.put(PARAM_UID, HyprMXHelper.getInstance().getUserId());
        jSONObject.put(PARAM_MSDKV, HyprMXProperties.version);
        jSONObject.put(PARAM_DEVICE_OS_VERSION, Build.VERSION.RELEASE);
        jSONObject.put("device_type", "android");
        jSONObject.put(PARAM_DEVICE_MODEL, Build.MODEL);
        jSONObject.put("connection_type", HyprMXConnection.getInstance().getConnectionTypeForRequest(HyprMXHelper.getContext()));
        jSONObject.put("bundle_id", HyprMXHelper.getContext().getPackageName());
        jSONObject.put(PARAM_SUPPORTS_MULTIWINDOW, Utils.doesAppSupportMultiWindow(HyprMXHelper.getContext()));
        if (this.c != null) {
            jSONObject.put(PARAM_GAID, this.c);
            jSONObject.put(PARAM_AD_ID_OPTED_OUT, String.valueOf(this.d));
        } else {
            jSONObject.put("android_id", this.h);
        }
        if (DependencyHolder.a().e().getSimState() == 5) {
            String networkOperatorName = DependencyHolder.a().e().getNetworkOperatorName();
            String networkOperator = DependencyHolder.a().e().getNetworkOperator();
            if (TextUtils.isEmpty(networkOperator)) {
                strSubstring = null;
                str = null;
            } else {
                String strSubstring2 = networkOperator.substring(0, 3);
                strSubstring = networkOperator.substring(3);
                str = strSubstring2;
            }
            switch (DependencyHolder.a().e().getNetworkType()) {
                case 1:
                    str2 = "GPRS";
                    break;
                case 2:
                    str2 = "EDGE";
                    break;
                case 3:
                    str2 = "UMTS";
                    break;
                case 4:
                    str2 = "CDMA";
                    break;
                case 5:
                    str2 = "CDMA - EvDo rev. 0";
                    break;
                case 6:
                    str2 = "CDMA - EvDo rev. A";
                    break;
                case 7:
                    str2 = "CDMA - 1xRTT";
                    break;
                case 8:
                    str2 = "HSDPA";
                    break;
                case 9:
                    str2 = "HSUPA";
                    break;
                case 10:
                    str2 = "HSPA";
                    break;
                case 11:
                    str2 = "iDEN";
                    break;
                case 12:
                    str2 = "CDMA - EvDo rev. B";
                    break;
                case 13:
                    str2 = "LTE";
                    break;
                case 14:
                    str2 = "CDMA - eHRPD";
                    break;
                case 15:
                    str2 = "HSPA+";
                    break;
                default:
                    str2 = "UNKNOWN";
                    break;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("carrier_name", networkOperatorName);
            jSONObject2.put("mobile_country_code", str);
            jSONObject2.put("mobile_network_code", strSubstring);
            jSONObject2.put(PARAM_CARRIER_DATA_TYPE, str2);
            jSONObject.put(PARAM_CARRIER_DATA, jSONObject2);
        }
        return jSONObject;
    }

    @Override // com.hyprmx.android.sdk.ApiHelper
    public void sendClientError(HyprMXErrorType hyprMXErrorType, String errorMessage, int severity) {
        String str = this.g;
        String loggedMessages = HyprMXLog.getLoggedMessages();
        if (HyprMXHelper.getInstance() != null && severity >= this.f) {
            if (errorMessage == null) {
                errorMessage = "null";
            }
            try {
                JSONObject baseQueryJsonBodyBuilder = getBaseQueryJsonBodyBuilder();
                baseQueryJsonBodyBuilder.put("errorMessage", errorMessage);
                baseQueryJsonBodyBuilder.put("errorTypeKey", Integer.toString(hyprMXErrorType.ordinal()));
                baseQueryJsonBodyBuilder.put("value", loggedMessages);
                try {
                    HttpRequest.createPost(str, baseQueryJsonBodyBuilder).enqueue(new Callback() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.6
                        public static boolean safedk_Response_isSuccessful_6fc8d56d1370403dabe22f6e910e73ae(Response p0) {
                            Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                            if (!DexBridge.isSDKEnabled("okhttp3")) {
                                return false;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                            boolean zIsSuccessful = p0.isSuccessful();
                            startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                            return zIsSuccessful;
                        }

                        public static String safedk_Response_toString_90a74cceab356f9f1a93663dbb0aaf95(Response p0) {
                            Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->toString()Ljava/lang/String;");
                            if (!DexBridge.isSDKEnabled("okhttp3")) {
                                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->toString()Ljava/lang/String;");
                            String string = p0.toString();
                            startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->toString()Ljava/lang/String;");
                            return string;
                        }

                        @Override // okhttp3.hyprmx.Callback
                        public final void onFailure(Call call, IOException error) {
                            HyprMXLog.e(error.getMessage(), error);
                        }

                        @Override // okhttp3.hyprmx.Callback
                        public final void onResponse(Call call, Response response) throws IOException {
                            if (safedk_Response_isSuccessful_6fc8d56d1370403dabe22f6e910e73ae(response)) {
                                HyprMXLog.d("Successfully sent client error captures");
                            } else {
                                HyprMXLog.e("Failed to make http request. response: " + safedk_Response_toString_90a74cceab356f9f1a93663dbb0aaf95(response));
                            }
                        }
                    });
                } catch (IllegalArgumentException e) {
                    HyprMXLog.e("Error sending client error capture - " + e.getMessage());
                }
            } catch (JSONException e2) {
                Utils.assertThisShouldNeverBeCalled(e2.getMessage());
            }
        }
    }

    @Override // com.hyprmx.android.sdk.ApiHelper
    public void sendOfferCompletionRequest(String uid, String rewardToken, String token, String viewing_id, String distributorId, final ApiHelper.OnComplete<Boolean> callback) {
        if (HyprMXHelper.getInstance() != null) {
            try {
                JSONObject baseQueryJsonBodyBuilder = getBaseQueryJsonBodyBuilder();
                baseQueryJsonBodyBuilder.put(PARAM_UID, uid);
                baseQueryJsonBodyBuilder.put(PARAM_REWARD_TOKEN, rewardToken);
                baseQueryJsonBodyBuilder.put(SchemaSymbols.ATTVAL_TOKEN, token);
                baseQueryJsonBodyBuilder.put(PARAM_VIEWING_ID, viewing_id);
                baseQueryJsonBodyBuilder.put("distributorId", distributorId);
                HttpRequest.createPost(HyprMXProperties.getBaseUrl() + "/offer_completion/complete", baseQueryJsonBodyBuilder).enqueue(new Callback() { // from class: com.hyprmx.android.sdk.ApiHelperImpl.5
                    public static int safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(Response p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->code()I");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return 0;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->code()I");
                        int iCode = p0.code();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->code()I");
                        return iCode;
                    }

                    public static boolean safedk_Response_isSuccessful_6fc8d56d1370403dabe22f6e910e73ae(Response p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return false;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                        boolean zIsSuccessful = p0.isSuccessful();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                        return zIsSuccessful;
                    }

                    public static String safedk_Response_message_2dae59f4a46c3d14136fe1cbca9088a7(Response p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->message()Ljava/lang/String;");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->message()Ljava/lang/String;");
                        String strMessage = p0.message();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->message()Ljava/lang/String;");
                        return strMessage;
                    }

                    public static String safedk_Response_toString_90a74cceab356f9f1a93663dbb0aaf95(Response p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->toString()Ljava/lang/String;");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->toString()Ljava/lang/String;");
                        String string = p0.toString();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->toString()Ljava/lang/String;");
                        return string;
                    }

                    @Override // okhttp3.hyprmx.Callback
                    public final void onFailure(Call call, IOException error) {
                        HyprMXLog.e(error.getMessage(), error);
                        callback.onFailure(0, error, null, null);
                    }

                    @Override // okhttp3.hyprmx.Callback
                    public final void onResponse(Call call, Response response) throws IOException {
                        if (safedk_Response_isSuccessful_6fc8d56d1370403dabe22f6e910e73ae(response)) {
                            HyprMXLog.d("Successfully sent offer completion request");
                            if (safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(response) == 202) {
                                ApiHelperImpl.this.sendClientError(HyprMXErrorType.HYPRErrorTypePostOfferQuestionsNotSupported, "202 response from offer completion request.", 5);
                            }
                            callback.onSuccess(true, response, null, null);
                            return;
                        }
                        HyprMXLog.e("Failed to make http request. response: " + safedk_Response_toString_90a74cceab356f9f1a93663dbb0aaf95(response));
                        callback.onFailure(safedk_Response_code_dd7fc484ad3e139d9871364f439dc014(response), new Exception(safedk_Response_message_2dae59f4a46c3d14136fe1cbca9088a7(response)), null, null);
                    }
                });
            } catch (JSONException e) {
                Utils.assertThisShouldNeverBeCalled(e.getMessage());
            }
        }
    }

    private static boolean a(JSONObject jSONObject) {
        Utils.assertRunningOnMainThread();
        Map<String, OfferCacheEntity> offerCacheMap = DependencyHolder.a().c.getOfferCacheMap();
        if (offerCacheMap == null || offerCacheMap.size() <= 0) {
            return false;
        }
        for (Map.Entry<String, OfferCacheEntity> entry : offerCacheMap.entrySet()) {
            OfferCacheEntity value = entry.getValue();
            if (value != null) {
                a(jSONObject, entry.getKey(), value, true);
            }
        }
        return true;
    }

    private static void a(JSONObject jSONObject, String str, OfferCacheEntity offerCacheEntity, boolean z) {
        Utils.assertRunningOnMainThread();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(PARAM_PRELOADED_OFFERS_IDENTIFIER, str);
            jSONObject2.put(PARAM_PRELOADED_OFFERS_PARSED, Integer.toString(offerCacheEntity.parsed ? 1 : 0));
            jSONObject2.put(PARAM_PRELOADED_OFFERS_TAG_DOWNLOAD_FAILURES, Integer.toString(offerCacheEntity.tagDownloadFailures));
            if (offerCacheEntity.tagDownloadFailures == 0) {
                jSONObject2.put(PARAM_PRELOADED_OFFERS_TAG_PARSE_FAILURES, Integer.toString(offerCacheEntity.tagParseFailures));
            }
            if (offerCacheEntity.videoDuration != 0) {
                jSONObject2.put(PARAM_PRELOADED_OFFERS_VIDEO_DURATION, Long.toString(TimeUnit.MILLISECONDS.toSeconds(offerCacheEntity.videoDuration)));
            }
            if (offerCacheEntity.skipOffset != 0) {
                jSONObject2.put(PARAM_PRELOADED_OFFERS_VIDEO_SKIP_SECONDS, Long.toString(TimeUnit.MILLISECONDS.toSeconds(offerCacheEntity.skipOffset)));
            }
            if (offerCacheEntity.clickThroughUrl != null) {
                jSONObject2.put(PARAM_PRELOADED_OFFERS_CLICK_THROUGH_URL, offerCacheEntity.clickThroughUrl);
            }
            if (offerCacheEntity.vastVideoTracking != null && offerCacheEntity.vastVideoTracking.clicks != null && offerCacheEntity.vastVideoTracking.clicks.size() > 0) {
                jSONObject2.put(PARAM_PRELOADED_OFFERS_CLICK_TRACKING_URL, new JSONArray((Collection) offerCacheEntity.vastVideoTracking.clicks));
            }
            if (offerCacheEntity.vastXmlTag != null && ((z && offerCacheEntity.relayForOffersAvailable) || (!z && offerCacheEntity.relayForCatalogFrame))) {
                jSONObject2.put(PARAM_PRELOADED_OFFERS_XML_TAG, offerCacheEntity.vastXmlTag);
            }
            AssetCacheEntity assetCacheEntity = DependencyHolder.a().c.getAssetCacheMap().get(offerCacheEntity.assetKey);
            if (assetCacheEntity != null) {
                if (offerCacheEntity.parsed) {
                    jSONObject2.put(PARAM_PRELOADED_OFFERS_LAST_PARSE_DATE, offerCacheEntity.lastParseDate);
                    jSONObject2.put("asset_complete", Integer.toString(assetCacheEntity.cacheComplete ? 1 : 0));
                    jSONObject2.put("asset_caching_failures", Integer.toString(assetCacheEntity.assetCachingFailures));
                }
                if (assetCacheEntity.cacheComplete) {
                    jSONObject2.put("asset_size", Long.toString(assetCacheEntity.length));
                    jSONObject2.put(PARAM_PRELOADED_OFFERS_LAST_CACHE_DATE, assetCacheEntity.lastCacheDate);
                }
            }
            if (offerCacheEntity.reportCachedAssets) {
                JSONArray jSONArray = new JSONArray();
                for (String str2 : offerCacheEntity.assetKeys) {
                    JSONObject jSONObject3 = new JSONObject();
                    AssetCacheEntity assetCacheEntity2 = DependencyHolder.a().c.getAssetCacheMap().get(str2);
                    jSONObject3.put(PARAM_PRELOADED_OFFERS_CACHED_ASSETS_KEY, str2);
                    jSONObject3.put(PARAM_PRELOADED_OFFERS_CACHED_ASSETS_URL, assetCacheEntity2.assetUrl);
                    jSONObject3.put("asset_size", Long.toString(assetCacheEntity2.length));
                    jSONObject3.put("asset_complete", Integer.toString(assetCacheEntity2.cacheComplete ? 1 : 0));
                    jSONObject3.put("asset_caching_failures", Integer.toString(assetCacheEntity2.assetCachingFailures));
                    jSONArray.put(jSONObject3);
                }
                jSONObject2.put(PARAM_PRELOADED_OFFERS_CACHED_ASSETS, jSONArray);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(PARAM_PRELOADED_OFFERS);
            JSONArray jSONArray2 = jSONArrayOptJSONArray;
            if (jSONArrayOptJSONArray == null) {
                jSONArray2 = new JSONArray();
            }
            jSONArray2.put(jSONObject2);
            jSONObject.put(PARAM_PRELOADED_OFFERS, jSONArray2);
        } catch (JSONException e) {
            Utils.assertThisShouldNeverBeCalled(e.getMessage());
        }
    }

    private static void a(JSONObject jSONObject, Map<String, String> map) throws JSONException {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
    }
}
