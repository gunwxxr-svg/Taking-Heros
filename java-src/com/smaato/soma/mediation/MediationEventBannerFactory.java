package com.smaato.soma.mediation;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public class MediationEventBannerFactory {
    private static MediationEventBannerFactory instance;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/mediation/MediationEventBannerFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/mediation/MediationEventBannerFactory;-><clinit>()V");
            safedk_MediationEventBannerFactory_clinit_1a28c3a9f64ba1db689e82f13760eb8c();
            startTimeStats.stopMeasure("Lcom/smaato/soma/mediation/MediationEventBannerFactory;-><clinit>()V");
        }
    }

    static void safedk_MediationEventBannerFactory_clinit_1a28c3a9f64ba1db689e82f13760eb8c() {
        instance = new MediationEventBannerFactory();
    }

    public static MediationEventBanner create(String className) throws Exception {
        return instance.internalCreate(className);
    }

    @Deprecated
    public static void setInstance(MediationEventBannerFactory factory) {
        instance = factory;
    }

    protected MediationEventBanner internalCreate(String className) throws Exception {
        Constructor<?> bannerConstructor = Class.forName(className).asSubclass(MediationEventBanner.class).getDeclaredConstructor((Class[]) null);
        bannerConstructor.setAccessible(true);
        return (MediationEventBanner) bannerConstructor.newInstance(new Object[0]);
    }
}
