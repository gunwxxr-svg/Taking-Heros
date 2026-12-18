package com.inmobi.signals;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CarbGetListNetworkResponse.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final String e = null;
    String c;
    private com.inmobi.commons.core.network.d f;
    boolean a = true;
    int d = 0;
    List<d> b = new ArrayList();

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/c;-><clinit>()V");
            safedk_c_clinit_19506a1309b7fe5814add14bb4c273ea();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_19506a1309b7fe5814add14bb4c273ea() {
        e = c.class.getSimpleName();
    }

    public c(com.inmobi.commons.core.network.d dVar) {
        this.f = dVar;
        a();
        if (this.a) {
            try {
                com.inmobi.commons.core.e.b.a().a(new com.inmobi.commons.core.e.f("signals", "InvalidCarbGetResponse"));
            } catch (Exception e2) {
                new StringBuilder("Error in submitting telemetry event : (").append(e2.getMessage()).append(")");
            }
        }
    }

    private void a() {
        if (!this.f.a()) {
            try {
                JSONObject jSONObject = new JSONObject(this.f.b());
                if (jSONObject.getBoolean("success")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    this.c = jSONObject2.getString("req_id");
                    JSONArray jSONArray = jSONObject2.getJSONArray("p_apps");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                        String strOptString = jSONObject3.optString("bid", null);
                        String strOptString2 = jSONObject3.optString("inm_id", null);
                        if (strOptString != null && strOptString2 != null && strOptString2.trim().length() > 0) {
                            this.b.add(new d(strOptString, strOptString2));
                        }
                        this.d = i + 1;
                    }
                } else {
                    new StringBuilder("Error response for Carb list received. Error code:").append(jSONObject.optInt(IronSourceConstants.ERROR_CODE_KEY));
                }
                this.a = false;
                return;
            } catch (JSONException e2) {
                return;
            }
        }
        new StringBuilder("Error response for Carb list received. Error code:").append(this.f.b.a);
    }
}
