package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class by {
    public static float a(JSONObject jSONObject, String str, float f, AppLovinSdk appLovinSdk) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return f;
        }
        try {
            double d = jSONObject.getDouble(str);
            return (-3.4028234663852886E38d >= d || d >= 3.4028234663852886E38d) ? f : (float) d;
        } catch (JSONException e) {
            if (appLovinSdk == null) {
                return f;
            }
            appLovinSdk.getLogger().e("JsonUtils", "Failed to retrieve float property for key = " + str);
            return f;
        }
    }

    public static int a(JSONObject jSONObject, String str, int i, AppLovinSdk appLovinSdk) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return i;
        }
        try {
            return jSONObject.getInt(str);
        } catch (JSONException e) {
            if (appLovinSdk == null) {
                return i;
            }
            appLovinSdk.getLogger().e("JsonUtils", "Failed to retrieve int property for key = " + str);
            return i;
        }
    }

    public static long a(JSONObject jSONObject, String str, long j, AppLovinSdk appLovinSdk) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return j;
        }
        try {
            return jSONObject.getLong(str);
        } catch (JSONException e) {
            if (appLovinSdk == null) {
                return j;
            }
            appLovinSdk.getLogger().e("JsonUtils", "Failed to retrieve int property for key = " + str);
            return j;
        }
    }

    public static Boolean a(JSONObject jSONObject, String str, Boolean bool, AppLovinSdk appLovinSdk) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return bool;
        }
        try {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        } catch (JSONException e) {
            if (appLovinSdk != null) {
                appLovinSdk.getLogger().w("JsonUtils", "Unable to parse boolean for key = " + str + "... Attempting to parse it as an int");
            }
            return Boolean.valueOf(a(jSONObject, str, bool.booleanValue() ? 1 : 0, appLovinSdk) > 0);
        }
    }

    private static Object a(Object obj) throws JSONException {
        if (obj == JSONObject.NULL) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return a((JSONObject) obj);
        }
        return obj instanceof JSONArray ? a((JSONArray) obj) : obj;
    }

    public static String a(JSONObject jSONObject, String str, String str2, AppLovinSdk appLovinSdk) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return str2;
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException e) {
            if (appLovinSdk == null) {
                return str2;
            }
            appLovinSdk.getLogger().e("JsonUtils", "Failed to retrieve string property for key = " + str);
            return str2;
        }
    }

    public static List a(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(a(jSONArray.get(i)));
        }
        return arrayList;
    }

    public static Map<String, String> a(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, a(jSONObject.get(next)).toString());
        }
        return map;
    }

    public static JSONArray a(JSONObject jSONObject, String str, JSONArray jSONArray, AppLovinSdk appLovinSdk) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return jSONArray;
        }
        try {
            return jSONObject.getJSONArray(str);
        } catch (JSONException e) {
            if (appLovinSdk == null) {
                return jSONArray;
            }
            appLovinSdk.getLogger().e("JsonUtils", "Failed to retrieve JSON array for key = " + str);
            return jSONArray;
        }
    }

    static JSONObject a(Map<String, ?> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public static JSONObject a(JSONArray jSONArray, int i, JSONObject jSONObject, AppLovinSdk appLovinSdk) {
        if (jSONArray == null || i >= jSONArray.length()) {
            return jSONObject;
        }
        try {
            return jSONArray.getJSONObject(i);
        } catch (JSONException e) {
            if (appLovinSdk == null) {
                return jSONObject;
            }
            appLovinSdk.getLogger().e("JsonUtils", "Failed to retrieve JSON object from array for index = " + i);
            return jSONObject;
        }
    }

    public static JSONObject a(JSONObject jSONObject, String str, JSONObject jSONObject2, AppLovinSdk appLovinSdk) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return jSONObject2;
        }
        try {
            return jSONObject.getJSONObject(str);
        } catch (JSONException e) {
            if (appLovinSdk == null) {
                return jSONObject2;
            }
            appLovinSdk.getLogger().e("JsonUtils", "Failed to retrieve JSON property for key = " + str);
            return jSONObject2;
        }
    }

    public static boolean a(JSONObject jSONObject, String str) {
        return jSONObject != null && jSONObject.has(str);
    }

    public static void b(JSONObject jSONObject, String str, long j, AppLovinSdk appLovinSdk) {
        if (jSONObject != null) {
            try {
                jSONObject.put(str, j);
            } catch (JSONException e) {
                if (appLovinSdk != null) {
                    appLovinSdk.getLogger().e("JsonUtils", "Failed to put long property for key = " + str);
                }
            }
        }
    }
}
