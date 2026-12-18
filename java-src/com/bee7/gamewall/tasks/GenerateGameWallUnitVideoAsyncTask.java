package com.bee7.gamewall.tasks;

import android.content.Context;
import android.widget.LinearLayout;
import com.bee7.gamewall.GameWallUnitOfferVideo;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnVideoClickListener;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class GenerateGameWallUnitVideoAsyncTask implements GameWallTaskWorkerTask {
    private static final String TAG = null;
    private AppOffer appOffer;
    private int column;
    private Context context;
    private int index;
    private GameWallTaskWorkerTaskListener onGameWallUnitGeneratedListener;
    private OnOfferClickListener onOfferClickListener;
    private OnVideoClickListener onVideoClickListener;
    private Publisher publisher;
    private GameWallConfiguration.UnitType unitType;
    private AppOffersModel.VideoPrequalType videoPrequaificationlType;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/tasks/GenerateGameWallUnitVideoAsyncTask;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/tasks/GenerateGameWallUnitVideoAsyncTask;-><clinit>()V");
            safedk_GenerateGameWallUnitVideoAsyncTask_clinit_11278f078614c9b33464881fdac5169f();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/tasks/GenerateGameWallUnitVideoAsyncTask;-><clinit>()V");
        }
    }

    static void safedk_GenerateGameWallUnitVideoAsyncTask_clinit_11278f078614c9b33464881fdac5169f() {
        TAG = GenerateGameWallUnitVideoAsyncTask.class.getName();
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void removeCallback() {
        this.onGameWallUnitGeneratedListener = null;
    }

    public GenerateGameWallUnitVideoAsyncTask(Context context, Publisher publisher, AppOffer appOffer, OnOfferClickListener onOfferClickListener, OnVideoClickListener onVideoClickListener, AppOffersModel.VideoPrequalType videoPrequaificationlType, GameWallConfiguration.UnitType unitType, int index, int column) {
        this.context = context;
        this.publisher = publisher;
        this.appOffer = appOffer;
        this.onOfferClickListener = onOfferClickListener;
        this.onVideoClickListener = onVideoClickListener;
        this.videoPrequaificationlType = videoPrequaificationlType;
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
        GameWallUnitOfferVideo gwUnitOfferVideo = new GameWallUnitOfferVideo(this.context, this.publisher, this.appOffer, this.onOfferClickListener, this.onVideoClickListener, this.videoPrequaificationlType, this.unitType, this.index, 0, this.column);
        gwUnitOfferVideo.setTag(this.appOffer.getId());
        return gwUnitOfferVideo;
    }

    @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTask
    public void onPostExecute(Object taskResult) {
        if (this.onGameWallUnitGeneratedListener != null && taskResult != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            this.onGameWallUnitGeneratedListener.OnUnitGenerated(taskResult, layoutParams, this.index, this.column);
        }
    }
}
