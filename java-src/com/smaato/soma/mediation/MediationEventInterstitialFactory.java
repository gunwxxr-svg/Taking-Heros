package com.smaato.soma.mediation;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public class MediationEventInterstitialFactory {
    private static MediationEventInterstitialFactory instance;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/mediation/MediationEventInterstitialFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/mediation/MediationEventInterstitialFactory;-><clinit>()V");
            safedk_MediationEventInterstitialFactory_clinit_1ab7c91018e38def1be6880c5aa338bf();
            startTimeStats.stopMeasure("Lcom/smaato/soma/mediation/MediationEventInterstitialFactory;-><clinit>()V");
        }
    }

    static void safedk_MediationEventInterstitialFactory_clinit_1ab7c91018e38def1be6880c5aa338bf() {
        instance = new MediationEventInterstitialFactory();
    }

    public static MediationEventInterstitial create(String className) throws Exception {
        return instance.internalCreate(className);
    }

    @Deprecated
    public static void setInstance(MediationEventInterstitialFactory factory) {
        instance = factory;
    }

    protected MediationEventInterstitial internalCreate(String className) throws Exception {
        Constructor<?> interstitialConstructor = Class.forName(className).asSubclass(MediationEventInterstitial.class).getDeclaredConstructor((Class[]) null);
        interstitialConstructor.setAccessible(true);
        return (MediationEventInterstitial) interstitialConstructor.newInstance(new Object[0]);
    }
}
