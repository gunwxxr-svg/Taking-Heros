package com.safedk.android.analytics.events;

import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.a.c;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.events.base.StatsEventWithNetworkTechnology;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NetworkStatsEvent extends StatsEventWithNetworkTechnology implements Serializable {
    public static final String a = "host";
    public static final String b = "latency";
    public static final String c = "requestType";
    public static final String d = "requests";
    private static final String i = "NetworkStatsEvent";
    private static final long serialVersionUID = 0;
    private final String j;
    private long k;
    private String l;
    private int m;
    private Set<String> n;

    public NetworkStatsEvent(String sdk, String requestType, long latency, String url) {
        super(sdk, StatsCollector.EventType.Network);
        this.n = new HashSet();
        this.j = requestType;
        this.k = latency;
        this.l = a(url);
        this.m = 1;
    }

    long d() {
        return this.k;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public StatsCollector.EventType a() {
        return StatsCollector.EventType.Network;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public String b() {
        return a() + this.B + this.E + this.j + this.g + this.h + this.l + h();
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public void a(StatsEvent statsEvent) {
        this.k += ((NetworkStatsEvent) statsEvent).d();
        this.m++;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEventWithNetworkTechnology, com.safedk.android.analytics.events.base.StatsEvent
    public JSONObject c() {
        JSONObject jSONObjectC;
        JSONException e;
        try {
            jSONObjectC = super.c();
            try {
                jSONObjectC.put("isBackground", this.E);
                jSONObjectC.put(c, this.j);
                jSONObjectC.put(b, this.k);
                jSONObjectC.put("requests", this.m);
                if (this.l != null) {
                    jSONObjectC.put(a, this.l);
                }
            } catch (JSONException e2) {
                e = e2;
                Logger.e(i, "Failed to create JSON for event", e);
            }
        } catch (JSONException e3) {
            jSONObjectC = null;
            e = e3;
        }
        return jSONObjectC;
    }

    private static String a(String str) {
        if (str != null) {
            try {
                return new URL(str).getHost();
            } catch (MalformedURLException e) {
            } catch (Throwable th) {
                new c().b(th);
            }
        }
        return null;
    }
}
