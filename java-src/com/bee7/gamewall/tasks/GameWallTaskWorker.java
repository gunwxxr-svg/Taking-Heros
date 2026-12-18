package com.bee7.gamewall.tasks;

import android.os.Handler;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.Bee7ThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class GameWallTaskWorker {
    public static final String TAG = null;
    private static GameWallTaskWorker singletonInstance;
    private ExecutorService executor = Executors.newSingleThreadExecutor();
    private List<GameWallTaskWorkerTask> tasks = new ArrayList();

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/tasks/GameWallTaskWorker;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/tasks/GameWallTaskWorker;-><clinit>()V");
            safedk_GameWallTaskWorker_clinit_befbbe2e913c30e67490f3863f90b832();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/tasks/GameWallTaskWorker;-><clinit>()V");
        }
    }

    static void safedk_GameWallTaskWorker_clinit_befbbe2e913c30e67490f3863f90b832() {
        TAG = GameWallTaskWorker.class.getName();
        singletonInstance = null;
    }

    public static GameWallTaskWorker getInstance() {
        if (singletonInstance == null) {
            singletonInstance = new GameWallTaskWorker();
        }
        return singletonInstance;
    }

    public void stop() {
        this.executor.shutdownNow();
    }

    public void postGenerateTask(final GameWallTaskWorkerTask task) {
        if (task != null) {
            this.tasks.add(task);
            final Handler main = new Handler();
            Bee7ThreadBridge.executorExecute(this.executor, new Runnable() { // from class: com.bee7.gamewall.tasks.GameWallTaskWorker.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        final Object taskResult = task.doInBackground();
                        main.post(new Runnable() { // from class: com.bee7.gamewall.tasks.GameWallTaskWorker.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                task.onPostExecute(taskResult);
                            }
                        });
                    } catch (Exception e) {
                        com.bee7.sdk.common.util.Logger.debug("GameWallTaskWorker", e, "Failed to generate unit", new Object[0]);
                    }
                }
            });
        }
    }

    public void removeAllCallbacks() {
        for (GameWallTaskWorkerTask task : this.tasks) {
            task.removeCallback();
        }
        this.executor.shutdownNow();
        this.executor = Executors.newSingleThreadExecutor();
        this.tasks.clear();
    }
}
