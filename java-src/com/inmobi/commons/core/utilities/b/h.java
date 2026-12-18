package com.inmobi.commons.core.utilities.b;

import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SessionInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {
    private static final String e = null;
    private static h f;
    private static Object g;
    public String a;
    public long b;
    public long c;
    boolean d;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/b/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/b/h;-><clinit>()V");
            safedk_h_clinit_07864ec451d67f8c71c713db7f73835c();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/b/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_07864ec451d67f8c71c713db7f73835c() {
        e = h.class.getSimpleName();
        g = new Object();
    }

    public static h a() {
        h hVar = f;
        if (hVar == null) {
            synchronized (g) {
                hVar = f;
                if (hVar == null) {
                    hVar = new h();
                    f = hVar;
                }
            }
        }
        return hVar;
    }

    private h() {
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BigQueryEvent.Builder.ParamKeys.SID, this.a);
            jSONObject.put("s-ts", this.b);
            jSONObject.put("e-ts", this.c);
        } catch (JSONException e2) {
        }
        return jSONObject;
    }

    public final void a(boolean z) {
        this.d = z;
        if (this.d) {
            return;
        }
        this.a = null;
        this.b = 0L;
        this.c = 0L;
    }
}
