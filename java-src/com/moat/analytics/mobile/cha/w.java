package com.moat.analytics.mobile.cha;

import android.view.View;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class w extends b implements ReactiveVideoTracker {

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private Integer f226;

    public w(String str) {
        super(str);
        a.m33(3, "ReactiveVideoTracker", this, "Initializing.");
        a.m30("[SUCCESS] ", "ReactiveVideoTracker created");
    }

    @Override // com.moat.analytics.mobile.cha.d
    /* JADX INFO: renamed from: ˋ */
    final String mo63() {
        return "ReactiveVideoTracker";
    }

    @Override // com.moat.analytics.mobile.cha.b
    /* JADX INFO: renamed from: ᐝ */
    final Map<String, Object> mo50() throws o {
        Integer numValueOf;
        HashMap map = new HashMap();
        View view = this.f28.get();
        Integer num = 0;
        if (view == null) {
            numValueOf = 0;
        } else {
            Integer numValueOf2 = Integer.valueOf(view.getWidth());
            numValueOf = Integer.valueOf(view.getHeight());
            num = numValueOf2;
        }
        map.put("duration", this.f226);
        map.put("width", num);
        map.put("height", numValueOf);
        return map;
    }

    @Override // com.moat.analytics.mobile.cha.ReactiveVideoTracker
    public final boolean trackVideoAd(Map<String, String> map, Integer num, View view) {
        try {
            m64();
            m65();
            this.f226 = num;
            return super.mo48(map, view);
        } catch (Exception e) {
            m67("trackVideoAd", e);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.cha.b
    /* JADX INFO: renamed from: ˎ */
    final JSONObject mo45(MoatAdEvent moatAdEvent) {
        if (moatAdEvent.f8 == MoatAdEventType.AD_EVT_COMPLETE && !moatAdEvent.f7.equals(MoatAdEvent.f3) && !m40(moatAdEvent.f7, this.f226)) {
            moatAdEvent.f8 = MoatAdEventType.AD_EVT_STOPPED;
        }
        return super.mo45(moatAdEvent);
    }

    @Override // com.moat.analytics.mobile.cha.b, com.moat.analytics.mobile.cha.d
    /* JADX INFO: renamed from: ˋ */
    final void mo43(List<String> list) throws o {
        if (this.f226.intValue() < 1000) {
            throw new o(String.format(Locale.ROOT, "Invalid duration = %d. Please make sure duration is in milliseconds.", this.f226));
        }
        super.mo43(list);
    }
}
