package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.ak;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdResponseParser.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d<T extends ak> {
    private static final int z = 2;

    @Nullable
    public abstract T a(@NonNull String str, @NonNull ae aeVar, @Nullable T t, @NonNull b bVar, @NonNull Context context);

    static boolean isVast(@NonNull String data) {
        String strTrim = data.trim();
        return strTrim.startsWith(bj.fD) || strTrim.startsWith(bj.fC);
    }

    @Nullable
    protected JSONObject a(@Nullable String str, @NonNull Context context) {
        if (str != null) {
            str = str.trim();
        }
        if (str != null && !"".equals(str)) {
            g.a("Converting to JSON...");
            try {
                JSONObject jSONObject = new JSONObject(str);
                g.a("done");
                if (!a(jSONObject)) {
                    g.a("invalid json version");
                } else {
                    return jSONObject;
                }
            } catch (Exception e) {
            }
        } else {
            g.a("parsing ad response: empty data");
        }
        return null;
    }

    private boolean a(@NonNull JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("version");
            g.a("json version: " + string);
            int iIndexOf = string.indexOf(".");
            if (iIndexOf <= 0) {
                return false;
            }
            try {
                return Integer.parseInt(string.substring(0, iIndexOf), 10) == 2;
            } catch (NumberFormatException e) {
                return false;
            }
        } catch (JSONException e2) {
            return false;
        }
    }
}
