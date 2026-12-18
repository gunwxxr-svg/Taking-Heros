package com.outfit7.promo.news;

import com.outfit7.promo.news.creative.PromoCreativeData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class NewsData {
    private List<PromoCreativeData> creatives;
    private boolean isSwipingEnabled;
    private boolean landscapeMode;
    private int maxConcurrentPrepare;
    private NewsPrecacheStrategy precacheStrategy;
    private JSONObject rawData;
    private boolean shouldCloseOnClick;
    private boolean showAdLabel;
    private boolean videoMode;

    public static String safedk_StringUtils_collectionToDelimitedString_2bb46c8952e4f54c0cc22245c92d55ea(Collection p0, String p1) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->collectionToDelimitedString(Ljava/util/Collection;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->collectionToDelimitedString(Ljava/util/Collection;Ljava/lang/String;)Ljava/lang/String;");
        String strCollectionToDelimitedString = StringUtils.collectionToDelimitedString(p0, p1);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->collectionToDelimitedString(Ljava/util/Collection;Ljava/lang/String;)Ljava/lang/String;");
        return strCollectionToDelimitedString;
    }

    public JSONObject toJson() {
        JSONObject j = new JSONObject();
        try {
            if (this.maxConcurrentPrepare != 0) {
                j.put("maxConcPrep", this.maxConcurrentPrepare);
            }
            j.put("preCachStrgy", this.precacheStrategy.toString());
            j.put("swpEnbld", this.isSwipingEnabled);
            j.put("xClkEnbld", this.shouldCloseOnClick);
            j.put("showAdLabel", this.showAdLabel);
            if (this.creatives != null) {
                JSONArray a = new JSONArray();
                for (int i = 0; i < this.creatives.size(); i++) {
                    a.put(this.creatives.get(i).toJson());
                }
                j.put("cs", a);
            }
            j.put("lM", this.landscapeMode);
            j.put("vM", this.videoMode);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return j;
    }

    public String toString() {
        return String.format("[NewsData: MaxConcurrentPrepare=%d, PrecacheStrategy=%s, IsSwipingEnabled=%b, ShouldCloseOnClick=%b, LandscapeMode=%b, VideoMode=%b, Creatives=%s]", Integer.valueOf(this.maxConcurrentPrepare), this.precacheStrategy, Boolean.valueOf(this.isSwipingEnabled), Boolean.valueOf(this.shouldCloseOnClick), Boolean.valueOf(this.landscapeMode), Boolean.valueOf(this.videoMode), safedk_StringUtils_collectionToDelimitedString_2bb46c8952e4f54c0cc22245c92d55ea(this.creatives, ","));
    }

    public void setRawData(JSONObject rawData) {
        this.rawData = rawData;
    }

    public int getMaxConcurrentPrepare() {
        return this.maxConcurrentPrepare;
    }

    public void setMaxConcurrentPrepare(int maxConcurrentPrepare) {
        this.maxConcurrentPrepare = maxConcurrentPrepare;
    }

    public NewsPrecacheStrategy getPrecacheStrategy() {
        return this.precacheStrategy;
    }

    public void setPrecacheStrategy(NewsPrecacheStrategy precacheStrategy) {
        this.precacheStrategy = precacheStrategy;
    }

    public boolean isSwipingEnabled() {
        return this.isSwipingEnabled;
    }

    public void setIsSwipingEnabled(boolean isSwipingEnabled) {
        this.isSwipingEnabled = isSwipingEnabled;
    }

    public boolean isShouldCloseOnClick() {
        return this.shouldCloseOnClick;
    }

    public void setShouldCloseOnClick(boolean shouldCloseOnClick) {
        this.shouldCloseOnClick = shouldCloseOnClick;
    }

    public List<PromoCreativeData> getCreatives() {
        return this.creatives;
    }

    public void setCreatives(List<PromoCreativeData> creatives) {
        this.creatives = creatives;
    }

    public boolean isLandscapeMode() {
        return this.landscapeMode;
    }

    public void setLandscapeMode(boolean landscapeMode) {
        this.landscapeMode = landscapeMode;
    }

    public boolean isVideoMode() {
        return this.videoMode;
    }

    public void setVideoMode(boolean videoMode) {
        this.videoMode = videoMode;
    }

    public boolean isShowAdLabel() {
        return this.showAdLabel;
    }

    public void setShowAdLabel(boolean showAdLabel) {
        this.showAdLabel = showAdLabel;
    }
}
