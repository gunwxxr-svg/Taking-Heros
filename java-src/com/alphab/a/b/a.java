package com.alphab.a.b;

import android.text.TextUtils;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.ParseException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AlphabJSONObjectHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends com.mintegral.msdk.base.common.net.d<JSONObject> {
    public static void safedk_h_a_08ef44cb12cc6b6d44208645d8c45741(String p0, Throwable p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/Throwable;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/Throwable;)V");
            h.a(p0, p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->a(Ljava/lang/String;Ljava/lang/Throwable;)V");
        }
    }

    public static void safedk_h_d_113c6bc832dccb15e56216db558053d3(String p0, String p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/h;->d(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/h;->d(Ljava/lang/String;Ljava/lang/String;)V");
            h.d(p0, p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/h;->d(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.mintegral.msdk.base.common.net.g
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JSONObject b(HttpEntity httpEntity) throws Exception {
        try {
            return a(httpEntity);
        } catch (JSONException e) {
            safedk_h_a_08ef44cb12cc6b6d44208645d8c45741("JSONObjectResponseHandler", e);
            return null;
        }
    }

    @Override // com.mintegral.msdk.base.common.net.d
    protected final JSONObject a(HttpEntity httpEntity) throws ParseException, JSONException, IOException {
        String strB = "";
        try {
            String strC = c(httpEntity);
            if (TextUtils.isEmpty(strC) || strC.length() <= 1) {
                return null;
            }
            strB = com.alphab.a.a.b(strC);
            return new JSONObject(strB);
        } catch (Exception e) {
            e.printStackTrace();
            safedk_h_d_113c6bc832dccb15e56216db558053d3("JSONObjectResponseHandler", "wrong json  : " + strB);
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            safedk_h_d_113c6bc832dccb15e56216db558053d3("JSONObjectResponseHandler", "wrong json : " + strB);
            return null;
        }
    }
}
