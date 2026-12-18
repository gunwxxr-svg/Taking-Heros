package com.smaato.soma.mediation;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.interstitial.InterstitialBannerView;

/* JADX INFO: loaded from: classes.dex */
public class MediationEventInterstitialAdapterFactory {
    public static MediationEventInterstitialAdapterFactory instance;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/mediation/MediationEventInterstitialAdapterFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/mediation/MediationEventInterstitialAdapterFactory;-><clinit>()V");
            safedk_MediationEventInterstitialAdapterFactory_clinit_f70289216150ec95a1da5ab89a3ebb06();
            startTimeStats.stopMeasure("Lcom/smaato/soma/mediation/MediationEventInterstitialAdapterFactory;-><clinit>()V");
        }
    }

    static void safedk_MediationEventInterstitialAdapterFactory_clinit_f70289216150ec95a1da5ab89a3ebb06() {
        instance = new MediationEventInterstitialAdapterFactory();
    }

    @Deprecated
    public static void setInstance(MediationEventInterstitialAdapterFactory factory) {
        instance = factory;
    }

    public static MediationEventInterstitialAdapter create(InterstitialBannerView interstitialBannerView, String className, MediationNetworkInfo mediationNetworkInfo, MediationEventInterstitial.MediationEventInterstitialListener mediationEventInterstitialListener) {
        return instance.internalCreate(interstitialBannerView, className, mediationNetworkInfo, mediationEventInterstitialListener);
    }

    public MediationEventInterstitialAdapter internalCreate(InterstitialBannerView interstitialBannerView, String className, MediationNetworkInfo mediationNetworkInfo, MediationEventInterstitial.MediationEventInterstitialListener mediationEventInterstitialListener) {
        return new MediationEventInterstitialAdapter(interstitialBannerView, className, mediationNetworkInfo, mediationEventInterstitialListener);
    }
}
