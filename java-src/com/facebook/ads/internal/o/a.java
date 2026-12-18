package com.facebook.ads.internal.o;

import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static String a;
    private String b;
    private Map<String, Object> c;
    private int d;
    private String e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/o/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/o/a;-><clinit>()V");
            safedk_a_clinit_379f6646e6852763bf63ec73a2a4de2f();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/o/a;-><clinit>()V");
        }
    }

    public a(String str, Map<String, Object> map, int i, String str2) {
        this.b = str;
        this.c = map;
        this.d = i;
        this.e = str2;
    }

    public static a a(@Nullable Throwable th, @Nullable String str) {
        HashMap map = new HashMap();
        if (th != null) {
            map.put("ex", th.getClass().getSimpleName());
            map.put("ex_msg", th.getMessage());
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (str == null) {
            str = a;
        }
        return new a("error", map, iCurrentTimeMillis, str);
    }

    static void safedk_a_clinit_379f6646e6852763bf63ec73a2a4de2f() {
        a = null;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.b);
            jSONObject.put("data", new JSONObject(this.c));
            jSONObject.put("time", this.d);
            jSONObject.put("request_id", this.e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
