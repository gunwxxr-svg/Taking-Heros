package com.moat.analytics.mobile.cha;

import android.graphics.Rect;
import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class q extends d implements NativeDisplayTracker {

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private final Map<String, String> f158;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private final Set<NativeDisplayTracker.MoatUserInteractionType> f159;

    q(View view, Map<String, String> map) {
        super(view, true, false);
        this.f159 = new HashSet();
        a.m33(3, "NativeDisplayTracker", this, "Initializing.");
        this.f158 = map;
        if (view == null) {
            String str = "NativeDisplayTracker initialization not successful, Target view is null";
            a.m33(3, "NativeDisplayTracker", this, str);
            a.m30("[ERROR] ", str);
            this.f53 = new o("Target view is null");
            return;
        }
        if (map == null || map.isEmpty()) {
            String str2 = "NativeDisplayTracker initialization not successful, AdIds is null or empty";
            a.m33(3, "NativeDisplayTracker", this, str2);
            a.m30("[ERROR] ", str2);
            this.f53 = new o("AdIds is null or empty");
            return;
        }
        a aVar = ((f) f.getInstance()).f64;
        if (aVar == null) {
            String str3 = "NativeDisplayTracker initialization not successful, prepareNativeDisplayTracking was not called successfully";
            a.m33(3, "NativeDisplayTracker", this, str3);
            a.m30("[ERROR] ", str3);
            this.f53 = new o("prepareNativeDisplayTracking was not called successfully");
            return;
        }
        this.f50 = aVar.f19;
        try {
            super.m66(aVar.f17);
            if (this.f50 != null) {
                this.f50.m123(m162());
            }
            a.m30("[SUCCESS] ", "NativeDisplayTracker created for " + m59() + ", with adIds:" + map.toString());
        } catch (o e) {
            this.f53 = e;
        }
    }

    @Override // com.moat.analytics.mobile.cha.d
    /* JADX INFO: renamed from: ˋ */
    final String mo63() {
        return "NativeDisplayTracker";
    }

    @Override // com.moat.analytics.mobile.cha.NativeDisplayTracker
    public final void reportUserInteractionEvent(NativeDisplayTracker.MoatUserInteractionType moatUserInteractionType) {
        try {
            a.m33(3, "NativeDisplayTracker", this, "reportUserInteractionEvent:" + moatUserInteractionType.name());
            if (!this.f159.contains(moatUserInteractionType)) {
                this.f159.add(moatUserInteractionType);
                JSONObject jSONObject = new JSONObject();
                jSONObject.accumulate("adKey", this.f49);
                jSONObject.accumulate("event", moatUserInteractionType.name().toLowerCase());
                if (this.f50 != null) {
                    this.f50.m124(jSONObject.toString());
                }
            }
        } catch (JSONException e) {
            a.m34("NativeDisplayTracker", this, "Got JSON exception");
            o.m153(e);
        } catch (Exception e2) {
            o.m153(e2);
        }
    }

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private String m162() {
        try {
            Map<String, String> map = this.f158;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int i = 0; i < 8; i++) {
                String str = "moatClientLevel" + i;
                if (map.containsKey(str)) {
                    linkedHashMap.put(str, map.get(str));
                }
            }
            for (int i2 = 0; i2 < 8; i2++) {
                String str2 = "moatClientSlicer" + i2;
                if (map.containsKey(str2)) {
                    linkedHashMap.put(str2, map.get(str2));
                }
            }
            for (String str3 : map.keySet()) {
                if (!linkedHashMap.containsKey(str3)) {
                    linkedHashMap.put(str3, map.get(str3));
                }
            }
            String string = new JSONObject(linkedHashMap).toString();
            a.m33(3, "NativeDisplayTracker", this, "Parsed ad ids = " + string);
            return "{\"adIds\":" + string + ", \"adKey\":\"" + this.f49 + "\", \"adSize\":" + m163() + "}";
        } catch (Exception e) {
            o.m153(e);
            return "";
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private String m163() {
        try {
            Rect rectM200 = u.m200(super.m60());
            int iWidth = rectM200.width();
            int iHeight = rectM200.height();
            HashMap map = new HashMap();
            map.put("width", Integer.toString(iWidth));
            map.put("height", Integer.toString(iHeight));
            return new JSONObject(map).toString();
        } catch (Exception e) {
            o.m153(e);
            return null;
        }
    }
}
