package com.bee7.gamewall.tasks;

import android.content.Context;
import android.widget.LinearLayout;
import com.bee7.gamewall.GameWallUnitOffer;
import com.bee7.gamewall.GameWallUnitOfferBanner;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnVideoClickListener;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class GenerateGameWallUnitAsyncTask implements GameWallTaskWorkerTask {
    private static final String TAG = null;
    private AppOffer appOffer;
    private int column;
    private Context context;
    private float exchangeRate;
    private int index;
    private int maxDailyRewardFreq;
    private GameWallTaskWorkerTaskListener onGameWallUnitGeneratedListener;
    private OnOfferClickListener onOfferClickListener;
    private OnVideoClickListener onVideoClickListener;
    private GameWallConfiguration.UnitType unitType;
    private AppOffersModel.VideoButtonPosition videoButtonPosition;
    private AppOffersModel.VideoPrequalType videoPrequaificationlType;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/tasks/GenerateGameWallUnitAsyncTask;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/tasks/GenerateGameWallUnitAsyncTask;-><clinit>()V");
            safedk_GenerateGameWallUnitAsyncTask_clinit_de9109f31f83cd0ad879a8a58526b8ce();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/tasks/GenerateGameWallUnitAsyncTask;-><clinit>()V");
        }
    }

    static void safedk_GenerateGameWallUnitAsyncTask_clinit_de9109f31f83cd0ad879a8a58526b8ce() {
        TAG = GenerateGameWallUnitAsyncTask.class.getName();
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void removeCallback() {
        this.onGameWallUnitGeneratedListener = null;
    }

    public GenerateGameWallUnitAsyncTask(Context context, AppOffer appOffer, OnOfferClickListener onOfferClickListener, OnVideoClickListener onVideoClickListener, AppOffersModel.VideoButtonPosition videoButtonPosition, AppOffersModel.VideoPrequalType videoPrequaificationlType, int maxDailyRewardFreq, GameWallConfiguration.UnitType unitType, int index, int column, float exchangeRate) {
        this.context = context;
        this.appOffer = appOffer;
        this.onOfferClickListener = onOfferClickListener;
        this.onVideoClickListener = onVideoClickListener;
        this.videoButtonPosition = videoButtonPosition;
        this.videoPrequaificationlType = videoPrequaificationlType;
        this.maxDailyRewardFreq = maxDailyRewardFreq;
        this.unitType = unitType;
        this.index = index;
        this.column = column;
        this.exchangeRate = exchangeRate;
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void setTaskListener(GameWallTaskWorkerTaskListener taskListener) {
        this.onGameWallUnitGeneratedListener = taskListener;
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public GameWallUnitOffer doInBackground() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "GameWallUnitOfferBanner doInBackground", new Object[0]);
        GameWallUnitOfferBanner gwUnitOfferBanner = new GameWallUnitOfferBanner(this.context, this.appOffer, this.onOfferClickListener, this.onVideoClickListener, this.videoButtonPosition, this.videoPrequaificationlType, this.maxDailyRewardFreq, this.unitType, this.index, 0, this.column, this.exchangeRate);
        gwUnitOfferBanner.setTag(this.appOffer.getId());
        return gwUnitOfferBanner;
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void onPostExecute(Object taskResult) {
        if (this.onGameWallUnitGeneratedListener != null && taskResult != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            this.onGameWallUnitGeneratedListener.OnUnitGenerated(taskResult, layoutParams, this.index, this.column);
        }
    }
}
