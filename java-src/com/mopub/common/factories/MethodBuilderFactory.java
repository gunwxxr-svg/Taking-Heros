package com.mopub.common.factories;

import com.mopub.common.util.Reflection;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class MethodBuilderFactory {
    protected static MethodBuilderFactory instance;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/factories/MethodBuilderFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/factories/MethodBuilderFactory;-><clinit>()V");
            safedk_MethodBuilderFactory_clinit_e115f15863f57bd6e9bc2ffa8bbbb855();
            startTimeStats.stopMeasure("Lcom/mopub/common/factories/MethodBuilderFactory;-><clinit>()V");
        }
    }

    static void safedk_MethodBuilderFactory_clinit_e115f15863f57bd6e9bc2ffa8bbbb855() {
        instance = new MethodBuilderFactory();
    }

    @Deprecated
    public static void setInstance(MethodBuilderFactory factory) {
        instance = factory;
    }

    public static Reflection.MethodBuilder create(Object object, String methodName) {
        return instance.internalCreate(object, methodName);
    }

    protected Reflection.MethodBuilder internalCreate(Object object, String methodName) {
        return new Reflection.MethodBuilder(object, methodName);
    }
}
