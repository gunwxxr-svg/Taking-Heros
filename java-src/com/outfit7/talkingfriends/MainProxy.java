package com.outfit7.talkingfriends;

import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v4.app.ActivityCompat;
import android.support.v7.app.AppCompatActivity;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import com.android.debug.hv.ViewServer;
import com.my.target.common.NavigationType;
import com.outfit7.ads.O7Ads;
import com.outfit7.ads.events.DefaultEventLogger;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.engine.Engine;
import com.outfit7.engine.Recorder;
import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.engine.animation.BitmapProxy;
import com.outfit7.engine.sound.Listener;
import com.outfit7.engine.sound.WavSound;
import com.outfit7.engine.soundProcessing.SoundProcessing;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.grid.GridSoftViewHelper;
import com.outfit7.funnetworks.o7interstitial.O7InterstitialViewHelper;
import com.outfit7.funnetworks.push.O7FirebaseMessagingService;
import com.outfit7.funnetworks.push.PushHandler;
import com.outfit7.funnetworks.tracker.EventTracker;
import com.outfit7.funnetworks.tracker.EventTrackerProvider;
import com.outfit7.funnetworks.ui.SoftViewHelper;
import com.outfit7.funnetworks.ui.videogallery.VideoGallery;
import com.outfit7.funnetworks.ui.videogallery.VideoGalleryCallback;
import com.outfit7.funnetworks.util.AdvertisingIdUtils;
import com.outfit7.funnetworks.util.Connectivity;
import com.outfit7.funnetworks.util.HandlerFactory;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.funnetworks.util.agegate.AgeGateUtil;
import com.outfit7.gamelogic.State;
import com.outfit7.gamelogic.StateManager;
import com.outfit7.promo.news.NewsContext;
import com.outfit7.promo.news.NewsCreativeHandler;
import com.outfit7.promo.news.NewsInteraction;
import com.outfit7.promo.news.NewsManager;
import com.outfit7.promo.news.NewsPlugin;
import com.outfit7.promo.news.OnNewsController;
import com.outfit7.promo.news.OnNewsPluginController;
import com.outfit7.promo.news.manual.ManualNewsManager;
import com.outfit7.promo.news.ui.PromoGridButtonController;
import com.outfit7.superstars.SuperstarDetector;
import com.outfit7.superstars.SuperstarsSoundGenerator;
import com.outfit7.talkingfriends.ad.AdInterfaces;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.outfit7.talkingfriends.ad.postitial.O7Postitial;
import com.outfit7.talkingfriends.ad.postitial.PostitialCallback;
import com.outfit7.talkingfriends.addon.AddOnManager;
import com.outfit7.talkingfriends.animations.AddOnLessAnimation;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.clips.ClipManager;
import com.outfit7.talkingfriends.clips.ClipProvider;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.gui.ActivityWithBackground;
import com.outfit7.talkingfriends.gui.view.PromoViewHelper;
import com.outfit7.talkingfriends.gui.view.agegate.AgeGateState;
import com.outfit7.talkingfriends.gui.view.infowebview.InfoWebActions;
import com.outfit7.talkingfriends.gui.view.infowebview.InfoWebViewHelper;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView;
import com.outfit7.talkingfriends.iap.IapPackManager;
import com.outfit7.talkingfriends.net.AddOnDownloader;
import com.outfit7.talkingfriends.offers.OfferProvider;
import com.outfit7.talkingfriends.offers.Offers;
import com.outfit7.talkingfriends.offers.OffersCallback;
import com.outfit7.talkingfriends.vca.VcaManager;
import com.outfit7.util.MessageQueue;
import com.outfit7.util.NotifyMessage;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class MainProxy extends AppCompatActivity implements ActivityWithBackground, BaseAdManager.AdManagerCallback, OffersCallback, PostitialCallback, AgeGateState.AgeGateCallback, AdInterfaces.FloaterListener, NotifyMessage.DisplayProvider, ActivityCompat.OnRequestPermissionsResultCallback, OnNewsController, OnNewsPluginController, EventTrackerProvider, EventListener {
    public static final int MICROPHONE_PERMISSION_REQUEST = 194;
    private static final String PREF_APP_STARTED_COUNT = "appStartedCount";
    public static final int STORAGE_PERMISSION_REQUEST = 195;
    private static Handler execHandler;
    private static int instanceCount;
    public static boolean shouldUseShortSide;
    protected static boolean useOnlyAuxAnims;
    protected int adDelay;
    protected AdManager adManager;
    protected AddOnManager addOnManager;
    private int adsRunning;
    private int adsShown;
    private boolean askedForMicrophonePermission;
    protected Map<String, List<String>> assetList;
    protected Bitmap backgroundBitmap;
    public float centredScaledRatio;
    protected ClipManager clipManager;
    protected int currCanvasHeight;
    protected int currCanvasWidth;
    protected CommonDialogManager dialogManager;
    protected EventTracker eventTracker;
    public float fixedRatio;
    public Matrix fixedScalingMatrix;
    protected boolean forceSSPing;
    protected GridSoftViewHelper gridViewHelper;
    public int heightOverride;
    public int heightOverrideAddOnDelta;
    public int heightOverrideDelta;
    protected IapPackManager iapPackManager;
    public float imgHeight;
    public float imgRatio;
    public float imgWidth;
    protected Integer includeGridRid;
    protected Integer includeInfoRid;
    protected Integer includeInterstitialRid;
    protected Integer includeNewsHtmlRid;
    protected Integer includeNewsRid;
    protected Integer includeRecorderMenuRid;
    protected Integer includeVideoSharingGalleryRid;
    private InfoWebViewHelper infoWebViewHelper;
    private int instanceNumber;
    protected Interstitial interstitial;
    private boolean isAutoNewsReady;
    private boolean isBackgroundVisible;
    public float leftMarginDelta;
    public FrameLayout mBannerView;
    public O7AdsManager mO7adsManager;
    public DisplayMetrics metrics;
    private int nAdsDisabled;
    protected int nInterstitialShown;
    private int nMenuDisabled;
    protected int nPostitialRetrieved;
    protected int nPremiumShown;
    private int nStart;
    private NewsPlugin newsPlugin;
    private O7FirebaseMessagingService o7FirebaseMessagingService;
    protected O7InterstitialViewHelper o7InterstitialViewHelper;
    public float origHeight;
    public Matrix origScalingMatrix;
    public float origVsFixedRatio;
    public float origWidth;
    protected PromoViewHelper promo;
    protected PromoGridButtonController promoGridButtonController;
    protected PurchaseManager purchaseManager;
    protected RecorderMenuView recorderMenuView;
    public float scaleFactor;
    public float scaledRatio;
    public Matrix scalingMatrix;
    protected SoftViewHelper shownSoftView;
    private ViewGroup softViewPlaceholder;
    private CountDownLatch ssLatch;
    public float staticRatio;
    public Matrix staticScalingMatrix;
    public float topMarginDelta;
    private Handler uiHandler;
    public float unNormalisedLeftMarginDelta;
    public float unNormalisedTopMarginDelta;
    protected VcaManager vcaManager;
    private VideoGallery videoGallery;
    protected VideoSharingGalleryView videoSharingGalleryView;
    protected W3iSessionManager w3iSessionManager;
    static final String TAG = MainProxy.class.getName();
    public static MessageQueue messageQueue = new MessageQueue();
    protected static boolean downloadAssets = true;
    private final EventBus eventBus = EventBus.getInstance();

    @Deprecated
    protected LinkedList<ViewHandler> viewHandlers = new LinkedList<>();
    public float fixedWidth = 320.0f;
    public float fixedHeight = 480.0f;
    protected boolean paused = true;
    protected boolean appSoftPaused = false;
    protected boolean started = false;
    protected boolean landscape = false;
    private final LinkedList<ViewGroup> viewContainers = new LinkedList<>();
    VideoGalleryCallback videoGalleryCallback = new VideoGalleryCallback() { // from class: com.outfit7.talkingfriends.MainProxy.1
        @Override // com.outfit7.funnetworks.ui.videogallery.VideoGalleryCallback
        public void onVideoGalleryStart() {
            Util.postOnMainThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.1.1
                @Override // java.lang.Runnable
                public void run() {
                    MainProxy.this.hideAds();
                    MainProxy.this.softPause();
                }
            });
        }

        @Override // com.outfit7.funnetworks.ui.videogallery.VideoGalleryCallback
        public void onVideoGalleryFinish() {
            Util.postOnMainThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.1.2
                @Override // java.lang.Runnable
                public void run() {
                    MainProxy.this.showAds();
                    MainProxy.this.softResume();
                }
            });
        }
    };
    private List<ActivityCompat.OnRequestPermissionsResultCallback> onRequestPermissionsResultListener = new LinkedList();
    private volatile boolean hideAdsNextResume = false;
    private volatile boolean newsOpened = false;
    protected boolean ssDetectDisabled = true;
    protected boolean shouldStartListening = true;
    protected boolean shouldAcquireMicrophone = true;
    private List<Runnable> onStartCallbacks = new LinkedList();
    private List<Runnable> onStopCallbacks = new LinkedList();
    protected List<OnBackPressedListener> onBackPressedListeners = new LinkedList();
    protected double framesToCutAdjustFactor = 0.9d;
    private Set<BaseAdManager.OnWindowFocusChangedListener> onWindowFocusChangedListeners = new HashSet();
    private Set<BaseAdManager.StartActivityIntercept> startActivityIntercepts = new HashSet();
    private Set<BaseAdManager.FindContentIntercept> findContentIntercepts = new HashSet();

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnBackPressedListener {
        boolean onBackPressed(MainProxy mainProxy);
    }

    public static void safedk_AppCompatActivity_startActivityForResult_6734a049e5c121389cd9d4f2d8b50e5f(AppCompatActivity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v7/app/AppCompatActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        super.startActivityForResult(p1, p2);
    }

    public static boolean safedk_BaseAdManager$StartActivityIntercept_startActivityForResult_12a453f205c7109b7d36e751831236ec(BaseAdManager.StartActivityIntercept p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingfriends/ad/BaseAdManager$StartActivityIntercept;->startActivityForResult(Landroid/content/Intent;I)Z");
        if (p1 == null) {
            return false;
        }
        return p0.startActivityForResult(p1, p2);
    }

    public static Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
    }

    public static ComponentName safedk_Intent_resolveActivity_2157619a429f5eefe8a5cd3fee73da2a(Intent p0, PackageManager p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;");
        return p0 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.resolveActivity(p1);
    }

    public static void safedk_MainProxy_startActivity_9237e080b8d19a8b8bcd302d3a2d5c35(MainProxy p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingfriends/MainProxy;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static void safedk_O7FirebaseMessagingService_checkToken_76de2e4af363f40431c4282827042391(O7FirebaseMessagingService p0, Context p1) {
        Logger.d("FirebaseCloudMessaging|SafeDK: Call> Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->checkToken(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->checkToken(Landroid/content/Context;)V");
            p0.checkToken(p1);
            startTimeStats.stopMeasure("Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;->checkToken(Landroid/content/Context;)V");
        }
    }

    public static O7FirebaseMessagingService safedk_O7FirebaseMessagingService_init_d42657c2d89eb96ffad9ec2da484e893() {
        Logger.d("FirebaseCloudMessaging|SafeDK: Call> Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.google.firebase.messaging")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.firebase.messaging", "Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;-><init>()V");
        O7FirebaseMessagingService o7FirebaseMessagingService = new O7FirebaseMessagingService();
        startTimeStats.stopMeasure("Lcom/outfit7/funnetworks/push/O7FirebaseMessagingService;-><init>()V");
        return o7FirebaseMessagingService;
    }

    public abstract GridManager getGridManager();

    protected abstract void hideInterstitial();

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public abstract void houseAdClicked();

    public abstract boolean showInterstitial(String str, String str2);

    public MainProxy() {
        AgeGateState.setAgeGateCallback(this);
        this.askedForMicrophonePermission = false;
    }

    static /* synthetic */ int access$604(MainProxy x0) {
        int i = x0.adsRunning + 1;
        x0.adsRunning = i;
        return i;
    }

    static /* synthetic */ int access$606(MainProxy x0) {
        int i = x0.adsRunning - 1;
        x0.adsRunning = i;
        return i;
    }

    static /* synthetic */ int access$704(MainProxy x0) {
        int i = x0.adsShown + 1;
        x0.adsShown = i;
        return i;
    }

    static /* synthetic */ int access$706(MainProxy x0) {
        int i = x0.adsShown - 1;
        x0.adsShown = i;
        return i;
    }

    static /* synthetic */ int access$804(MainProxy x0) {
        int i = x0.nAdsDisabled + 1;
        x0.nAdsDisabled = i;
        return i;
    }

    static {
        HandlerThread execHandlerThread = new HandlerThread("BgndImageThread");
        execHandlerThread.start();
        Looper looper = execHandlerThread.getLooper();
        execHandler = new Handler(looper);
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public Interstitial getInterstitial() {
        return this.interstitial;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void interstitialLoaded() {
    }

    public boolean getForceSSPing() {
        return this.forceSSPing;
    }

    protected void incInstanceCount() {
        int i = instanceCount + 1;
        instanceCount = i;
        this.instanceNumber = i;
    }

    protected int getInstanceNumber() {
        return this.instanceNumber;
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (this.instanceNumber <= 1) {
            try {
                File extFilesDir = getExternalFilesDir(null);
                if (extFilesDir != null) {
                    extFilesDir.mkdirs();
                }
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.error(TAG, "Failed creating externalFilesDir", (Throwable) e);
            }
            this.o7FirebaseMessagingService = safedk_O7FirebaseMessagingService_init_d42657c2d89eb96ffad9ec2da484e893();
            safedk_O7FirebaseMessagingService_checkToken_76de2e4af363f40431c4282827042391(this.o7FirebaseMessagingService, getApplicationContext());
            boolean useDevelBe = getSharedPreferences("prefs", 0).getBoolean(FunNetworks.PREF_USE_DEV_BACKEND, false);
            FunNetworks.setDevelServerEnabled(getApplicationContext(), useDevelBe);
            if (TalkingFriendsApplication.getTopExceptionHandler() != null) {
                TalkingFriendsApplication.getTopExceptionHandler().checkAndShowStackTrace(this);
            }
            if (TalkingFriendsApplication.RC) {
                com.outfit7.funnetworks.util.Logger.disableLogging();
            } else {
                com.outfit7.funnetworks.util.Logger.toggleWritableLogger(this, true);
            }
            AdvertisingIdUtils.updateAdvertisingId(getApplicationContext());
            incAppStartedCount();
            Util.mainThread = Thread.currentThread();
            this.uiHandler = new Handler();
            final Context context = getApplicationContext();
            HandlerFactory.createHandler("MoveFromPreferences").post(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.2
                @Override // java.lang.Runnable
                public void run() {
                    TalkingFriendsApplication.prefToData(context, "gridData");
                    TalkingFriendsApplication.prefToData(context, GridManager.FILE_JSON_RESPONSE);
                    TalkingFriendsApplication.prefToData(context, GridManager.JSON_ADDON_LIST);
                    TalkingFriendsApplication.prefToData(context, "grid.addOnListH");
                    TalkingFriendsApplication.prefToData(context, GridManager.JSON_VIDEO_LIST);
                    TalkingFriendsApplication.prefToData(context, GridManager.JSON_VIDEO_LIST);
                }
            });
            TalkingFriendsApplication.setMainActivity(this);
            FunNetworks.setOpenTalkingAppLinkInterface(new FunNetworks.OpenTalkingAppLinkInterface() { // from class: com.outfit7.talkingfriends.MainProxy.3
                @Override // com.outfit7.funnetworks.FunNetworks.OpenTalkingAppLinkInterface
                public void openTalkingAppLink(String link) {
                    Uri uri;
                    String first;
                    String second;
                    if (link != null && (uri = Uri.parse(link)) != null && (first = uri.getHost()) != null) {
                        List<String> pathSegments = uri.getPathSegments();
                        if (first.equals("purchase")) {
                            if (pathSegments != null && pathSegments.size() == 1) {
                                String iapId = pathSegments.get(0);
                                try {
                                    if (iapId.contains("-")) {
                                        MainProxy.this.purchaseManager.buy(iapId.substring(0, iapId.indexOf("-")), iapId.substring(iapId.indexOf("-") + 1));
                                    } else {
                                        MainProxy.this.purchaseManager.buy(iapId);
                                    }
                                    return;
                                } catch (Exception e2) {
                                    com.outfit7.funnetworks.util.Logger.error(MainProxy.TAG, "Purchase failed", (Throwable) e2);
                                    return;
                                }
                            }
                            MainProxy.this.openPurchaseScreen();
                            return;
                        }
                        if (first.equals(TJAdUnitConstants.String.VIDEO_INFO)) {
                            MainProxy.this.checkAndOpenSoftView(-1);
                            if (pathSegments != null && pathSegments.size() >= 1 && (second = pathSegments.get(0)) != null && MainProxy.this.infoWebViewHelper != null && MainProxy.this.infoWebViewHelper.getInfoWebView() != null && MainProxy.this.infoWebViewHelper.getInfoWebView().getMainView() != null) {
                                if (second.equals("shop")) {
                                    MainProxy.this.infoWebViewHelper.getInfoWebView().getMainView().handleButtonClick(InfoWebActions.BUTTON_URL_SHOP);
                                    return;
                                }
                                if (second.equals(NavigationType.WEB)) {
                                    MainProxy.this.infoWebViewHelper.getInfoWebView().getMainView().handleButtonClick(InfoWebActions.BUTTON_URL_WEBSITE);
                                    return;
                                }
                                if (second.equals("howtoplay")) {
                                    MainProxy.this.infoWebViewHelper.getInfoWebView().getMainView().handleButtonClick(InfoWebActions.BUTTON_HOW_TO_PLAY);
                                    return;
                                }
                                if (second.equals("copyright") || second.equals("third-party-technology")) {
                                    MainProxy.this.infoWebViewHelper.getInfoWebView().getMainView().handleButtonClick(InfoWebActions.LINK_COPYRIGHT);
                                    return;
                                }
                                if (second.equals("privacy")) {
                                    MainProxy.this.infoWebViewHelper.getInfoWebView().getMainView().handleButtonClick(InfoWebActions.LINK_PRIVACY);
                                } else if (second.equals("eula-android") || second.equals("eula") || second.equals("contact")) {
                                    MainProxy.this.infoWebViewHelper.getInfoWebView().getMainView().handleButtonClick(InfoWebActions.LINK_EULA);
                                }
                            }
                        }
                    }
                }
            });
            this.eventTracker = new DefaultEventLogger(this);
            this.newsPlugin = new NewsPlugin(this);
            this.mO7adsManager = new O7AdsManager();
            this.mO7adsManager.onCreate(this, (O7EventLogger) this.eventTracker);
            GridManager.setBigQueryTracker(this.eventTracker.getBQTracker());
            loadAssetList();
            this.w3iSessionManager = new W3iSessionManager(this);
            if (!TalkingFriendsApplication.RC) {
                ViewServer.get(this).addWindow(this);
            }
            this.videoGallery = new VideoGallery(getActivity(), this.eventTracker.getBQTracker(), this.eventBus);
            this.eventTracker.startSessionDevel(getEventTracker().getBQTracker());
            this.eventTracker.checkAndLogRestoreEvent();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public W3iSessionManager getW3iSessionManager() {
        return this.w3iSessionManager;
    }

    public ClipManager getClipManager() {
        return this.clipManager;
    }

    public void setupClips() {
        if (!O7AdsManager.USE_O7_ADS_LIBRARY && this.clipManager != null) {
            this.clipManager.setup();
        }
    }

    protected void setupInterstitial() {
        this.interstitial = new Interstitial(this);
    }

    protected void onCreateExit() {
        this.clipManager = new ClipManager();
        this.adManager.setMarketSpecificGridString(TalkingFriendsApplication.getSettings().getMarketSpecificGridString());
        setupInterstitial();
        setupClips();
        setupImgDim();
        O7Postitial.setupCallback(this);
        setupPostitials();
    }

    protected void detectSS() {
        File folder = TalkingFriendsApplication.getSdCardAssetsDir();
        File marker = new File(folder, AddOnDownloader.DOT_SD);
        boolean assetsDownloaded = marker.exists();
        if (!this.ssDetectDisabled && ((assetsDownloaded || TalkingFriendsApplication.internalAssets) && (!TalkingFriendsApplication.isSuperStarMode() || this.forceSSPing))) {
            this.ssLatch = new CountDownLatch(1);
            pingSS();
        } else {
            dontDetectSS();
        }
    }

    protected void dontDetectSS() {
        this.ssLatch = new CountDownLatch(0);
        SuperstarsSoundGenerator.getInstance().playRepeatingSound(SuperstarsSoundGenerator.ALL_DOLLS_DOMINANT_BEEP_ID);
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void incMenuDisabled() {
        this.nMenuDisabled++;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void decMenuDisabled() {
        this.nMenuDisabled--;
    }

    public IapPackManager getIapPackManager() {
        return this.iapPackManager;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        if (this.nMenuDisabled > 0) {
            return false;
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.settings, menu);
        return true;
    }

    public void showRecorderMenu() {
        this.recorderMenuView.showView();
    }

    @Deprecated
    public void hardResume() {
        softResume();
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void gotPoints(OfferProvider offerProvider, int points) {
    }

    public void promoFree() {
    }

    @Deprecated
    public void registerViewHandler(ViewHandler viewHandler) {
        synchronized (this.viewHandlers) {
            if (!this.viewHandlers.contains(viewHandler)) {
                this.viewHandlers.add(viewHandler);
            }
        }
    }

    @Deprecated
    public void unregisterViewHandler(ViewHandler viewHandler) {
        synchronized (this.viewHandlers) {
            this.viewHandlers.remove(viewHandler);
        }
    }

    public boolean useOnlyAuxAnims() {
        return useOnlyAuxAnims;
    }

    private BitmapFactory.Options getImgDim() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        options.inJustDecodeBounds = true;
        InputStream bitmapInputStream = com.outfit7.util.Util.getAssetInputStream(TalkingFriendsApplication.getSdCardAssetsDir(), TalkingFriendsApplication.getAppAssets(), AnimatingThread.PATH_TO_ANIMATIONS + TalkingFriendsApplication.getSampleImage());
        try {
            BitmapFactory.decodeStream(bitmapInputStream, null, options);
            return options;
        } finally {
            bitmapInputStream.close();
        }
    }

    public void setupImgDim() {
        try {
            BitmapFactory.Options options = getImgDim();
            float f = options.outWidth;
            this.origWidth = f;
            this.imgWidth = f;
            float f2 = options.outHeight;
            this.origHeight = f2;
            this.imgHeight = f2;
            Engine.imageWidth = (int) this.imgWidth;
            Engine.imageHeight = (int) this.imgHeight;
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Couldn't get splashScreen asset, calculating and showing touchzones may be affected", (Throwable) e);
        }
    }

    public void calcRatio(int w, int h) {
        Util.ensureUiThread();
        if (w != 0 && h != 0) {
            File folder = TalkingFriendsApplication.getSdCardAssetsDir();
            File marker = new File(folder, AddOnDownloader.DOT_SD);
            if (marker.exists() || TalkingFriendsApplication.internalAssets) {
                if (Engine.imageWidth == 0) {
                    setupImgDim();
                }
                this.origWidth = Engine.imageWidth;
                this.origHeight = Engine.imageHeight;
                this.metrics = new DisplayMetrics();
                getWindowManager().getDefaultDisplay().getMetrics(this.metrics);
                this.metrics.widthPixels = w;
                this.metrics.heightPixels = h;
                this.scaleFactor = getScaleFactor();
                this.scaledRatio = this.metrics.density * this.scaleFactor;
                this.staticRatio = this.origWidth / 320.0f;
                this.staticScalingMatrix = new Matrix();
                this.staticScalingMatrix.preScale(this.staticRatio, this.staticRatio);
                float origRatio = this.origWidth / this.origHeight;
                float devRatio = this.metrics.widthPixels / this.metrics.heightPixels;
                if (devRatio < origRatio) {
                    AdManager.fitHeight(true);
                    float f = this.metrics.heightPixels / this.origHeight;
                    this.centredScaledRatio = f;
                    this.imgRatio = f;
                    this.fixedRatio = this.metrics.heightPixels / this.fixedHeight;
                    this.origVsFixedRatio = this.origHeight / this.fixedHeight;
                    float f2 = (this.metrics.widthPixels - (this.centredScaledRatio * this.origWidth)) / 2.0f;
                    this.leftMarginDelta = f2;
                    this.unNormalisedLeftMarginDelta = f2;
                    this.topMarginDelta = 0.0f;
                    this.unNormalisedTopMarginDelta = 0.0f;
                } else {
                    AdManager.fitHeight(false);
                    float f3 = this.metrics.widthPixels / this.origWidth;
                    this.centredScaledRatio = f3;
                    this.imgRatio = f3;
                    this.fixedRatio = this.metrics.widthPixels / this.fixedWidth;
                    this.origVsFixedRatio = this.origWidth / this.fixedWidth;
                    float f4 = (this.metrics.heightPixels - (this.centredScaledRatio * this.origHeight)) / 2.0f;
                    this.topMarginDelta = f4;
                    this.unNormalisedTopMarginDelta = f4;
                    this.leftMarginDelta = 0.0f;
                    this.unNormalisedLeftMarginDelta = 0.0f;
                }
                this.scalingMatrix = new Matrix();
                this.scalingMatrix.preScale(this.centredScaledRatio, this.centredScaledRatio);
                this.origScalingMatrix = new Matrix(this.scalingMatrix);
                this.scalingMatrix.postTranslate((int) this.leftMarginDelta, (int) this.topMarginDelta);
                this.origWidth = this.fixedWidth;
                this.origHeight = this.fixedHeight;
                if (devRatio < origRatio) {
                    this.centredScaledRatio = this.metrics.heightPixels / this.origHeight;
                    this.leftMarginDelta = Math.round((this.metrics.widthPixels - (this.centredScaledRatio * this.origWidth)) / 2.0f);
                } else {
                    this.centredScaledRatio = this.metrics.widthPixels / this.origWidth;
                    this.topMarginDelta = Math.round((this.metrics.heightPixels - (this.centredScaledRatio * this.origHeight)) / 2.0f);
                }
                this.fixedScalingMatrix = new Matrix();
                this.fixedScalingMatrix.preScale(this.centredScaledRatio, this.centredScaledRatio);
                this.fixedScalingMatrix.postTranslate(this.leftMarginDelta, this.topMarginDelta);
                MMSParams.setup(origRatio);
                setupSurfaceView();
            }
        }
    }

    public void openVideoGallery() {
        if (!com.outfit7.util.Util.isOnline(getBaseContext())) {
            checkAndOpenDialog(-8);
        } else {
            this.videoGallery.openVideoGallery(null, this.videoGalleryCallback);
        }
    }

    protected void setupSurfaceView() {
    }

    public Listener.ListenerLoop getListenerLoop() {
        return null;
    }

    public boolean checkIsPremiumDisabled() {
        return false;
    }

    public void addOnRequestPermissionsResultListener(ActivityCompat.OnRequestPermissionsResultCallback callback) {
        this.onRequestPermissionsResultListener.add(callback);
    }

    public void hideAdsNextResume() {
        this.hideAdsNextResume = true;
    }

    public static class MMSParams {
        public static int mmsw = 176;
        public static int mmsh = 144;
        public static float mmsr = mmsw / mmsh;
        public static int vh = mmsh;
        public static int vw = mmsw;
        public static int padTop = 0;
        public static int padLeft = 0;

        /* JADX INFO: Access modifiers changed from: private */
        public static void setup(float origRatio) {
            if (mmsr < origRatio) {
                vh = (int) (mmsw / origRatio);
                int pad = mmsh - vh;
                padTop = pad / 2;
            } else {
                vw = (int) (mmsh * origRatio);
                int pad2 = mmsw - vw;
                padLeft = pad2 / 2;
            }
        }
    }

    @Deprecated
    public void initInfoView(boolean isPro, String iapID, String extraInfo) {
        this.infoWebViewHelper = new InfoWebViewHelper(this);
    }

    protected void initParentViews(boolean isPro) {
        initParentViews(isPro, null);
    }

    protected void initParentViews(boolean isPro, String iapID) {
        initParentViews(isPro, iapID, null);
    }

    public Integer getIncludeInterstitialRid() {
        return this.includeInterstitialRid;
    }

    protected void videoGalleryHidden() {
        showInterstitial(InterstitialTransitionScene.SCENE_VIDEO_GALLERY, InterstitialTransitionScene.SCENE_MAIN);
    }

    protected void recorderMenuHidden() {
        showInterstitial(InterstitialTransitionScene.SCENE_SHARE_RECORDING, InterstitialTransitionScene.SCENE_MAIN);
    }

    protected void infoViewHidden() {
        showInterstitial(InterstitialTransitionScene.SCENE_INFO, InterstitialTransitionScene.SCENE_MAIN);
    }

    protected void initParentViews(boolean isPro, String iapID, String extraInfo) {
        initInfoView(isPro, iapID, extraInfo);
        if (this.includeRecorderMenuRid != null) {
            this.recorderMenuView = new RecorderMenuView(this, this.includeRecorderMenuRid.intValue(), this.landscape) { // from class: com.outfit7.talkingfriends.MainProxy.4
                @Override // com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView, com.outfit7.funnetworks.ui.ViewHelper
                protected synchronized boolean hideViewInternal() {
                    boolean rc;
                    rc = super.hideViewInternal();
                    MainProxy.this.recorderMenuHidden();
                    return rc;
                }
            };
        }
        if (this.includeVideoSharingGalleryRid != null) {
            this.videoSharingGalleryView = new VideoSharingGalleryView(this, this.includeVideoSharingGalleryRid.intValue()) { // from class: com.outfit7.talkingfriends.MainProxy.5
                @Override // com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGalleryView, com.outfit7.funnetworks.ui.ViewHelper
                protected synchronized boolean hideViewInternal() {
                    boolean rc;
                    rc = super.hideViewInternal();
                    MainProxy.this.videoGalleryHidden();
                    return rc;
                }
            };
        }
    }

    protected void createPromoView(int promoIncludeId, String[] promoImgs, int[] promoImgsMs, String promoText) {
        this.promo = new PromoViewHelper(this, promoIncludeId, promoImgs, promoImgsMs, promoText, null, null, null, null);
    }

    protected void createPromoView(int promoIncludeId, String[] promoImgs, int[] promoImgsMs, String promoText, String defaultPaidStoreUrl) {
        this.promo = new PromoViewHelper(this, promoIncludeId, promoImgs, promoImgsMs, promoText, defaultPaidStoreUrl, null, null, null);
    }

    protected void createPromoView(int promoIncludeId, String[] promoImgs, int[] promoImgsMs, String promoText, String defaultPaidStoreUrl, String iapID) {
        this.promo = new PromoViewHelper(this, promoIncludeId, promoImgs, promoImgsMs, promoText, defaultPaidStoreUrl, iapID, null, null);
    }

    protected void createPromoView(int promoIncludeId, String[] promoImgs, int[] promoImgsMs, String promoText, String defaultPaidStoreUrl, String iapID, String sashText, String freeBtnText) {
        this.promo = new PromoViewHelper(this, promoIncludeId, promoImgs, promoImgsMs, promoText, defaultPaidStoreUrl, iapID, sashText, freeBtnText);
    }

    public void startEngine() {
        startEngine(true, true, true);
    }

    protected void engineStarted() {
    }

    protected void engineStopped() {
    }

    public void startEngine(boolean startListening, boolean startSoundPlayer, boolean acquireMicrophone) {
        if (this.ssLatch != null) {
            try {
                this.ssLatch.await();
            } catch (InterruptedException e) {
            }
        }
        if (Engine.getEngine().begin()) {
            com.outfit7.funnetworks.util.Logger.debug("==1420==", "startEngine");
            engineStarted();
        }
        if (startSoundPlayer) {
            Engine.getEngine().initSoundPlayer();
            AddOnLessAnimation anim = new AddOnLessAnimation() { // from class: com.outfit7.talkingfriends.MainProxy.6
            };
            anim.playSound(new WavSound(new short[1600]));
        }
        if (ActivityCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") == 0 && getStateManager().shouldAcquireMicrophone()) {
            if (acquireMicrophone && this.shouldAcquireMicrophone) {
                Engine.getEngine().acquireMicrophone();
            }
            if (startListening && this.shouldStartListening) {
                Engine.getEngine().initListener();
            }
        }
    }

    public void stopEngine() {
        stopEngine(true);
    }

    public void stopEngine(boolean releaseMicrophone) {
        if (releaseMicrophone) {
            Engine.getEngine().releaseMicrophone();
        }
        if (Engine.getEngine().stop()) {
            com.outfit7.funnetworks.util.Logger.debug("==1420==", "stopEngine");
            engineStopped();
        }
    }

    @Deprecated
    protected boolean onResumeHandlers() {
        boolean result = true;
        synchronized (this.viewHandlers) {
            List<ViewHandler> viewHandlers = new LinkedList<>(this.viewHandlers);
            for (ViewHandler viewHandler : viewHandlers) {
                result &= viewHandler.onResume();
            }
        }
        com.outfit7.funnetworks.util.Logger.debug("returning = " + result);
        return result;
    }

    @Deprecated
    protected boolean onPauseHandlers() {
        boolean result = true;
        synchronized (this.viewHandlers) {
            List<ViewHandler> viewHandlers = new LinkedList<>(this.viewHandlers);
            for (ViewHandler viewHandler : viewHandlers) {
                result &= viewHandler.onPause();
            }
        }
        com.outfit7.funnetworks.util.Logger.debug("returning = " + result);
        return result;
    }

    @Deprecated
    protected boolean onActivityResultHandlers(int requestCode, int resultCode, Intent data) {
        boolean result = true;
        synchronized (this.viewHandlers) {
            List<ViewHandler> viewHandlers = new LinkedList<>(this.viewHandlers);
            for (ViewHandler viewHandler : viewHandlers) {
                result &= viewHandler.onActivityResult(requestCode, resultCode, data);
            }
        }
        com.outfit7.funnetworks.util.Logger.debug("returning = " + result);
        return result;
    }

    @Deprecated
    protected boolean onBackPressedHandlers() {
        boolean result = true;
        synchronized (this.viewHandlers) {
            List<ViewHandler> viewHandlers = new LinkedList<>(this.viewHandlers);
            for (ViewHandler viewHandler : viewHandlers) {
                result &= viewHandler.onBackPressed();
            }
        }
        com.outfit7.funnetworks.util.Logger.debug("returning = " + result);
        return result;
    }

    @Deprecated
    protected boolean anyHandlerViewVisible() {
        synchronized (this.viewHandlers) {
            List<ViewHandler> viewHandlers = new LinkedList<>(this.viewHandlers);
            for (ViewHandler viewHandler : viewHandlers) {
                if (viewHandler.isViewVisible()) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void softResume() {
        Util.ensureUiThread();
        if (!this.appSoftPaused) {
            com.outfit7.funnetworks.util.Logger.debug("already running");
            return;
        }
        this.appSoftPaused = false;
        com.outfit7.funnetworks.util.Logger.debug(this + "");
        startEngine();
        getStateManager().unblock();
        getStateManager().start(-2);
        afterSoftResume();
    }

    protected void afterSoftResume() {
    }

    public void start() {
        Util.ensureUiThread();
        com.outfit7.funnetworks.util.Logger.debug(this + "");
        this.appSoftPaused = false;
        startEngine();
        getStateManager().unblock();
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void softPause() {
        Util.ensureUiThread();
        if (this.appSoftPaused) {
            com.outfit7.funnetworks.util.Logger.debug("already paused");
            return;
        }
        this.appSoftPaused = true;
        com.outfit7.funnetworks.util.Logger.debug(this + "");
        getStateManager().stop();
        getStateManager().block();
        stopEngine(false);
        setupBackground(true);
        afterSoftPause();
    }

    protected void afterSoftPause() {
    }

    public void stop() {
        com.outfit7.funnetworks.util.Logger.debug(this + "");
        if (!this.appSoftPaused) {
            getStateManager().stop();
            messageQueue.stopProcessing();
            getStateManager().block();
            setupBackground(true);
        }
        stopEngine(true);
    }

    protected void hideBackground() {
        TalkingFriendsApplication.getBackgroundView().setVisibility(8);
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void setupBackground(final boolean darken) {
        execHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.7
            @Override // java.lang.Runnable
            public void run() {
                final Bitmap bm = MainProxy.this.setupBackground(Engine.getEngine().getLastBmps(), darken);
                MainProxy.this.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TalkingFriendsApplication.getBackgroundView().setImageBitmap(bm);
                        TalkingFriendsApplication.getBackgroundView().setVisibility(0);
                    }
                });
            }
        });
    }

    public void setupBackground(final BitmapProxy bmProxy) {
        execHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.8
            @Override // java.lang.Runnable
            public void run() {
                List<BitmapProxy> bmList = new ArrayList<>(1);
                bmList.add(bmProxy);
                final Bitmap bm = MainProxy.this.setupBackground(bmList, true);
                MainProxy.this.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TalkingFriendsApplication.getBackgroundView().setImageBitmap(bm);
                    }
                });
            }
        });
    }

    protected Bitmap getBackgroundBitmap(BitmapProxy bmProxy) {
        try {
            return bmProxy.loadBitmap((Context) this, true);
        } catch (IOException e) {
            com.outfit7.funnetworks.util.Logger.warning("Cannot load bitmap from " + bmProxy.getFilename() + "\n" + e.getMessage());
            return null;
        }
    }

    protected Bitmap.Config getBackgroundImageConfig() {
        return Bitmap.Config.RGB_565;
    }

    public Bitmap setupBackground(List<BitmapProxy> bmps, boolean darken) {
        float h;
        float r;
        if (bmps == null) {
            return null;
        }
        if (this.metrics == null) {
            com.outfit7.funnetworks.util.Logger.info("Quick fix - shouldn't happen");
            return null;
        }
        int mw = this.currCanvasWidth > 0 ? this.currCanvasWidth : Engine.getEngine().currCanvasWidth;
        int mh = this.currCanvasHeight > 0 ? this.currCanvasHeight : Engine.getEngine().currCanvasHeight;
        if (this.backgroundBitmap == null) {
            this.backgroundBitmap = Bitmap.createBitmap(mw, mh, getBackgroundImageConfig());
        } else if (this.backgroundBitmap.getWidth() != mw || this.backgroundBitmap.getHeight() != mh) {
            final Object m = new Object();
            synchronized (m) {
                runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.9
                    @Override // java.lang.Runnable
                    public void run() {
                        TalkingFriendsApplication.getBackgroundView().setImageBitmap(null);
                        MainProxy.this.backgroundBitmap.recycle();
                        synchronized (m) {
                            m.notify();
                        }
                    }
                });
                if (!Util.isUiThread()) {
                    try {
                        m.wait();
                    } catch (InterruptedException e) {
                    }
                }
            }
            this.backgroundBitmap = Bitmap.createBitmap(mw, mh, getBackgroundImageConfig());
        }
        Canvas c = new Canvas(this.backgroundBitmap);
        Matrix scalingMatrix = null;
        Matrix addOnMatrix = null;
        int nBitmap = 0;
        for (BitmapProxy bmProxy : bmps) {
            nBitmap++;
            Bitmap bm = getBackgroundBitmap(bmProxy);
            if (bm == null) {
                com.outfit7.funnetworks.util.Logger.warning(TAG, "Cannot load bitmap from " + bmProxy.getFilename());
            } else {
                if (scalingMatrix == null) {
                    scalingMatrix = new Matrix();
                    addOnMatrix = new Matrix();
                    float w = bmProxy.w == 0 ? bm.getWidth() : bmProxy.w;
                    if (this.heightOverride == 0) {
                        h = bmProxy.h == 0 ? bm.getHeight() : bmProxy.h;
                    } else {
                        h = this.heightOverride;
                    }
                    float sw = TalkingFriendsApplication.getMainActivity().metrics.widthPixels;
                    float sh = TalkingFriendsApplication.getMainActivity().metrics.heightPixels;
                    float imgRatio = w / h;
                    float devRatio = sw / sh;
                    float leftMarginDelta = 0.0f;
                    float topMarginDelta = 0.0f;
                    if (devRatio < imgRatio) {
                        r = sh / h;
                        leftMarginDelta = (sw - (r * w)) / 2.0f;
                    } else {
                        r = sw / w;
                        topMarginDelta = (sh - (r * h)) / 2.0f;
                    }
                    float topMarginDelta2 = overrideTopMarginDelta(topMarginDelta);
                    scalingMatrix.preScale(r, r);
                    addOnMatrix.preScale(r, r);
                    scalingMatrix.postTranslate(leftMarginDelta, this.heightOverride == 0 ? topMarginDelta2 : this.heightOverrideDelta * r);
                    if (this.heightOverride != 0) {
                        topMarginDelta2 = this.heightOverrideAddOnDelta * r;
                    }
                    addOnMatrix.postTranslate(leftMarginDelta, topMarginDelta2);
                }
                Matrix m2 = new Matrix(bmProxy.customMatrix == null ? nBitmap == 1 ? scalingMatrix : addOnMatrix : bmProxy.customMatrix);
                m2.preTranslate(bmProxy.xPre, bmProxy.yPre);
                m2.postTranslate(bmProxy.x, bmProxy.y);
                m2.preScale(bmProxy.rPre, bmProxy.rPre);
                m2.postScale(bmProxy.rPost, bmProxy.rPost);
                if (bmProxy.actualHeight != 0) {
                    float r2 = this.imgHeight / bmProxy.actualHeight;
                    m2.preScale(r2, r2);
                }
                c.drawBitmap(bm, m2, null);
                if (bmProxy.canRecycle && !bmProxy.canCache) {
                    bm.recycle();
                }
            }
        }
        if (darken) {
            c.drawARGB(119, 0, 0, 0);
        }
        return this.backgroundBitmap;
    }

    protected void unbindDrawables(View view) {
        if (view.getBackground() != null) {
            view.getBackground().setCallback(null);
        }
        if (view instanceof ViewGroup) {
            for (int i = 0; i < ((ViewGroup) view).getChildCount(); i++) {
                unbindDrawables(((ViewGroup) view).getChildAt(i));
            }
            ((ViewGroup) view).removeAllViews();
        }
    }

    public Dialog checkAndOpenDialog(int id) {
        return checkAndOpenDialog(id, null);
    }

    public Dialog checkAndOpenDialog(int id, Dialog dialog) {
        return this.dialogManager.checkAndOpenDialog(id, dialog);
    }

    public void checkAndCloseDialog(int id) {
        checkAndCloseDialog(id, null);
    }

    public final void checkAndCloseDialog(int id, DialogInterface dialog) {
        com.outfit7.funnetworks.util.Logger.debug("id: " + id);
        if (dialog == null) {
            dialog = this.dialogManager.getShownDialogs().get(Integer.valueOf(id));
        }
        if (dialog != null) {
            try {
                dialog.cancel();
            } catch (Throwable th) {
            }
            this.dialogManager.getShownDialogs().remove(Integer.valueOf(id));
        }
    }

    public void onDialogAnswered(int id) {
        this.dialogManager.onDialogAnswered(id);
    }

    public void onDialogCanceled(int id) {
        this.dialogManager.onDialogCanceled(id);
    }

    protected final void closeAllDialogs() {
        com.outfit7.funnetworks.util.Logger.debug(this + "");
        if (this.dialogManager != null) {
            while (!this.dialogManager.getShownDialogs().isEmpty()) {
                int id = this.dialogManager.getShownDialogs().keySet().iterator().next().intValue();
                checkAndCloseDialog(id);
            }
        }
    }

    public SoftViewHelper checkAndOpenSoftView(int id) {
        SoftViewHelper softView;
        com.outfit7.funnetworks.util.Logger.debug("id: " + id + ", started = " + this.started + ", paused = " + this.paused + ", appSoftPaused = " + this.appSoftPaused);
        if (this.started && !this.paused && !this.appSoftPaused && (softView = resolveSoftView(id)) != null && softView.canShow()) {
            softPause();
            softView.show();
            this.shownSoftView = softView;
            return softView;
        }
        return null;
    }

    public void checkAndCloseSoftView(int id) {
        com.outfit7.funnetworks.util.Logger.debug("id: " + id);
        SoftViewHelper softView = resolveSoftView(id);
        if (softView != null) {
            softView.hide();
            this.shownSoftView = null;
            if (this.started) {
                if (this.paused) {
                    this.appSoftPaused = false;
                    return;
                }
                State changeToState = getStateAfterSoftViewClose(id);
                if (changeToState != null) {
                    getStateManager().changeState(changeToState);
                }
                softResume();
                afterSoftViewHidden(id);
            }
        }
    }

    protected void afterSoftViewHidden(int id) {
        com.outfit7.funnetworks.util.Logger.debug("==888==", "id: " + id);
        switch (id) {
            case -1:
                SoftViewHelper softView = resolveSoftView(id);
                if (softView != null && (softView instanceof InfoWebViewHelper) && ((InfoWebViewHelper) softView).isCanShowInterstitialAfterClose()) {
                    infoViewHidden();
                    break;
                }
                break;
        }
    }

    protected SoftViewHelper resolveSoftView(int id) {
        switch (id) {
            case -12:
                return this.o7InterstitialViewHelper;
            case -11:
                this.gridViewHelper.setLoadUrl(GridManager.getShopHtmlUrl(this));
                return this.gridViewHelper;
            case -3:
                this.gridViewHelper.setLoadUrl(GridManager.getGridHtmlUrl(this));
                return this.gridViewHelper;
            case -1:
                return this.infoWebViewHelper;
            default:
                return null;
        }
    }

    protected State getStateAfterSoftViewClose(int id) {
        return null;
    }

    protected void closeCurrentSoftView() {
        com.outfit7.funnetworks.util.Logger.debug(this + "");
        if (this.shownSoftView != null) {
            this.shownSoftView.cancel();
        }
    }

    protected boolean pressBackOnCurrentSoftView() {
        com.outfit7.funnetworks.util.Logger.debug(this + "");
        if (this.shownSoftView == null) {
            return false;
        }
        return this.shownSoftView.onBackPressed();
    }

    public String getIapCurrencyName() {
        return "coins";
    }

    protected final float getScaleFactor() {
        return Float.parseFloat(getString(R.string.scaleFactor));
    }

    public boolean isPaused() {
        return this.paused;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean isAppSoftPaused() {
        return this.appSoftPaused;
    }

    public boolean isStarted() {
        return this.started;
    }

    public EventBus getEventBus() {
        return this.eventBus;
    }

    public Handler getUiHandler() {
        return this.uiHandler;
    }

    public void postAndWait(final Runnable r) {
        final Lock lock = new ReentrantLock();
        final Condition cond = lock.newCondition();
        lock.lock();
        try {
            Runnable wrapper = new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.10
                @Override // java.lang.Runnable
                public void run() {
                    lock.lock();
                    try {
                        r.run();
                    } finally {
                        cond.signal();
                        lock.unlock();
                    }
                }
            };
            getUiHandler().post(wrapper);
            try {
                cond.await();
            } catch (InterruptedException e) {
            }
        } finally {
            lock.unlock();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public String getPreferencesName() {
        return getPackageName() + "_preferences";
    }

    public StateManager getStateManager() {
        return StateManager.getInstance();
    }

    @Deprecated
    public boolean isGotNewIntent() {
        return false;
    }

    public RecorderMenuView getRecorderMenuView() {
        return this.recorderMenuView;
    }

    public VideoSharingGalleryView getVideoSharingGalleryView() {
        return this.videoSharingGalleryView;
    }

    public PromoViewHelper getPromo() {
        return this.promo;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean wardrobeItemExists(String url) {
        return false;
    }

    public boolean isLandscape() {
        return this.landscape;
    }

    public VcaManager getVcaManager() {
        return this.vcaManager;
    }

    public AddOnManager getAddOnManager() {
        return this.addOnManager;
    }

    public PurchaseManager getPurchaseManager() {
        return this.purchaseManager;
    }

    @Override // com.outfit7.funnetworks.tracker.EventTrackerProvider
    public EventTracker getEventTracker() {
        return this.eventTracker;
    }

    public void recorderHasStopped(Recorder recorder) {
        recorder.videoGenerator.stop();
    }

    public int getRecTime() {
        return 45000;
    }

    public void setSilenceCountMax() {
    }

    public void addOnStartCallback(final Runnable callback) {
        runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.11
            @Override // java.lang.Runnable
            public void run() {
                MainProxy.this.onStartCallbacks.add(callback);
                if (MainProxy.this.nStart > 0) {
                    callback.run();
                }
            }
        });
    }

    public void removeOnStartCallback(final Runnable callback) {
        runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.12
            @Override // java.lang.Runnable
            public void run() {
                MainProxy.this.onStartCallbacks.remove(callback);
            }
        });
    }

    public void addOnStopCallback(final Runnable callback) {
        runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.13
            @Override // java.lang.Runnable
            public void run() {
                MainProxy.this.onStopCallbacks.add(callback);
                if (MainProxy.this.nStart == 0) {
                    callback.run();
                }
            }
        });
    }

    public void removeOnStopCallback(final Runnable callback) {
        runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.14
            @Override // java.lang.Runnable
            public void run() {
                MainProxy.this.onStopCallbacks.remove(callback);
            }
        });
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.nStart--;
        for (Runnable r : this.onStopCallbacks) {
            r.run();
        }
        if (this.interstitial != null) {
            this.interstitial.onStop(this);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.nStart++;
        for (Runnable r : this.onStartCallbacks) {
            r.run();
        }
        if (this.interstitial != null) {
            this.interstitial.onStart(this);
        }
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
    }

    public void onRecStart(Recorder recorder) {
    }

    public void onRecStop(Recorder recorder) {
    }

    public String getTrailingImage() {
        return "animations/padding/padding.jpg";
    }

    public String getTrailingImageDir() {
        return "padding";
    }

    public int getTrailingImageIdx() {
        return 0;
    }

    public void setOnBackPressedListener(OnBackPressedListener listener) {
        this.onBackPressedListeners.clear();
        this.onBackPressedListeners.add(listener);
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void removeOtherViews() {
        final View topLevel = findViewById(R.id.topLevel);
        final ViewGroup content = (ViewGroup) findViewById(android.R.id.content);
        runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.15
            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < content.getChildCount(); i++) {
                    View v = content.getChildAt(i);
                    if (v != topLevel) {
                        content.removeView(v);
                        return;
                    }
                }
            }
        });
    }

    public void launchSettingsActivity() {
    }

    public void launchSettingsActivity(boolean openTimePicker) {
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void forceGridCheck() {
    }

    public void microphoneAcquireDelay() {
    }

    public void microphoneReleaseDelay() {
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void interstitialShown() {
        this.nInterstitialShown++;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean canShowInterstitial() {
        if (!getResources().getBoolean(R.bool.useInterstitials)) {
            return false;
        }
        if (O7AdsManager.USE_O7_ADS_LIBRARY) {
            return O7Ads.getInterstitials().isLoaded();
        }
        if (this.interstitial != null) {
            return this.interstitial.shouldIgnoreOnePerSessionRule() || (this.nPremiumShown == 0 && this.nInterstitialShown == 0 && this.nPostitialRetrieved == 0);
        }
        return false;
    }

    public void afterSoundProcessingInit(SoundProcessing soundProcessing) {
    }

    public boolean isInterstitialAutoPlayEnabled() {
        return true;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void premiumShown() {
        this.nPremiumShown++;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean canShowPremium() {
        if (!getResources().getBoolean(R.bool.useFloaters) || !getResources().getBoolean(R.bool.useInterstitials) || Engine.getEngine().getRecorder().isRecording()) {
            return false;
        }
        if (!O7AdsManager.USE_O7_ADS_LIBRARY || this.mO7adsManager == null) {
            return (this.interstitial != null && this.interstitial.shouldIgnoreOnePerSessionRule()) || (this.nPremiumShown == 0 && this.nInterstitialShown == 0);
        }
        return O7Ads.getInterstitials().isLoaded();
    }

    public void gotO7Reward(String packID) {
    }

    @Override // com.outfit7.talkingfriends.offers.OffersCallback
    public int offersPointsDivisor() {
        return 1;
    }

    public double getFramesToCutAdjustFactor() {
        return this.framesToCutAdjustFactor;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean shouldStartAdsImmediately() {
        return true;
    }

    public String getMPEG4BitRate() {
        return "448k";
    }

    public ViewGroup getSoftViewPlaceholder() {
        return this.softViewPlaceholder;
    }

    protected void setSoftViewPlaceholder(ViewGroup softViewPlaceholder) {
        this.softViewPlaceholder = softViewPlaceholder;
    }

    @Override // com.outfit7.talkingfriends.gui.ActivityWithBackground
    public void setBackgroundVisible(boolean isVisible) {
        this.isBackgroundVisible = isVisible;
    }

    @Override // com.outfit7.talkingfriends.gui.ActivityWithBackground
    public boolean isBackgroundVisible() {
        return this.isBackgroundVisible;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingfriends.MainProxy$16] */
    protected void pingSS() {
        new Thread() { // from class: com.outfit7.talkingfriends.MainProxy.16
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                SuperstarDetector.pingSS();
                SuperstarsSoundGenerator.getInstance().playRepeatingSound(SuperstarsSoundGenerator.ALL_DOLLS_DOMINANT_BEEP_ID);
                MainProxy.this.ssLatch.countDown();
            }
        }.start();
    }

    public void notifySSPresent(List<Integer> present) {
        if (present != null) {
            SharedPreferences settings = getSharedPreferences("prefs", 0);
            SharedPreferences.Editor editor = settings.edit();
            Iterator<Integer> it = present.iterator();
            while (it.hasNext()) {
                int id = it.next().intValue();
                if (id < FunNetworks.SUPERSTARS.length) {
                    editor.putLong("toy" + FunNetworks.SUPERSTARS[id], System.currentTimeMillis() / 1000);
                }
            }
            editor.apply();
            TalkingFriendsApplication.setSuperStarMode(!present.isEmpty());
        }
    }

    public void ssProgress(float done) {
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean positionInKeywords(String pos, Set<String> keywords) {
        com.outfit7.funnetworks.util.Logger.debug("==010==", "keywords = " + keywords);
        return keywords.contains(pos);
    }

    public void toggleBubble(boolean toggle) {
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        hideAds();
        hideInterstitial();
        if (this.interstitial != null && !O7AdsManager.USE_O7_ADS_LIBRARY) {
            this.interstitial.onPause(this);
        }
        this.eventTracker.endSession();
        this.w3iSessionManager.onPause();
        if (!O7AdsManager.USE_O7_ADS_LIBRARY) {
            this.clipManager.onPause();
        }
        O7Postitial.onPause(this);
        this.newsPlugin.onAppPause(false);
        this.mO7adsManager.onPause(getActivity());
        this.eventTracker.endSessionDevel();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.eventTracker.startSessionDevel(getEventTracker().getBQTracker());
        AdvertisingIdUtils.updateAdvertisingId(getApplicationContext());
        if (this.hideAdsNextResume) {
            this.hideAdsNextResume = false;
        } else if (!this.newsOpened) {
            showAds();
        }
        this.mO7adsManager.onResume(getActivity());
        Util.clearIsO7SignedAppCache();
        FunNetworks.setiBAD(AdManager.isAdTrackingDisabled());
        if (getResources().getBoolean(R.bool.immersiveMode)) {
            Util.enableImmersiveMode(this);
            getUiHandler().postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.17
                @Override // java.lang.Runnable
                public void run() {
                    Util.enableImmersiveMode(MainProxy.this);
                }
            }, 2000L);
        }
        if (this.interstitial != null && !O7AdsManager.USE_O7_ADS_LIBRARY) {
            this.interstitial.onResume(this);
        }
        this.w3iSessionManager.onResume();
        Offers.onResume();
        if (!O7AdsManager.USE_O7_ADS_LIBRARY) {
            this.clipManager.onResume();
        }
        O7Postitial.onResume(this);
        this.eventTracker.startSession();
        NotificationManager mNotificationManager = (NotificationManager) getSystemService("notification");
        mNotificationManager.cancel(PushHandler.NOTIFICATION_ID);
        this.newsPlugin.onAppResume();
        if (!TalkingFriendsApplication.RC) {
            ViewServer.get(this).setFocusedWindow(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        try {
            return super.dispatchTouchEvent(ev);
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "", (Throwable) e);
            return true;
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean isFloater(Set<String> keywords) {
        return false;
    }

    public int getFlurryExchangeRate() {
        return -1;
    }

    @Deprecated
    public InfoWebViewHelper getInfoViewHelper() {
        return this.infoWebViewHelper;
    }

    protected void resumeAds() {
        getUiHandler().postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.18
            @Override // java.lang.Runnable
            public void run() {
                if (!MainProxy.this.isFullVersion(true) && !O7AdsManager.USE_O7_ADS_LIBRARY && MainProxy.this.adManager != null) {
                    MainProxy.access$604(MainProxy.this);
                    if (MainProxy.this.adsRunning == 1) {
                        MainProxy.this.adManager.onResume();
                        if (MainProxy.this.adsShown == 1) {
                            View v = MainProxy.this.findViewById(R.id.adLayout);
                            if (v != null) {
                                v.setVisibility(0);
                            }
                            MainProxy.this.adManager.showAds();
                        }
                    }
                }
            }
        }, this.adDelay);
    }

    protected void pauseAds() {
        getUiHandler().postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.19
            @Override // java.lang.Runnable
            public void run() {
                if (!O7AdsManager.USE_O7_ADS_LIBRARY && MainProxy.this.adManager != null) {
                    MainProxy.access$606(MainProxy.this);
                    if (MainProxy.this.adsRunning == 0) {
                        MainProxy.this.adManager.onPause();
                    }
                }
            }
        }, this.adDelay);
    }

    public void showAds() {
        getUiHandler().postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.20
            @Override // java.lang.Runnable
            public void run() {
                if (!MainProxy.this.isFullVersion(true)) {
                    if (O7AdsManager.USE_O7_ADS_LIBRARY) {
                        MainProxy.this.mO7adsManager.showBanners(MainProxy.this.getActivity(), MainProxy.this.mBannerView);
                        return;
                    }
                    if (MainProxy.this.adManager != null) {
                        MainProxy.access$704(MainProxy.this);
                        if (MainProxy.this.adsRunning != 0 && MainProxy.this.adsShown == 1) {
                            View v = MainProxy.this.findViewById(R.id.adLayout);
                            if (v != null) {
                                v.setVisibility(0);
                            }
                            MainProxy.this.adManager.showAds();
                        }
                    }
                }
            }
        }, this.adDelay);
    }

    public void hideAds() {
        hideAds(4);
    }

    public void hideAds(final int visibility) {
        getUiHandler().postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.21
            @Override // java.lang.Runnable
            public void run() {
                if (!MainProxy.this.isFullVersion(true)) {
                    if (O7AdsManager.USE_O7_ADS_LIBRARY) {
                        MainProxy.this.mO7adsManager.hideBanners();
                        return;
                    }
                    if (MainProxy.this.adManager != null) {
                        MainProxy.access$706(MainProxy.this);
                        if (MainProxy.this.adsRunning != 0 && MainProxy.this.adsShown == 0) {
                            View v = MainProxy.this.findViewById(R.id.adLayout);
                            if (v != null) {
                                v.setVisibility(visibility);
                            }
                            MainProxy.this.adManager.hideAds();
                        }
                    }
                }
            }
        }, this.adDelay);
    }

    public void disableAds() {
        pauseAds();
        getUiHandler().postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.22
            @Override // java.lang.Runnable
            public void run() {
                if (O7AdsManager.USE_O7_ADS_LIBRARY) {
                    MainProxy.this.mO7adsManager.disableBanners();
                    return;
                }
                if (MainProxy.this.adManager != null && MainProxy.access$804(MainProxy.this) == 1) {
                    View v = MainProxy.this.findViewById(R.id.adLayout);
                    if (v != null) {
                        v.setVisibility(8);
                    }
                    MainProxy.this.adManager.hideAds();
                }
            }
        }, this.adDelay);
    }

    public boolean isFullVersion(boolean considerBoughtCoins) {
        return false;
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.instanceNumber <= 1) {
            if (this.interstitial != null) {
                this.interstitial.onDestroy(this);
            }
            if (!TalkingFriendsApplication.RC) {
                ViewServer.get(this).removeWindow(this);
            }
            com.outfit7.funnetworks.util.Logger.debug("==330==", "onDestroy");
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        com.outfit7.funnetworks.util.Logger.debug("==UID== onActivityResult " + requestCode + " resultCode " + resultCode);
        if (requestCode == 102) {
            if (resultCode != -1) {
                Util.handleUIDIntent(this, null);
            } else {
                Util.handleUIDIntent(this, data);
            }
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void clipLoaded(String providerBackendIdentifier) {
    }

    public InfoWebViewHelper getInfoWebViewHelper() {
        return this.infoWebViewHelper;
    }

    public SharedPreferences getSharedPreferences() {
        return getSharedPreferences(getPreferencesName(), 0);
    }

    public boolean isTablet() {
        return getResources().getBoolean(R.bool.useInterstitials);
    }

    public boolean isTabletSize() {
        return getResources().getBoolean(R.bool.isTablet);
    }

    public boolean isXLargeLayout() {
        return getResources().getBoolean(R.bool.xlargeLayout);
    }

    public void gotClipPoints(String clipProviderID, int points) {
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void gotClipPoints(ClipProvider clipProvider, int points) {
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public AdManager getAdManager() {
        return this.adManager;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback, com.outfit7.talkingfriends.ad.postitial.PostitialCallback
    public Activity getActivity() {
        return this;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback, com.outfit7.talkingfriends.ad.postitial.PostitialCallback
    public boolean isInDebugMode() {
        return TalkingFriendsApplication.isInDebugMode();
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public String getAppName() {
        return TalkingFriendsApplication.getAppName();
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void logEvent(String event, Object... params) {
        Analytics.logEvent(event, params);
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean isRecording() {
        if (Engine.getEngine().recorder != null) {
            return Engine.getEngine().recorder.isRecording();
        }
        return false;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void setOnBackPressedListener(final BaseAdManager.OnBackPressedListener listener) {
        setOnBackPressedListener(new OnBackPressedListener() { // from class: com.outfit7.talkingfriends.MainProxy.23
            @Override // com.outfit7.talkingfriends.MainProxy.OnBackPressedListener
            public boolean onBackPressed(MainProxy main) {
                return listener.onBackPressed();
            }
        });
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void addOnBackPressedListener(BaseAdManager.OnBackPressedListener listener) {
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void removeOnBackPressedListener(BaseAdManager.OnBackPressedListener listener) {
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void stopDrawing() {
        Engine.getEngine().stopDrawing();
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void startDrawing() {
        Engine.getEngine().startDrawing();
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public int getFloaterID() {
        return R.id.floater;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public int getPremiumID() {
        return R.id.premium;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public int getExchangeRate(String provider) {
        Integer amount;
        IapPackManager ipm = getIapPackManager();
        if (ipm == null || !ipm.isReady() || (amount = ipm.getAmount(provider, getIapCurrencyName())) == null) {
            return -1;
        }
        return amount.intValue();
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public String getSharedPreferencesName() {
        return "prefs";
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public String getUserAgent() {
        return TalkingFriendsApplication.getUserAgent();
    }

    protected int getAssetListID() {
        return -1;
    }

    public Map<String, List<String>> getAssetList() {
        return this.assetList;
    }

    protected void loadAssetList() {
        if (getAssetListID() >= 0) {
            BufferedReader br = new BufferedReader(new InputStreamReader(getResources().openRawResource(getAssetListID())));
            try {
                this.assetList = new HashMap();
                while (true) {
                    String line = br.readLine();
                    if (line != null) {
                        int i = line.lastIndexOf(47);
                        if (i >= 0) {
                            String folder = line.substring(0, i);
                            List<String> files = this.assetList.get(folder);
                            if (files == null) {
                                files = new LinkedList<>();
                                this.assetList.put(folder, files);
                            }
                            files.add(line.substring(i + 1));
                        }
                    } else {
                        try {
                            return;
                        } catch (IOException e) {
                            return;
                        }
                    }
                }
            } catch (IOException e2) {
                com.outfit7.funnetworks.util.Logger.error(TAG, "" + e2, (Throwable) e2);
            } finally {
                try {
                    br.close();
                } catch (IOException e3) {
                    com.outfit7.funnetworks.util.Logger.error(TAG, "" + e3, (Throwable) e3);
                }
            }
        }
    }

    public void openPurchaseScreen() {
    }

    public void startClip() {
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean useOffers() {
        return TalkingFriendsApplication.getSettings().useOffers();
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public SharedPreferences getPreferences() {
        return getSharedPreferences();
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public synchronized void addOnWindowFocusChangedListener(BaseAdManager.OnWindowFocusChangedListener listener) {
        this.onWindowFocusChangedListeners.add(listener);
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public synchronized void removeOnWindowFocusChangedListener(BaseAdManager.OnWindowFocusChangedListener listener) {
        this.onWindowFocusChangedListeners.remove(listener);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public synchronized void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        for (BaseAdManager.OnWindowFocusChangedListener listener : this.onWindowFocusChangedListeners) {
            listener.onWindowFocusChanged(hasFocus);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int requestCode) {
        if (safedk_Intent_resolveActivity_2157619a429f5eefe8a5cd3fee73da2a(intent, getPackageManager()) != null) {
            for (BaseAdManager.StartActivityIntercept intercept : this.startActivityIntercepts) {
                if (safedk_BaseAdManager$StartActivityIntercept_startActivityForResult_12a453f205c7109b7d36e751831236ec(intercept, intent, requestCode)) {
                    return;
                }
            }
            safedk_AppCompatActivity_startActivityForResult_6734a049e5c121389cd9d4f2d8b50e5f(this, intent, requestCode);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public synchronized void addStartActivityIntercept(BaseAdManager.StartActivityIntercept intercept) {
        this.startActivityIntercepts.add(intercept);
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public synchronized void removeStartActivityIntercept(BaseAdManager.StartActivityIntercept intercept) {
        this.startActivityIntercepts.remove(intercept);
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public synchronized void addFindContentIntercept(BaseAdManager.FindContentIntercept intercept) {
        this.findContentIntercepts.add(intercept);
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public synchronized void removeFindContentIntercept(BaseAdManager.FindContentIntercept intercept) {
        this.findContentIntercepts.remove(intercept);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.app.Activity
    public View findViewById(int id) {
        if (id == 16908290) {
            for (BaseAdManager.FindContentIntercept intercept : this.findContentIntercepts) {
                View v = intercept.findContentView((ViewGroup) super.findViewById(id));
                if (v != null) {
                    return v;
                }
            }
        }
        return super.findViewById(id);
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void gotMiscPoints(String id, int points) {
    }

    public void openAchievements() {
    }

    public void onRecorderMenuShown() {
        com.outfit7.funnetworks.util.Logger.debug("recorded a movie");
    }

    public void talkAnimationOnExit(boolean haveFinishedNormally) {
    }

    public void setupHeightOverrides() {
    }

    public void hasPromoLaunchedAnything(boolean hasLaunchedAnything) {
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (O7Postitial.beAndroidCompliant) {
            this.newsPlugin.onAppPause(true);
            safedk_MainProxy_startActivity_9237e080b8d19a8b8bcd302d3a2d5c35(this, safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(new Intent("android.intent.action.MAIN"), "android.intent.category.HOME"));
        } else {
            super.onBackPressed();
        }
    }

    public boolean useAlternateSoundRecordingMethod() {
        return false;
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean ignoreInterstitialLoadInterval() {
        return false;
    }

    public float overrideTopMarginDelta(float topMarginDelta) {
        return topMarginDelta;
    }

    protected void resetPremiumsAndInterstitials() {
        this.nInterstitialShown = 0;
        this.nPremiumShown = 0;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        resetPremiumsAndInterstitials();
        this.eventBus.fireEvent(-13, intent);
    }

    public boolean startSpecialOffers() {
        com.outfit7.funnetworks.util.Logger.debug("==180==", "startSpecialOffers");
        return false;
    }

    public void cantRecord() {
        runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.24
            @Override // java.lang.Runnable
            public void run() {
                Toast toast = Toast.makeText(MainProxy.this.getApplicationContext(), MainProxy.this.getResources().getString(R.string.cantRecord), 0);
                toast.show();
            }
        });
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class GridPostitial implements NonObfuscatable {
        public long postitialIntervalSeconds = -1;
        public boolean dontShowFullPageAdsOnSlowConnection = true;

        private GridPostitial() {
        }
    }

    protected void setupPostitials() {
        O7Postitial.setup(this);
    }

    @Override // com.outfit7.talkingfriends.ad.postitial.PostitialCallback
    public boolean canShowPostitial() {
        if (isFullVersion(true)) {
            return false;
        }
        if (isInDebugMode()) {
            return true;
        }
        GridPostitial jsonResponse = null;
        try {
            jsonResponse = (GridPostitial) Util.JSONToObj(this, GridManager.FILE_JSON_RESPONSE, GridPostitial.class);
        } catch (IOException e) {
        }
        if (jsonResponse == null || jsonResponse.postitialIntervalSeconds < 0) {
            return false;
        }
        if ((jsonResponse.dontShowFullPageAdsOnSlowConnection && !Connectivity.isConnectedFast(this)) || this.nInterstitialShown != 0 || this.nPremiumShown != 0) {
            return false;
        }
        SharedPreferences settings = getSharedPreferences("com.outfit7.postitials", 0);
        return System.currentTimeMillis() - settings.getLong("lastPostitialShown", 0L) >= jsonResponse.postitialIntervalSeconds * 1000;
    }

    @Override // com.outfit7.talkingfriends.ad.postitial.PostitialCallback
    public void postitialShown() {
        SharedPreferences settings = getSharedPreferences("com.outfit7.postitials", 0);
        SharedPreferences.Editor editor = settings.edit();
        editor.putLong("lastPostitialShown", System.currentTimeMillis());
        editor.apply();
        this.nPostitialRetrieved = 0;
        com.outfit7.funnetworks.util.Logger.debug("==630==", "postitialShown");
    }

    @Override // com.outfit7.talkingfriends.ad.postitial.PostitialCallback
    public void postitialRetrieved() {
        this.nPostitialRetrieved++;
        com.outfit7.funnetworks.util.Logger.debug("==630==", "postitialRetrieved");
        if (isInDebugMode()) {
            runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.MainProxy.25
                @Override // java.lang.Runnable
                public void run() {
                    if (MainProxy.this.isInDebugMode()) {
                        Toast.makeText(MainProxy.this.getApplicationContext(), "Loaded Postitials", 1).show();
                    }
                }
            });
        }
    }

    public int getAppStartedCount() {
        return getSharedPreferences().getInt(PREF_APP_STARTED_COUNT, -1);
    }

    private void incAppStartedCount() {
        SharedPreferences sharedPreferences = getSharedPreferences();
        int counter = sharedPreferences.getInt(PREF_APP_STARTED_COUNT, 0);
        sharedPreferences.edit().putInt(PREF_APP_STARTED_COUNT, counter).apply();
    }

    public Map<Integer, Dialog> getShownDialogs() {
        return this.dialogManager.getShownDialogs();
    }

    public void setDialogManager(CommonDialogManager dialogManager) {
        this.dialogManager = dialogManager;
    }

    @Override // com.outfit7.talkingfriends.gui.view.agegate.AgeGateState.AgeGateCallback
    public void ageGateStateAction(int action) {
        com.outfit7.funnetworks.util.Logger.debug("==740==", "ageGateStateAction = " + action);
        boolean hasPassed = action == com.outfit7.funnetworks.agegate.AgeGateState.AGE_GATE_PASSED.getValue();
        int yearOfBirth = getGridManager().getAgeGateInfo().getAgeGateYearOfBirth();
        int i = hasPassed ? 1 : 2;
        if (!hasPassed) {
            yearOfBirth = 0;
        }
        AdManager.setAgeGateState(this, i, yearOfBirth);
        this.mO7adsManager.setAgeGateState(action, AgeGateUtil.getYearOfBirth(getApplicationContext()));
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.FloaterListener
    public void floaterShown() {
        com.outfit7.funnetworks.util.Logger.debug("==850==", "floaterShown");
        hideAds();
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.FloaterListener
    public void floaterHidden() {
        com.outfit7.funnetworks.util.Logger.debug("==850==", "floaterHidden");
        showAds();
    }

    @Override // com.outfit7.util.NotifyMessage.DisplayProvider
    public List<ViewGroup> getViewContainers() {
        List<ViewGroup> containers;
        synchronized (this.viewContainers) {
            containers = new LinkedList<>(this.viewContainers);
            containers.add(0, (ViewGroup) findViewById(android.R.id.content).getRootView());
        }
        return containers;
    }

    public void registerViewContainer(ViewGroup vg) {
        com.outfit7.funnetworks.util.Logger.debug("==1420==", "registerViewContainer = " + vg);
        synchronized (this.viewContainers) {
            this.viewContainers.add(vg);
        }
    }

    public void unregisterViewContainer(ViewGroup vg) {
        com.outfit7.funnetworks.util.Logger.debug("==1420==", "unregisterViewContainer = " + vg);
        synchronized (this.viewContainers) {
            this.viewContainers.remove(vg);
        }
    }

    public boolean askForMicrophonePermission() {
        if (Build.VERSION.SDK_INT < 23 || this.askedForMicrophonePermission || getSharedPreferences("PushNotifications", 0).getInt("numStarts", 0) > 2 || ActivityCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") == 0) {
            return false;
        }
        this.askedForMicrophonePermission = true;
        ActivityCompat.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, MICROPHONE_PERMISSION_REQUEST);
        return true;
    }

    public boolean askForStoragePermission() {
        if (Build.VERSION.SDK_INT < 23 || ActivityCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return false;
        }
        ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, STORAGE_PERMISSION_REQUEST);
        return true;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case STORAGE_PERMISSION_REQUEST /* 195 */:
                if (this.recorderMenuView != null) {
                    this.recorderMenuView.onRequestPermissionsResult(requestCode, permissions, grantResults);
                }
                break;
        }
        for (ActivityCompat.OnRequestPermissionsResultCallback listener : this.onRequestPermissionsResultListener) {
            listener.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    public void initObjects() {
        this.newsPlugin.initNews(this, this.eventTracker.getBQTracker());
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Initing context...");
        this.promoGridButtonController = new PromoGridButtonController(this, (ImageView) findViewById(R.id.gridButton), (ImageView) findViewById(R.id.gridButtonPlaceholder), this.newsPlugin.getManualNewsInteraction());
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Context inited");
    }

    @Override // com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void logFirebaseEvent(String s, Bundle bundle) {
    }

    public void nativeAdLoaded(String adapterName) {
    }

    public void nativeAdLoadFail() {
    }

    public void nativeAdClosed() {
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case CommonEvents.AGEGATE_STATE_CHANGED /* -1200 */:
                if (eventData instanceof Boolean) {
                }
                break;
        }
    }

    @Override // com.outfit7.promo.news.OnNewsController
    public void onNewsCreativeClicked(NewsInteraction interaction, NewsContext newsContext, NewsCreativeHandler handler) {
        interaction.clicked(newsContext, handler, getActivity());
    }

    @Override // com.outfit7.promo.news.OnNewsPluginController
    public void onAutoNewsReady(boolean ready) {
        this.isAutoNewsReady = ready;
    }

    @Override // com.outfit7.promo.news.OnNewsPluginController
    public void onAutoNewsPending(boolean pending) {
    }

    @Override // com.outfit7.promo.news.OnNewsPluginController
    public void onManualNewsBtnUpdate(String btnImg, String btnEffect) {
    }

    @Override // com.outfit7.promo.news.OnNewsController
    public void onNewsClosed(NewsManager newsManager) {
        this.newsOpened = false;
        softResume();
        showAds();
        if ((newsManager instanceof ManualNewsManager) && this.promoGridButtonController != null) {
            this.promoGridButtonController.update();
        }
    }

    @Override // com.outfit7.promo.news.OnNewsPluginController
    public void onNewsCanceled() {
        this.newsOpened = false;
        softResume();
        showAds();
    }

    @Override // com.outfit7.promo.news.OnNewsPluginController
    public void onManualNewsReady(String placementData) {
    }

    @Override // com.outfit7.promo.news.OnNewsPluginController
    public boolean onAutoNewsResetOnStart() {
        return false;
    }

    public void onGridReady() {
        if (this.newsPlugin != null) {
            this.newsPlugin.onGridReady();
        }
    }

    public void onFirstSceneInit() {
        if (this.newsPlugin != null) {
            this.newsPlugin.onFirstSceneInit();
        }
    }

    public void openManualNews() {
        if (this.newsPlugin != null) {
            this.newsOpened = true;
            hideAds();
            softPause();
            this.newsPlugin.openManualNews();
        }
    }

    public void openAutoNews() {
        if (this.newsPlugin != null) {
            if (getAutoNewsReady()) {
                this.newsOpened = true;
                hideAds();
                softPause();
            }
            this.newsPlugin.openAutoNews();
        }
    }

    public boolean getAutoNewsReady() {
        return this.isAutoNewsReady;
    }
}
