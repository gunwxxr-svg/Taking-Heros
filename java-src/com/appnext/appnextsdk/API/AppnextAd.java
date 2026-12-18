package com.appnext.appnextsdk.API;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class AppnextAd extends com.appnext.core.AppnextAd implements Serializable {
    protected AppnextAd(com.appnext.core.AppnextAd appnextAd) {
        super(appnextAd);
    }

    public String getImageURLWide() {
        return getWideImageURL();
    }

    protected void setImageURLWide(String str) {
        setWideImageURL(str);
    }

    @Override // com.appnext.core.AppnextAd
    protected String getBpub() {
        return super.getBpub();
    }

    @Override // com.appnext.core.AppnextAd
    protected String getEpub() {
        return super.getEpub();
    }

    @Override // com.appnext.core.AppnextAd
    protected String getZoneID() {
        return super.getZoneID();
    }

    @Override // com.appnext.core.AppnextAd
    protected String getAppURL() {
        return super.getAppURL();
    }

    @Override // com.appnext.core.AppnextAd
    protected String getImpressionURL() {
        return super.getImpressionURL();
    }

    @Override // com.appnext.core.i
    protected String getPlacementID() {
        return super.getPlacementID();
    }

    @Override // com.appnext.core.i
    protected void setPlacementID(String str) {
        super.setPlacementID(str);
    }

    @Override // com.appnext.core.AppnextAd
    protected String getCampaignGoal() {
        return super.getCampaignGoal();
    }

    @Override // com.appnext.core.AppnextAd
    public String getButtonText() {
        return super.getButtonText();
    }

    @Override // com.appnext.core.AppnextAd
    protected String getWebview() {
        return super.getWebview();
    }

    @Override // com.appnext.core.AppnextAd
    protected String getCptList() {
        return super.getCptList();
    }
}
