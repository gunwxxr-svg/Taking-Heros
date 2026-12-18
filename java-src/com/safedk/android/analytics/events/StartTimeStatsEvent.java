package com.safedk.android.analytics.events;

import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.events.base.StatsEventWithNetworkTechnology;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class StartTimeStatsEvent extends StatsEventWithNetworkTechnology implements Serializable {
    public static final String a = "duration";
    private static final String b = "StartTimeStatsEvent";
    private static final long serialVersionUID = 0;
    private long c;

    public StartTimeStatsEvent(String sdk, long duration) {
        super(sdk, StatsCollector.EventType.Launch);
        this.c = duration;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType a() {
        return StatsCollector.EventType.Launch;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String b() {
        return this.F + a() + this.B + this.g + this.h;
    }

    long d() {
        return this.c;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public void a(StatsEvent statsEvent) {
        this.c += ((StartTimeStatsEvent) statsEvent).d();
    }

    @Override // com.safedk.android.analytics.events.base.StatsEventWithNetworkTechnology, com.safedk.android.analytics.events.base.StatsEvent
    public JSONObject c() {
        JSONObject jSONObjectC;
        JSONException e;
        try {
            jSONObjectC = super.c();
            try {
                jSONObjectC.put("duration", this.c);
            } catch (JSONException e2) {
                e = e2;
                Logger.e(b, "Failed to create JSON for event", e);
            }
        } catch (JSONException e3) {
            jSONObjectC = null;
            e = e3;
        }
        return jSONObjectC;
    }
}
