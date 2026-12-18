package com.mopub.mobileads.factories;

import android.content.Context;
import com.mopub.common.VisibleForTesting;
import com.mopub.mobileads.MoPubView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class MoPubViewFactory {
    protected static MoPubViewFactory instance;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/factories/MoPubViewFactory;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/factories/MoPubViewFactory;-><clinit>()V");
            safedk_MoPubViewFactory_clinit_98e8f696acea87208b74bdcb04774a86();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/factories/MoPubViewFactory;-><clinit>()V");
        }
    }

    static void safedk_MoPubViewFactory_clinit_98e8f696acea87208b74bdcb04774a86() {
        instance = new MoPubViewFactory();
    }

    @VisibleForTesting
    @Deprecated
    public static void setInstance(MoPubViewFactory factory) {
        instance = factory;
    }

    public static MoPubView create(Context context) {
        return instance.internalCreate(context);
    }

    protected MoPubView internalCreate(Context context) {
        return new MoPubView(context);
    }
}
