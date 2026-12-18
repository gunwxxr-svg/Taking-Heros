package com.my.target;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.myTargetThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: AsyncCommand.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {
    private static final Executor B = null;
    private static final Executor C = null;
    private static final Executor D = null;
    private static final Handler handler = null;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/h;-><clinit>()V");
            safedk_h_clinit_ab5591a68974b7e07f617864d891851e();
            startTimeStats.stopMeasure("Lcom/my/target/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_ab5591a68974b7e07f617864d891851e() {
        B = Executors.newSingleThreadExecutor();
        C = Executors.newSingleThreadExecutor();
        D = new Executor() { // from class: com.my.target.h.1
            @Override // java.util.concurrent.Executor
            public void execute(@NonNull Runnable command) {
                h.handler.post(command);
            }
        };
        handler = new Handler(Looper.getMainLooper());
    }

    public static void a(@NonNull Runnable runnable) {
        myTargetThreadBridge.executorExecute(B, runnable);
    }

    public static void b(@NonNull Runnable runnable) {
        myTargetThreadBridge.executorExecute(C, runnable);
    }

    public static void c(@NonNull Runnable runnable) {
        myTargetThreadBridge.executorExecute(D, runnable);
    }
}
