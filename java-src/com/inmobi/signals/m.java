package com.inmobi.signals;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: IceWifiSample.java */
/* JADX INFO: loaded from: classes4.dex */
public class m {
    private static final String d = null;
    com.inmobi.signals.b.a a;
    List<com.inmobi.signals.b.a> b;
    Map<String, String> c;
    private long e = Calendar.getInstance().getTimeInMillis();

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/m;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/m;-><clinit>()V");
            safedk_m_clinit_08d11c33ad4ecca0e23f20c48993ae27();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/m;-><clinit>()V");
        }
    }

    static void safedk_m_clinit_08d11c33ad4ecca0e23f20c48993ae27() {
        d = m.class.getSimpleName();
    }

    m() {
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, this.e);
            if (this.c != null && !this.c.isEmpty()) {
                for (Map.Entry<String, String> entry : this.c.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            if (this.a != null) {
                jSONObject.put("c-ap", this.a.a());
            }
            JSONArray jSONArray = new JSONArray();
            if (this.b != null) {
                for (int i = 0; i < this.b.size(); i++) {
                    jSONArray.put(this.b.get(i).a());
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("v-ap", jSONArray);
                }
            }
        } catch (JSONException e) {
        }
        return jSONObject;
    }
}
