package com.safedk.android.analytics.events.base;

import com.safedk.android.analytics.NetworkStateManager;
import com.safedk.android.analytics.StatsCollector;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class StatsEventWithNetworkTechnology extends StatsEvent {
    public static final String e = "technologyType";
    public static final String f = "isRomaing";
    private static final long serialVersionUID = 0;
    protected NetworkStateManager.NetworkTechnologyType g;
    protected boolean h;

    public StatsEventWithNetworkTechnology(String sdk, StatsCollector.EventType eventType) {
        super(sdk, eventType);
        this.g = NetworkStateManager.a();
        this.h = NetworkStateManager.b();
    }

    public void a(NetworkStateManager.NetworkTechnologyType networkTechnologyType) {
        this.g = networkTechnologyType;
    }

    public void a(boolean z) {
        this.h = z;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public JSONObject c() {
        JSONObject jSONObjectC = null;
        try {
            jSONObjectC = super.c();
            jSONObjectC.put(e, this.g);
            jSONObjectC.put(f, this.h);
            return jSONObjectC;
        } catch (JSONException e2) {
            return jSONObjectC;
        }
    }
}
