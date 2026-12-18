package com.inmobi.rendering.mraid;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ResizeProperties.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {
    private static final String g = null;
    int b;
    int c;
    int d = 0;
    int e = 0;
    String a = Constants.ForceClosePosition.TOP_RIGHT;
    boolean f = true;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/h;-><clinit>()V");
            safedk_h_clinit_caa03453e65834a49b17b73673f7a6a1();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_caa03453e65834a49b17b73673f7a6a1() {
        g = h.class.getSimpleName();
    }

    public static h a(String str, h hVar) {
        h hVar2 = new h();
        try {
            JSONObject jSONObject = new JSONObject(str);
            hVar2.b = jSONObject.getInt("width");
            hVar2.c = jSONObject.getInt("height");
            hVar2.d = jSONObject.getInt("offsetX");
            hVar2.e = jSONObject.getInt("offsetY");
            if (hVar != null) {
                hVar2.a = jSONObject.optString("customClosePosition", hVar.a);
                hVar2.f = jSONObject.optBoolean("allowOffscreen", hVar.f);
                return hVar2;
            }
            return hVar2;
        } catch (JSONException e) {
            return null;
        }
    }

    public final String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.b);
            jSONObject.put("height", this.c);
            jSONObject.put("customClosePosition", this.a);
            jSONObject.put("offsetX", this.d);
            jSONObject.put("offsetY", this.e);
            jSONObject.put("allowOffscreen", this.f);
            return jSONObject.toString();
        } catch (JSONException e) {
            return "";
        }
    }
}
