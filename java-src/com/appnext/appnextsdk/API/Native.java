package com.appnext.appnextsdk.API;

import android.content.Context;
import com.appnext.core.Ad;
import com.appnext.core.callbacks.OnECPMLoaded;

/* JADX INFO: loaded from: classes.dex */
public class Native extends Ad {
    private static final String TID = "301";
    protected static final String VID = "2.3.0.469";

    public Native(Context context, String str) {
        super(context, str);
        a.ay().init(context);
    }

    @Override // com.appnext.core.Ad
    public void showAd() {
    }

    @Override // com.appnext.core.Ad
    public void loadAd() {
    }

    @Override // com.appnext.core.Ad
    public void getECPM(OnECPMLoaded onECPMLoaded) {
    }

    @Override // com.appnext.core.Ad
    public boolean isAdLoaded() {
        return false;
    }

    @Override // com.appnext.core.Ad
    public String getVID() {
        return "2.3.0.469";
    }

    @Override // com.appnext.core.Ad
    public String getTID() {
        return TID;
    }

    @Override // com.appnext.core.Ad
    public String getAUID() {
        return "500";
    }

    @Override // com.appnext.core.Ad
    protected int getCount() {
        return super.getCount();
    }

    @Override // com.appnext.core.Ad
    protected void setCount(int i) {
        super.setCount(i);
    }

    @Override // com.appnext.core.Ad
    protected void setAdRequest(com.appnext.core.b bVar) {
        super.setAdRequest(bVar);
    }

    @Override // com.appnext.core.Ad
    protected com.appnext.core.b getAdRequest() {
        return super.getAdRequest();
    }
}
