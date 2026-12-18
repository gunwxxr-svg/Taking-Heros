package com.mintegral.msdk.interstitial.d;

import android.support.v4.app.NotificationCompat;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mintegral.msdk.base.utils.h;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialResponseHandler.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends com.mintegral.msdk.base.common.net.a.b {
    private int a;
    private long b;

    public abstract void b(int i, String str);

    public abstract void b(CampaignUnit campaignUnit);

    @Override // com.mintegral.msdk.base.common.net.d
    public final /* synthetic */ void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (this.a != 0) {
            if (this.a == 1) {
                h.d("", "content frames = " + jSONObject2);
                int iOptInt = jSONObject2.optInt("status");
                if (1 == iOptInt) {
                    System.currentTimeMillis();
                    CampaignUnit campaignUnit = CampaignUnit.parseCampaignUnit(jSONObject2.optJSONObject("data"));
                    if (campaignUnit != null && campaignUnit.getListFrames() != null && campaignUnit.getListFrames().size() > 0) {
                        campaignUnit.getListFrames();
                        return;
                    } else {
                        b(iOptInt, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
                        return;
                    }
                }
                b(iOptInt, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
                return;
            }
            return;
        }
        h.d("", "content = " + jSONObject2);
        int iOptInt2 = jSONObject2.optInt("status");
        if (1 == iOptInt2) {
            System.currentTimeMillis();
            CampaignUnit campaignUnit2 = CampaignUnit.parseCampaignUnit(jSONObject2.optJSONObject("data"));
            if (campaignUnit2 != null && campaignUnit2.getAds() != null && campaignUnit2.getAds().size() > 0) {
                b(campaignUnit2);
                return;
            } else {
                b(iOptInt2, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
                return;
            }
        }
        b(iOptInt2, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final void a() {
        super.a();
        this.b = System.currentTimeMillis();
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final void a(int i) {
        h.d("", "errorCode = " + i);
        b(i, c(i));
    }
}
