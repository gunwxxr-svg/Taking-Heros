package com.safedk.android.analytics.events.base;

import android.text.TextUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.internal.b;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.g;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class StatsEvent implements Serializable, Comparable<StatsEvent> {
    public static final String A = "application";
    private static final String a = "Event";
    private static final long serialVersionUID = 0;
    protected static final String u = "sdkVersion";
    protected static final String v = "sdk";
    protected static final String w = "sdkUid";
    protected static final String x = "isBackground";
    protected static final String y = "timestamp";
    protected static final String z = "eventType";
    protected String B;
    protected String C;
    protected StatsCollector.EventType D;
    protected boolean E = b.getInstance().isInBackground();
    protected long F = g.b(System.currentTimeMillis());
    protected int G = SafeDK.e();

    public abstract StatsCollector.EventType a();

    public abstract void a(StatsEvent statsEvent);

    public abstract String b();

    public StatsEvent(String sdk, StatsCollector.EventType eventType) {
        this.D = eventType;
        this.B = sdk;
    }

    public String e() {
        return this.B;
    }

    public long f() {
        return this.F;
    }

    public int g() {
        return this.G;
    }

    public void b(long j) {
        this.F = j;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk", this.B);
            String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(this.B);
            if (sdkUUIDByPackage == null) {
                sdkUUIDByPackage = this.B;
            }
            jSONObject.put(w, sdkUUIDByPackage);
            jSONObject.put(z, a().toString());
            jSONObject.put("timestamp", this.F);
            if (!TextUtils.isEmpty(this.C)) {
                jSONObject.put("sdkVersion", this.C);
            }
        } catch (JSONException e) {
            Logger.e(a, "Failed to create JSON for event", e);
        }
        return jSONObject;
    }

    public void b(StatsEvent statsEvent) {
        if (a() == statsEvent.a()) {
            a(statsEvent);
        } else {
            Logger.e(a, "Cannot aggregate events of different types");
        }
    }

    protected long h() {
        return g.c(this.F);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(StatsEvent statsEvent) {
        if (statsEvent == null) {
            throw new NullPointerException();
        }
        if (this.F == statsEvent.F) {
            return 0;
        }
        if (this.F < statsEvent.F) {
            return -1;
        }
        return 1;
    }
}
