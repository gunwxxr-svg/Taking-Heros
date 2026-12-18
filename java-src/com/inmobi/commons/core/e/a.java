package com.inmobi.commons.core.e;

import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CatchEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.inmobi.commons.core.a.d {
    private static final String g = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/e/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/e/a;-><clinit>()V");
            safedk_a_clinit_223a22f5d4b2715eee5d221a03ca2dc7();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/e/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_223a22f5d4b2715eee5d221a03ca2dc7() {
        g = f.class.getSimpleName();
    }

    public a(Throwable th) {
        super("crashReporting", "catchEvent");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", th.getClass().getSimpleName());
            jSONObject.put("message", th.getMessage());
            jSONObject.put("stack", Log.getStackTraceString(th));
            jSONObject.put("thread", Thread.currentThread().getName());
            this.f = jSONObject.toString();
        } catch (JSONException e) {
            new StringBuilder("JSONException: ").append(e);
        }
    }
}
