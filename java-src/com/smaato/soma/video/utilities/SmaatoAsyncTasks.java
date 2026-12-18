package com.smaato.soma.video.utilities;

import android.annotation.TargetApi;
import android.os.AsyncTask;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class SmaatoAsyncTasks {
    private static Executor sExecutor;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/utilities/SmaatoAsyncTasks;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/utilities/SmaatoAsyncTasks;-><clinit>()V");
            safedk_SmaatoAsyncTasks_clinit_b6d2954594744e69f1a76512ce709f0f();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/utilities/SmaatoAsyncTasks;-><clinit>()V");
        }
    }

    static void safedk_SmaatoAsyncTasks_clinit_b6d2954594744e69f1a76512ce709f0f() {
        init();
    }

    @TargetApi(11)
    private static void init() {
        sExecutor = AsyncTask.THREAD_POOL_EXECUTOR;
    }

    @Deprecated
    public static void setExecutor(Executor executor) {
        sExecutor = executor;
    }

    @TargetApi(11)
    public static <P> void safeExecuteOnExecutor(AsyncTask<P, ?, ?> asyncTask, P... params) {
        SmaatoSOMASDKThreadBridge.asyncTaskExecuteOnExecutor(asyncTask, sExecutor, params);
    }
}
