package com.safedk.android.analytics.events;

import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.events.base.StatsEventWithNetworkTechnology;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ThreadStatsEvent extends StatsEventWithNetworkTechnology implements Serializable {
    public static final String a = "threadCount";
    private static final String b = "ThreadStatsEvent";
    private static final long serialVersionUID = 0;
    private int c;
    private long d;

    public ThreadStatsEvent(String sdk) {
        super(sdk, StatsCollector.EventType.Thread);
        this.c = 1;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType a() {
        return StatsCollector.EventType.Thread;
    }

    public void a(long j) {
        this.d = j;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String b() {
        return a() + this.B + this.d + this.g + this.h + h();
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public void a(StatsEvent statsEvent) {
        this.c++;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEventWithNetworkTechnology, com.safedk.android.analytics.events.base.StatsEvent
    public JSONObject c() {
        JSONObject jSONObjectC;
        JSONException e;
        try {
            jSONObjectC = super.c();
            try {
                jSONObjectC.put(a, this.c);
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
