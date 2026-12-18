package com.outfit7.talkingfriends.ad;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.my.target.ah;
import com.my.target.i;
import com.outfit7.ads.R;
import com.outfit7.ads.barcode.AdBarcodePainter;
import com.outfit7.ads.utils.preferences.AdsPreferenceUtil;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.o7interstitial.O7InterstitialViewHelper;
import com.outfit7.funnetworks.tracker.EventTracker;
import com.outfit7.funnetworks.util.Connectivity;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.funnetworks.util.agegate.AgeGateUtil;
import com.outfit7.talkingfriends.ActivityCallbacks;
import com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial;
import com.outfit7.talkingfriends.ad.premium.Premium;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.outfit7.talkingfriends.gui.O7AdLabelImageView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;
import com.tonyodev.fetch.FetchService;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseAdManager extends CommonAdManager {
    public static final String AD_PROVIDER_ADX_13PLUS = "adx-13plus";
    public static final String AD_PROVIDER_ADX_2ND = "adx-2nd";
    public static final String AD_PROVIDER_FB = "facebook";
    public static final String AD_PROVIDER_INMOBI_13PLUS = "InMobi-13plus";
    public static final String AD_PROVIDER_IQZONE = "iqzone";
    public static final String AD_PROVIDER_JINKE = "jinke";
    public static final String AD_PROVIDER_MOPUB = "mopub";
    public static final String AD_PROVIDER_MOPUB_TWITTER = "mopub-twitter";
    public static final String AD_PROVIDER_SMAATO = "smaato";
    public static final String AD_PROVIDER_SMAATO_13PLUS = "smaato-13plus";
    public static final String AD_PROVIDER_SMAATO_2ND = "smaato-2nd";
    private static final String AD_STATS_FILE_NAME = "com.outfit7.talkingfriends.ad.AdManager.AdStats";
    public static final int AGE_GATE_CANCELLED = 3;
    public static final int AGE_GATE_FAILED = 2;
    public static final int AGE_GATE_NEVER_USED = 0;
    public static final int AGE_GATE_PASSED = 1;
    private static final long FIXED_AD_REFRESH_TIMEOUT = 10000;
    public static final String GRID_ORDER = "Grid defined";
    public static final boolean IS_FAKE = false;
    private static final long NO_WORKING_AD_PROVIDER_REFRESH_INTERVAL = 5000;
    public static final int TYPE_BANNER = 0;
    public static final int TYPE_INTERSTITIAL = 1;
    public static final int TYPE_INTERSTITIAL_VIDEO = 2;
    public static final int TYPE_REWARDED_VIDEO = 3;
    public static final int TYPE_VPAID_INTERSTITIAL = 4;
    public static final int TYPE_VPAID_REWARDED = 5;
    private static List<String> _s2sProviders;
    private static AdManagerCallback adManagerCallback;
    private static boolean adTrackingDisabled;
    public static Handler bannerHandler;
    private static final HandlerThread bannerHandlerThread;
    private static Handler handler;
    private static Set<AdProvider> lastAdProviders;
    private static int nRunning;

    @Deprecated
    public static List<String> s2sProviders;
    private int adHeightLP;
    private int adHeightPX;
    public int adLabelHeight;
    private AdInterfaces.AdLabelListener adLabelListener;
    private List<AdProvider> adProviders;
    private AdRoller adRefresher;
    private AdStats adStats;
    private Object adStatsMonitor;
    private int adWidthLP;
    private int adWidthPX;
    public boolean adsAtBottom;
    private boolean bannerExpanded;
    private int currAdLabelHeight;
    private AdProvider currAdProvider;
    private EventTracker eventTracker;
    private boolean forceLoadNewAd;
    private boolean hardwareAccelOff;
    private BaseInterstitial interstitial;
    private boolean isBannerDisabled;
    private boolean isHidden;
    JSONResponse jsonResponse;
    private boolean mInitAdsWithoutGrid;
    private String marketSpecificGridString;
    private Object measureMonitor;
    private int nCycle;
    private int nResumed;
    private int nSetupTasks;
    Map<String, List<AdProvider>> registeredProviders;
    private List<Runnable> runAfterSetupTasksQueue;
    private final Object showFullPageAdMonitor;
    private Condition sleepCond;
    private Lock sleepLock;
    private Toast toast;
    private AdInterfaces.UnityAdManagerCallback unityAdManagerCallback;
    private static final String TAG = Logger.createTag(BaseAdManager.class, "BaseAdManager");
    private static final long APP_START_TIME = System.currentTimeMillis();
    private static final Pattern S2S_PATTERN = Pattern.compile("^s2s:([\\w]+):(\\d+):", 2);
    private static boolean USE_EXTENDED_BARCODE_DEFAULT = true;
    public static final String ALL_AVAILABLE = "All available";
    public static final String AD_PROVIDER_NO_BANNER = "NoBanner";
    public static final String AD_PROVIDER_O7OFFLINE = "o7offline";
    public static final String AD_PROVIDER_OUTFIT7 = "outfit7";
    public static String[] availableProviders = {"Grid defined", ALL_AVAILABLE, AD_PROVIDER_NO_BANNER, AD_PROVIDER_O7OFFLINE, AD_PROVIDER_OUTFIT7};
    public static final String AD_PROVIDER_ADMOB = "adMob";
    public static final String AD_PROVIDER_INMOBI = "InMobi";
    public static final String AD_PROVIDER_NEXAGE = "nexage";
    public static final String AD_PROVIDER_NEXAGE_RTB = "nexage-rtb";
    public static final String AD_PROVIDER_ADX = "adx";
    public static String[] bannerFingerPrints = {AD_PROVIDER_ADMOB, AD_PROVIDER_INMOBI, AD_PROVIDER_O7OFFLINE, AD_PROVIDER_OUTFIT7, "mopub", AD_PROVIDER_NEXAGE, AD_PROVIDER_NEXAGE_RTB, "facebook", AD_PROVIDER_ADX, "s2s:adjapon", "s2s:adsyolo", "s2s:dmg", "s2s:lifestreet", "s2s:nasmedia", "s2s:pml", "s2s:smaato", "s2s:tapsense", "s2s:todacell", "s2s:vserv", "s2s:wapstart"};
    public static long AD_REFRESH_TIMEOUT = 10000;
    public static long INTERSTITIAL_AD_REFRESH_TIMEOUT = 10000;
    private static long AD_MINIMAL_SHOW_DURATION_MILLIS = 10000;
    static long AD_REFRESH_INTERVAL = 30000;
    private static long AD_NEXT_LOAD_INTERVAL = -1;
    private static long AD_INITIAL_LOAD_INTERVAL = -1;
    private static long AD_SLEEP_BEFORE_NEXT_CYCLE = -1;
    private static final HandlerThread handlerThread = new HandlerThread("AdManagerHandlerThread");

    public interface AdManagerCallback extends AdInterfaces.AdManagerCallback {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface FindContentIntercept extends AdInterfaces.FindContentIntercept {
    }

    public interface OnBackPressedListener extends AdInterfaces.OnBackPressedListener {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnWindowFocusChangedListener extends AdInterfaces.OnWindowFocusChangedListener {
    }

    public interface Parameters extends AdParams {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface StartActivityIntercept extends AdInterfaces.StartActivityIntercept {
    }

    static /* synthetic */ int access$2204(BaseAdManager x0) {
        int i = x0.nCycle + 1;
        x0.nCycle = i;
        return i;
    }

    static {
        handlerThread.start();
        handler = new Handler(handlerThread.getLooper());
        _s2sProviders = new ArrayList(Arrays.asList("s2s:smaato:13:{ }", "s2s:smaato_2nd:13:{ }", "s2s:smaato_13plus:13:{ }", "s2s:tapsense:7:{ }", "s2s:taptica:8:{ }", "s2s:vserv:4:{ }", "s2s:inmobi:2:{ }", "s2s:inmobi_13plus:2:{ }", "s2s:inneractive:3:{ }", "s2s:inneractive_13plus:3:{ }", "s2s:cheetah:1:{ }", "s2s:mytarget:2:{ }", "s2s:mobvista:1:{ }", "s2s:zplay:4:{ }", "s2s:openx_13plus:3:{ }", "s2s:mezzomedia:1:{ }", "s2s:mpoint:2:{ }"));
        lastAdProviders = new HashSet();
        bannerHandlerThread = new HandlerThread("BannerHandlerThread");
        bannerHandlerThread.start();
        bannerHandler = new Handler(bannerHandlerThread.getLooper());
    }

    public BaseAdManager(AdManagerCallback adManagerCallback2, int idActiveAd, int idInactiveAd) {
        super(adManagerCallback2, idActiveAd, idInactiveAd);
        this.isBannerDisabled = false;
        this.marketSpecificGridString = "";
        this.mInitAdsWithoutGrid = true;
        this.measureMonitor = new Object();
        this.runAfterSetupTasksQueue = new LinkedList();
        this.sleepLock = new ReentrantLock();
        this.sleepCond = this.sleepLock.newCondition();
        this.isHidden = true;
        this.adStatsMonitor = new Object();
        this.showFullPageAdMonitor = new Object();
        adManagerCallback = adManagerCallback2;
        this.registeredProviders = new HashMap<String, List<AdProvider>>() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.1
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public List<AdProvider> put(String k, List<AdProvider> v) {
                for (AdProvider p : v) {
                    p.setRemoteGridName(k.toLowerCase(Locale.US));
                }
                return (List) super.put(k, v);
            }
        };
        loadAdStats();
    }

    public void setUnityAdManagerCallback(AdInterfaces.UnityAdManagerCallback unityAdManagerCallback) {
        this.unityAdManagerCallback = unityAdManagerCallback;
    }

    public AdInterfaces.UnityAdManagerCallback getUnityAdManagerCallback() {
        return this.unityAdManagerCallback;
    }

    public void setBannerDisabled(boolean value) {
        this.isBannerDisabled = value;
    }

    public RelativeLayout getAdContainer() {
        return (RelativeLayout) adManagerCallback.getActivity().findViewById(R.id.activead);
    }

    private void measureAdView() {
        synchronized (this.measureMonitor) {
            if (this.adWidthLP <= 0) {
                Runnable r = new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (BaseAdManager.this.adWidthLP <= 0) {
                            Display display = BaseAdManager.adManagerCallback.getActivity().getWindowManager().getDefaultDisplay();
                            View activeAdView = BaseAdManager.this.getAdContainer();
                            try {
                                activeAdView.measure(display.getWidth(), display.getHeight());
                                DisplayMetrics metrics = new DisplayMetrics();
                                display.getMetrics(metrics);
                                BaseAdManager.this.adWidthPX = activeAdView.getMeasuredWidth();
                                BaseAdManager.this.adHeightPX = activeAdView.getMeasuredHeight();
                                BaseAdManager.this.adWidthLP = Math.round(activeAdView.getMeasuredWidth() / metrics.density);
                                BaseAdManager.this.adHeightLP = Math.round(activeAdView.getMeasuredHeight() / metrics.density);
                                synchronized (BaseAdManager.this.measureMonitor) {
                                    BaseAdManager.this.measureMonitor.notify();
                                }
                            } catch (IllegalStateException e) {
                            }
                        }
                    }
                };
                if (Util.isUiThread()) {
                    r.run();
                } else {
                    adManagerCallback.getActivity().runOnUiThread(r);
                    try {
                        this.measureMonitor.wait();
                    } catch (InterruptedException e) {
                    }
                }
            }
        }
    }

    public int getAdWidthLP() {
        measureAdView();
        return this.adWidthLP;
    }

    public int getAdHeightLP() {
        measureAdView();
        return this.adHeightLP;
    }

    public int getAdWidthPX() {
        measureAdView();
        return this.adWidthPX;
    }

    public int getAdHeightPX() {
        measureAdView();
        return this.adHeightPX;
    }

    public void onAdLayout() {
        if (this.currAdProvider != null) {
            adjustAdLabel(this.currAdProvider);
        }
    }

    public void registerAdLabelListener(AdInterfaces.AdLabelListener adLabelListener) {
        this.adLabelListener = adLabelListener;
    }

    private void notifyAdLabelChange(int h) {
        if (h != this.currAdLabelHeight) {
            this.currAdLabelHeight = h;
            if (this.adLabelListener != null) {
                this.adLabelListener.adLabelHeightChanged(h);
            }
        }
    }

    public void adjustAdLabel(final AdProvider adProvider) {
        boolean useMargin = adProvider.useAdLabelMargin();
        final C1C c = new C1C();
        synchronized (c) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.3
                @Override // java.lang.Runnable
                public void run() {
                    c.adLabelContainer = BaseAdManager.adManagerCallback.getActivity().findViewById(R.id.adLabelContainer);
                    c.rootAdContainer = (O7AdContainer) BaseAdManager.adManagerCallback.getActivity().findViewById(R.id.adLayout);
                    synchronized (c) {
                        c.notify();
                    }
                }
            });
            if (!Util.isUiThread()) {
                try {
                    c.wait();
                } catch (InterruptedException e) {
                }
            }
        }
        if (isInDebugMode()) {
            this.jsonResponse.ad.useBannerFingerPrinting = true;
        }
        final RelativeLayout barCodeContainer = (RelativeLayout) c.rootAdContainer.findViewById(R.id.adBarCodeContainer);
        int fph = this.jsonResponse.ad.useBannerFingerPrinting ? barCodeContainer.getHeight() : 0;
        getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.4
            @Override // java.lang.Runnable
            public void run() {
                LinearLayout barCode;
                if (!BaseAdManager.this.jsonResponse.ad.useBannerFingerPrinting) {
                    barCodeContainer.setVisibility(8);
                    return;
                }
                barCodeContainer.setBackgroundColor(-16777216);
                barCodeContainer.setVisibility(0);
                boolean useExtendedBarcode = BaseAdManager.this.jsonResponse != null ? BaseAdManager.this.jsonResponse.ad.bannerFingerPrintingUseExtendedBarcode : BaseAdManager.USE_EXTENDED_BARCODE_DEFAULT;
                Logger.debug("==800==", "BaseAdManager useExtendedBarcode = %s", (Object) Boolean.valueOf(useExtendedBarcode));
                if (useExtendedBarcode) {
                    barCode = AdBarcodePainter.setupExtendedBarCode(BaseAdManager.this.getActivity(), adProvider.getFingerPrint(), 0, adProvider.getPayload(), adProvider.getTimestamp());
                } else {
                    barCode = AdBarcodePainter.setupShortBarCode(BaseAdManager.this.getActivity(), adProvider.getFingerPrint());
                }
                barCodeContainer.removeAllViews();
                RelativeLayout relativeLayout = barCodeContainer;
                if (barCode != null) {
                    relativeLayout.addView(barCode);
                }
            }
        });
        if (!this.jsonResponse.adLabel && !isInDebugMode()) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.5
                @Override // java.lang.Runnable
                public void run() {
                    c.adLabelContainer.setVisibility(8);
                    c.rootAdContainer.calcLayout();
                }
            });
            notifyAdLabelChange(0);
            return;
        }
        int lh = this.adLabelHeight;
        if (lh == 0) {
            notifyAdLabelChange(0);
            return;
        }
        final View adView = getAdContainer();
        Display display = getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        RelativeLayout.LayoutParams lp = (RelativeLayout.LayoutParams) adView.getLayoutParams();
        lp.topMargin = this.adsAtBottom ? lh : 0;
        int w = (int) (adProvider.getWidth() * metrics.density);
        int h = ((int) ((adProvider.getWidth() == 728 ? 90 : 50) * metrics.density)) + fph;
        int sw = lp.width;
        int sh = lp.height;
        int adLabelMarginTop = this.adsAtBottom ? sh - h : h;
        int adLabelMarginLeft = (w - sw) / (-2);
        int marginTop = useMargin ? adLabelMarginTop : 0;
        int marginLeft = useMargin ? adLabelMarginLeft : 0;
        RelativeLayout.LayoutParams lpLabel = (RelativeLayout.LayoutParams) c.adLabelContainer.getLayoutParams();
        lpLabel.topMargin = marginTop;
        lpLabel.bottomMargin = -marginTop;
        lpLabel.leftMargin = marginLeft;
        lpLabel.rightMargin = marginLeft;
        getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.6
            @Override // java.lang.Runnable
            public void run() {
                c.adLabelContainer.setVisibility(0);
                c.adLabelContainer.requestLayout();
                adView.requestLayout();
                c.rootAdContainer.calcLayout();
            }
        });
        notifyAdLabelChange(lh);
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.BaseAdManager$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class C1C {
        View adLabelContainer;
        O7AdContainer rootAdContainer;

        C1C() {
        }
    }

    public boolean getUseExtendedBarcode() {
        return this.jsonResponse != null ? this.jsonResponse.ad.bannerFingerPrintingUseExtendedBarcode : USE_EXTENDED_BARCODE_DEFAULT;
    }

    private void setupAdContainer() {
        setupAdContainer(0, 0);
    }

    private void setupAdContainer(int w, int h) {
        final View adView = getAdContainer();
        if (Build.VERSION.SDK_INT >= 11 && !this.hardwareAccelOff) {
            this.hardwareAccelOff = true;
            getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.7
                @Override // java.lang.Runnable
                public void run() {
                    adView.setLayerType(1, null);
                }
            });
        }
        Display display = getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        RelativeLayout.LayoutParams lp = (RelativeLayout.LayoutParams) adView.getLayoutParams();
        if (w == 0) {
            w = metrics.widthPixels;
        }
        lp.width = w;
        lp.height = (int) (((float) lp.width) >= 728.0f * metrics.density ? 90.0f * metrics.density : 50.0f * metrics.density);
        final O7AdLabelImageView adLabelImageView = (O7AdLabelImageView) adManagerCallback.getActivity().findViewById(R.id.adLabel);
        adLabelImageView.adHeight = lp.height;
        getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.8
            @Override // java.lang.Runnable
            public void run() {
                adView.requestLayout();
                adLabelImageView.requestLayout();
            }
        });
    }

    public boolean isAgeGateOptIn() {
        boolean ageGateOptIn = getActivity().getSharedPreferences("prefs", 0).getBoolean(GridManager.JSON_AGE_OPT_IN, false);
        return ageGateOptIn;
    }

    public void setInterstitial(BaseInterstitial interstitial) {
        this.interstitial = interstitial;
    }

    public void setMarketSpecificGridString(String marketSpecificGridString) {
        if (marketSpecificGridString == null) {
            marketSpecificGridString = "";
        }
        this.marketSpecificGridString = marketSpecificGridString;
    }

    public String getMarketSpecificGridString() {
        return this.marketSpecificGridString;
    }

    public static AdManagerCallback getAdManagerCallback() {
        return adManagerCallback;
    }

    public Activity getActivity() {
        return adManagerCallback.getActivity();
    }

    public void softResume() {
        adManagerCallback.softResume();
    }

    public void softPause() {
        adManagerCallback.softPause();
    }

    public boolean isAppSoftPaused() {
        return adManagerCallback.isAppSoftPaused();
    }

    public boolean isInDebugMode() {
        return adManagerCallback.isInDebugMode();
    }

    public void removeOtherViews() {
        adManagerCallback.removeOtherViews();
    }

    public void houseAdClicked() {
        adManagerCallback.houseAdClicked();
    }

    public void incMenuDisabled() {
        adManagerCallback.incMenuDisabled();
    }

    public void decMenuDisabled() {
        adManagerCallback.decMenuDisabled();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class JSONResponse implements NonObfuscatable {
        public boolean adLabel;
        public boolean cmads;
        public int adRefreshInterval = (int) (BaseAdManager.AD_REFRESH_INTERVAL / 1000);
        public int adLoadTimeout = 10;
        public List<Integer> adProviderWeights = new ArrayList();
        public List<String> adProviderPriority = new ArrayList();
        public int adParallelRequests = 1;
        public int adParallelWaitTime = 5;
        public boolean gatherAdStats = false;
        public long adFullScreenTimespan = 300;
        public Ad ad = new Ad();
        public String ip = null;

        /* JADX INFO: loaded from: classes.dex */
        public static class Ad implements NonObfuscatable {
            public int adMinimalShowDuration = (int) (BaseAdManager.AD_MINIMAL_SHOW_DURATION_MILLIS / 1000);
            public int adNextLoadInterval = -1;
            public int adInitialLoadInterval = -1;
            public List<String> adSkipInitially = new ArrayList();
            public boolean adUseMoPubFailOverURL = true;
            public int sleepBeforeNextCycle = -1;
            public List<String> s2sTemplateURLs = new ArrayList();
            public boolean s2sUseBuiltInBrowser = true;
            public boolean s2sDisableDownloadManager = false;
            public boolean useBannerFingerPrinting = false;

            @JsonProperty("bFPUEB")
            public boolean bannerFingerPrintingUseExtendedBarcode = true;
            public long adDelayFirstInterstitialCallSec = 30;

            @JsonProperty("bLTS")
            public int bannerLoadTimeoutSeconds = -1;

            @JsonProperty("iLTS")
            public int interstitialLoadTimeoutSeconds = -1;

            @JsonProperty("pWA")
            public boolean UCB_personalizedWaterfallActive = false;

            @JsonProperty("sWA")
            public boolean UCB_secondaryWaterfallActive = false;

            @JsonProperty("u")
            public U u = new U();

            @JsonProperty("tTWFATSS")
            public int timeToWaitForAdToShowSeconds = 3;

            @JsonProperty("cETMS")
            public long connectionEstablishedTimeoutMilliseconds = 10000;

            @JsonProperty("sTMS")
            public long socketTimeoutMilliseconds = 10000;

            public static class U implements NonObfuscatable {

                @JsonProperty("nRI")
                public int noResetIterations = 0;

                @JsonProperty(CampaignEx.JSON_KEY_AD_R)
                public int root = 2;

                @JsonProperty("z")
                public float z = 1.96f;

                @JsonProperty("aCBRF")
                public float averageConfidenceBoundResetFactor = 1.0f;

                @JsonProperty("cAP")
                public double priorCa = 1.0d;

                @JsonProperty("cAPP")
                public double priorPowerCa = 0.0d;
            }

            public String toString() {
                return "Ad - UCB active: " + this.UCB_personalizedWaterfallActive + " z: " + this.u.z + " root: " + this.u.root + " avg reset factor: " + this.u.averageConfidenceBoundResetFactor + " min reset iterations: " + this.u.noResetIterations + " reset prior: " + this.u.priorCa + " reset prior power: " + this.u.priorPowerCa + " secondary wf: " + this.UCB_secondaryWaterfallActive;
            }
        }

        public JSONResponse() {
            this.adProviderWeights.add(100);
        }
    }

    public int getSocketTimeout() {
        return (int) (this.jsonResponse != null ? this.jsonResponse.ad.socketTimeoutMilliseconds : 10000L);
    }

    public int getConnectionEstablishedTimeout() {
        return (int) (this.jsonResponse != null ? this.jsonResponse.ad.connectionEstablishedTimeoutMilliseconds : 10000L);
    }

    boolean useMoPubFailOverURL() {
        if (this.jsonResponse == null) {
            return true;
        }
        return this.jsonResponse.ad.adUseMoPubFailOverURL;
    }

    List<String> getS2STemplateURLs() {
        if (adManagerCallback.isInDebugMode() && this.jsonResponse != null) {
            if (this.jsonResponse.ad.s2sTemplateURLs == null) {
                this.jsonResponse.ad.s2sTemplateURLs = new ArrayList();
            }
            this.jsonResponse.ad.s2sTemplateURLs.add(0, "http://s2s.to-fu.co/templates/gz/android/");
        }
        return this.jsonResponse == null ? new ArrayList() : new ArrayList(this.jsonResponse.ad.s2sTemplateURLs);
    }

    public Location getLocation() {
        if (adManagerCallback == null) {
            return null;
        }
        LocationManager locationManager = (LocationManager) adManagerCallback.getActivity().getSystemService(i.LOCATION);
        Location gpsLocation = null;
        try {
            gpsLocation = locationManager.getLastKnownLocation("gps");
        } catch (IllegalArgumentException e) {
            Logger.debug("==910==", "Failed to retrieve GPS location: device has no GPS provider");
        } catch (SecurityException e2) {
            Logger.debug("==910==", "Failed to retrieve GPS location: access appears to be disabled");
        }
        Location networkLocation = null;
        try {
            networkLocation = locationManager.getLastKnownLocation("network");
        } catch (IllegalArgumentException e3) {
            Logger.debug("==910==", "Failed to retrieve network location: device has no network provider");
        } catch (SecurityException e4) {
            Logger.debug("==910==", "Failed to retrieve network location: access appears to be disabled");
        }
        Logger.debug("==910==", "gpsLocation = %s", (Object) gpsLocation);
        if (gpsLocation == null && networkLocation == null) {
            return null;
        }
        if (gpsLocation == null || networkLocation == null) {
            return gpsLocation == null ? networkLocation : gpsLocation;
        }
        if (Logger.isDebugEnabled()) {
            Logger.debug("==910==", "networkLocation = %s, tm = %s", networkLocation, new Date(networkLocation.getTime()));
        }
        return gpsLocation.getTime() <= networkLocation.getTime() ? networkLocation : gpsLocation;
    }

    public static void addOrReplaceProviders(List<String> s2sProviders2, List<String> adProviders) {
        for (String s2sAdProvider : s2sProviders2) {
            DynamicAdParams npBuiltIn = dynamicSdkSetup(s2sAdProvider);
            int i = 0;
            while (true) {
                if (i < adProviders.size()) {
                    DynamicAdParams npGrid = dynamicSdkSetup(adProviders.get(i));
                    if (!npBuiltIn.name.equals(npGrid.name) || npBuiltIn.isS2S != npGrid.isS2S) {
                        i++;
                    } else {
                        if (!npBuiltIn.isS2S || !npGrid.isS2S || Integer.parseInt(npGrid.s2sVersion) >= Integer.parseInt(npBuiltIn.s2sVersion)) {
                            break;
                        }
                        Logger.debug("==1190==", "+ adProvider = %s", (Object) adProviders.get(i));
                        adProviders.set(i, "s2s:" + npGrid.name + ":" + npBuiltIn.s2sVersion + ":" + npGrid.params);
                        Logger.debug("==1190==", "- adProvider = %s", (Object) adProviders.get(i));
                        break;
                    }
                } else {
                    adProviders.add(s2sAdProvider);
                    break;
                }
            }
        }
    }

    public static String getHardcodedProviderInfo(String selectedProvider, List<String> hardcodedS2sProvidersList) {
        if (selectedProvider.startsWith("s2s")) {
            selectedProvider = selectedProvider.toLowerCase(Locale.US);
            String selectedProviderName = selectedProvider.substring(4, selectedProvider.length());
            for (String hardcodedProvider : hardcodedS2sProvidersList) {
                String hardcodedProviderNameVersionParams = hardcodedProvider.substring(4);
                String hardcodedProviderName = hardcodedProviderNameVersionParams.substring(0, hardcodedProviderNameVersionParams.indexOf(58));
                if (hardcodedProviderName.equals(selectedProviderName)) {
                    return hardcodedProvider;
                }
            }
        }
        return selectedProvider;
    }

    public static <T> T usePeriodicAdsOverGridAds(Context context, Class<T> cls) throws Throwable {
        long jLastModifiedData = Util.lastModifiedData(context, GridManager.FILE_JSON_RESPONSE);
        Logger.debug("==1010==", "gridLastModified = %s", (Object) Long.valueOf(jLastModifiedData));
        long jLastModifiedData2 = Util.lastModifiedData(context, "periodicAdResponse");
        Logger.debug("==1010==", "periodicLastModified = %s", (Object) Long.valueOf(jLastModifiedData2));
        if (jLastModifiedData2 <= jLastModifiedData) {
            return null;
        }
        try {
            return (T) Util.JSONToObj(adManagerCallback.getActivity(), "periodicAdResponse", cls);
        } catch (IOException e) {
            return null;
        }
    }

    private void setup() {
        try {
            this.jsonResponse = (JSONResponse) Util.JSONToObj(adManagerCallback.getActivity(), GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
            JSONResponse periodicAdResponse = (JSONResponse) usePeriodicAdsOverGridAds(adManagerCallback.getActivity(), JSONResponse.class);
            if (periodicAdResponse == null) {
                Logger.debug("==1010==", "using gridAdResponse");
            } else {
                Logger.debug("==1010==", "using periodicAdResponse");
                this.jsonResponse.adProviderPriority = periodicAdResponse.adProviderPriority;
            }
            Logger.debug("==1010==", "jsonResponse.adProviderPriority = %s", (Object) this.jsonResponse.adProviderPriority);
        } catch (IOException e) {
        }
        if (this.jsonResponse == null) {
            this.jsonResponse = new JSONResponse();
        }
        AD_REFRESH_TIMEOUT = this.jsonResponse.ad.bannerLoadTimeoutSeconds == -1 ? this.jsonResponse.adLoadTimeout * 1000 : this.jsonResponse.ad.bannerLoadTimeoutSeconds * 1000;
        INTERSTITIAL_AD_REFRESH_TIMEOUT = this.jsonResponse.ad.interstitialLoadTimeoutSeconds == -1 ? AD_REFRESH_TIMEOUT : this.jsonResponse.ad.interstitialLoadTimeoutSeconds * 1000;
        AD_REFRESH_INTERVAL = this.jsonResponse.adRefreshInterval * 1000;
        this.jsonResponse.adParallelWaitTime *= 1000;
        AD_MINIMAL_SHOW_DURATION_MILLIS = this.jsonResponse.ad.adMinimalShowDuration * 1000;
        Logger.debug("==850==", "AD_REFRESH_TIMEOUT = %s", (Object) Long.valueOf(AD_REFRESH_TIMEOUT));
        Logger.debug("==850==", "INTERSTITIAL_AD_REFRESH_TIMEOUT = %s", (Object) Long.valueOf(INTERSTITIAL_AD_REFRESH_TIMEOUT));
        if (adManagerCallback.isInDebugMode()) {
            AD_REFRESH_INTERVAL = 10000L;
        }
        if (adManagerCallback.isInDebugMode()) {
            if (this.jsonResponse.adProviderPriority == null) {
                this.jsonResponse.adProviderPriority = new ArrayList();
            }
            addOrReplaceProviders(_s2sProviders, this.jsonResponse.adProviderPriority);
        }
        AD_NEXT_LOAD_INTERVAL = this.jsonResponse.ad.adNextLoadInterval * 1000;
        if (AD_NEXT_LOAD_INTERVAL < 0 || AD_NEXT_LOAD_INTERVAL > AD_REFRESH_INTERVAL) {
            AD_NEXT_LOAD_INTERVAL = AD_REFRESH_INTERVAL;
        }
        AD_INITIAL_LOAD_INTERVAL = this.jsonResponse.ad.adInitialLoadInterval * 1000;
        if (AD_INITIAL_LOAD_INTERVAL < 0 || AD_INITIAL_LOAD_INTERVAL > AD_REFRESH_INTERVAL) {
            AD_INITIAL_LOAD_INTERVAL = AD_REFRESH_INTERVAL;
        }
        AD_SLEEP_BEFORE_NEXT_CYCLE = this.jsonResponse.ad.sleepBeforeNextCycle * 1000;
    }

    private void setupInterstitial() {
        if (this.interstitial != null) {
            this.interstitial.init();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInitialOfflineAd() {
        AdProvider adProvider = this.registeredProviders.get(AD_PROVIDER_O7OFFLINE.toLowerCase(Locale.US)).get(0);
        if (adProvider != null) {
            adProvider.setup();
            adProvider.setTimestampAndPayload();
            if (adProvider.requestFreshAd()) {
                if (this.currAdProvider != null) {
                    this.currAdProvider.onHide(adProvider);
                }
                adProvider.onShow();
                this.currAdProvider = adProvider;
                adjustAdLabel(adProvider);
            }
        }
    }

    public static void setupO7AdProvider(String adProviderName, O7AdProvider adProvider) {
        int delimiterIndex = adProviderName.indexOf(":");
        boolean provideAdditionalParameters = adProviderName.substring(0, delimiterIndex).endsWith(TtmlNode.TAG_P);
        String url = adProviderName.substring(delimiterIndex + 1);
        adProvider.setURL(url, provideAdditionalParameters);
    }

    void registerProviders() {
        List<AdProvider> apl = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            apl.add(new O7OffLineAdProvider(this, 728));
        } else {
            apl.add(new O7OffLineAdProvider(this, FetchService.ACTION_LOGGING));
        }
        this.registeredProviders.put(AD_PROVIDER_O7OFFLINE.toLowerCase(Locale.US), apl);
        List<AdProvider> apl2 = new ArrayList<>();
        if (getAdWidthLP() >= 728) {
            O7AdProvider ap = new O7AdProvider(this, 728);
            try {
                setupO7AdProvider("outfit7p:http://apps.outfit7.com/ad/ad.jsp?udid=" + Util.getUDID(adManagerCallback.getActivity(), false) + "&devel=true", ap);
                apl2.add(ap);
                this.registeredProviders.put(AD_PROVIDER_OUTFIT7.toLowerCase(Locale.US), apl2);
            } catch (Exception e) {
            }
        }
        O7AdProvider ap2 = new O7AdProvider(this, FetchService.ACTION_LOGGING);
        try {
            setupO7AdProvider("outfit7p:http://apps.outfit7.com/ad/ad.jsp?udid=" + Util.getUDID(adManagerCallback.getActivity(), false) + "&devel=true", ap2);
            apl2.add(ap2);
            this.registeredProviders.put(AD_PROVIDER_OUTFIT7.toLowerCase(Locale.US), apl2);
        } catch (Exception e2) {
        }
        List<AdProvider> apl3 = new ArrayList<>();
        apl3.add(new NoBannerAdProvider(this));
        this.registeredProviders.put(AD_PROVIDER_NO_BANNER.toLowerCase(Locale.US), apl3);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class AdProviderLoader {
        private AdProviderLoader() {
        }

        AdProvider loadAdProvider(String adProviderClassName) {
            try {
                return (AdProvider) Class.forName(adProviderClassName).getConstructor(AdManager.class).newInstance(this);
            } catch (Exception e) {
                return null;
            }
        }
    }

    public synchronized void setupAdProviders(String adProviderNamesJsonArray, boolean resetProviders) {
        setupAdProviders();
    }

    private void setupS2S() {
        S2SAdProvider.useBuiltInBrowser = this.jsonResponse.ad.s2sUseBuiltInBrowser;
        S2SAdProvider.setDownloadManagerDisabled(this.jsonResponse.ad.s2sDisableDownloadManager);
        String[] strArr = availableProviders;
        availableProviders[1] = "";
        strArr[0] = "";
        for (String adProviderName : this.jsonResponse.adProviderPriority) {
            DynamicAdParams params = dynamicSdkSetup(adProviderName);
            if (params.isS2S) {
                List<AdProvider> apl = this.registeredProviders.get("s2s:" + params.name);
                if (apl != null) {
                    for (AdProvider ap : apl) {
                        ap.finish();
                    }
                }
                List<AdProvider> apl2 = new ArrayList<>();
                apl2.add(new S2SAdProvider(this, FetchService.ACTION_LOGGING, params.name, params.s2sVersion, params.params));
                if (apl2.size() != 0) {
                    this.registeredProviders.put("s2s:" + params.name, apl2);
                    boolean found = false;
                    for (String available : availableProviders) {
                        if (available.equals("s2s:" + params.name)) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        String[] sa = new String[availableProviders.length + 1];
                        System.arraycopy(availableProviders, 0, sa, 0, availableProviders.length);
                        sa[availableProviders.length] = "s2s:" + params.name;
                        availableProviders = sa;
                    }
                }
            }
        }
        Arrays.sort(availableProviders, new Comparator<String>() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.9
            @Override // java.util.Comparator
            public int compare(String l, String r) {
                if (!TextUtils.isEmpty(l) && !TextUtils.isEmpty(r)) {
                    if (l.equalsIgnoreCase(BaseAdManager.AD_PROVIDER_NO_BANNER)) {
                        return -1;
                    }
                    if (r.equalsIgnoreCase(BaseAdManager.AD_PROVIDER_NO_BANNER)) {
                        return 1;
                    }
                    if (l.startsWith("s2s") && !r.startsWith("s2s")) {
                        return 1;
                    }
                    if (!l.startsWith("s2s") && r.startsWith("s2s")) {
                        return -1;
                    }
                }
                return l.compareToIgnoreCase(r);
            }
        });
        availableProviders[0] = "Grid defined";
        availableProviders[1] = ALL_AVAILABLE;
    }

    public String matchDebugAdproviderNameWithGridName(List<String> gridAdProviderList, String preferenceName) {
        String name = preferenceName;
        if (gridAdProviderList != null && !preferenceName.startsWith("s2s:")) {
            for (String gridProviderName : gridAdProviderList) {
                if (!gridProviderName.startsWith("s2s:") && gridProviderName.toLowerCase(Locale.US).startsWith(preferenceName.toLowerCase(Locale.US)) && gridProviderName.indexOf(":") == name.length()) {
                    name = gridProviderName;
                    break;
                }
                if (!gridProviderName.startsWith("s2s:") && gridProviderName.toLowerCase(Locale.US).equals(preferenceName.toLowerCase(Locale.US))) {
                    name = gridProviderName;
                    break;
                }
            }
        }
        Logger.debug(TAG, "Setting manually selected provider to: %s", (Object) name);
        return name;
    }

    public synchronized void setupAdProviders() {
        if (this.registeredProviders.isEmpty() && !this.isBannerDisabled) {
            registerProviders();
        }
        setup();
        setupS2S();
        setupInterstitial();
        if (!this.isBannerDisabled) {
            if (this.adProviders == null) {
                this.adProviders = new ArrayList();
            }
            synchronized (this.adProviders) {
                this.adProviders.clear();
                SharedPreferences settings = adManagerCallback.getPreferences();
                String selectedProvider = settings.getString(AdsPreferenceUtil.KEY_BANNER_PREFERENCES, "Grid defined");
                List<String> gridProviders = new ArrayList<>();
                if ("Grid defined".equalsIgnoreCase(selectedProvider)) {
                    gridProviders.addAll(this.jsonResponse.adProviderPriority);
                } else if (ALL_AVAILABLE.equalsIgnoreCase(selectedProvider)) {
                    gridProviders.addAll(this.registeredProviders.keySet());
                } else {
                    selectedProvider = matchDebugAdproviderNameWithGridName(this.jsonResponse.adProviderPriority, selectedProvider);
                    gridProviders.add(getHardcodedProviderInfo(selectedProvider, _s2sProviders));
                }
                try {
                    for (String gridEntry : gridProviders) {
                        DynamicAdParams params = dynamicSdkSetup(gridEntry);
                        Logger.debug("==234==", "params = %s", (Object) params.name);
                        if (params.name.toLowerCase(Locale.US).startsWith(AD_PROVIDER_OUTFIT7.toLowerCase(Locale.US)) && "Grid defined".equalsIgnoreCase(selectedProvider)) {
                            List<AdProvider> apl = this.registeredProviders.get(AD_PROVIDER_OUTFIT7.toLowerCase(Locale.US));
                            if (apl != null) {
                                for (AdProvider adProvider : apl) {
                                    if (adProvider != null) {
                                        try {
                                            setupO7AdProvider(gridEntry, (O7AdProvider) adProvider);
                                            if (this.adStats != null && this.adStats.ucbData != null) {
                                                adProvider.getAdProviderUCB().setAdProviderStats(this.adStats.ucbData.get(adProvider.getName()));
                                            } else {
                                                adProvider.getAdProviderUCB().setAdProviderStats(null);
                                            }
                                            adProvider.getAdProviderUCB().setUcbGridPayload(params.params);
                                            this.adProviders.add(adProvider);
                                        } catch (Exception e) {
                                            Logger.error("admanager", "setupAdProviders", (Throwable) e);
                                        }
                                    }
                                }
                            }
                        } else {
                            List<AdProvider> apl2 = this.registeredProviders.get((params.isS2S ? "s2s:" : "") + params.name.toLowerCase(Locale.US));
                            if (apl2 != null) {
                                for (AdProvider adProvider2 : apl2) {
                                    if (adProvider2 != null) {
                                        adProvider2.setGridParams(params.params);
                                        if (this.jsonResponse.ad.UCB_personalizedWaterfallActive) {
                                            if (this.adStats != null && this.adStats.ucbData != null) {
                                                adProvider2.getAdProviderUCB().setAdProviderStats(this.adStats.ucbData.get(adProvider2.getName()));
                                            } else {
                                                adProvider2.getAdProviderUCB().setAdProviderStats(null);
                                            }
                                            adProvider2.getAdProviderUCB().setUcbGridPayload(params.params);
                                        }
                                        this.adProviders.add(adProvider2);
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    Logger.warning(TAG, e2.getMessage(), (Throwable) e2);
                }
                if (this.mInitAdsWithoutGrid && this.adProviders.isEmpty()) {
                    setupDefaultAdProviders();
                } else {
                    Logger.debug("==UCB==", "Grid downloaded, starting waterfall loop");
                }
                Logger.debug("==UCB==", "%s", (Object) this.jsonResponse.ad);
            }
            setupWeights();
            if (adManagerCallback.shouldStartAdsImmediately()) {
                start();
            }
            runAfterSetupTasks();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class DynamicAdParams {
        public boolean isO7Provider;
        public boolean isS2S;
        public String name;
        public String params;
        public String s2sVersion;

        public DynamicAdParams(String name) {
            this(name, null);
        }

        public DynamicAdParams(String name, String params) {
            this.isS2S = false;
            this.s2sVersion = "-1";
            this.isO7Provider = false;
            this.name = name;
            this.params = params;
        }

        public DynamicAdParams(String name, String version, String params) {
            this.isS2S = false;
            this.s2sVersion = "-1";
            this.isO7Provider = false;
            this.isS2S = true;
            this.name = name;
            this.s2sVersion = version;
            this.params = params;
        }

        public String toString() {
            return "DynamicAdParams(name: " + this.name + ", params: " + this.params + ")@" + hashCode();
        }
    }

    public static DynamicAdParams dynamicSdkSetup(String s) {
        Matcher matcher = S2S_PATTERN.matcher(s);
        if (matcher.find() && matcher.groupCount() == 2) {
            return new DynamicAdParams(matcher.group(1), matcher.group(2), s.replace(matcher.group(0), ""));
        }
        int colon = s.indexOf(58);
        if (colon == -1) {
            return new DynamicAdParams(s);
        }
        String provider = s.substring(0, colon);
        String params = s.substring((provider + ":").length());
        return new DynamicAdParams(provider, params);
    }

    public void addRunAfterSetupTask(Runnable r) {
        synchronized (this.runAfterSetupTasksQueue) {
            if (this.nSetupTasks > 0) {
                r.run();
            } else {
                this.runAfterSetupTasksQueue.add(r);
            }
        }
    }

    private void runAfterSetupTasks() {
        synchronized (this.runAfterSetupTasksQueue) {
            int i = this.nSetupTasks;
            this.nSetupTasks = i + 1;
            if (i <= 0) {
                for (Runnable r : this.runAfterSetupTasksQueue) {
                    r.run();
                }
                this.runAfterSetupTasksQueue.clear();
            }
        }
    }

    private void ensureWeightsSize() {
        while (this.jsonResponse.adProviderWeights.size() < this.adProviders.size()) {
            this.jsonResponse.adProviderWeights.add(0);
        }
    }

    private void setupWeights() {
        ensureWeightsSize();
        int totalWeight = 0;
        int minWeight = 0;
        Iterator<Integer> it = this.jsonResponse.adProviderWeights.iterator();
        while (it.hasNext()) {
            int w = it.next().intValue();
            if (w != 0) {
                totalWeight += w;
                if (minWeight == 0 || w < minWeight) {
                    minWeight = w;
                }
            }
        }
        for (int i = 0; i < this.adProviders.size(); i++) {
            this.adProviders.get(i).setWeight(this.jsonResponse.adProviderWeights.get(i).intValue() / totalWeight);
            this.adProviders.get(i).setWeightDelta(minWeight / totalWeight);
        }
    }

    private void setupDefaultAdProviders() {
        String[] adProviderNames;
        Locale.getDefault().getLanguage();
        String country = Locale.getDefault().getCountry();
        if (!country.equalsIgnoreCase("CN") && country.equalsIgnoreCase("KR")) {
            adProviderNames = new String[]{"mopub", AD_PROVIDER_INMOBI, AD_PROVIDER_ADMOB};
        } else {
            adProviderNames = new String[]{"mopub", AD_PROVIDER_INMOBI, AD_PROVIDER_ADMOB};
        }
        for (String s : adProviderNames) {
            List<AdProvider> apl = this.registeredProviders.get(s.toLowerCase(Locale.US));
            if (apl != null) {
                for (AdProvider adProvider : apl) {
                    if (adProvider != null) {
                        try {
                            if (s.toLowerCase(Locale.US).startsWith(AD_PROVIDER_OUTFIT7.toLowerCase(Locale.US))) {
                                setupO7AdProvider(s, (O7AdProvider) adProvider);
                            }
                            this.adProviders.add(adProvider);
                        } catch (Exception e) {
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adProviderCycle() {
        int nSpent = 0;
        for (AdProvider ap : this.adProviders) {
            if (ap.isShowQuotaSpent()) {
                nSpent++;
            }
        }
        if (nSpent == this.adProviders.size()) {
            for (AdProvider ap2 : this.adProviders) {
                ap2.resetShowQuota();
            }
        }
        Collections.sort(this.adProviders);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCyclingAll() {
        SharedPreferences settings = adManagerCallback.getPreferences();
        return settings.getBoolean("cycleAds", false);
    }

    public int getNCycle() {
        return this.nCycle;
    }

    public void newSession() {
        this.nCycle = 0;
    }

    boolean adsVisible() {
        this.sleepLock.lock();
        try {
            return this.nResumed > 0 && !this.isHidden;
        } finally {
            this.sleepLock.unlock();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class AdRoller implements Runnable {
        private boolean initialCall;
        private int nWaterfallCycleCount;
        Lock adLoadLock = new ReentrantLock();
        Condition adLoadCond = this.adLoadLock.newCondition();
        Queue<AdProviderEntry> adProviderQ = new LinkedList();

        AdRoller() {
        }

        boolean isOnLine() {
            return Util.isOnline(BaseAdManager.adManagerCallback.getActivity());
        }

        List<AdProvider> getAdProviders() {
            List<AdProvider> adProviders;
            synchronized (BaseAdManager.this.adProviders) {
                this.initialCall = false;
                if (isOnLine()) {
                    BaseAdManager.this.adProviderCycle();
                    List newList = new ArrayList(BaseAdManager.this.adProviders);
                    if (BaseAdManager.this.currAdProvider.isOffLine() && BaseAdManager.this.jsonResponse != null && !BaseAdManager.this.jsonResponse.ad.adSkipInitially.isEmpty()) {
                        this.initialCall = true;
                        Logger.debug("==800==", "+ initial call, providers = %s", (Object) newList);
                        for (String adProviderName : BaseAdManager.this.jsonResponse.ad.adSkipInitially) {
                            Logger.debug("==800==", "skipping %s", (Object) adProviderName);
                            List<AdProvider> apl = BaseAdManager.this.registeredProviders.get(adProviderName.toLowerCase(Locale.US));
                            if (apl != null) {
                                for (AdProvider ap : apl) {
                                    while (newList.remove(ap)) {
                                    }
                                }
                            }
                        }
                        Logger.debug("==800==", "- initial call, providers = %s", (Object) newList);
                    }
                    adProviders = UCB.reorderAdProvidersList(newList, BaseAdManager.this.jsonResponse);
                } else {
                    adProviders = new ArrayList<>();
                    AdProvider adProvider = BaseAdManager.this.registeredProviders.get(BaseAdManager.AD_PROVIDER_O7OFFLINE.toLowerCase(Locale.US)).get(0);
                    if (adProvider != null) {
                        adProviders.add(adProvider);
                    }
                }
            }
            return adProviders;
        }

        class AdProviderEntry {
            AdProvider adProvider;

            AdProviderEntry(AdProvider adProvider) {
                this.adProvider = adProvider;
            }

            public String toString() {
                return this.adProvider.getName() + ", w = " + this.adProvider.getWidth();
            }
        }

        void addToQ(AdProvider adProvider) {
            synchronized (this.adProviderQ) {
                this.adProviderQ.offer(new AdProviderEntry(adProvider));
            }
        }

        AdProvider retrieveFromQ() {
            AdProvider adProvider;
            synchronized (this.adProviderQ) {
                adProvider = this.adProviderQ.isEmpty() ? null : this.adProviderQ.poll().adProvider;
            }
            return adProvider;
        }

        boolean queueEmpty() {
            boolean zIsEmpty;
            synchronized (this.adProviderQ) {
                zIsEmpty = this.adProviderQ.isEmpty();
            }
            return zIsEmpty;
        }

        /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.BaseAdManager$AdRoller$1C, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        class C1C {
            int currProviderIndex = 0;

            C1C() {
            }
        }

        /* JADX WARN: Type inference failed for: r9v16, types: [com.outfit7.talkingfriends.ad.BaseAdManager$AdRoller$1] */
        void queueAd() {
            final C1C c = new C1C();
            for (final AdProvider adProvider : getAdProviders()) {
                if (!BaseAdManager.this.bannerExpanded && BaseAdManager.this.adsVisible()) {
                    c.currProviderIndex++;
                    if (!BaseAdManager.this.isCyclingAll() || !BaseAdManager.lastAdProviders.contains(adProvider)) {
                        if (!adProvider.isEnabled()) {
                            Logger.debug("==720==", "Disabled: %s", (Object) adProvider);
                        } else {
                            if (Logger.isDebugEnabled()) {
                                Logger.debug("==800==", "Loading %s, w = %s", adProvider.getName(c.currProviderIndex), Integer.valueOf(adProvider.getWidth()));
                            }
                            long now = System.currentTimeMillis();
                            long millisSinceLastLoad = now - adProvider.getLastLoadTime();
                            if (!adProvider.isOffLine() && millisSinceLastLoad < BaseAdManager.AD_REFRESH_INTERVAL && c.currProviderIndex > 1 && BaseAdManager.AD_SLEEP_BEFORE_NEXT_CYCLE >= 0) {
                                long millisToSleep = BaseAdManager.AD_REFRESH_INTERVAL - millisSinceLastLoad;
                                if (millisToSleep > BaseAdManager.AD_SLEEP_BEFORE_NEXT_CYCLE) {
                                    Logger.debug("==800==", "Recursing, millisToSleep = %s", (Object) Long.valueOf(millisToSleep));
                                    try {
                                        Thread.sleep(BaseAdManager.AD_SLEEP_BEFORE_NEXT_CYCLE);
                                    } catch (InterruptedException e) {
                                    }
                                    queueAd();
                                    return;
                                }
                            }
                            this.adLoadLock.lock();
                            try {
                                if (!adProvider.isOffLine() && millisSinceLastLoad < BaseAdManager.AD_REFRESH_INTERVAL) {
                                    BaseAdManager.this.sleepLock.lock();
                                    try {
                                        try {
                                            if (Logger.isDebugEnabled()) {
                                                Logger.debug("==800==", "Sleeping on %s for %s", adProvider.getName(c.currProviderIndex), Long.valueOf(BaseAdManager.AD_REFRESH_INTERVAL - millisSinceLastLoad));
                                            }
                                            BaseAdManager.this.sleepCond.await(BaseAdManager.AD_REFRESH_INTERVAL - millisSinceLastLoad, TimeUnit.MILLISECONDS);
                                            BaseAdManager.this.sleepLock.unlock();
                                        } catch (InterruptedException e2) {
                                            BaseAdManager.this.sleepLock.unlock();
                                        }
                                        if (!BaseAdManager.this.adsVisible()) {
                                            this.adLoadLock.unlock();
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        BaseAdManager.this.sleepLock.unlock();
                                        throw th;
                                    }
                                }
                                new Thread() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.AdRoller.1
                                    @Override // java.lang.Thread, java.lang.Runnable
                                    public void run() {
                                        BaseAdManager.lastAdProviders.add(adProvider);
                                        adProvider.setIndex(c.currProviderIndex);
                                        AdRoller.this.adLoadLock.lock();
                                        try {
                                            adProvider.setup();
                                            BaseAdManager.this.showMsg("Try ad " + adProvider.getName() + ", w = " + adProvider.getWidth());
                                            adProvider.markStartLoading();
                                            adProvider.setTimestampAndPayload();
                                            boolean adLoaded = adProvider.requestFreshAd();
                                            if (adLoaded) {
                                                Logger.debug("==800==", "Loaded %s, w = %s", adProvider.getName(), Integer.valueOf(adProvider.getWidth()));
                                                BaseAdManager.this.showMsg("Loaded ad " + adProvider.getName() + ", w = " + adProvider.getWidth());
                                                adProvider.markLoadedOK();
                                                AdRoller.this.addToQ(adProvider);
                                            } else {
                                                Logger.debug("==800==", "Failed %s, w = %s", adProvider.getName(), Integer.valueOf(adProvider.getWidth()));
                                                BaseAdManager.this.showMsg("Failed ad " + adProvider.getName() + ", w = " + adProvider.getWidth());
                                                adProvider.markLoadFailed();
                                                adProvider.adFailed();
                                            }
                                            AdRoller.this.adLoadCond.signal();
                                        } catch (Exception e3) {
                                            Logger.error("==800==", "queueAd()", (Throwable) e3);
                                            AdRoller.this.adLoadCond.signal();
                                        } catch (AgeGateNotPassedException e4) {
                                            Logger.debug("==800==", "queueAd()", (Throwable) e4);
                                            AdRoller.this.adLoadCond.signal();
                                        } catch (MissingAdProviderIdException e5) {
                                            String msg = "Missing ID for provider: " + adProvider.getName();
                                            Logger.error("==800==", "queueAd(): %s", msg, e5);
                                            BaseAdManager.this.showMsg(msg);
                                            AdRoller.this.adLoadCond.signal();
                                        } finally {
                                            AdRoller.this.adLoadLock.unlock();
                                        }
                                    }
                                }.start();
                                try {
                                    this.adLoadCond.await();
                                } catch (InterruptedException e3) {
                                }
                                BaseAdManager.this.storeAdStats();
                                if (!queueEmpty()) {
                                    this.adLoadLock.unlock();
                                    return;
                                }
                                this.adLoadLock.unlock();
                            } catch (Throwable th2) {
                                this.adLoadLock.unlock();
                                throw th2;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
        }

        void sleepUntilVisible() {
            BaseAdManager.this.sleepLock.lock();
            while (!BaseAdManager.this.adsVisible()) {
                try {
                    resetWaterfallCycleCount();
                    Logger.debug("==800==", "++ nResumed = %s", (Object) Integer.valueOf(BaseAdManager.this.nResumed));
                    Logger.debug("==800==", "++ isHidden = %s", (Object) Boolean.valueOf(BaseAdManager.this.isHidden));
                    BaseAdManager.this.sleepCond.await();
                    Logger.debug("==800==", "-- nResumed = %s", (Object) Integer.valueOf(BaseAdManager.this.nResumed));
                    Logger.debug("==800==", "-- isHidden = %s", (Object) Boolean.valueOf(BaseAdManager.this.isHidden));
                } catch (InterruptedException e) {
                    BaseAdManager.this.sleepLock.unlock();
                    return;
                } catch (Throwable th) {
                    BaseAdManager.this.sleepLock.unlock();
                    throw th;
                }
            }
            BaseAdManager.this.sleepLock.unlock();
        }

        void sleepUntilIntervalExpires(long interval) {
            BaseAdManager.this.sleepLock.lock();
            try {
                long tmzac = System.currentTimeMillis();
                if (BaseAdManager.this.forceLoadNewAd) {
                    BaseAdManager.this.forceLoadNewAd = false;
                }
                while (!BaseAdManager.this.forceLoadNewAd) {
                    long tmend = System.currentTimeMillis() - tmzac;
                    if (tmend < interval) {
                        BaseAdManager.this.sleepCond.await(interval - tmend, TimeUnit.MILLISECONDS);
                    }
                }
                BaseAdManager.this.forceLoadNewAd = false;
            } catch (InterruptedException e) {
            } finally {
                BaseAdManager.this.sleepLock.unlock();
            }
        }

        private void resetWaterfallCycleCount() {
            Logger.debug("==876==", "resetWaterfallCycleCount");
            this.nWaterfallCycleCount = 0;
        }

        private void incWaterfallCycleCountAndLogIfFirst() {
            this.nWaterfallCycleCount++;
            Logger.debug("==876==", "incWaterfallCycleCountAndLogIfFirst = %s", (Object) Integer.valueOf(this.nWaterfallCycleCount));
            if (this.nWaterfallCycleCount == 1) {
                BaseAdManager.this.logEvent(ah.a.cH, CampaignUnit.JSON_KEY_ADS, "p1", "waterfall-started");
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                sleepUntilVisible();
                BaseAdManager.access$2204(BaseAdManager.this);
                incWaterfallCycleCountAndLogIfFirst();
                if (queueEmpty()) {
                    queueAd();
                }
                Logger.debug("==800==", "Q = %s", (Object) this.adProviderQ);
                AdProvider adProvider = retrieveFromQ();
                if (adProvider == null) {
                    if (BaseAdManager.this.adsVisible() && !BaseAdManager.this.bannerExpanded) {
                        BaseAdManager.lastAdProviders.clear();
                    }
                    if (!BaseAdManager.this.isCyclingAll() || BaseAdManager.this.bannerExpanded) {
                        sleepUntilIntervalExpires(5000L);
                    }
                } else {
                    resetWaterfallCycleCount();
                    if (BaseAdManager.this.currAdProvider != null) {
                        BaseAdManager.this.currAdProvider.onHide(adProvider);
                    }
                    adProvider.onShow();
                    adProvider.spendShowQuota();
                    BaseAdManager.this.currAdProvider = adProvider;
                    BaseAdManager.this.adjustAdLabel(adProvider);
                    if (!isOnLine() || BaseAdManager.this.currAdProvider.isOffLine()) {
                        sleepUntilIntervalExpires(5000L);
                    } else {
                        Logger.debug("==800==", "initialCall = %s", (Object) Boolean.valueOf(this.initialCall));
                        sleepUntilIntervalExpires(this.initialCall ? BaseAdManager.AD_INITIAL_LOAD_INTERVAL : BaseAdManager.AD_NEXT_LOAD_INTERVAL);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void start() {
        if (this.adProviders != null) {
            if (this.mInitAdsWithoutGrid || !this.adProviders.isEmpty()) {
                int i = nRunning;
                nRunning = i + 1;
                if (i == 0) {
                    setupAdContainer();
                    handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.10
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseAdManager.this.showInitialOfflineAd();
                        }
                    });
                }
                adManagerCallback.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.11
                    @Override // java.lang.Runnable
                    public void run() {
                        if (BaseAdManager.this.adRefresher == null) {
                            BaseAdManager.handler.post(BaseAdManager.this.adRefresher = BaseAdManager.this.new AdRoller());
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMsg(final String msg) {
        if (adManagerCallback.isInDebugMode()) {
            adManagerCallback.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.12
                @Override // java.lang.Runnable
                public void run() {
                    if (BaseAdManager.this.toast == null) {
                        BaseAdManager.this.toast = Toast.makeText(BaseAdManager.adManagerCallback.getActivity().getApplicationContext(), "", 0);
                        BaseAdManager.this.toast.setGravity(49, 0, BaseAdManager.this.getAdHeightPX());
                    }
                    BaseAdManager.this.toast.setText(msg);
                    BaseAdManager.this.toast.show();
                }
            });
        }
    }

    public void hideAds() {
        adManagerCallback.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.13
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug("==800==", "Hide ads");
                ViewGroup activeAdView = BaseAdManager.this.getAdContainer();
                activeAdView.setVisibility(4);
                if (BaseAdManager.this.jsonResponse == null || BaseAdManager.this.jsonResponse.adLabel || BaseAdManager.this.isInDebugMode()) {
                    View adLabelContainer = BaseAdManager.adManagerCallback.getActivity().findViewById(R.id.adLabelContainer);
                    adLabelContainer.setVisibility(4);
                }
                BaseAdManager.this.sleepLock.lock();
                try {
                    BaseAdManager.this.isHidden = true;
                    BaseAdManager.this.sleepCond.signal();
                } finally {
                    BaseAdManager.this.sleepLock.unlock();
                }
            }
        });
    }

    public void showAds() {
        adManagerCallback.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.14
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug("==800==", "Show ads");
                BaseAdManager.this.sleepLock.lock();
                try {
                    BaseAdManager.this.isHidden = false;
                    BaseAdManager.this.sleepCond.signal();
                    ViewGroup activeAdView = BaseAdManager.this.getAdContainer();
                    try {
                        if ((BaseAdManager.this.jsonResponse != null && BaseAdManager.this.jsonResponse.adLabel) || BaseAdManager.this.isInDebugMode()) {
                            View adLabelContainer = BaseAdManager.adManagerCallback.getActivity().findViewById(R.id.adLabelContainer);
                            adLabelContainer.setVisibility(4);
                            BaseAdManager.this.onAdLayout();
                        }
                        activeAdView.setVisibility(0);
                    } catch (Exception e) {
                        activeAdView.removeAllViews();
                        activeAdView.setVisibility(0);
                    }
                    BaseAdManager.this.sleepLock.unlock();
                } catch (Throwable th) {
                    BaseAdManager.this.sleepLock.unlock();
                    throw th;
                }
            }
        });
    }

    public void onPause() {
        Logger.debug("==800==", "onPause");
        this.sleepLock.lock();
        try {
            this.nResumed--;
            AdProvider ap = this.currAdProvider;
            if (ap != null && ap.invalidateOnPause()) {
                forceLoadNewAd();
            }
        } finally {
            this.sleepLock.unlock();
        }
    }

    public void onResume() {
        Logger.debug("==800==", "onResume");
        this.sleepLock.lock();
        try {
            this.nResumed++;
            this.sleepCond.signal();
            this.sleepLock.unlock();
            adManagerCallback.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.15
                @Override // java.lang.Runnable
                public void run() {
                    if (BaseAdManager.this.adRefresher == null) {
                        BaseAdManager.this.start();
                    }
                }
            });
            loadAdStats();
        } catch (Throwable th) {
            this.sleepLock.unlock();
            throw th;
        }
    }

    public boolean runAdsInTestMode() {
        SharedPreferences settings = adManagerCallback.getPreferences();
        return settings.getBoolean(AdsPreferenceUtil.KEY_TEST_PREFERENCES, false);
    }

    public void forceLoadNewAd() {
        this.sleepLock.lock();
        try {
            this.forceLoadNewAd = true;
        } finally {
            this.sleepLock.unlock();
        }
    }

    public void adClicked() {
        forceLoadNewAd();
    }

    public boolean useCMAds() {
        if (this.jsonResponse == null) {
            return false;
        }
        return this.jsonResponse.cmads;
    }

    void bannerExpanded() {
        this.bannerExpanded = true;
    }

    void bannerCollapsed() {
        this.bannerExpanded = false;
    }

    public void setEventTracker(EventTracker eventTracker) {
        this.eventTracker = eventTracker;
    }

    public void logEvent(String eid, String gid, String... params) {
        if (this.eventTracker != null) {
            this.eventTracker.logEvent(eid, gid, params);
        }
    }

    public void logEvent(String eventId, String groupId, boolean force, String... params) {
        if (this.eventTracker != null) {
            this.eventTracker.logEvent(eventId, groupId, force, params);
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.outfit7.talkingfriends.ad.BaseAdManager$18] */
    public static synchronized O7AdInfo getAdInfo(final Context ctx) {
        final O7AdInfo o7AdInfo;
        Util.ensureNotUiThread();
        o7AdInfo = new O7AdInfo();
        final Lock lock = new ReentrantLock();
        final Condition cond = lock.newCondition();
        lock.lock();
        try {
            new Thread() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.18
                public static String safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(AdvertisingIdClient.Info p0) {
                    com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(b.j)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                    String id = p0.getId();
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                    return id;
                }

                public static boolean safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(AdvertisingIdClient.Info p0) {
                    com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                    if (!DexBridge.isSDKEnabled(b.j)) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                    boolean zIsLimitAdTrackingEnabled = p0.isLimitAdTrackingEnabled();
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                    return zIsLimitAdTrackingEnabled;
                }

                public static AdvertisingIdClient.Info safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(Context p0) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
                    com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                    if (!DexBridge.isSDKEnabled(b.j)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(p0);
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                    return advertisingIdInfo;
                }

                /* JADX WARN: Code duplicated, block: B:10:0x003d A[ExcHandler: GooglePlayServicesRepairableException -> 0x003d] */
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    lock.lock();
                    try {
                        AdvertisingIdClient.Info adInfo = safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(ctx);
                        if (adInfo != null) {
                            o7AdInfo.ID = safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(adInfo);
                            o7AdInfo.isLAT = safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(adInfo);
                            Logger.debug("==500==", "o7AdInfo = %s", (Object) o7AdInfo);
                        }
                    } catch (GooglePlayServicesRepairableException e) {
                        o7AdInfo.canUse = false;
                    } catch (GooglePlayServicesNotAvailableException e2) {
                    } catch (IOException e3) {
                    } finally {
                        cond.signal();
                        lock.unlock();
                    }
                }
            }.start();
            try {
                cond.await();
            } catch (InterruptedException e) {
            }
            lock.unlock();
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
        return o7AdInfo;
    }

    public static void fitHeight(boolean fitHeight) {
    }

    public void onLayout(int w, int h) {
        setupAdContainer(w, h);
    }

    public static void setAgeGateState(Activity activity, int state) {
        int yob = AgeGateUtil.getYearOfBirth(activity);
        setAgeGateState(activity, state, yob);
    }

    public static void setAgeGateState(Activity activity, int state, int yearOfBirth) {
        SharedPreferences settings = activity.getSharedPreferences("com.outfit7.agegate", 0);
        Logger.debug("==740==", "setAgeGateState 010 = %s", (Object) Integer.valueOf(state));
        if (state != settings.getInt("ageGateResponse", 0)) {
            Logger.debug("==740==", "setAgeGateState 020");
            if (state != 3 || settings.getInt("ageGateResponse", 0) == 0) {
                Logger.debug("==740==", "setAgeGateState 030");
                SharedPreferences.Editor editor = settings.edit();
                editor.putInt("ageGateResponse", state);
                editor.putInt("ageGateYearOfBirth", yearOfBirth);
                editor.apply();
                if (adManagerCallback != null && adManagerCallback.getAdManager() != null && state == 2) {
                    adManagerCallback.getAdManager().forceLoadNewAd();
                    if (adManagerCallback.getInterstitial() != null) {
                        adManagerCallback.getInterstitial().ageGateForceLoadNewAd();
                    }
                }
            }
        }
    }

    public void setAgeGateState(int state) {
        setAgeGateState(adManagerCallback.getActivity(), state);
    }

    public static int getAgeGateState(Activity activity) {
        SharedPreferences settings = activity.getSharedPreferences("com.outfit7.agegate", 0);
        return settings.getInt("ageGateResponse", 0);
    }

    public static int getAgeGateState() {
        return getAgeGateState(adManagerCallback.getActivity());
    }

    public static int getAgeGateYearOfBirth(Activity activity) {
        activity.getSharedPreferences("com.outfit7.agegate", 0);
        return FunNetworks.getAgeGateYearOfBirth(activity);
    }

    public int getAgeGateYearOfBirth() {
        return getAgeGateYearOfBirth(adManagerCallback.getActivity());
    }

    public static void setAgeGateUserGender(Activity activity, int userGender) {
        SharedPreferences settings = activity.getSharedPreferences("com.outfit7.agegate", 0);
        settings.edit().putInt("ageGateGender", userGender).apply();
    }

    public static int getAgeGateUserGender(Activity activity) {
        SharedPreferences settings = activity.getSharedPreferences("com.outfit7.agegate", 0);
        return settings.getInt("ageGateGender", 0);
    }

    public static boolean checkAdsDevelFileExist() {
        try {
            return new File(Environment.getExternalStorageDirectory(), "Android/ads.devel").exists();
        } catch (Exception e) {
            return false;
        }
    }

    public static void setAdTrackingDisabled(boolean disable) {
        adTrackingDisabled = disable;
    }

    public static boolean getAdTrackingDisabled() {
        return adTrackingDisabled;
    }

    public static boolean isAdTrackingDisabled() {
        SharedPreferences settings = adManagerCallback.getPreferences();
        boolean adTrackingDisabledNonUnityApp = settings.getBoolean(AdsPreferenceUtil.KEY_AD_TRACKING_DISABLED, false);
        boolean adTrackingDisabledUnityApp = getAdTrackingDisabled();
        return adTrackingDisabledNonUnityApp || adTrackingDisabledUnityApp;
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class AdStats implements NonObfuscatable {
        private static final int MAX_DATA_POINTS = 500;
        static final String[] statusName = {"Loaded", "NoFill", "TimeOut", "Error"};
        public Map<String, long[][][]> data = new HashMap();
        public Map<String, AdProviderBase.AdProviderStats> ucbData = new HashMap();

        AdStats() {
        }

        synchronized void updateUcbStats(String adProvider, AdProviderBase.AdProviderStats adProviderStats) {
            if (BaseAdManager.adManagerCallback.getAdManager().jsonResponse != null && BaseAdManager.adManagerCallback.getAdManager().jsonResponse.ad.UCB_personalizedWaterfallActive && adProviderStats != null) {
                this.ucbData.put(adProvider, adProviderStats);
            }
        }

        synchronized void updateStats(String adProvider, int status, long dt) {
            synchronized (this) {
                if (BaseAdManager.adManagerCallback.getAdManager().jsonResponse != null && BaseAdManager.adManagerCallback.getAdManager().jsonResponse.gatherAdStats && Util.isOnline(BaseAdManager.adManagerCallback.getActivity())) {
                    long[][][] succesData = this.data.get(adProvider);
                    if (succesData == null) {
                        succesData = (long[][][]) Array.newInstance((Class<?>) Long.TYPE, statusName.length, 2, 0);
                        this.data.put(adProvider, succesData);
                    }
                    int connection = Connectivity.isConnectedFast(BaseAdManager.adManagerCallback.getActivity()) ? 0 : 1;
                    long[] tm = succesData[status][connection];
                    if (tm.length < 500) {
                        long[] tm1 = new long[tm.length + 1];
                        System.arraycopy(tm, 0, tm1, 0, tm.length);
                        succesData[status][connection] = tm1;
                        succesData[status][connection][succesData[status][connection].length - 1] = dt;
                        Logger.debug("==820==", "updateStats = %s, status = %s, dt = %s", adProvider, statusName[status], Long.valueOf(dt));
                        Logger.debug("==820==", "data = %s", (Object) this);
                    }
                }
            }
        }

        public synchronized String toString() {
            StringBuilder sb;
            sb = new StringBuilder();
            sb.append("\n[");
            for (String adProvider : this.data.keySet()) {
                sb.append("\n");
                sb.append("\t");
                sb.append(adProvider);
                sb.append(" [");
                long[][][] succesData = this.data.get(adProvider);
                if (succesData != null) {
                    for (int i = 0; i < succesData.length; i++) {
                        long[][] la = succesData[i];
                        sb.append(Constants.RequestParameters.LEFT_BRACKETS).append(statusName[i]).append("=[").append("fastNet:(");
                        for (long tm : la[0]) {
                            sb.append(tm).append(",");
                        }
                        sb.append("),").append("slowNet:(");
                        for (long tm2 : la[1]) {
                            sb.append(tm2).append(",");
                        }
                        sb.append(")]]");
                    }
                    sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
                }
            }
            sb.append("\n]");
            return sb.toString();
        }
    }

    private void loadAdStats() {
        synchronized (this.adStatsMonitor) {
            if (this.adStats == null) {
                this.adStats = new AdStats();
                try {
                    this.adStats = (AdStats) Util.JSONToObj(adManagerCallback.getActivity(), AD_STATS_FILE_NAME, AdStats.class);
                } catch (IOException e) {
                    Logger.error("==UCB==", "Ad Stats failed to load", (Throwable) e);
                }
                if (Logger.isDebugEnabled()) {
                    try {
                        Logger.debug("==UCB==", "Loaded ucb data: %s", (Object) Util.ObjToJSONString(this.adStats.ucbData));
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeAdStats() {
        synchronized (this.adStatsMonitor) {
            try {
                Util.ObjToJSON(adManagerCallback.getActivity(), AD_STATS_FILE_NAME, this.adStats);
            } catch (IOException e) {
            }
            if (Logger.isDebugEnabled()) {
                try {
                    Logger.debug("==UCB==", "Stored ucb data: %s", (Object) Util.ObjToJSONString(this.adStats.ucbData));
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void updateStats(String adProvider, int status, long dt) {
        synchronized (this.adStatsMonitor) {
            this.adStats.updateStats(adProvider, status, dt);
        }
    }

    public void updateUcbStats(String adProvider, AdProviderBase.AdProviderStats adProviderStats) {
        synchronized (this.adStatsMonitor) {
            this.adStats.updateUcbStats(adProvider, adProviderStats);
        }
    }

    public float getDPI() {
        Display display = adManagerCallback.getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        return metrics.density;
    }

    public int getScreenWidth() {
        Display display = adManagerCallback.getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        return metrics.widthPixels;
    }

    public int getScreenWidthLP() {
        Display display = adManagerCallback.getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        return (int) (metrics.widthPixels / metrics.density);
    }

    public int getScreenHeight() {
        Display display = adManagerCallback.getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        return metrics.heightPixels;
    }

    public int getScreenHeightLP() {
        Display display = adManagerCallback.getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        return (int) (metrics.heightPixels / metrics.density);
    }

    static int getFingerPrint(String name) {
        return getFingerPrint(name, bannerFingerPrints);
    }

    public static int getFingerPrint(String name, String[] fingerPrints) {
        Logger.debug("==1030==", "name = %s", (Object) name);
        if (name == null) {
            return 0;
        }
        for (int i = 0; i < fingerPrints.length; i++) {
            if (fingerPrints[i].toLowerCase(Locale.US).equals(name.toLowerCase(Locale.US))) {
                Logger.debug("==1030==", "fp = %s", (Object) Integer.valueOf(i + 1));
                return i + 1;
            }
        }
        throw new RuntimeException("No fingerprint for " + name);
    }

    public boolean canShowFullPageAd() {
        boolean hasEnoughTimePassed;
        synchronized (this.showFullPageAdMonitor) {
            if (this.jsonResponse == null) {
                hasEnoughTimePassed = false;
            } else if (adManagerCallback.ignoreInterstitialLoadInterval() || adManagerCallback.isInDebugMode()) {
                hasEnoughTimePassed = true;
            } else {
                Context c = adManagerCallback.getActivity();
                long shownTime = Math.max(Premium.getLastAdShown(c), Math.max(Interstitial.getLastAdShown(c), O7InterstitialViewHelper.getLastAdShown(c)));
                long currentTime = System.currentTimeMillis();
                long minElapsedTimeMs = this.jsonResponse.adFullScreenTimespan * 1000;
                hasEnoughTimePassed = false;
                if (currentTime > APP_START_TIME + (this.jsonResponse.ad.adDelayFirstInterstitialCallSec * 1000)) {
                    hasEnoughTimePassed = currentTime > shownTime + minElapsedTimeMs;
                } else {
                    Logger.debug(TAG, "not enough time has passed since app start to show interstitial");
                }
                Logger.debug(TAG, "%s", (Object) Boolean.valueOf(hasEnoughTimePassed));
                if (!hasEnoughTimePassed) {
                    Logger.debug(TAG, "ETA: %s s", (Object) Long.valueOf(((shownTime + minElapsedTimeMs) - currentTime) / 1000));
                }
            }
        }
        return hasEnoughTimePassed;
    }

    public int timeToWaitForAdToShowSeconds() {
        if (this.unityAdManagerCallback == null) {
            return 0;
        }
        if (this.jsonResponse == null) {
            return 3;
        }
        return this.jsonResponse.ad.timeToWaitForAdToShowSeconds;
    }

    public void checkIfInterstitialWillBeShown(String providerName) {
        if (this.unityAdManagerCallback != null) {
            int timeToWaitForAdToShowSeconds = timeToWaitForAdToShowSeconds();
            final ActivityCallbacks activityCallbacks = ActivityCallbacks.create();
            Logger.debug(ActivityCallbacks.TAG, "Checking if interstitial: %s, was shown in %s seconds", providerName, Integer.valueOf(timeToWaitForAdToShowSeconds));
            ActivityCallbacks.register(getActivity(), activityCallbacks);
            new Handler().postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.19
                @Override // java.lang.Runnable
                public void run() {
                    ActivityCallbacks.unregister(BaseAdManager.this.getActivity(), activityCallbacks);
                    boolean isNewActivityStarted = activityCallbacks.isNewActivityStarted();
                    Logger.debug(ActivityCallbacks.TAG, "Interstitial was shown: %s", (Object) Boolean.valueOf(isNewActivityStarted));
                    if (!isNewActivityStarted && BaseAdManager.this.unityAdManagerCallback != null) {
                        BaseAdManager.this.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.BaseAdManager.19.1
                            @Override // java.lang.Runnable
                            public void run() {
                                BaseAdManager.this.unityAdManagerCallback.interstitialWasNotShown();
                            }
                        });
                    }
                }
            }, timeToWaitForAdToShowSeconds * 1000);
        }
    }

    @Deprecated
    public boolean canUseTwitter() {
        return canUseOver13AdPositions();
    }

    public static boolean canUseOver13AdPositions() {
        return getAgeGateState() == 1 && !isAdTrackingDisabled();
    }

    public void setInitAdsWithoutGrid(boolean value) {
        this.mInitAdsWithoutGrid = value;
    }

    public static abstract class GridParams implements NonObfuscatable {

        @JsonProperty("_c")
        public Config cfg = new Config();

        public static class Config implements NonObfuscatable {

            @JsonProperty("t")
            public int timeout;
        }

        public String toString() {
            return "" + getClass().getName() + "{" + getParams() + "}@" + hashCode();
        }

        protected String getParams() {
            return "";
        }
    }
}
