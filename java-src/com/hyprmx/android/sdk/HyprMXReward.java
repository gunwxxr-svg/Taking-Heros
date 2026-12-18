package com.hyprmx.android.sdk;

import com.hyprmx.android.sdk.utility.Utils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class HyprMXReward {
    final int a;
    final float b;
    final int c;
    public final String title;

    public static HyprMXReward fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        return new HyprMXReward(jSONObject.optInt("rewardId"), (float) jSONObject.optDouble("valueInDollars"), jSONObject.optInt("maxQuantity"), Utils.optString(jSONObject, "title"));
    }

    public HyprMXReward(int id, float valueInDollars, int maxQuantity, String title) {
        Utils.assertRunningOnMainThread();
        this.a = id;
        this.b = valueInDollars;
        this.c = maxQuantity;
        this.title = title;
    }

    static String a(HyprMXReward hyprMXReward) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rewardId", hyprMXReward.a);
        jSONObject.put("valueInDollars", hyprMXReward.b);
        jSONObject.put("maxQuantity", hyprMXReward.c);
        jSONObject.put("title", hyprMXReward.title);
        return jSONObject.toString();
    }
}
