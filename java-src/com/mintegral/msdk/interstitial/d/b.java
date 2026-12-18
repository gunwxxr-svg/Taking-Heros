package com.mintegral.msdk.interstitial.d;

import com.mintegral.msdk.base.entity.CampaignUnit;

/* JADX INFO: compiled from: InterstitialLoadVideoResponseHandler.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends c {
    public abstract void a(int i, String str);

    public abstract void a(CampaignUnit campaignUnit);

    @Override // com.mintegral.msdk.interstitial.d.c
    public final void b(CampaignUnit campaignUnit) {
        a(campaignUnit);
    }

    @Override // com.mintegral.msdk.interstitial.d.c
    public final void b(int i, String str) {
        a(i, str);
    }
}
