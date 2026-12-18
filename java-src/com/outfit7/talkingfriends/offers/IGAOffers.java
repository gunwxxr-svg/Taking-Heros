package com.outfit7.talkingfriends.offers;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.codehaus.jackson.annotate.JsonAutoDetect;
import org.codehaus.jackson.map.DeserializationConfig;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.type.TypeReference;

/* JADX INFO: loaded from: classes.dex */
public class IGAOffers extends OfferProvider {
    private static final int PLATFORM_ID = 1;
    private static final String TAG = Logger.createTag(IGAOffers.class);
    private static final ObjectMapper mapper = safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe();
    private String puid;
    private String urlPrefix;

    /* JADX INFO: loaded from: classes4.dex */
    public static class AdParticipate implements NonObfuscatable {
        public String Identifier;
        public boolean IsTest;
        public String RedirectURL;
        public boolean Result;
        public int ResultCode;
        public String ResultMsg;
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class ConfirmInstallation implements NonObfuscatable {
        public boolean IsTest;
        public boolean Result;
        public int ResultCode;
        public String ResultMsg;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.outfit7.talkingfriends.offers.IGAOffers$2] */
    public static AnonymousClass2 safedk_IGAOffers$2_init_9b3a048f3fc99628ff26f17df295e41f(IGAOffers p0) {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lcom/outfit7/talkingfriends/offers/IGAOffers$2;-><init>(Lcom/outfit7/talkingfriends/offers/IGAOffers;)V");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lcom/outfit7/talkingfriends/offers/IGAOffers$2;-><init>(Lcom/outfit7/talkingfriends/offers/IGAOffers;)V");
        ?? r2 = new TypeReference<List<IGAOffer>>() { // from class: com.outfit7.talkingfriends.offers.IGAOffers.2
        };
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/offers/IGAOffers$2;-><init>(Lcom/outfit7/talkingfriends/offers/IGAOffers;)V");
        return r2;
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

    public static Object safedk_ObjectMapper_readValue_15ccc902b06b84c79774735b6821418d(ObjectMapper p0, String p1, Class p2) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (GetCampaignList) DexBridge.generateEmptyObject("Lcom/outfit7/talkingfriends/offers/IGAOffers$GetCampaignList;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        Object value = p0.readValue(p1, (Class<Object>) p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        return value;
    }

    public static Object safedk_ObjectMapper_readValue_349f28ed64bc81a20648f0cd51fb036b(ObjectMapper p0, String p1, Class p2) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (ConfirmInstallation) DexBridge.generateEmptyObject("Lcom/outfit7/talkingfriends/offers/IGAOffers$ConfirmInstallation;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        Object value = p0.readValue(p1, (Class<Object>) p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        return value;
    }

    public static Object safedk_ObjectMapper_readValue_57e85c55dc6ae7e434b8e633da01e084(ObjectMapper p0, String p1, Class p2) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (AdParticipate) DexBridge.generateEmptyObject("Lcom/outfit7/talkingfriends/offers/IGAOffers$AdParticipate;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        Object value = p0.readValue(p1, (Class<Object>) p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;");
        return value;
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

