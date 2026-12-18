package com.outfit7.promo.news.creative;

import com.mintegral.msdk.base.entity.CampaignEx;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PromoCreativeData {
    private String actionUrl;
    private PromoCreativeImagePosition backgroundImagePosition;
    private String backgroundImageUrl;
    private String clickUrl;
    private String id;
    private String impressionUrl;
    private PromoCreativeImagePosition overlayImagePosition;
    private String overlayImageUrl;
    private int position;
    private JSONObject rawData;
    private Date timestamp;
    private String videoUrl;

    public JSONObject toJson() {
        JSONObject j = new JSONObject();
        try {
            j.put("id", this.id);
            j.put(CampaignEx.JSON_KEY_ST_TS, this.timestamp.getTime());
            j.put("bckImgUrl", this.backgroundImageUrl);
            j.put("bckImgPos", this.backgroundImagePosition.toString());
            j.put("ovrImgUrl", this.overlayImageUrl);
            j.put("ovrImgPos", this.overlayImagePosition.toString());
            j.put("impUrl", this.impressionUrl);
            j.put("clkUrl", this.clickUrl);
            j.put("actUrl", this.actionUrl);
            j.put("pos", this.position);
            j.put("vUrl", this.videoUrl);
            return j;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public String toString() {
        return String.format("[PromoCreativeData: id=%s, position=%d, timestamp=%s, backgroundImageUrl=%s, backgroundImagePosition=%s, overlayImageUrl=%s, overlayImagePosition=%s, impressionUrl=%s, clickUrl=%s, actionUrl=%s, videoUrl=%s]", this.id, Integer.valueOf(this.position), this.timestamp.toString(), this.backgroundImageUrl, this.backgroundImagePosition, this.overlayImageUrl, this.overlayImagePosition, this.impressionUrl, this.clickUrl, this.actionUrl, this.videoUrl);
    }

    public void setRawData(JSONObject rawData) {
        this.rawData = rawData;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public void setBackgroundImageUrl(String backgroundImageUrl) {
        this.backgroundImageUrl = backgroundImageUrl;
    }

    public PromoCreativeImagePosition getBackgroundImagePosition() {
        return this.backgroundImagePosition;
    }

    public void setBackgroundImagePosition(PromoCreativeImagePosition backgroundImagePosition) {
        this.backgroundImagePosition = backgroundImagePosition;
    }

    public String getOverlayImageUrl() {
        return this.overlayImageUrl;
    }

    public void setOverlayImageUrl(String overlayImageUrl) {
        this.overlayImageUrl = overlayImageUrl;
    }

    public PromoCreativeImagePosition getOverlayImagePosition() {
        return this.overlayImagePosition;
    }

    public void setOverlayImagePosition(PromoCreativeImagePosition overlayImagePosition) {
        this.overlayImagePosition = overlayImagePosition;
    }

    public String getImpressionUrl() {
        return this.impressionUrl;
    }

    public void setImpressionUrl(String impressionUrl) {
        this.impressionUrl = impressionUrl;
    }

    public String getClickUrl() {
        return this.clickUrl;
    }

    public void setClickUrl(String clickUrl) {
        this.clickUrl = clickUrl;
    }

    public String getActionUrl() {
        return this.actionUrl;
    }

    public void setActionUrl(String actionUrl) {
        this.actionUrl = actionUrl;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }
}
