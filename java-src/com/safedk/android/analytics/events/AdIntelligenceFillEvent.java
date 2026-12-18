package com.safedk.android.analytics.events;

import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AdIntelligenceFillEvent extends StatsEvent implements Serializable {
    private static final String a = "AdIntelligenceFillEvent";
    private static final String b = "fill";
    private static final String c = "count";
    private boolean d;
    private int e;

    public AdIntelligenceFillEvent(String sdk, boolean fill) {
        super(sdk, StatsCollector.EventType.AdIntelligenceFill);
        this.d = false;
        this.e = 0;
        this.d = fill;
        this.e = 1;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType a() {
        return StatsCollector.EventType.AdIntelligenceFill;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String b() {
        return a() + this.B + this.d + h();
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public void a(StatsEvent statsEvent) {
        this.e += ((AdIntelligenceFillEvent) statsEvent).e;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public JSONObject c() {
        JSONObject jSONObjectC;
        JSONException e;
        try {
            jSONObjectC = super.c();
            try {
                jSONObjectC.put(b, this.d);
                jSONObjectC.put("count", this.e);
            } catch (JSONException e2) {
                e = e2;
                Logger.e(a, "Failed to create JSON for event", e);
            }
        } catch (JSONException e3) {
            jSONObjectC = null;
            e = e3;
        }
        return jSONObjectC;
    }
}
