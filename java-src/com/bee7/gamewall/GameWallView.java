package com.bee7.gamewall;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.bee7.gamewall.assets.AnimFactory;
import com.bee7.gamewall.dialogs.DialogDebug;
import com.bee7.gamewall.dialogs.DialogNoInternet;
import com.bee7.gamewall.dialogs.DialogRedirecting;
import com.bee7.gamewall.dialogs.DialogTutorial;
import com.bee7.gamewall.dialogs.ExternalOfferDialog;
import com.bee7.gamewall.interfaces.BannerNotificationGameWallInterface;
import com.bee7.gamewall.interfaces.Bee7ExternalOffer;
import com.bee7.gamewall.interfaces.Bee7GameWallManager;
import com.bee7.gamewall.interfaces.Bee7GameWallManagerV3;
import com.bee7.gamewall.interfaces.OnLayout;
import com.bee7.gamewall.interfaces.OnOfferClickListener;
import com.bee7.gamewall.interfaces.OnRewardIconListener;
import com.bee7.gamewall.interfaces.OnVideoClickListener;
import com.bee7.gamewall.interfaces.OnVideoRewardGeneratedListener;
import com.bee7.gamewall.interfaces.OnVideoWithRewardPlayingListener;
import com.bee7.gamewall.interfaces.ViewContainerClient;
import com.bee7.gamewall.tasks.GameWallTaskWorker;
import com.bee7.gamewall.tasks.GameWallTaskWorkerTaskListener;
import com.bee7.gamewall.tasks.GenerateGameWallUnitAsyncTask;
import com.bee7.gamewall.tasks.GenerateGameWallUnitExternalAsyncTask;
import com.bee7.gamewall.tasks.GenerateGameWallUnitListHolderAsyncTask;
import com.bee7.gamewall.tasks.GenerateGameWallUnitVideoAsyncTask;
import com.bee7.gamewall.video.VideoComponent;
import com.bee7.gamewall.video.VideoDialog;
import com.bee7.gamewall.views.Bee7FrameLayout;
import com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer;
import com.bee7.sdk.common.util.SharedPreferencesRewardsHelper;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes.dex */
public class GameWallView extends RelativeLayout implements OnVideoWithRewardPlayingListener {
    private static final String TAG = null;
    public static final Object lastClickSync = null;
    public static long lastClickTimestamp;
    private int appsCount;
    private BannerNotificationGameWallInterface bannerNotificationInterface;
    private int column1;
    private int connectedPosition;
    private Button debugButton;
    private DialogDebug.DialogDebugInterface dialogDebugInterface;
    private DialogTutorial dialogTutorial;
    public boolean disableClickEvents;
    private ExternalOfferDialog externalOfferDialog;
    private AppOffer firstInnerApp;
    private boolean firstInnerAppAdded;
    private boolean firstOfferListInColumn1Group;
    private GameWallConfiguration gameWallConfiguration;
    private Bee7FrameLayout gameWallHeaderFrameLayout;
    private LinearLayout gamesColumn1;
    private ScrollView gamesScrollView;
    private Handler handler;
    private boolean immersiveMode;
    private List<String> impressionOffersAlreadySent;
    private Bee7GameWallManager manager;
    private DialogRedirecting minigameLoadingDialog;
    private int offersPosition;
    private OnVideoRewardGeneratedListener onVideoRewardGeneratedListener;
    private List<AppOffer> primaryVideoOffers;
    private Publisher publisher;
    private OnRewardIconListener rewardListener;
    private ViewTreeObserver.OnScrollChangedListener scrollChangedListener;
    private int tempUnitViewsCount1;
    private VideoDialog videoDialog;
    private GameWallUnitOffer videoUnit;
    private ViewGroup videoUnitHolder;
    private GameWallTaskWorker worker;

    /* JADX INFO: loaded from: classes4.dex */
    public interface MinigameStartedListener {
        void onMinigameEnded();

