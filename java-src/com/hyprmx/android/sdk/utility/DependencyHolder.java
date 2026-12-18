package com.hyprmx.android.sdk.utility;

import com.hyprmx.android.sdk.ApiHelper;
import com.hyprmx.android.sdk.HyprMXOfferHolder;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class DependencyHolder {
    private static DependencyHolder a;
    private HyprMXOfferHolder b;
    private ApiHelper c;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/DependencyHolder;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/DependencyHolder;-><clinit>()V");
            safedk_DependencyHolder_clinit_d91b9868bc8b699a81785402929233c2();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/DependencyHolder;-><clinit>()V");
        }
    }

    static void safedk_DependencyHolder_clinit_d91b9868bc8b699a81785402929233c2() {
        a = new DependencyHolder();
    }

    public static DependencyHolder getInstance() {
        return a;
    }

    public HyprMXOfferHolder getHyprMXOfferHolder() {
        return this.b;
    }

    public void setHyprMXOfferHolder(HyprMXOfferHolder hyprMXOfferHolder) {
        this.b = hyprMXOfferHolder;
    }

    public ApiHelper getApiHelper() {
        return this.c;
    }

    public void setApiHelper(ApiHelper apiHelper) {
        this.c = apiHelper;
    }
}
