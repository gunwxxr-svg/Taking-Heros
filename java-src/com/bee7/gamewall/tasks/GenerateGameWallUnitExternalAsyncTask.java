package com.bee7.gamewall.tasks;

import android.content.Context;
import android.widget.LinearLayout;
import com.bee7.gamewall.GameWallUnitOfferExternal;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class GenerateGameWallUnitExternalAsyncTask implements GameWallTaskWorkerTask {
    private static final String TAG = null;
    private AppOffer appOffer;
    private int column;
    private Context context;
    private int index;
    private GameWallTaskWorkerTaskListener onGameWallUnitGeneratedListener;
    private Publisher publisher;
    private GameWallConfiguration.UnitType unitType;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/tasks/GenerateGameWallUnitExternalAsyncTask;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/tasks/GenerateGameWallUnitExternalAsyncTask;-><clinit>()V");
            safedk_GenerateGameWallUnitExternalAsyncTask_clinit_ef0d60622dd0b2d3bc6563a8d5841228();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/tasks/GenerateGameWallUnitExternalAsyncTask;-><clinit>()V");
        }
    }

    static void safedk_GenerateGameWallUnitExternalAsyncTask_clinit_ef0d60622dd0b2d3bc6563a8d5841228() {
        TAG = GenerateGameWallUnitExternalAsyncTask.class.getName();
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void removeCallback() {
        this.onGameWallUnitGeneratedListener = null;
    }

    public GenerateGameWallUnitExternalAsyncTask(Context context, Publisher publisher, AppOffer appOffer, GameWallConfiguration.UnitType unitType, int index, int column) {
        this.context = context;
        this.publisher = publisher;
        this.appOffer = appOffer;
        this.unitType = unitType;
        this.index = index;
        this.column = column;
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void setTaskListener(GameWallTaskWorkerTaskListener taskListener) {
        this.onGameWallUnitGeneratedListener = taskListener;
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public Object doInBackground() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "GameWallUnitOfferBanner doInBackground", new Object[0]);
        GameWallUnitOfferExternal gwUnitOfferExternal = new GameWallUnitOfferExternal(this.context, this.publisher, this.appOffer, this.unitType, this.index, 0, this.column);
        gwUnitOfferExternal.setTag(this.appOffer.getId());
        return gwUnitOfferExternal;
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void onPostExecute(Object taskResult) {
        if (this.onGameWallUnitGeneratedListener != null && taskResult != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            this.onGameWallUnitGeneratedListener.OnUnitGenerated(taskResult, layoutParams, this.index, this.column);
        }
    }
}
