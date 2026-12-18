package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.ApiHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class DependencyHolder {
    private static DependencyHolder instance;
    private ApiHelper apiHelper;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/api/data/DependencyHolder;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/api/data/DependencyHolder;-><clinit>()V");
            safedk_DependencyHolder_clinit_db2b1f9ff1a161d876a5a8847b667462();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/api/data/DependencyHolder;-><clinit>()V");
        }
    }

    static void safedk_DependencyHolder_clinit_db2b1f9ff1a161d876a5a8847b667462() {
        instance = new DependencyHolder();
    }

    public static DependencyHolder getInstance() {
        return instance;
    }

    public ApiHelper getApiHelper() {
        return this.apiHelper;
    }

    public void setApiHelper(ApiHelper apiHelper) {
        this.apiHelper = apiHelper;
    }
}
