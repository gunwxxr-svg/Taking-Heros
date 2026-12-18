package com.mintegral.msdk.c.b;

import android.support.v4.app.NotificationCompat;
import com.mintegral.msdk.base.entity.CampaignUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShortCutsResponseHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends com.mintegral.msdk.base.common.net.a.b {
    private long a;

    public abstract void a(CampaignUnit campaignUnit);

    public abstract void b(CampaignUnit campaignUnit);

    @Override // com.mintegral.msdk.base.common.net.d
    public final /* synthetic */ void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (1 == jSONObject2.optInt("status")) {
            System.currentTimeMillis();
            CampaignUnit campaignUnit = CampaignUnit.parseCampaignUnit(jSONObject2.optJSONObject("data"));
            if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                a(campaignUnit);
                return;
            } else {
                jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE);
                b(campaignUnit);
                return;
            }
        }
        jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE);
        b((CampaignUnit) null);
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final void a() {
        super.a();
        this.a = System.currentTimeMillis();
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final void a(int i) {
        b((CampaignUnit) null);
    }
}
