package com.outfit7.talkingfriends.offers;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.ironsource.sdk.constants.Constants;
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
import java.util.Map;
import java.util.TreeMap;
import org.codehaus.jackson.map.DeserializationConfig;
import org.codehaus.jackson.map.ObjectMapper;

/* JADX INFO: loaded from: classes4.dex */
public class AdwaysOffers extends OfferProvider {
    private static final String TAG = Logger.createTag(AdwaysOffers.class);
    private static final ObjectMapper mapper = safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe();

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

    public AdwaysOffers() {
        this.providerID = OffersCommon.OFFER_PROVIDER_ADWAYS;
        this.canPreload = true;
        this.hasOwnUI = true;
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void setMinPoints(int points) {
        this.minPoints = 1;
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected void getOffers(String offerID, List<OfferProvider.Offer> offers) {
    }

    private static class MediaCustom implements NonObfuscatable {
        public String aaid;
        public String appid;
        public String udid;

        private MediaCustom() {
        }
    }

    private String mediaCustom(O7AdInfo adInfo) {
        MediaCustom mc = new MediaCustom();
        if (adInfo.ID != null) {
            mc.aaid = adInfo.ID;
        } else {
            mc.udid = getUserID();
        }
        mc.appid = this.main.getPackageName();
        try {
            String json = safedk_ObjectMapper_writeValueAsString_8f4e7c3ebe769d9307f882c004652bf6(mapper, mc);
            return Base64.encodeToString(json.getBytes("UTF-8"), 11);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private String digest(O7AdInfo adInfo) {
        StringBuilder sb = new StringBuilder().append(mediaCustom(adInfo)).append(";").append(AdParams.Adways.mediaID).append(";").append(AdParams.Adways.siteKey);
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(sb.toString().getBytes());
            return Util.convToHex(md.digest());
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public boolean startUI() {
        O7AdInfo adInfo = AdManager.getAdInfo(this.main);
        if (!adInfo.canUse) {
            return false;
        }
        Map<String, String> params = new TreeMap<>();
        params.put(ApiHelperImpl.PARAM_PRELOADED_OFFERS_IDENTIFIER, mediaCustom(adInfo));
        params.put("media_id", AdParams.Adways.mediaID);
        params.put("digest", digest(adInfo));
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            sb.append(entry.getKey()).append(Constants.RequestParameters.EQUAL).append(entry.getValue()).append(Constants.RequestParameters.AMPERSAND);
        }
        sb.setLength(sb.length() - 1);
        String req = "http://appdriver.jp/3.1." + AdParams.Adways.siteID + "i?" + ((Object) sb);
        Uri uri = Uri.parse(req);
        Intent launchOffer = new Intent("android.intent.action.VIEW", uri);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.main, launchOffer);
        return true;
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public boolean usePointsDivisor() {
        return false;
    }

    static boolean isEnabled() {
        return AdParams.Adways.siteID != null;
    }
}
