package com.outfit7.ads.nativeads;

import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.repackaged.com.google.gson.JsonObject;

/* JADX INFO: loaded from: classes4.dex */
public class GameAdsInfo {
    private static final String TAG = Logger.createTag(GameAdsInfo.class);
    public String backgroundUrl;
    public String btnText;
    public String btnTextColor;
    public String btnTextSize;
    public String desc;
    public String descColor;
    public String descSize;
    private String error;
    public String height;
    public String iconUrl;
    public String iconWidth;
    public String id;
    public String logoUrl;
    public String title;
    public String titleColor;
    public String titleSize;
    public String type;
    public String width;

    public String getError() {
        return this.error;
    }

    public GameAdsInfo() {
        this.error = "";
        this.id = "";
        this.type = "";
        this.width = "800";
        this.height = "160";
        this.iconUrl = "";
        this.iconWidth = Constants.ErrorCodes.GET_APPS_INSTALL_TIME;
        this.logoUrl = "";
        this.backgroundUrl = "";
        this.btnText = "";
        this.btnTextSize = "30";
        this.btnTextColor = "#FFFFFF";
        this.title = "";
        this.titleColor = "#2F2F2F";
        this.titleSize = "42";
        this.desc = "";
        this.descColor = "#8F8F8F";
        this.descSize = "36";
    }

    public GameAdsInfo(String error) {
        this.error = "";
        this.id = "";
        this.type = "";
        this.width = "800";
        this.height = "160";
        this.iconUrl = "";
        this.iconWidth = Constants.ErrorCodes.GET_APPS_INSTALL_TIME;
        this.logoUrl = "";
        this.backgroundUrl = "";
        this.btnText = "";
        this.btnTextSize = "30";
        this.btnTextColor = "#FFFFFF";
        this.title = "";
        this.titleColor = "#2F2F2F";
        this.titleSize = "42";
        this.desc = "";
        this.descColor = "#8F8F8F";
        this.descSize = "36";
        this.error = error;
    }

    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        sizeCheck();
        json.addProperty("placeholder_id", this.id);
        json.addProperty("type", this.type);
        json.addProperty("width", this.width);
        json.addProperty("height", this.height);
        json.addProperty(CampaignEx.JSON_KEY_ICON_URL, this.iconUrl);
        json.addProperty("logo_url", this.logoUrl);
        json.addProperty("background_url", this.backgroundUrl);
        json.addProperty("btn_text", this.btnText);
        json.addProperty("btn_text_size", this.btnTextSize);
        json.addProperty("btn_text_color", this.btnTextColor);
        json.addProperty("title", this.title);
        json.addProperty("title_color", this.titleColor);
        json.addProperty("title_size", this.titleSize);
        json.addProperty(CampaignEx.JSON_KEY_DESC, this.desc);
        json.addProperty("desc_color", this.descColor);
        json.addProperty("desc_size", this.descSize);
        json.addProperty("icon_width", this.iconWidth);
        return json;
    }

    private void sizeCheck() {
        try {
            if (Integer.valueOf(this.iconWidth).intValue() > Integer.valueOf(this.height).intValue()) {
                this.iconWidth = this.height;
            }
            if (Integer.valueOf(this.titleSize).intValue() > Integer.valueOf(this.iconWidth).intValue()) {
                this.titleSize = this.iconWidth;
            }
            if (Integer.valueOf(this.descSize).intValue() > Integer.valueOf(this.titleSize).intValue()) {
                this.descSize = this.titleSize;
            }
            if (Integer.valueOf(this.btnTextSize).intValue() > Integer.valueOf(this.descSize).intValue()) {
                this.btnTextSize = this.descSize;
            }
        } catch (NumberFormatException exception) {
            Logger.error(TAG, "Exception throw in Size Check: %s", (Throwable) exception);
        }
    }
}
