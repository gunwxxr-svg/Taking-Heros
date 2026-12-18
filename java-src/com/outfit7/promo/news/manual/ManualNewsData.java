package com.outfit7.promo.news.manual;

import com.outfit7.promo.news.NewsData;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ManualNewsData extends NewsData {
    private List<ManualNewsPlacementPolicy> placementPolicy;
    private ManualNewsShowPolicy showPolicy;

    @Override // com.outfit7.promo.news.NewsData
    public JSONObject toJson() {
        JSONObject j = super.toJson();
        try {
            j.put("shwPlcy", this.showPolicy.toString());
            j.put("pP", getPlacementPolicyJSON());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return j;
    }

    @Override // com.outfit7.promo.news.NewsData
    public String toString() {
        return String.format("[ManualNewsData: ShowPolicy=%s, PlacementPolicy=%s, %s]", this.showPolicy, getPlacementPolicyJSON(), super.toString());
    }

    public ManualNewsShowPolicy getShowPolicy() {
        return this.showPolicy;
    }

    public void setShowPolicy(ManualNewsShowPolicy showPolicy) {
        this.showPolicy = showPolicy;
    }

    public List<ManualNewsPlacementPolicy> getPlacementPolicy() {
        return this.placementPolicy;
    }

    public void setPlacementPolicy(List<ManualNewsPlacementPolicy> placementPolicy) {
        this.placementPolicy = placementPolicy;
    }

    public JSONArray getPlacementPolicyJSON() {
        JSONArray policyJ = new JSONArray();
        if (this.placementPolicy != null) {
            try {
                for (ManualNewsPlacementPolicy policy : this.placementPolicy) {
                    policyJ.put(policy.toString());
                }
            } catch (Exception e) {
            }
        }
        return policyJ;
    }
}
