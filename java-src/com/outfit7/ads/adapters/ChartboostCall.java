package com.outfit7.ads.adapters;

import com.chartboost.sdk.CBLocation;

/* JADX INFO: loaded from: classes2.dex */
public enum ChartboostCall {
    FIRST_CALL(CBLocation.LOCATION_GAME_SCREEN),
    SECOND_CALL(CBLocation.LOCATION_SETTINGS);

    private final String cbLocation;

    ChartboostCall(String cbLocation) {
        this.cbLocation = cbLocation;
    }

    public String getCbLocation() {
        return this.cbLocation;
    }
}
