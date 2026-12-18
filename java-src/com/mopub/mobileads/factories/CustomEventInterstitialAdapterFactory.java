package com.mopub.mobileads.factories;

import com.mopub.common.AdReport;
import com.mopub.mobileads.CustomEventInterstitialAdapter;
import com.mopub.mobileads.MoPubInterstitial;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CustomEventInterstitialAdapterFactory {
    protected static CustomEventInterstitialAdapterFactory instance;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/factories/CustomEventInterstitialAdapterFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/factories/CustomEventInterstitialAdapterFactory;-><clinit>()V");
            safedk_CustomEventInterstitialAdapterFactory_clinit_fe174afe52f395e04386af30e60c0869();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/factories/CustomEventInterstitialAdapterFactory;-><clinit>()V");
        }
    }

    static void safedk_CustomEventInterstitialAdapterFactory_clinit_fe174afe52f395e04386af30e60c0869() {
        instance = new CustomEventInterstitialAdapterFactory();
    }

    @Deprecated
    public static void setInstance(CustomEventInterstitialAdapterFactory factory) {
        instance = factory;
    }

    public static CustomEventInterstitialAdapter create(MoPubInterstitial moPubInterstitial, String className, Map<String, String> serverExtras, long broadcastIdentifier, AdReport adReport) {
        return instance.internalCreate(moPubInterstitial, className, serverExtras, broadcastIdentifier, adReport);
    }

    protected CustomEventInterstitialAdapter internalCreate(MoPubInterstitial moPubInterstitial, String className, Map<String, String> serverExtras, long broadcastIdentifier, AdReport adReport) {
        return new CustomEventInterstitialAdapter(moPubInterstitial, className, serverExtras, broadcastIdentifier, adReport);
    }
}
