package com.facebook.ads.internal.adapters.b;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class f extends a {
    private g a;
    private c b;
    private List<q> c;
    private String d;
    private String e;
    private String f;

    private f(g gVar, Map<String, String> map, c cVar, List<q> list) {
        this.a = gVar;
        this.b = cVar;
        this.c = list;
        this.d = map.containsKey("background_color") ? map.get("background_color") : "#FF23272F";
        this.f = map.containsKey("timer_text_color") ? map.get("timer_text_color") : "#FFFFFF";
        this.e = map.containsKey("title_text_color") ? map.get("title_text_color") : "#FFFFFF";
    }

    public static f a(JSONObject jSONObject) {
        g gVarA = g.a(jSONObject.optJSONObject("translations"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TtmlNode.TAG_LAYOUT);
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            a(jSONObjectOptJSONObject, map, "background_color");
            a(jSONObjectOptJSONObject, map, "timer_text_color");
            a(jSONObjectOptJSONObject, map, "title_text_color");
        }
        c cVarA = c.a(jSONObject.optJSONObject("ad_config"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("choosable_ads");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                q qVarA = q.a(jSONArrayOptJSONArray.optJSONObject(i));
                qVarA.a(true);
                arrayList.add(qVarA);
            }
        }
        return new f(gVarA, map, cVarA, arrayList);
    }

    private static void a(JSONObject jSONObject, HashMap<String, String> map, String str) {
        String strOptString = jSONObject.optString(str);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        map.put(str, strOptString);
    }

    @Override // com.facebook.ads.internal.adapters.b.a
    @Nullable
    public String a() {
        if (this.c.isEmpty()) {
            return null;
        }
        return this.c.get(0).a();
    }

    @Override // com.facebook.ads.internal.adapters.b.a
    public void b(String str) {
        super.b(str);
        Iterator<q> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().b(str);
        }
    }

    public g e() {
        return this.a;
    }

    public String f() {
        return this.d;
    }

    public String g() {
        return this.f;
    }

    public String h() {
        return this.e;
    }

    public c i() {
        return this.b;
    }

    public List<q> j() {
        return this.c;
    }
}
