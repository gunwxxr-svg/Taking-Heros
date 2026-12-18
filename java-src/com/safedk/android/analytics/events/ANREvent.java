package com.safedk.android.analytics.events;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.events.base.StatsEventWithJSONObject;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ANREvent extends StatsEventWithJSONObject implements Serializable {
    private static final String a = "ANREvent";
    private static final String b = "count";
    private static final long serialVersionUID = 0;
    private String c;
    private int d;

    public ANREvent(String sdk, JSONObject report, String stackTraceHash) {
        super(sdk, StatsCollector.EventType.ANR, report);
        this.d = 0;
        this.c = stackTraceHash;
        this.d = 1;
        this.C = SafeDK.getInstance().c(sdk);
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType a() {
        return StatsCollector.EventType.ANR;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String b() {
        return a() + this.B + this.c + h();
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public void a(StatsEvent statsEvent) {
        this.d++;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEventWithJSONObject, com.safedk.android.analytics.events.base.StatsEvent
    public JSONObject c() {
        JSONObject jSONObjectC;
        JSONException e;
        try {
            jSONObjectC = super.c();
            try {
                jSONObjectC.put("count", this.d);
                if (!TextUtils.isEmpty(this.C)) {
                    jSONObjectC.put(GeneralPropertiesWorker.SDK_VERSION, this.C);
                }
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
