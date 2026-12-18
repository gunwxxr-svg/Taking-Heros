package com.facebook.ads.internal.adapters;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class l implements com.facebook.ads.internal.a.e.a {
    private final String a;
    private final String b;
    private final com.facebook.ads.internal.a.d c;
    private final Collection<String> d;
    private final Map<String, String> e;
    private final String f;
    private final int g;
    private final int h;
    private final int i;
    private final String j;

    private l(String str, String str2, com.facebook.ads.internal.a.d dVar, Collection<String> collection, Map<String, String> map, String str3, int i, int i2, int i3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = dVar;
        this.d = collection;
        this.e = map;
        this.f = str3;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = str4;
    }

    public static l a(Bundle bundle) {
        return new l(com.facebook.ads.internal.o.c.a(bundle.getByteArray(com.safedk.android.analytics.brandsafety.creatives.b.d.r)), null, com.facebook.ads.internal.a.d.a, null, null, bundle.getString("request_id"), bundle.getInt("viewability_check_initial_delay"), bundle.getInt("viewability_check_interval"), bundle.getInt("skip_after_seconds", 0), bundle.getString("ct"));
    }

    public static l a(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString(com.safedk.android.analytics.brandsafety.creatives.b.d.r);
        String strOptString2 = jSONObject.optString("activation_command");
        String strOptString3 = jSONObject.optString("request_id");
        String strA = com.facebook.ads.internal.w.b.k.a(jSONObject, "ct");
        com.facebook.ads.internal.a.d dVarA = com.facebook.ads.internal.a.d.a(jSONObject.optString("invalidation_behavior"));
        try {
            jSONArray = new JSONArray(jSONObject.optString("detection_strings"));
        } catch (JSONException e) {
            e.printStackTrace();
            jSONArray = null;
        }
        Collection<String> collectionA = com.facebook.ads.internal.a.e.a(jSONArray);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TtmlNode.TAG_METADATA);
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.optString(next));
            }
        }
        return new l(strOptString, strOptString2, dVarA, collectionA, map, strOptString3, map.containsKey("viewability_check_initial_delay") ? Integer.parseInt((String) map.get("viewability_check_initial_delay")) : 0, map.containsKey("viewability_check_interval") ? Integer.parseInt((String) map.get("viewability_check_interval")) : 1000, map.containsKey("skip_after_seconds") ? Integer.parseInt((String) map.get("skip_after_seconds")) : 0, strA);
    }

    public static l b(Intent intent) {
        return new l(com.facebook.ads.internal.o.c.a(safedk_Intent_getByteArrayExtra_ed1b9be7ddf42eb19b312eb390031efb(intent, com.safedk.android.analytics.brandsafety.creatives.b.d.r)), safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "activation_command"), com.facebook.ads.internal.a.d.a, null, null, safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "request_id"), safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, "viewability_check_initial_delay", 0), safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, "viewability_check_interval", 1000), safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, AudienceNetworkActivity.SKIP_DELAY_SECONDS_KEY, 0), safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "ct"));
    }

    public static byte[] safedk_Intent_getByteArrayExtra_ed1b9be7ddf42eb19b312eb390031efb(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getByteArrayExtra(Ljava/lang/String;)[B");
        return p0 == null ? (byte[]) DexBridge.generateEmptyObject("[B") : p0.getByteArrayExtra(p1);
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_bba28ad09a246b614504e98ddd36ce12(Intent p0, String p1, byte[] p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    @Override // com.facebook.ads.internal.a.e.a
    public com.facebook.ads.internal.a.d a() {
        return this.c;
    }

    public void a(Intent intent) {
        safedk_Intent_putExtra_bba28ad09a246b614504e98ddd36ce12(intent, com.safedk.android.analytics.brandsafety.creatives.b.d.r, com.facebook.ads.internal.o.c.a(this.a));
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "activation_command", this.b);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "request_id", this.f);
        safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "viewability_check_initial_delay", this.g);
        safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, "viewability_check_interval", this.h);
        safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, AudienceNetworkActivity.SKIP_DELAY_SECONDS_KEY, this.i);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "ct", this.j);
    }

    @Override // com.facebook.ads.internal.a.e.a
    public Collection<String> b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public String d() {
        return this.b;
    }

    public Map<String, String> e() {
        return this.e;
    }

    public int f() {
        return this.g;
    }

    public int g() {
        return this.h;
    }

    @Override // com.facebook.ads.internal.a.e.a, com.facebook.ads.internal.adapters.AdAdapter
    public String getClientToken() {
        return this.j;
    }

    public Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putByteArray(com.safedk.android.analytics.brandsafety.creatives.b.d.r, com.facebook.ads.internal.o.c.a(this.a));
        bundle.putString("request_id", this.f);
        bundle.putInt("viewability_check_initial_delay", this.g);
        bundle.putInt("viewability_check_interval", this.h);
        bundle.putInt("skip_after_seconds", this.i);
        bundle.putString("ct", this.j);
        return bundle;
    }
}
