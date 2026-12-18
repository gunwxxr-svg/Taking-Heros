package com.adcolony.sdk;

import com.mintegral.msdk.base.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AdColonyReward {
    private int a;
    private String b;
    private String c;
    private boolean d;

    AdColonyReward(af message) {
        JSONObject jSONObjectC = message.c();
        this.a = y.c(jSONObjectC, CampaignEx.JSON_KEY_REWARD_AMOUNT);
        this.b = y.b(jSONObjectC, CampaignEx.JSON_KEY_REWARD_NAME);
        this.d = y.d(jSONObjectC, "success");
        this.c = y.b(jSONObjectC, "zone_id");
    }

    public int getRewardAmount() {
        return this.a;
    }

    public String getRewardName() {
        return this.b;
    }

    public String getZoneID() {
        return this.c;
    }

    public boolean success() {
        return this.d;
    }
}
