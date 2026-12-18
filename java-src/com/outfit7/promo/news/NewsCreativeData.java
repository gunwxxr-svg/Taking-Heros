package com.outfit7.promo.news;

import com.outfit7.promo.news.creative.PromoCreativeData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class NewsCreativeData extends PromoCreativeData {
    private String advertisedAppId;
    private String buttonText;
    private NewsButtonType buttonType;
    private boolean isAdvertisedAppInstalled;
    private int newsId;
    private boolean panoramicView;

    @Override // com.outfit7.promo.news.creative.PromoCreativeData
    public JSONObject toJson() {
        JSONObject j = super.toJson();
        try {
            j.put("nwsId", this.newsId);
            j.put("btnTxt", this.buttonText);
            j.put("btnTyp", this.buttonType.toString());
            j.put("advAppId", this.advertisedAppId);
            if (this.isAdvertisedAppInstalled) {
                j.put("advAppIdInst", true);
            }
            j.put("cVM", this.panoramicView);
            return j;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.outfit7.promo.news.creative.PromoCreativeData
    public String toString() {
        return String.format("[NewsCreativeData: NewsId=%d, ButtonText=%s, ButtonType=%s, AdvertisedAppId=%s, IsAdvertisedAppInstalled=%b, PanoramicView=%b, %s]", Integer.valueOf(this.newsId), this.buttonText, this.buttonType, this.advertisedAppId, Boolean.valueOf(this.isAdvertisedAppInstalled), Boolean.valueOf(this.panoramicView), super.toString());
    }

    public void setNewsId(int newsId) {
        this.newsId = newsId;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public void setButtonText(String buttonText) {
        this.buttonText = buttonText;
    }

    public NewsButtonType getButtonType() {
        return this.buttonType;
    }

    public void setButtonType(NewsButtonType buttonType) {
        this.buttonType = buttonType;
    }

    public String getAdvertisedAppId() {
        return this.advertisedAppId;
    }

    public void setAdvertisedAppId(String advertisedAppId) {
        this.advertisedAppId = advertisedAppId;
    }

    public boolean isAdvertisedAppInstalled() {
        return this.isAdvertisedAppInstalled;
    }

    public void setIsAdvertisedAppInstalled(boolean isAdvertisedAppInstalled) {
        this.isAdvertisedAppInstalled = isAdvertisedAppInstalled;
    }

    public boolean isPanoramicView() {
        return this.panoramicView;
    }

    public void setPanoramicView(boolean panoramicView) {
        this.panoramicView = panoramicView;
    }
}
