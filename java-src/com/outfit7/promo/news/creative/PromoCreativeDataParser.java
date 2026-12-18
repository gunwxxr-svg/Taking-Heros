package com.outfit7.promo.news.creative;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.outfit7.promo.news.OnCreativeDataParser;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.util.Assert;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PromoCreativeDataParser {
    public PromoCreativeImagePosition defaultBackgroundImagePosition = PromoCreativeImagePosition.TOP;
    public PromoCreativeImagePosition defaultOverlayImagePosition = PromoCreativeImagePosition.TOP;
    protected final List<OnCreativeDataParser> callbacks = new ArrayList();

    public static void safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(String p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
            Assert.hasText(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public static void safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(Object p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
            Assert.notNull(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->notNull(Ljava/lang/Object;Ljava/lang/String;)V");
        }
    }

    protected abstract PromoCreativeData createCreativeData();

    public List<PromoCreativeData> parseCreativeData(JSONArray creativesJ) {
        if (creativesJ == null || creativesJ.length() == 0) {
            return null;
        }
        List<PromoCreativeData> creatives = new ArrayList<>(creativesJ.length());
        for (int i = 0; i < creativesJ.length(); i++) {
            JSONObject creativeJ = null;
            PromoCreativeData c = createCreativeData();
            try {
                creativeJ = creativesJ.getJSONObject(i);
                parseCreativeData(c, creativeJ, i + 1);
                validateCreativeData(c);
                creatives.add(c);
            } catch (Exception e) {
                callOnCreativeParseError(creativeJ, e);
            }
        }
        return creatives;
    }

    public void parseCreativeData(PromoCreativeData data, JSONObject dataJ, int position) {
        String id = dataJ.optString("id");
        long timestamp = dataJ.optLong(CampaignEx.JSON_KEY_ST_TS);
        String backImageUrl = dataJ.optString("bIU");
        String backImagePosS = dataJ.optString("bIP");
        String overImageUrl = dataJ.optString("oIU");
        String overImagePosS = dataJ.optString("oIP");
        String impressionUrl = dataJ.optString("iU");
        String clickUrl = dataJ.optString("cU");
        String actionUrl = dataJ.optString("aU");
        String videoUrl = dataJ.optString("vU", null);
        PromoCreativeImagePosition backImagePos = parseImagePosition(backImagePosS, this.defaultBackgroundImagePosition);
        PromoCreativeImagePosition overImagePos = parseImagePosition(overImagePosS, this.defaultOverlayImagePosition);
        data.setRawData(dataJ);
        data.setId(id);
        data.setPosition(position);
        if (timestamp != 0) {
            data.setTimestamp(new Date(timestamp));
        }
        data.setBackgroundImageUrl(backImageUrl);
        data.setBackgroundImagePosition(backImagePos);
        data.setOverlayImageUrl(overImageUrl);
        data.setOverlayImagePosition(overImagePos);
        data.setImpressionUrl(impressionUrl);
        data.setClickUrl(clickUrl);
        data.setActionUrl(actionUrl);
        data.setVideoUrl(videoUrl);
    }

    protected PromoCreativeImagePosition parseImagePosition(String positionS, PromoCreativeImagePosition defaultPosition) {
        if (positionS != null) {
            switch (positionS) {
                case "top":
                    return PromoCreativeImagePosition.TOP;
                case "center":
                    return PromoCreativeImagePosition.CENTER;
                case "bottom":
                    return PromoCreativeImagePosition.BOTTOM;
                default:
                    return defaultPosition;
            }
        }
        return defaultPosition;
    }

    public void validateCreativeData(PromoCreativeData data) {
        safedk_Assert_notNull_c90ae41d272afc317474ee0082127173(data.getTimestamp(), "timestamp must be defined");
        if (data.getVideoUrl() == null) {
            safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(data.getBackgroundImageUrl(), "backgroundImageUrl must not be empty");
        }
        safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(data.getId(), "id must not be empty");
        safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(data.getClickUrl(), "clickUrl must not be empty");
    }

    public void addCreativeDataParserCallback(OnCreativeDataParser callback) {
        synchronized (this.callbacks) {
            this.callbacks.add(callback);
        }
    }

    public void removeCreativeDataParserCallback(OnCreativeDataParser callback) {
        synchronized (this.callbacks) {
            this.callbacks.remove(callback);
        }
    }

    private void callOnCreativeParseError(JSONObject creativeJ, Exception e) {
        ArrayList<OnCreativeDataParser> callbacksCopy = new ArrayList<>();
        synchronized (this.callbacks) {
            callbacksCopy.addAll(this.callbacks);
        }
        for (OnCreativeDataParser callback : callbacksCopy) {
            callback.onCreativeParseError(creativeJ, e);
        }
    }
}
