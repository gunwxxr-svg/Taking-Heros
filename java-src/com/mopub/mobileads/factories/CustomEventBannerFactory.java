package com.mopub.mobileads.factories;

import com.mopub.mobileads.CustomEventBanner;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public class CustomEventBannerFactory {
    private static CustomEventBannerFactory instance;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/factories/CustomEventBannerFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/factories/CustomEventBannerFactory;-><clinit>()V");
            safedk_CustomEventBannerFactory_clinit_1b3d4784a3296927c2a3b4cf1ac3acf5();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/factories/CustomEventBannerFactory;-><clinit>()V");
        }
    }

    static void safedk_CustomEventBannerFactory_clinit_1b3d4784a3296927c2a3b4cf1ac3acf5() {
        instance = new CustomEventBannerFactory();
    }

    public static CustomEventBanner create(String className) throws Exception {
        return instance.internalCreate(className);
    }

    @Deprecated
    public static void setInstance(CustomEventBannerFactory factory) {
        instance = factory;
    }

    protected CustomEventBanner internalCreate(String className) throws Exception {
        Constructor<?> bannerConstructor = Class.forName(className).asSubclass(CustomEventBanner.class).getDeclaredConstructor((Class[]) null);
        bannerConstructor.setAccessible(true);
        return (CustomEventBanner) bannerConstructor.newInstance(new Object[0]);
    }
}
