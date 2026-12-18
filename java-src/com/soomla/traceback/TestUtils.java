package com.soomla.traceback;

import com.soomla.traceback.i.bo;
import com.soomla.traceback.i.br;
import com.soomla.traceback.i.s;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TestUtils {
    public static JSONObject copyJSONObject(JSONObject jSONObject) {
        return br.m1009(jSONObject, false);
    }

    public static void copyJSONEntries(JSONObject jSONObject, JSONObject jSONObject2) {
        br.m1008(jSONObject, jSONObject2, false);
    }

    public static void sendErrorForIntegration(String str, String str2, String str3, Throwable th) {
        bo.m980(str, str2, str3, th, null);
    }

    public static void setTeleportUrl(String str) {
        s.m1210().m1212(str);
    }

    public static void setRemoteDbUrl(String str) {
        s.m1210().m1225(str);
    }

    public static void setTestMode(boolean z) {
        s.m1210().m1228(z);
    }
}
