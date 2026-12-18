package com.outfit7.promo.news;

import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.promo.news.creative.PromoCreativeData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NewsDataParser {
    private NewsCreativeDataParser creativeDataParser;
    private NewsPrecacheStrategy defaultPrecacheStrategy = NewsPrecacheStrategy.FIRST_THEN_ALL;
    private final List<OnNewsDataParser> callbacks = new ArrayList();

    protected abstract NewsData createNewsData();

    public NewsData parseData(JSONObject dataJ) {
        JSONArray creativesJ = RESTClient.JSONArrayOrJSONObjectToJSONArray(dataJ, "cs");
        List<PromoCreativeData> creatives = this.creativeDataParser.parseCreativeData(creativesJ);
        NewsData data = createNewsData();
        try {
            parseData(data, dataJ, creatives);
            validateData(data);
            return data;
        } catch (Exception e) {
            callOnNewsParseError(dataJ, e);
            return null;
        }
    }

    protected void parseData(NewsData data, JSONObject dataJ, List<PromoCreativeData> creatives) {
        int maxConcurrentPrepare = dataJ.optInt("mCP");
        String precacheStrategyS = dataJ.optString("pS");
        boolean swipingEnabled = !dataJ.optBoolean("sD");
        boolean shouldCloseOnClick = !dataJ.optBoolean("cOCD");
        boolean landscapeMode = dataJ.optBoolean("lM");
        boolean videoMode = parseVideoMode(creatives);
        boolean showAdLabel = dataJ.optBoolean("aL", false);
        if (maxConcurrentPrepare <= 0) {
            maxConcurrentPrepare = 2;
        }
        NewsPrecacheStrategy precacheStrategy = parsePrecacheStrategy(precacheStrategyS, this.defaultPrecacheStrategy);
        data.setRawData(dataJ);
        data.setMaxConcurrentPrepare(maxConcurrentPrepare);
        data.setPrecacheStrategy(precacheStrategy);
        data.setIsSwipingEnabled(swipingEnabled);
        data.setShouldCloseOnClick(shouldCloseOnClick);
        data.setCreatives(creatives);
        data.setLandscapeMode(landscapeMode);
        data.setVideoMode(videoMode);
        data.setShowAdLabel(showAdLabel);
    }

    protected NewsPrecacheStrategy parsePrecacheStrategy(String strategyS, NewsPrecacheStrategy defaultStrategy) {
        if (strategyS != null) {
            switch (strategyS) {
                case "none":
                    return NewsPrecacheStrategy.NONE;
                case "all-on-open":
                    return NewsPrecacheStrategy.ALL_ON_OPEN;
                case "first":
                    return NewsPrecacheStrategy.FIRST;
                case "first-then-open":
                    return NewsPrecacheStrategy.FIRST_THEN_OPEN;
                case "first-then-all":
                    return NewsPrecacheStrategy.FIRST_THEN_ALL;
                case "all":
                    return NewsPrecacheStrategy.ALL;
                default:
                    return defaultStrategy;
            }
        }
        return defaultStrategy;
    }

    public void validateData(NewsData data) {
        if (data.getCreatives() == null || data.getCreatives().isEmpty()) {
            throw new IllegalArgumentException("No promo data!");
        }
    }

    public void setDefaultPrecacheStrategy(NewsPrecacheStrategy defaultPrecacheStrategy) {
        this.defaultPrecacheStrategy = defaultPrecacheStrategy;
    }

    public void addNewsDataParserCallback(OnNewsDataParser callback) {
        synchronized (this.callbacks) {
            this.callbacks.add(callback);
        }
    }

    public void removeNewsDataParserCallback(OnNewsDataParser callback) {
        synchronized (this.callbacks) {
            this.callbacks.remove(callback);
        }
    }

    private void callOnNewsParseError(JSONObject dataJ, Exception e) {
        ArrayList<OnNewsDataParser> callbacksCopy = new ArrayList<>();
        synchronized (this.callbacks) {
            callbacksCopy.addAll(this.callbacks);
        }
        for (OnNewsDataParser callback : callbacksCopy) {
            callback.onNewsParseError(dataJ, e);
        }
    }

    public NewsCreativeDataParser getCreativeDataParser() {
        return this.creativeDataParser;
    }

    public void setCreativeDataParser(NewsCreativeDataParser creativeDataParser) {
        this.creativeDataParser = creativeDataParser;
    }

    protected JSONArray getJSONArrayFromObject(JSONObject object, String key) {
        JSONArray array = object.optJSONArray(key);
        if (array == null) {
            JSONObject tmp = object.optJSONObject(key);
            if (tmp != null) {
                JSONArray array2 = new JSONArray();
                array2.put(tmp);
                return array2;
            }
            String tmpS = object.optString(key, null);
            if (tmpS != null) {
                JSONArray array3 = new JSONArray();
                array3.put(tmpS);
                return array3;
            }
            return array;
        }
        return array;
    }

    protected boolean parseVideoMode(List<PromoCreativeData> creatives) {
        if (creatives == null || creatives.isEmpty()) {
            return false;
        }
        for (PromoCreativeData data : creatives) {
            if (data.getVideoUrl() != null) {
                return true;
            }
        }
        return false;
    }
}
