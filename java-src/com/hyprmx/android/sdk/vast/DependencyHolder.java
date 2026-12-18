package com.hyprmx.android.sdk.vast;

import com.hyprmx.android.sdk.ApiHelper;
import com.hyprmx.android.sdk.CacheManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class DependencyHolder {
    private static DependencyHolder a;
    private ApiHelper b;
    private CacheManager c;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/vast/DependencyHolder;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/vast/DependencyHolder;-><clinit>()V");
            safedk_DependencyHolder_clinit_ff5795e30eb3f738cf29475e871081a6();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/vast/DependencyHolder;-><clinit>()V");
        }
    }

    static void safedk_DependencyHolder_clinit_ff5795e30eb3f738cf29475e871081a6() {
        a = new DependencyHolder();
    }

    public static DependencyHolder getInstance() {
        return a;
    }

    public ApiHelper getApiHelper() {
        return this.b;
    }

    public void setApiHelper(ApiHelper apiHelper) {
        this.b = apiHelper;
    }

    public CacheManager getCacheManager() {
        return this.c;
    }

    public void setCacheManager(CacheManager cacheManager) {
        this.c = cacheManager;
    }
}
