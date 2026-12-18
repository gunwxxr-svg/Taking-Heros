package com.hyprmx.android.sdk.utility;

import com.hyprmx.android.sdk.ApiHelperImpl;
import okhttp3.hyprmx.Callback;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class CTASharingRequest {
    private String a;

    public CTASharingRequest(String viewingId) {
        Utils.assertRunningOnMainThread();
        this.a = viewingId;
    }

    public void enqueue(Callback callback) {
        Utils.assertRunningOnMainThread();
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.a != null) {
                jSONObject.put(ApiHelperImpl.PARAM_VIEWING_ID, this.a);
            }
            jSONObject.put("bypass_redirect", "0");
            jSONObject.put("sharing_category", "cta");
        } catch (JSONException e) {
            Utils.assertThisShouldNeverBeCalled(e.getMessage());
        }
        HttpRequest.createPost(HyprMXProperties.getBaseUrl() + "/sharings/create", jSONObject).enqueue(callback);
    }
}
