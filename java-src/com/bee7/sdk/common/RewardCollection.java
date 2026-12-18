package com.bee7.sdk.common;

import com.hyprmx.android.sdk.ApiHelperImpl;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class RewardCollection extends ArrayList<Reward> implements NonObfuscatable {
    public RewardCollection(Collection<Reward> collection) {
        super(collection);
    }

    public JSONObject toJson() {
        JSONObject dataJ = new JSONObject();
        try {
            JSONArray rewards = new JSONArray();
            for (Reward reward : this) {
                rewards.put(reward.toJson());
            }
            dataJ.put(ApiHelperImpl.PARAM_REWARDS, rewards);
            return dataJ;
        } catch (JSONException e) {
            throw new InternalError("Got impossible JSONException");
        }
    }
}
