package com.inmobi.signals.activityrecognition;

import com.mintegral.msdk.base.entity.CampaignEx;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ActivityInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String a = null;
    private int b;
    private long c;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/activityrecognition/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/activityrecognition/a;-><clinit>()V");
            safedk_a_clinit_cc2e77fb97de8e2131e4aa063b57092e();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/activityrecognition/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_cc2e77fb97de8e2131e4aa063b57092e() {
        a = a.class.getSimpleName();
    }

    a(int i, long j) {
        this.b = i;
        this.c = j;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(i.N, this.b);
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, this.c);
        } catch (JSONException e) {
        }
        return jSONObject;
    }
}
