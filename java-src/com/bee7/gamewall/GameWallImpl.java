package com.bee7.gamewall;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import com.bee7.gamewall.assets.AnimFactory;
import com.bee7.gamewall.assets.AssetsManager;
import com.bee7.gamewall.assets.UnscaledBitmapLoader;
import com.bee7.gamewall.dialogs.DialogDebug;
import com.bee7.gamewall.dialogs.DialogFreeReward;
import com.bee7.gamewall.dialogs.DialogNoInternet;
import com.bee7.gamewall.dialogs.DialogRedirecting;
import com.bee7.gamewall.enums.BannerNotificationPosition;
import com.bee7.gamewall.interfaces.BannerNotificationGameWallInterface;
import com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface;
import com.bee7.gamewall.interfaces.Bee7ExternalOffer;
import com.bee7.gamewall.interfaces.Bee7GameWallManager;
import com.bee7.gamewall.interfaces.Bee7GameWallManagerV2;
import com.bee7.gamewall.interfaces.Bee7GameWallManagerV3;
import com.bee7.gamewall.interfaces.Bee7GameWallViewsInterface;
import com.bee7.gamewall.interfaces.Bee7InnerApp;
import com.bee7.gamewall.interfaces.GamewallHeaderCallbackInterface;
import com.bee7.gamewall.interfaces.OnRewardIconListener;
import com.bee7.gamewall.interfaces.OnVideoRewardGeneratedListener;
import com.bee7.sdk.common.ExternalDebugToolsDialog;
import com.bee7.sdk.common.OnEnableChangeListener;
import com.bee7.sdk.common.OnReportingIdChangeListener;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.common.RewardCollection;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.common.util.SharedPreferencesNotificationsHelper;
import com.bee7.sdk.common.util.SharedPreferencesRewardsHelper;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.bee7.sdk.publisher.FrequencyCappingConfiguration;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.OnOfferListener;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.PublisherConfiguration;
import com.bee7.sdk.publisher.ReengageNotificationManager;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.bee7.sdk.publisher.appoffer.AppOffersModelEvent;
import com.bee7.sdk.publisher.appoffer.AppOffersModelListener;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes3.dex */
public class GameWallImpl implements AppOffersModelListener, NotifyReward.DisplayedChangeListener, OnVideoRewardGeneratedListener, Bee7BannerNotificationInterface, BannerNotificationGameWallInterface {
    private static String BEE7_API_KEY;
    private static String BEE7_GAMEWALL_VERSION;
    private static String BEE7_VENDOR_ID;
    static final String TAG = null;
    private static boolean immersiveMode;
    private static Activity mActivity;
    private static Dialog mDialog;
    private static boolean minigameStarted;
    static GameWallView.MinigameStartedListener minigameStartedListener;
    private static OnOfferListener onOfferListener;
    public static boolean useMediation;
    List<AppOffer> appsInstalled;
    private Bee7GameWallViewsInterface bee7GameWallViewsInterface;
    private Context context;
    private String customNotificationsJ;
    private List<AppOffer> externalOffers;
    private ExternalOffersRefreshCallback externalOffersRefreshCallback;
    private AppOffer firstInnerApp;
    private Reward fullScreenVideoWatchedReward;
    private List<AppOffer> innerApps;
    List<AppOffer> listOffers;
    private Uri mClaimData;
    protected DefaultPublisher mPublisher;
    protected RewardQueue mRewardQueue;
    private boolean mShown;
    private Bee7GameWallManager manager;
    protected BannerNotificationQueue notificationQueue;
    List<AppOffer> primaryOffers;
    private OnRewardIconListener rewardListener;
    private SharedPreferencesRewardsHelper sharedPreferencesRewardsHelper;
    Handler uiHandler;
    private GameWallView mGameWallView = null;
    private boolean mPendingGWBtnImpression = false;
    private Object innerAppsLock = new Object();
    private Object externalOffersLock = new Object();
    boolean animate = false;
    long lastExternalsRefreshTs = 0;
    DialogDebug.DialogDebugInterface dialogDebugInterface = new DialogDebug.DialogDebugInterface() { // from class: com.bee7.gamewall.GameWallImpl.10
        @Override // com.bee7.gamewall.dialogs.DialogDebug.DialogDebugInterface
        public void onRewardGenerated(Reward reward) {
            if (GameWallImpl.this.addReward(reward)) {
                GameWallImpl.this.addNotificationToQueue(reward);
                GameWallImpl.this.manager.onGiveReward(reward);
            }
        }
    };
    private GamewallHeaderCallbackInterface gamewallHeaderCallbackInterface = new GamewallHeaderCallbackInterface() { // from class: com.bee7.gamewall.GameWallImpl.13
        @Override // com.bee7.gamewall.interfaces.GamewallHeaderCallbackInterface
        public void onClose() {
            synchronized (GameWallView.lastClickSync) {
                if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp >= 500) {
                    GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                    if (GameWallImpl.this.mShown) {
                        GameWallImpl.this.mGameWallView.closeVideo(false);
                    }
                    if (GameWallImpl.this.manager == null || GameWallImpl.this.manager.onGameWallWillClose()) {
                        GameWallImpl.this.hide();
                    } else {
                        GameWallView.lastClickTimestamp += RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS;
                        if (GameWallImpl.this.mGameWallView != null) {
                            GameWallImpl.this.mGameWallView.disableClickEvents = true;
                        }
                    }
                }
            }
        }
    };

    /* JADX INFO: loaded from: classes5.dex */
    public interface ExternalOffersRefreshCallback {
        void refreshOffers(int i, String str);
    }

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallImpl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;-><clinit>()V");
            safedk_GameWallImpl_clinit_b4c29e541c355793fae43559f76d9040();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;-><clinit>()V");
        }
    }

    public static Uri safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getData()Landroid/net/Uri;");
        return p0 == null ? (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;") : p0.getData();
    }

    static void safedk_GameWallImpl_clinit_b4c29e541c355793fae43559f76d9040() {
        TAG = GameWallImpl.class.getSimpleName();
        BEE7_GAMEWALL_VERSION = "2.16.1";
        minigameStarted = false;
        immersiveMode = false;
        useMediation = true;
    }

    public GameWallImpl(Context ctx, Bee7GameWallManager manager, List<AppOffer> miniGames) {
        init(ctx, manager, null, null, miniGames, true);
    }

    public GameWallImpl(Context ctx, Bee7GameWallManager manager, String apiKey, String vendorId, List<AppOffer> miniGames) {
        init(ctx, manager, apiKey, vendorId, miniGames, true);
    }

    public GameWallImpl(Context ctx, Bee7GameWallManager manager, String apiKey, String vendorId, List<AppOffer> miniGames, boolean showNotifications) {
        init(ctx, manager, apiKey, vendorId, miniGames, showNotifications);
    }

    private void init(Context ctx, final Bee7GameWallManager manager, String apiKey, String vendorId, List<AppOffer> miniGames, boolean showNotifications) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "Bee7 game wall version: " + BEE7_GAMEWALL_VERSION + ", Bee7 SDK version 5.0.4", new Object[0]);
        this.context = ctx;
        this.manager = manager;
        this.uiHandler = new Handler();
        BEE7_API_KEY = apiKey;
        BEE7_VENDOR_ID = vendorId;
        this.innerApps = new ArrayList();
        if (miniGames != null && !miniGames.isEmpty()) {
            this.innerApps.addAll(miniGames);
        }
        this.externalOffers = new ArrayList();
        if (manager instanceof Bee7GameWallManagerV2) {
            this.notificationQueue = new BannerNotificationQueue(this.context, (Bee7GameWallManagerV2) manager, showNotifications);
        } else {
            com.bee7.sdk.common.util.Logger.debug(TAG, "Bee7GameWallManagerV2 is not implemented, banner notifications will not work.", new Object[0]);
        }
        this.mPublisher = DefaultPublisher.getInstance();
        this.mPublisher.disableProgressIndicator();
        this.mPublisher.setContext(this.context);
        this.mPublisher.setApiKey(BEE7_API_KEY);
        this.mPublisher.setTestVendorId(BEE7_VENDOR_ID);
        this.mPublisher.setProxyEnabled(true);
        this.mRewardQueue = new RewardQueue(this.mPublisher);
        this.mPublisher.setOnEnableChangeListener(new OnEnableChangeListener() { // from class: com.bee7.gamewall.GameWallImpl.1
            @Override // com.bee7.sdk.common.OnEnableChangeListener
            public void onEnableChange(boolean enabled) {
                com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Publisher OnEnableChangeListener onEnableChange " + enabled, new Object[0]);
                if (GameWallImpl.this.mPendingGWBtnImpression) {
                    GameWallImpl.this.mPendingGWBtnImpression = false;
                    if (enabled) {
                        GameWallImpl.this.mPublisher.onGameWallButtonImpression();
                    }
                }
                if (manager != null) {
                    manager.onAvailableChange(GameWallImpl.this.isAvailable(enabled));
                }
                if (enabled && GameWallImpl.this.mPublisher != null) {
                    int maxDailyRewardFreq = 1;
                    if (GameWallImpl.this.mPublisher.isEnabled()) {
                        maxDailyRewardFreq = GameWallImpl.this.mPublisher.getAppOffersModel().getVideoPrequalGlobalConfig().getMaxDailyRewardFreq();
                    }
                    if (GameWallImpl.this.mPublisher.getAppOffersModel().isVideoUnitMode()) {
                        GameWallImpl.this.sharedPreferencesRewardsHelper = new SharedPreferencesRewardsHelper(GameWallImpl.this.context, GameWallImpl.this.mPublisher.getAppOffersModel().getImpressionsCap());
                    } else {
                        GameWallImpl.this.sharedPreferencesRewardsHelper = new SharedPreferencesRewardsHelper(GameWallImpl.this.context, maxDailyRewardFreq);
                    }
                    if (GameWallImpl.this.notificationQueue != null) {
                        GameWallImpl.this.notificationQueue.setBannerNotificationConfig(GameWallImpl.this.mPublisher);
                    }
                    GameWallImpl.this.uiHandler.post(new Runnable() { // from class: com.bee7.gamewall.GameWallImpl.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            GameWallImpl.this.tryClaim();
                        }
                    });
                    GameWallImpl.this.saveAppStartAndTriggerNotifications();
                }
            }
        });
        this.mPublisher.getAppOffersModel().addAppOffersModelListener(this);
        this.mPublisher.setOnReportingIdChangeListener(new OnReportingIdChangeListener() { // from class: com.bee7.gamewall.GameWallImpl.2
            @Override // com.bee7.sdk.common.OnReportingIdChangeListener
            public void onReportingIdChange(String reportingId, long reportingIdTs) {
                if (manager != null) {
                    manager.onReportingId(reportingId, reportingIdTs);
                }
            }
        });
        if (com.bee7.sdk.common.util.Utils.hasText(BEE7_API_KEY)) {
            this.mPublisher.start(new TaskFeedback<Boolean>() { // from class: com.bee7.gamewall.GameWallImpl.3
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Starting...", new Object[0]);
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Canceled starting", new Object[0]);
                    if (manager != null) {
                        manager.onAvailableChange(GameWallImpl.this.isAvailable(false));
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(Boolean result) {
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(Boolean result) {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Started - enabled=" + result, new Object[0]);
                    if (manager != null) {
                        manager.onAvailableChange(GameWallImpl.this.isAvailable(result.booleanValue()));
                    }
                    int maxDailyRewardFreq = 1;
                    if (GameWallImpl.this.mPublisher.isEnabled()) {
                        maxDailyRewardFreq = GameWallImpl.this.mPublisher.getAppOffersModel().getVideoPrequalGlobalConfig().getMaxDailyRewardFreq();
                    }
                    if (GameWallImpl.this.notificationQueue != null) {
                        GameWallImpl.this.notificationQueue.setBannerNotificationConfig(GameWallImpl.this.mPublisher);
                    }
                    if (GameWallImpl.this.mPublisher.getAppOffersModel().isVideoUnitMode()) {
                        GameWallImpl.this.sharedPreferencesRewardsHelper = new SharedPreferencesRewardsHelper(GameWallImpl.this.context, GameWallImpl.this.mPublisher.getAppOffersModel().getImpressionsCap());
                    } else {
                        GameWallImpl.this.sharedPreferencesRewardsHelper = new SharedPreferencesRewardsHelper(GameWallImpl.this.context, maxDailyRewardFreq);
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e) {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Error starting: {0}", e.toString());
                    if (manager != null) {
                        manager.onAvailableChange(GameWallImpl.this.isAvailable(false));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveAppStartAndTriggerNotifications() {
        try {
            if (!this.mPublisher.getAppOffersModel().isVideoUnitMode()) {
                SharedPreferencesNotificationsHelper sharedPreferencesNotificationsHelper = new SharedPreferencesNotificationsHelper(this.context, this.mPublisher);
                if (this.mPublisher.saveAppStartTimestamp()) {
                    sharedPreferencesNotificationsHelper.clearBannerNotificationCount();
                }
                if (sharedPreferencesNotificationsHelper.shouldRemindPlayer(Utils.getNumberOfItemsInGwUnitListHolder(this.context), Utils.isPortrate(this.context)) && this.notificationQueue != null) {
                    this.notificationQueue.addReminderNotificationBannerToQueue();
                }
                if (sharedPreferencesNotificationsHelper.shouldShowLowCurrencyBanner(Utils.getNumberOfItemsInGwUnitListHolder(this.context), Utils.isPortrate(this.context)) && this.notificationQueue != null) {
                    this.notificationQueue.addLowCurrencyNotificationBannerToQueue();
                }
            }
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(TAG, e, "Failed save app start session: {0}", e.getMessage());
        }
    }

    public void setAgeGate(boolean hasPassed) {
        if (this.mPublisher != null) {
            this.mPublisher.setAgeGate(hasPassed);
        }
    }

    public void setAgeGate(boolean hasPassed, int birthYear) {
        if (this.mPublisher != null) {
            this.mPublisher.setAgeGate(hasPassed, birthYear);
        }
    }

    public void setUserGender(int gender) {
        if (this.mPublisher != null) {
            this.mPublisher.setUserGender(gender);
        }
    }

    public void setImmersiveMode(boolean _immersiveMode) {
        immersiveMode = _immersiveMode;
    }

    public void setTestVariant(String testId) {
        if (this.mPublisher != null) {
            this.mPublisher.setTestVariant(testId);
        }
    }

    public void setStoreId(String storeId) {
        if (this.mPublisher != null) {
            this.mPublisher.setStoreId(storeId);
            DialogDebug.setStoreId(storeId);
        }
    }

    public void requestAppOffersOfType(Publisher.AppOffersType type) {
        if (this.mPublisher != null) {
            this.mPublisher.requestAppOffersOfType(type);
        }
    }

    public void updateMiniGames(List<AppOffer> miniGames) {
        if (miniGames != null && !miniGames.isEmpty()) {
            synchronized (this.innerAppsLock) {
                if (this.innerApps == null) {
                    this.innerApps = new ArrayList();
                }
                this.firstInnerApp = null;
                this.innerApps.clear();
                this.innerApps.addAll(miniGames);
                if (this.mGameWallView != null && this.mShown) {
                    this.mGameWallView.updateInnerApps(this.innerApps);
                }
            }
        }
    }

    public void updateExternalOffers(List<AppOffer> offers) {
        synchronized (this.externalOffersLock) {
            if (this.externalOffers == null) {
                this.externalOffers = new ArrayList();
            }
            this.externalOffers.clear();
            if (offers != null && !offers.isEmpty()) {
                this.externalOffers.addAll(offers);
            }
        }
    }

    public View showExternalOffer(Bee7ExternalOffer offer) {
        if (this.mGameWallView != null) {
            return this.mGameWallView.showExternalOfferDialog(offer);
        }
        return null;
    }

    public void externalOfferClicked(Bee7ExternalOffer offer) {
        if (this.mGameWallView != null) {
            this.mGameWallView.externalOfferClicked(offer);
        }
    }

    public int getNumberOfExternalOffersSlots() {
        if (this.mPublisher == null || !this.mPublisher.isEnabled()) {
            return -1;
        }
        return this.mPublisher.getAppOffersModel().getNumberOfExternalOffersSlots();
    }

    public String getExternalOffersPlacementId() {
        if (this.mPublisher == null || !this.mPublisher.isEnabled()) {
            return null;
        }
        return this.mPublisher.getAppOffersModel().getExternalOffersPlacementId();
    }

    public void setExternalOffersRefresh(ExternalOffersRefreshCallback callbackImpl) {
        this.externalOffersRefreshCallback = callbackImpl;
    }

    private void checkAndRefreshExternalOffers() {
        int cnt = getNumberOfExternalOffersSlots();
        String placementId = getExternalOffersPlacementId();
        if (cnt > 0) {
            if (isUseMediation() && this.manager != null && (this.manager instanceof Bee7GameWallManagerV3)) {
                ((Bee7GameWallManagerV3) this.manager).startLoadingNativeAd();
            } else if (this.externalOffersRefreshCallback != null && this.context != null && com.bee7.sdk.common.util.Utils.hasText(placementId)) {
                this.externalOffersRefreshCallback.refreshOffers(cnt, placementId);
            }
        }
    }

    private boolean isUseMediation() {
        if (!useMediation) {
            return false;
        }
        if (this.mPublisher != null && this.mPublisher.getAppOffersModel() != null && this.mPublisher.getAppOffersModel().getGameWallConfiguration() != null) {
            useMediation = this.mPublisher.getAppOffersModel().getGameWallConfiguration().isUseMediation();
        }
        return useMediation;
    }

    public void externalOfferWillClose() {
        if (this.mGameWallView != null && this.mGameWallView.isShown()) {
            updateExternalOffers(null);
            prepareOffers();
            this.mGameWallView.updatePrimaryOffer(this.primaryOffers);
        }
    }

    public void updateCustomNotifications(String notificationsJ) {
        this.customNotificationsJ = notificationsJ;
    }

    public void updatePromoConfiguration(String configurationJ) {
        if (this.mPublisher != null) {
            this.mPublisher.updatePromoConfiguration(configurationJ);
        }
    }

    public static void startAppOffer(final AppOffer appOffer, AppOfferWithResult appOfferWithResult, Context context, final Publisher mPublisher, Publisher.AppOfferStartOrigin origin, GameWallView.MinigameStartedListener _minigameStartedListener) {
        if (onOfferListener != null && appOffer.getState() == AppOffer.State.CONNECTED && !appOffer.isInnerApp()) {
            onOfferListener.onConnectedOfferClick(appOffer.getId());
        }
        if (appOffer.isInnerApp()) {
            if (_minigameStartedListener != null) {
                try {
                    minigameStartedListener = _minigameStartedListener;
                    minigameStartedListener.onMinigameStarted();
                } catch (Exception e) {
                    com.bee7.sdk.common.util.Logger.debug(TAG, e, "Failed to start inner app", new Object[0]);
                    return;
                }
            }
            minigameStarted = true;
            appOffer.updateLastPlayedTimestamp(context);
            appOffer.startInnerApp();
            return;
        }
        if (appOffer instanceof Bee7ExternalOffer) {
            try {
                Bee7ExternalOffer externalOffer = (Bee7ExternalOffer) appOffer;
                if (externalOffer.getOfferCallback() != null) {
                    externalOffer.getOfferCallback().onClick(externalOffer);
                    return;
                }
                return;
            } catch (Exception e2) {
                com.bee7.sdk.common.util.Logger.debug(TAG, e2, "Failed to start external offer", new Object[0]);
                return;
            }
        }
        if (appOfferWithResult != null) {
            appOfferWithResult.setClickOrigin(origin);
        }
        if (appOffer.getState() == AppOffer.State.CONNECTED) {
            appOffer.updateLastPlayedTimestamp(context);
        }
        if (appOffer.getState() != AppOffer.State.CONNECTED && !com.bee7.sdk.common.util.Utils.isOnline(context)) {
            showNoConnectionDialog(context);
            return;
        }
        com.bee7.sdk.common.util.Logger.debug(TAG, "startAppOffer(appOffer={0})", appOffer);
        final DialogRedirecting dialogRedirecting = new DialogRedirecting(context, appOffer, mPublisher.getAppOffersModel().getGameWallConfiguration().isTutorialEnabledRedirecting(), mPublisher.getAppOffersModel().getGameWallConfiguration().getRedirectingTimeout(), immersiveMode);
        dialogRedirecting.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bee7.gamewall.GameWallImpl.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "DialogRedirecting OnCancelListener", new Object[0]);
                mPublisher.cancelAppOffer();
            }
        });
        mPublisher.startAppOffer(appOffer, appOfferWithResult, new TaskFeedback<Void>() { // from class: com.bee7.gamewall.GameWallImpl.5
            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
                com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Opening app offer: " + appOffer.getId(), new Object[0]);
                try {
                    dialogRedirecting.show();
                } catch (Exception e3) {
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Canceled opening app offer: " + appOffer.getId(), new Object[0]);
                try {
                    dialogRedirecting.dismiss();
                } catch (Exception e3) {
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(Void result) {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(Void result) {
                com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Opened app offer: " + appOffer.getId(), new Object[0]);
                try {
                    dialogRedirecting.dismiss();
                } catch (Exception e3) {
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception e3) {
                com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Error opening app offer: {0} \n {1}", appOffer.getId(), e3.getMessage());
                try {
                    dialogRedirecting.dismiss();
                } catch (Exception e4) {
                }
            }
        }, System.currentTimeMillis());
    }

    public void tryClaim() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "tryClaim", new Object[0]);
        if (this.mPublisher.isEnabled()) {
            this.mPublisher.claimReward(this.mClaimData, new TaskFeedback<RewardCollection>() { // from class: com.bee7.gamewall.GameWallImpl.6
                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onStart() {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Claiming reward...", new Object[0]);
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onCancel() {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Canceled claiming", new Object[0]);
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onResults(RewardCollection result) {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "claimReward onResults {0}", result.toJson().toString());
                    for (Reward reward : result) {
                        if (GameWallImpl.this.addReward(reward)) {
                            GameWallImpl.this.addNotificationToQueue(reward);
                            if (GameWallImpl.this.manager != null) {
                                GameWallImpl.this.manager.onGiveReward(reward);
                            }
                        }
                    }
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onFinish(RewardCollection result) {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Number of rewards: " + result.size(), new Object[0]);
                }

                @Override // com.bee7.sdk.common.task.TaskFeedback
                public void onError(Exception e) {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "Error claiming: {0}", e.toString());
                }
            });
            this.mClaimData = null;
        }
    }

    public void checkForClaimData(Intent intent) {
        Uri data;
        if (intent != null && (data = safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(intent)) != null && Values.PUB.equals(data.getHost())) {
            this.mClaimData = data;
        }
    }

    public void show(Activity _activity) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "show()", new Object[0]);
        if (minigameStarted && mActivity != null && this.mGameWallView != null) {
            minigameStarted = false;
            if (minigameStartedListener != null) {
                minigameStartedListener.onMinigameEnded();
            }
            synchronized (this.innerAppsLock) {
                this.mGameWallView.updateInnerApps(this.innerApps);
            }
            if (isUseMediation() && this.manager != null && (this.manager instanceof Bee7GameWallManagerV3)) {
                prepareOffers();
                this.mGameWallView.updatePrimaryOffer(this.primaryOffers);
            }
            this.mGameWallView.setVisibility(0);
            markGameWallAsShown();
            this.mGameWallView.disableClickEvents = false;
            return;
        }
        mActivity = _activity;
        if (this.mGameWallView == null) {
            this.mGameWallView = (GameWallView) mActivity.getLayoutInflater().inflate(R.layout.gamewall_view, (ViewGroup) null);
            this.mGameWallView.setManager(this.manager);
            setHeader();
            this.mGameWallView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallImpl.7
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "onTouch", new Object[0]);
                    return true;
                }
            });
            this.mGameWallView.setRewardListener(this.rewardListener);
        }
        if (this.mGameWallView != null) {
            this.mGameWallView.disableClickEvents = true;
        }
        try {
            this.mGameWallView.init(this.mPublisher, this, immersiveMode, this, this.manager, this.dialogDebugInterface);
            this.mGameWallView.getGamesScrollView().fullScroll(33);
            ViewGroup.LayoutParams lp = new ViewGroup.LayoutParams(-1, -1);
            if (Build.VERSION.SDK_INT >= 11 && this.animate) {
                this.mGameWallView.setVisibility(4);
                mActivity.getWindow().addContentView(this.mGameWallView, lp);
                this.mGameWallView.post(new Runnable() { // from class: com.bee7.gamewall.GameWallImpl.8
                    @Override // java.lang.Runnable
                    public void run() {
                        Animation anim = AnimFactory.createSlideInFromBottom(GameWallImpl.this.mGameWallView);
                        anim.setDuration(550L);
                        anim.setInterpolator(new DecelerateInterpolator(3.0f));
                        anim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.gamewall.GameWallImpl.8.1
                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationStart(Animation animation) {
                                GameWallImpl.this.mGameWallView.setVisibility(0);
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationEnd(Animation animation) {
                                GameWallImpl.this.mGameWallView.viewShown();
                                GameWallImpl.this.checkForOffers();
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationRepeat(Animation animation) {
                            }
                        });
                        GameWallImpl.this.mGameWallView.startAnimation(anim);
                    }
                });
            } else {
                mActivity.getWindow().addContentView(this.mGameWallView, lp);
                this.mGameWallView.viewShown();
                checkForOffers();
            }
            markGameWallAsShown();
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(TAG, e, "{0}", e.getMessage());
        }
    }

    public void show(Dialog dialog) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "show()", new Object[0]);
        if (minigameStarted && mDialog != null && this.mGameWallView != null) {
            minigameStarted = false;
            mDialog.show();
            synchronized (this.innerAppsLock) {
                this.mGameWallView.updateInnerApps(this.innerApps);
            }
            if (isUseMediation() && this.manager != null && (this.manager instanceof Bee7GameWallManagerV3)) {
                prepareOffers();
                this.mGameWallView.updatePrimaryOffer(this.primaryOffers);
            }
            markGameWallAsShown();
            this.mGameWallView.disableClickEvents = false;
            return;
        }
        mDialog = dialog;
        if (immersiveMode && Build.VERSION.SDK_INT >= 19) {
            dialog.setCanceledOnTouchOutside(false);
            dialog.getWindow().setFlags(8, 8);
            dialog.getWindow().addFlags(131200);
            com.bee7.sdk.common.util.Utils.setImmersiveModeFlags(dialog.getWindow().getDecorView());
        }
        if (this.mGameWallView == null) {
            this.mGameWallView = (GameWallView) dialog.getLayoutInflater().inflate(R.layout.gamewall_view, (ViewGroup) null);
            this.mGameWallView.setManager(this.manager);
            setHeader();
            this.mGameWallView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.GameWallImpl.9
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    com.bee7.sdk.common.util.Logger.debug(GameWallImpl.TAG, "onTouch", new Object[0]);
                    return true;
                }
            });
            this.mGameWallView.setRewardListener(this.rewardListener);
        }
        try {
            this.mGameWallView.init(this.mPublisher, this, immersiveMode, this, this.manager, this.dialogDebugInterface);
            this.mGameWallView.getGamesScrollView().fullScroll(33);
            ViewGroup.LayoutParams lp = new ViewGroup.LayoutParams(-1, -1);
            try {
                dialog.getWindow().addContentView(this.mGameWallView, lp);
            } catch (Exception e) {
                com.bee7.sdk.common.util.Logger.debug(TAG, e, "{0}", e.getMessage());
            }
            checkForOffers();
            dialog.show();
            if (immersiveMode && Build.VERSION.SDK_INT >= 19) {
                dialog.getWindow().clearFlags(8);
            }
            markGameWallAsShown();
            this.mGameWallView.disableClickEvents = false;
        } catch (Exception e2) {
            com.bee7.sdk.common.util.Logger.debug(TAG, e2, "{0}", e2.getMessage());
        }
    }

    private void markGameWallAsShown() {
        this.mShown = true;
        this.mGameWallView.viewShown();
        this.mPublisher.onGameWallImpression();
        this.mPublisher.saveGameWallOpenTimestamp();
        if (this.manager != null) {
            this.manager.onVisibleChange(true, true);
        }
        resumeShowingOfRewardBanners();
        if (this.notificationQueue != null) {
            closeBannerNotification();
            this.notificationQueue.setGWVisibility(this.mShown);
        }
        this.mPublisher.updateCustomNotifications(this.customNotificationsJ, System.currentTimeMillis());
    }

    private void resumeShowingOfRewardBanners() {
        if (this.notificationQueue != null) {
            this.notificationQueue.setGWVisibility(this.mShown);
            this.notificationQueue.clearNonRewardBannersFromQueue();
            this.mGameWallView.postDelayed(new Runnable() { // from class: com.bee7.gamewall.GameWallImpl.11
                @Override // java.lang.Runnable
                public void run() {
                    GameWallImpl.this.notificationQueue.resumeNotificationShowingOnGameWall();
                }
            }, 500L);
        }
    }

    private void setHeader() {
        View headerView = null;
        if (this.bee7GameWallViewsInterface != null) {
            headerView = this.bee7GameWallViewsInterface.provideHeaderView(this.gamewallHeaderCallbackInterface);
            com.bee7.sdk.common.util.Logger.debug(TAG, "headerView provideHeaderView " + (headerView != null ? "not null" : "null"), new Object[0]);
        }
        if (headerView == null) {
            headerView = new GameWallHeader(this.context, this.gamewallHeaderCallbackInterface);
            com.bee7.sdk.common.util.Logger.debug(TAG, "headerView default header view", new Object[0]);
        }
        this.mGameWallView.setHeader(headerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean addReward(Reward reward) {
        return reward.getVirtualCurrencyAmount() > 0;
    }

    public boolean showReward(Reward reward, Activity activity) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "showReward", new Object[0]);
        if (reward.getVirtualCurrencyAmount() > 0) {
            this.mRewardQueue.setImmersiveMode(immersiveMode);
            if (this.mPublisher != null) {
                NotifyReward msg = new NotifyReward(this);
                msg.addMsg(getRewardAmountString(reward), getAppIcon(reward), this.context.getResources().getDrawable(R.drawable.bee7_icon_reward), getPublisherDrawable(), reward.isVideoReward(), reward.getPending());
                com.bee7.sdk.common.util.Logger.debug(TAG, "getCachedIconUrl: " + reward.getCachedIconUrl(), new Object[0]);
                com.bee7.sdk.common.util.Logger.debug(TAG, "getCachedVcIconUrl: " + reward.getCachedVcIconUrl(), new Object[0]);
                msg.queueOnStoppedQueue = true;
                this.mRewardQueue.addMessage(msg);
            }
            this.mRewardQueue.startProcessing(activity, immersiveMode);
            return true;
        }
        com.bee7.sdk.common.util.Logger.debug(TAG, "Reward with low VC amount: {0}", reward.toString());
        return false;
    }

    public Reward showFreeReward(Bee7InnerApp innerApp) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "showFreeReward", new Object[0]);
        if (innerApp.getAmount() > 0) {
            try {
                Reward rw = new Reward(innerApp.getAmount(), innerApp.getAmount(), "reward", "reward", null, "reward", null, "", null, null, "gc", null, null, false, 0L);
                DialogFreeReward dl = new DialogFreeReward(this.context, immersiveMode);
                dl.show(getRewardAmountString(rw), this.context.getResources().getDrawable(R.drawable.bee7_icon_reward));
                return rw;
            } catch (Exception e) {
                com.bee7.sdk.common.util.Logger.debug(TAG, e, "showFreeReward", new Object[0]);
            }
        }
        return null;
    }

    public boolean canShowReward(Reward reward, Activity activity) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "canShowReward: {0}", reward.toJson().toString());
        com.bee7.sdk.common.util.Logger.debug(TAG, "getCachedIconUrl: " + reward.getCachedIconUrl(), new Object[0]);
        com.bee7.sdk.common.util.Logger.debug(TAG, "getCachedVcIconUrl: " + reward.getCachedVcIconUrl(), new Object[0]);
        if (this.mPublisher != null && !reward.isVideoReward()) {
            PublisherConfiguration.BannerNotificationConfig bannerNotification = this.mPublisher.getBannerNotificationConfig();
            if (bannerNotification != null && bannerNotification.isEnabled() && this.notificationQueue != null) {
                return true;
            }
            com.bee7.sdk.common.util.Logger.debug(TAG, "Cant show notification banner; bannerNotification is null or bannerNotification is not disabled or notificationQueue is null", new Object[0]);
        } else {
            if (this.mPublisher == null) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "Cant show notification banner; mPublisher is null", new Object[0]);
            }
            if (reward.isVideoReward()) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "Cant show notification banner; reward.isVideoReward", new Object[0]);
            }
        }
        return false;
    }

    private String getRewardAmountString(Reward reward) {
        return String.format("%+,d", Integer.valueOf(reward.getVirtualCurrencyAmount()));
    }

    private Bitmap getAppIcon(Reward reward) {
        if (reward.isHidden()) {
            Bitmap bm = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.default_game_icon);
            return bm;
        }
        if (!reward.isVideoReward()) {
            byte[] ba = AssetsManager.getInstance().getCachedBitmap(this.context, reward.getIconUrl(getRewardIconUrlSize(this.context.getResources())));
            UnscaledBitmapLoader.ScreenDPI screenDPI = UnscaledBitmapLoader.ScreenDPI.parseDensity(this.context.getResources().getString(R.string.bee7_gamewallSourceIconDPI));
            Bitmap bm2 = AssetsManager.getInstance().makeBitmap(ba, this.context, screenDPI.getDensity());
            return bm2;
        }
        Bitmap bm3 = AssetsManager.getInstance().getVideoRewardBitmap(this.context);
        return bm3;
    }

    private Drawable getPublisherDrawable() {
        try {
            Drawable bitmapPublisherIcon = this.context.getPackageManager().getApplicationIcon(this.context.getApplicationInfo());
            return bitmapPublisherIcon;
        } catch (Exception e) {
            return null;
        }
    }

    public void onGameWallButtonImpression() {
        if (this.mPublisher != null && this.mPublisher.isEnabled()) {
            this.mPublisher.onGameWallButtonImpression();
        } else {
            this.mPendingGWBtnImpression = true;
        }
    }

    private static void showNoConnectionDialog(Context context) {
        new DialogNoInternet(context, immersiveMode).show();
    }

    public static AppOffer.IconUrlSize getAppOfIconUrlSize(Resources resources) {
        AppOffer.IconUrlSize iconUrlSize = AppOffer.IconUrlSize.SMALL;
        if (resources.getString(R.string.bee7_gamewallIconSize).equalsIgnoreCase("large")) {
            AppOffer.IconUrlSize iconUrlSize2 = AppOffer.IconUrlSize.LARGE;
            return iconUrlSize2;
        }
        return iconUrlSize;
    }

    public static Reward.IconUrlSize getRewardIconUrlSize(Resources resources) {
        Reward.IconUrlSize iconUrlSize = Reward.IconUrlSize.SMALL;
        if (resources.getString(R.string.bee7_gamewallIconSize).equalsIgnoreCase("large")) {
            Reward.IconUrlSize iconUrlSize2 = Reward.IconUrlSize.LARGE;
            return iconUrlSize2;
        }
        return iconUrlSize;
    }

    public void resume() {
        this.mPublisher.resume();
        if (this.fullScreenVideoWatchedReward != null && this.manager != null) {
            this.manager.onGiveReward(this.fullScreenVideoWatchedReward);
            this.fullScreenVideoWatchedReward = null;
        }
        if (this.mShown) {
            this.mPublisher.onGameWallImpression();
            this.mPublisher.saveGameWallOpenTimestamp();
        }
        tryClaim();
        if (this.mGameWallView != null && this.mShown) {
            this.mGameWallView.onResume();
            if ((this.mGameWallView.findViewWithVideoView() == null && this.mGameWallView.getVideoDialog() == null) || (this.mGameWallView.getVideoDialog() != null && !this.mGameWallView.getVideoDialog().isShowing())) {
                checkForOffers();
            }
        }
        saveAppStartAndTriggerNotifications();
    }

    public void pause() {
        if (this.mShown) {
            this.mPublisher.saveGameWallCloseTimestamp();
        }
        this.mPublisher.pause();
        if (this.mGameWallView != null && this.mShown) {
            this.mGameWallView.onPause();
        }
    }

    public void destroy() {
        this.mPublisher.stop();
        closeBannerNotification();
        if (this.mGameWallView != null && this.mShown) {
            this.mGameWallView.onDestroy();
        }
    }

    public void updateView() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "updateView()", new Object[0]);
        if (this.mShown) {
            checkForOffers();
        }
    }

    public void hideMinigameLoadingDialog() {
        if (minigameStarted && this.mGameWallView != null) {
            if (minigameStartedListener != null) {
                minigameStartedListener.onMinigameEnded();
            }
            this.mGameWallView.disableClickEvents = false;
        }
        if (this.manager != null) {
            this.manager.onVisibleChange(false, true);
        }
        synchronized (GameWallView.lastClickSync) {
            GameWallView.lastClickTimestamp = 0L;
        }
    }

    public void hide() {
        if (this.mGameWallView != null) {
            this.mGameWallView.disableClickEvents = true;
            this.mGameWallView.removeAllCallbacks();
            this.mGameWallView.closeExternalOffer();
            checkAndRefreshExternalOffers();
        }
        try {
            this.mShown = false;
            if (this.notificationQueue != null) {
                this.notificationQueue.setGWVisibility(this.mShown);
            }
            if (mActivity != null) {
                if (this.mPublisher != null) {
                    this.mPublisher.onGameWallCloseImpression();
                }
                if (minigameStarted && this.mGameWallView != null) {
                    this.mGameWallView.setVisibility(8);
                    if (minigameStartedListener != null) {
                        minigameStartedListener.onMinigameEnded();
                    }
                } else {
                    minigameStartedListener = null;
                    if (this.mGameWallView != null && this.mGameWallView.getParent() != null) {
                        ViewGroup rootView = (ViewGroup) this.mGameWallView.getParent();
                        if (this.mGameWallView.getVideoDialog() != null && this.mGameWallView.getVideoDialog().isShowing()) {
                            this.mGameWallView.getVideoDialog().hide(true);
                        }
                        for (int i = 0; i < rootView.getChildCount(); i++) {
                            if (rootView.getChildAt(i).getId() == this.mGameWallView.getId()) {
                                if (Build.VERSION.SDK_INT >= 11 && this.animate) {
                                    this.mGameWallView.post(new Runnable() { // from class: com.bee7.gamewall.GameWallImpl.12
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Animation anim = AnimFactory.createSlideOutFromTop(GameWallImpl.this.mGameWallView);
                                            anim.setDuration(550L);
                                            anim.setInterpolator(new AccelerateInterpolator(3.0f));
                                            anim.setAnimationListener(new Animation.AnimationListener() { // from class: com.bee7.gamewall.GameWallImpl.12.1
                                                @Override // android.view.animation.Animation.AnimationListener
                                                public void onAnimationStart(Animation animation) {
                                                }

                                                @Override // android.view.animation.Animation.AnimationListener
                                                public void onAnimationEnd(Animation animation) {
                                                    if (GameWallImpl.this.mGameWallView != null && GameWallImpl.this.mGameWallView.getParent() != null) {
                                                        ((ViewGroup) GameWallImpl.this.mGameWallView.getParent()).removeView(GameWallImpl.this.mGameWallView);
                                                    }
                                                }

                                                @Override // android.view.animation.Animation.AnimationListener
                                                public void onAnimationRepeat(Animation animation) {
                                                }
                                            });
                                            GameWallImpl.this.mGameWallView.startAnimation(anim);
                                        }
                                    });
                                } else if (this.mGameWallView != null && this.mGameWallView.getParent() != null) {
                                    ((ViewGroup) this.mGameWallView.getParent()).removeView(this.mGameWallView);
                                }
                                if (mDialog != null) {
                                    mDialog.dismiss();
                                }
                            }
                        }
                    }
                    mActivity = null;
                    if (this.mGameWallView != null) {
                        this.mGameWallView.cleanup();
                    }
                    this.mGameWallView = null;
                }
                if (this.manager != null) {
                    this.manager.onVisibleChange(false, true);
                }
                if (this.mPublisher != null) {
                    this.mPublisher.saveGameWallCloseTimestamp();
                }
            } else if (mDialog != null) {
                if (this.mPublisher != null) {
                    this.mPublisher.onGameWallCloseImpression();
                }
                if (minigameStarted && mDialog != null) {
                    mDialog.dismiss();
                } else {
                    minigameStartedListener = null;
                    if (this.mGameWallView != null && this.mGameWallView.getParent() != null) {
                        ViewGroup rootView2 = (ViewGroup) this.mGameWallView.getParent();
                        if (this.mGameWallView.getVideoDialog() != null && this.mGameWallView.getVideoDialog().isShowing()) {
                            this.mGameWallView.getVideoDialog().hide(true);
                        }
                        for (int i2 = 0; i2 < rootView2.getChildCount(); i2++) {
                            if (rootView2.getChildAt(i2).getId() == this.mGameWallView.getId()) {
                                if (this.mGameWallView != null && this.mGameWallView.getParent() != null) {
                                    ((ViewGroup) this.mGameWallView.getParent()).removeView(this.mGameWallView);
                                }
                                if (mDialog != null) {
                                    mDialog.dismiss();
                                }
                            }
                        }
                    }
                    if (this.mGameWallView != null) {
                        this.mGameWallView.cleanup();
                    }
                    this.mGameWallView = null;
                    mDialog = null;
                }
                if (this.manager != null) {
                    this.manager.onVisibleChange(false, true);
                }
                if (this.mPublisher != null) {
                    this.mPublisher.saveGameWallCloseTimestamp();
                }
            }
        } catch (Exception e) {
            com.bee7.sdk.common.util.Logger.debug(TAG, e, "hide failed {0}", e.getMessage());
        }
        synchronized (GameWallView.lastClickSync) {
            GameWallView.lastClickTimestamp = 0L;
        }
    }

    public boolean onBackPressed() {
        boolean consume = this.mShown;
        synchronized (GameWallView.lastClickSync) {
            if (SystemClock.elapsedRealtime() - GameWallView.lastClickTimestamp >= 500) {
                GameWallView.lastClickTimestamp = SystemClock.elapsedRealtime();
                if (this.mShown && this.mGameWallView.isVideoWithRewardPlaying() && !this.mGameWallView.isVideoCloseNoticeShowing()) {
                    this.mGameWallView.closeVideo(true);
                } else if (!this.mShown || this.mGameWallView.findViewWithVideoView() == null || !this.mGameWallView.closeVideo(true)) {
                    if (this.mShown && this.mGameWallView.getVideoDialog() != null && this.mGameWallView.getVideoDialog().isShowing()) {
                        this.mGameWallView.getVideoDialog().hide(false);
                    } else if (this.mShown) {
                        if (this.manager == null || this.manager.onGameWallWillClose()) {
                            hide();
                        } else {
                            GameWallView.lastClickTimestamp += RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS;
                            if (this.mGameWallView != null) {
                                this.mGameWallView.disableClickEvents = true;
                            }
                        }
                    }
                }
            }
        }
        return consume;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModelListener
    public void onAppOffersChange(AppOffersModelEvent event) {
        boolean enabled = false;
        com.bee7.sdk.common.util.Logger.debug(TAG, "onAppOffersChange() ", new Object[0]);
        if (this.manager != null) {
            if (this.mPublisher != null && this.mPublisher.isEnabled()) {
                enabled = true;
            }
            this.manager.onAvailableChange(isAvailable(enabled));
        }
        checkAndRefreshExternalOffers();
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModelListener
    public void onAppOffersRewardActive() {
        synchronized (this.innerAppsLock) {
            boolean update = this.firstInnerApp == null;
            if (update) {
                AppOffersModel appOffersModel = this.mPublisher.getAppOffersModel();
                if (appOffersModel.isRewardIconEnabled()) {
                    prepareRewardIcon();
                    if (this.rewardListener != null) {
                        this.rewardListener.onRewardActive((Bee7InnerApp) this.firstInnerApp);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAvailable(boolean enabled) {
        if (this.innerApps != null && this.innerApps.size() > 0) {
            return true;
        }
        if (this.externalOffers != null && this.externalOffers.size() > 0) {
            return true;
        }
        if (!enabled || this.mPublisher.getAppOffersModel().getCurrentOrderedAppOffers(AppOffersModel.AppOffersState.CONNECTED_AND_PENDING_INSTALL).size() <= 0) {
            return enabled && this.mPublisher.getAppOffersModel().hasAnyAppOffers() && this.mPublisher.getAppOffersModel().getGameWallConfiguration().getLayoutMap().size() > 0;
        }
        return true;
    }

    public void checkForOffers() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "checkForOffers()", new Object[0]);
        prepareOffers();
        prepareLayout();
    }

    private void prepareOffers() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "prepareOffers", new Object[0]);
        AppOffersModel appOffersModel = this.mPublisher.getAppOffersModel();
        appOffersModel.checkOffersState();
        this.primaryOffers = appOffersModel.getCurrentOrderedAppOffers(AppOffersModel.AppOffersState.NOT_CONNECTED_AND_PENDING_INSTALL);
        this.appsInstalled = appOffersModel.getCurrentOrderedAppOffers(AppOffersModel.AppOffersState.CONNECTED_ONLY);
        synchronized (this.innerAppsLock) {
            if (this.innerApps != null) {
                if (this.appsInstalled == null || this.appsInstalled.isEmpty()) {
                    this.appsInstalled = new ArrayList();
                }
                if (appOffersModel.isRewardIconEnabled()) {
                    prepareRewardIcon();
                }
                boolean showFirst = appOffersModel.isShowInnerAppsFirst() == null && this.context.getPackageName().startsWith("com.outfit7.mytalkinghank");
                boolean showFirst2 = showFirst | (appOffersModel.isShowInnerAppsFirst() != null && appOffersModel.isShowInnerAppsFirst().booleanValue());
                for (AppOffer offer : this.innerApps) {
                    if ((offer instanceof Bee7InnerApp) && ((Bee7InnerApp) offer).isVault()) {
                        this.firstInnerApp = offer;
                        break;
                    }
                }
                if (this.firstInnerApp != null) {
                    this.innerApps.remove(this.firstInnerApp);
                }
                if (!this.innerApps.isEmpty()) {
                    if (showFirst2) {
                        this.appsInstalled.addAll(0, this.innerApps);
                    } else {
                        this.appsInstalled.addAll(this.innerApps);
                    }
                }
            }
        }
        synchronized (this.externalOffersLock) {
            if (!this.externalOffers.isEmpty()) {
                if (this.primaryOffers == null) {
                    this.primaryOffers = new ArrayList();
                }
                this.externalOffers = filterOutDuplicateOffers(this.externalOffers, this.primaryOffers);
                this.primaryOffers = fillBySlotPlan(this.externalOffers, this.primaryOffers);
            }
        }
        if (appOffersModel.isVideoUnitMode()) {
            this.listOffers = filterListOffers(this.primaryOffers);
            this.primaryOffers = filterPrimaryOffers(this.primaryOffers);
        }
    }

    private void prepareLayout() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "prepareLayout()", new Object[0]);
        AppOffersModel appOffersModel = this.mPublisher.getAppOffersModel();
        Map<GameWallConfiguration.LayoutType, List<GameWallConfiguration.UnitType>> layoutTypeListMap = appOffersModel.getLayoutUnitTypeMap();
        if (appOffersModel.isVideoUnitMode()) {
            this.mGameWallView.updateGameWallView(this.primaryOffers, this.listOffers, this.appsInstalled, layoutTypeListMap, this.firstInnerApp);
        } else {
            this.mGameWallView.updateGameWallView(this.primaryOffers, this.appsInstalled, layoutTypeListMap, this.firstInnerApp);
        }
    }

    private List<AppOffer> filterPrimaryOffers(List<AppOffer> notInstalled) {
        if (notInstalled == null || notInstalled.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<AppOffer> res = new ArrayList<>(notInstalled.size());
        ArrayList<AppOffer> resCP = new ArrayList<>(notInstalled.size());
        for (AppOffer offer : notInstalled) {
            if (offer.getOfferType() == FrequencyCappingConfiguration.OfferType.EXTERNAL) {
                res.add(offer);
            } else if (offer.getVideoUrl() != null && !offer.getVideoUrl().isEmpty()) {
                if (this.sharedPreferencesRewardsHelper != null) {
                    if (!this.sharedPreferencesRewardsHelper.hasBeenRewardAlreadyGiven(offer.getId(), offer.getCampaignId())) {
                        if (offer.getOfferType() == FrequencyCappingConfiguration.OfferType.CROSS_PROMO) {
                            resCP.add(offer);
                        } else {
                            res.add(offer);
                        }
                    }
                } else if (offer.getOfferType() == FrequencyCappingConfiguration.OfferType.CROSS_PROMO) {
                    resCP.add(offer);
                } else {
                    res.add(offer);
                }
            }
        }
        if (!resCP.isEmpty()) {
            res.addAll(resCP);
            return res;
        }
        return res;
    }

    private List<AppOffer> filterListOffers(List<AppOffer> notInstalled) {
        if (notInstalled == null || notInstalled.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<AppOffer> res = new ArrayList<>(notInstalled.size());
        for (AppOffer offer : notInstalled) {
            if (offer.getOfferType() == FrequencyCappingConfiguration.OfferType.CROSS_PROMO) {
                res.add(offer);
            }
        }
        if (this.mPublisher.getAppOffersModel().isListOtherOffers()) {
            for (AppOffer offer2 : notInstalled) {
                if (offer2.getOfferType() == FrequencyCappingConfiguration.OfferType.REGULAR) {
                    res.add(offer2);
                }
            }
            return res;
        }
        return res;
    }

    private List<AppOffer> filterOutDuplicateOffers(List<AppOffer> externalOffers, List<AppOffer> offers) {
        if (!offers.isEmpty()) {
            ArrayList<AppOffer> res = new ArrayList<>(externalOffers.size());
            for (AppOffer externalOffer : externalOffers) {
                boolean duplicate = false;
                for (AppOffer offer : offers) {
                    if (offer.getId().equals(externalOffer.getId())) {
                        com.bee7.sdk.common.util.Logger.debug(TAG, "Excluding external offer for id: {0}", offer.getId());
                        duplicate = true;
                        break;
                    }
                    String externalName = externalOffer.getLocalizedName();
                    String externalName2 = externalName.substring(0, Math.min(externalName.length(), 20)).toLowerCase();
                    String offerName = offer.getLocalizedName();
                    String offerName2 = offerName.substring(0, Math.min(offerName.length(), 20)).toLowerCase();
                    if (externalName2.equals(offerName2)) {
                        com.bee7.sdk.common.util.Logger.debug(TAG, "Excluding external offer for name: {0}", offerName2);
                        duplicate = true;
                        break;
                    }
                }
                if (!duplicate) {
                    res.add(externalOffer);
                }
            }
            return res;
        }
        return externalOffers;
    }

    private List<AppOffer> fillBySlotPlan(List<AppOffer> externalOffers, List<AppOffer> offers) {
        ArrayList<AppOffer> res = new ArrayList<>(externalOffers.size());
        AppOffersModel appOffersModel = this.mPublisher.getAppOffersModel();
        if (appOffersModel.getGameWallConfiguration() != null && appOffersModel.getGameWallConfiguration().getSlotPlan() != null) {
            List<FrequencyCappingConfiguration.OfferType> slotPLan = appOffersModel.getGameWallConfiguration().getSlotPlan();
            if (!slotPLan.isEmpty()) {
                int offersIdx = 0;
                int eternalOffersIdx = 0;
                for (FrequencyCappingConfiguration.OfferType offerType : slotPLan) {
                    if (offerType == FrequencyCappingConfiguration.OfferType.EXTERNAL) {
                        if (externalOffers.size() > eternalOffersIdx) {
                            res.add(externalOffers.get(eternalOffersIdx));
                            com.bee7.sdk.common.util.Logger.debug(TAG, "Added external offer {0} {1}", Integer.valueOf(eternalOffersIdx), Integer.valueOf(res.size()));
                            eternalOffersIdx++;
                        }
                    } else if (offers.size() > offersIdx) {
                        res.add(offers.get(offersIdx));
                        offersIdx++;
                    }
                }
                while (offers.size() > offersIdx) {
                    res.add(offers.get(offersIdx));
                    offersIdx++;
                }
                return res;
            }
            return offers;
        }
        return offers;
    }

    @Override // com.bee7.gamewall.NotifyReward.DisplayedChangeListener
    public void onDisplayedChange(boolean displayed) {
        if (!this.mShown && this.manager != null) {
            this.manager.onVisibleChange(displayed, false);
        }
    }

    public Bitmap getAppOfferIcon(String appId) {
        AppOffer offer;
        AppOffer.IconUrlSize iconSize;
        URL iconUrl;
        byte[] ba;
        if (this.mPublisher == null || !this.mPublisher.isEnabled() || !this.mPublisher.getAppOffersModel().hasAnyAppOffers() || (offer = this.mPublisher.getAppOffersModel().getCurrentAppOffer(appId)) == null || (iconUrl = offer.getIconUrl((iconSize = getAppOfIconUrlSize(this.context.getResources())))) == null || (ba = AssetsManager.getInstance().getCachedBitmap(this.context, iconUrl)) == null) {
            return null;
        }
        UnscaledBitmapLoader.ScreenDPI screenDPI = UnscaledBitmapLoader.ScreenDPI.parseDensity(this.context.getResources().getString(R.string.bee7_gamewallSourceIconDPI));
        Bitmap bm = AssetsManager.getInstance().makeBitmap(ba, this.context, screenDPI.getDensity());
        if (bm != null) {
            try {
                if (offer.getOfferType() == FrequencyCappingConfiguration.OfferType.CROSS_PROMO && iconSize == AppOffer.IconUrlSize.SMALL) {
                    float r = this.context.getResources().getDisplayMetrics().densityDpi / screenDPI.getDensity();
                    return Bitmap.createScaledBitmap(bm, (int) (120.0f * r), (int) (120.0f * r), true);
                }
                return bm;
            } catch (Throwable th) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "Failed to rescale icon", new Object[0]);
                return bm;
            }
        }
        return bm;
    }

    public Bitmap getAppOfferIcon(Reward reward) {
        if (reward == null) {
            return null;
        }
        if (reward.isVideoReward()) {
            return AssetsManager.getInstance().getVideoRewardBitmap(this.context);
        }
        return getAppOfferIcon(reward.getAppId());
    }

    @Override // com.bee7.gamewall.interfaces.OnVideoRewardGeneratedListener
    public void onVideoRewardGenerated(AppOffer appOffer) {
        com.bee7.sdk.common.util.Logger.debug("GameWallImpl", "onVideoRewardGenerated " + appOffer.getLocalizedName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + appOffer.getId(), new Object[0]);
        if ((this.sharedPreferencesRewardsHelper != null && !this.sharedPreferencesRewardsHelper.hasBeenRewardAlreadyGiven(appOffer.getId(), appOffer.getCampaignId())) || (this.sharedPreferencesRewardsHelper != null && com.bee7.sdk.common.util.Utils.isDevBackendEnabled(this.context))) {
            Reward reward = this.mPublisher.generateVideoReward(appOffer);
            if (this.manager != null && reward != null) {
                this.sharedPreferencesRewardsHelper.saveGivenRewardKey(appOffer.getId(), appOffer.getCampaignId());
                if (addReward(reward)) {
                    addNotificationToQueue(reward);
                    this.manager.onGiveReward(reward);
                }
            }
        }
        if (this.mGameWallView != null) {
            this.mGameWallView.updateGameWallUnit(appOffer);
        }
    }

    public void setOnOfferListener(OnOfferListener _onOfferListener) {
        onOfferListener = _onOfferListener;
        this.mPublisher.setOnOfferListener(_onOfferListener);
    }

    public void setBee7GameWallViewsInterface(Bee7GameWallViewsInterface bee7GameWallViewsInterface) {
        this.bee7GameWallViewsInterface = bee7GameWallViewsInterface;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public Reward showBannerNotification(View anchorView, BannerNotificationPosition bannerNotificationPosition) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "showBannerNotification", new Object[0]);
        if (this.notificationQueue != null && !this.notificationQueue.isEmpty()) {
            return this.notificationQueue.startProcessing(this.context, anchorView, bannerNotificationPosition, (Bee7GameWallManagerV2) this.manager, this.mGameWallView);
        }
        if (this.manager != null && (this.manager instanceof Bee7GameWallManagerV2)) {
            ((Bee7GameWallManagerV2) this.manager).onBannerNotificationVisibilityChanged(false);
        }
        return null;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public boolean isBannerNotificationShown() {
        if (this.notificationQueue != null) {
            return this.notificationQueue.isBannerNotificationShown();
        }
        return false;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public void closeBannerNotification() {
        if (this.notificationQueue != null) {
            this.notificationQueue.closeBannerNotification();
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public void setVirtualCurrencyState(boolean lowCurrency) {
        if (this.notificationQueue != null) {
            this.notificationQueue.setVirtualCurrencyState(lowCurrency);
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7BannerNotificationInterface
    public void toggleNotificationShowing(boolean enableNotifications) {
        if (this.notificationQueue != null) {
            this.notificationQueue.toggleNotificationShowing(enableNotifications);
        }
    }

    public boolean saveAppStartTimestamp() {
        if (this.mPublisher != null) {
            return this.mPublisher.saveAppStartTimestamp();
        }
        return false;
    }

    public void saveAppCloseTimestamp() {
        if (this.mPublisher != null) {
            this.mPublisher.saveAppCLoseTimestamp();
        }
    }

    @Override // com.bee7.gamewall.interfaces.BannerNotificationGameWallInterface
    public void toggleNotificationShowingOnGameWall(boolean notificationShowing) {
        if (this.notificationQueue != null) {
            this.notificationQueue.toggleNotificationShowingOnGameWall(notificationShowing);
        }
    }

    public void toggleRemindersSound(boolean enabled) {
        ReengageNotificationManager.getIt().setRemindersSoundEnabled(this.context, enabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addNotificationToQueue(Reward reward) {
        if (this.mPublisher != null && !reward.isVideoReward()) {
            PublisherConfiguration.BannerNotificationConfig bannerNotification = this.mPublisher.getBannerNotificationConfig();
            if (bannerNotification != null && bannerNotification.isEnabled() && this.notificationQueue != null) {
                this.notificationQueue.addRewardNotificationBannerToQueue(getRewardAmountString(reward), getAppIcon(reward), getPublisherDrawable(), reward);
            } else {
                com.bee7.sdk.common.util.Logger.debug(TAG, "Cant show notification banner; bannerNotification is null or bannerNotification is not disabled or notificationQueue is null", new Object[0]);
            }
        }
    }

    public void showDebugTools() {
        if (com.bee7.sdk.common.util.Utils.isDevBackendEnabled(this.context)) {
            ExternalDebugToolsDialog toolsDialog = new ExternalDebugToolsDialog(this.context, this.mPublisher);
            toolsDialog.setTitle("Bee7 Debug tools");
            toolsDialog.show();
        }
    }

    public void setRewardListener(OnRewardIconListener rewardListener) {
        this.rewardListener = rewardListener;
    }

    public boolean startingMinigame() {
        return minigameStarted;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepareRewardIcon() {
        AppOffersModel appOffersModel = this.mPublisher.getAppOffersModel();
        Bee7InnerApp reward = null;
        for (AppOffer offer : this.innerApps) {
            if ((offer instanceof Bee7InnerApp) && ((Bee7InnerApp) offer).isReward()) {
                reward = (Bee7InnerApp) offer;
                break;
            }
        }
        if (this.firstInnerApp != null && (this.firstInnerApp instanceof Bee7InnerApp) && ((Bee7InnerApp) this.firstInnerApp).isReward()) {
            reward = (Bee7InnerApp) this.firstInnerApp;
        }
        if (reward == null) {
            reward = Bee7InnerAppImpl.create("reward", this.context, "reward", appOffersModel.getRewardInterval(), true, true, appOffersModel.getRewardAmount(), new Callable<Void>() { // from class: com.bee7.gamewall.GameWallImpl.14
                @Override // java.util.concurrent.Callable
                public Void call() throws Exception {
                    GameWallImpl.this.prepareRewardIcon();
                    if (GameWallImpl.this.rewardListener != null) {
                        GameWallImpl.this.rewardListener.onRewardActive((Bee7InnerApp) GameWallImpl.this.firstInnerApp);
                        return null;
                    }
                    return null;
                }
            });
        } else {
            reward.checkAndSetActive(this.context);
        }
        this.firstInnerApp = reward;
    }
}
