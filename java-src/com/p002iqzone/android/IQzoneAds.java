package com.p002iqzone.android;

import com.p002iqzone.p003postitial.AdEngine;
import iqzone.jd;

/* JADX INFO: loaded from: classes4.dex */
public class IQzoneAds {
    private IQzoneAds() {
    }

    public static void addUserData(String key, String value) {
        AdEngine.addUserData(key, value);
    }

    public static void updateGDPR(boolean consentAvailable, boolean gdprApplies) {
        jd.a(consentAvailable, gdprApplies);
    }
}
