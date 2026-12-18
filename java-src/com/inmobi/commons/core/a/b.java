package com.inmobi.commons.core.a;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CrashConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends com.inmobi.commons.core.configs.a {
    private static final String m = null;
    public String a = "https://crash-metrics.sdk.inmobi.com/trace";
    long b = 0;
    int c = 3;
    int d = 50;
    long e = 2592000;
    long f = 86400;
    boolean g = false;
    boolean h = false;
    JSONObject i;
    JSONObject j;
    a k;
    a l;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/a/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/a/b;-><clinit>()V");
            safedk_b_clinit_d1dae9fdfaef8d522526cde3aacbd144();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/a/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_d1dae9fdfaef8d522526cde3aacbd144() {
        m = b.class.getSimpleName();
    }

    public b() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("retryInterval", 10L);
            jSONObject2.put("maxBatchSize", 1);
            jSONObject.put("wifi", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("retryInterval", 10L);
            jSONObject3.put("maxBatchSize", 1);
            jSONObject.put("others", jSONObject3);
            b(jSONObject);
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("enabled", false);
            jSONObject5.put("samplingFactor", 0);
            jSONObject4.put("catchEvent", jSONObject5);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("enabled", false);
            jSONObject6.put("samplingFactor", 0);
            jSONObject4.put("crashEvent", jSONObject6);
            c(jSONObject4);
        } catch (JSONException e) {
        }
    }

    @Override // com.inmobi.commons.core.configs.a
    public final String a() {
        return "crashReporting";
    }

    @Override // com.inmobi.commons.core.configs.a
    public final boolean c() {
        if (this.a.trim().length() != 0) {
            return (this.a.startsWith("http://") || this.a.startsWith("https://")) && this.f >= this.b && this.f <= this.e && this.e >= this.b && this.k.a() && this.l.a() && this.b >= 0 && this.c >= 0 && this.f > 0 && this.e > 0 && this.d > 0;
        }
        return false;
    }

    private void b(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
            a aVar = new a();
            aVar.a = jSONObject2.getLong("retryInterval");
            aVar.b = jSONObject2.getInt("maxBatchSize");
            switch (next) {
                case "wifi":
                    this.l = aVar;
                    break;
                case "mobile":
                case "others":
                default:
                    this.k = aVar;
                    break;
            }
        }
    }

    private void c(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            switch (next) {
                case "catchEvent":
                    this.j = jSONObject.getJSONObject(next);
                    break;
                case "crashEvent":
                    this.i = jSONObject.getJSONObject(next);
                    break;
            }
        }
    }

    @Override // com.inmobi.commons.core.configs.a
    public final void a(JSONObject jSONObject) throws JSONException {
        super.a(jSONObject);
        this.a = jSONObject.getString("url");
        this.b = jSONObject.getLong("processingInterval");
        this.c = jSONObject.getInt("maxRetryCount");
        this.d = jSONObject.getInt("maxEventsToPersist");
        this.e = jSONObject.getLong("eventTTL");
        this.f = jSONObject.getLong("txLatency");
        this.g = jSONObject.getBoolean("crashEnabled");
        this.h = jSONObject.getBoolean("catchEnabled");
        b(jSONObject.getJSONObject("networkType"));
        c(jSONObject.getJSONObject("telemetry"));
    }

    @Override // com.inmobi.commons.core.configs.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        new JSONObject();
        jSONObjectB.put("url", this.a);
        jSONObjectB.put("processingInterval", this.b);
        jSONObjectB.put("maxRetryCount", this.c);
        jSONObjectB.put("maxEventsToPersist", this.d);
        jSONObjectB.put("eventTTL", this.e);
        jSONObjectB.put("txLatency", this.f);
        jSONObjectB.put("crashEnabled", this.g);
        jSONObjectB.put("catchEnabled", this.h);
        JSONObject jSONObject = new JSONObject();
        a aVar = this.l;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("retryInterval", aVar.a);
        jSONObject2.put("maxBatchSize", aVar.b);
        jSONObject.put("wifi", jSONObject2);
        a aVar2 = this.k;
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("retryInterval", aVar2.a);
        jSONObject3.put("maxBatchSize", aVar2.b);
        jSONObject.put("others", jSONObject3);
        jSONObjectB.put("networkType", jSONObject);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("crashEvent", this.i);
        jSONObject4.put("catchEvent", this.j);
        jSONObjectB.put("telemetry", jSONObject4);
        return jSONObjectB;
    }

    @Override // com.inmobi.commons.core.configs.a
    public final com.inmobi.commons.core.configs.a d() {
        return new b();
    }

    /* JADX INFO: compiled from: CrashConfig.java */
    /* JADX INFO: loaded from: classes4.dex */
    public final class a {
        long a;
        int b;

        public a() {
        }

        public final boolean a() {
            return this.b <= b.this.d && this.a > 0 && this.b > 0;
        }
    }
}
