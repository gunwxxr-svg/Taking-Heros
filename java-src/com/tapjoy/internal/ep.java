package com.tapjoy.internal;

import com.outfit7.funnetworks.AppleConstantsExtended;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ep extends et {
    private static final String c = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ep;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ep;-><clinit>()V");
            safedk_ep_clinit_2bd0dc130b85e70bf0286ce28202ba87();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ep;-><clinit>()V");
        }
    }

    static void safedk_ep_clinit_2bd0dc130b85e70bf0286ce28202ba87() {
        c = ep.class.getSimpleName();
    }

    public ep(String str, String str2) {
        super(str, str2, AppleConstantsExtended.kEventSmsOpenedAd);
    }

    public final fh.a a(String str, JSONObject jSONObject) {
        return a(str, a(jSONObject), b(jSONObject));
    }

    public final fh.a b(String str, JSONObject jSONObject) {
        return b(str, a(jSONObject), b(jSONObject));
    }

    public static Map a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(TJAdUnitConstants.String.USAGE_TRACKER_DIMENSIONS);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject2.get(next));
                }
            } catch (JSONException e) {
                TapjoyLog.d(c, "Unable to getAdUnitDimensions. Invalid params: " + e);
            }
        }
        return map;
    }

    public static Map b(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(TJAdUnitConstants.String.USAGE_TRACKER_VALUES);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, Long.valueOf(jSONObject2.getLong(next)));
                }
            } catch (JSONException e) {
                TapjoyLog.d(c, "Unable to getAdUnitValues. Invalid params: " + e);
            }
        }
        return map;
    }
}
