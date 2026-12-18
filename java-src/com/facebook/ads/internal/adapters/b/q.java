package com.facebook.ads.internal.adapters.b;

import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.my.target.be;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class q extends a {
    private final String a;
    private final m b;
    private final e c;
    private final i d;
    private final b e;
    private final d f;
    private final j g;
    private final String h;
    private boolean i;

    private q(String str, m mVar, e eVar, i iVar, b bVar, d dVar, j jVar, String str2) {
        this.a = str;
        this.b = mVar;
        this.c = eVar;
        this.d = iVar;
        this.e = bVar;
        this.f = dVar;
        this.g = jVar;
        this.h = str2;
    }

    public static q a(JSONObject jSONObject) {
        m.a aVarC = new m.a().a(jSONObject.optString("advertiser_name")).b(jSONObject.optJSONObject("icon") != null ? jSONObject.optJSONObject("icon").optString("url") : "").c(jSONObject.optString("ad_choices_link_url"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("generic_text");
        m mVarA = aVarC.d(jSONObjectOptJSONObject == null ? "Sponsored" : jSONObjectOptJSONObject.optString("sponsored", "Sponsored")).a();
        e eVarA = new e.b().a(jSONObject.optString("title")).b(jSONObject.optString("subtitle")).c(jSONObject.optString(TtmlNode.TAG_BODY)).d(jSONObject.optString("rating_value")).e(jSONObject.optString(be.a.CATEGORY)).f(jSONObject.optString("destination_title")).g(jSONObject.optString("ad_creative_type")).a();
        i iVar = new i(jSONObject.optString("fbad_command"), jSONObject.optString("call_to_action"));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TtmlNode.TAG_LAYOUT);
        return new q(jSONObject.optString("request_id"), mVarA, eVarA, iVar, new b(h.a(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("portrait") : null), h.a(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("landscape") : null)), new d.a().a(jSONObject.optString("video_url")).b(jSONObject.optJSONObject("image") != null ? jSONObject.optJSONObject("image").optString("url") : "").a(jSONObject.optInt("skippable_seconds")).b(jSONObject.optInt("video_duration_sec")).a(n.a(jSONObject)).a(), new j(com.facebook.ads.internal.o.c.a(jSONObject.optString(com.safedk.android.analytics.brandsafety.creatives.b.d.s)), jSONObject.optString("activation_command"), a(jSONObject.optJSONArray("end_card_images"))), jSONObject.optString("ct"));
    }

    private static List<String> a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    @Override // com.facebook.ads.internal.adapters.b.a
    public String a() {
        return this.h;
    }

    @Override // com.facebook.ads.internal.adapters.b.a
    public void a(String str) {
        super.a(str);
        this.g.a(str);
    }

    public void a(boolean z) {
        this.i = z;
    }

    public void c(String str) {
        this.f.a(str);
    }

    public String e() {
        return this.a;
    }

    public m f() {
        return this.b;
    }

    public e g() {
        return this.c;
    }

    public i h() {
        return this.d;
    }

    public b i() {
        return this.e;
    }

    public d j() {
        return this.f;
    }

    public j k() {
        return this.g;
    }

    public boolean l() {
        return this.i;
    }
}