        void onMinigameStarted();
    }

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;-><clinit>()V");
            safedk_GameWallView_clinit_c04734ec52d1ea365171a751c63577c0();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallView(Context context) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallView(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    static /* synthetic */ String access$000() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$000()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$000()Ljava/lang/String;");
        String str = TAG;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$000()Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ ScrollView access$100(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$100(Lcom/bee7/gamewall/GameWallView;)Landroid/widget/ScrollView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new ScrollView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$100(Lcom/bee7/gamewall/GameWallView;)Landroid/widget/ScrollView;");
        ScrollView scrollView = x0.gamesScrollView;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$100(Lcom/bee7/gamewall/GameWallView;)Landroid/widget/ScrollView;");
        return scrollView;
    }

    static /* synthetic */ Bee7GameWallManager access$1000(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1000(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1000(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;");
        Bee7GameWallManager bee7GameWallManager = x0.manager;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1000(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;");
        return bee7GameWallManager;
    }

    static /* synthetic */ DialogDebug.DialogDebugInterface access$1100(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1100(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/dialogs/DialogDebug$DialogDebugInterface;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1100(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/dialogs/DialogDebug$DialogDebugInterface;");
        DialogDebug.DialogDebugInterface dialogDebugInterface = x0.dialogDebugInterface;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1100(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/dialogs/DialogDebug$DialogDebugInterface;");
        return dialogDebugInterface;
    }

    static /* synthetic */ DialogRedirecting access$1200(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1200(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/dialogs/DialogRedirecting;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (DialogRedirecting) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/dialogs/DialogRedirecting;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1200(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/dialogs/DialogRedirecting;");
        DialogRedirecting dialogRedirecting = x0.minigameLoadingDialog;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1200(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/dialogs/DialogRedirecting;");
        return dialogRedirecting;
    }

    static /* synthetic */ DialogRedirecting access$1202(GameWallView x0, DialogRedirecting x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1202(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/gamewall/dialogs/DialogRedirecting;)Lcom/bee7/gamewall/dialogs/DialogRedirecting;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (DialogRedirecting) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/dialogs/DialogRedirecting;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1202(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/gamewall/dialogs/DialogRedirecting;)Lcom/bee7/gamewall/dialogs/DialogRedirecting;");
        DialogRedirecting dialogRedirecting = x0.minigameLoadingDialog = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1202(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/gamewall/dialogs/DialogRedirecting;)Lcom/bee7/gamewall/dialogs/DialogRedirecting;");
        return dialogRedirecting;
    }

    static /* synthetic */ void access$1300(GameWallView x0, AppOffer x1, AppOfferWithResult x2, long x3, boolean x4, AppOffersModel.VideoPrequalType x5) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1300(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;JZLcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1300(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;JZLcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;)V");
            x0.showVideoDialog(x1, x2, x3, x4, x5);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1300(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;JZLcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;)V");
        }
    }

    static /* synthetic */ void access$1400(GameWallView x0, View x1, LinearLayout.LayoutParams x2, int x3, int x4) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1400(Lcom/bee7/gamewall/GameWallView;Landroid/view/View;Landroid/widget/LinearLayout$LayoutParams;II)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1400(Lcom/bee7/gamewall/GameWallView;Landroid/view/View;Landroid/widget/LinearLayout$LayoutParams;II)V");
            x0.addViewToColumn(x1, x2, x3, x4);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1400(Lcom/bee7/gamewall/GameWallView;Landroid/view/View;Landroid/widget/LinearLayout$LayoutParams;II)V");
        }
    }

    static /* synthetic */ int access$1500(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1500(Lcom/bee7/gamewall/GameWallView;)I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1500(Lcom/bee7/gamewall/GameWallView;)I");
        int i = x0.appsCount;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1500(Lcom/bee7/gamewall/GameWallView;)I");
        return i;
    }

    static /* synthetic */ int access$1502(GameWallView x0, int x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1502(Lcom/bee7/gamewall/GameWallView;I)I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1502(Lcom/bee7/gamewall/GameWallView;I)I");
        int i = x0.appsCount = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1502(Lcom/bee7/gamewall/GameWallView;I)I");
        return i;
    }

    static /* synthetic */ int access$1508(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1508(Lcom/bee7/gamewall/GameWallView;)I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1508(Lcom/bee7/gamewall/GameWallView;)I");
        int iSafedk_GameWallView_access$1508_fc0faa342b8c39d51b1c48b093fb5244 = safedk_GameWallView_access$1508_fc0faa342b8c39d51b1c48b093fb5244(x0);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1508(Lcom/bee7/gamewall/GameWallView;)I");
        return iSafedk_GameWallView_access$1508_fc0faa342b8c39d51b1c48b093fb5244;
    }

    static /* synthetic */ int access$1600(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1600(Lcom/bee7/gamewall/GameWallView;)I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1600(Lcom/bee7/gamewall/GameWallView;)I");
        int i = x0.offersPosition;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1600(Lcom/bee7/gamewall/GameWallView;)I");
        return i;
    }

    static /* synthetic */ int access$1700(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1700(Lcom/bee7/gamewall/GameWallView;)I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1700(Lcom/bee7/gamewall/GameWallView;)I");
        int i = x0.connectedPosition;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1700(Lcom/bee7/gamewall/GameWallView;)I");
        return i;
    }

    static /* synthetic */ void access$1800(GameWallView x0, AppOffer x1, AppOfferWithResult x2) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1800(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1800(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;)V");
            x0.showVideoView(x1, x2);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1800(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;)V");
        }
    }

    static /* synthetic */ void access$1900(GameWallView x0, GameWallUnitOffer x1, LinearLayout.LayoutParams x2, int x3, int x4, boolean x5) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$1900(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/gamewall/GameWallUnitOffer;Landroid/widget/LinearLayout$LayoutParams;IIZ)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$1900(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/gamewall/GameWallUnitOffer;Landroid/widget/LinearLayout$LayoutParams;IIZ)V");
            x0.addTopVideoUnit(x1, x2, x3, x4, x5);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$1900(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/gamewall/GameWallUnitOffer;Landroid/widget/LinearLayout$LayoutParams;IIZ)V");
        }
    }

    static /* synthetic */ GameWallConfiguration access$200(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$200(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/sdk/publisher/GameWallConfiguration;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$200(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/sdk/publisher/GameWallConfiguration;");
        GameWallConfiguration gameWallConfiguration = x0.gameWallConfiguration;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$200(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/sdk/publisher/GameWallConfiguration;");
        return gameWallConfiguration;
    }

    static /* synthetic */ void access$2000(GameWallView x0, int x1, int x2) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$2000(Lcom/bee7/gamewall/GameWallView;II)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$2000(Lcom/bee7/gamewall/GameWallView;II)V");
            x0.smoothScrollToListItem(x1, x2);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$2000(Lcom/bee7/gamewall/GameWallView;II)V");
        }
    }

    static /* synthetic */ boolean access$2100(GameWallView x0, View x1, float x2, float x3) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$2100(Lcom/bee7/gamewall/GameWallView;Landroid/view/View;FF)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$2100(Lcom/bee7/gamewall/GameWallView;Landroid/view/View;FF)Z");
        boolean zIsVideoViewVisible = x0.isVideoViewVisible(x1, x2, x3);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$2100(Lcom/bee7/gamewall/GameWallView;Landroid/view/View;FF)Z");
        return zIsVideoViewVisible;
    }

    static /* synthetic */ GameWallUnitOffer access$2200(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$2200(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/GameWallUnitOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (GameWallUnitOffer) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/GameWallUnitOffer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$2200(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/GameWallUnitOffer;");
        GameWallUnitOffer gameWallUnitOffer = x0.videoUnit;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$2200(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/GameWallUnitOffer;");
        return gameWallUnitOffer;
    }

    static /* synthetic */ boolean access$2300(GameWallView x0, View x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$2300(Lcom/bee7/gamewall/GameWallView;Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$2300(Lcom/bee7/gamewall/GameWallView;Landroid/view/View;)Z");
        boolean zIsViewVisible = x0.isViewVisible(x1);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$2300(Lcom/bee7/gamewall/GameWallView;Landroid/view/View;)Z");
        return zIsViewVisible;
    }

    static /* synthetic */ List access$2400(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$2400(Lcom/bee7/gamewall/GameWallView;)Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$2400(Lcom/bee7/gamewall/GameWallView;)Ljava/util/List;");
        List list = x0.impressionOffersAlreadySent;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$2400(Lcom/bee7/gamewall/GameWallView;)Ljava/util/List;");
        return list;
    }

    static /* synthetic */ LinearLayout access$2500(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$2500(Lcom/bee7/gamewall/GameWallView;)Landroid/widget/LinearLayout;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new LinearLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$2500(Lcom/bee7/gamewall/GameWallView;)Landroid/widget/LinearLayout;");
        LinearLayout linearLayout = x0.gamesColumn1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$2500(Lcom/bee7/gamewall/GameWallView;)Landroid/widget/LinearLayout;");
        return linearLayout;
    }

    static /* synthetic */ VideoDialog access$2600(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$2600(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/video/VideoDialog;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (VideoDialog) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/video/VideoDialog;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$2600(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/video/VideoDialog;");
        VideoDialog videoDialog = x0.videoDialog;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$2600(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/video/VideoDialog;");
        return videoDialog;
    }

    static /* synthetic */ List access$2700(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$2700(Lcom/bee7/gamewall/GameWallView;)Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$2700(Lcom/bee7/gamewall/GameWallView;)Ljava/util/List;");
        List list = x0.primaryVideoOffers;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$2700(Lcom/bee7/gamewall/GameWallView;)Ljava/util/List;");
        return list;
    }

    static /* synthetic */ boolean access$300(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$300(Lcom/bee7/gamewall/GameWallView;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$300(Lcom/bee7/gamewall/GameWallView;)Z");
        boolean zShouldHideFooter = x0.shouldHideFooter();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$300(Lcom/bee7/gamewall/GameWallView;)Z");
        return zShouldHideFooter;
    }

    static /* synthetic */ Publisher access$400(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$400(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/sdk/publisher/Publisher;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$400(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/sdk/publisher/Publisher;");
        Publisher publisher = x0.publisher;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$400(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/sdk/publisher/Publisher;");
        return publisher;
    }

    static /* synthetic */ DialogTutorial access$500(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$500(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/dialogs/DialogTutorial;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (DialogTutorial) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/dialogs/DialogTutorial;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$500(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/dialogs/DialogTutorial;");
        DialogTutorial dialogTutorial = x0.dialogTutorial;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$500(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/dialogs/DialogTutorial;");
        return dialogTutorial;
    }

    static /* synthetic */ DialogTutorial access$502(GameWallView x0, DialogTutorial x1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$502(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/gamewall/dialogs/DialogTutorial;)Lcom/bee7/gamewall/dialogs/DialogTutorial;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (DialogTutorial) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/dialogs/DialogTutorial;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$502(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/gamewall/dialogs/DialogTutorial;)Lcom/bee7/gamewall/dialogs/DialogTutorial;");
        DialogTutorial dialogTutorial = x0.dialogTutorial = x1;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$502(Lcom/bee7/gamewall/GameWallView;Lcom/bee7/gamewall/dialogs/DialogTutorial;)Lcom/bee7/gamewall/dialogs/DialogTutorial;");
        return dialogTutorial;
    }

    static /* synthetic */ boolean access$600(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$600(Lcom/bee7/gamewall/GameWallView;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$600(Lcom/bee7/gamewall/GameWallView;)Z");
        boolean z = x0.immersiveMode;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$600(Lcom/bee7/gamewall/GameWallView;)Z");
        return z;
    }

    static /* synthetic */ BannerNotificationGameWallInterface access$700(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$700(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/interfaces/BannerNotificationGameWallInterface;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$700(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/interfaces/BannerNotificationGameWallInterface;");
        BannerNotificationGameWallInterface bannerNotificationGameWallInterface = x0.bannerNotificationInterface;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$700(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/interfaces/BannerNotificationGameWallInterface;");
        return bannerNotificationGameWallInterface;
    }

    static /* synthetic */ void access$800(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$800(Lcom/bee7/gamewall/GameWallView;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$800(Lcom/bee7/gamewall/GameWallView;)V");
            x0.calculateShownOffers();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$800(Lcom/bee7/gamewall/GameWallView;)V");
        }
    }

    static /* synthetic */ OnVideoRewardGeneratedListener access$900(GameWallView x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->access$900(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->access$900(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;");
        OnVideoRewardGeneratedListener onVideoRewardGeneratedListener = x0.onVideoRewardGeneratedListener;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->access$900(Lcom/bee7/gamewall/GameWallView;)Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;");
        return onVideoRewardGeneratedListener;
    }

    private void addRemaningConnectedOffers(List<AppOffer> list, List<AppOffer> list2, int numberOfItemsInGwUnitListHolder) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->addRemaningConnectedOffers(Ljava/util/List;Ljava/util/List;I)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->addRemaningConnectedOffers(Ljava/util/List;Ljava/util/List;I)V");
            safedk_GameWallView_addRemaningConnectedOffers_cc13d5f1a931ff232c035ba197468c40(list, list2, numberOfItemsInGwUnitListHolder);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->addRemaningConnectedOffers(Ljava/util/List;Ljava/util/List;I)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTopVideoUnit(GameWallUnitOffer gameWallUnitOffer, LinearLayout.LayoutParams layoutParams, int layoutIndex, int column, boolean replacing) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->addTopVideoUnit(Lcom/bee7/gamewall/GameWallUnitOffer;Landroid/widget/LinearLayout$LayoutParams;IIZ)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->addTopVideoUnit(Lcom/bee7/gamewall/GameWallUnitOffer;Landroid/widget/LinearLayout$LayoutParams;IIZ)V");
            safedk_GameWallView_addTopVideoUnit_438b03bfc7c90f4ea038d0f0dc51cca8(gameWallUnitOffer, layoutParams, layoutIndex, column, replacing);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->addTopVideoUnit(Lcom/bee7/gamewall/GameWallUnitOffer;Landroid/widget/LinearLayout$LayoutParams;IIZ)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addViewToColumn(View view, LinearLayout.LayoutParams layoutParams, int layoutIndex, int column) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->addViewToColumn(Landroid/view/View;Landroid/widget/LinearLayout$LayoutParams;II)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->addViewToColumn(Landroid/view/View;Landroid/widget/LinearLayout$LayoutParams;II)V");
            safedk_GameWallView_addViewToColumn_8eef6d0f091309b750d03efa3e1bb287(view, layoutParams, layoutIndex, column);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->addViewToColumn(Landroid/view/View;Landroid/widget/LinearLayout$LayoutParams;II)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculateShownOffers() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->calculateShownOffers()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->calculateShownOffers()V");
            safedk_GameWallView_calculateShownOffers_3401a0e07baa6fa9c4bf59ec1ac79567();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->calculateShownOffers()V");
        }
    }

    private void createOfferBanner(AppOffer appOffer, GameWallConfiguration.UnitType unitType, int index, int column, GameWallConfiguration.LayoutType layoutType) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->createOfferBanner(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->createOfferBanner(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
            safedk_GameWallView_createOfferBanner_72344d49be61ebc2c51169f477fb37a4(appOffer, unitType, index, column, layoutType);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->createOfferBanner(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
        }
    }

    private void createOfferExternal(AppOffer appOffer, GameWallUnitOffer previousUnitOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->createOfferExternal(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/GameWallUnitOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->createOfferExternal(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/GameWallUnitOffer;)V");
            safedk_GameWallView_createOfferExternal_87c3e9c589ddd606ff70159289962d8c(appOffer, previousUnitOffer);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->createOfferExternal(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/GameWallUnitOffer;)V");
        }
    }

    private void createOfferExternal(AppOffer appOffer, GameWallConfiguration.UnitType unitType, int index, int column, GameWallConfiguration.LayoutType layoutType) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->createOfferExternal(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->createOfferExternal(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
            safedk_GameWallView_createOfferExternal_c2450f16ce8aacf1940ae48c608df35a(appOffer, unitType, index, column, layoutType);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->createOfferExternal(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
        }
    }

    private void createOfferExternal(AppOffer appOffer, GameWallConfiguration.UnitType unitType, int index, int column, GameWallConfiguration.LayoutType layoutType, boolean replacing) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->createOfferExternal(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->createOfferExternal(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;Z)V");
            safedk_GameWallView_createOfferExternal_ff80884c0b685b585b94bb79adc143f1(appOffer, unitType, index, column, layoutType, replacing);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->createOfferExternal(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;Z)V");
        }
    }

    private void createOfferList(List<GameWallUnitOfferList.OfferTypePair> list, GameWallConfiguration.UnitType offerType, int index, int column, boolean firstInColumnGroup, GameWallConfiguration.LayoutType layoutType) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->createOfferList(Ljava/util/List;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIZLcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->createOfferList(Ljava/util/List;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIZLcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
            safedk_GameWallView_createOfferList_5e7191a162cde9c741b4ab4a488830ae(list, offerType, index, column, firstInColumnGroup, layoutType);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->createOfferList(Ljava/util/List;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IIZLcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
        }
    }

    private void createOfferVideo(AppOffer appOffer, GameWallUnitOffer previousUnitOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->createOfferVideo(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/GameWallUnitOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->createOfferVideo(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/GameWallUnitOffer;)V");
            safedk_GameWallView_createOfferVideo_7b2955d3b90679e6f85cdb59567b2dfc(appOffer, previousUnitOffer);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->createOfferVideo(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/gamewall/GameWallUnitOffer;)V");
        }
    }

    private void createOfferVideo(AppOffer appOffer, GameWallConfiguration.UnitType unitType, int index, int column, GameWallConfiguration.LayoutType layoutType) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->createOfferVideo(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->createOfferVideo(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
            safedk_GameWallView_createOfferVideo_870ea1a1ad357c22d918a8ad5a0f9cf2(appOffer, unitType, index, column, layoutType);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->createOfferVideo(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;)V");
        }
    }

    private void createOfferVideo(AppOffer appOffer, GameWallConfiguration.UnitType unitType, int index, int column, GameWallConfiguration.LayoutType layoutType, boolean replacing) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->createOfferVideo(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->createOfferVideo(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;Z)V");
            safedk_GameWallView_createOfferVideo_ccc0bf33c7e2fef67bd88c3a9115a135(appOffer, unitType, index, column, layoutType, replacing);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->createOfferVideo(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;IILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;Z)V");
        }
    }

    private void insertGameWallUnit(GameWallConfiguration.UnitType offerType, List<AppOffer> list, List<AppOffer> list2, int column, GameWallConfiguration.LayoutType layoutType, int numberOfItemsInGwUnitListHolder, List<AppOffer> list3) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->insertGameWallUnit(Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;Ljava/util/List;Ljava/util/List;ILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;ILjava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->insertGameWallUnit(Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;Ljava/util/List;Ljava/util/List;ILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;ILjava/util/List;)V");
            safedk_GameWallView_insertGameWallUnit_5219756916d88933d40e584cdc593406(offerType, list, list2, column, layoutType, numberOfItemsInGwUnitListHolder, list3);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->insertGameWallUnit(Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;Ljava/util/List;Ljava/util/List;ILcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;ILjava/util/List;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isVideoViewVisible(View view, float topOffset, float bottomOffest) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->isVideoViewVisible(Landroid/view/View;FF)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->isVideoViewVisible(Landroid/view/View;FF)Z");
        boolean zSafedk_GameWallView_isVideoViewVisible_ee28c9d21101d7cf78c5a846cb4886b9 = safedk_GameWallView_isVideoViewVisible_ee28c9d21101d7cf78c5a846cb4886b9(view, topOffset, bottomOffest);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->isVideoViewVisible(Landroid/view/View;FF)Z");
        return zSafedk_GameWallView_isVideoViewVisible_ee28c9d21101d7cf78c5a846cb4886b9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isViewVisible(View view) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->isViewVisible(Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->isViewVisible(Landroid/view/View;)Z");
        boolean zSafedk_GameWallView_isViewVisible_f96009f7ece2fe8082101f51ad821c32 = safedk_GameWallView_isViewVisible_f96009f7ece2fe8082101f51ad821c32(view);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->isViewVisible(Landroid/view/View;)Z");
        return zSafedk_GameWallView_isViewVisible_f96009f7ece2fe8082101f51ad821c32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldHideFooter() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->shouldHideFooter()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->shouldHideFooter()Z");
        boolean zSafedk_GameWallView_shouldHideFooter_9902af6ea41fb4a3aaa8c13b005adf92 = safedk_GameWallView_shouldHideFooter_9902af6ea41fb4a3aaa8c13b005adf92();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->shouldHideFooter()Z");
        return zSafedk_GameWallView_shouldHideFooter_9902af6ea41fb4a3aaa8c13b005adf92;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showVideoDialog(AppOffer appOffer, AppOfferWithResult appOfferWithResult, long currentProgress, boolean videoMuted, AppOffersModel.VideoPrequalType videoPrequalType) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->showVideoDialog(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;JZLcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->showVideoDialog(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;JZLcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;)V");
            safedk_GameWallView_showVideoDialog_2dd0552b4af7a1acd862bdb5f449f2be(appOffer, appOfferWithResult, currentProgress, videoMuted, videoPrequalType);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->showVideoDialog(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;JZLcom/bee7/sdk/publisher/appoffer/AppOffersModel$VideoPrequalType;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showVideoView(AppOffer appOffer, AppOfferWithResult appOfferWithResult) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->showVideoView(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->showVideoView(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;)V");
            safedk_GameWallView_showVideoView_f4eb1eca39e0a6c905d3df27ba1bec44(appOffer, appOfferWithResult);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->showVideoView(Lcom/bee7/sdk/publisher/appoffer/AppOffer;Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smoothScrollToListItem(int column, int index) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->smoothScrollToListItem(II)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->smoothScrollToListItem(II)V");
            safedk_GameWallView_smoothScrollToListItem_05b710d6e87f4d52c51aeec70305aef1(column, index);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->smoothScrollToListItem(II)V");
        }
    }

    protected void addTopOffset(int index) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->addTopOffset(I)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->addTopOffset(I)V");
            safedk_GameWallView_addTopOffset_666c2f981688584d6c403c7224da2507(index);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->addTopOffset(I)V");
        }
    }

    protected void addTopOffset(int index, View view) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->addTopOffset(ILandroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->addTopOffset(ILandroid/view/View;)V");
            safedk_GameWallView_addTopOffset_fd3d49c2a5e7aa1eb63bf737b67204f6(index, view);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->addTopOffset(ILandroid/view/View;)V");
        }
    }

    protected void checkIconEffects() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->checkIconEffects()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->checkIconEffects()V");
            safedk_GameWallView_checkIconEffects_13d018f6b953d28741f5230c944d9400();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->checkIconEffects()V");
        }
    }

    public void cleanup() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->cleanup()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->cleanup()V");
            safedk_GameWallView_cleanup_62ac4d7a7269d55136aa597874ec5354();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->cleanup()V");
        }
    }

    public void closeExternalOffer() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->closeExternalOffer()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->closeExternalOffer()V");
            safedk_GameWallView_closeExternalOffer_8b933d064b0376c5d71963b344efcf53();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->closeExternalOffer()V");
        }
    }

    public boolean closeVideo(boolean showCloseNotice) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->closeVideo(Z)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->closeVideo(Z)Z");
        boolean zSafedk_GameWallView_closeVideo_a1387e7b2bfa0c6d772461b0df3dc1fb = safedk_GameWallView_closeVideo_a1387e7b2bfa0c6d772461b0df3dc1fb(showCloseNotice);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->closeVideo(Z)Z");
        return zSafedk_GameWallView_closeVideo_a1387e7b2bfa0c6d772461b0df3dc1fb;
    }

    public void externalOfferClicked(Bee7ExternalOffer offer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->externalOfferClicked(Lcom/bee7/gamewall/interfaces/Bee7ExternalOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->externalOfferClicked(Lcom/bee7/gamewall/interfaces/Bee7ExternalOffer;)V");
            safedk_GameWallView_externalOfferClicked_ec3cc1106095cba458f1d6ccbe02289b(offer);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->externalOfferClicked(Lcom/bee7/gamewall/interfaces/Bee7ExternalOffer;)V");
        }
    }

    public GameWallUnitOfferBanner findGwUnitOfferBanner(String appOfferId) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->findGwUnitOfferBanner(Ljava/lang/String;)Lcom/bee7/gamewall/GameWallUnitOfferBanner;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (GameWallUnitOfferBanner) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/GameWallUnitOfferBanner;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->findGwUnitOfferBanner(Ljava/lang/String;)Lcom/bee7/gamewall/GameWallUnitOfferBanner;");
        GameWallUnitOfferBanner gameWallUnitOfferBannerSafedk_GameWallView_findGwUnitOfferBanner_fef45946549071f0548ef8d7ac2f3457 = safedk_GameWallView_findGwUnitOfferBanner_fef45946549071f0548ef8d7ac2f3457(appOfferId);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->findGwUnitOfferBanner(Ljava/lang/String;)Lcom/bee7/gamewall/GameWallUnitOfferBanner;");
        return gameWallUnitOfferBannerSafedk_GameWallView_findGwUnitOfferBanner_fef45946549071f0548ef8d7ac2f3457;
    }

    public GameWallUnitOffer findViewWithExternalOfferView() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->findViewWithExternalOfferView()Lcom/bee7/gamewall/GameWallUnitOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (GameWallUnitOffer) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/GameWallUnitOffer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->findViewWithExternalOfferView()Lcom/bee7/gamewall/GameWallUnitOffer;");
        GameWallUnitOffer gameWallUnitOfferSafedk_GameWallView_findViewWithExternalOfferView_0d36e03e8be495a2d47fa9734b55e88f = safedk_GameWallView_findViewWithExternalOfferView_0d36e03e8be495a2d47fa9734b55e88f();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->findViewWithExternalOfferView()Lcom/bee7/gamewall/GameWallUnitOffer;");
        return gameWallUnitOfferSafedk_GameWallView_findViewWithExternalOfferView_0d36e03e8be495a2d47fa9734b55e88f;
    }

    public GameWallUnitOffer findViewWithVideoView() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->findViewWithVideoView()Lcom/bee7/gamewall/GameWallUnitOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (GameWallUnitOffer) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/GameWallUnitOffer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->findViewWithVideoView()Lcom/bee7/gamewall/GameWallUnitOffer;");
        GameWallUnitOffer gameWallUnitOfferSafedk_GameWallView_findViewWithVideoView_3d8b5cad65e53185157d665613fff83c = safedk_GameWallView_findViewWithVideoView_3d8b5cad65e53185157d665613fff83c();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->findViewWithVideoView()Lcom/bee7/gamewall/GameWallUnitOffer;");
        return gameWallUnitOfferSafedk_GameWallView_findViewWithVideoView_3d8b5cad65e53185157d665613fff83c;
    }

    public View getAnchorView() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->getAnchorView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->getAnchorView()Landroid/view/View;");
        View viewSafedk_GameWallView_getAnchorView_301538da86b662c0f3e48bf64cd008af = safedk_GameWallView_getAnchorView_301538da86b662c0f3e48bf64cd008af();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->getAnchorView()Landroid/view/View;");
        return viewSafedk_GameWallView_getAnchorView_301538da86b662c0f3e48bf64cd008af;
    }

    public AppOffer getAppOffer(String appOfferId) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        AppOffer appOfferSafedk_GameWallView_getAppOffer_32c9222d8bca04e11429dfd9636734fa = safedk_GameWallView_getAppOffer_32c9222d8bca04e11429dfd9636734fa(appOfferId);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
        return appOfferSafedk_GameWallView_getAppOffer_32c9222d8bca04e11429dfd9636734fa;
    }

    public ScrollView getGamesScrollView() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->getGamesScrollView()Landroid/widget/ScrollView;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new ScrollView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->getGamesScrollView()Landroid/widget/ScrollView;");
        ScrollView scrollViewSafedk_GameWallView_getGamesScrollView_10897d15855c37497d49df762dbb475f = safedk_GameWallView_getGamesScrollView_10897d15855c37497d49df762dbb475f();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->getGamesScrollView()Landroid/widget/ScrollView;");
        return scrollViewSafedk_GameWallView_getGamesScrollView_10897d15855c37497d49df762dbb475f;
    }

    public VideoDialog getVideoDialog() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->getVideoDialog()Lcom/bee7/gamewall/video/VideoDialog;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (VideoDialog) DexBridge.generateEmptyObject("Lcom/bee7/gamewall/video/VideoDialog;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->getVideoDialog()Lcom/bee7/gamewall/video/VideoDialog;");
        VideoDialog videoDialogSafedk_GameWallView_getVideoDialog_12c96d28a79d0a5bcfc9669e6082a283 = safedk_GameWallView_getVideoDialog_12c96d28a79d0a5bcfc9669e6082a283();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->getVideoDialog()Lcom/bee7/gamewall/video/VideoDialog;");
        return videoDialogSafedk_GameWallView_getVideoDialog_12c96d28a79d0a5bcfc9669e6082a283;
    }

    public void init(Publisher publisher, OnVideoRewardGeneratedListener onVideoRewardGeneratedListener, boolean immersiveMode, BannerNotificationGameWallInterface bannerNotificationInterface, Bee7GameWallManager manager, DialogDebug.DialogDebugInterface dialogDebugInterface) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->init(Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;ZLcom/bee7/gamewall/interfaces/BannerNotificationGameWallInterface;Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;Lcom/bee7/gamewall/dialogs/DialogDebug$DialogDebugInterface;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->init(Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;ZLcom/bee7/gamewall/interfaces/BannerNotificationGameWallInterface;Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;Lcom/bee7/gamewall/dialogs/DialogDebug$DialogDebugInterface;)V");
            safedk_GameWallView_init_3ce3281d999acdd775eee621b4706992(publisher, onVideoRewardGeneratedListener, immersiveMode, bannerNotificationInterface, manager, dialogDebugInterface);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->init(Lcom/bee7/sdk/publisher/Publisher;Lcom/bee7/gamewall/interfaces/OnVideoRewardGeneratedListener;ZLcom/bee7/gamewall/interfaces/BannerNotificationGameWallInterface;Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;Lcom/bee7/gamewall/dialogs/DialogDebug$DialogDebugInterface;)V");
        }
    }

    public boolean isVideoCloseNoticeShowing() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->isVideoCloseNoticeShowing()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->isVideoCloseNoticeShowing()Z");
        boolean zSafedk_GameWallView_isVideoCloseNoticeShowing_a684ffa3194a1a4466edcf9340af5fbc = safedk_GameWallView_isVideoCloseNoticeShowing_a684ffa3194a1a4466edcf9340af5fbc();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->isVideoCloseNoticeShowing()Z");
        return zSafedk_GameWallView_isVideoCloseNoticeShowing_a684ffa3194a1a4466edcf9340af5fbc;
    }

    public boolean isVideoWithRewardPlaying() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->isVideoWithRewardPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->isVideoWithRewardPlaying()Z");
        boolean zSafedk_GameWallView_isVideoWithRewardPlaying_5dd682e5528267554ab080db7cb927da = safedk_GameWallView_isVideoWithRewardPlaying_5dd682e5528267554ab080db7cb927da();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->isVideoWithRewardPlaying()Z");
        return zSafedk_GameWallView_isVideoWithRewardPlaying_5dd682e5528267554ab080db7cb927da;
    }

    public void onDestroy() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->onDestroy()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->onDestroy()V");
            safedk_GameWallView_onDestroy_b0cdbf40087c6dbf60da02f5743aa847();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->onDestroy()V");
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->onFinishInflate()V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onFinishInflate();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->onFinishInflate()V");
        safedk_GameWallView_onFinishInflate_c0785583edb22001f5329e2a777ef5a4();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->onFinishInflate()V");
    }

    public void onHeaderHeightChanged(int viewHeight) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->onHeaderHeightChanged(I)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->onHeaderHeightChanged(I)V");
            safedk_GameWallView_onHeaderHeightChanged_a16e08bb11d88ad49ebf01cbbecad98d(viewHeight);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->onHeaderHeightChanged(I)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void onPause() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->onPause()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->onPause()V");
            safedk_GameWallView_onPause_24b80df82223704a66afeadc5d548c63();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->onPause()V");
        }
    }

    public void onResume() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->onResume()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->onResume()V");
            safedk_GameWallView_onResume_60a633854b063dbec8463c11c61c14b9();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->onResume()V");
        }
    }

    @Override // com.bee7.gamewall.interfaces.OnVideoWithRewardPlayingListener
    public void onVideoWithRewardPlaying(int column, int index, GameWallUnitOfferBanner gwUnitOfferBanner) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->onVideoWithRewardPlaying(IILcom/bee7/gamewall/GameWallUnitOfferBanner;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->onVideoWithRewardPlaying(IILcom/bee7/gamewall/GameWallUnitOfferBanner;)V");
            safedk_GameWallView_onVideoWithRewardPlaying_b99e34e0f78eba55f4b997da63aa7063(column, index, gwUnitOfferBanner);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->onVideoWithRewardPlaying(IILcom/bee7/gamewall/GameWallUnitOfferBanner;)V");
        }
    }

    public void removeAllCallbacks() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->removeAllCallbacks()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->removeAllCallbacks()V");
            safedk_GameWallView_removeAllCallbacks_b3bdbc1c3a1ecf2b4dbfcfc9144ccc4b();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->removeAllCallbacks()V");
        }
    }

