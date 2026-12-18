package com.safedk.android.analytics.events;

import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.events.base.StatsEventWithJSONObject;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CaughtCrashEvent extends StatsEventWithJSONObject implements Serializable {
    private static final String a = "CaughtCrashEvent";
    private static final long serialVersionUID = 0;

    public CaughtCrashEvent(String sdk, JSONObject report) {
        super(sdk, StatsCollector.EventType.CaughtException, report);
        this.C = SafeDK.getInstance().c(sdk);
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType a() {
        return StatsCollector.EventType.CaughtException;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String b() {
        return "";
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public void a(StatsEvent statsEvent) {
    }
}
