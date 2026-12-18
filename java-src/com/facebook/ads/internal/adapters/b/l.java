package com.facebook.ads.internal.adapters.b;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class l implements Serializable {
    private static final long serialVersionUID = 85021702336014823L;
    private final e a;
    private final i b;
    private final d c;
    private final boolean d;

    private l(e eVar, i iVar, d dVar, boolean z) {
        this.a = eVar;
        this.b = iVar;
        this.c = dVar;
        this.d = z;
    }

    static l a(JSONObject jSONObject) {
        e eVarA = new e.b().a(jSONObject.optString("title")).b(jSONObject.optString("subtitle")).c(jSONObject.optString(TtmlNode.TAG_BODY)).a();
        i iVar = new i(jSONObject.optString("fbad_command"), jSONObject.optString("call_to_action"));
        boolean zOptBoolean = jSONObject.optBoolean("video_autoplay_enabled");
        boolean zOptBoolean2 = jSONObject.optBoolean("is_watch_and_browse");
        d.a aVarA = new d.a().a(jSONObject.optString("video_url")).a(zOptBoolean).b(jSONObject.optBoolean("is_audio_muted", true)).a(zOptBoolean ? jSONObject.optInt("unskippable_seconds", 0) : 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image");
        if (jSONObjectOptJSONObject != null) {
            aVarA.b(jSONObjectOptJSONObject.optString("url")).c(jSONObjectOptJSONObject.optInt("width")).d(jSONObjectOptJSONObject.optInt("height"));
        }
        aVarA.a(n.a(jSONObject));
        return new l(eVarA, iVar, aVarA.a(), zOptBoolean2);
    }

    public e a() {
        return this.a;
    }

    public i b() {
        return this.b;
    }

    public d c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}
