package com.facebook.ads.internal.adapters.b;

import android.content.Context;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class k implements Serializable {
    private static final long serialVersionUID = 8751287062553772011L;
    private final m a;
    private final b b;
    private final List<l> c;
    private final int d;
    private final int e;
    private final String f;
    private final String g;
    private int h = 200;
    private String i;

    private k(m mVar, b bVar, List<l> list, String str, String str2, int i, int i2) {
        this.a = mVar;
        this.b = bVar;
        this.c = list;
        this.f = str;
        this.g = str2;
        this.d = i;
        this.e = i2;
    }

    public static k a(JSONObject jSONObject, Context context) {
        m.a aVarC = new m.a().a(jSONObject.optString("title")).b(jSONObject.optJSONObject("icon") != null ? jSONObject.optJSONObject("icon").optString("url") : "").c(jSONObject.optString("ad_choices_link_url"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("generic_text");
        m mVarA = aVarC.d(jSONObjectOptJSONObject == null ? "Sponsored" : jSONObjectOptJSONObject.optString("sponsored", "Sponsored")).a();
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TtmlNode.TAG_LAYOUT);
        b bVar = new b(h.a(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("portrait") : null), h.a(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("landscape") : null));
        int iOptInt = jSONObject.optInt("viewability_check_initial_delay", 0);
        int iOptInt2 = jSONObject.optInt("viewability_check_interval", 1000);
        String strOptString = jSONObject.optString("ct");
        String strOptString2 = jSONObject.optString("request_id", "");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("carousel");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            arrayList.add(l.a(jSONObject));
        } else {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    arrayList.add(l.a(jSONArrayOptJSONArray.getJSONObject(i)));
                } catch (JSONException e) {
                    com.facebook.ads.internal.w.h.a.b(context, "parsing", com.facebook.ads.internal.w.h.b.K, e);
                    e.printStackTrace();
                }
            }
        }
        return new k(mVarA, bVar, arrayList, strOptString, strOptString2, iOptInt, iOptInt2);
    }

    public m a() {
        return this.a;
    }

    public void a(int i) {
        this.h = i;
    }

    public void a(String str) {
        this.i = str;
    }

    public b b() {
        return this.b;
    }

    public String c() {
        return this.f;
    }

    public List<l> d() {
        return Collections.unmodifiableList(this.c);
    }

    public String e() {
        return this.g;
    }

    public int f() {
        return this.d;
    }

    public int g() {
        return this.e;
    }

    public int h() {
        return this.h;
    }

    public String i() {
        return this.i;
    }
}
