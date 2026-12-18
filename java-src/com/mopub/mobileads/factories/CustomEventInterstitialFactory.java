package com.mopub.mobileads.factories;

import com.mopub.mobileads.CustomEventInterstitial;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public class CustomEventInterstitialFactory {
    private static CustomEventInterstitialFactory instance;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/factories/CustomEventInterstitialFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/factories/CustomEventInterstitialFactory;-><clinit>()V");
            safedk_CustomEventInterstitialFactory_clinit_34d4aacf1d597179847caf160ac0fea2();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/factories/CustomEventInterstitialFactory;-><clinit>()V");
        }
    }

    static void safedk_CustomEventInterstitialFactory_clinit_34d4aacf1d597179847caf160ac0fea2() {
        instance = new CustomEventInterstitialFactory();
    }

    public static CustomEventInterstitial create(String className) throws Exception {
        return instance.internalCreate(className);
    }

    @Deprecated
    public static void setInstance(CustomEventInterstitialFactory factory) {
        instance = factory;
    }

    protected CustomEventInterstitial internalCreate(String className) throws Exception {
        Constructor<?> interstitialConstructor = Class.forName(className).asSubclass(CustomEventInterstitial.class).getDeclaredConstructor((Class[]) null);
        interstitialConstructor.setAccessible(true);
        return (CustomEventInterstitial) interstitialConstructor.newInstance(new Object[0]);
    }
}
