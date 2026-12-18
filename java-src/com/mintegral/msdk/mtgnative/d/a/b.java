package com.mintegral.msdk.mtgnative.d.a;

import android.support.v4.app.NotificationCompat;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mintegral.msdk.out.Frame;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeResponseHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends com.mintegral.msdk.base.common.net.a.b {
    private int a;
    private long b;

    public abstract void a(int i, String str);

    public abstract void a(CampaignUnit campaignUnit);

    public abstract void b(List<Frame> list);

    @Override // com.mintegral.msdk.base.common.net.d
    public final /* synthetic */ void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (this.a != 0) {
            if (this.a == 1) {
                int iOptInt = jSONObject2.optInt("status");
                if (1 == iOptInt) {
                    a(System.currentTimeMillis() - this.b);
                    CampaignUnit campaignUnit = CampaignUnit.parseCampaignUnit(jSONObject2.optJSONObject("data"));
                    if (campaignUnit != null && campaignUnit.getListFrames() != null && campaignUnit.getListFrames().size() > 0) {
                        b(campaignUnit.getListFrames());
                        return;
                    } else {
                        a(iOptInt, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
                        return;
                    }
                }
                a(iOptInt, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
                return;
            }
            return;
        }
        int iOptInt2 = jSONObject2.optInt("status");
        if (1 == iOptInt2) {
            a(System.currentTimeMillis() - this.b);
            CampaignUnit campaignUnit2 = CampaignUnit.parseCampaignUnit(jSONObject2.optJSONObject("data"));
            if (campaignUnit2 != null && campaignUnit2.getAds() != null && campaignUnit2.getAds().size() > 0) {
                a(campaignUnit2);
                return;
            } else {
                a(iOptInt2, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
                return;
            }
        }
        a(iOptInt2, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
    }

    public final void h(int i) {
        this.a = i;
    }

    public final int g() {
        return this.a;
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final void a() {
        super.a();
        this.b = System.currentTimeMillis();
    }

    public void a(long j) {
    }

    @Override // com.mintegral.msdk.base.common.net.d
    public final void a(int i) {
        a(i, c(i));
    }
}
