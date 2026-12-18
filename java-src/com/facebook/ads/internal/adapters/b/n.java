package com.facebook.ads.internal.adapters.b;

import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.UserDataEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class n implements Serializable {
    private static final com.facebook.ads.internal.view.c.f a = null;
    private static final p b = null;
    private static final long serialVersionUID = -5352540123250859603L;
    private final String c;
    private final String d;
    private final int e;
    private final String f;
    private final String g;
    private final int h;
    private final boolean i;
    private final boolean j;
    private final com.facebook.ads.internal.view.c.f k;
    private final p l;
    private String m;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/b/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/b/n;-><clinit>()V");
            safedk_n_clinit_c9aff542a4824755fc69d50332225e3f();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/b/n;-><clinit>()V");
        }
    }

    private n(String str, String str2, int i, String str3, String str4, com.facebook.ads.internal.view.c.f fVar, int i2, boolean z, boolean z2, p pVar) {
        this.c = str;
        this.d = str2;
        this.e = i;
        this.f = str3;
        this.g = str4;
        this.k = fVar;
        this.h = i2;
        this.i = z;
        this.j = z2;
        this.l = pVar;
    }

    @Nullable
    public static n a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("playable_data");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        p pVarA = p.a(jSONObjectOptJSONObject.optString("precaching_method", b.name()));
        String strOptString = jSONObjectOptJSONObject.optString(UserDataEvent.a);
        String strOptString2 = jSONObjectOptJSONObject.optString("intro_card_icon_url");
        int iOptInt = jSONObject.has("skippable_seconds") ? jSONObject.optInt("skippable_seconds") : jSONObject.optInt("unskippable_seconds", 0);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("generic_text");
        String strOptString3 = jSONObjectOptJSONObject2 == null ? "Rewarded Play" : jSONObjectOptJSONObject2.optString("rewarded_play_text", "Rewarded Play");
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("generic_text");
        return new n(strOptString, strOptString2, iOptInt, strOptString3, jSONObjectOptJSONObject3 == null ? "Play Store will automatically open in [secs]s" : jSONObjectOptJSONObject3.optString("delay_click_text", "Play Store will automatically open in [secs]s"), com.facebook.ads.internal.view.c.f.a(jSONObjectOptJSONObject.optInt("orientation", a.a())), jSONObjectOptJSONObject.optInt("web_view_timeout_in_milliseconds", 5000), jSONObjectOptJSONObject.optBoolean("enable_intro_card", true), jSONObjectOptJSONObject.optBoolean("enable_end_card"), pVarA);
    }

    static void safedk_n_clinit_c9aff542a4824755fc69d50332225e3f() {
        a = com.facebook.ads.internal.view.c.f.b;
        b = p.c;
    }

    public String a() {
        return this.c;
    }

    public void a(String str) {
        this.m = str;
    }

    public String b() {
        return this.d;
    }

    public int c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.g;
    }

    public com.facebook.ads.internal.view.c.f f() {
        return this.k;
    }

    public int g() {
        return this.h;
    }

    public boolean h() {
        return this.i;
    }

    public boolean i() {
        return this.j;
    }

    public String j() {
        return this.m;
    }

    public p k() {
        return this.l;
    }
}
