package com.adcolony.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchService;

/* JADX INFO: loaded from: classes.dex */
public class AdColonyAdSize {
    public static final AdColonyAdSize MEDIUM_RECTANGLE = null;
    static final AdColonyAdSize c = null;
    int a;
    int b;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyAdSize;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyAdSize;-><clinit>()V");
            safedk_AdColonyAdSize_clinit_ba2f91712934d138f590a335c5343a49();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyAdSize;-><clinit>()V");
        }
    }

    static void safedk_AdColonyAdSize_clinit_ba2f91712934d138f590a335c5343a49() {
        MEDIUM_RECTANGLE = new AdColonyAdSize(com.safedk.android.internal.c.a, 250);
        c = new AdColonyAdSize(FetchService.ACTION_LOGGING, 50);
    }

    public AdColonyAdSize(int width, int height) {
        this.a = width;
        this.b = height;
    }
}
