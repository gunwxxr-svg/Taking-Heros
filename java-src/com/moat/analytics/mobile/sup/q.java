package com.moat.analytics.mobile.sup;

import android.graphics.Rect;
import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class q extends e implements NativeDisplayTracker {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final Map<String, String> f622;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final Set<NativeDisplayTracker.MoatUserInteractionType> f623;

    q(View view, Map<String, String> map) {
        super(view, true, false);
        this.f623 = new HashSet();
        a.AnonymousClass5.m408(3, "NativeDisplayTracker", this, "Initializing.");
        this.f622 = map;
        if (view == null) {
            String strConcat = "NativeDisplayTracker initialization not successful, ".concat(String.valueOf("Target view is null"));
            a.AnonymousClass5.m408(3, "NativeDisplayTracker", this, strConcat);
            a.AnonymousClass5.m407("[ERROR] ", strConcat);
            this.f497 = new l("Target view is null");
            return;
        }
        if (map == null || map.isEmpty()) {
            String strConcat2 = "NativeDisplayTracker initialization not successful, ".concat(String.valueOf("AdIds is null or empty"));
            a.AnonymousClass5.m408(3, "NativeDisplayTracker", this, strConcat2);
            a.AnonymousClass5.m407("[ERROR] ", strConcat2);
            this.f497 = new l("AdIds is null or empty");
            return;
        }
        d dVar = ((i) i.getInstance()).f553;
        if (dVar == null) {
            String strConcat3 = "NativeDisplayTracker initialization not successful, ".concat(String.valueOf("prepareNativeDisplayTracking was not called successfully"));
            a.AnonymousClass5.m408(3, "NativeDisplayTracker", this, strConcat3);
            a.AnonymousClass5.m407("[ERROR] ", strConcat3);
            this.f497 = new l("prepareNativeDisplayTracking was not called successfully");
            return;
        }
        this.f499 = dVar.f486;
        try {
            super.m428(dVar.f484);
            if (this.f499 != null) {
                this.f499.m466(m535());
            }
            a.AnonymousClass5.m407("[SUCCESS] ", new StringBuilder("NativeDisplayTracker created for ").append(m432()).append(", with adIds:").append(map.toString()).toString());
        } catch (l e) {
            this.f497 = e;
        }
    }

    @Override // com.moat.analytics.mobile.sup.e
    /* JADX INFO: renamed from: ˏ */
    final String mo430() {
        return "NativeDisplayTracker";
    }

    @Override // com.moat.analytics.mobile.sup.NativeDisplayTracker
    public final void reportUserInteractionEvent(NativeDisplayTracker.MoatUserInteractionType moatUserInteractionType) {
        try {
            a.AnonymousClass5.m408(3, "NativeDisplayTracker", this, new StringBuilder("reportUserInteractionEvent:").append(moatUserInteractionType.name()).toString());
            if (!this.f623.contains(moatUserInteractionType)) {
                this.f623.add(moatUserInteractionType);
                JSONObject jSONObject = new JSONObject();
                jSONObject.accumulate("adKey", this.f496);
                jSONObject.accumulate("event", moatUserInteractionType.name().toLowerCase());
                if (this.f499 != null) {
                    this.f499.m462(jSONObject.toString());
                }
            }
        } catch (JSONException e) {
            a.AnonymousClass5.m409("NativeDisplayTracker", this, "Got JSON exception");
            l.m495(e);
        } catch (Exception e2) {
            l.m495(e2);
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private String m535() {
        try {
            Map<String, String> map = this.f622;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int i = 0; i < 8; i++) {
                String strConcat = "moatClientLevel".concat(String.valueOf(i));
                if (map.containsKey(strConcat)) {
                    linkedHashMap.put(strConcat, map.get(strConcat));
                }
            }
            for (int i2 = 0; i2 < 8; i2++) {
                String strConcat2 = "moatClientSlicer".concat(String.valueOf(i2));
                if (map.containsKey(strConcat2)) {
                    linkedHashMap.put(strConcat2, map.get(strConcat2));
                }
            }
            for (String str : map.keySet()) {
                if (!linkedHashMap.containsKey(str)) {
                    linkedHashMap.put(str, map.get(str));
                }
            }
            String string = new JSONObject(linkedHashMap).toString();
            a.AnonymousClass5.m408(3, "NativeDisplayTracker", this, "Parsed ad ids = ".concat(String.valueOf(string)));
            return new StringBuilder("{\"adIds\":").append(string).append(", \"adKey\":\"").append(this.f496).append("\", \"adSize\":").append(m534()).append("}").toString();
        } catch (Exception e) {
            l.m495(e);
            return "";
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private String m534() {
        try {
            Rect rectM569 = y.m569(super.m424());
            int iWidth = rectM569.width();
            int iHeight = rectM569.height();
            HashMap map = new HashMap();
            map.put("width", Integer.toString(iWidth));
            map.put("height", Integer.toString(iHeight));
            return new JSONObject(map).toString();
        } catch (Exception e) {
            l.m495(e);
            return null;
        }
    }
}
