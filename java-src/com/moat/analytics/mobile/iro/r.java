package com.moat.analytics.mobile.iro;

import android.graphics.Rect;
import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class r extends c implements NativeDisplayTracker {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Set<NativeDisplayTracker.MoatUserInteractionType> f386;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Map<String, String> f387;

    r(View view, Map<String, String> map) {
        super(view, true, false);
        this.f386 = new HashSet();
        b.m225(3, "NativeDisplayTracker", this, "Initializing.");
        this.f387 = map;
        if (view == null) {
            String str = "NativeDisplayTracker initialization not successful, Target view is null";
            b.m225(3, "NativeDisplayTracker", this, str);
            b.m223("[ERROR] ", str);
            this.f262 = new o("Target view is null");
            return;
        }
        if (map == null || map.isEmpty()) {
            String str2 = "NativeDisplayTracker initialization not successful, AdIds is null or empty";
            b.m225(3, "NativeDisplayTracker", this, str2);
            b.m223("[ERROR] ", str2);
            this.f262 = new o("AdIds is null or empty");
            return;
        }
        b bVar = ((j) j.getInstance()).f340;
        if (bVar == null) {
            String str3 = "NativeDisplayTracker initialization not successful, prepareNativeDisplayTracking was not called successfully";
            b.m225(3, "NativeDisplayTracker", this, str3);
            b.m223("[ERROR] ", str3);
            this.f262 = new o("prepareNativeDisplayTracking was not called successfully");
            return;
        }
        this.f264 = bVar.f247;
        try {
            super.m235(bVar.f249);
            if (this.f264 != null) {
                this.f264.m273(m355());
            }
            b.m223("[SUCCESS] ", "NativeDisplayTracker created for " + m232() + ", with adIds:" + map.toString());
        } catch (o e) {
            this.f262 = e;
        }
    }

    @Override // com.moat.analytics.mobile.iro.c
    /* JADX INFO: renamed from: ˊ */
    final String mo233() {
        return "NativeDisplayTracker";
    }

    @Override // com.moat.analytics.mobile.iro.NativeDisplayTracker
    public final void reportUserInteractionEvent(NativeDisplayTracker.MoatUserInteractionType moatUserInteractionType) {
        try {
            b.m225(3, "NativeDisplayTracker", this, "reportUserInteractionEvent:" + moatUserInteractionType.name());
            if (!this.f386.contains(moatUserInteractionType)) {
                this.f386.add(moatUserInteractionType);
                JSONObject jSONObject = new JSONObject();
                jSONObject.accumulate("adKey", this.f263);
                jSONObject.accumulate("event", moatUserInteractionType.name().toLowerCase());
                if (this.f264 != null) {
                    this.f264.m275(jSONObject.toString());
                }
            }
        } catch (JSONException e) {
            b.m226("NativeDisplayTracker", this, "Got JSON exception");
            o.m337(e);
        } catch (Exception e2) {
            o.m337(e2);
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private String m355() {
        try {
            Map<String, String> map = this.f387;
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
            b.m225(3, "NativeDisplayTracker", this, "Parsed ad ids = " + string);
            return "{\"adIds\":" + string + ", \"adKey\":\"" + this.f263 + "\", \"adSize\":" + m354() + "}";
        } catch (Exception e) {
            o.m337(e);
            return "";
        }
    }

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private String m354() {
        try {
            Rect rectM385 = y.m385(super.m230());
            int iWidth = rectM385.width();
            int iHeight = rectM385.height();
            HashMap map = new HashMap();
            map.put("width", Integer.toString(iWidth));
            map.put("height", Integer.toString(iHeight));
            return new JSONObject(map).toString();
        } catch (Exception e) {
            o.m337(e);
            return null;
        }
    }
}
