package com.mopub.common.util;

import android.os.AsyncTask;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncTasks {
    private static Executor sExecutor;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/util/AsyncTasks;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/util/AsyncTasks;-><clinit>()V");
            safedk_AsyncTasks_clinit_d9c46412921a191ad33563fbf81613a3();
            startTimeStats.stopMeasure("Lcom/mopub/common/util/AsyncTasks;-><clinit>()V");
        }
    }

    static void safedk_AsyncTasks_clinit_d9c46412921a191ad33563fbf81613a3() {
        init();
    }

    private static void init() {
        sExecutor = AsyncTask.THREAD_POOL_EXECUTOR;
    }

    @VisibleForTesting
    public static void setExecutor(Executor executor) {
        sExecutor = executor;
    }

    public static <P> void safeExecuteOnExecutor(AsyncTask<P, ?, ?> asyncTask, P... params) {
        Preconditions.checkNotNull(asyncTask, "Unable to execute null AsyncTask.");
        Preconditions.checkUiThread("AsyncTask must be executed on the main thread");
        MoPubThreadBridge.asyncTaskExecuteOnExecutor(asyncTask, sExecutor, params);
    }
}
