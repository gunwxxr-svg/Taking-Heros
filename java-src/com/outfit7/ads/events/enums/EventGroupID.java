package com.outfit7.ads.events.enums;

import com.mintegral.msdk.base.entity.CampaignUnit;

/* JADX INFO: loaded from: classes2.dex */
public enum EventGroupID {
    ADS(CampaignUnit.JSON_KEY_ADS),
    ADS_SHOW("ads-show"),
    ADS_DEVEL_SHOW("ads-devel-show"),
    AD_SUMMARY("ad-summary"),
    ADS_DEVEL("ads-devel");

    private final String value;

    EventGroupID(String value) {
        this.value = value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
