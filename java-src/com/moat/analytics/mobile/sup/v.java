package com.moat.analytics.mobile.sup;

import android.view.View;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class v extends a implements ReactiveVideoTracker {

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private Integer f654;

    public v(String str) {
        super(str);
        a.AnonymousClass5.m408(3, "ReactiveVideoTracker", this, "Initializing.");
        a.AnonymousClass5.m407("[SUCCESS] ", "ReactiveVideoTracker created");
    }

    @Override // com.moat.analytics.mobile.sup.e
    /* JADX INFO: renamed from: ˏ */
    final String mo430() {
        return "ReactiveVideoTracker";
    }

    @Override // com.moat.analytics.mobile.sup.a
    /* JADX INFO: renamed from: ᐝ */
    final Map<String, Object> mo405() throws l {
        Integer numValueOf;
        HashMap map = new HashMap();
        View view = this.f463.get();
        Integer num = 0;
        if (view == null) {
            numValueOf = 0;
        } else {
            Integer numValueOf2 = Integer.valueOf(view.getWidth());
            numValueOf = Integer.valueOf(view.getHeight());
            num = numValueOf2;
        }
        map.put("duration", this.f654);
        map.put("width", num);
        map.put("height", numValueOf);
        return map;
    }

    @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
    public final boolean trackVideoAd(Map<String, String> map, Integer num, View view) {
        try {
            m427();
            m426();
            this.f654 = num;
            return super.mo403(map, view);
        } catch (Exception e) {
            m431("trackVideoAd", e);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.sup.a
    /* JADX INFO: renamed from: ˋ */
    final JSONObject mo399(MoatAdEvent moatAdEvent) {
        if (moatAdEvent.f452 == MoatAdEventType.AD_EVT_COMPLETE && !moatAdEvent.f453.equals(MoatAdEvent.f448) && !m395(moatAdEvent.f453, this.f654)) {
            moatAdEvent.f452 = MoatAdEventType.AD_EVT_STOPPED;
        }
        return super.mo399(moatAdEvent);
    }

    @Override // com.moat.analytics.mobile.sup.a, com.moat.analytics.mobile.sup.e
    /* JADX INFO: renamed from: ˊ */
    final void mo398(List<String> list) throws l {
        if (this.f654.intValue() < 1000) {
            throw new l(String.format(Locale.ROOT, "Invalid duration = %d. Please make sure duration is in milliseconds.", this.f654));
        }
        super.mo398(list);
    }
}
