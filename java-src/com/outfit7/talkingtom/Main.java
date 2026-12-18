package com.outfit7.talkingtom;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.appnext.base.b.c;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.outfit7.ads.O7Ads;
import com.outfit7.engine.Engine;
import com.outfit7.engine.Recorder;
import com.outfit7.engine.animation.BitmapProxy;
import com.outfit7.engine.soundProcessing.SoundProcessingSettings;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.agegate.AgeGateState;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.push.PushHandler;
import com.outfit7.funnetworks.push.PushNotifications;
import com.outfit7.funnetworks.push.PushRegistrationObserver;
import com.outfit7.funnetworks.tracker.EventTracker;
import com.outfit7.funnetworks.tracker.EventTrackerCommonEvents;
import com.outfit7.funnetworks.ui.SoftViewHelper;
import com.outfit7.funnetworks.ui.SoftViewPlaceholderView;
import com.outfit7.funnetworks.ui.dialog.O7CommonOkAlertDialog;
import com.outfit7.gamelogic.State;
import com.outfit7.soundtouch.JSoundTouch;
import com.outfit7.soundtouch.SoundTouch;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.MsgElt;
import com.outfit7.talkingfriends.O7AdsManager;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.TalkingFriendsApplicationSettings;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.premium.Premium;
import com.outfit7.talkingfriends.billing.PurchaseStateChangeData;
import com.outfit7.talkingfriends.clips.ClipProvider;
import com.outfit7.talkingfriends.event.ActivityResult;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.gui.O7RelativeLayout;
import com.outfit7.talkingfriends.gui.OnLayoutCallback;
import com.outfit7.talkingfriends.gui.SplashView;
import com.outfit7.talkingfriends.gui.dialog.CommonDialogs;
import com.outfit7.talkingfriends.gui.view.nonwardrobe.OffersViewHelper;
import com.outfit7.talkingfriends.gui.view.videosharinggallery.VideoSharingGallery;
import com.outfit7.talkingfriends.iap.IapPackManager;
import com.outfit7.talkingfriends.offers.OfferProvider;
import com.outfit7.talkingfriends.offers.Offers;
import com.outfit7.talkingfriends.push.EventFiringPushRegistrationObserver;
import com.outfit7.talkingtom.activity.Preferences;
import com.outfit7.talkingtom.food.FoodManager;
import com.outfit7.talkingtom.food.FoodPack;
import com.outfit7.talkingtom.food.FoodPurchaseHelper;
import com.outfit7.talkingtom.food.buy.FoodBuyState;
import com.outfit7.talkingtom.food.buy.FoodBuyViewHelper;
import com.outfit7.talkingtom.gamelogic.StartState;
import com.outfit7.talkingtom.scenes.SceneManager;
import com.outfit7.util.MultiLineDebugText;
import com.outfit7.util.NotifyMessage;
import com.outfit7.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes3.dex */
public class Main extends MainProxy implements EventListener, OffersViewHelper.NonWardrobeOffersCallback {
    private static final String PREF_UNLOCK = "unlocker";
    private static final String TAG = Main.class.getName();
    private static final String TAG_ADS = "==ads==";
    private static final int ZIP_VERSION = 1;
    private boolean dontShutdownVM;
    private EntryType entryType;
    private FoodBuyViewHelper foodBuyViewHelper;
    private FoodManager foodManager;
    private FoodPurchaseHelper foodPurchaseHelper;
    private GridManager gridManager;
    private boolean hotStart;
    private boolean invokedFromGrid;
    private StartState mainState;
    private int nSettingsDisabled;
    private Runnable o7RewardCallback;
    private OffersViewHelper offersViewHelper;
    private ActivityResult postponedActivityResult;
    private Premium premium;
    private PushNotifications pushNotifications;
    private SceneManager sceneManager;
    private boolean shouldRestart;
    private SoftViewHelper shownNewsSoftView;
    private SoftViewHelper shownTopSoftView;
    private SplashView splashView;
    private O7RelativeLayout topLevel;
    private boolean topSoftViewShownOverSoftView;
    private boolean recyclerButtonsHiddenOnce = false;
    private boolean clipStarted = false;
    private boolean clipLoaded = false;
    private boolean purchaseScreenClosed = true;
    private boolean adHandStarted = false;
    private boolean watchAnotherDialogShown = false;
    private String IN_APP_BILLING_ID_UPGRADE = "com.outfit7.talkingtom.upgrade";
    private boolean videoClickOnHand = false;
    private int videoOfferedCounter = 0;
    private int previousVideoOfferedCounter = 0;

    protected enum EntryType {
        COLD_START,
        HOT_START,
        PAUSE,
        FOCUS
    }

