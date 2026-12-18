package com.bee7.gamewall.tasks;

import android.content.Context;
import android.widget.LinearLayout;
import com.bee7.gamewall.GameWallUnitOfferList;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnRewardIconListener;
import com.bee7.gamewall.interfaces.OnVideoClickListener;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GenerateGameWallUnitListHolderAsyncTask implements GameWallTaskWorkerTask {
    private static final String TAG = null;
    private List<GameWallUnitOfferList.OfferTypePair> appOffers;
    private int column;
    private Context context;
    private float exchangeRate;
    private boolean firstInColumnGroup;
    private boolean immersiveMode;
    private int index;
    private GameWallConfiguration.LayoutType layoutType;
    private int maxDailyRewardFreq;
    private GameWallTaskWorkerTaskListener onGameWallUnitListHolderGeneratedListener;
    private OnOfferClickListener onOfferClickListener;
    private OnVideoClickListener onVideoClickListener;
    private OnRewardIconListener rewardListener;
    private GameWallConfiguration.UnitType unitType;
    private AppOffersModel.VideoButtonPosition videoButtonPosition;
    private AppOffersModel.VideoPrequalType videoPrequaificationlType;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/tasks/GenerateGameWallUnitListHolderAsyncTask;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/tasks/GenerateGameWallUnitListHolderAsyncTask;-><clinit>()V");
            safedk_GenerateGameWallUnitListHolderAsyncTask_clinit_81d4bb2e6a83126e512dbc7a8333517a();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/tasks/GenerateGameWallUnitListHolderAsyncTask;-><clinit>()V");
        }
    }

    static void safedk_GenerateGameWallUnitListHolderAsyncTask_clinit_81d4bb2e6a83126e512dbc7a8333517a() {
        TAG = GenerateGameWallUnitListHolderAsyncTask.class.getName();
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void removeCallback() {
        this.onGameWallUnitListHolderGeneratedListener = null;
    }

    public GenerateGameWallUnitListHolderAsyncTask(Context context, List<GameWallUnitOfferList.OfferTypePair> appOffers, OnOfferClickListener onOfferClickListener, OnVideoClickListener onVideoClickListener, AppOffersModel.VideoButtonPosition videoButtonPosition, AppOffersModel.VideoPrequalType videoPrequaificationlType, int maxDailyRewardFreq, GameWallConfiguration.UnitType unitType, int index, int column, boolean firstInColumnGroup, float exchangeRate, GameWallConfiguration.LayoutType layoutType, boolean immersiveMode) {
        this.immersiveMode = false;
        this.context = context;
        this.appOffers = appOffers;
        this.onOfferClickListener = onOfferClickListener;
        this.onVideoClickListener = onVideoClickListener;
        this.videoButtonPosition = videoButtonPosition;
        this.videoPrequaificationlType = videoPrequaificationlType;
        this.maxDailyRewardFreq = maxDailyRewardFreq;
        this.unitType = unitType;
        this.index = index;
        this.column = column;
        this.firstInColumnGroup = firstInColumnGroup;
        this.exchangeRate = exchangeRate;
        this.layoutType = layoutType;
        this.immersiveMode = immersiveMode;
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void setTaskListener(GameWallTaskWorkerTaskListener taskListener) {
        this.onGameWallUnitListHolderGeneratedListener = taskListener;
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public Object doInBackground() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "GameWallUnitOfferList doInBackground", new Object[0]);
        GameWallUnitOfferList gwUnitOfferListHolder = new GameWallUnitOfferList(this.context, this.appOffers, this.onOfferClickListener, this.onVideoClickListener, this.videoButtonPosition, this.videoPrequaificationlType, this.maxDailyRewardFreq, this.index, this.column, this.firstInColumnGroup, this.exchangeRate, this.layoutType, this.immersiveMode, this.rewardListener);
        return gwUnitOfferListHolder;
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void onPostExecute(Object taskResult) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "onPostExecute()", new Object[0]);
        if (this.onGameWallUnitListHolderGeneratedListener != null && taskResult != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            com.bee7.sdk.common.util.Logger.debug(TAG, "onGameWallUnitListHolderGeneratedListener.OnGameWallUnitListHolderGenerated(view, layoutParams, index: " + this.index + ", column: " + this.column + ")", new Object[0]);
            this.onGameWallUnitListHolderGeneratedListener.OnUnitGenerated(taskResult, layoutParams, this.index, this.column);
            return;
        }
        com.bee7.sdk.common.util.Logger.debug(TAG, "onGameWallUnitListHolderGeneratedListener == null or view == null", new Object[0]);
    }

    public void setRewardListener(OnRewardIconListener rewardListener) {
        this.rewardListener = rewardListener;
    }
}