    public IGAOffers() {
        this.providerID = OffersCommon.OFFER_PROVIDER_IGAWORKS;
        this.canPreload = true;
        this.puid = getPUID();
        this.urlPrefix = isInTestMode() ? "http://staging.igaworks.com/AdPOPcorn/2/service/ThirdParty/ThirdPartyService.svc" : "http://live.adbrix.igaworks.com/AdPOPcorn/2/service/ThirdParty/ThirdPartyService.svc";
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0147 A[Catch: NumberFormatException -> 0x01a7, Exception -> 0x01b5, all -> 0x01ed, TryCatch #0 {NumberFormatException -> 0x01a7, blocks: (B:32:0x0135, B:34:0x0147, B:35:0x014f, B:37:0x015b), top: B:61:0x0135 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0107 A[SYNTHETIC] */
    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected void getOffers(String offerID, List<OfferProvider.Offer> offers) {
        String campaignType;
        int reward;
        O7AdInfo adInfo = AdManager.getAdInfo(this.main);
        if (adInfo.canUse) {
            try {
                int exchangeRate = getExchangeRate();
                HttpClient httpClient = new DefaultHttpClient();
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.urlPrefix).append("/GetCampaignMetaData?").append("mediakey=").append(AdParams.IGAWorks.mediaKey).append(Constants.RequestParameters.AMPERSAND).append("country=").append(AdParams.IGAWorks.country).append(Constants.RequestParameters.AMPERSAND).append("language=").append(AdParams.IGAWorks.language).append("&platform=1");
                    Logger.debug("==160==", "req = %s", (Object) sb);
                    HttpUriRequest request = new HttpGet(sb.toString());
                    HttpResponse response = httpClient.execute(request);
                    StatusLine statusLine = response.getStatusLine();
                    Logger.debug("==160==", "statusLine = %s", (Object) statusLine);
                    if (statusLine.getStatusCode() != 200) {
                        httpClient.getConnectionManager().shutdown();
                        return;
                    }
                    HttpEntity entity = response.getEntity();
                    if (entity == null) {
                        httpClient.getConnectionManager().shutdown();
                        return;
                    }
                    try {
                        String s = EntityUtils.toString(entity);
                        try {
                            Logger.debug("==160==", "s = %s", (Object) s);
                            GetCampaignList campaignList = (GetCampaignList) safedk_ObjectMapper_readValue_15ccc902b06b84c79774735b6821418d(mapper, s, GetCampaignList.class);
                            Logger.debug("==160==", " campaignList = %s", (Object) campaignList);
                            if (campaignList.CampaignInfo != null) {
                                for (GetCampaignList.CampaignInfo offer : campaignList.CampaignInfo) {
                                    if (offer.CampaignType != 0 || adInfo.ID != null) {
                                        if (1 == offer.CampaignType) {
                                            campaignType = "CPA";
                                        } else if (2 == offer.CampaignType) {
                                            campaignType = "CPR";
                                        }
                                        try {
                                            reward = Integer.parseInt(offer.RewardQuantity) * exchangeRate;
                                            if (this.exchangeRateDenominator != 0) {
                                                reward /= this.exchangeRateDenominator;
                                            }
                                            if (reward / Offers.getOffersCallback().offersPointsDivisor() > 0) {
                                                offers.add(new IGAOffer().setID(offer.CampaignKey).setPackageName(offer.PackageName).setCampaignType(campaignType).setTitle(offer.Title).setRequiredAction(offer.ActionDescription).setLink(offer.ParticipateURL).setThumb(offer.ListIcon).setPoints(reward));
                                            }
                                        } catch (NumberFormatException e) {
                                            Logger.error(TAG, "", (Throwable) e);
                                        }
                                    } else if (offer.PackageName != null && !isPackageInstalled(offer.PackageName)) {
                                        campaignType = "CPI";
                                        reward = Integer.parseInt(offer.RewardQuantity) * exchangeRate;
                                        if (this.exchangeRateDenominator != 0) {
                                            reward /= this.exchangeRateDenominator;
                                        }
                                        if (reward / Offers.getOffersCallback().offersPointsDivisor() > 0) {
                                            offers.add(new IGAOffer().setID(offer.CampaignKey).setPackageName(offer.PackageName).setCampaignType(campaignType).setTitle(offer.Title).setRequiredAction(offer.ActionDescription).setLink(offer.ParticipateURL).setThumb(offer.ListIcon).setPoints(reward));
                                        }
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
                } catch (Throwable th2) {
                    httpClient.getConnectionManager().shutdown();
                    throw th2;
                }
            } catch (Exception e3) {
                Logger.error(TAG, "", (Throwable) e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class GetCampaignList implements NonObfuscatable {
        public List<CampaignInfo> CampaignInfo;
        public boolean IsTest;
        public boolean Result;
        public int ResultCode;
        public String ResultMsg;

        public static class CampaignInfo implements NonObfuscatable {
            public String ActionDescription;
            public String CampaignDescription;
            public String CampaignKey;
            public int CampaignType;
            public String ListIcon;
            public String MainBanner;
            public String PackageName;
            public String ParticipateURL;
            public boolean Purchase;
            public String RedirectURL;
            public int RemainDay;
            public String RewardQuantity;
            public String RewardUnit;
            public String Stamp;
            public String StartDate;
            public String Title;
            public int TotalAmount;
            public int UnitPrice;

            /* JADX INFO: loaded from: classes2.dex */
            public static class Promoting implements NonObfuscatable {
                public int Platform;
                public boolean isPromotingCampaign;
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append("{").append("Description = ").append(this.ActionDescription).append(", RewardQuantity = ").append(this.RewardQuantity).append(", Package = ").append(this.PackageName).append(", CampaignType = ").append(this.CampaignType).append("}");
                return sb.toString();
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("CampaignInfo = ").append(this.CampaignInfo);
            return sb.toString();
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void checkRewards() {
        scanPendingOffers();
        super.checkRewards();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingfriends.offers.IGAOffers$1] */
    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void startOffer(final OfferProvider.Offer offer) {
        super.startOffer(offer);
        new Thread() { // from class: com.outfit7.talkingfriends.offers.IGAOffers.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                IGAOffers.this.startOffer010((IGAOffer) offer);
            }
        }.start();
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class PendingOffers implements NonObfuscatable {
        public List<IGAOffer> offers;

        private PendingOffers() {
            this.offers = new ArrayList();
        }
    }

    private synchronized void addPendingOffer(IGAOffer offer) {
        PendingOffers pendingOffers;
        Context context = AdManager.getAdManagerCallback().getActivity();
        try {
            pendingOffers = (PendingOffers) Util.JSONToObj(context, "igaoffers", PendingOffers.class);
        } catch (IOException e) {
            pendingOffers = new PendingOffers();
        }
        try {
            for (IGAOffer pendingOffer : pendingOffers.offers) {
                if (pendingOffer.packageName.equals(offer.packageName)) {
                }
            }
            Util.ObjToJSON(context, "igaoffers", pendingOffers);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
        pendingOffers.offers.add(offer);
    }

    private synchronized void scanPendingOffers() {
        Context context = AdManager.getAdManagerCallback().getActivity();
        try {
            PendingOffers pendingOffers = (PendingOffers) Util.JSONToObj(context, "igaoffers", PendingOffers.class);
            Iterator<IGAOffer> i = pendingOffers.offers.iterator();
            while (i.hasNext()) {
                IGAOffer pendingOffer = i.next();
                Logger.debug("==170==", "pendingOffer = %s", (Object) pendingOffer.packageName);
                if (isPackageInstalled(pendingOffer.packageName) && confirmInstallation(pendingOffer)) {
                    i.remove();
                    Util.ObjToJSON(context, "igaoffers", pendingOffers);
                }
            }
        } catch (IOException e) {
        }
    }

    private synchronized boolean confirmInstallation(IGAOffer offer) {
        HttpEntity entity;
        boolean z = false;
        synchronized (this) {
            try {
                HttpClient httpClient = new DefaultHttpClient();
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.urlPrefix).append("/EventCompleteJSON");
                    Logger.debug("==160==", "sb = %s", (Object) sb);
                    HttpPost request = new HttpPost(sb.toString());
                    List<NameValuePair> nameValuePairs = new ArrayList<>();
                    nameValuePairs.add(new BasicNameValuePair("mediakey", AdParams.IGAWorks.mediaKey));
                    nameValuePairs.add(new BasicNameValuePair("campaignkey", offer.id));
                    nameValuePairs.add(new BasicNameValuePair("puid", this.puid));
                    request.setEntity(new UrlEncodedFormEntity(nameValuePairs));
                    HttpResponse response = httpClient.execute(request);
                    StatusLine statusLine = response.getStatusLine();
                    Logger.debug("==160==", "statusLine = %s", (Object) statusLine);
                    if (statusLine.getStatusCode() == 200 && (entity = response.getEntity()) != null) {
                        try {
                            String s = EntityUtils.toString(entity);
                            Logger.debug("==160==", "s = %s", (Object) s);
                            ConfirmInstallation confirm = (ConfirmInstallation) safedk_ObjectMapper_readValue_349f28ed64bc81a20648f0cd51fb036b(mapper, s, ConfirmInstallation.class);
                            boolean z2 = confirm.Result;
                            entity.consumeContent();
                            httpClient.getConnectionManager().shutdown();
                            z = z2;
                        } catch (Throwable th) {
                            entity.consumeContent();
                            throw th;
                        }
                    } else {
                        httpClient.getConnectionManager().shutdown();
                    }
                } catch (Throwable th2) {
                    httpClient.getConnectionManager().shutdown();
                    throw th2;
                }
            } catch (Exception e) {
                Logger.error(TAG, "", (Throwable) e);
            }
        }
        return z;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class MediaCustom implements NonObfuscatable {
        public String aaid;
        public int amount;
        public String appid;
        public String udid;

        private MediaCustom() {
        }
    }

    private String mediaCustom(int amount, String id) {
        MediaCustom mc = new MediaCustom();
        if (id != null) {
            mc.aaid = id;
        } else {
            mc.udid = getUserID();
        }
        mc.appid = this.main.getPackageName();
        mc.amount = amount;
        try {
            String json = safedk_ObjectMapper_writeValueAsString_8f4e7c3ebe769d9307f882c004652bf6(mapper, mc);
            return Base64.encodeToString(json.getBytes("UTF-8"), 11);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized void startOffer010(IGAOffer offer) {
        HttpEntity entity;
        O7AdInfo adInfo = AdManager.getAdInfo(this.main);
        if (adInfo.canUse) {
            try {
                HttpClient httpClient = new DefaultHttpClient();
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.urlPrefix).append("/ParticipateCampaign?").append("mediakey=").append(AdParams.IGAWorks.mediaKey).append(Constants.RequestParameters.AMPERSAND).append("campaignkey=").append(offer.id).append(Constants.RequestParameters.AMPERSAND).append("mediacustom=").append(mediaCustom(offer.points / (this.exchangeRateDenominator != 0 ? 1 : getExchangeRate()), adInfo.ID));
                    if (adInfo.ID != null) {
                        sb.append(Constants.RequestParameters.AMPERSAND).append("adid=").append(adInfo.ID).append(Constants.RequestParameters.AMPERSAND).append("usn=").append(adInfo.ID);
                    } else {
                        sb.append(Constants.RequestParameters.AMPERSAND).append("puid=").append(this.puid).append(Constants.RequestParameters.AMPERSAND).append("usn=").append(getUserID());
                    }
                    sb.append("&platform=1");
                    Logger.debug("==160==", "sb = %s", (Object) sb);
                    HttpUriRequest request = new HttpGet(sb.toString());
                    HttpResponse response = httpClient.execute(request);
                    StatusLine statusLine = response.getStatusLine();
                    Logger.debug("==160==", "statusLine = %s", (Object) statusLine);
                    if (statusLine.getStatusCode() == 200 && (entity = response.getEntity()) != null) {
                        try {
                            String s = EntityUtils.toString(entity);
                            Logger.debug("==160==", "s = %s", (Object) s);
                            AdParticipate adParticipate = (AdParticipate) safedk_ObjectMapper_readValue_57e85c55dc6ae7e434b8e633da01e084(mapper, s, AdParticipate.class);
                            if (adParticipate.RedirectURL != null) {
                                Uri uri = Uri.parse(adParticipate.RedirectURL);
                                Intent launchOffer = new Intent("android.intent.action.VIEW", uri);
                                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.main, launchOffer);
                                if ("CPI".equals(offer.campaignType)) {
                                    addPendingOffer(offer);
                                }
                            }
                            entity.consumeContent();
                            httpClient.getConnectionManager().shutdown();
                        } catch (Throwable th) {
                            entity.consumeContent();
                            throw th;
                        }
                    } else {
                        httpClient.getConnectionManager().shutdown();
                    }
                } catch (Throwable th2) {
                    httpClient.getConnectionManager().shutdown();
                    throw th2;
                }
            } catch (Exception e) {
                Logger.error(TAG, "", (Throwable) e);
            }
        }
    }

    private String getPUID() {
        return getUID(getUserID());
    }

    private String getUID(String source) {
        SecretKeySpec key = new SecretKeySpec("igaworks1k0i1d4a6e2i5g0ajwyobrks".getBytes(), "AES");
        IvParameterSpec iv = new IvParameterSpec("igaworks1k0i1d4a6e2i5g0ajwyobrks".substring(0, 16).getBytes());
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(1, key, iv);
            byte[] encrypted = cipher.doFinal(source.getBytes());
            if (encrypted == null || encrypted.length == 0) {
                return null;
            }
            StringBuffer sb = new StringBuffer(encrypted.length * 2);
            for (byte b : encrypted) {
                String hexNumber = "0" + Integer.toHexString(b & 255);
                sb.append(hexNumber.substring(hexNumber.length() - 2));
            }
            return sb.toString();
        } catch (Exception e) {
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

    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.DEFAULT, getterVisibility = JsonAutoDetect.Visibility.NONE, setterVisibility = JsonAutoDetect.Visibility.NONE)
    public static class IGAOffer extends OfferProvider.Offer implements NonObfuscatable {
        public String campaignType = "CPI";
        public String id;
        public String packageName;

        /* JADX INFO: Access modifiers changed from: private */
        public IGAOffer setID(String id) {
            this.id = id;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public IGAOffer setPackageName(String packageName) {
            this.packageName = packageName;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public IGAOffer setCampaignType(String campaignType) {
            this.campaignType = campaignType;
            return this;
        }
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected List<OfferProvider.Offer> deserialise(String json) {
        try {
            return (List) safedk_ObjectMapper_readValue_e0597389a43d562f789b772e01e551d5(mapper, json, safedk_IGAOffers$2_init_9b3a048f3fc99628ff26f17df295e41f(this));
        } catch (IOException e) {
            Logger.error(TAG, "", (Throwable) e);
            return null;
        }
    }

    private int getExchangeRate() {
        int exchangeRate = AdManager.getAdManagerCallback().getExchangeRate(OffersCommon.OFFER_PROVIDER_IGAWORKS);
        if (exchangeRate <= 0) {
            return 1;
        }
        return exchangeRate;
    }
}
