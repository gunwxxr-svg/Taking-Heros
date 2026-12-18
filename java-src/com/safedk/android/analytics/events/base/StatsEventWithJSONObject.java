package com.safedk.android.analytics.events.base;

import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.internal.b;
import com.safedk.android.utils.g;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class StatsEventWithJSONObject extends StatsEvent implements Serializable {
    private static final String a = "report";
    private transient JSONObject b;

    public StatsEventWithJSONObject(String sdk, StatsCollector.EventType eventType, JSONObject report) {
        super(sdk, eventType);
        this.D = eventType;
        this.B = sdk;
        this.E = b.getInstance().isInBackground();
        this.F = g.b(System.currentTimeMillis());
        this.G = SafeDK.e();
        this.b = report;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    public JSONObject c() {
        JSONObject jSONObjectC = null;
        try {
            jSONObjectC = super.c();
            jSONObjectC.put("report", this.b);
            return jSONObjectC;
        } catch (JSONException e) {
            return jSONObjectC;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        if (this.b != null) {
            objectOutputStream.writeObject(this.b.toString());
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        try {
            this.b = new JSONObject((String) objectInputStream.readObject());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
