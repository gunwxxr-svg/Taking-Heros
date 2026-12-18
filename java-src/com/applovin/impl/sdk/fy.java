package com.applovin.impl.sdk;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class fy extends dz {
    private final ar a;

    public fy(ar arVar, AppLovinSdkImpl appLovinSdkImpl) {
        super("TaskReportReward", appLovinSdkImpl);
        this.a = arVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strB = dr.a().b(this.a);
        if (strB == null) {
            this.e.e("TaskReportReward", "No reward result was found for ad: " + this.a);
            return;
        }
        HashMap map = new HashMap(6);
        map.put("result", strB);
        map.put("zone_id", this.a.t().a());
        map.put("fire_percent", Integer.valueOf(this.a.ad()));
        String strN = this.a.n();
        if (!AppLovinSdkUtils.isValidString(strN)) {
            strN = "NO_CLCODE";
        }
        map.put("clcode", strN);
        String userIdentifier = this.d.getUserIdentifier();
        if (!TextUtils.isEmpty(userIdentifier)) {
            map.put("user_id", userIdentifier);
        }
        Map<String, String> mapA = dr.a().a(this.a);
        if (mapA != null) {
            map.put("params", mapA);
        }
        a("cr", new JSONObject(map), new fz(this));
    }
}
