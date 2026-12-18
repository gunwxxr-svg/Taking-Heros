package com.inmobi.rendering.mraid;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.my.target.aa;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OrientationProperties.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {
    private static String e;
    public String b = "none";
    public String c = TtmlNode.RIGHT;
    public boolean a = true;
    public String d = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/g;-><clinit>()V");
            safedk_g_clinit_4239d0fddec1a05c685fc31c502f0b64();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/g;-><clinit>()V");
        }
    }

    static void safedk_g_clinit_4239d0fddec1a05c685fc31c502f0b64() {
        e = g.class.getSimpleName();
    }

    public static g a(String str, g gVar) {
        g gVar2 = new g();
        gVar2.d = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            gVar2.b = jSONObject.optString(aa.c.bd, gVar.b);
            gVar2.a = jSONObject.optBoolean(aa.c.bc, gVar.a);
            gVar2.c = jSONObject.optString("direction", gVar.c);
            if (!gVar2.b.equals("portrait") && !gVar2.b.equals("landscape")) {
                gVar2.b = "none";
            }
            if (!gVar2.c.equals(TtmlNode.LEFT) && !gVar2.c.equals(TtmlNode.RIGHT)) {
                gVar2.c = TtmlNode.RIGHT;
                return gVar2;
            }
            return gVar2;
        } catch (JSONException e2) {
            return null;
        }
    }
}
