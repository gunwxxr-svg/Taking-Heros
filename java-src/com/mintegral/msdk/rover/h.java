package com.mintegral.msdk.rover;

import org.json.JSONObject;

/* JADX INFO: compiled from: RoverResponseHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends com.mintegral.msdk.base.common.net.a.b {
    public abstract void a(RoverCampaignUnit roverCampaignUnit);

    @Override // com.mintegral.msdk.base.common.net.d
    public final /* synthetic */ void a(JSONObject jSONObject) {
        a(RoverCampaignUnit.parseCampaignUnit(jSONObject));
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final void a(int i) {
        new StringBuilder().append(i);
    }
}
