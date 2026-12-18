package com.applovin.impl.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class fz implements ai<JSONObject> {
    final /* synthetic */ fy a;

    fz(fy fyVar) {
        this.a = fyVar;
    }

    @Override // com.applovin.impl.sdk.ai
    public void a(int i) {
        this.a.e.e("TaskReportReward", "Failed to report reward for ad: " + this.a.a.getAdIdNumber() + " - error code: " + i);
    }

    @Override // com.applovin.impl.sdk.ai
    public void a(JSONObject jSONObject, int i) {
        this.a.e.d("TaskReportReward", "Reported reward successfully for ad: " + this.a.a.getAdIdNumber());
    }
}
