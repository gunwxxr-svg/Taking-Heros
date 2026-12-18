package com.inmobi.signals.b;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WifiInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static final String e = null;
    public long a;
    String b;
    int c;
    int d;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/b/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/b/a;-><clinit>()V");
            safedk_a_clinit_ce469232cdee5a55790b8133239f4ed9();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/b/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_ce469232cdee5a55790b8133239f4ed9() {
        e = a.class.getSimpleName();
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bssid", this.a);
            jSONObject.put("essid", this.b);
        } catch (JSONException e2) {
        }
        return jSONObject;
    }
}
