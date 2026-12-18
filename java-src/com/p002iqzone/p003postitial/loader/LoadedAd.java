package com.p002iqzone.p003postitial.loader;

import iqzone.ab;
import iqzone.fq;
import iqzone.iw;

/* JADX INFO: loaded from: classes4.dex */
public class LoadedAd extends iw {
    private final int adType;
    private final ab refreshedAd;
    private final fq terminationType;

    public LoadedAd(ab refreshed, fq terminationType, int adType) {
        this.adType = adType;
        this.refreshedAd = refreshed;
        this.terminationType = terminationType;
    }

    public int getAdType() {
        return this.adType;
    }

    public fq getTerminationType() {
        return this.terminationType;
    }

    public ab getRefreshedAd() {
        return this.refreshedAd;
    }
}
