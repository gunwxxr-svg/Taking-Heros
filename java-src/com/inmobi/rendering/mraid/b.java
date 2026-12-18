package com.inmobi.rendering.mraid;

import com.my.target.ab;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ExpandProperties.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    private static final String d = null;
    public boolean b;
    public String c;
    private int e = com.inmobi.commons.core.utilities.b.c.a().a;
    private int f = com.inmobi.commons.core.utilities.b.c.a().b;
    public boolean a = false;
    private boolean g = true;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/b;-><clinit>()V");
            safedk_b_clinit_a2069b3aece70fcb62b84de9aad9b36d();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_a2069b3aece70fcb62b84de9aad9b36d() {
        d = b.class.getSimpleName();
    }

    public b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", this.e);
            jSONObject.put("height", this.f);
            jSONObject.put(ab.bp, this.a);
            jSONObject.put("isModal", this.g);
        } catch (JSONException e) {
            new StringBuilder("Exception in composing ExpandProperties: ").append(e.getMessage());
        }
        this.c = jSONObject.toString();
    }

    public static b a(String str) {
        b bVar = new b();
        bVar.c = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            bVar.g = true;
            if (jSONObject.has(ab.bp)) {
                bVar.b = true;
            }
            bVar.a = jSONObject.optBoolean(ab.bp, false);
        } catch (JSONException e) {
        }
        return bVar;
    }
}
