package com.outfit7.promo.news.manual;

import com.outfit7.promo.news.NewsCreativeDataParser;
import com.outfit7.promo.news.creative.PromoCreativeData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;
import org.springframework.util.Assert;

/* JADX INFO: loaded from: classes2.dex */
public class ManualNewsCreativeDataParser extends NewsCreativeDataParser {
    public static void safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(String p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
            Assert.hasText(p0, p1);
            startTimeStats.stopMeasure("Lorg/springframework/util/Assert;->hasText(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // com.outfit7.promo.news.creative.PromoCreativeDataParser
    protected PromoCreativeData createCreativeData() {
        return new ManualNewsCreativeData();
    }

    @Override // com.outfit7.promo.news.NewsCreativeDataParser, com.outfit7.promo.news.creative.PromoCreativeDataParser
    public void parseCreativeData(PromoCreativeData data, JSONObject dataJ, int position) {
        super.parseCreativeData(data, dataJ, position);
        ManualNewsCreativeData mdata = (ManualNewsCreativeData) data;
        String buttonImageUrl = dataJ.optString("btIU");
        String buttonImpressionUrl = dataJ.optString("gBIU");
        String buttonClickUrl = dataJ.optString("gBCU");
        String buttonEffect = dataJ.optString("bE");
        mdata.setButtonImageUrl(buttonImageUrl);
        mdata.setButtonImpressionUrl(buttonImpressionUrl);
        mdata.setButtonClickUrl(buttonClickUrl);
        mdata.setButtonEffect(parseButtonEffect(buttonEffect));
    }

    @Override // com.outfit7.promo.news.creative.PromoCreativeDataParser
    public void validateCreativeData(PromoCreativeData data) {
        super.validateCreativeData(data);
        ManualNewsCreativeData mdata = (ManualNewsCreativeData) data;
        safedk_Assert_hasText_e42be4b4dbee5cec1dc9f077abc3d2be(mdata.getButtonImageUrl(), "buttonImageUrl must not be empty");
    }

    public String parseButtonEffect(String effect) {
        switch (effect) {
            case "fv":
                return "flipVertical";
            case "fh":
                return "flipHorizontal";
            case "wobble":
                return "wobble";
            case "shine":
                return "shine";
            default:
                return null;
        }
    }
}