    public static GoogleAnalytics safedk_GoogleAnalytics_getInstance_d23d00be1ffddd89788dcf13c243efbf(Context p0) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return (GoogleAnalytics) DexBridge.generateEmptyObject("Lcom/google/android/gms/analytics/GoogleAnalytics;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;");
        GoogleAnalytics googleAnalytics = GoogleAnalytics.getInstance(p0);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;");
        return googleAnalytics;
    }

    public static void safedk_GoogleAnalytics_setAppOptOut_9b2828f8cd3f26ec9ddbc6935d74cec4(GoogleAnalytics p0, boolean p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/GoogleAnalytics;->setAppOptOut(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics;->setAppOptOut(Z)V");
            p0.setAppOptOut(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics;->setAppOptOut(Z)V");
        }
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    public static void safedk_Main_startActivityForResult_6f14e3d9cbc5ed05c962534dd4bbc3b6(Main p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingtom/Main;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Main_startActivity_7056d77114b8e26a7844f1f4c9ec9d9f(Main p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingtom/Main;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("SafeDK|SafeDK: Launcher> Lcom/outfit7/talkingtom/Main;->onCreate(Landroid/os/Bundle;)V");
        StartTimeStats.getInstance().setLaunching(true, StartTimeStats.LaunchStatus.LauncherActivity);
        safedk_Main_onCreate_50b4e73cb74bd8c9576d27160cea2834(this, savedInstanceState);
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Logger.d("SafeDK|SafeDK: Launcher> Lcom/outfit7/talkingtom/Main;->onDestroy()V");
        safedk_Main_onDestroy_bc4b0988aca6d2c632a52cd00ea8d7d2(this);
        StartTimeStats.getInstance().setLaunching(false, StartTimeStats.LaunchStatus.LauncherActivity);
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        Logger.d("SafeDK|SafeDK: Launcher> Lcom/outfit7/talkingtom/Main;->onStart()V");
        safedk_Main_onStart_9676e29ea3570374fcd2de5b65dbeb57(this);
        StartTimeStats.getInstance().setLaunching(false, StartTimeStats.LaunchStatus.LauncherActivity);
    }

    private void setIsTablet() {
        DisplayMetrics metrics = getResources().getDisplayMetrics();
        int width = metrics.widthPixels;
        int height = metrics.heightPixels;
        float widthDp = width / metrics.density;
        float heightDp = height / metrics.density;
        float smallestWidth = widthDp < heightDp ? widthDp : heightDp;
        TalkingTomApplication.isTablet = smallestWidth >= 720.0f;
        com.outfit7.funnetworks.util.Logger.debug("display info", "isTablet " + TalkingTomApplication.isTablet + " smallestWidth " + smallestWidth + "w " + width + " h " + height + " widthDp " + widthDp + " heightDp " + heightDp);
    }

    private final class MyOnLayoutCallback implements OnLayoutCallback {
        private MyOnLayoutCallback() {
        }

        @Override // com.outfit7.talkingfriends.gui.OnLayoutCallback
        public boolean onLayout(boolean changed, int l, int t, int r, int b) {
            if (Main.this.metrics == null) {
                Main.this.calcRatio(r - l, b - t);
                return false;
            }
            return false;
        }
    }

    public Main() {
        Analytics.createSessionNotifier(this);
        Recorder.trailingLogoVP8 = false;
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "%s", (Object) this);
        setIntent(intent);
        if (this.entryType != EntryType.COLD_START) {
            this.entryType = EntryType.HOT_START;
            this.hotStart = true;
        }
        this.started = false;
    }

    private static void safedk_Main_onCreate_50b4e73cb74bd8c9576d27160cea2834(Main p0, Bundle p1) {
        super.onCreate(p1);
        com.outfit7.funnetworks.util.Logger.debug("" + p0);
        com.outfit7.funnetworks.util.Logger.debug("buildConfig", "projects BuildConfig.DEBUG value: false, FunNetworks value: false");
        TalkingFriendsApplication.internalAssets = true;
        p0.entryType = EntryType.COLD_START;
        p0.hotStart = false;
        p0.started = false;
        p0.setContentView(R.layout.main);
        p0.topLevel = (O7RelativeLayout) p0.findViewById(R.id.topLevel);
        p0.topLevel.setOnLayoutCallback(new MyOnLayoutCallback());
        p0.splashView = (SplashView) p0.findViewById(R.id.splashView);
        p0.splashView.setSplashImagePath(TalkingFriendsApplication.getPathToSplashScreen());
        p0.setSoftViewPlaceholder((SoftViewPlaceholderView) p0.findViewById(R.id.softViewPlaceholder));
        p0.setIsTablet();
        TalkingFriendsApplication.setrStringEmailSubject(R.string.email_subject);
        TalkingFriendsApplication.setrStringFBBecomeAFan(R.string.fb_become_a_fan);
        TalkingFriendsApplication.setrStringYTFieldTitleText(R.string.yt_field_title_text);
        TalkingFriendsApplication.setYouTubeAPIKeys("710489546961-ah7h1u8g8njhpcrjjl15goj7ipnoe55n.apps.googleusercontent.com", "BQNyILSNIAiD1B9wgyaySUV-");
        TalkingFriendsApplication.setRenRenAPIKeys("e9ea9e813c4c443991fef782071c6474", "4d412c795c884517b65be5ea339fa61f");
        TalkingFriendsApplicationSettings vars = new TalkingTomSettings(p0);
        vars.setSurface((SurfaceView) p0.findViewById(R.id.surface));
        vars.setBackgroundView((ImageView) p0.findViewById(R.id.background));
        vars.setSoundProcessingSettings(new SoundProcessingSettings(6, 15.0f));
        SharedPreferences settings = p0.getSharedPreferences(p0.getPreferencesName(), 0);
        vars.setInDebugMode(settings.getBoolean("debugMode", false));
        TalkingFriendsApplication.init(vars);
        TalkingFriendsApplication.setInDebugMode(TalkingFriendsApplication.isInDebugMode() || TalkingFriendsApplication.checkForDebugMode());
        FunNetworks.setPlv("1.9.1");
        FunNetworks.setPackageName(p0.getPackageName());
        FunNetworks.setUserAgent(TalkingFriendsApplication.getUserAgent());
        FunNetworks.loadUid(p0);
        FunNetworks.setVersion(Util.getVersionName(p0));
        FunNetworks.setAssetsURLServicePrefix(FunNetworks.ASSETS_URL_SERVICE_PREFIX_V1);
        FunNetworks.setPingURLPrefix(FunNetworks.APPS_OUTFIT7_PING_URL);
        FunNetworks.setMarketSpecificPlatformUrlPath(TalkingFriendsApplication.getSettings().getMarketSpecificGridString());
        if (FunNetworks.useDevelBeConfiguration()) {
            com.outfit7.funnetworks.util.Util.postOnMainThread(new Runnable() { // from class: com.outfit7.talkingtom.Main.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!Main.this.isFinishing()) {
                        Toast.makeText(Main.this.getApplicationContext(), "Using devel BE configuration", 1).show();
                    }
                }
            });
        }
        TalkingFriendsApplication.getSurface().getHolder().setFormat(-2);
        p0.purchaseManager = TalkingFriendsApplication.getSettings().getPurchaseManager(p0);
        p0.adManager = new AdManager(p0, R.id.activead, R.id.inactivead);
        p0.adManager.setEventTracker(p0.eventTracker);
        p0.onCreateExit();
        if (O7AdsManager.USE_O7_ADS_LIBRARY) {
            p0.mO7adsManager.setDefaultClipPoints(1);
        } else {
            p0.clipManager.shouldCheckForZeroPoints(false);
            p0.clipManager.setDefaultClipPoints(1);
        }
        if (TalkingFriendsApplication.isInDebugMode()) {
            MultiLineDebugText.showMultiLineDebugText(p0, p0.topLevel, 5);
        }
        if (p0.canTrackAnalytics()) {
            FunNetworks.flurryEnabled(true);
            safedk_GoogleAnalytics_setAppOptOut_9b2828f8cd3f26ec9ddbc6935d74cec4(safedk_GoogleAnalytics_getInstance_d23d00be1ffddd89788dcf13c243efbf(p0), false);
        } else {
            FunNetworks.flurryEnabled(false);
            safedk_GoogleAnalytics_setAppOptOut_9b2828f8cd3f26ec9ddbc6935d74cec4(safedk_GoogleAnalytics_getInstance_d23d00be1ffddd89788dcf13c243efbf(p0), true);
        }
        p0.initObjects();
    }

    public boolean canTrackAnalytics() {
        return com.outfit7.funnetworks.util.Util.canTrackAnalytics(this);
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        this.mBannerView = (FrameLayout) findViewById(R.id.main_banner_view);
        super.onResume();
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        this.paused = false;
        if (isFullVersion(true)) {
            disableAds();
        }
        resumeAds();
        if (!onResumeHandlers()) {
        }
        getEventBus().fireEvent(-1);
        onResumeInternal();
        if (this.postponedActivityResult != null) {
            final ActivityResult ar = this.postponedActivityResult;
            this.postponedActivityResult = null;
            getUiHandler().post(new Runnable() { // from class: com.outfit7.talkingtom.Main.2
                @Override // java.lang.Runnable
                public void run() {
                    Main.this.onActivityResultAfterResume(ar);
                }
            });
        }
        switch (this.entryType) {
            case COLD_START:
                afterColdStartResume();
                break;
            case HOT_START:
                afterHotStartResume();
                break;
            case PAUSE:
                afterPauseResume();
                break;
            case FOCUS:
                if (hasWindowFocus()) {
                    afterHotStartResume();
                } else {
                    afterPauseResume();
                }
                break;
            default:
                throw new IllegalStateException("Unsupported entry type = " + this.entryType);
        }
        if (!this.watchAnotherDialogShown && getFoodPurchaseHelper() != null && getFoodPurchaseHelper().getWatchAnotherAmount() > 0 && getFoodBuyViewHelper() != null) {
            this.watchAnotherDialogShown = true;
            getFoodPurchaseHelper().setVideoRewardDialog((O7CommonOkAlertDialog) checkAndOpenDialog(1));
            getFoodPurchaseHelper().setWatchAnotherAmount(0);
        } else if (this.clipLoaded && !this.purchaseScreenClosed && getFoodBuyViewHelper() != null && getFoodBuyViewHelper().getBuyView() != null) {
            getFoodBuyViewHelper().getBuyView().purchaseScreenVideoSpinnerSetup(false);
        } else if (!this.purchaseScreenClosed && getFoodBuyViewHelper() != null && getFoodBuyViewHelper().getBuyView() != null) {
            getFoodBuyViewHelper().getBuyState().setWaitClipLoaded(false);
        }
    }

    protected void onResumeInternal() {
        SharedPreferences settings = getSharedPreferences(getPreferencesName(), 0);
        TalkingFriendsApplication.setInDebugMode(settings.getBoolean("debugMode", false) || TalkingFriendsApplication.checkForDebugMode());
        addDebugBtns();
        boolean shouldListenLonger = settings.getBoolean(TalkingFriendsApplication.PREF_LISTEN_LONG, false);
        if (shouldListenLonger) {
            this.framesToCutAdjustFactor = 0.9d;
        } else {
            this.framesToCutAdjustFactor = 0.5d;
        }
        Engine.getEngine().setListenLonger(shouldListenLonger);
        TalkingFriendsApplication.setViolenceAllowed(settings.getBoolean(TalkingFriendsApplication.PREF_VIOLENCE, true));
    }

    protected void showSplash() {
        hideAds();
        this.splashView.show();
        Engine.getEngine().setHideSplashOnNextDraw(true);
    }

    protected void afterColdStartResume() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        showSplash();
        getUiHandler().post(new Runnable() { // from class: com.outfit7.talkingtom.Main.3
            @Override // java.lang.Runnable
            public void run() {
                Main.this.underColdStartSplash();
            }
        });
    }

    protected void afterHotStartResume() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        hideBackground();
        closeCurrentSoftView();
        showSplash();
        getUiHandler().post(new Runnable() { // from class: com.outfit7.talkingtom.Main.4
            @Override // java.lang.Runnable
            public void run() {
                Main.this.underHotStartSplash();
            }
        });
        if (hasWindowFocus()) {
            onFocusGain();
        }
    }

    protected void afterPauseResume() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        underSplashAndResume(true);
        if (hasWindowFocus()) {
            onFocusGain();
        }
    }

    protected void afterPauseResumeUnderAssetsDownloading() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        this.topLevel.setKeepScreenOn(true);
    }

    protected void underColdStartSplash() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        JSoundTouch.init();
        try {
            SoundTouch.setup(getPackageManager().getApplicationInfo(getPackageName(), 0));
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, e.getMessage(), (Throwable) e);
        }
        Engine.getEngine().setupVP8Decoder(R.raw.index, R.raw.animation);
        Engine.getEngine().setSyncLoadSounds(new HashSet(Arrays.asList("yawn_F-01.wav")));
        setVolumeControlStream(3);
        Engine.getEngine().runGUIOnUIThread(getUiHandler());
        Engine.getEngine().cacheAndBegin();
        this.dialogManager = new DialogManager(this);
        getEventBus().addListener(-202, this);
        getEventBus().addListener(-23, this);
        getEventBus().addListener(-26, this);
        FunNetworks.setIapu(hasBoughtAnything());
        this.includeRecorderMenuRid = Integer.valueOf(R.id.softViewPlaceholder);
        this.includeVideoSharingGalleryRid = Integer.valueOf(R.id.softViewPlaceholder);
        this.includeInterstitialRid = Integer.valueOf(R.id.softViewPlaceholder);
        initParentViews(isFullVersion(true), this.IN_APP_BILLING_ID_UPGRADE);
        PushRegistrationObserver pushObserver = new EventFiringPushRegistrationObserver(getEventBus());
        PushHandler.registerObserver(pushObserver);
        this.pushNotifications = new PushNotifications(this);
        this.dialogManager.setPushNotifications(this.pushNotifications);
        this.offersViewHelper = new OffersViewHelper(this, R.id.softViewPlaceholder);
        this.gridManager = new GridManager(this, 0, TalkingFriendsApplication.startupTime);
        this.gridManager.setAdProvidersCallback(new GridManager.AdProvidersCallback() { // from class: com.outfit7.talkingtom.Main.5
            @Override // com.outfit7.funnetworks.grid.GridManager.AdProvidersCallback
            public void setupAdProviders(String adProviderPriority, boolean shouldReset) {
                Main.this.mO7adsManager.setIsLegacyAdsProviderForced();
                if (!O7AdsManager.USE_O7_ADS_LIBRARY) {
                    Main.this.setupAdProviders(adProviderPriority, shouldReset);
                } else {
                    Main.this.mO7adsManager.setupAdProviders(adProviderPriority, shouldReset);
                }
            }
        });
        this.iapPackManager = new IapPackManager(this);
        this.iapPackManager.setup();
        this.foodManager = new FoodManager(this, getEventBus());
        this.foodPurchaseHelper = new FoodPurchaseHelper(this, getEventBus(), this.purchaseManager, this.foodManager, this.iapPackManager);
        this.foodManager.afterPropertiesSet();
        this.foodPurchaseHelper.setBubbleEnabled(false);
        this.foodBuyViewHelper = new FoodBuyViewHelper(this, R.id.softViewPlaceholder, this.iapPackManager, this.foodPurchaseHelper);
        this.sceneManager = new SceneManager(this);
        this.mainState = new StartState(this);
        this.gridManager.setOnGridDownloadedCallback(new GridManager.OnGridDownloadedCallback() { // from class: com.outfit7.talkingtom.Main.6
            private long loadStartTime;

            @Override // com.outfit7.funnetworks.grid.GridManager.OnGridDownloadedCallback
            public void onGridDownloaded(boolean firstInstall, boolean isPush) {
                com.outfit7.funnetworks.util.Logger.debug(Main.TAG, "onGridDownloaded");
                Main.this.iapPackManager.setup();
                Main.this.getInfoWebViewHelper().onGridUpdate();
                if (Main.this.foodManager.isNewState()) {
                    PushHandler.register(Main.this);
                    SharedPreferences settings = Main.this.getSharedPreferences(Main.this.getPackageName() + "_preferences", 0);
                    settings.edit().putBoolean("notifications", true).apply();
                    if (firstInstall) {
                        Main.this.foodPurchaseHelper.rewardFoodPack(FoodPack.FIRST_INSTALL);
                    }
                    Main.this.foodManager.setNewState(false);
                }
                Main.this.foodPurchaseHelper.checkForChangedPurchases();
                VideoSharingGallery.getInstance().loadVideoList(Main.this);
            }

            @Override // com.outfit7.funnetworks.grid.GridManager.OnGridDownloadedCallback
            public void loadingStarted() {
                this.loadStartTime = System.currentTimeMillis();
            }
        });
        this.gridManager.setOnGridReadyCallback(new GridManager.OnGridReadyCallback() { // from class: com.outfit7.talkingtom.Main.7
            @Override // com.outfit7.funnetworks.grid.GridManager.OnGridReadyCallback
            public void onGridReady() {
                com.outfit7.funnetworks.util.Logger.debug(Main.TAG, "onGridReady");
                if (!Main.this.gridManager.isGridIntegrityOK()) {
                    Main.this.foodManager.reportGridHashFailure();
                }
                Main.this.foodPurchaseHelper.processEnqueuedItems();
                Main.this.foodPurchaseHelper.triggerPendingBubble();
                Main.this.foodManager.sendChangesToBackend();
                Main.this.pushNotifications.reRegister();
                Main.this.sceneManager.getBaseScene().afterPreferencesChange();
                Main.this.checkDailyReward();
                Main.this.getInfoWebViewHelper().onGridUpdate();
                Main.this.onGridReady();
            }
        });
        this.gridManager.setOnVideoGalleryReadyCallback(new GridManager.OnVideoGalleryReadyCallback() { // from class: com.outfit7.talkingtom.Main.8
            @Override // com.outfit7.funnetworks.grid.GridManager.OnVideoGalleryReadyCallback
            public void onVideoGalleryReady() {
                com.outfit7.funnetworks.util.Logger.debug("" + this);
                Main.this.sceneManager.getBaseScene().afterPreferencesChange();
            }
        });
        setupPromo();
        underSplashAndResume(false);
    }

    protected void underHotStartSplash() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        this.adManager.newSession();
        underSplashAndResume(false);
    }

    private void underSplashAndResume(boolean resume) {
        if (this.gridManager != null) {
            boolean gotPushNotification = checkAndResetGotPushNotification("gotNotification");
            this.gridManager.gridCheck(gotPushNotification);
            if (!resume) {
                List<String> skus = new ArrayList<>();
                FoodPack[] packs = FoodPack.values();
                for (FoodPack pack : packs) {
                    if (!pack.isFree()) {
                        skus.add(pack.getId());
                    }
                }
                this.purchaseManager.checkBillingSupported(skus);
            }
            if (gotPushNotification) {
                this.foodPurchaseHelper.rewardFoodPack(FoodPack.PUSH);
            }
            boolean invokedFromPush = checkInvokedFromPush();
            if (invokedFromPush) {
                logNotification();
                return;
            }
            this.invokedFromGrid = checkInvokedFromGrid();
            if (this.invokedFromGrid) {
                logGrid();
            } else {
                checkDailyReward();
                logHomeScreen();
            }
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "hasFocus = %s - %s", Boolean.valueOf(hasFocus), this);
        if (hasFocus) {
            onFocusGain();
        } else {
            onFocusLoss();
        }
    }

    protected void onFocusGain() {
        EntryType currentEntryType = this.entryType;
        if (!this.paused) {
            this.entryType = EntryType.FOCUS;
            this.topLevel.setKeepScreenOn(true);
        }
        switch (currentEntryType) {
            case COLD_START:
                onColdStartFocusGain();
                return;
            case HOT_START:
                onHotStartFocusGain();
                return;
            case PAUSE:
                if (this.appSoftPaused) {
                    underSoftPauseFocusGain();
                    return;
                } else {
                    onPauseFocusGain();
                    return;
                }
            case FOCUS:
                onDialogFocusGain();
                return;
            default:
                throw new IllegalStateException("Unsupported entry type = " + this.entryType);
        }
    }

    protected void underAssetDownloadingFocusGain() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        this.topLevel.setKeepScreenOn(true);
        this.splashView.hideNow();
        showAds();
    }

    protected void onColdStartFocusGain() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        hideSplashAndContinue(true);
    }

    protected void onHotStartFocusGain() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        hideSplashAndContinue(false);
    }

    protected void onPauseFocusGain() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        if (!this.started) {
            if (this.hotStart) {
                onHotStartFocusGain();
                return;
            } else {
                onColdStartFocusGain();
                return;
            }
        }
        if (!this.paused) {
            startSession();
            afterPauseSessionStart();
        }
    }

    protected void underSoftPauseFocusGain() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        synchronized (this) {
            if (this.o7RewardCallback != null) {
                this.o7RewardCallback.run();
                this.o7RewardCallback = null;
            }
        }
        this.foodBuyViewHelper.setFoodBuyItemClickEnabled(true);
    }

    public synchronized void registerO7RewardCallback(Runnable r) {
        this.o7RewardCallback = r;
    }

    protected void onDialogFocusGain() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
    }

    protected void onFocusLoss() {
        switch (this.entryType) {
            case PAUSE:
                if (this.appSoftPaused) {
                    underSoftPauseFocusLoss();
                } else {
                    onPauseFocusLoss();
                }
                break;
            case FOCUS:
                onDialogFocusLoss();
                break;
            default:
                this.entryType = EntryType.FOCUS;
                com.outfit7.funnetworks.util.Logger.warning("Unsupported entry type = " + this.entryType);
                break;
        }
    }

    protected void underAssetDownloadingFocusLoss() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
    }

    protected void onPauseFocusLoss() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
    }

    protected void underSoftPauseFocusLoss() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
    }

    protected void onDialogFocusLoss() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
    }

    synchronized void checkDailyReward() {
        SharedPreferences settings = getSharedPreferences(getPreferencesName(), 0);
        SharedPreferences.Editor editor = settings.edit();
        long lastDailyTime = settings.getLong("lastDailyRewardTime", 0L);
        boolean skip = settings.getBoolean("skipDailyReward", true);
        if (System.currentTimeMillis() - lastDailyTime > GridManager.GRID_SHOW_INTERVAL_MILLIS) {
            editor.putLong("lastDailyRewardTime", System.currentTimeMillis());
            if (!skip) {
                this.foodPurchaseHelper.rewardFoodPack(FoodPack.DAILY_REWARD);
            } else {
                editor.putBoolean("skipDailyReward", false);
            }
            editor.apply();
        }
    }

    protected void hideSplashAndContinue(final boolean coldStart) {
        Runnable afterSplashRunner = new Runnable() { // from class: com.outfit7.talkingtom.Main.9
            @Override // java.lang.Runnable
            public void run() {
                if (!Main.this.paused) {
                    if (!coldStart) {
                        if (Main.this.appSoftPaused) {
                            Main.this.afterHotStartSplashUnderSoftPause();
                            return;
                        } else {
                            Main.this.afterHotStartSplash();
                            return;
                        }
                    }
                    Main.this.afterColdStartSplash();
                }
            }
        };
        boolean hideNow = !this.splashView.isVisible() || this.invokedFromGrid || TalkingFriendsApplication.isInDebugMode();
        if (hideNow) {
            afterSplashRunner.run();
        } else {
            this.splashView.runAfterMinWaitTime(afterSplashRunner);
        }
    }

    protected void afterColdStartSplash() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        this.pushNotifications.countAppStarts();
        startSession();
        afterColdStartSessionStart();
        this.started = true;
    }

    protected void afterHotStartSplash() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        startSession();
        afterHotStartSessionStart();
        this.started = true;
    }

    protected void afterHotStartSplashUnderSoftPause() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        startSession();
        this.recorderMenuView.hideView();
        this.videoSharingGalleryView.hideView();
        if (this.promo != null) {
            this.promo.hideView();
        }
        afterHotStartSessionStart();
        this.started = true;
    }

    protected void startSession() {
        Analytics.startSession(this);
        TalkingFriendsApplication.startUsageTimer();
        Offers.init(this);
        synchronized (this) {
            this.o7RewardCallback = null;
        }
        start();
    }

    protected void afterColdStartSessionStart() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        getStateManager().setCurrentState(this.mainState);
        getUiHandler().post(new Runnable() { // from class: com.outfit7.talkingtom.Main.10
            @Override // java.lang.Runnable
            public void run() {
                if (!Main.this.paused) {
                    Main.this.onFirstSceneInit();
                    Main.this.getStateManager().start(-1);
                }
            }
        });
    }

    protected void afterHotStartSessionStart() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        afterColdStartSessionStart();
    }

    protected void afterPauseSessionStart() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        getUiHandler().post(new Runnable() { // from class: com.outfit7.talkingtom.Main.11
            @Override // java.lang.Runnable
            public void run() {
                if (!Main.this.paused) {
                    Main.this.getStateManager().start(-2);
                }
            }
        });
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        boolean consumed = pressBackOnCurrentSoftView();
        if (!consumed && onBackPressedHandlers()) {
            for (MainProxy.OnBackPressedListener listener : this.onBackPressedListeners) {
                if (listener.onBackPressed(this)) {
                    return;
                }
            }
            super.onBackPressed();
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    protected boolean pressBackOnCurrentSoftView() {
        com.outfit7.funnetworks.util.Logger.debug(this + "");
        if (this.shownNewsSoftView != null) {
            return this.shownNewsSoftView.onBackPressed();
        }
        if (this.shownTopSoftView != null) {
            return this.shownTopSoftView.onBackPressed();
        }
        if (this.shownSoftView == null) {
            return false;
        }
        return this.shownSoftView.onBackPressed();
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void softResume() {
        com.outfit7.funnetworks.util.Logger.debug("paused: " + this.paused);
        if (this.paused) {
            this.appSoftPaused = false;
        } else {
            com.outfit7.funnetworks.util.Util.enableImmersiveMode(this);
            super.softResume();
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void softPause() {
        com.outfit7.funnetworks.util.Logger.debug("paused: " + this.paused);
        if (this.paused) {
            this.appSoftPaused = true;
        } else {
            super.softPause();
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        this.paused = true;
        this.entryType = EntryType.PAUSE;
        this.topLevel.setKeepScreenOn(false);
        if (!this.started) {
            onPauseInternalNotStarted();
            return;
        }
        if (!onPauseHandlers()) {
        }
        if (this.appSoftPaused) {
            getEventBus().fireEvent(-7);
            onPauseInternalUnderSoftPause();
        } else {
            getEventBus().fireEvent(-2);
            onPauseInternal();
        }
        pauseAds();
        TalkingFriendsApplication.stopUsageTimer();
        Analytics.endSession(this);
        getFoodBuyViewHelper().getBuyState().removeSetWaitClipLoaded();
        this.sceneManager.getMainScene().removeAdHandClipWatchAnother();
        this.watchAnotherDialogShown = false;
    }

    protected void onPauseInternalUnderAssetDownloading() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
    }

    protected void onPauseInternalNotStarted() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
    }

    protected void onPauseInternal() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        closeAllDialogs();
        stop();
    }

    protected void onPauseInternalUnderSoftPause() {
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        onPauseInternal();
    }

    private static void safedk_Main_onStart_9676e29ea3570374fcd2de5b65dbeb57(Main p0) {
        super.onStart();
        com.outfit7.funnetworks.util.Logger.debug("" + p0);
        p0.getEventBus().fireEvent(-3);
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        com.outfit7.funnetworks.util.Logger.debug("" + this);
        getEventBus().fireEvent(-4);
    }

    protected void restart() {
        this.shouldRestart = true;
        finish();
    }

    private static void safedk_Main_onDestroy_bc4b0988aca6d2c632a52cd00ea8d7d2(Main p0) {
        super.onDestroy();
        com.outfit7.funnetworks.util.Logger.debug("" + p0);
        p0.getEventBus().fireEvent(-6);
        if (!p0.shouldRestart) {
            if (!p0.dontShutdownVM) {
                Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.outfit7.talkingtom.Main.12
                    @Override // java.lang.Thread.UncaughtExceptionHandler
                    public void uncaughtException(Thread thread, Throwable exception) {
                        com.outfit7.funnetworks.util.Logger.debug("==200==", "Uncaught exception on JVM exit.", exception);
                    }
                });
                System.runFinalizersOnExit(true);
                System.exit(0);
                return;
            }
            return;
        }
        Intent intent = new Intent(p0.getIntent());
        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
        safedk_Main_startActivity_7056d77114b8e26a7844f1f4c9ec9d9f(p0, intent);
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        if (this.nSettingsDisabled <= 0 && this.started && !this.appSoftPaused) {
            return super.onPrepareOptionsMenu(menu);
        }
        return false;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.settings) {
            launchSettingsActivity();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public void launchSettingsActivity() {
        launchSettingsActivity(false);
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public void launchSettingsActivity(boolean openTimePicker) {
        Intent settingsActivity = new Intent(this, (Class<?>) Preferences.class);
        safedk_Main_startActivityForResult_6f14e3d9cbc5ed05c962534dd4bbc3b6(this, settingsActivity, 12);
    }

    @Override // com.outfit7.talkingfriends.MainProxy, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if ((this.interstitial == null || !this.interstitial.hasReturned(data)) && this.started) {
            ActivityResult activityResult = new ActivityResult(requestCode, resultCode, data);
            onActivityResultInternal(activityResult);
            if (this.paused) {
                this.postponedActivityResult = activityResult;
            } else {
                onActivityResultAfterResume(activityResult);
            }
        }
    }

    protected void onActivityResultInternal(ActivityResult activityResult) {
        getEventBus().fireEvent(-8, activityResult);
    }

    protected void onActivityResultAfterResume(ActivityResult activityResult) {
        getEventBus().fireEvent(-9, activityResult);
        onActivityResultHandlers(activityResult.getRequestCode(), activityResult.getResultCode(), activityResult.getData());
    }

    private void logHomeScreen() {
        logAppLaunched("homescreen");
    }

    private void logGrid() {
        logAppLaunched("grid");
    }

    private void logNotification() {
        logAppLaunched("notification");
    }

    private void logAppLaunched(String via) {
        Analytics.logEvent("AppLaunched", "launchedVia", via, "childMode", c.jy);
    }

    protected boolean checkInvokedFromGrid() {
        Long tm;
        Bundle extras = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
        if (extras == null || (tm = (Long) extras.get("disableGrid")) == null) {
            return false;
        }
        SharedPreferences startupSettings = getSharedPreferences("startup", 0);
        long lastGrid = startupSettings.getLong("lastGrid", 0L);
        if (lastGrid == tm.longValue()) {
            return false;
        }
        SharedPreferences.Editor editor = startupSettings.edit();
        editor.putLong("lastGrid", tm.longValue());
        editor.apply();
        return true;
    }

    protected boolean checkInvokedFromPush() {
        Bundle extras = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
        if (extras == null || extras.get("disableGrid") != null) {
            return false;
        }
        SharedPreferences startupSettings = getSharedPreferences("startup", 0);
        long lastNotification = startupSettings.getLong("lastNotification", 0L);
        long launchedViaNotification = extras.getLong("launchedViaNotification");
        if (launchedViaNotification == 0 || lastNotification == launchedViaNotification) {
            return false;
        }
        SharedPreferences.Editor editor = startupSettings.edit();
        editor.putLong("lastNotification", launchedViaNotification);
        editor.apply();
        return true;
    }

    protected boolean checkAndResetGotPushNotification(String key) {
        SharedPreferences settings = getSharedPreferences("prefs", 0);
        boolean gotNotification = settings.getBoolean(key, false);
        if (!gotNotification) {
            return false;
        }
        SharedPreferences.Editor editor = settings.edit();
        editor.putBoolean(key, false);
        editor.apply();
        return true;
    }

    public boolean shouldShowGridOnStart() {
        Long tm;
        if (!GridManager.showFreeGridAtStartup(this, false) || messageQueue.getQueueLength() > 0) {
            return false;
        }
        SharedPreferences settings = getSharedPreferences("prefs", 0);
        if (settings.getBoolean("gotNotification", false)) {
            return false;
        }
        Bundle extras = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
        if (extras != null && (tm = (Long) extras.get("disableGrid")) != null) {
            SharedPreferences.Editor editor = settings.edit();
            editor.putLong("disableGridMillis", tm.longValue());
            editor.apply();
            return false;
        }
        return true;
    }

    private void setupPromo() {
        this.premium = new Premium();
        String[] promoImgs = {"promofart", "promobird", "promopie", "promocymbal"};
        int[] promoImgsMs = {2000, 2000, 2000, 2000};
        createPromoView(R.id.softViewPlaceholder, promoImgs, promoImgsMs, getString(R.string.promotext), "market://details?id=com.outfit7.talkingtompro", this.IN_APP_BILLING_ID_UPGRADE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupAdProviders(String providers, boolean shouldReset) {
        if (!isFullVersion(true)) {
            this.adManager.setupAdProviders(providers, shouldReset);
            setupClips();
        }
        if (shouldReset) {
            Offers.init(this);
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public void promoFree() {
        super.promoFree();
        if (this.offersViewHelper != null) {
            checkAndOpenSoftView(2);
        }
    }

    public synchronized void disableSettings() {
        this.nSettingsDisabled++;
    }

    public synchronized void enableSettings() {
        this.nSettingsDisabled--;
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void houseAdClicked() {
    }

    public void loadPremium() {
        if (getResources().getBoolean(R.bool.useFloaters) && !isFullVersion(true) && this.premium != null && !isFullVersion(true)) {
            this.premium.loadAd();
        }
    }

    public boolean showPremium(String position) {
        return showPremium(position, new Premium.Listener() { // from class: com.outfit7.talkingtom.Main.13
            @Override // com.outfit7.talkingfriends.ad.premium.Premium.Listener
            public void adExpanded() {
                com.outfit7.funnetworks.util.Logger.debug("==010==", "adExpanded");
                Main.this.softPause();
            }

            @Override // com.outfit7.talkingfriends.ad.premium.Premium.Listener
            public void adContracted() {
                com.outfit7.funnetworks.util.Logger.debug("==010==", "adContracted");
                Main.this.softResume();
            }
        });
    }

    public boolean showPremium(String position, Premium.Listener listener) {
        if (isFullVersion(true) || this.premium == null || isFullVersion(true)) {
            return false;
        }
        return this.premium.showAd(position, listener);
    }

    public void hidePremium() {
        if (!isFullVersion(true)) {
            this.premium.hideAd(true);
        }
    }

    public void hidePremium(boolean force) {
        if (!isFullVersion(true)) {
            this.premium.hideAd(force);
        }
    }

    public boolean hasPremium(String position) {
        if (isFullVersion(true)) {
            return false;
        }
        return this.premium.hasAd(position);
    }

    public void hideFloater() {
        this.mainState.hideFloater();
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean canShowInterstitial() {
        return true;
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public boolean showInterstitial(final String from, final String to) {
        boolean z = false;
        com.outfit7.funnetworks.util.Logger.info("InterstitialFetchManager", "Attempting to show interstitial from scene %s to scene %s", from, to);
        if (Engine.getEngine().getRecorder().isRecording()) {
            com.outfit7.funnetworks.util.Logger.info("InterstitialFetchManager", "Skip showing interstitial - recording in progress");
        } else if (!isFullVersion(true)) {
            final boolean[] success = {false};
            synchronized (success) {
                runOnUiThread(new Runnable() { // from class: com.outfit7.talkingtom.Main.14
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!O7AdsManager.USE_O7_ADS_LIBRARY) {
                            success[0] = Main.this.interstitial.showAd();
                        } else {
                            success[0] = O7Ads.getInterstitialFetchManager().showInterstitial(from, to);
                        }
                        synchronized (success) {
                            success.notify();
                        }
                    }
                });
                if (!com.outfit7.funnetworks.util.Util.isUiThread()) {
                    try {
                        success.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                z = success[0];
            }
        }
        return z;
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public boolean isInterstitialAutoPlayEnabled() {
        return false;
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public GridManager getGridManager() {
        return this.gridManager;
    }

    public PushNotifications getPushNotifications() {
        return this.pushNotifications;
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public AdManager getAdManager() {
        return this.adManager;
    }

    public SceneManager getSceneManager() {
        return this.sceneManager;
    }

    public StartState getMainState() {
        return this.mainState;
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    protected Bitmap getBackgroundBitmap(BitmapProxy bmProxy) {
        return bmProxy.getBitmap();
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    protected Bitmap.Config getBackgroundImageConfig() {
        return Bitmap.Config.ARGB_8888;
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    protected void hideInterstitial() {
        if (!O7AdsManager.USE_O7_ADS_LIBRARY && this.interstitial != null) {
            this.interstitial.hideAd();
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void gotPoints(OfferProvider offerProvider, int points) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Got " + points + " points from offers provider: " + offerProvider);
        if (points >= offerProvider.getMinPoints()) {
            offerProvider.spendPoints(points);
            SharedPreferences settings = getSharedPreferences(getPreferencesName(), 0);
            SharedPreferences.Editor editor = settings.edit();
            String enabled = "true" + Util.getUDID(this, false);
            try {
                MessageDigest md = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
                md.update(enabled.getBytes());
                String expected = Util.byteArray2Hex(md.digest());
                editor.putString(PREF_UNLOCK, expected);
                editor.apply();
                unlockCommon();
                this.eventTracker.logEvent(EventTrackerCommonEvents.eventOffersExt, "p2", offerProvider.getProviderID());
                Analytics.logEvent("offers_rewardReceived", "offers_offersProvider", offerProvider);
            } catch (NoSuchAlgorithmException e) {
                com.outfit7.funnetworks.util.Logger.error(TAG, "" + e, (Throwable) e);
            }
        }
    }

    public boolean isUnlocked() {
        SharedPreferences settings = getSharedPreferences(getPreferencesName(), 0);
        String pref = settings.getString(PREF_UNLOCK, "");
        String enabled = "true" + Util.getUDID(this, false);
        try {
            MessageDigest md = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
            md.update(enabled.getBytes());
            String expected = Util.byteArray2Hex(md.digest());
            return pref.equals(expected);
        } catch (NoSuchAlgorithmException e) {
            return false;
        }
    }

    private void unlock() {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Unlocking app with IAP");
        disableAds();
        unlockCommon();
        if (this.foodBuyViewHelper != null && this.foodBuyViewHelper.isShown()) {
            this.foodBuyViewHelper.close();
        }
        if (this.sceneManager != null) {
            this.sceneManager.getBaseScene().afterPreferencesChange();
        }
        Analytics.logEvent("UpgradeCompleted", new Object[0]);
    }

    private void unlockCommon() {
        NotifyMessage bubble = new NotifyMessage(this, false);
        bubble.setCustomBackground(true, R.drawable.dialog_background);
        bubble.setCustomFont(getString(R.string.info_web_screen_extra_bold_typeface), getString(R.string.info_web_screen_semi_bold_typeface));
        bubble.addMsg(MsgElt.MessageType.REWARD_BUBBLE, R.drawable.snack_popup_infinite, String.format("%s ", getString(R.string.iap_pack_unlimited)), com.outfit7.funnetworks.util.Util.drawableToBitmap(getResources().getDrawable(R.drawable.snack_popup_infinite)));
        bubble.shouldHaveSmallerText(true);
        bubble.queueOnStoppedQueue = true;
        messageQueue.addMessage(bubble);
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public boolean isFullVersion(boolean considerBoughtAnything) {
        if (hasBoughtUnlimited()) {
            return true;
        }
        return considerBoughtAnything && hasBoughtAnything();
    }

    public boolean hasBoughtUnlimited() {
        if (isIAPU()) {
            return true;
        }
        if (this.purchaseManager == null) {
            return false;
        }
        Set<String> boughtIds = this.purchaseManager.getBoughtIapIds();
        return boughtIds != null && boughtIds.contains(FoodPack.UNLIMITED.getId());
    }

    private boolean hasBoughtAnything() {
        Set<String> boughtIds = this.purchaseManager.getBoughtIapIds();
        return (boughtIds == null || boughtIds.isEmpty()) ? false : true;
    }

    private boolean isIAPU() {
        String paidAppId = com.outfit7.funnetworks.util.Util.getAppId(getPackageName(), false);
        if (com.outfit7.funnetworks.util.Util.isO7SignedApp(this, paidAppId)) {
            return true;
        }
        if (this.purchaseManager == null) {
            return false;
        }
        Set<String> boughtIds = this.purchaseManager.getBoughtIapIds();
        return boughtIds != null && boughtIds.contains(this.IN_APP_BILLING_ID_UPGRADE);
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case -202:
                PurchaseStateChangeData data = (PurchaseStateChangeData) eventData;
                onPurchase(data);
                return;
            case -26:
                com.outfit7.funnetworks.util.Logger.debug(TAG, "MANUAL_NEWS_BUTTON_READY: " + eventData);
                RelativeLayout gridLayout = (RelativeLayout) findViewById(R.id.gridButtonLayout);
                if (eventData != null) {
                    gridLayout.setVisibility(0);
                    if (this.promoGridButtonController != null) {
                        this.promoGridButtonController.update();
                        return;
                    }
                    return;
                }
                gridLayout.setVisibility(8);
                return;
            case CommonEvents.NEWS_READY /* -23 */:
                com.outfit7.funnetworks.util.Logger.debug(TAG, "NEWS_READY: " + eventData);
                boolean ready = ((Boolean) eventData).booleanValue();
                if (ready && getSceneManager().getBaseScene().isEntered() && !getSceneManager().getMainScene().isFoodAnimationPlaying() && getAutoNewsReady() && this.gridManager.getAgeGateInfo().getAgeGateState() != AgeGateState.AGE_GATE_NEVER_USED) {
                    openAutoNews();
                    return;
                }
                return;
            default:
                throw new IllegalStateException("Unknown eventId=" + eventId);
        }
    }

    private void onPurchase(PurchaseStateChangeData data) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Purchase state change: " + data);
        switch (data.getPurchaseState()) {
            case PURCHASED:
                String id = data.getItemId();
                if (id.equals(FoodPack.UNLIMITED.getId()) || id.equals(this.IN_APP_BILLING_ID_UPGRADE)) {
                    unlock();
                    this.eventTracker.logEvent(EventTrackerCommonEvents.eventIap, "p1", "food", "p2", data.getItemId());
                } else {
                    disableAds();
                }
                break;
            case ERROR:
                checkAndOpenDialog(CommonDialogs.BILLING_ERROR);
                break;
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public boolean isFloater(Set<String> keywords) {
        if (keywords == null) {
            return false;
        }
        return keywords.contains("o7_ad_pos_idle_anims");
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public int getFlurryExchangeRate() {
        return offersPointsDivisor() * 10;
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public Map<Integer, Dialog> getShownDialogs() {
        return this.dialogManager.getShownDialogs();
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    protected SoftViewHelper resolveSoftView(int id) {
        switch (id) {
            case 2:
                return this.offersViewHelper;
            case 3:
                this.foodBuyViewHelper.setShowNoAdsInstrucions(false);
                return this.foodBuyViewHelper;
            case 4:
                this.foodBuyViewHelper.setShowNoAdsInstrucions(true);
                return this.foodBuyViewHelper;
            default:
                return super.resolveSoftView(id);
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public SoftViewHelper checkAndOpenSoftView(int id) {
        SoftViewHelper softView;
        com.outfit7.funnetworks.util.Logger.debug("id: " + id + ", started = " + this.started + ", paused = " + this.paused + ", appSoftPaused = " + this.appSoftPaused);
        if ((id != -14 || getShownDialogs().size() <= 0) && this.started && !this.paused) {
            if (this.appSoftPaused && (this.shownSoftView != null || this.shownNewsSoftView == null)) {
                return null;
            }
            if ((!Engine.getEngine().getHideSplashOnNextDraw() || id != -14) && (softView = resolveSoftView(id)) != null) {
                if (id == -1) {
                    getEventTracker().logEvent(EventTrackerEvents.eventScreenInfoEnter, new String[0]);
                }
                if (id == -5 || id == -6 || id == 3 || id == 4) {
                    getEventTracker().logEvent(EventTrackerEvents.eventScreenPurchaseEnter, new String[0]);
                }
                if (!softView.canShow()) {
                    return null;
                }
                if ((softView instanceof OffersViewHelper) && ((OffersViewHelper) softView).hasOwnUI()) {
                    ((OffersViewHelper) softView).startUI();
                    return softView;
                }
                softPause();
                softView.show();
                if (id != -14) {
                    this.shownSoftView = softView;
                    return softView;
                }
                this.shownNewsSoftView = softView;
                return softView;
            }
            return null;
        }
        return null;
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public void checkAndCloseSoftView(int id) {
        com.outfit7.funnetworks.util.Logger.debug("id: " + id);
        SoftViewHelper softView = resolveSoftView(id);
        if (softView != null) {
            if (id == -1) {
                getEventTracker().logEvent(EventTrackerEvents.eventScreenInfoExit, new String[0]);
            }
            softView.hide();
            if (id != -14) {
                this.shownSoftView = null;
            } else {
                this.shownNewsSoftView = null;
            }
            if (this.started) {
                if (this.paused) {
                    this.appSoftPaused = false;
                    return;
                }
                State changeToState = getStateAfterSoftViewClose(id);
                if (changeToState != null) {
                    getStateManager().changeState(changeToState);
                }
                if ((id == -14 && this.shownSoftView != null) || (id == -14 && this.shownTopSoftView != null)) {
                    this.appSoftPaused = true;
                } else {
                    softResume();
                }
                afterSoftViewHidden(id);
            }
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public void hasPromoLaunchedAnything(boolean hasLaunchedAnything) {
        if (!hasLaunchedAnything) {
            showInterstitial(InterstitialTransitionScene.SCENE_PROMO, InterstitialTransitionScene.SCENE_MAIN);
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    protected void afterSoftViewHidden(int id) {
        super.afterSoftViewHidden(id);
        switch (id) {
            case 3:
            case 4:
                getEventTracker().logEvent(EventTrackerEvents.eventScreenPurchaseExit, new String[0]);
                this.foodManager.sendChangesToBackend();
                getFoodBuyViewHelper().getBuyState().removeSetWaitClipLoaded();
                this.purchaseScreenClosed = true;
                break;
        }
    }

    public boolean isShopToysUrl(String link) {
        String first;
        String second;
        if (link == null) {
            return false;
        }
        Uri openUri = Uri.parse(link);
        String redirectUrl = openUri.getQueryParameter("redirectUrl");
        if (redirectUrl == null) {
            return false;
        }
        Uri redirectUri = Uri.parse(redirectUrl);
        String scheme = redirectUri.getScheme();
        if (!scheme.equals("o7talkingapp")) {
            return false;
        }
        String o7Url = redirectUri.toString();
        Uri uri = Uri.parse(o7Url);
        if (uri == null || (first = uri.getHost()) == null) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (!first.equals(TJAdUnitConstants.String.VIDEO_INFO) || pathSegments == null || pathSegments.size() != 1 || (second = pathSegments.get(0)) == null) {
            return false;
        }
        return second.equals("shop");
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback, com.outfit7.talkingfriends.ad.postitial.PostitialCallback
    public Main getActivity() {
        return this;
    }

    @Override // com.outfit7.talkingfriends.gui.view.nonwardrobe.OffersViewHelper.NonWardrobeOffersCallback
    public void checkAndCloseOffersView() {
        checkAndCloseSoftView(2);
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    protected void videoGalleryHidden() {
        showInterstitial(InterstitialTransitionScene.SCENE_VIDEO_GALLERY, InterstitialTransitionScene.SCENE_MAIN);
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    protected void recorderMenuHidden() {
        showInterstitial(InterstitialTransitionScene.SCENE_SHARE_RECORDING, InterstitialTransitionScene.SCENE_MAIN);
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public void toggleBubble(boolean toggle) {
        if (toggle) {
            this.foodPurchaseHelper.triggerPendingBubble();
        } else {
            this.foodPurchaseHelper.setBubbleEnabled(false);
        }
    }

    public FoodManager getFoodManager() {
        return this.foodManager;
    }

    public FoodBuyViewHelper getFoodBuyViewHelper() {
        return this.foodBuyViewHelper;
    }

    public FoodPurchaseHelper getFoodPurchaseHelper() {
        return this.foodPurchaseHelper;
    }

    private void addDebugBtns() {
    }

    /* JADX INFO: renamed from: com.outfit7.talkingtom.Main$15, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass15 implements View.OnClickListener {
        AnonymousClass15() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingtom.Main$15$1] */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            new Thread() { // from class: com.outfit7.talkingtom.Main.15.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Main.this.showInterstitial(InterstitialTransitionScene.SCENE_WILDCARD, InterstitialTransitionScene.SCENE_WILDCARD);
                }
            }.start();
        }
    }

    /* JADX INFO: renamed from: com.outfit7.talkingtom.Main$16, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass16 implements View.OnClickListener {
        AnonymousClass16() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Main.this.launchSettingsActivity();
        }
    }

    /* JADX INFO: renamed from: com.outfit7.talkingtom.Main$17, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass17 implements View.OnClickListener {
        AnonymousClass17() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Main.this.loadClip();
            Main.this.startClip();
        }
    }

    public void loadClip() {
        com.outfit7.funnetworks.util.Logger.debug(TAG_ADS, "loadClip()");
        if (O7AdsManager.USE_O7_ADS_LIBRARY) {
            this.mO7adsManager.fetchRewarded(getActivity());
        } else {
            this.clipManager.loadClip();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.outfit7.talkingtom.Main$18] */
    @Override // com.outfit7.talkingfriends.MainProxy
    public void startClip() {
        com.outfit7.funnetworks.util.Logger.debug(TAG_ADS, "showClip()");
        this.clipStarted = true;
        if (O7AdsManager.USE_O7_ADS_LIBRARY) {
            this.mO7adsManager.showRewarded(getActivity());
        } else {
            new Thread() { // from class: com.outfit7.talkingtom.Main.18
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Main.this.clipManager.showClip();
                }
            }.start();
        }
    }

    @Override // com.outfit7.talkingfriends.MainProxy
    public void gotClipPoints(final String clipProviderID, final int points) {
        com.outfit7.funnetworks.util.Logger.debug(TAG_ADS, "gotClipPoints from: " + clipProviderID + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + points);
        if (points <= 0) {
            EventTracker eventTracker = this.eventTracker;
            String[] strArr = EventTrackerEvents.eventFailVideoOffers;
            String[] strArr2 = new String[6];
            strArr2[0] = "p1";
            strArr2[1] = this.videoClickOnHand ? "hand" : "iap";
            strArr2[2] = "p2";
            strArr2[3] = clipProviderID;
            strArr2[4] = "p3";
            strArr2[5] = this.previousVideoOfferedCounter + "";
            eventTracker.logEvent(strArr, strArr2);
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingtom.Main.19
            @Override // java.lang.Runnable
            public void run() {
                Main.this.foodPurchaseHelper.rewardOfferFood(clipProviderID, points);
                Analytics.logEvent("clips_rewardReceived", "clips_clipsProvider", clipProviderID);
                Main.this.eventTracker.logEvent(EventTrackerCommonEvents.eventClips, "p1", "food", "p2", clipProviderID, "p3", points + "", "p4", Main.this.foodManager.getNumber() + "");
                EventTracker eventTracker2 = Main.this.eventTracker;
                String[] strArr3 = EventTrackerEvents.eventCompleteVideoOffers;
                String[] strArr4 = new String[6];
                strArr4[0] = "p1";
                strArr4[1] = Main.this.videoClickOnHand ? "hand" : "iap";
                strArr4[2] = "p2";
                strArr4[3] = clipProviderID;
                strArr4[4] = "p3";
                strArr4[5] = Main.this.previousVideoOfferedCounter + "";
                eventTracker2.logEvent(strArr3, strArr4);
                if (Main.this.watchAnotherDialogShown || Main.this.getFoodPurchaseHelper() == null || Main.this.paused || Main.this.getFoodPurchaseHelper().getWatchAnotherAmount() <= 0 || Main.this.getFoodBuyViewHelper() == null) {
                    if (!Main.this.clipLoaded || Main.this.purchaseScreenClosed || Main.this.paused || Main.this.getFoodBuyViewHelper() == null || Main.this.getFoodBuyViewHelper().getBuyView() == null) {
                        if (!Main.this.purchaseScreenClosed && !Main.this.paused && Main.this.getFoodBuyViewHelper() != null && Main.this.getFoodBuyViewHelper().getBuyView() != null) {
                            Main.this.getFoodBuyViewHelper().getBuyState().setWaitClipLoaded(false);
                            return;
                        }
                        return;
                    }
                    Main.this.getFoodBuyViewHelper().getBuyView().purchaseScreenVideoSpinnerSetup(false);
                    return;
                }
                Main.this.watchAnotherDialogShown = true;
                Main.this.getFoodPurchaseHelper().setVideoRewardDialog((O7CommonOkAlertDialog) Main.this.checkAndOpenDialog(1));
                Main.this.getFoodPurchaseHelper().setWatchAnotherAmount(0);
            }
        });
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void gotClipPoints(ClipProvider clipProvider, int points) {
        gotClipPoints(clipProvider.getProviderID(), points);
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void clipLoaded(String providerBackendIdentifier) {
        com.outfit7.funnetworks.util.Logger.debug(TAG_ADS, "clipLoaded()");
        runOnUiThread(new Runnable() { // from class: com.outfit7.talkingtom.Main.20
            @Override // java.lang.Runnable
            public void run() {
                Main.this.clipLoaded = true;
                if (Main.this.getFoodBuyViewHelper() != null) {
                    FoodBuyState foodBuyState = Main.this.getFoodBuyViewHelper().getBuyState();
                    boolean isHandlerStarted = foodBuyState != null && foodBuyState.isHandlerStarted();
                    com.outfit7.funnetworks.util.Logger.debug("==CLIP_ERROR==", "Main -> foodBuyState = " + foodBuyState);
                    com.outfit7.funnetworks.util.Logger.debug("==CLIP_ERROR==", "Main -> isHandler = " + isHandlerStarted);
                    com.outfit7.funnetworks.util.Logger.debug("==CLIP_ERROR==", "Main -> purchaseScreenClosed = " + Main.this.purchaseScreenClosed);
                    if (foodBuyState != null && isHandlerStarted) {
                        foodBuyState.removeSetWaitClipLoaded();
                        if (!Main.this.purchaseScreenClosed) {
                            foodBuyState.setWaitClipLoaded(Main.this.clipLoaded);
                            return;
                        }
                        return;
                    }
                }
                if (Main.this.sceneManager != null && Main.this.sceneManager.getMainScene() != null && Main.this.sceneManager.getMainScene().isHandlerStarted()) {
                    Main.this.sceneManager.getMainScene().removeAdHandClipWatchAnother();
                    if (Main.this.purchaseScreenClosed && Main.this.adHandStarted) {
                        Main.this.sceneManager.getMainScene().adHandClipWatchAnother(Main.this.clipLoaded);
                    }
                }
            }
        });
    }

    public void setClipLoaded(boolean clipLoaded) {
        this.clipLoaded = clipLoaded;
    }

    public void setPurchaseScreenClosed(boolean purchaseScreenClosed) {
        this.purchaseScreenClosed = purchaseScreenClosed;
    }

    public boolean isPurchaseScreenClosed() {
        return this.purchaseScreenClosed;
    }

    public void setAdHandStarted(boolean adHandStarted) {
        this.adHandStarted = adHandStarted;
    }

    public boolean getAdHandStarted() {
        return this.adHandStarted;
    }

    public boolean isClipLoaded() {
        return this.clipLoaded;
    }

    public int getVideoOfferedCounter() {
        return this.videoOfferedCounter;
    }

    public void setVideoOfferedCounter(int videoOfferedCounter) {
        this.videoOfferedCounter = videoOfferedCounter;
    }

    public boolean isVideoClickOnHand() {
        return this.videoClickOnHand;
    }

    public void setVideoClickOnHand(boolean videoClickOnHand) {
        this.videoClickOnHand = videoClickOnHand;
    }

    public void setPreviousVideoOfferedCounter(int previousVideoOfferedCounter) {
        this.previousVideoOfferedCounter = previousVideoOfferedCounter;
    }

    @Override // com.outfit7.talkingfriends.MainProxy, com.outfit7.talkingfriends.ad.AdInterfaces.AdManagerCallback
    public void forceGridCheck() {
        this.gridManager.gridCheck(true);
    }

    public void setWatchAnotherDialogShown(boolean watchAnotherDialogShown) {
        this.watchAnotherDialogShown = watchAnotherDialogShown;
    }
}
