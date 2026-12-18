package com.mopub.mobileads.factories;

import android.content.Context;
import com.mopub.mobileads.VastManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class VastManagerFactory {
    protected static VastManagerFactory instance;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/factories/VastManagerFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/factories/VastManagerFactory;-><clinit>()V");
            safedk_VastManagerFactory_clinit_f6e8fc66e78c7bdd0e8988f119f2bed9();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/factories/VastManagerFactory;-><clinit>()V");
        }
    }

    static void safedk_VastManagerFactory_clinit_f6e8fc66e78c7bdd0e8988f119f2bed9() {
        instance = new VastManagerFactory();
    }

    public static VastManager create(Context context) {
        return instance.internalCreate(context, true);
    }

    public static VastManager create(Context context, boolean preCacheVideo) {
        return instance.internalCreate(context, preCacheVideo);
    }

    public VastManager internalCreate(Context context, boolean preCacheVideo) {
        return new VastManager(context, preCacheVideo);
    }

    @Deprecated
    public static void setInstance(VastManagerFactory factory) {
        instance = factory;
    }
}
