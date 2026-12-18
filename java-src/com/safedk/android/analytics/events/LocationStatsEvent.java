package com.safedk.android.analytics.events;

import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class LocationStatsEvent extends StatsEvent implements Serializable {
    public static final String a = "providerType";
    public static final String b = "method";
    public static final String c = "requests";
    private static final String d = "LocationStatsEvent";
    private static final long serialVersionUID = 0;
    private final String e;
    private final String f;
    private int g;

    public LocationStatsEvent(String sdk, String providerType, String methodName) {
        super(sdk, StatsCollector.EventType.Location);
        this.e = providerType;
        this.f = methodName;
        this.g = 1;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType a() {
        return StatsCollector.EventType.Location;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String b() {
        return a() + this.B + this.E + this.e + this.f + h();
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public void a(StatsEvent statsEvent) {
        this.g++;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public JSONObject c() {
        JSONObject jSONObjectC;
        JSONException e;
        try {
            jSONObjectC = super.c();
            try {
                jSONObjectC.put("isBackground", this.E);
                jSONObjectC.put(a, this.e);
                jSONObjectC.put("method", this.f);
                jSONObjectC.put("requests", this.g);
            } catch (JSONException e2) {
                e = e2;
                Logger.e(d, "Failed to create JSON for event", e);
            }
        } catch (JSONException e3) {
            jSONObjectC = null;
            e = e3;
        }
        return jSONObjectC;
    }
}
