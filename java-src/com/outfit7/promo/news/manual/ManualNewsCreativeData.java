package com.outfit7.promo.news.manual;

import com.outfit7.promo.news.NewsCreativeData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ManualNewsCreativeData extends NewsCreativeData {
    private String buttonClickUrl;
    private String buttonEffect;
    private String buttonImageUrl;
    private String buttonImpressionUrl;

    @Override // com.outfit7.promo.news.NewsCreativeData, com.outfit7.promo.news.creative.PromoCreativeData
    public JSONObject toJson() {
        JSONObject j = super.toJson();
        try {
            j.put("btnImgUrl", this.buttonImageUrl);
            if (this.buttonImpressionUrl != null) {
                j.put("gBIU", this.buttonImpressionUrl);
            }
            if (this.buttonClickUrl != null) {
                j.put("gBCU", this.buttonClickUrl);
            }
            if (this.buttonEffect != null) {
                j.put("bE", this.buttonEffect);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return j;
    }

    @Override // com.outfit7.promo.news.NewsCreativeData, com.outfit7.promo.news.creative.PromoCreativeData
    public String toString() {
        return String.format("[ManualNewsCreativeData: ButtonImageUrl=%s, ButtonImpressionUrl=%s, ButtonClickUrl=%s, ButtonEffect=%s, %s]", this.buttonImageUrl, this.buttonImpressionUrl, this.buttonClickUrl, this.buttonEffect, super.toString());
    }

    public String getButtonImageUrl() {
        return this.buttonImageUrl;
    }

    public void setButtonImageUrl(String buttonImageUrl) {
        this.buttonImageUrl = buttonImageUrl;
    }

    public String getButtonImpressionUrl() {
        return this.buttonImpressionUrl;
    }

    public void setButtonImpressionUrl(String buttonImpressionUrl) {
        this.buttonImpressionUrl = buttonImpressionUrl;
    }

    public String getButtonClickUrl() {
        return this.buttonClickUrl;
    }

    public void setButtonClickUrl(String buttonClickUrl) {
        this.buttonClickUrl = buttonClickUrl;
    }

    public String getButtonEffect() {
        return this.buttonEffect;
    }

    public void setButtonEffect(String buttonEffect) {
        this.buttonEffect = buttonEffect;
    }
}
