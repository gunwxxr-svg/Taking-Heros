package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import com.google.android.gms.common.stats.LoggingConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsEventDeserializer.java */
/* JADX INFO: loaded from: classes5.dex */
public class j {
    public static final String PREFIX = "adman://onEvent,";

    @Nullable
    public static v a(@NonNull ConsoleMessage consoleMessage) {
        String strMessage = consoleMessage.message();
        if (!TextUtils.isEmpty(strMessage) && d(strMessage)) {
            try {
                return b(new JSONObject(strMessage.substring(PREFIX.length())));
            } catch (JSONException e) {
                g.b(e.getMessage());
            }
        }
        return null;
    }

    private static boolean d(@NonNull String str) {
        return str.startsWith(PREFIX);
    }

    @Nullable
    private static v b(@NonNull JSONObject jSONObject) throws JSONException {
        int i = 0;
        String string = jSONObject.getString("event");
        JSONObject jSONObject2 = jSONObject.has("data") ? jSONObject.getJSONObject("data") : null;
        switch (string) {
            case "onError":
                if (jSONObject2 != null) {
                    String str = jSONObject2.has("error") ? "jsError error: " + jSONObject2.getString("error") : "jsError";
                    if (jSONObject2.has("message")) {
                        str = str + " message: " + jSONObject2.getString("message");
                    }
                    return new u(str);
                }
                return new u();
            case "onExpand":
                if (jSONObject2 != null && jSONObject2.has("width") && jSONObject2.has("height")) {
                    return new w(jSONObject2.getInt("width"), jSONObject2.getInt("height"));
                }
                return new w();
            case "onAdStart":
                if (jSONObject2 == null || !jSONObject2.has("format") || !jSONObject2.has("banners")) {
                    return null;
                }
                String string2 = jSONObject2.getString("format");
                JSONArray jSONArray = jSONObject2.getJSONArray("banners");
                int length = jSONArray.length();
                String[] strArr = new String[length];
                while (i < length) {
                    strArr[i] = jSONArray.getString(i);
                    i++;
                }
                return new t(strArr, string2);
            case "onSizeChange":
                if (jSONObject2 != null && jSONObject2.has("width") && jSONObject2.has("height")) {
                    return new y(jSONObject2.getInt("width"), jSONObject2.getInt("height"));
                }
                return null;
            case "onStat":
                if (jSONObject2 == null || !jSONObject2.has(LoggingConstants.LOG_FILE_PREFIX)) {
                    return null;
                }
                JSONArray jSONArray2 = jSONObject2.getJSONArray(LoggingConstants.LOG_FILE_PREFIX);
                int length2 = jSONArray2.length();
                ArrayList arrayList = new ArrayList();
                while (i < length2) {
                    arrayList.add(jSONArray2.getString(i));
                    i++;
                }
                return new z(arrayList, jSONObject2.has("type") ? jSONObject2.getString("type") : null);
            case "onAdClick":
                if (jSONObject2 != null && jSONObject2.has("format") && jSONObject2.has(az.b.eg)) {
                    return new s(jSONObject2.getString(az.b.eg), jSONObject2.getString("format"), jSONObject2.optString("url"));
                }
                return null;
            default:
                return new C0333r(string);
        }
    }

    private j() {
    }
}
