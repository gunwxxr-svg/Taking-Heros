package com.outfit7.talkingfriends.offers;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.O7AdInfo;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.util.EntityUtils;
import org.codehaus.jackson.annotate.JsonAutoDetect;
import org.codehaus.jackson.map.DeserializationConfig;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.type.TypeReference;

/* JADX INFO: loaded from: classes2.dex */
public class TNKOffers extends OfferProvider {
    private static final String TAG = Logger.createTag(TNKOffers.class);
    private static final ObjectMapper mapper = safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe();
    private String puid;
    private String urlPrefix;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static ObjectMapper safedk_ObjectMapper_configure_46bb3d9a2cec5bdb8d7371d5fba4082e(ObjectMapper p0, DeserializationConfig.Feature p1, boolean p2) {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->configure(Lorg/codehaus/jackson/map/DeserializationConfig$Feature;Z)Lorg/codehaus/jackson/map/ObjectMapper;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (ObjectMapper) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/ObjectMapper;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->configure(Lorg/codehaus/jackson/map/DeserializationConfig$Feature;Z)Lorg/codehaus/jackson/map/ObjectMapper;");
        ObjectMapper objectMapperConfigure = p0.configure(p1, p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->configure(Lorg/codehaus/jackson/map/DeserializationConfig$Feature;Z)Lorg/codehaus/jackson/map/ObjectMapper;");
        return objectMapperConfigure;
    }

    public static ObjectMapper safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe() {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        ObjectMapper objectMapper = new ObjectMapper();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        return objectMapper;
    }

    public static Object safedk_ObjectMapper_readValue_e0597389a43d562f789b772e01e551d5(ObjectMapper p0, String p1, TypeReference p2) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Lorg/codehaus/jackson/type/TypeReference;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Lorg/codehaus/jackson/type/TypeReference;)Ljava/lang/Object;");
        Object value = p0.readValue(p1, p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Lorg/codehaus/jackson/type/TypeReference;)Ljava/lang/Object;");
        return value;
    }

    public static Object safedk_ObjectMapper_readValue_ebe75fccdfa6c41894dec514dca112f3(ObjectMapper p0, String p1, Class p2) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (O7Payload) DexBridge.generateEmptyObject("Lcom/outfit7/talkingfriends/offers/TNKOffers$O7Payload;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        Object value = p0.readValue(p1, (Class<Object>) p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        return value;
    }

    public static String safedk_ObjectMapper_writeValueAsString_8f4e7c3ebe769d9307f882c004652bf6(ObjectMapper p0, Object p1) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->writeValueAsString(Ljava/lang/Object;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->writeValueAsString(Ljava/lang/Object;)Ljava/lang/String;");
        String strWriteValueAsString = p0.writeValueAsString(p1);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->writeValueAsString(Ljava/lang/Object;)Ljava/lang/String;");
        return strWriteValueAsString;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.outfit7.talkingfriends.offers.TNKOffers$2] */
    public static AnonymousClass2 safedk_TNKOffers$2_init_bcd6aceefb6a0d7f0d75a698df5ed6ed(TNKOffers p0) {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lcom/outfit7/talkingfriends/offers/TNKOffers$2;-><init>(Lcom/outfit7/talkingfriends/offers/TNKOffers;)V");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lcom/outfit7/talkingfriends/offers/TNKOffers$2;-><init>(Lcom/outfit7/talkingfriends/offers/TNKOffers;)V");
        ?? r2 = new TypeReference<List<TNKOffer>>() { // from class: com.outfit7.talkingfriends.offers.TNKOffers.2
        };
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/offers/TNKOffers$2;-><init>(Lcom/outfit7/talkingfriends/offers/TNKOffers;)V");
        return r2;
    }

    public static DeserializationConfig.Feature safedk_getSField_DeserializationConfig$Feature_ACCEPT_SINGLE_VALUE_AS_ARRAY_75cd29d0b9b555b3794898b36032e03e() {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: SField> Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->ACCEPT_SINGLE_VALUE_AS_ARRAY:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (DeserializationConfig.Feature) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->ACCEPT_SINGLE_VALUE_AS_ARRAY:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        DeserializationConfig.Feature feature = DeserializationConfig.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY;
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->ACCEPT_SINGLE_VALUE_AS_ARRAY:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        return feature;
    }

    public static DeserializationConfig.Feature safedk_getSField_DeserializationConfig$Feature_AUTO_DETECT_SETTERS_be7567524cf7c2612c46687aca90bb0c() {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: SField> Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->AUTO_DETECT_SETTERS:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (DeserializationConfig.Feature) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->AUTO_DETECT_SETTERS:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        DeserializationConfig.Feature feature = DeserializationConfig.Feature.AUTO_DETECT_SETTERS;
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->AUTO_DETECT_SETTERS:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        return feature;
    }

    public static DeserializationConfig.Feature safedk_getSField_DeserializationConfig$Feature_FAIL_ON_UNKNOWN_PROPERTIES_90baf1fed2b8acd407ddf190cf8e270b() {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: SField> Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->FAIL_ON_UNKNOWN_PROPERTIES:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (DeserializationConfig.Feature) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->FAIL_ON_UNKNOWN_PROPERTIES:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        DeserializationConfig.Feature feature = DeserializationConfig.Feature.FAIL_ON_UNKNOWN_PROPERTIES;
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/DeserializationConfig$Feature;->FAIL_ON_UNKNOWN_PROPERTIES:Lorg/codehaus/jackson/map/DeserializationConfig$Feature;");
        return feature;
    }

    static {
        safedk_ObjectMapper_configure_46bb3d9a2cec5bdb8d7371d5fba4082e(mapper, safedk_getSField_DeserializationConfig$Feature_FAIL_ON_UNKNOWN_PROPERTIES_90baf1fed2b8acd407ddf190cf8e270b(), false);
        safedk_ObjectMapper_configure_46bb3d9a2cec5bdb8d7371d5fba4082e(mapper, safedk_getSField_DeserializationConfig$Feature_ACCEPT_SINGLE_VALUE_AS_ARRAY_75cd29d0b9b555b3794898b36032e03e(), true);
        safedk_ObjectMapper_configure_46bb3d9a2cec5bdb8d7371d5fba4082e(mapper, safedk_getSField_DeserializationConfig$Feature_AUTO_DETECT_SETTERS_be7567524cf7c2612c46687aca90bb0c(), false);
    }

    public TNKOffers() {
        this.providerID = OffersCommon.OFFER_PROVIDER_TNKFACTORY;
        this.canPreload = true;
    }

    private static class O7Payload implements NonObfuscatable {
        public List<TNKPayload> list;

        /* JADX INFO: loaded from: classes3.dex */
        public static class TNKPayload implements NonObfuscatable {
            public String actn_desc;
            public String actn_id;
            public String app_id;
            public String app_nm;
            public String app_pkg;
            public int app_rate;
            public String bid_amt;
            public String corp_desc;
            public String free_yn;
            public String os_type;
            public int pnt_amt;
            public String pnt_unit;
        }

        private O7Payload() {
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected void getOffers(String offerID, List<OfferProvider.Offer> offers) {
        int reward;
        O7AdInfo adInfo = AdManager.getAdInfo(this.main);
        if (!adInfo.canUse) {
            return;
        }
        try {
            HttpClient httpClient = new DefaultHttpClient();
            try {
                FunNetworks.getProperAuthorityURI(this.main);
                Uri.Builder uriBuilder = new Uri.Builder();
                uriBuilder.scheme("https");
                uriBuilder.authority(FunNetworks.getProperAuthorityURI(this.main));
                uriBuilder.path("rest/talkingFriends/v2/offers/tnkfactory/offers");
                Map<String, String> params = new TreeMap<>();
                if (adInfo.ID != null) {
                    params.put("adid", adInfo.ID);
                } else {
                    params.put(ApiHelperImpl.PARAM_UID, getUserID());
                }
                params.put("appId", isInTestMode() ? AdParams.TNKFactory.testAppPackage : this.main.getPackageName());
                params.put("lc", "" + Locale.getDefault().getLanguage());
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<String, String> entry : params.entrySet()) {
                    sb.append(entry.getKey()).append(Constants.RequestParameters.EQUAL).append(entry.getValue()).append(Constants.RequestParameters.AMPERSAND);
                    uriBuilder.appendQueryParameter(entry.getKey(), entry.getValue());
                }
                sb.append(OfferProvider.BACKEND_SIGNATURE_KEY);
                try {
                    MessageDigest md = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
                    md.update(sb.toString().getBytes());
                    uriBuilder.appendQueryParameter("s", Util.convToHex(md.digest()));
                } catch (NoSuchAlgorithmException e) {
                    Logger.error(TAG, "", (Throwable) e);
                }
                Uri uri = uriBuilder.build();
                Logger.debug("==180==", "url = %s", (Object) uri);
                HttpUriRequest request = new HttpGet(uri.toString());
                try {
                    HttpResponse response = httpClient.execute(request);
                    StatusLine statusLine = response.getStatusLine();
                    Logger.debug("==180==", "statusLine = %s", (Object) statusLine);
                    if (statusLine.getStatusCode() != 200) {
                        Logger.error("==180==", "status code is not 200, returning");
                        httpClient.getConnectionManager().shutdown();
                        return;
                    }
                    HttpEntity entity = response.getEntity();
                    if (entity == null) {
                        httpClient.getConnectionManager().shutdown();
                        return;
                    }
                    try {
                        String s = EntityUtils.toString(entity, "UTF-8");
                        Logger.debug("==180==", "s = %s", (Object) s);
                        try {
                            O7Payload campaignList = (O7Payload) safedk_ObjectMapper_readValue_ebe75fccdfa6c41894dec514dca112f3(mapper, s, O7Payload.class);
                            if (campaignList.list != null) {
                                for (O7Payload.TNKPayload offer : campaignList.list) {
                                    if ("A".equals(offer.os_type) && offer.app_pkg != null && offer.app_rate <= 12 && !isPackageInstalled(offer.app_pkg) && (reward = offer.pnt_amt) > 0) {
                                        offers.add(new TNKOffer().setAppID(offer.app_id).setPackageName(offer.app_pkg).setTitle(offer.corp_desc).setRequiredAction(offer.actn_desc).setThumb("http://api2.tnkfactory.com/tnk/ad.icon.main?app_id=" + offer.app_id).setPoints(reward));
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            Logger.error(TAG, "", (Throwable) e2);
                        }
                        entity.consumeContent();
                        httpClient.getConnectionManager().shutdown();
                    } catch (Throwable th) {
                        entity.consumeContent();
                        throw th;
                    }
                } catch (IOException e3) {
                    Logger.error(TAG, "", (Throwable) e3);
                }
            } catch (Throwable th2) {
                httpClient.getConnectionManager().shutdown();
                throw th2;
            }
        } catch (Exception e4) {
            Logger.error(TAG, "", (Throwable) e4);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingfriends.offers.TNKOffers$1] */
    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void startOffer(final OfferProvider.Offer offer) {
        new Thread() { // from class: com.outfit7.talkingfriends.offers.TNKOffers.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                TNKOffers.this.startOffer010((TNKOffer) offer);
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startOffer010(TNKOffer offer) {
        O7AdInfo adInfo = AdManager.getAdInfo(this.main);
        if (adInfo.canUse) {
            super.startOffer(offer);
            try {
                Uri.Builder uriBuilder = new Uri.Builder();
                uriBuilder.scheme("https");
                uriBuilder.authority("api2.tnkfactory.com");
                uriBuilder.path("tnk/ad.click.main");
                uriBuilder.appendQueryParameter("pid", isInTestMode() ? AdParams.TNKFactory.testPid : AdParams.TNKFactory.pid);
                if (adInfo.ID != null) {
                    uriBuilder.appendQueryParameter("adid", adInfo.ID);
                    uriBuilder.appendQueryParameter("md_user_nm", adInfo.ID);
                } else {
                    uriBuilder.appendQueryParameter(ApiHelperImpl.PARAM_UID, getUserID());
                    uriBuilder.appendQueryParameter("md_user_nm", getUserID());
                }
                uriBuilder.appendQueryParameter("app_id", offer.appid);
                uriBuilder.appendQueryParameter("ext_data", isInTestMode() ? AdParams.TNKFactory.testAppPackage : this.main.getPackageName());
                Uri uri = uriBuilder.build();
                Logger.debug("==180==", "url = %s", (Object) uri);
                Intent launchOffer = new Intent("android.intent.action.VIEW", uri);
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.main, launchOffer);
            } catch (Exception e) {
                Logger.error(TAG, "", (Throwable) e);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.DEFAULT, getterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
    public static class TNKOffer extends OfferProvider.Offer implements NonObfuscatable {
        public String appid;
        public String packageName;

        /* JADX INFO: Access modifiers changed from: private */
        public TNKOffer setAppID(String id) {
            this.appid = id;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public TNKOffer setPackageName(String packageName) {
            this.packageName = packageName;
            return this;
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected List<OfferProvider.Offer> deserialise(String json) {
        try {
            return (List) safedk_ObjectMapper_readValue_e0597389a43d562f789b772e01e551d5(mapper, json, safedk_TNKOffers$2_init_bcd6aceefb6a0d7f0d75a698df5ed6ed(this));
        } catch (IOException e) {
            Logger.error(TAG, "", (Throwable) e);
            return null;
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected String serialise(List<OfferProvider.Offer> offers) {
        try {
            return safedk_ObjectMapper_writeValueAsString_8f4e7c3ebe769d9307f882c004652bf6(mapper, offers);
        } catch (IOException e) {
            Logger.error(TAG, "", (Throwable) e);
            return null;
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public boolean usePointsDivisor() {
        return false;
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected int getPoints() {
        return !isInTestMode() ? super.getPoints() : getO7Points(getProviderID(), getUserID(), AdParams.TNKFactory.testAppPackage);
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void spendPoints(int points) {
        if (!isInTestMode()) {
            super.spendPoints(points);
        }
        clearCache();
        spendO7Points(points, getProviderID(), getUserID(), AdParams.TNKFactory.testAppPackage);
    }
}
