package com.applovin.impl.sdk;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class gc extends dz {
    private final ar a;
    private final AppLovinAdRewardListener b;
    private final Object h;
    private volatile boolean i;

    public gc(ar arVar, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinSdkImpl appLovinSdkImpl) {
        super("TaskValidateReward", appLovinSdkImpl);
        this.h = new Object();
        this.i = false;
        this.a = arVar;
        this.b = appLovinAdRewardListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (b()) {
            return;
        }
        String str = "network_timeout";
        if (i < 400 || i > 500) {
            this.b.validationRequestFailed(this.a, i);
        } else {
            this.b.userRewardRejected(this.a, new HashMap(0));
            str = "rejected";
        }
        dr.a().a(this.a, str);
    }

    private void a(String str, Map<String, String> map) {
        if (b()) {
            return;
        }
        dr drVarA = dr.a();
        drVarA.a(this.a, str);
        drVarA.a(this.a, map);
        if (str.equals("accepted")) {
            this.b.userRewardVerified(this.a, map);
            return;
        }
        if (str.equals("quota_exceeded")) {
            this.b.userOverQuota(this.a, map);
        } else if (str.equals("rejected")) {
            this.b.userRewardRejected(this.a, map);
        } else {
            this.b.validationRequestFailed(this.a, -400);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) throws JSONException {
        Map<String, String> map;
        String string;
        if (b()) {
            return;
        }
        try {
            JSONObject jSONObjectA = aj.a(jSONObject);
            aj.a(jSONObjectA, this.d);
            try {
                map = by.a((JSONObject) jSONObjectA.get("params"));
            } catch (Throwable th) {
                map = new HashMap(0);
            }
            try {
                string = jSONObjectA.getString("result");
            } catch (Throwable th2) {
                string = "network_timeout";
            }
            a(string, map);
        } catch (JSONException e) {
            this.e.e(this.c, "Unable to parse API response", e);
        }
    }

    public void a(boolean z) {
        synchronized (this.h) {
            this.i = z;
        }
    }

    boolean b() {
        boolean z;
        synchronized (this.h) {
            z = this.i;
        }
        return z;
    }

    @Override // java.lang.Runnable
    public void run() {
        String userIdentifier = this.d.getUserIdentifier();
        String strN = this.a.n();
        HashMap map = new HashMap(3);
        map.put("zone_id", this.a.t().a());
        if (AppLovinSdkUtils.isValidString(strN)) {
            map.put("clcode", strN);
        } else {
            map.put("clcode", "NO_CLCODE");
        }
        if (!TextUtils.isEmpty(userIdentifier)) {
            map.put("user_id", userIdentifier);
        }
        a("vr", new JSONObject(map), new gd(this));
    }
}
