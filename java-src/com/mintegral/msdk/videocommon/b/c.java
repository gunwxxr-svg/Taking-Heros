package com.mintegral.msdk.videocommon.b;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Reward.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private String a;
    private int b;

    public c(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    private static c c() {
        return new c("Virtual Item", 1);
    }

    public static c a(String str) {
        c cVarC;
        try {
            com.mintegral.msdk.videocommon.e.b.a();
            com.mintegral.msdk.videocommon.e.a aVarB = com.mintegral.msdk.videocommon.e.b.b();
            if (TextUtils.isEmpty(str)) {
                cVarC = c();
            } else if (aVarB == null || aVarB.m() == null) {
                cVarC = null;
            } else {
                cVarC = aVarB.m().get(str);
            }
            if (cVarC == null) {
                try {
                    return c();
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    return cVarC;
                }
            }
            return cVarC;
        } catch (Exception e2) {
            e = e2;
            cVarC = null;
        }
    }

    public static Map<String, c> a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            try {
                HashMap map = new HashMap();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    map.put(jSONObjectOptJSONObject.optString("id"), new c(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optInt("amount")));
                }
                return map;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public final String toString() {
        return "Reward{name='" + this.a + "', amount=" + this.b + '}';
    }
}
