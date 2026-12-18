package com.bee7.gamewall;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Pair;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bee7.gamewall.assets.AssetsManager;
import com.bee7.gamewall.assets.AssetsManagerSetBitmapTask;
import com.bee7.gamewall.assets.UnscaledBitmapLoader;
import com.bee7.gamewall.interfaces.Bee7ExternalOffer;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnVideoClickListener;
import com.bee7.gamewall.views.Bee7ImageView;
import com.bee7.sdk.common.util.SharedPreferencesRewardsHelper;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResultImpl;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GameWallUnitOffer extends GameWallUnit {
    private String Tag;
    protected AppOffer appOffer;
    protected AppOfferWithResult appOfferWithResult;
    protected Bee7ImageView icon;
    protected OnOfferClickListener onOfferClickListener;
    protected OnVideoClickListener onVideoClickListener;
    protected boolean rewardAlreadyGiven;
    protected SharedPreferencesRewardsHelper sharedPreferencesRewardsHelper;
    protected ProgressBar spinner;
    protected TextView title;
    protected GameWallConfiguration.UnitType unitType;
    protected AppOffersModel.VideoButtonPosition videoButtonPosition;
    protected AppOffersModel.VideoPrequalType videoPrequaificationlType;

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallUnitOffer(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOffer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallUnitOffer(Context context, AppOffer _appOffer, int maxDailyRewardFreq, OnOfferClickListener _onOfferClickListener, OnVideoClickListener _onVideoClickListener, AppOffersModel.VideoPrequalType _videoPrequaificationlType, GameWallConfiguration.UnitType _unitType, AppOffersModel.VideoButtonPosition _videoButtonPosition, int index, int indexV, int column) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/appoffer/AppOffer;ILcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;III)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, _appOffer, maxDailyRewardFreq, _onOfferClickListener, _onVideoClickListener, _videoPrequaificationlType, _unitType, _videoButtonPosition, index, indexV, column, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOffer;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/appoffer/AppOffer;ILcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;III)V");
    }

    public void cleanup() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;->cleanup()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOffer;->cleanup()V");
            safedk_GameWallUnitOffer_cleanup_98bd70ae6c6c61062613bb8a45d2b9fb();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOffer;->cleanup()V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public AppOfferWithResult getAppOfferWithResult(String appOfferId) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;->getAppOfferWithResult(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOffer;->getAppOfferWithResult(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
        AppOfferWithResult appOfferWithResultSafedk_GameWallUnitOffer_getAppOfferWithResult_5c3c8261b50bb9bb5ae7ed0650118f4b = safedk_GameWallUnitOffer_getAppOfferWithResult_5c3c8261b50bb9bb5ae7ed0650118f4b(appOfferId);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOffer;->getAppOfferWithResult(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
        return appOfferWithResultSafedk_GameWallUnitOffer_getAppOfferWithResult_5c3c8261b50bb9bb5ae7ed0650118f4b;
    }

    public GameWallConfiguration.UnitType getUnitType() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;->getUnitType()Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (GameWallConfiguration.UnitType) DexBridge.generateEmptyObject("Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOffer;->getUnitType()Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;");
        GameWallConfiguration.UnitType unitTypeSafedk_GameWallUnitOffer_getUnitType_3d1b92268e792a0ed91df1f11b541862 = safedk_GameWallUnitOffer_getUnitType_3d1b92268e792a0ed91df1f11b541862();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOffer;->getUnitType()Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;");
        return unitTypeSafedk_GameWallUnitOffer_getUnitType_3d1b92268e792a0ed91df1f11b541862;
    }

    public boolean isEmpty() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;->isEmpty()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOffer;->isEmpty()Z");
        boolean zSafedk_GameWallUnitOffer_isEmpty_f58786110231b88b13281f55423fde56 = safedk_GameWallUnitOffer_isEmpty_f58786110231b88b13281f55423fde56();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOffer;->isEmpty()Z");
        return zSafedk_GameWallUnitOffer_isEmpty_f58786110231b88b13281f55423fde56;
    }

    @Override // com.bee7.gamewall.GameWallUnit, android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setAppOfferIcon() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;->setAppOfferIcon()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOffer;->setAppOfferIcon()V");
            safedk_GameWallUnitOffer_setAppOfferIcon_1e5da90815711afc0020aa1d13216a35();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOffer;->setAppOfferIcon()V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public void update(AppOffer appOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOffer;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
            safedk_GameWallUnitOffer_update_b68142e34ddbe7f7a650de95a855ff5c(appOffer);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOffer;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        }
    }

    public void update(AppOffer _appOffer, int maxDailyRewardFreq, OnOfferClickListener _onOfferClickListener, OnVideoClickListener _onVideoClickListener, AppOffersModel.VideoPrequalType _videoPrequaificationlType, GameWallConfiguration.UnitType _unitType, AppOffersModel.VideoButtonPosition _videoButtonPosition, int index, int indexV, int column) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;ILcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;III)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOffer;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;ILcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;III)V");
            safedk_GameWallUnitOffer_update_9ef0092bf48b8d3cd180d25299e7f10d(_appOffer, maxDailyRewardFreq, _onOfferClickListener, _onVideoClickListener, _videoPrequaificationlType, _unitType, _videoButtonPosition, index, indexV, column);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOffer;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;ILcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;III)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallUnitOffer(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallUnitOffer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.Tag = GameWallUnitOffer.class.getName();
        this.rewardAlreadyGiven = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallUnitOffer(Context p1, AppOffer p2, int p3, OnOfferClickListener p4, OnVideoClickListener p5, AppOffersModel.VideoPrequalType p6, GameWallConfiguration.UnitType p7, AppOffersModel.VideoButtonPosition p8, int p9, int p10, int p11, StartTimeStats p12) {
        super(p1, p9, p10, p11);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOffer;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/appoffer/AppOffer;ILcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;III)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallUnitOffer;-><init>(Landroid/content/Context;Lcom/bee7/sdk/publisher/appoffer/AppOffer;ILcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;III)V")) {
            return;
        }
        super(p1, p9, p10, p11);
        this.Tag = GameWallUnitOffer.class.getName();
        this.rewardAlreadyGiven = false;
        this.appOffer = p2;
        this.videoButtonPosition = p8;
        this.sharedPreferencesRewardsHelper = new SharedPreferencesRewardsHelper(p1, p3);
        this.onOfferClickListener = p4;
        this.onVideoClickListener = p5;
        this.videoPrequaificationlType = p6;
        this.unitType = p7;
        this.appOfferWithResult = new AppOfferWithResultImpl(this.appOffer);
        this.appOfferWithResult.setGameWallPosition(new Pair<>(Integer.valueOf(p9), Integer.valueOf(p10)));
        this.appOfferWithResult.setVideoOffered(false);
        this.appOfferWithResult.setUnitType(this.unitType);
    }

    public void safedk_GameWallUnitOffer_update_9ef0092bf48b8d3cd180d25299e7f10d(AppOffer p0, int p1, OnOfferClickListener p2, OnVideoClickListener p3, AppOffersModel.VideoPrequalType p4, GameWallConfiguration.UnitType p5, AppOffersModel.VideoButtonPosition p6, int p7, int p8, int p9) {
        update(p7, p8, p9);
        this.appOffer = p0;
        this.videoButtonPosition = p6;
        this.sharedPreferencesRewardsHelper = new SharedPreferencesRewardsHelper(getContext(), p1);
        this.onOfferClickListener = p2;
        this.onVideoClickListener = p3;
        this.videoPrequaificationlType = p4;
        this.unitType = p5;
        this.appOfferWithResult = new AppOfferWithResultImpl(this.appOffer);
        this.appOfferWithResult.setGameWallPosition(new Pair<>(Integer.valueOf(p7), Integer.valueOf(p8)));
        this.appOfferWithResult.setVideoOffered(false);
        this.appOfferWithResult.setUnitType(this.unitType);
    }

    public AppOfferWithResult safedk_GameWallUnitOffer_getAppOfferWithResult_5c3c8261b50bb9bb5ae7ed0650118f4b(String p0) {
        return this.appOfferWithResult;
    }

    public GameWallConfiguration.UnitType safedk_GameWallUnitOffer_getUnitType_3d1b92268e792a0ed91df1f11b541862() {
        return this.unitType;
    }

    public void safedk_GameWallUnitOffer_update_b68142e34ddbe7f7a650de95a855ff5c(AppOffer p0) {
        this.appOffer = p0;
        this.appOfferWithResult.setAppOffer(this.appOffer);
        this.rewardAlreadyGiven = this.sharedPreferencesRewardsHelper.hasBeenRewardAlreadyGiven(p0.getId(), p0.getCampaignId());
        if (this.title == null) {
            throw new IllegalStateException("GameWallUnit title view must not be null!");
        }
        com.bee7.sdk.common.util.Logger.debug("GameWallUnitOffer", "update title.setText " + p0.getLocalizedName(), new Object[0]);
        this.title.setText(p0.getLocalizedName());
        setAppOfferIcon();
    }

    protected void safedk_GameWallUnitOffer_setAppOfferIcon_1e5da90815711afc0020aa1d13216a35() {
        if (this.icon == null || this.spinner == null) {
            throw new IllegalStateException("GameWallUnit icon view or spinner view must not be null!");
        }
        if (this.appOffer != null && this.appOffer.isInnerApp()) {
            this.icon.setImageDrawable(this.appOffer.getIconDrawable());
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(new Runnable() { // from class: com.bee7.gamewall.GameWallUnitOffer.1
                @Override // java.lang.Runnable
                public void run() {
                    GameWallUnitOffer.this.spinner.setVisibility(4);
                }
            });
        } else if (this.appOffer instanceof Bee7ExternalOffer) {
            this.icon.setImageDrawable(this.appOffer.getIconDrawable());
            Handler handler2 = new Handler(Looper.getMainLooper());
            handler2.post(new Runnable() { // from class: com.bee7.gamewall.GameWallUnitOffer.2
                @Override // java.lang.Runnable
                public void run() {
                    GameWallUnitOffer.this.spinner.setVisibility(4);
                }
            });
        } else {
            AppOffer.IconUrlSize iconUrlSize = GameWallImpl.getAppOfIconUrlSize(getResources());
            UnscaledBitmapLoader.ScreenDPI screenDPI = UnscaledBitmapLoader.ScreenDPI.parseDensity(getResources().getString(R.string.bee7_gamewallSourceIconDPI));
            AssetsManagerSetBitmapTask task = new AssetsManagerSetBitmapTask(this.appOffer.getIconUrl(iconUrlSize), getContext()) { // from class: com.bee7.gamewall.GameWallUnitOffer.3
                @Override // com.bee7.gamewall.assets.AssetsManagerSetBitmapTask
                public void bitmapLoadedPost(Bitmap bitmap) {
                    if (getParams() != GameWallUnitOffer.this.appOffer) {
                        com.bee7.sdk.common.util.Logger.debug("", "View already changed: old = {0}, new = {1}", getParams(), GameWallUnitOffer.this.appOffer);
                        return;
                    }
                    if (GameWallUnitOffer.this.icon == null || GameWallUnitOffer.this.spinner == null) {
                        com.bee7.sdk.common.util.Logger.debug("", "icon or spinner == null", new Object[0]);
                        return;
                    }
                    GameWallUnitOffer.this.icon.setImageBitmap(bitmap);
                    if (bitmap == null) {
                        if (com.bee7.sdk.common.util.Utils.isOnline(getContext())) {
                            GameWallUnitOffer.this.spinner.setVisibility(0);
                            return;
                        } else {
                            GameWallUnitOffer.this.spinner.setVisibility(8);
                            return;
                        }
                    }
                    GameWallUnitOffer.this.spinner.setVisibility(8);
                }
            };
            task.setParams(this.appOffer);
            task.setSourceImageDPI(screenDPI);
            AssetsManager.getInstance().runIconTask(task);
        }
    }

    public boolean safedk_GameWallUnitOffer_isEmpty_f58786110231b88b13281f55423fde56() {
        return this.appOffer == null || this.appOfferWithResult == null || this.sharedPreferencesRewardsHelper == null || this.onOfferClickListener == null;
    }

    public void safedk_GameWallUnitOffer_cleanup_98bd70ae6c6c61062613bb8a45d2b9fb() {
        this.onOfferClickListener = null;
        this.onVideoClickListener = null;
    }
}
