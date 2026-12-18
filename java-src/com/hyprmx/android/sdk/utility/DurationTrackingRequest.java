package com.hyprmx.android.sdk.utility;

import com.hyprmx.android.sdk.ApiHelperImpl;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.Callback;
import okhttp3.hyprmx.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class DurationTrackingRequest {
    private static final String a = null;
    private String b;
    private String c;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/DurationTrackingRequest;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/DurationTrackingRequest;-><clinit>()V");
            safedk_DurationTrackingRequest_clinit_a7460e16f083a7fe518fab31f72af558();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/DurationTrackingRequest;-><clinit>()V");
        }
    }

    static void safedk_DurationTrackingRequest_clinit_a7460e16f083a7fe518fab31f72af558() {
        a = HyprMXProperties.getBaseUrl();
    }

    public DurationTrackingRequest(String token, String viewingId) {
        Utils.assertRunningOnMainThread();
        this.b = token;
        this.c = viewingId;
    }

    public void enqueue(String duration) {
        Utils.assertRunningOnMainThread();
        if (duration != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", duration);
                jSONObject.put(ApiHelperImpl.PARAM_DISTRIBUTORID, HyprMXHelper.getInstance().getDistributorId());
                jSONObject.put(ApiHelperImpl.PARAM_UID, HyprMXHelper.getInstance().getUserId());
                jSONObject.put(SchemaSymbols.ATTVAL_TOKEN, this.b);
            } catch (JSONException e) {
                Utils.assertThisShouldNeverBeCalled(e.getMessage());
            }
            HttpRequest.createPut(a + "viewings/" + this.c, jSONObject).enqueue(new Callback() { // from class: com.hyprmx.android.sdk.utility.DurationTrackingRequest.1
                @Override // okhttp3.hyprmx.Callback
                public final void onFailure(Call call, IOException e2) {
                    HyprMXLog.d("Failed to fire duration tracking: " + e2.getMessage());
                }

                @Override // okhttp3.hyprmx.Callback
                public final void onResponse(Call call, Response response) throws IOException {
                    HyprMXLog.d("Fired duration tracking pixel: " + DurationTrackingRequest.this.c);
                }
            });
        }
    }
}
