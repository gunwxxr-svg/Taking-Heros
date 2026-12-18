package com.safedk.android.analytics.events;

import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class UserDataEvent extends StatsEvent implements Serializable {
    public static final String a = "uri";
    public static final String b = "signature";
    private static final String c = "UserDataEvent";
    private final String d;
    private final String e;

    public UserDataEvent(String sdk, String methodSignature, String uri) {
        super(sdk, StatsCollector.EventType.UserDataAccess);
        this.e = uri;
        this.d = methodSignature;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType a() {
        return StatsCollector.EventType.UserDataAccess;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String b() {
        return a() + this.B + this.d + this.e;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public void a(StatsEvent statsEvent) {
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public JSONObject c() {
        JSONObject jSONObjectC;
        JSONException e;
        try {
            jSONObjectC = super.c();
            try {
                jSONObjectC.put("signature", this.d);
                jSONObjectC.put(a, this.e);
            } catch (JSONException e2) {
                e = e2;
                Logger.e(c, "Failed to create JSON for event", e);
            }
        } catch (JSONException e3) {
            jSONObjectC = null;
            e = e3;
        }
        return jSONObjectC;
    }
}
