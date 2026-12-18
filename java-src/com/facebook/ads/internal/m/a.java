package com.facebook.ads.internal.m;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private final String a;
    private final String b;
    private final JSONObject c;
    private final Map<e, List<String>> d = new HashMap();

    public a(String str, String str2, JSONObject jSONObject, @Nullable JSONArray jSONArray) {
        int i = 0;
        this.a = str;
        this.b = str2;
        this.c = jSONObject;
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        for (e eVar : e.values()) {
            this.d.put(eVar, new LinkedList());
        }
        while (true) {
            int i2 = i;
            if (i2 >= jSONArray.length()) {
                return;
            }
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                String string = jSONObject2.getString("type");
                String string2 = jSONObject2.getString("url");
                e eVarValueOf = e.valueOf(string.toUpperCase(Locale.US));
                if (eVarValueOf != null && !TextUtils.isEmpty(string2)) {
                    this.d.get(eVarValueOf).add(string2);
                }
            } catch (Exception e) {
            }
            i = i2 + 1;
        }
    }

    public String a() {
        return this.a;
    }

    public List<String> a(e eVar) {
        return this.d.get(eVar);
    }

    public String b() {
        return this.b;
    }

    public JSONObject c() {
        return this.c;
    }
}