    public void removeOfferViews() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->removeOfferViews()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->removeOfferViews()V");
            safedk_GameWallView_removeOfferViews_6b1e11d11239d20c75bf893a4950abf5();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->removeOfferViews()V");
        }
    }

    public void setHeader(View header) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->setHeader(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->setHeader(Landroid/view/View;)V");
            safedk_GameWallView_setHeader_bb6f6e65fdbccd1d42e147bf8556096d(header);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->setHeader(Landroid/view/View;)V");
        }
    }

    void setManager(Bee7GameWallManager manager) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->setManager(Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->setManager(Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;)V");
            safedk_GameWallView_setManager_6ef5665012e4a1f0e2ece5c8590ed423(manager);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->setManager(Lcom/bee7/gamewall/interfaces/Bee7GameWallManager;)V");
        }
    }

    public void setRewardListener(OnRewardIconListener rewardListener) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->setRewardListener(Lcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->setRewardListener(Lcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
            safedk_GameWallView_setRewardListener_bb5d487ae3851dfd95410f6b847c3d41(rewardListener);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->setRewardListener(Lcom/bee7/gamewall/interfaces/OnRewardIconListener;)V");
        }
    }

    public View showExternalOfferDialog(Bee7ExternalOffer externalOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->showExternalOfferDialog(Lcom/bee7/gamewall/interfaces/Bee7ExternalOffer;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->showExternalOfferDialog(Lcom/bee7/gamewall/interfaces/Bee7ExternalOffer;)Landroid/view/View;");
        View viewSafedk_GameWallView_showExternalOfferDialog_0cf4f5a554ad3f455602a989a925cb00 = safedk_GameWallView_showExternalOfferDialog_0cf4f5a554ad3f455602a989a925cb00(externalOffer);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->showExternalOfferDialog(Lcom/bee7/gamewall/interfaces/Bee7ExternalOffer;)Landroid/view/View;");
        return viewSafedk_GameWallView_showExternalOfferDialog_0cf4f5a554ad3f455602a989a925cb00;
    }

    public void showNextButton(AppOffer appOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->showNextButton(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->showNextButton(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
            safedk_GameWallView_showNextButton_641d09136d1680c21a859ee13efa7d01(appOffer);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->showNextButton(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        }
    }

    public void updateGameWallUnit(AppOffer appOffer) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->updateGameWallUnit(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->updateGameWallUnit(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
            safedk_GameWallView_updateGameWallUnit_3c5814d4e23354c6231364ecdaec0b9c(appOffer);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->updateGameWallUnit(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        }
    }

    public void updateGameWallUnits() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->updateGameWallUnits()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->updateGameWallUnits()V");
            safedk_GameWallView_updateGameWallUnits_c85c24ee415a99f8d3c8234b9a66824e();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->updateGameWallUnits()V");
        }
    }

    public void updateGameWallView(List<AppOffer> list, List<AppOffer> list2, List<AppOffer> list3, Map<GameWallConfiguration.LayoutType, List<GameWallConfiguration.UnitType>> map, AppOffer firstInnerApp) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->updateGameWallView(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->updateGameWallView(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
            safedk_GameWallView_updateGameWallView_82f35296129d02511075490744f1a8a5(list, list2, list3, map, firstInnerApp);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->updateGameWallView(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        }
    }

    public void updateGameWallView(List<AppOffer> list, List<AppOffer> list2, Map<GameWallConfiguration.LayoutType, List<GameWallConfiguration.UnitType>> map, AppOffer firstInnerApp) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->updateGameWallView(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->updateGameWallView(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
            safedk_GameWallView_updateGameWallView_7132fab7565bf07441625299bd71bf1c(list, list2, map, firstInnerApp);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->updateGameWallView(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
        }
    }

    public void updateInnerApps(List<AppOffer> list) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->updateInnerApps(Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->updateInnerApps(Ljava/util/List;)V");
            safedk_GameWallView_updateInnerApps_af8d756c08e56c683c6c86175f632a7a(list);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->updateInnerApps(Ljava/util/List;)V");
        }
    }

    public void updatePrimaryOffer(List<AppOffer> list) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->updatePrimaryOffer(Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->updatePrimaryOffer(Ljava/util/List;)V");
            safedk_GameWallView_updatePrimaryOffer_df1910fa393189c92c3584b073088b27(list);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->updatePrimaryOffer(Ljava/util/List;)V");
        }
    }

    public void viewShown() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;->viewShown()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView;->viewShown()V");
            safedk_GameWallView_viewShown_8d066b5ffefaeeb857f52b55a2b15322();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView;->viewShown()V");
        }
    }

    static int safedk_GameWallView_access$1508_fc0faa342b8c39d51b1c48b093fb5244(GameWallView p0) {
        int i = p0.appsCount;
        p0.appsCount = i + 1;
        return i;
    }

    static void safedk_GameWallView_clinit_c04734ec52d1ea365171a751c63577c0() {
        lastClickSync = new Object();
        lastClickTimestamp = 0L;
        TAG = GameWallView.class.getName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.column1 = 1;
        this.disableClickEvents = false;
        this.immersiveMode = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.column1 = 1;
        this.disableClickEvents = false;
        this.immersiveMode = false;
    }

    void safedk_GameWallView_setManager_6ef5665012e4a1f0e2ece5c8590ed423(Bee7GameWallManager p0) {
        this.manager = p0;
    }

    public void safedk_GameWallView_init_3ce3281d999acdd775eee621b4706992(Publisher p0, OnVideoRewardGeneratedListener p1, boolean p2, BannerNotificationGameWallInterface p3, Bee7GameWallManager p4, DialogDebug.DialogDebugInterface p5) {
        this.publisher = p0;
        this.gameWallConfiguration = p0.getAppOffersModel().getGameWallConfiguration();
        this.onVideoRewardGeneratedListener = p1;
        this.bannerNotificationInterface = p3;
        this.immersiveMode = p2;
        this.dialogDebugInterface = p5;
        this.manager = p4;
        this.impressionOffersAlreadySent = new ArrayList();
        this.worker = new GameWallTaskWorker();
    }

    protected void safedk_GameWallView_onFinishInflate_c0785583edb22001f5329e2a777ef5a4() {
        super.onFinishInflate();
        this.handler = new Handler();
        this.gamesScrollView = (ScrollView) findViewById(R.id.gamewallScrollView);
        this.gamesColumn1 = (LinearLayout) findViewById(R.id.gamewallLinearLayout);
        this.debugButton = (Button) findViewById(R.id.debugButton);
        this.gameWallHeaderFrameLayout = (Bee7FrameLayout) findViewById(R.id.gamewall_header_holder);
        this.gameWallHeaderFrameLayout.setOnLayout(new OnLayout() { // from class: com.bee7.gamewall.GameWallView.1
            @Override // com.bee7.gamewall.interfaces.OnLayout
            public void onHeight(int height) {
                com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "GameWallHeaderFrameLayout onHeight {0}", Integer.valueOf(height));
                GameWallView.this.onHeaderHeightChanged(height);
            }

            @Override // com.bee7.gamewall.interfaces.OnLayout
            public void onWidth(int width) {
                com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "GameWallHeaderFrameLayout onWidth {0}", Integer.valueOf(width));
            }
        });
        this.gamesScrollView.post(new Runnable() { // from class: com.bee7.gamewall.GameWallView.2
            @Override // java.lang.Runnable
            public void run() {
                ViewGroup.LayoutParams params = GameWallView.access$100(GameWallView.this).getLayoutParams();
                params.height = (int) ((GameWallView.access$100(GameWallView.this).getMeasuredHeight() / 100.0f) * GameWallView.this.getResources().getInteger(R.integer.bee7_gamewall_bottom_offset_percent));
                GameWallView.access$100(GameWallView.this).setLayoutParams(params);
                if (GameWallView.access$200(GameWallView.this).isShowHeaderVC()) {
                    GameWallView.this.findViewById(R.id.gamewall_header).setVisibility(0);
                } else {
                    GameWallView.this.findViewById(R.id.gamewall_header).setVisibility(8);
                }
                if (GameWallView.access$200(GameWallView.this).isShowFooter() && !GameWallView.access$300(GameWallView.this)) {
                    View footer = GameWallView.this.findViewById(R.id.gamewall_footer);
                    footer.setVisibility(0);
                    ImageView logo = (ImageView) footer.findViewById(R.id.bee7_gamewall_footer_logo_icon);
                    logo.setColorFilter(GameWallView.this.getResources().getColor(R.color.bee7_footer_text_color), PorterDuff.Mode.SRC_ATOP);
                } else {
                    GameWallView.this.findViewById(R.id.gamewall_footer).setVisibility(8);
                }
                if (GameWallView.access$400(GameWallView.this).isEnabled() && GameWallView.access$200(GameWallView.this).isTutorialEnabled() && !GameWallView.access$200(GameWallView.this).isVideoUnitMode()) {
                    GameWallView.access$502(GameWallView.this, new DialogTutorial(GameWallView.this.getContext(), GameWallView.access$600(GameWallView.this)));
                    GameWallView.access$500(GameWallView.this).setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bee7.gamewall.GameWallView.2.1
                        @Override // android.content.DialogInterface.OnShowListener
                        public void onShow(DialogInterface dialog) {
                            if (GameWallView.access$700(GameWallView.this) != null) {
                                GameWallView.access$700(GameWallView.this).toggleNotificationShowingOnGameWall(false);
                            }
                            GameWallView.this.disableClickEvents = true;
                        }
                    });
                    GameWallView.access$500(GameWallView.this).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bee7.gamewall.GameWallView.2.2
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface dialog) {
                            if (GameWallView.access$700(GameWallView.this) != null) {
                                GameWallView.access$700(GameWallView.this).toggleNotificationShowingOnGameWall(true);
                            }
                            GameWallView.this.disableClickEvents = false;
                        }
                    });
                    if (GameWallView.access$500(GameWallView.this).isDialogAllowedToShow()) {
                        GameWallView.access$500(GameWallView.this).show();
                        GameWallView.this.disableClickEvents = true;
                        return;
                    } else {
                        GameWallView.this.disableClickEvents = false;
                        return;
                    }
                }
                GameWallView.this.disableClickEvents = false;
            }
        });
        this.scrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bee7.gamewall.GameWallView.3
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                GameWallView.access$800(GameWallView.this);
            }
        };
        this.gamesScrollView.getViewTreeObserver().addOnScrollChangedListener(this.scrollChangedListener);
        if (com.bee7.sdk.common.util.Utils.isDevBackendEnabled(getContext())) {
            this.debugButton.setVisibility(0);
            this.debugButton.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.GameWallView.4
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    new DialogDebug(GameWallView.this.getContext(), GameWallView.access$400(GameWallView.this), GameWallView.access$900(GameWallView.this), GameWallView.access$1000(GameWallView.this), GameWallView.access$1100(GameWallView.this)).show();
                }
            });
        } else {
            this.debugButton.setVisibility(8);
        }
        this.videoUnitHolder = (ViewGroup) findViewById(R.id.gamewall_top_unit_holder);
    }

    public void safedk_GameWallView_cleanup_62ac4d7a7269d55136aa597874ec5354() {
        if (this.videoUnitHolder != null) {
            this.videoUnitHolder.removeAllViews();
            ((ViewGroup) this.videoUnitHolder.getParent()).removeView(this.videoUnitHolder);
            this.videoUnitHolder = null;
        }
        if (this.videoUnit != null) {
            this.videoUnit.cleanup();
        }
        if (this.gamesColumn1 != null) {
            for (int i = 0; i < this.gamesColumn1.getChildCount(); i++) {
                View view = this.gamesColumn1.getChildAt(i);
                if (view instanceof GameWallUnitOffer) {
                    ((GameWallUnitOffer) view).cleanup();
                } else if (view instanceof GameWallUnitOfferList) {
                    ((GameWallUnitOfferList) view).cleanup();
                }
            }
        }
    }

    private boolean safedk_GameWallView_shouldHideFooter_9902af6ea41fb4a3aaa8c13b005adf92() {
        return com.bee7.sdk.common.util.Utils.isZhCn();
    }

    public void safedk_GameWallView_updateGameWallView_7132fab7565bf07441625299bd71bf1c(List<AppOffer> appsNotInstalled, List<AppOffer> appsInstalled, Map<GameWallConfiguration.LayoutType, List<GameWallConfiguration.UnitType>> layoutTypeListMap, AppOffer p3) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Updating Game Wall view: appsNotInstalled: " + Utils.convertToSimpleNamesListAppOffer(appsNotInstalled) + ", appsInstalled: " + Utils.convertToSimpleNamesListAppOffer(appsInstalled), new Object[0]);
        this.worker.removeAllCallbacks();
        if (this.gamesColumn1 != null) {
            removeOfferViews();
        }
        int numberOfItemsInGwUnitListHolder = Utils.getNumberOfItemsInGwUnitListHolder(getContext());
        com.bee7.sdk.common.util.Logger.debug(TAG, "Number of items in gw unit list holder: " + numberOfItemsInGwUnitListHolder, new Object[0]);
        this.firstOfferListInColumn1Group = true;
        this.offersPosition = 0;
        this.connectedPosition = 0;
        this.tempUnitViewsCount1 = 0;
        this.appsCount = 0;
        this.firstInnerApp = p3;
        this.firstInnerAppAdded = false;
        if (Utils.isPortrate(getContext()) && layoutTypeListMap != null) {
            List<GameWallConfiguration.UnitType> unitTypes = layoutTypeListMap.get(GameWallConfiguration.LayoutType.PORTRAIT);
            com.bee7.sdk.common.util.Logger.debug(TAG, "Loop trough all unitTypes: " + Utils.convertToSimpleNamesListUnitType(unitTypes), new Object[0]);
            if (unitTypes != null) {
                for (GameWallConfiguration.UnitType offerType : unitTypes) {
                    insertGameWallUnit(offerType, appsNotInstalled, appsInstalled, this.column1, GameWallConfiguration.LayoutType.PORTRAIT, numberOfItemsInGwUnitListHolder, null);
                }
            }
        } else if (!Utils.isPortrate(getContext()) && layoutTypeListMap != null && layoutTypeListMap.containsKey(GameWallConfiguration.LayoutType.LANDSCAPE_LEFT)) {
            List<GameWallConfiguration.UnitType> unitTypesLeft = layoutTypeListMap.get(GameWallConfiguration.LayoutType.LANDSCAPE_LEFT);
            int unitListMaxLength = unitTypesLeft.size();
            for (int f = 0; f < unitListMaxLength; f++) {
                if (f < unitTypesLeft.size()) {
                    insertGameWallUnit(unitTypesLeft.get(f), appsNotInstalled, appsInstalled, this.column1, GameWallConfiguration.LayoutType.LANDSCAPE_LEFT, numberOfItemsInGwUnitListHolder, null);
                }
            }
        }
        addRemaningConnectedOffers(appsInstalled, appsNotInstalled, numberOfItemsInGwUnitListHolder);
    }

    private void safedk_GameWallView_insertGameWallUnit_5219756916d88933d40e584cdc593406(GameWallConfiguration.UnitType p0, List<AppOffer> appsNotInstalled, List<AppOffer> appsInstalled, int p3, GameWallConfiguration.LayoutType p4, int p5, List<AppOffer> primaryOffers) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Inserting game wall unit: offerType " + p0 + ", column " + p3 + ", layoutType " + p4, new Object[0]);
        if (p0 == GameWallConfiguration.UnitType.OFFER_VIDEO && com.bee7.sdk.common.util.Utils.isOnline(getContext())) {
            if (primaryOffers != null && !primaryOffers.isEmpty()) {
                if (p3 == this.column1) {
                    boolean created = false;
                    for (int i = 0; i < primaryOffers.size(); i++) {
                        AppOffer offer = primaryOffers.get(i);
                        if (offer instanceof Bee7ExternalOffer) {
                            if (!(this.manager instanceof Bee7GameWallManagerV3) || ((Bee7GameWallManagerV3) this.manager).isNativeAdValid()) {
                                createOfferExternal(offer, p0, this.tempUnitViewsCount1, this.column1, p4);
                                created = true;
                            }
                        } else {
                            createOfferVideo(offer, p0, this.tempUnitViewsCount1, this.column1, p4);
                            created = true;
                        }
                        if (created) {
                            this.firstOfferListInColumn1Group = true;
                            this.tempUnitViewsCount1++;
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            com.bee7.sdk.common.util.Logger.debug(TAG, "We ran out of offers for video.", new Object[0]);
            return;
        }
        if (p0 == GameWallConfiguration.UnitType.OFFER_BANNER) {
            if (this.offersPosition < appsNotInstalled.size()) {
                if (p3 == this.column1) {
                    createOfferBanner(appsNotInstalled.get(this.offersPosition), p0, this.tempUnitViewsCount1, this.column1, p4);
                    this.firstOfferListInColumn1Group = true;
                    this.tempUnitViewsCount1++;
                    this.offersPosition++;
                    return;
                }
                return;
            }
            com.bee7.sdk.common.util.Logger.debug(TAG, "We ran out of offers for banner.", new Object[0]);
            return;
        }
        if (p0 == GameWallConfiguration.UnitType.CONNECTED_BANNER) {
            if (this.connectedPosition < appsInstalled.size()) {
                if (p3 == this.column1) {
                    createOfferBanner(appsInstalled.get(this.connectedPosition), p0, -1, this.column1, p4);
                    this.firstOfferListInColumn1Group = true;
                    this.tempUnitViewsCount1++;
                    this.connectedPosition++;
                    return;
                }
                return;
            }
            com.bee7.sdk.common.util.Logger.debug(TAG, "We ran out of connected offers for banner.", new Object[0]);
            return;
        }
        if (p0 == GameWallConfiguration.UnitType.OFFER_LIST) {
            int numItemsToAdd = p5;
            List<GameWallUnitOfferList.OfferTypePair> appOffers = new ArrayList<>();
            if (this.offersPosition < appsNotInstalled.size()) {
                if (this.firstInnerApp != null && !this.firstInnerAppAdded) {
                    appOffers.add(new GameWallUnitOfferList.OfferTypePair(this.firstInnerApp, GameWallConfiguration.UnitType.CONNECTED_LIST));
                    this.firstInnerAppAdded = true;
                    numItemsToAdd--;
                }
                int k = this.offersPosition + numItemsToAdd;
                while (this.offersPosition < k && this.offersPosition < appsNotInstalled.size()) {
                    appOffers.add(new GameWallUnitOfferList.OfferTypePair(appsNotInstalled.get(this.offersPosition), GameWallConfiguration.UnitType.OFFER_LIST));
                    this.offersPosition++;
                }
                if (appOffers.size() < p5) {
                    int emptySlots = p5 - appOffers.size();
                    int maxConnectedPosition = this.connectedPosition + emptySlots;
                    for (int k2 = this.connectedPosition; k2 < maxConnectedPosition && appsInstalled.size() > this.connectedPosition; k2++) {
                        appOffers.add(new GameWallUnitOfferList.OfferTypePair(appsInstalled.get(this.connectedPosition), GameWallConfiguration.UnitType.CONNECTED_LIST));
                        this.connectedPosition++;
                    }
                }
                if (p3 == this.column1) {
                    createOfferList(appOffers, p0, this.tempUnitViewsCount1, this.column1, this.firstOfferListInColumn1Group, p4);
                    this.firstOfferListInColumn1Group = false;
                    this.tempUnitViewsCount1++;
                    return;
                }
                return;
            }
            com.bee7.sdk.common.util.Logger.debug(TAG, "We ran out of offers for list.", new Object[0]);
            return;
        }
        if (p0 == GameWallConfiguration.UnitType.CONNECTED_LIST) {
            int numItemsToAdd2 = p5;
            List<GameWallUnitOfferList.OfferTypePair> appOffers2 = new ArrayList<>();
            if (this.connectedPosition < appsInstalled.size()) {
                if (this.firstInnerApp != null && !this.firstInnerAppAdded) {
                    appOffers2.add(new GameWallUnitOfferList.OfferTypePair(this.firstInnerApp, GameWallConfiguration.UnitType.CONNECTED_LIST));
                    this.firstInnerAppAdded = true;
                    numItemsToAdd2--;
                }
                int k3 = this.connectedPosition + numItemsToAdd2;
                while (this.connectedPosition < k3 && this.connectedPosition < appsInstalled.size()) {
                    appOffers2.add(new GameWallUnitOfferList.OfferTypePair(appsInstalled.get(this.connectedPosition), GameWallConfiguration.UnitType.CONNECTED_LIST));
                    this.connectedPosition++;
                }
                if (appOffers2.size() < p5) {
                    int emptySlots2 = p5 - appOffers2.size();
                    int maxOffersPosition = this.offersPosition + emptySlots2;
                    for (int k4 = this.offersPosition; k4 < maxOffersPosition && appsNotInstalled.size() > this.offersPosition; k4++) {
                        appOffers2.add(new GameWallUnitOfferList.OfferTypePair(appsNotInstalled.get(this.offersPosition), GameWallConfiguration.UnitType.OFFER_LIST));
                        this.offersPosition++;
                    }
                }
                if (p3 == this.column1) {
                    createOfferList(appOffers2, p0, this.tempUnitViewsCount1, this.column1, this.firstOfferListInColumn1Group, p4);
                    this.firstOfferListInColumn1Group = false;
                    this.tempUnitViewsCount1++;
                    return;
                }
                return;
            }
            com.bee7.sdk.common.util.Logger.debug(TAG, "We ran out of connected offers for list.", new Object[0]);
        }
    }

    private void safedk_GameWallView_addRemaningConnectedOffers_cc13d5f1a931ff232c035ba197468c40(List<AppOffer> appsInstalled, List<AppOffer> appsNotInstalled, int p2) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Add Remaining Connected Offers", new Object[0]);
        if (Utils.isPortrate(getContext())) {
            int i = this.connectedPosition;
            while (i < appsInstalled.size()) {
                List<GameWallUnitOfferList.OfferTypePair> appOffers = new ArrayList<>();
                int temp = i + p2;
                for (int k = i; k < temp; k++) {
                    if (k < appsInstalled.size()) {
                        appOffers.add(new GameWallUnitOfferList.OfferTypePair(appsInstalled.get(k), GameWallConfiguration.UnitType.CONNECTED_LIST));
                    }
                }
                int i2 = i + (p2 - 1);
                if (appOffers.size() < p2) {
                    int emptySlots = p2 - appOffers.size();
                    int maxOffersPosition = this.offersPosition + emptySlots;
                    for (int k2 = this.offersPosition; k2 < maxOffersPosition && appsNotInstalled.size() > this.offersPosition; k2++) {
                        appOffers.add(new GameWallUnitOfferList.OfferTypePair(appsNotInstalled.get(this.offersPosition), GameWallConfiguration.UnitType.OFFER_LIST));
                        this.offersPosition++;
                    }
                }
                createOfferList(appOffers, GameWallConfiguration.UnitType.CONNECTED_LIST, this.tempUnitViewsCount1, this.column1, this.firstOfferListInColumn1Group, GameWallConfiguration.LayoutType.PORTRAIT);
                this.firstOfferListInColumn1Group = false;
                this.tempUnitViewsCount1++;
                i = i2 + 1;
            }
            return;
        }
        int i3 = this.connectedPosition;
        while (i3 < appsInstalled.size()) {
            List<GameWallUnitOfferList.OfferTypePair> appOffers2 = new ArrayList<>();
            int temp2 = i3 + p2;
            for (int k3 = i3; k3 < temp2; k3++) {
                if (k3 < appsInstalled.size()) {
                    appOffers2.add(new GameWallUnitOfferList.OfferTypePair(appsInstalled.get(k3), GameWallConfiguration.UnitType.CONNECTED_LIST));
                }
            }
            int i4 = i3 + (p2 - 1);
            if (appOffers2.size() < p2) {
                int emptySlots2 = p2 - appOffers2.size();
                int maxOffersPosition2 = this.offersPosition + emptySlots2;
                for (int k4 = this.offersPosition; k4 < maxOffersPosition2 && appsNotInstalled.size() > this.offersPosition; k4++) {
                    appOffers2.add(new GameWallUnitOfferList.OfferTypePair(appsNotInstalled.get(this.offersPosition), GameWallConfiguration.UnitType.OFFER_LIST));
                    this.offersPosition++;
                }
            }
            createOfferList(appOffers2, GameWallConfiguration.UnitType.CONNECTED_LIST, this.tempUnitViewsCount1, this.column1, this.firstOfferListInColumn1Group, GameWallConfiguration.LayoutType.LANDSCAPE_RIGHT);
            this.firstOfferListInColumn1Group = false;
            this.connectedPosition += p2;
            this.tempUnitViewsCount1++;
            i3 = i4 + 1;
        }
        int i5 = this.connectedPosition;
        while (i5 < appsInstalled.size()) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "Finish with adding Remaining Installed Offers", new Object[0]);
            List<GameWallUnitOfferList.OfferTypePair> appOffers3 = new ArrayList<>();
            int temp3 = i5 + p2;
            for (int k5 = i5; k5 < temp3; k5++) {
                if (k5 < appsInstalled.size()) {
                    appOffers3.add(new GameWallUnitOfferList.OfferTypePair(appsInstalled.get(k5), GameWallConfiguration.UnitType.CONNECTED_LIST));
                }
            }
            createOfferList(appOffers3, GameWallConfiguration.UnitType.CONNECTED_LIST, this.tempUnitViewsCount1, this.column1, this.firstOfferListInColumn1Group, GameWallConfiguration.LayoutType.LANDSCAPE_LEFT);
            this.firstOfferListInColumn1Group = false;
            this.tempUnitViewsCount1++;
            i5 = i5 + p2 + 2 + 1;
        }
    }

    private void safedk_GameWallView_createOfferList_5e7191a162cde9c741b4ab4a488830ae(final List<GameWallUnitOfferList.OfferTypePair> appOffers, GameWallConfiguration.UnitType p1, int p2, int p3, boolean p4, GameWallConfiguration.LayoutType p5) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Creating Offer List offerType: " + p1 + ", row: " + p2 + ", column " + p3 + ", layoutType: " + p5 + ", " + Utils.convertToSimpleNames(appOffers), new Object[0]);
        final int offersCnt = appOffers.size();
        GenerateGameWallUnitListHolderAsyncTask generateGameWallUnitListHolderAsyncTask = new GenerateGameWallUnitListHolderAsyncTask(getContext(), appOffers, new OnOfferClickListener() { // from class: com.bee7.gamewall.GameWallView.5
            @Override // com.bee7.gamewall.interfaces.OnOfferClickListener
            public void onOfferClick(AppOffer appOffer, AppOfferWithResult appOfferWithResult, boolean afterVideo, Publisher.AppOfferStartOrigin origin) {
                if (GameWallView.this.isShown() && !GameWallView.this.disableClickEvents) {
                    if (appOffer.isInnerApp()) {
                        GameWallView.this.disableClickEvents = true;
                    }
                    GameWallView.this.onPause();
                    GameWallImpl.startAppOffer(appOffer, appOfferWithResult, GameWallView.this.getContext(), GameWallView.access$400(GameWallView.this), origin, new MinigameStartedListener() { // from class: com.bee7.gamewall.GameWallView.5.1
                        @Override // com.bee7.gamewall.GameWallView.MinigameStartedListener
                        public void onMinigameStarted() {
                            GameWallView.access$1202(GameWallView.this, new DialogRedirecting(GameWallView.this.getContext(), null, false, 0, GameWallView.access$600(GameWallView.this)));
                            GameWallView.access$1200(GameWallView.this).show();
                        }

                        @Override // com.bee7.gamewall.GameWallView.MinigameStartedListener
                        public void onMinigameEnded() {
                            if (GameWallView.access$1200(GameWallView.this) != null && GameWallView.access$1200(GameWallView.this).isShowing()) {
                                GameWallView.access$1200(GameWallView.this).dismiss();
                            }
                        }
                    });
                }
            }
        }, new OnVideoClickListener() { // from class: com.bee7.gamewall.GameWallView.6
            @Override // com.bee7.gamewall.interfaces.OnVideoClickListener
            public void onVideoClick(AppOffer appOffer, AppOfferWithResult appOfferWithResult) {
                if (GameWallView.this.isShown() && !GameWallView.this.disableClickEvents) {
                    if (!com.bee7.sdk.common.util.Utils.isOnline(GameWallView.this.getContext())) {
                        new DialogNoInternet(GameWallView.this.getContext(), GameWallView.access$600(GameWallView.this)).show();
                        return;
                    }
                    GameWallUnitOffer gwUnitOfferBanner = GameWallView.this.findViewWithVideoView();
                    if (gwUnitOfferBanner != null && (gwUnitOfferBanner instanceof GameWallUnitOfferBanner)) {
                        ((GameWallUnitOfferBanner) gwUnitOfferBanner).removeVideoView(null, false, null, false);
                    }
                    AppOffersModel.VideoPrequalType videoType = GameWallView.access$400(GameWallView.this).getAppOffersModel().getVideoPrequaificationlType();
                    GameWallView.access$1300(GameWallView.this, appOffer, appOfferWithResult, 0L, false, videoType);
                }
            }
        }, this.publisher.getAppOffersModel().getVideoButtonPosition(), this.publisher.getAppOffersModel().getVideoPrequaificationlType(), this.publisher.getAppOffersModel().getVideoPrequalGlobalConfig().getMaxDailyRewardFreq(), p1, p2, p3, p4, this.publisher.getExchangeRate(), p5, this.immersiveMode);
        generateGameWallUnitListHolderAsyncTask.setTaskListener(new GameWallTaskWorkerTaskListener() { // from class: com.bee7.gamewall.GameWallView.7
            @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTaskListener
            public void OnUnitGenerated(Object taskResult, LinearLayout.LayoutParams layoutParams, int layoutIndex, int column) {
                com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "Adding View To Column: layoutParams: " + layoutParams.width + "," + layoutParams.height + ", layoutIndex " + layoutIndex + ", column: " + column + Utils.convertToSimpleNames(appOffers), new Object[0]);
                GameWallView.access$1400(GameWallView.this, (View) taskResult, layoutParams, layoutIndex, column);
                GameWallView.access$1502(GameWallView.this, GameWallView.access$1500(GameWallView.this) + offersCnt);
                if (GameWallView.access$1500(GameWallView.this) >= (GameWallView.access$1600(GameWallView.this) + GameWallView.access$1700(GameWallView.this)) - 1) {
                    GameWallView.access$800(GameWallView.this);
                }
            }
        });
        generateGameWallUnitListHolderAsyncTask.setRewardListener(this.rewardListener);
        if (this.worker != null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "this.worker.postGenerateUnitList(generateGameWallUnitListHolderAsyncTask)", new Object[0]);
            this.worker.postGenerateTask(generateGameWallUnitListHolderAsyncTask);
        }
    }

    private void safedk_GameWallView_createOfferBanner_72344d49be61ebc2c51169f477fb37a4(final AppOffer p0, GameWallConfiguration.UnitType p1, int p2, int p3, final GameWallConfiguration.LayoutType p4) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Creating Offer List offerType: " + p1 + ", row: " + p2 + ", column " + p3 + ", layoutType: " + p4 + ", " + p0.getLocalizedName(), new Object[0]);
        GenerateGameWallUnitAsyncTask generateGameWallUnitAsyncTask = new GenerateGameWallUnitAsyncTask(getContext(), p0, new OnOfferClickListener() { // from class: com.bee7.gamewall.GameWallView.8
            @Override // com.bee7.gamewall.interfaces.OnOfferClickListener
            public void onOfferClick(AppOffer appOffer, AppOfferWithResult appOfferWithResult, boolean afterVideo, Publisher.AppOfferStartOrigin origin) {
                if (GameWallView.this.isShown() && !GameWallView.this.disableClickEvents) {
                    if (appOffer.isInnerApp()) {
                        GameWallView.this.disableClickEvents = true;
                    }
                    GameWallView.this.onPause();
                    GameWallImpl.startAppOffer(appOffer, appOfferWithResult, GameWallView.this.getContext(), GameWallView.access$400(GameWallView.this), origin, new MinigameStartedListener() { // from class: com.bee7.gamewall.GameWallView.8.1
                        @Override // com.bee7.gamewall.GameWallView.MinigameStartedListener
                        public void onMinigameStarted() {
                            GameWallView.access$1202(GameWallView.this, new DialogRedirecting(GameWallView.this.getContext(), null, false, 0, GameWallView.access$600(GameWallView.this)));
                            GameWallView.access$1200(GameWallView.this).show();
                        }

                        @Override // com.bee7.gamewall.GameWallView.MinigameStartedListener
                        public void onMinigameEnded() {
                            if (GameWallView.access$1200(GameWallView.this) != null && GameWallView.access$1200(GameWallView.this).isShowing()) {
                                GameWallView.access$1200(GameWallView.this).dismiss();
                            }
                        }
                    });
                }
            }
        }, new OnVideoClickListener() { // from class: com.bee7.gamewall.GameWallView.9
            @Override // com.bee7.gamewall.interfaces.OnVideoClickListener
            public void onVideoClick(AppOffer appOffer, AppOfferWithResult appOfferWithResult) {
                if (GameWallView.this.isShown() && !GameWallView.this.disableClickEvents) {
                    GameWallUnitOffer gwUnitOffer = GameWallView.this.findViewWithVideoView();
                    if (gwUnitOffer != null && (gwUnitOffer instanceof GameWallUnitOfferBanner)) {
                        GameWallUnitOfferBanner gwUnitOfferBannerWithVideo = (GameWallUnitOfferBanner) gwUnitOffer;
                        if (gwUnitOfferBannerWithVideo.getAppOffer(null).getId().equalsIgnoreCase(appOffer.getId())) {
                            if (gwUnitOfferBannerWithVideo.icCtaShowing() && !gwUnitOfferBannerWithVideo.isCloseNoticeShowing()) {
                                gwUnitOfferBannerWithVideo.replayVideo();
                                return;
                            }
                            return;
                        }
                        GameWallUnitOfferBanner gwUnitOfferBanner = GameWallView.this.findGwUnitOfferBanner(appOffer.getId());
                        if (gwUnitOfferBanner != null && gwUnitOfferBannerWithVideo.removeVideoView(null, true, null, false)) {
                            GameWallView.access$1800(GameWallView.this, appOffer, appOfferWithResult);
                            return;
                        }
                        return;
                    }
                    GameWallView.access$1800(GameWallView.this, appOffer, appOfferWithResult);
                }
            }
        }, this.publisher.getAppOffersModel().getVideoButtonPosition(), this.publisher.getAppOffersModel().getVideoPrequaificationlType(), this.publisher.getAppOffersModel().getVideoPrequalGlobalConfig().getMaxDailyRewardFreq(), p1, p2, p3, this.publisher.getExchangeRate());
        generateGameWallUnitAsyncTask.setTaskListener(new GameWallTaskWorkerTaskListener() { // from class: com.bee7.gamewall.GameWallView.10
            @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTaskListener
            public void OnUnitGenerated(Object taskResult, LinearLayout.LayoutParams layoutParams, int layoutIndex, int column) {
                GameWallUnitOffer gameWallUnitOffer = (GameWallUnitOffer) taskResult;
                if (gameWallUnitOffer.getAppOfferWithResult(null) != null) {
                    gameWallUnitOffer.getAppOfferWithResult(null).setLayoutType(p4);
                }
                com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "Adding View To Column: layoutParams: " + layoutParams.width + "," + layoutParams.height + ", layoutIndex " + layoutIndex + ", column: " + column + ", " + p0.getLocalizedName(), new Object[0]);
                GameWallView.access$1400(GameWallView.this, gameWallUnitOffer, layoutParams, layoutIndex, column);
                GameWallView.access$1508(GameWallView.this);
                if (GameWallView.access$1500(GameWallView.this) >= (GameWallView.access$1600(GameWallView.this) + GameWallView.access$1700(GameWallView.this)) - 1) {
                    GameWallView.access$800(GameWallView.this);
                }
            }
        });
        if (this.worker != null) {
            this.worker.postGenerateTask(generateGameWallUnitAsyncTask);
        }
    }

    private void safedk_GameWallView_createOfferVideo_7b2955d3b90679e6f85cdb59567b2dfc(AppOffer p0, GameWallUnitOffer p1) {
        p1.removeAllViews();
        ((ViewGroup) p1.getParent()).removeView(p1);
        GameWallConfiguration.LayoutType layoutType = GameWallConfiguration.LayoutType.PORTRAIT;
        if (p1.getAppOfferWithResult(null) != null) {
            layoutType = p1.getAppOfferWithResult(null).getLayoutType();
        }
        p1.cleanup();
        createOfferVideo(p0, p1.getUnitType(), p1.getIndex(), p1.getColumn(), layoutType, true);
    }

    private void safedk_GameWallView_createOfferVideo_870ea1a1ad357c22d918a8ad5a0f9cf2(AppOffer p0, GameWallConfiguration.UnitType p1, int p2, int p3, GameWallConfiguration.LayoutType p4) {
        createOfferVideo(p0, p1, p2, p3, p4, false);
    }

    private void safedk_GameWallView_createOfferVideo_ccc0bf33c7e2fef67bd88c3a9115a135(final AppOffer p0, GameWallConfiguration.UnitType p1, int p2, int p3, final GameWallConfiguration.LayoutType p4, final boolean p5) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Creating Offer Video offerType: " + p1 + ", row: " + p2 + ", column " + p3 + ", layoutType: " + p4 + ", " + p0.getLocalizedName(), new Object[0]);
        GenerateGameWallUnitVideoAsyncTask generateGameWallUnitVideoAsyncTask = new GenerateGameWallUnitVideoAsyncTask(getContext(), this.publisher, p0, new OnOfferClickListener() { // from class: com.bee7.gamewall.GameWallView.11
            @Override // com.bee7.gamewall.interfaces.OnOfferClickListener
            public void onOfferClick(AppOffer appOffer, AppOfferWithResult appOfferWithResult, boolean afterVideo, Publisher.AppOfferStartOrigin origin) {
                if (GameWallView.this.isShown() && !GameWallView.this.disableClickEvents) {
                    if (appOffer.isInnerApp()) {
                        GameWallView.this.disableClickEvents = true;
                    }
                    GameWallView.this.onPause();
                    GameWallImpl.startAppOffer(appOffer, appOfferWithResult, GameWallView.this.getContext(), GameWallView.access$400(GameWallView.this), origin, new MinigameStartedListener() { // from class: com.bee7.gamewall.GameWallView.11.1
                        @Override // com.bee7.gamewall.GameWallView.MinigameStartedListener
                        public void onMinigameStarted() {
                            GameWallView.access$1202(GameWallView.this, new DialogRedirecting(GameWallView.this.getContext(), null, false, 0, GameWallView.access$600(GameWallView.this)));
                            GameWallView.access$1200(GameWallView.this).show();
                        }

                        @Override // com.bee7.gamewall.GameWallView.MinigameStartedListener
                        public void onMinigameEnded() {
                            if (GameWallView.access$1200(GameWallView.this) != null && GameWallView.access$1200(GameWallView.this).isShowing()) {
                                GameWallView.access$1200(GameWallView.this).dismiss();
                            }
                        }
                    });
                }
            }
        }, new OnVideoClickListener() { // from class: com.bee7.gamewall.GameWallView.12
            @Override // com.bee7.gamewall.interfaces.OnVideoClickListener
            public void onVideoClick(AppOffer appOffer, AppOfferWithResult appOfferWithResult) {
                GameWallView.this.showNextButton(appOffer);
            }
        }, this.publisher.getAppOffersModel().getVideoPrequaificationlType(), p1, p2, p3);
        generateGameWallUnitVideoAsyncTask.setTaskListener(new GameWallTaskWorkerTaskListener() { // from class: com.bee7.gamewall.GameWallView.13
            @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTaskListener
            public void OnUnitGenerated(Object taskResult, LinearLayout.LayoutParams layoutParams, int layoutIndex, int column) {
                GameWallUnitOffer gameWallUnitOffer = (GameWallUnitOffer) taskResult;
                if (gameWallUnitOffer.getAppOfferWithResult(null) != null) {
                    gameWallUnitOffer.getAppOfferWithResult(null).setLayoutType(p4);
                }
                if (!p5) {
                    GameWallView.this.addTopOffset(layoutIndex);
                }
                ((GameWallUnitOfferVideo) gameWallUnitOffer).addVideoView(GameWallView.access$400(GameWallView.this), GameWallView.access$100(GameWallView.this).getMeasuredWidth(), GameWallView.access$100(GameWallView.this).getMeasuredHeight());
                com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "Adding View To Column: layoutParams: " + layoutParams.width + "," + layoutParams.height + ", layoutIndex " + layoutIndex + ", column: " + column + ", " + p0.getLocalizedName(), new Object[0]);
                if (GameWallView.access$200(GameWallView.this).isTopVideo()) {
                    GameWallView.access$1900(GameWallView.this, gameWallUnitOffer, layoutParams, layoutIndex, column, p5);
                } else {
                    GameWallView.access$1400(GameWallView.this, gameWallUnitOffer, layoutParams, layoutIndex, column);
                }
                GameWallView.access$2000(GameWallView.this, column, gameWallUnitOffer.getIndex());
                if (!p5) {
                    GameWallView.access$1508(GameWallView.this);
                    if (GameWallView.access$1500(GameWallView.this) >= (GameWallView.access$1600(GameWallView.this) + GameWallView.access$1700(GameWallView.this)) - 1) {
                        GameWallView.access$800(GameWallView.this);
                    }
                }
            }
        });
        if (this.worker != null) {
            this.worker.postGenerateTask(generateGameWallUnitVideoAsyncTask);
        }
    }

    private void safedk_GameWallView_createOfferExternal_87c3e9c589ddd606ff70159289962d8c(AppOffer p0, GameWallUnitOffer p1) {
        p1.removeAllViews();
        ((ViewGroup) p1.getParent()).removeView(p1);
        GameWallConfiguration.LayoutType layoutType = GameWallConfiguration.LayoutType.PORTRAIT;
        if (p1.getAppOfferWithResult(null) != null) {
            layoutType = p1.getAppOfferWithResult(null).getLayoutType();
        }
        p1.cleanup();
        createOfferExternal(p0, p1.getUnitType(), p1.getIndex(), p1.getColumn(), layoutType, true);
    }

    private void safedk_GameWallView_createOfferExternal_c2450f16ce8aacf1940ae48c608df35a(AppOffer p0, GameWallConfiguration.UnitType p1, int p2, int p3, GameWallConfiguration.LayoutType p4) {
        createOfferExternal(p0, p1, p2, p3, p4, false);
    }

    private void safedk_GameWallView_createOfferExternal_ff80884c0b685b585b94bb79adc143f1(final AppOffer p0, GameWallConfiguration.UnitType p1, int p2, int p3, final GameWallConfiguration.LayoutType p4, final boolean p5) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Creating External Offer offerType: " + p1 + ", row: " + p2 + ", column " + p3 + ", layoutType: " + p4 + ", " + p0.getLocalizedName(), new Object[0]);
        GenerateGameWallUnitExternalAsyncTask generateGameWallUnitExternalAsyncTask = new GenerateGameWallUnitExternalAsyncTask(getContext(), this.publisher, p0, p1, p2, p3);
        generateGameWallUnitExternalAsyncTask.setTaskListener(new GameWallTaskWorkerTaskListener() { // from class: com.bee7.gamewall.GameWallView.14
            @Override // com.bee7.gamewall.tasks.GameWallTaskWorkerTaskListener
            public void OnUnitGenerated(Object taskResult, LinearLayout.LayoutParams layoutParams, int layoutIndex, int column) {
                GameWallUnitOffer gameWallUnitOffer = (GameWallUnitOffer) taskResult;
                if (gameWallUnitOffer.getAppOfferWithResult(null) != null) {
                    gameWallUnitOffer.getAppOfferWithResult(null).setLayoutType(p4);
                }
                if (!p5) {
                    GameWallView.this.addTopOffset(layoutIndex);
                }
                if (gameWallUnitOffer.appOffer instanceof Bee7ExternalOffer) {
                    if (GameWallView.access$1000(GameWallView.this) instanceof Bee7GameWallManagerV3) {
                        ((GameWallUnitOfferExternal) gameWallUnitOffer).setMediaViewSize(GameWallView.access$100(GameWallView.this).getMeasuredWidth(), GameWallView.access$100(GameWallView.this).getMeasuredHeight());
                        Map<String, Object> params = ((GameWallUnitOfferExternal) gameWallUnitOffer).getParams();
                        params.put(GameWallUnitOfferExternal.NativeAdsIsPortrait, Boolean.valueOf(Utils.isPortrate(GameWallView.this.getContext())));
                        boolean res = ((Bee7GameWallManagerV3) GameWallView.access$1000(GameWallView.this)).showNativeAdInViews(((GameWallUnitOfferExternal) gameWallUnitOffer).getAdViews(), params);
                        if (!res) {
                            com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "failed to show external offer", new Object[0]);
                            return;
                        }
                    } else {
                        Bee7ExternalOffer offer = (Bee7ExternalOffer) gameWallUnitOffer.appOffer;
                        if (offer.getOfferCallback() != null) {
                            offer.getOfferCallback().onClick(offer);
                        }
                    }
                }
                com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "Adding View To Column: layoutParams: " + layoutParams.width + "," + layoutParams.height + ", layoutIndex " + layoutIndex + ", column: " + column + ", " + p0.getLocalizedName(), new Object[0]);
                if (GameWallView.access$200(GameWallView.this).isTopVideo()) {
                    GameWallView.access$1900(GameWallView.this, gameWallUnitOffer, layoutParams, layoutIndex, column, p5);
                } else {
                    GameWallView.access$1400(GameWallView.this, gameWallUnitOffer, layoutParams, layoutIndex, column);
                }
                if (!p5) {
                    GameWallView.access$1508(GameWallView.this);
                    if (GameWallView.access$1500(GameWallView.this) >= (GameWallView.access$1600(GameWallView.this) + GameWallView.access$1700(GameWallView.this)) - 1) {
                        GameWallView.access$800(GameWallView.this);
                    }
                }
            }
        });
        if (this.worker != null) {
            this.worker.postGenerateTask(generateGameWallUnitExternalAsyncTask);
        }
    }

    protected void safedk_GameWallView_addTopOffset_666c2f981688584d6c403c7224da2507(int p0) {
        addTopOffset(p0, this.gamesColumn1);
    }

    protected void safedk_GameWallView_addTopOffset_fd3d49c2a5e7aa1eb63bf737b67204f6(int p0, View p1) {
        int offset;
        if (p0 == 0 && (offset = getResources().getDimensionPixelSize(R.dimen.bee7_video_top_offset)) > 0) {
            p1.setPadding(p1.getPaddingLeft(), p1.getPaddingTop() - (offset * 2), p1.getPaddingRight(), p1.getPaddingBottom());
        }
    }

    private void safedk_GameWallView_addViewToColumn_8eef6d0f091309b750d03efa3e1bb287(View p0, LinearLayout.LayoutParams p1, int p2, int p3) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "addViewToColumn layoutIndex: " + p2 + ", column: " + p3, new Object[0]);
        if (p3 == 1 && this.gamesColumn1 != null) {
            if (this.gamesColumn1.getChildCount() < p2) {
                p2 = this.gamesColumn1.getChildCount();
                com.bee7.sdk.common.util.Logger.debug(TAG, "addViewToColumn layoutIndex is bigger than gamesColumn1 child count, new index " + p2, new Object[0]);
            }
            com.bee7.sdk.common.util.Logger.debug(TAG, "Adding view to gamesColumn1: layoutIndex " + p2 + ", layoutParams " + p1.width + "," + p1.height, new Object[0]);
            LinearLayout linearLayout = this.gamesColumn1;
            if (p0 != null) {
                linearLayout.addView(p0, p2, p1);
                return;
            }
            return;
        }
        com.bee7.sdk.common.util.Logger.debug(TAG, "column != 1 or gamesColumn1 == null, no view will be added", new Object[0]);
    }

    private void safedk_GameWallView_showVideoView_f4eb1eca39e0a6c905d3df27ba1bec44(AppOffer p0, AppOfferWithResult p1) {
        if (!com.bee7.sdk.common.util.Utils.isOnline(getContext())) {
            new DialogNoInternet(getContext(), this.immersiveMode).show();
            return;
        }
        GameWallUnitOfferBanner gwUnitOfferBanner = findGwUnitOfferBanner(p0.getId());
        if (gwUnitOfferBanner != null) {
            AppOffersModel.VideoPrequalType videoType = this.publisher.getAppOffersModel().getVideoPrequaificationlType();
            if (videoType == AppOffersModel.VideoPrequalType.INLINE_REWARD) {
                gwUnitOfferBanner.addVideoView(this.publisher, this.onVideoRewardGeneratedListener);
                smoothScrollToListItem(gwUnitOfferBanner.getColumn(), gwUnitOfferBanner.getIndex());
            } else if (videoType == AppOffersModel.VideoPrequalType.INLINE_NO_REWARD) {
                gwUnitOfferBanner.addVideoView(this.publisher, this.onVideoRewardGeneratedListener);
                smoothScrollToListItem(gwUnitOfferBanner.getColumn(), gwUnitOfferBanner.getIndex());
            } else if (videoType == AppOffersModel.VideoPrequalType.FULLSCREEN_REWARD || videoType == AppOffersModel.VideoPrequalType.FULLSCREEN_NO_REWARD) {
                showVideoDialog(p0, p1, 0L, false, videoType);
            }
        }
    }

    private void safedk_GameWallView_smoothScrollToListItem_05b710d6e87f4d52c51aeec70305aef1(int p0, int p1) {
        if (p0 >= 0 && p1 >= 0 && Utils.isPortrate(getContext())) {
            int videoViewHeight = AnimFactory.getVideoViewHeight(this.gamesColumn1, 0);
            int centerOffset = ((this.gamesScrollView.getMeasuredHeight() - getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_item_banner_height)) - videoViewHeight) / 2;
            if (Utils.isPortrate(getContext())) {
                centerOffset -= getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_item_banner_height);
            }
            int scrollPosition = 0;
            GameWallUnitOffer gwUnitOffer = findViewWithVideoView();
            if (p0 == this.column1) {
                scrollPosition = this.gamesColumn1.getChildAt(p1).getTop() - centerOffset;
                if (this.gameWallHeaderFrameLayout != null) {
                    scrollPosition -= this.gameWallHeaderFrameLayout.getHeight();
                }
                if (gwUnitOffer != null && gwUnitOffer.getColumn() == this.column1 && this.gamesColumn1.indexOfChild(gwUnitOffer) < p1) {
                    scrollPosition -= videoViewHeight;
                }
            }
            if (Build.VERSION.SDK_INT >= 11) {
                ObjectAnimator animator = ObjectAnimator.ofInt(this.gamesScrollView, "scrollY", scrollPosition);
                animator.setDuration(550L);
                animator.start();
                return;
            }
            this.gamesScrollView.smoothScrollTo(0, scrollPosition);
        }
    }

    private boolean safedk_GameWallView_isViewVisible_f96009f7ece2fe8082101f51ad821c32(View p0) {
        Rect scrollBounds = new Rect();
        this.gamesScrollView.getDrawingRect(scrollBounds);
        float top = p0.getTop();
        float bottom = top + p0.getHeight();
        float quarterViewHeight = (bottom - top) / 4.0f;
        return scrollBounds.bottom > 0 && ((float) scrollBounds.top) <= top + quarterViewHeight && ((float) scrollBounds.bottom) >= bottom - quarterViewHeight;
    }

    private boolean safedk_GameWallView_isVideoViewVisible_ee28c9d21101d7cf78c5a846cb4886b9(View p0, float p1, float p2) {
        Rect scrollBounds = new Rect();
        this.gamesScrollView.getDrawingRect(scrollBounds);
        float top = p0.getTop() + p1;
        float bottom = (p0.getHeight() + top) - p2;
        float quarterViewHeight = (bottom - top) / 4.0f;
        return scrollBounds.bottom > 0 && ((float) scrollBounds.top) <= top + quarterViewHeight && ((float) scrollBounds.bottom) >= bottom - quarterViewHeight;
    }

    private void safedk_GameWallView_calculateShownOffers_3401a0e07baa6fa9c4bf59ec1ac79567() {
        this.handler.removeCallbacksAndMessages(null);
        this.handler.postDelayed(new Runnable() { // from class: com.bee7.gamewall.GameWallView.15
            @Override // java.lang.Runnable
            public void run() {
                GameWallUnitOffer gwUnitOffer = GameWallView.this.findViewWithVideoView();
                if (gwUnitOffer != null) {
                    VideoComponent videoComponent = null;
                    if (gwUnitOffer instanceof GameWallUnitOfferBanner) {
                        if (((GameWallUnitOfferBanner) gwUnitOffer).getVideoComponent() != null) {
                            videoComponent = ((GameWallUnitOfferBanner) gwUnitOffer).getVideoComponent();
                        }
                    } else if ((gwUnitOffer instanceof GameWallUnitOfferVideo) && ((GameWallUnitOfferVideo) gwUnitOffer).getVideoComponent() != null) {
                        videoComponent = ((GameWallUnitOfferVideo) gwUnitOffer).getVideoComponent();
                    }
                    if (videoComponent != null) {
                        if (GameWallView.access$2100(GameWallView.this, gwUnitOffer, GameWallView.this.getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_item_banner_height), GameWallView.this.getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_item_banner_height))) {
                            if (com.bee7.sdk.common.util.Utils.isOnline(GameWallView.this.getContext()) && !videoComponent.isCloseNoticeShown() && !videoComponent.isCtaShowing()) {
                                videoComponent.onResume();
                            }
                        } else if (videoComponent.isVideoPlaying()) {
                            videoComponent.onPause();
                        }
                    }
                }
                List<AppOfferWithResult> eventOffers = new ArrayList<>();
                if (GameWallView.access$200(GameWallView.this).isTopVideo() && GameWallView.access$2200(GameWallView.this) != null && GameWallView.access$2300(GameWallView.this, GameWallView.access$2200(GameWallView.this))) {
                    if (GameWallView.access$2200(GameWallView.this) instanceof GameWallUnitOfferVideo) {
                        GameWallUnitOfferVideo gwUnitOfferVideo = (GameWallUnitOfferVideo) GameWallView.access$2200(GameWallView.this);
                        if (gwUnitOfferVideo.getUnitType() == GameWallConfiguration.UnitType.OFFER_VIDEO && !GameWallView.access$2400(GameWallView.this).contains(gwUnitOfferVideo.getAppOffer(null).getId())) {
                            eventOffers.add(gwUnitOfferVideo.getAppOfferWithResult(null));
                            GameWallView.access$2400(GameWallView.this).add(gwUnitOfferVideo.getAppOffer(null).getId());
                            com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "gamesColumn1 calculateShownOffers " + gwUnitOfferVideo.getAppOffer(null).getId(), new Object[0]);
                        }
                    } else if (GameWallView.access$2200(GameWallView.this) instanceof GameWallUnitOfferExternal) {
                        GameWallUnitOfferExternal gwUnitOfferExternal = (GameWallUnitOfferExternal) GameWallView.access$2200(GameWallView.this);
                        if (gwUnitOfferExternal.getUnitType() == GameWallConfiguration.UnitType.OFFER_VIDEO && !GameWallView.access$2400(GameWallView.this).contains(gwUnitOfferExternal.getAppOffer(null).getId())) {
                            GameWallView.access$400(GameWallView.this).onExternalOfferImpression(gwUnitOfferExternal.getAppOfferWithResult(null));
                            GameWallView.access$2400(GameWallView.this).add(gwUnitOfferExternal.getAppOffer(null).getId());
                            com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "gamesColumn1 calculateShownOffers " + gwUnitOfferExternal.getAppOffer(null).getId(), new Object[0]);
                        }
                    }
                }
                for (int i = 0; i < GameWallView.access$2500(GameWallView.this).getChildCount(); i++) {
                    if (GameWallView.access$2300(GameWallView.this, GameWallView.access$2500(GameWallView.this).getChildAt(i))) {
                        View view = GameWallView.access$2500(GameWallView.this).getChildAt(i);
                        if (view instanceof GameWallUnitOfferBanner) {
                            GameWallUnitOfferBanner gwUnitOfferBanner = (GameWallUnitOfferBanner) view;
                            if (gwUnitOfferBanner.getUnitType() == GameWallConfiguration.UnitType.OFFER_BANNER && !GameWallView.access$2400(GameWallView.this).contains(gwUnitOfferBanner.getAppOffer(null).getId())) {
                                eventOffers.add(gwUnitOfferBanner.getAppOfferWithResult(null));
                                GameWallView.access$2400(GameWallView.this).add(gwUnitOfferBanner.getAppOffer(null).getId());
                                com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "gamesColumn1 calculateShownOffers " + gwUnitOfferBanner.getAppOffer(null).getId(), new Object[0]);
                            }
                        } else if (view instanceof GameWallUnitOfferVideo) {
                            GameWallUnitOfferVideo gwUnitOfferVideo2 = (GameWallUnitOfferVideo) view;
                            if (gwUnitOfferVideo2.getUnitType() == GameWallConfiguration.UnitType.OFFER_VIDEO && !GameWallView.access$2400(GameWallView.this).contains(gwUnitOfferVideo2.getAppOffer(null).getId())) {
                                eventOffers.add(gwUnitOfferVideo2.getAppOfferWithResult(null));
                                GameWallView.access$2400(GameWallView.this).add(gwUnitOfferVideo2.getAppOffer(null).getId());
                                com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "gamesColumn1 calculateShownOffers " + gwUnitOfferVideo2.getAppOffer(null).getId(), new Object[0]);
                            }
                        } else if (view instanceof GameWallUnitOfferExternal) {
                            GameWallUnitOfferExternal gwUnitOfferExternal2 = (GameWallUnitOfferExternal) view;
                            if (gwUnitOfferExternal2.getUnitType() == GameWallConfiguration.UnitType.OFFER_VIDEO && !GameWallView.access$2400(GameWallView.this).contains(gwUnitOfferExternal2.getAppOffer(null).getId())) {
                                GameWallView.access$400(GameWallView.this).onExternalOfferImpression(gwUnitOfferExternal2.getAppOfferWithResult(null));
                                GameWallView.access$2400(GameWallView.this).add(gwUnitOfferExternal2.getAppOffer(null).getId());
                                com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "gamesColumn1 calculateShownOffers " + gwUnitOfferExternal2.getAppOffer(null).getId(), new Object[0]);
                            }
                        } else if (view instanceof GameWallUnitOfferList) {
                            GameWallUnitOfferList gwUnitOfferList = (GameWallUnitOfferList) view;
                            for (AppOffer appOffer : gwUnitOfferList.getAppOffers(GameWallConfiguration.UnitType.OFFER_LIST)) {
                                if (!GameWallView.access$2400(GameWallView.this).contains(appOffer.getId())) {
                                    if (appOffer instanceof Bee7ExternalOffer) {
                                        Bee7ExternalOffer externalOffer = (Bee7ExternalOffer) appOffer;
                                        if (externalOffer.getOfferCallback() != null) {
                                            externalOffer.getOfferCallback().onImpression(externalOffer);
                                        }
                                        GameWallView.access$400(GameWallView.this).onExternalOfferImpression(gwUnitOfferList.getAppOfferWithResult(appOffer.getId()));
                                    } else {
                                        eventOffers.add(gwUnitOfferList.getAppOfferWithResult(appOffer.getId()));
                                    }
                                    GameWallView.access$2400(GameWallView.this).add(appOffer.getId());
                                    com.bee7.sdk.common.util.Logger.debug(GameWallView.access$000(), "gamesColumn1 calculateShownOffers " + appOffer.getId(), new Object[0]);
                                }
                            }
                        }
                    }
                }
                if (eventOffers.size() > 0) {
                    GameWallView.access$400(GameWallView.this).onAppOffersImpression(eventOffers);
                }
            }
        }, 45L);
    }

    public void safedk_GameWallView_externalOfferClicked_ec3cc1106095cba458f1d6ccbe02289b(Bee7ExternalOffer p0) {
        AppOfferWithResult offerWithResult;
        for (int i = 0; i < this.gamesColumn1.getChildCount(); i++) {
            View view = this.gamesColumn1.getChildAt(i);
            if (view instanceof GameWallUnitOfferList) {
                GameWallUnitOfferList gwUnitOfferList = (GameWallUnitOfferList) view;
                for (AppOffer appOffer : gwUnitOfferList.getAppOffers(GameWallConfiguration.UnitType.OFFER_LIST)) {
                    if (appOffer.getId().equals(p0.getId()) && (offerWithResult = gwUnitOfferList.getAppOfferWithResult(appOffer.getId())) != null) {
                        this.publisher.onExternalOfferClick(offerWithResult);
                        return;
                    }
                }
            }
        }
    }

    public ScrollView safedk_GameWallView_getGamesScrollView_10897d15855c37497d49df762dbb475f() {
        return this.gamesScrollView;
    }

    private void safedk_GameWallView_showVideoDialog_2dd0552b4af7a1acd862bdb5f449f2be(AppOffer p0, AppOfferWithResult p1, long p2, boolean p3, AppOffersModel.VideoPrequalType p4) {
        if (this.videoDialog == null || !this.videoDialog.isShowing()) {
            this.videoDialog = new VideoDialog(getContext(), this.immersiveMode);
            this.videoDialog.setup(p0, p1, p2, p3, p4, this.publisher, this.onVideoRewardGeneratedListener, new OnOfferClickListener() { // from class: com.bee7.gamewall.GameWallView.16
                @Override // com.bee7.gamewall.interfaces.OnOfferClickListener
                public void onOfferClick(AppOffer appOffer, AppOfferWithResult appOfferWithResult, boolean afterVideo, Publisher.AppOfferStartOrigin origin) {
                    GameWallView.this.onPause();
                    GameWallImpl.startAppOffer(appOffer, appOfferWithResult, GameWallView.this.getContext(), GameWallView.access$400(GameWallView.this), origin, null);
                    if (GameWallView.access$2600(GameWallView.this) != null && GameWallView.access$2600(GameWallView.this).isShowing()) {
                        GameWallView.access$2600(GameWallView.this).hide(true);
                    }
                }
            }, new ExoVideoPlayer.GameWallCallback() { // from class: com.bee7.gamewall.GameWallView.17
                @Override // com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer.GameWallCallback
                public void refreshGameWall() {
                    GameWallView.this.updateGameWallUnits();
                }
            });
            this.videoDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bee7.gamewall.GameWallView.18
                @Override // android.content.DialogInterface.OnShowListener
                public void onShow(DialogInterface dialog) {
                    if (GameWallView.access$1000(GameWallView.this) != null && (GameWallView.access$1000(GameWallView.this) instanceof ViewContainerClient)) {
                        ((ViewContainerClient) GameWallView.access$1000(GameWallView.this)).registerViewContainer((ViewGroup) GameWallView.access$2600(GameWallView.this).findViewById(android.R.id.content));
                    }
                    if (GameWallView.access$700(GameWallView.this) != null) {
                        GameWallView.access$700(GameWallView.this).toggleNotificationShowingOnGameWall(false);
                    }
                }
            });
            this.videoDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bee7.gamewall.GameWallView.19
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialog) {
                    if (GameWallView.access$1000(GameWallView.this) != null && (GameWallView.access$1000(GameWallView.this) instanceof ViewContainerClient)) {
                        ((ViewContainerClient) GameWallView.access$1000(GameWallView.this)).unregisterViewContainer((ViewGroup) GameWallView.access$2600(GameWallView.this).findViewById(android.R.id.content));
                    }
                    if (GameWallView.access$700(GameWallView.this) != null) {
                        GameWallView.access$700(GameWallView.this).toggleNotificationShowingOnGameWall(true);
                    }
                }
            });
            this.videoDialog.show();
        }
    }

    public View safedk_GameWallView_showExternalOfferDialog_0cf4f5a554ad3f455602a989a925cb00(Bee7ExternalOffer p0) {
        if (this.externalOfferDialog != null && this.externalOfferDialog.isShowing()) {
            return null;
        }
        if (this.publisher != null && this.publisher.getAppOffersModel().isVideoUnitMode()) {
            return findViewWithExternalOfferView();
        }
        this.externalOfferDialog = new ExternalOfferDialog(getContext(), this.immersiveMode);
        this.externalOfferDialog.setup(p0);
        this.externalOfferDialog.show();
        return this.externalOfferDialog.getRootView();
    }

    public void safedk_GameWallView_onDestroy_b0cdbf40087c6dbf60da02f5743aa847() {
        this.disableClickEvents = false;
        if (this.worker != null) {
            this.worker.stop();
        }
    }

    public void safedk_GameWallView_onPause_24b80df82223704a66afeadc5d548c63() {
        GameWallUnitOffer gwUnitOffer = findViewWithVideoView();
        if (gwUnitOffer != null) {
            if (gwUnitOffer instanceof GameWallUnitOfferBanner) {
                if (((GameWallUnitOfferBanner) gwUnitOffer).getVideoComponent() != null) {
                    ((GameWallUnitOfferBanner) gwUnitOffer).removeVideoView(null, false, null, false);
                }
            } else if ((gwUnitOffer instanceof GameWallUnitOfferVideo) && ((GameWallUnitOfferVideo) gwUnitOffer).getVideoComponent() != null) {
                ((GameWallUnitOfferVideo) gwUnitOffer).getVideoComponent().onPause();
            }
        }
        if (this.videoDialog != null && this.videoDialog.isShowing()) {
            this.videoDialog.hide(true);
        }
        if (this.dialogTutorial != null && this.dialogTutorial.isShowing()) {
            this.dialogTutorial.dismiss();
        }
    }

    public void safedk_GameWallView_onResume_60a633854b063dbec8463c11c61c14b9() {
        GameWallUnitOffer gwUnitOffer = findViewWithVideoView();
        if (gwUnitOffer != null) {
            if (gwUnitOffer instanceof GameWallUnitOfferBanner) {
                GameWallUnitOfferBanner banner = (GameWallUnitOfferBanner) gwUnitOffer;
                if (banner.getVideoComponent() != null && isViewVisible(banner) && com.bee7.sdk.common.util.Utils.isOnline(getContext()) && !banner.isCloseNoticeShowing() && !banner.icCtaShowing()) {
                    banner.getVideoComponent().onResume();
                }
            } else if (gwUnitOffer instanceof GameWallUnitOfferVideo) {
                GameWallUnitOfferVideo video = (GameWallUnitOfferVideo) gwUnitOffer;
                if (video.getVideoComponent() != null && isViewVisible(video) && com.bee7.sdk.common.util.Utils.isOnline(getContext()) && !video.isCloseNoticeShowing() && !video.icCtaShowing()) {
                    video.getVideoComponent().onResume();
                }
            }
        }
        if (this.minigameLoadingDialog != null && this.minigameLoadingDialog.isShowing()) {
            this.minigameLoadingDialog.dismiss();
        }
    }

    public boolean safedk_GameWallView_closeVideo_a1387e7b2bfa0c6d772461b0df3dc1fb(boolean p0) {
        GameWallUnitOffer gwUnitOffer = findViewWithVideoView();
        if (gwUnitOffer == null || !(gwUnitOffer instanceof GameWallUnitOfferBanner)) {
            return false;
        }
        ((GameWallUnitOfferBanner) gwUnitOffer).removeVideoView(null, true, this, p0);
        return true;
    }

    public AppOffer safedk_GameWallView_getAppOffer_32c9222d8bca04e11429dfd9636734fa(String p0) {
        for (int i = 0; i < this.gamesColumn1.getChildCount(); i++) {
            GameWallUnit gameWallUnit = (GameWallUnit) this.gamesColumn1.getChildAt(i);
            AppOffer appOffer = gameWallUnit.getAppOffer(p0);
            if (appOffer != null && appOffer.getId().equalsIgnoreCase(p0)) {
                return appOffer;
            }
        }
        return null;
    }

    public void safedk_GameWallView_updateGameWallUnit_3c5814d4e23354c6231364ecdaec0b9c(AppOffer p0) {
        for (int i = 0; i < this.gamesColumn1.getChildCount(); i++) {
            GameWallUnit gameWallUnit = (GameWallUnit) this.gamesColumn1.getChildAt(i);
            AppOffer offer = gameWallUnit.getAppOffer(p0.getId());
            if (offer != null && offer.getId().equalsIgnoreCase(p0.getId())) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "updateGameWallUnit " + p0.getLocalizedName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + p0.getId(), new Object[0]);
                gameWallUnit.update(p0);
                return;
            }
        }
    }

    public void safedk_GameWallView_updateGameWallUnits_c85c24ee415a99f8d3c8234b9a66824e() {
        for (int i = 0; i < this.gamesColumn1.getChildCount(); i++) {
            GameWallUnit gameWallUnit = (GameWallUnit) this.gamesColumn1.getChildAt(i);
            gameWallUnit.update();
        }
    }

    public void safedk_GameWallView_updateInnerApps_af8d756c08e56c683c6c86175f632a7a(List<AppOffer> innerApps) {
        if (innerApps != null && !innerApps.isEmpty()) {
            for (AppOffer offer : innerApps) {
                updateGameWallUnit(offer);
            }
        }
    }

    public GameWallUnitOfferBanner safedk_GameWallView_findGwUnitOfferBanner_fef45946549071f0548ef8d7ac2f3457(String p0) {
        for (int i = 0; i < this.gamesColumn1.getChildCount(); i++) {
            View view = this.gamesColumn1.getChildAt(i);
            if (view.getTag() != null && view.getTag().equals(p0) && (view instanceof GameWallUnitOfferBanner)) {
                return (GameWallUnitOfferBanner) view;
            }
        }
        return null;
    }

    public GameWallUnitOffer safedk_GameWallView_findViewWithVideoView_3d8b5cad65e53185157d665613fff83c() {
        if (this.publisher.getAppOffersModel().isVideoUnitMode()) {
            if (this.gameWallConfiguration.isTopVideo()) {
                return this.videoUnit;
            }
            for (int i = 0; i < this.gamesColumn1.getChildCount(); i++) {
                View view = this.gamesColumn1.getChildAt(i);
                if ((view instanceof GameWallUnitOfferVideo) && ((GameWallUnitOfferVideo) view).isVideoViewShown()) {
                    return (GameWallUnitOfferVideo) view;
                }
            }
            for (int i2 = 0; i2 < this.gamesColumn1.getChildCount(); i2++) {
                View view2 = this.gamesColumn1.getChildAt(i2);
                if (view2 instanceof GameWallUnitOfferExternal) {
                    return (GameWallUnitOfferExternal) view2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.gamesColumn1.getChildCount(); i3++) {
                View view3 = this.gamesColumn1.getChildAt(i3);
                if ((view3 instanceof GameWallUnitOfferBanner) && ((GameWallUnitOfferBanner) view3).isVideoViewShown()) {
                    return (GameWallUnitOfferBanner) view3;
                }
            }
        }
        return null;
    }

    public GameWallUnitOffer safedk_GameWallView_findViewWithExternalOfferView_0d36e03e8be495a2d47fa9734b55e88f() {
        if (this.publisher.getAppOffersModel().isVideoUnitMode()) {
            if (this.gameWallConfiguration.isTopVideo()) {
                return this.videoUnit;
            }
            for (int i = 0; i < this.gamesColumn1.getChildCount(); i++) {
                View view = this.gamesColumn1.getChildAt(i);
                if (view instanceof GameWallUnitOfferExternal) {
                    return (GameWallUnitOfferExternal) view;
                }
            }
        }
        return null;
    }

    public boolean safedk_GameWallView_isVideoWithRewardPlaying_5dd682e5528267554ab080db7cb927da() {
        GameWallUnitOffer gwUnitOffer;
        if (this.publisher.getAppOffersModel().getVideoPrequaificationlType() != AppOffersModel.VideoPrequalType.INLINE_REWARD || (gwUnitOffer = findViewWithVideoView()) == null || !(gwUnitOffer instanceof GameWallUnitOfferBanner) || !((GameWallUnitOfferBanner) gwUnitOffer).isVideoPlaying()) {
            return false;
        }
        AppOffer offer = gwUnitOffer.getAppOffer(null);
        return !new SharedPreferencesRewardsHelper(getContext(), this.publisher.getAppOffersModel().getVideoPrequalGlobalConfig().getMaxDailyRewardFreq()).hasBeenRewardAlreadyGiven(offer.getId(), offer.getCampaignId());
    }

    public boolean safedk_GameWallView_isVideoCloseNoticeShowing_a684ffa3194a1a4466edcf9340af5fbc() {
        GameWallUnitOffer gwUnitOffer;
        return this.publisher.getAppOffersModel().getVideoPrequaificationlType() == AppOffersModel.VideoPrequalType.INLINE_REWARD && (gwUnitOffer = findViewWithVideoView()) != null && (gwUnitOffer instanceof GameWallUnitOfferBanner) && ((GameWallUnitOfferBanner) gwUnitOffer).isCloseNoticeShowing();
    }

    public void safedk_GameWallView_viewShown_8d066b5ffefaeeb857f52b55a2b15322() {
    }

    public void safedk_GameWallView_removeOfferViews_6b1e11d11239d20c75bf893a4950abf5() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Clearing gamesColumn1", new Object[0]);
        this.gamesColumn1.removeAllViews();
    }

    public void safedk_GameWallView_onVideoWithRewardPlaying_b99e34e0f78eba55f4b997da63aa7063(int p0, int p1, GameWallUnitOfferBanner p2) {
        smoothScrollToListItem(p0, p1);
        p2.showCloseNotice();
    }

    public VideoDialog safedk_GameWallView_getVideoDialog_12c96d28a79d0a5bcfc9669e6082a283() {
        return this.videoDialog;
    }

    public void safedk_GameWallView_setHeader_bb6f6e65fdbccd1d42e147bf8556096d(View p0) {
        this.gameWallHeaderFrameLayout.removeAllViews();
        Bee7FrameLayout bee7FrameLayout = this.gameWallHeaderFrameLayout;
        if (p0 != null) {
            bee7FrameLayout.addView(p0);
        }
    }

    public void safedk_GameWallView_onHeaderHeightChanged_a16e08bb11d88ad49ebf01cbbecad98d(int p0) {
        if (this.gamesColumn1 != null) {
            this.gamesColumn1.setPadding(0, p0, 0, 0);
        }
    }

    public View safedk_GameWallView_getAnchorView_301538da86b662c0f3e48bf64cd008af() {
        if (this.videoDialog != null && this.videoDialog.isShowing()) {
            return this.videoDialog.getRootView();
        }
        return this;
    }

    protected void safedk_GameWallView_checkIconEffects_13d018f6b953d28741f5230c944d9400() {
        boolean skip = false;
        if (this.videoDialog != null && this.videoDialog.isShowing()) {
            skip = true;
        }
        if (this.externalOfferDialog != null && this.externalOfferDialog.isShowing()) {
            skip = true;
        }
        if (this.dialogTutorial != null && this.dialogTutorial.isShowing()) {
            skip = true;
        }
        if (!skip) {
            for (int i = 0; i < this.gamesColumn1.getChildCount(); i++) {
                if (isViewVisible(this.gamesColumn1.getChildAt(i))) {
                    View view = this.gamesColumn1.getChildAt(i);
                    if (view instanceof GameWallUnitOfferList) {
                        GameWallUnitOfferList gwUnitOfferList = (GameWallUnitOfferList) view;
                        boolean played = gwUnitOfferList.playItemIconEffect();
                        if (played) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        this.handler.postDelayed(new Runnable() { // from class: com.bee7.gamewall.GameWallView.20
            @Override // java.lang.Runnable
            public void run() {
                GameWallView.this.checkIconEffects();
            }
        }, 6500L);
    }

    public void safedk_GameWallView_updateGameWallView_82f35296129d02511075490744f1a8a5(List<AppOffer> primaryOffers, List<AppOffer> listOffers, List<AppOffer> installed, Map<GameWallConfiguration.LayoutType, List<GameWallConfiguration.UnitType>> layoutTypeListMap, AppOffer p4) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Updating Game Wall view: primary: " + Utils.convertToSimpleNamesListAppOffer(primaryOffers) + " list: " + Utils.convertToSimpleNamesListAppOffer(listOffers) + ", appsInstalled: " + Utils.convertToSimpleNamesListAppOffer(installed), new Object[0]);
        this.primaryVideoOffers = primaryOffers;
        this.worker.removeAllCallbacks();
        if (this.gamesColumn1 != null) {
            removeOfferViews();
        }
        int numberOfItemsInGwUnitListHolder = Utils.getNumberOfItemsInGwUnitListHolder(getContext());
        com.bee7.sdk.common.util.Logger.debug(TAG, "Number of items in gw unit list holder: " + numberOfItemsInGwUnitListHolder, new Object[0]);
        this.firstOfferListInColumn1Group = true;
        this.offersPosition = 0;
        this.connectedPosition = 0;
        this.tempUnitViewsCount1 = 0;
        this.appsCount = 0;
        this.firstInnerApp = p4;
        this.firstInnerAppAdded = false;
        if (Utils.isPortrate(getContext()) && layoutTypeListMap != null) {
            List<GameWallConfiguration.UnitType> unitTypes = layoutTypeListMap.get(GameWallConfiguration.LayoutType.PORTRAIT);
            com.bee7.sdk.common.util.Logger.debug(TAG, "Loop trough all unitTypes: " + Utils.convertToSimpleNamesListUnitType(unitTypes), new Object[0]);
            if (unitTypes != null) {
                for (GameWallConfiguration.UnitType offerType : unitTypes) {
                    insertGameWallUnit(offerType, listOffers, installed, this.column1, GameWallConfiguration.LayoutType.PORTRAIT, numberOfItemsInGwUnitListHolder, primaryOffers);
                }
            }
        } else if (!Utils.isPortrate(getContext()) && layoutTypeListMap != null && layoutTypeListMap.containsKey(GameWallConfiguration.LayoutType.LANDSCAPE_LEFT)) {
            List<GameWallConfiguration.UnitType> unitTypesLeft = layoutTypeListMap.get(GameWallConfiguration.LayoutType.LANDSCAPE_LEFT);
            int unitListMaxLength = unitTypesLeft.size();
            for (int f = 0; f < unitListMaxLength; f++) {
                if (f < unitTypesLeft.size()) {
                    insertGameWallUnit(unitTypesLeft.get(f), listOffers, installed, this.column1, GameWallConfiguration.LayoutType.LANDSCAPE_LEFT, numberOfItemsInGwUnitListHolder, primaryOffers);
                }
            }
        }
        addRemaningConnectedOffers(installed, listOffers, numberOfItemsInGwUnitListHolder);
    }

    public void safedk_GameWallView_removeAllCallbacks_b3bdbc1c3a1ecf2b4dbfcfc9144ccc4b() {
        if (this.scrollChangedListener != null && this.gamesScrollView != null) {
            this.gamesScrollView.getViewTreeObserver().removeOnScrollChangedListener(this.scrollChangedListener);
            this.scrollChangedListener = null;
        }
        if (this.worker != null) {
            this.worker.removeAllCallbacks();
        }
    }

    private void safedk_GameWallView_addTopVideoUnit_438b03bfc7c90f4ea038d0f0dc51cca8(GameWallUnitOffer p0, LinearLayout.LayoutParams p1, int p2, int p3, boolean p4) {
        if (this.videoUnitHolder != null) {
            this.videoUnitHolder.setVisibility(0);
            this.videoUnit = p0;
            if (!p4) {
                addTopOffset(p2, this.videoUnitHolder);
            } else {
                this.gamesColumn1.removeViewAt(p2);
            }
            ViewGroup viewGroup = this.videoUnitHolder;
            if (p0 != null) {
                viewGroup.addView(p0, p1);
            }
            p0.measure(p1.width, p1.height);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(p0.getMeasuredWidth(), p0.getMeasuredHeight());
            View dummy = new AnonymousClass21(this, getContext(), p2, 0, p3);
            dummy.setLayoutParams(lp);
            addViewToColumn(dummy, lp, p2, p3);
        }
    }

    /* JADX INFO: renamed from: com.bee7.gamewall.GameWallView$21, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass21 extends GameWallUnit {
        final /* synthetic */ GameWallView this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass21(GameWallView this$0, Context context, int index, int indexV, int column) {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView$21;-><init>(Lcom/bee7/gamewall/GameWallView;Landroid/content/Context;III)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, context, index, indexV, column, startTimeStats);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView$21;-><init>(Lcom/bee7/gamewall/GameWallView;Landroid/content/Context;III)V");
        }

        @Override // com.bee7.gamewall.GameWallUnit
        public AppOffer getAppOffer(String appOfferId) {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView$21;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
            if (!DexBridge.isSDKEnabled("com.bee7")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView$21;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
            AppOffer appOfferSafedk_GameWallView$21_getAppOffer_25e6ddf8e3895dead87f2598b5a98581 = safedk_GameWallView$21_getAppOffer_25e6ddf8e3895dead87f2598b5a98581(appOfferId);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView$21;->getAppOffer(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOffer;");
            return appOfferSafedk_GameWallView$21_getAppOffer_25e6ddf8e3895dead87f2598b5a98581;
        }

        @Override // com.bee7.gamewall.GameWallUnit
        public AppOfferWithResult getAppOfferWithResult(String appOfferId) {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView$21;->getAppOfferWithResult(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
            if (!DexBridge.isSDKEnabled("com.bee7")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView$21;->getAppOfferWithResult(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
            AppOfferWithResult appOfferWithResultSafedk_GameWallView$21_getAppOfferWithResult_283f5517c496e7326547be2d26a5ce98 = safedk_GameWallView$21_getAppOfferWithResult_283f5517c496e7326547be2d26a5ce98(appOfferId);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView$21;->getAppOfferWithResult(Ljava/lang/String;)Lcom/bee7/sdk/publisher/appoffer/AppOfferWithResult;");
            return appOfferWithResultSafedk_GameWallView$21_getAppOfferWithResult_283f5517c496e7326547be2d26a5ce98;
        }

        @Override // com.bee7.gamewall.GameWallUnit, android.widget.LinearLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled("com.bee7")) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        @Override // com.bee7.gamewall.GameWallUnit
        public void update() {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView$21;->update()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView$21;->update()V");
                safedk_GameWallView$21_update_2ce1d161cef6fa839e4083762ec727b7();
                startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView$21;->update()V");
            }
        }

        @Override // com.bee7.gamewall.GameWallUnit
        public void update(AppOffer appOffer) {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView$21;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallView$21;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
                safedk_GameWallView$21_update_cf8b2513279d82639d0f3baf8af3b952(appOffer);
                startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallView$21;->update(Lcom/bee7/sdk/publisher/appoffer/AppOffer;)V");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private AnonymousClass21(GameWallView p1, Context p2, int p3, int p4, int p5, StartTimeStats p6) {
            super(p2, p3, p4, p5);
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallView$21;-><init>(Lcom/bee7/gamewall/GameWallView;Landroid/content/Context;III)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallView$21;-><init>(Lcom/bee7/gamewall/GameWallView;Landroid/content/Context;III)V")) {
                this.this$0 = p1;
                super(p2, p3, p4, p5);
            } else {
                this.this$0 = p1;
            }
        }

        public AppOffer safedk_GameWallView$21_getAppOffer_25e6ddf8e3895dead87f2598b5a98581(String p0) {
            return null;
        }

        public AppOfferWithResult safedk_GameWallView$21_getAppOfferWithResult_283f5517c496e7326547be2d26a5ce98(String p0) {
            return null;
        }

        public void safedk_GameWallView$21_update_cf8b2513279d82639d0f3baf8af3b952(AppOffer p0) {
        }

        public void safedk_GameWallView$21_update_2ce1d161cef6fa839e4083762ec727b7() {
        }
    }

    public void safedk_GameWallView_closeExternalOffer_8b933d064b0376c5d71963b344efcf53() {
        GameWallUnitOffer unit = findViewWithExternalOfferView();
        if (unit != null && this.manager != null && (this.manager instanceof Bee7GameWallManagerV3)) {
            ((Bee7GameWallManagerV3) this.manager).closeNativeAd();
        }
    }

    public void safedk_GameWallView_updatePrimaryOffer_df1910fa393189c92c3584b073088b27(List<AppOffer> primaryOffers) {
        if (primaryOffers == null || primaryOffers.isEmpty()) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "updatePrimaryOffer: no offers", new Object[0]);
            return;
        }
        GameWallUnitOffer unitOffer = findViewWithVideoView();
        if (unitOffer == null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "updatePrimaryOffer: no unit", new Object[0]);
            return;
        }
        boolean created = false;
        for (int i = 0; i < primaryOffers.size(); i++) {
            AppOffer offer = primaryOffers.get(i);
            if (offer instanceof Bee7ExternalOffer) {
                if (!(this.manager instanceof Bee7GameWallManagerV3) || ((Bee7GameWallManagerV3) this.manager).isNativeAdValid()) {
                    createOfferExternal(offer, unitOffer);
                    created = true;
                }
            } else {
                createOfferVideo(offer, unitOffer);
                created = true;
            }
            if (created) {
                return;
            }
        }
    }

    public void safedk_GameWallView_showNextButton_641d09136d1680c21a859ee13efa7d01(AppOffer p0) {
        if (this.publisher.getAppOffersModel().isVideoUnitMode() && this.publisher.getAppOffersModel().isShowNext() && this.primaryVideoOffers != null) {
            boolean takeNext = false;
            boolean hasNext = false;
            int idx = 0;
            for (AppOffer offer : this.primaryVideoOffers) {
                if (takeNext) {
                    hasNext = true;
                    break;
                } else {
                    if (offer.getId().equalsIgnoreCase(p0.getId())) {
                        takeNext = true;
                    }
                    idx++;
                }
            }
            if (hasNext) {
                GameWallUnitOffer gameWallUnitOffer = findViewWithVideoView();
                if (gameWallUnitOffer instanceof GameWallUnitOfferVideo) {
                    this.primaryVideoOffers = this.primaryVideoOffers.subList(idx, this.primaryVideoOffers.size());
                    ((GameWallUnitOfferVideo) gameWallUnitOffer).showNext(new Callable<Void>() { // from class: com.bee7.gamewall.GameWallView.22
                        @Override // java.util.concurrent.Callable
                        public Void call() throws Exception {
                            GameWallView.this.updatePrimaryOffer(GameWallView.access$2700(GameWallView.this));
                            return null;
                        }
                    });
                }
            }
        }
    }

    public void safedk_GameWallView_setRewardListener_bb5d487ae3851dfd95410f6b847c3d41(OnRewardIconListener p0) {
        this.rewardListener = p0;
    }
}
