package com.moat.analytics.mobile.iro;

import android.view.View;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class w extends d implements ReactiveVideoTracker {

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private Integer f429;

    public w(String str) {
        super(str);
        b.m225(3, "ReactiveVideoTracker", this, "Initializing.");
        b.m223("[SUCCESS] ", "ReactiveVideoTracker created");
    }

    @Override // com.moat.analytics.mobile.iro.c
    /* JADX INFO: renamed from: ˊ */
    final String mo233() {
        return "ReactiveVideoTracker";
    }

    @Override // com.moat.analytics.mobile.iro.d
    /* JADX INFO: renamed from: ˊॱ */
    final Map<String, Object> mo244() throws o {
        Integer numValueOf;
        HashMap map = new HashMap();
        View view = this.f270.get();
        Integer num = 0;
        if (view == null) {
            numValueOf = 0;
        } else {
            Integer numValueOf2 = Integer.valueOf(view.getWidth());
            numValueOf = Integer.valueOf(view.getHeight());
            num = numValueOf2;
        }
        map.put("duration", this.f429);
        map.put("width", num);
        map.put("height", numValueOf);
        return map;
    }

    @Override // com.moat.analytics.mobile.iro.ReactiveVideoTracker
    public final boolean trackVideoAd(Map<String, String> map, Integer num, View view) {
        try {
            m234();
            m237();
            this.f429 = num;
            return super.mo246(map, view);
        } catch (Exception e) {
            m239("trackVideoAd", e);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.iro.d
    /* JADX INFO: renamed from: ˋ */
    final JSONObject mo245(MoatAdEvent moatAdEvent) {
        if (moatAdEvent.f234 == MoatAdEventType.AD_EVT_COMPLETE && !moatAdEvent.f232.equals(MoatAdEvent.f229) && !m242(moatAdEvent.f232, this.f429)) {
            moatAdEvent.f234 = MoatAdEventType.AD_EVT_STOPPED;
        }
        return super.mo245(moatAdEvent);
    }

    @Override // com.moat.analytics.mobile.iro.d, com.moat.analytics.mobile.iro.c
    /* JADX INFO: renamed from: ˏ */
    final void mo238(List<String> list) throws o {
        if (this.f429.intValue() < 1000) {
            throw new o(String.format(Locale.ROOT, "Invalid duration = %d. Please make sure duration is in milliseconds.", this.f429));
        }
        super.mo238(list);
    }
}
