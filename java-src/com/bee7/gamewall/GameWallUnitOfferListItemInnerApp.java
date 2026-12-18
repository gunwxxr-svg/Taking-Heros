package com.bee7.gamewall;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bee7.gamewall.interfaces.Bee7InnerApp;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnRewardIconListener;
import com.bee7.gamewall.interfaces.OnVideoClickListener;
import com.bee7.gamewall.views.Bee7ImageView;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
public class GameWallUnitOfferListItemInnerApp extends GameWallUnitOffer {
    private static final String TAG = null;
    ViewTreeObserver.OnGlobalLayoutListener globalListener;
    private Handler handler;
    private View iconLayout;
    private TextView iconLbl;
    private int intervalSeconds;
    private View key;
    private View.OnClickListener onClickListener;
    private OnRewardIconListener rewardListener;
    private long startTs;
    private Timer timer;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;-><clinit>()V");
            safedk_GameWallUnitOfferListItemInnerApp_clinit_9b9d4f7242e4a11d45db997634cab262();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallUnitOfferListItemInnerApp(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    static /* synthetic */ OnRewardIconListener access$000(GameWallUnitOfferListItemInnerApp x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)Lcom/bee7/gamewall/interfaces/OnRewardIconListener;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)Lcom/bee7/gamewall/interfaces/OnRewardIconListener;");
        OnRewardIconListener onRewardIconListener = x0.rewardListener;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$000(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)Lcom/bee7/gamewall/interfaces/OnRewardIconListener;");
        return onRewardIconListener;
    }

    static /* synthetic */ long access$100(GameWallUnitOfferListItemInnerApp x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)J");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)J");
        long j = x0.startTs;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$100(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)J");
        return j;
    }

    static /* synthetic */ int access$200(GameWallUnitOfferListItemInnerApp x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)I");
        int i = x0.intervalSeconds;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$200(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)I");
        return i;
    }

    static /* synthetic */ String access$300(GameWallUnitOfferListItemInnerApp x0, int x1, boolean x2) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;IZ)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;IZ)Ljava/lang/String;");
        String formattedTime = x0.getFormattedTime(x1, x2);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$300(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;IZ)Ljava/lang/String;");
        return formattedTime;
    }

    static /* synthetic */ Timer access$400(GameWallUnitOfferListItemInnerApp x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$400(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)Ljava/util/Timer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Timer) DexBridge.generateEmptyObject("Ljava/util/Timer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$400(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)Ljava/util/Timer;");
        Timer timer = x0.timer;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$400(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)Ljava/util/Timer;");
        return timer;
    }

    static /* synthetic */ Timer access$402(GameWallUnitOfferListItemInnerApp x0, Timer x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$402(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;Ljava/util/Timer;)Ljava/util/Timer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Timer) DexBridge.generateEmptyObject("Ljava/util/Timer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$402(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;Ljava/util/Timer;)Ljava/util/Timer;");
        Timer timer = x0.timer = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$402(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;Ljava/util/Timer;)Ljava/util/Timer;");
        return timer;
    }

    static /* synthetic */ Handler access$500(GameWallUnitOfferListItemInnerApp x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$500(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$500(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)Landroid/os/Handler;");
        Handler handler = x0.handler;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->access$500(Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;)Landroid/os/Handler;");
        return handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getFormattedTime(int seconds, boolean vault) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->getFormattedTime(IZ)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->getFormattedTime(IZ)Ljava/lang/String;");
        String strSafedk_GameWallUnitOfferListItemInnerApp_getFormattedTime_0ce543e9b2e86538c522ba8ba6d4858f = safedk_GameWallUnitOfferListItemInnerApp_getFormattedTime_0ce543e9b2e86538c522ba8ba6d4858f(seconds, vault);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->getFormattedTime(IZ)Ljava/lang/String;");
        return strSafedk_GameWallUnitOfferListItemInnerApp_getFormattedTime_0ce543e9b2e86538c522ba8ba6d4858f;
    }

    private String getVaultFormattedTime(int seconds) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->getVaultFormattedTime(I)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->getVaultFormattedTime(I)Ljava/lang/String;");
        String strSafedk_GameWallUnitOfferListItemInnerApp_getVaultFormattedTime_4d98ff6fe4f6138add63d9350fe42bba = safedk_GameWallUnitOfferListItemInnerApp_getVaultFormattedTime_4d98ff6fe4f6138add63d9350fe42bba(seconds);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->getVaultFormattedTime(I)Ljava/lang/String;");
        return strSafedk_GameWallUnitOfferListItemInnerApp_getVaultFormattedTime_4d98ff6fe4f6138add63d9350fe42bba;
    }

    private void startTime(int seconds, long ts) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->startTime(IJ)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->startTime(IJ)V");
            safedk_GameWallUnitOfferListItemInnerApp_startTime_2b907b3d26fd56af86f77fbfdc2812f7(seconds, ts);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->startTime(IJ)V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public AppOffer getAppOffer(String appOfferId) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        AppOffer appOfferSafedk_GameWallUnitOfferListItemInnerApp_getAppOffer_ba21543e1358c575eb69999208de7cab = safedk_GameWallUnitOfferListItemInnerApp_getAppOffer_ba21543e1358c575eb69999208de7cab(appOfferId);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        return appOfferSafedk_GameWallUnitOfferListItemInnerApp_getAppOffer_ba21543e1358c575eb69999208de7cab;
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer
    public boolean isEmpty() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->isEmpty()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.isEmpty();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->isEmpty()Z");
        boolean zSafedk_GameWallUnitOfferListItemInnerApp_isEmpty_9f09ab0de2eebb77cf9ce7e049ead143 = safedk_GameWallUnitOfferListItemInnerApp_isEmpty_9f09ab0de2eebb77cf9ce7e049ead143();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->isEmpty()Z");
        return zSafedk_GameWallUnitOfferListItemInnerApp_isEmpty_9f09ab0de2eebb77cf9ce7e049ead143;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->onFinishInflate()V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onFinishInflate();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->onFinishInflate()V");
        safedk_GameWallUnitOfferListItemInnerApp_onFinishInflate_b29963d30ba8207e9c43e488a1cda4af();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->onFinishInflate()V");
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer, com.bee7.gamewall.GameWallUnit, android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setRewardListener(OnRewardIconListener rewardListener) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->setRewardListener(Lcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->setRewardListener(Lcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
            safedk_GameWallUnitOfferListItemInnerApp_setRewardListener_551444b264f0554b3ba939c8d5eabe3a(rewardListener);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->setRewardListener(Lcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnit
    public void update() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->update()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->update()V");
            safedk_GameWallUnitOfferListItemInnerApp_update_2fbb50387a9ed7553a522763e5d08bf5();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->update()V");
        }
    }

    @Override // com.bee7.gamewall.GameWallUnitOffer, com.bee7.gamewall.GameWallUnit
    public void update(AppOffer _appOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.update(_appOffer);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        safedk_GameWallUnitOfferListItemInnerApp_update_673937986b51be30362da972959b736d(_appOffer);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
    }

    public void update(AppOffer _appOffer, OnOfferClickListener _onOfferClickListener, OnVideoClickListener _onVideoClickListener, AppOffersModel.VideoButtonPosition _videoButtonPosition, AppOffersModel.VideoPrequalType _videoPrequaificationlType, int maxDailyRewardFreq, GameWallConfiguration.UnitType _unitType, int index, int indexV, float exchangeRate, boolean immersiveMode) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;ILcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIFZ)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;ILcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIFZ)V");
            safedk_GameWallUnitOfferListItemInnerApp_update_d7de1f1164c89711a9979b22357262d6(_appOffer, _onOfferClickListener, _onVideoClickListener, _videoButtonPosition, _videoPrequaificationlType, maxDailyRewardFreq, _unitType, index, indexV, exchangeRate, immersiveMode);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/interfaces/OnOfferClickListener;Lcom/bee7/gamewall/interfaces/OnVideoClickListener;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoButtonPosition;Lcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;ILcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIFZ)V");
        }
    }

    static void safedk_GameWallUnitOfferListItemInnerApp_clinit_9b9d4f7242e4a11d45db997634cab262() {
        TAG = GameWallUnitOfferListItemInnerApp.class.toString();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallUnitOfferListItemInnerApp(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallUnitOfferListItemInnerApp;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.globalListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItemInnerApp.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Build.VERSION.SDK_INT >= 16) {
                    GameWallUnitOfferListItemInnerApp.this.getViewTreeObserver().removeOnGlobalLayoutListener(GameWallUnitOfferListItemInnerApp.this.globalListener);
                } else {
                    GameWallUnitOfferListItemInnerApp.this.getViewTreeObserver().removeGlobalOnLayoutListener(GameWallUnitOfferListItemInnerApp.this.globalListener);
                }
                GameWallUnitOfferListItemInnerApp.this.getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_list_item_text_horizontal_padding);
                GameWallUnitOfferListItemInnerApp.this.title.setVisibility(0);
            }
        };
        this.onClickListener = new View.OnClickListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItemInnerApp.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                synchronized (GameWallView.lastClickSync) {
                    if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp < 1000) {
                        GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                        return;
                    }
                    GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                    if (GameWallUnitOfferListItemInnerApp.this.appOffer instanceof Bee7InnerApp) {
                        Bee7InnerApp innerApp = (Bee7InnerApp) GameWallUnitOfferListItemInnerApp.this.appOffer;
                        if (innerApp.isReward()) {
                            if (GameWallUnitOfferListItemInnerApp.access$000(GameWallUnitOfferListItemInnerApp.this) != null) {
                                GameWallUnitOfferListItemInnerApp.access$000(GameWallUnitOfferListItemInnerApp.this).onRewardClick(innerApp);
                            }
                            if (innerApp.isActive()) {
                                if (GameWallUnitOfferListItemInnerApp.access$000(GameWallUnitOfferListItemInnerApp.this) != null) {
                                    GameWallUnitOfferListItemInnerApp.access$000(GameWallUnitOfferListItemInnerApp.this).onRewardCollect(innerApp);
                                }
                                innerApp.setRewardCollected(GameWallUnitOfferListItemInnerApp.this.getContext());
                                if (GameWallUnitOfferListItemInnerApp.access$000(GameWallUnitOfferListItemInnerApp.this) != null) {
                                    GameWallUnitOfferListItemInnerApp.access$000(GameWallUnitOfferListItemInnerApp.this).onRewardActive(innerApp);
                                }
                                GameWallUnitOfferListItemInnerApp.this.update(innerApp);
                            }
                            return;
                        }
                    }
                    if (GameWallUnitOfferListItemInnerApp.this.appOffer.getState() == AppOffer.State.CONNECTED && GameWallUnitOfferListItemInnerApp.this.onOfferClickListener != null) {
                        GameWallUnitOfferListItemInnerApp.this.onOfferClickListener.onOfferClick(GameWallUnitOfferListItemInnerApp.this.appOffer, GameWallUnitOfferListItemInnerApp.this.appOfferWithResult, false, Publisher.AppOfferStartOrigin.DEFAULT_BTN);
                    }
                }
            }
        };
    }

    protected void safedk_GameWallUnitOfferListItemInnerApp_onFinishInflate_b29963d30ba8207e9c43e488a1cda4af() {
        super.onFinishInflate();
        this.handler = new Handler(Looper.getMainLooper());
        this.icon = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemIcon);
        this.title = (TextView) findViewById(R.id.bee7_gamewallGamesListItemTitle);
        this.spinner = (ProgressBar) findViewById(R.id.gamewallGamesListItemSpinner);
        this.iconLayout = findViewById(R.id.icon_layout);
        this.key = findViewById(R.id.bee7_vault_key);
        this.iconLbl = (TextView) findViewById(R.id.bee7_gamewallListItemIconLbl);
    }

    public void safedk_GameWallUnitOfferListItemInnerApp_update_d7de1f1164c89711a9979b22357262d6(AppOffer p0, OnOfferClickListener p1, OnVideoClickListener p2, AppOffersModel.VideoButtonPosition p3, AppOffersModel.VideoPrequalType p4, int p5, GameWallConfiguration.UnitType p6, int p7, int p8, float p9, boolean p10) {
        update(p0, p5, p1, p2, p4, p6, p3, p7, p8, 1);
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (com.bee7.sdk.common.util.Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.title.setTypeface(typeface);
                this.iconLbl.setTypeface(typeface);
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.globalListener);
        this.icon.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallUnitOfferListItemInnerApp.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return false;
            }
        });
        update(p0);
        if (this.rewardListener != null && (this.appOffer instanceof Bee7InnerApp) && ((Bee7InnerApp) this.appOffer).isReward()) {
            this.rewardListener.onRewardShow((Bee7InnerApp) this.appOffer);
        }
    }

    public void safedk_GameWallUnitOfferListItemInnerApp_update_673937986b51be30362da972959b736d(AppOffer p0) {
        super.update(p0);
        this.icon.setOnClickListener(this.onClickListener);
        this.title.setOnClickListener(this.onClickListener);
        if (this.appOffer instanceof Bee7InnerApp) {
            Bee7InnerApp innerApp = (Bee7InnerApp) this.appOffer;
            if (innerApp.isVault()) {
                if (innerApp.isOpened()) {
                    this.key.setVisibility(8);
                    this.title.setPadding(this.title.getPaddingRight(), this.title.getPaddingTop(), this.title.getPaddingRight(), this.title.getPaddingBottom());
                    this.title.setText(getFormattedTime(innerApp.getRemainingTime(), true));
                    this.title.requestLayout();
                    startTime(innerApp.getRemainingTime(), innerApp.getTimeStamp());
                    return;
                }
                this.key.setVisibility(0);
                this.title.setPadding(getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_list_item_vault_text_left), this.title.getPaddingTop(), this.title.getPaddingRight(), this.title.getPaddingBottom());
                this.title.setText(innerApp.currentKeys() + "/" + innerApp.requiredKeys());
                return;
            }
            if (innerApp.isReward()) {
                this.key.setVisibility(8);
                this.iconLbl.setVisibility(0);
                this.iconLbl.setText(String.valueOf(innerApp.getAmount()));
                this.title.setPadding(this.title.getPaddingRight(), this.title.getPaddingTop(), this.title.getPaddingRight(), this.title.getPaddingBottom());
                this.title.setTextColor(getContext().getResources().getColor(R.color.bee7_gamewall_list_item_text_color));
                if (innerApp.isActive()) {
                    this.title.setText(getResources().getText(R.string.bee7_free));
                } else {
                    this.title.setText(getFormattedTime(innerApp.getRemainingTime(), false));
                    startTime(innerApp.getRemainingTime(), innerApp.getTimeStamp());
                }
            }
        }
    }

    public void safedk_GameWallUnitOfferListItemInnerApp_update_2fbb50387a9ed7553a522763e5d08bf5() {
        update(this.appOffer);
    }

    public AppOffer safedk_GameWallUnitOfferListItemInnerApp_getAppOffer_ba21543e1358c575eb69999208de7cab(String p0) {
        return this.appOffer;
    }

    public boolean safedk_GameWallUnitOfferListItemInnerApp_isEmpty_9f09ab0de2eebb77cf9ce7e049ead143() {
        return this.appOffer == null;
    }

    private String safedk_GameWallUnitOfferListItemInnerApp_getVaultFormattedTime_4d98ff6fe4f6138add63d9350fe42bba(int p0) {
        return p0 >= 3600 ? String.format("%d%s %02d%s", Integer.valueOf(p0 / 3600), getContext().getResources().getString(R.string.bee7_time_h), Integer.valueOf((p0 % 3600) / 60), getContext().getResources().getString(R.string.bee7_time_m)) : String.format("%d%s %02d%s", Integer.valueOf((p0 % 3600) / 60), getContext().getResources().getString(R.string.bee7_time_m), Integer.valueOf(p0 % 60), getContext().getResources().getString(R.string.bee7_time_s));
    }

    private String safedk_GameWallUnitOfferListItemInnerApp_getFormattedTime_0ce543e9b2e86538c522ba8ba6d4858f(int p0, boolean p1) {
        if (p1) {
            return getVaultFormattedTime(p0);
        }
        return String.format("%d:%02d:%02d", Integer.valueOf(p0 / 3600), Integer.valueOf((p0 % 3600) / 60), Integer.valueOf(p0 % 60));
    }

    private void safedk_GameWallUnitOfferListItemInnerApp_startTime_2b907b3d26fd56af86f77fbfdc2812f7(int p0, long p1) {
        if (this.timer == null) {
            this.intervalSeconds = p0;
            this.startTs = p1;
            this.timer = new Timer();
            this.timer.scheduleAtFixedRate(new TimerTask() { // from class: com.bee7.gamewall.GameWallUnitOfferListItemInnerApp.4
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    GameWallUnitOfferListItemInnerApp.access$500(GameWallUnitOfferListItemInnerApp.this).post(new Runnable() { // from class: com.bee7.gamewall.GameWallUnitOfferListItemInnerApp.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            long currTs = System.currentTimeMillis();
                            long passed = (currTs - GameWallUnitOfferListItemInnerApp.access$100(GameWallUnitOfferListItemInnerApp.this)) / 1000;
                            if (GameWallUnitOfferListItemInnerApp.this.title != null && (GameWallUnitOfferListItemInnerApp.this.appOffer instanceof Bee7InnerApp)) {
                                Bee7InnerApp innerApp = (Bee7InnerApp) GameWallUnitOfferListItemInnerApp.this.appOffer;
                                if (passed < GameWallUnitOfferListItemInnerApp.access$200(GameWallUnitOfferListItemInnerApp.this)) {
                                    GameWallUnitOfferListItemInnerApp.this.title.setText(GameWallUnitOfferListItemInnerApp.access$300(GameWallUnitOfferListItemInnerApp.this, (int) (((long) GameWallUnitOfferListItemInnerApp.access$200(GameWallUnitOfferListItemInnerApp.this)) - passed), innerApp.isVault()));
                                    GameWallUnitOfferListItemInnerApp.this.title.requestLayout();
                                    innerApp.setCoolDownT((((long) GameWallUnitOfferListItemInnerApp.access$200(GameWallUnitOfferListItemInnerApp.this)) - passed) * 1000);
                                    return;
                                }
                                GameWallUnitOfferListItemInnerApp.this.title.setText(GameWallUnitOfferListItemInnerApp.access$300(GameWallUnitOfferListItemInnerApp.this, 0, false));
                                if (GameWallUnitOfferListItemInnerApp.access$400(GameWallUnitOfferListItemInnerApp.this) != null) {
                                    GameWallUnitOfferListItemInnerApp.access$400(GameWallUnitOfferListItemInnerApp.this).cancel();
                                }
                                GameWallUnitOfferListItemInnerApp.access$402(GameWallUnitOfferListItemInnerApp.this, null);
                                if (innerApp.isReward()) {
                                    innerApp.checkAndSetActive(GameWallUnitOfferListItemInnerApp.this.getContext());
                                    if (GameWallUnitOfferListItemInnerApp.access$000(GameWallUnitOfferListItemInnerApp.this) != null) {
                                        GameWallUnitOfferListItemInnerApp.access$000(GameWallUnitOfferListItemInnerApp.this).onRewardActive(innerApp);
                                    }
                                    GameWallUnitOfferListItemInnerApp.this.update(innerApp);
                                }
                            }
                        }
                    });
                }
            }, 0L, 500L);
        }
    }

    public void safedk_GameWallUnitOfferListItemInnerApp_setRewardListener_551444b264f0554b3ba939c8d5eabe3a(OnRewardIconListener p0) {
        this.rewardListener = p0;
    }
}
