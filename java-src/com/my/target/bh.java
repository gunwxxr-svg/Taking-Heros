package com.my.target;

import android.graphics.Color;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class bh {
    public static int a(@NonNull JSONObject jSONObject, @NonNull String str, int i) {
        String strOptString = jSONObject.optString(str);
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                return Color.parseColor(strOptString);
            } catch (Exception e) {
                g.b("error parsing color " + strOptString);
                return i;
            }
        }
        return i;
    }
}
