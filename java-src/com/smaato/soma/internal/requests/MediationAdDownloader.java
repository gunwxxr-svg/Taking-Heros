package com.smaato.soma.internal.requests;

import com.smaato.soma.mediation.MediationNetworkInfo;

/* JADX INFO: loaded from: classes4.dex */
public class MediationAdDownloader {
    private String mCustomEventClassName;
    private MediationNetworkInfo mMediationNetworkInfo;

    MediationAdDownloader() {
    }

    public MediationAdDownloader(String customEventCLassName, MediationNetworkInfo mediationNetworkInfo) {
        this.mCustomEventClassName = customEventCLassName;
        this.mMediationNetworkInfo = mediationNetworkInfo;
    }

    public void load() {
    }
}
