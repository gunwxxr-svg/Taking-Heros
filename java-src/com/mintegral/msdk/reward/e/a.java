package com.mintegral.msdk.reward.e;

import com.mintegral.msdk.base.entity.CampaignUnit;

/* JADX INFO: compiled from: RewarLoadVideoResponseHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends c {
    public abstract void a(int i, String str);

    public abstract void a(CampaignUnit campaignUnit);

    @Override // com.mintegral.msdk.reward.e.c
    public final void b(CampaignUnit campaignUnit) {
        a(campaignUnit);
    }

    @Override // com.mintegral.msdk.reward.e.c
    public final void b(int i, String str) {
        a(i, str);
    }
}
