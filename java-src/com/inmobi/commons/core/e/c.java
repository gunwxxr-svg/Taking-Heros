package com.inmobi.commons.core.e;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TelemetryComponentConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    int a;
    boolean b;
    private String c;
    private Map<String, a> d;

    /* JADX INFO: compiled from: TelemetryComponentConfig.java */
    /* JADX INFO: loaded from: classes3.dex */
    static final class a {
        String a;
        int b;
    }

    public c() {
        this.a = 0;
        this.c = "telemetry";
        this.b = false;
        this.d = new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0026 A[Catch: JSONException -> 0x00a4, TryCatch #0 {JSONException -> 0x00a4, blocks: (B:7:0x001c, B:10:0x0028, B:12:0x0032, B:15:0x003b, B:17:0x0046, B:18:0x004d, B:20:0x005e, B:21:0x0065, B:23:0x006b, B:25:0x0086, B:26:0x008d, B:30:0x00a1, B:29:0x009e, B:9:0x0026), top: B:34:0x001c }] */
    public c(String str, JSONObject jSONObject, c cVar) {
        String str2;
        this.a = 0;
        this.c = "telemetry";
        this.b = false;
        this.d = new HashMap();
        if (jSONObject == null) {
            a(str);
            return;
        }
        if (str != null) {
            try {
                if (str.trim().length() == 0) {
                    str2 = cVar.c;
                } else {
                    str2 = str;
                }
            } catch (JSONException e) {
                a(str);
                return;
            }
        } else {
            str2 = cVar.c;
        }
        this.c = str2;
        this.b = !jSONObject.has("enabled") || jSONObject.getBoolean("enabled");
        this.a = jSONObject.has("samplingFactor") ? jSONObject.getInt("samplingFactor") : cVar.a;
        this.d = new HashMap();
        if (jSONObject.has("events")) {
            JSONArray jSONArray = jSONObject.getJSONArray("events");
            for (int i = 0; i < jSONArray.length(); i++) {
                a aVar = new a();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                aVar.a = jSONObject2.getString("type");
                aVar.b = jSONObject2.has("samplingFactor") ? jSONObject2.getInt("samplingFactor") : this.a;
                this.d.put(aVar.a, aVar);
            }
        }
    }

    private void a(String str) {
        this.b = true;
        this.c = str;
    }
}
