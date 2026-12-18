package com.outfit7.promo.news.manual;

import com.outfit7.funnetworks.util.Logger;
import com.outfit7.promo.news.NewsData;
import com.outfit7.promo.news.NewsDataParser;
import com.outfit7.promo.news.NewsPrecacheStrategy;
import com.outfit7.promo.news.creative.PromoCreativeData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ManualNewsDataParser extends NewsDataParser {
    public ManualNewsShowPolicy defaultShowPolicy = ManualNewsShowPolicy.ROLL_RIGHT;

    public ManualNewsDataParser() {
        setDefaultPrecacheStrategy(NewsPrecacheStrategy.ALL_ON_OPEN);
    }

    @Override // com.outfit7.promo.news.NewsDataParser
    protected NewsData createNewsData() {
        return new ManualNewsData();
    }

    @Override // com.outfit7.promo.news.NewsDataParser
    protected void parseData(NewsData data, JSONObject dataJ, List<PromoCreativeData> creatives) {
        super.parseData(data, dataJ, creatives);
        ManualNewsData mdata = (ManualNewsData) data;
        String showPolicyS = dataJ.optString("sP");
        JSONArray placementPolicyJ = getJSONArrayFromObject(dataJ, "pP");
        List<ManualNewsPlacementPolicy> placementPolicy = parsePlacementPolicy(placementPolicyJ);
        ManualNewsShowPolicy showPolicy = parseShowPolicy(showPolicyS, this.defaultShowPolicy);
        mdata.setShowPolicy(showPolicy);
        mdata.setPlacementPolicy(placementPolicy);
    }

    protected ManualNewsShowPolicy parseShowPolicy(String policyS, ManualNewsShowPolicy defaultPolicy) {
        if (policyS != null) {
            switch (policyS) {
                case "none":
                    return ManualNewsShowPolicy.NONE;
                case "roll-right":
                    return ManualNewsShowPolicy.ROLL_RIGHT;
                default:
                    return defaultPolicy;
            }
        }
        return defaultPolicy;
    }

    protected List<ManualNewsPlacementPolicy> parsePlacementPolicy(JSONArray placementPolicyJ) {
        List<ManualNewsPlacementPolicy> res = new ArrayList<>(1);
        if (placementPolicyJ == null) {
            res.add(ManualNewsPlacementPolicy.DEFAULT);
        } else {
            for (int i = 0; i < placementPolicyJ.length(); i++) {
                try {
                    String policyS = placementPolicyJ.optString(i);
                    switch (policyS) {
                        case "default":
                            res.add(ManualNewsPlacementPolicy.DEFAULT);
                            break;
                        case "pause":
                            res.add(ManualNewsPlacementPolicy.PAUSE);
                            break;
                        case "end":
                            res.add(ManualNewsPlacementPolicy.END);
                            break;
                    }
                } catch (Exception e) {
                    Logger.debug("ManualNewsDataParser", "Failed to parse placement policy", (Throwable) e);
                }
            }
        }
        return res;
    }
}
