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

/* JADX INFO: compiled from: IceSample.java */
/* JADX INFO: loaded from: classes4.dex */
public class l {
    private static final String e = null;
    Map<String, Object> a;
    com.inmobi.commons.core.utilities.b.h b;
    List<m> c;
    List<com.inmobi.signals.activityrecognition.a> d;
    private long f = Calendar.getInstance().getTimeInMillis();

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/l;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/l;-><clinit>()V");
            safedk_l_clinit_1c1b420e3bc7fa1e5297eab0ccc4debd();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/l;-><clinit>()V");
        }
    }

    static void safedk_l_clinit_1c1b420e3bc7fa1e5297eab0ccc4debd() {
        e = l.class.getSimpleName();
    }

    l() {
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, this.f);
            if (this.a != null && !this.a.isEmpty()) {
                jSONObject.put("l", new JSONObject(this.a));
            }
            if (this.b != null) {
                jSONObject.put("s", this.b.b());
            }
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.c.size(); i++) {
                jSONArray.put(this.c.get(i).a());
            }
            if (jSONArray.length() > 0) {
                jSONObject.put(com.my.target.i.WIDTH, jSONArray);
            }
            if (this.d != null) {
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < this.d.size(); i2++) {
                    jSONArray2.put(this.d.get(i2).a());
                }
                if (jSONArray2.length() > 0) {
                    jSONObject.put("ar", jSONArray2);
                }
            }
        } catch (JSONException e2) {
        }
        return jSONObject;
    }
}
