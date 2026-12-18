package com.outfit7.talkingfriends.ad.interstitials;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.util.DisplayMetrics;
import android.view.Display;
import android.widget.Toast;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.my.target.be;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Connectivity;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdInterfaces;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdProviderBase;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.outfit7.talkingfriends.ad.S2SInterstitial;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.exceptions.AgeGateNotPassedException;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.outfit7.talkingfriends.tests.InterstitialAdsTesting;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseInterstitial implements NonObfuscatable, EventListener {
    private static final String INTERSTITIAL_PROVIDERS_MANUAL_LIST = "interstitialProvidersManualList";
    private static final long MIN_TIME_SINCE_LAST_SHOWN_MILLIS = 1000;
    private static final long SLEEP_BETWEEN_CYCLES_SECONDS = 10;
    private static Set<String> lastAdProviders;

    @Deprecated
    public static List<String> s2sProviders;
    public BaseAdManager.AdManagerCallback adManagerCallback;
    public int adWidthLP;
    private Ads currAdProvider;
    private int failedType;
    protected boolean fake;
    private boolean fetchInProgress;
    private boolean ignoreOnePerSessionRule;
    private boolean isResumed;
    private long lastFetchTime;
    private long lastShownTime;
    private int nStopFetching;
    private long shownTime;
    private Toast toast;
    private static final String TAG = Logger.createTag(BaseInterstitial.class, "BaseInterstitial");
    protected static boolean haveInterstitials = true;
    protected static final Map<String, Ads> adProviders = new HashMap();
    private static String[] fullPageFingerPrints = {"s2s:adsyolo", "s2s:applovin", "s2s:dmg", "s2s:lifestreet", "s2s:loopme", "s2s:nasmedia", "s2s:smaato", "s2s:tapsense", "s2s:todacell", "s2s:vserv", "s2s:wapstart"};
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static List<String> _s2sProviders = new ArrayList(Arrays.asList("s2s:inmobi:3:{ }", "s2s:inmobi_13plus:3:{ }", "s2s:ironsource_clip:10:{ }", "s2s:loopme:5:{ }", "s2s:loopme_clip:7:{ }", "s2s:nasmedia:3:{ }", "s2s:smaato:17:{ }", "s2s:smaato_2nd:17:{ }", "s2s:smaato_clip:10:{ }", "s2s:smaato_rectangle:17:{ }", "s2s:smaato_13plus:17:{ }", "s2s:tapsense:8:{ }", "s2s:taptica:8:{ }", "s2s:vdopia:2:{ }", "s2s:vdopia_clip:1:{ }", "s2s:vserv:4:{ }", "s2s:tremor_clip:4:{ }", "s2s:ironsource_clip:12:{ }", "s2s:inneractive_13plus_clip:6:{ }", "s2s:inneractive:4:{ }", "s2s:inneractive_13plus:4:{ }", "s2s:cheetah:1:{ }", "s2s:mytarget:3:{ }", "s2s:zplay:5:{ }", "s2s:mobvista:1:{ }", "s2s:madhouse:1:{ }", "s2s:openx_13plus:2:{ }", "s2s:machinezone_13plus:3:{ }", "s2s:mezzomedia:1:{ }", "s2s:pubnative:2:{ }", "s2s:pokkt:1:{ }", "s2s:pokkt_13plus:1:{ }", "s2s:mpoint:2:{ }", "s2s:displayio:1:{ }", "s2s:superawesome:1:{ }"));
    private Lock adLock = new ReentrantLock();
    private int nShown = 1;

    /* JADX INFO: loaded from: classes3.dex */
    public interface Ads {
        boolean canFetchNewAd();

        void disable();

        boolean disabled();

        void expire();

        void fetchAd();

        void finish();

        String getGridName();

        String getName();

        String getStatsName();

        boolean haveAd();

        void hideAd();

        void init();

        void invalidate();

        void loadAd(int i);

        void logClickedEvent();

        void logClosedEvent();

        void logShownEvent(String str);

        Ads newInstance();

        void onPause();

        void onResume();

        void setGridName(String str);

        void setGridParams(String str);

        void setScene(String str);

        boolean showAd();
    }

    public BaseAdManager.AdManagerCallback getAdManagerCallback() {
        return this.adManagerCallback;
    }

    public static void disable() {
        haveInterstitials = false;
    }

    public BaseInterstitial(BaseAdManager.AdManagerCallback adManagerCallback) {
        if (haveInterstitials) {
            this.adManagerCallback = adManagerCallback;
            measureWidth();
            setupProviders();
            adManagerCallback.getAdManager().setInterstitial(this);
            EventBus.getInstance().addListener(-13, this);
        }
    }

    private void measureWidth() {
        Display display = this.adManagerCallback.getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics metrics = new DisplayMetrics();
        display.getMetrics(metrics);
        this.adWidthLP = Math.round(metrics.widthPixels / metrics.density);
    }

    public BaseInterstitial() {
        if (haveInterstitials) {
            this.fake = true;
            setupProviders();
        }
    }

    public void onPause(Activity main) {
        if (haveInterstitials) {
            this.isResumed = false;
            if (this.currAdProvider != null && (this.currAdProvider instanceof BaseAd)) {
                ((BaseAd) this.currAdProvider).onPause();
            }
        }
    }

    public void onResume(Activity main) {
        if (haveInterstitials) {
            this.isResumed = true;
            if (this.currAdProvider != null && (this.currAdProvider instanceof BaseAd)) {
                ((BaseAd) this.currAdProvider).onResume();
            }
        }
    }

    public void onStart(Activity main) {
        if (!haveInterstitials) {
        }
    }

    public void onStop(Activity main) {
        if (!haveInterstitials) {
        }
    }

    public void onDestroy(Activity main) {
        if (!haveInterstitials) {
        }
    }

    public void onNewIntent() {
        if (!haveInterstitials) {
        }
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        Logger.debug(TAG, "onEvent");
        if (eventId == -13) {
            onNewIntent();
        }
    }

    public static Map<String, Ads> getAdProviderList() {
        return adProviders;
    }

    protected void setupProviders() {
        adProviders.put("no-interstitial", new NoInterstitialAds());
    }

    public void disableProvider(String provider) {
        BaseAdManager.DynamicAdParams params = AdManager.dynamicSdkSetup(provider);
        Logger.debug("==234==", "params = %s", (Object) params);
        Ads adProvider = adProviders.get(params.name.toLowerCase(Locale.US));
        if (adProvider == null) {
            throw new IllegalArgumentException(provider + " does not exist.");
        }
        adProvider.disable();
    }

    public static String[] getAvailableProviders() {
        Set<String> providerSet = new HashSet<>(adProviders.keySet());
        for (String s : _s2sProviders) {
            BaseAdManager.DynamicAdParams nameParts = AdManager.dynamicSdkSetup(s);
            if (nameParts.isS2S) {
                providerSet.add("s2s:" + nameParts.name);
            }
        }
        List<String> providers = new LinkedList<>(providerSet);
        Collections.sort(providers, new Comparator<String>() { // from class: com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.1
            @Override // java.util.Comparator
            public int compare(String l, String r) {
                if (l.equalsIgnoreCase("no-interstitial")) {
                    return -1;
                }
                if (r.equalsIgnoreCase("no-interstitial")) {
                    return 1;
                }
                if (l.startsWith("s2s") && !r.startsWith("s2s")) {
                    return 1;
                }
                if (l.startsWith("s2s") || !r.startsWith("s2s")) {
                    return l.compareToIgnoreCase(r);
                }
                return -1;
            }
        });
        providers.add(0, BaseAdManager.ALL_AVAILABLE);
        providers.add(0, "Grid defined");
        return (String[]) providers.toArray(new String[0]);
    }

    public void init() {
        if (haveInterstitials) {
            JSONResponse jsonResponse = getJsonResponse();
            if (jsonResponse.fullPageAdProviders != null) {
                setFullPageAdProviders(jsonResponse, getManuallySelectedProvider());
                for (int i = 0; i < jsonResponse.fullPageAdProviders.size(); i++) {
                    String provider = jsonResponse.fullPageAdProviders.get(i);
                    BaseAdManager.DynamicAdParams params = AdManager.dynamicSdkSetup(provider);
                    Logger.debug("==234==", "params = %s", (Object) params.params);
                    Ads adProvider = adProviders.get(params.isS2S ? "s2s:" : "" + params.name.toLowerCase(Locale.US));
                    if (adProvider != null) {
                        adProvider.setGridParams(params.params);
                        try {
                            adProvider.init();
                        } catch (AgeGateNotPassedException e) {
                            adProvider.disable();
                            showMsg(e.getMessage());
                            Logger.error(TAG, "", (Throwable) e);
                        } catch (MissingAdProviderIdException e2) {
                            adProvider.disable();
                            showMsg(e2.getMessage());
                            Logger.error(TAG, "", (Throwable) e2);
                        }
                    }
                }
            }
        }
    }

    private void logWithScene(String event, String scene) {
        logWithDurationAndScene(event, null, -1, 0L, scene);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logWithDurationAndScene(String event, String provider, int index, long duration, String scene) {
        String event2 = "interstitial-" + event;
        List<String> events = new ArrayList<>();
        String carrier = AdProviderBase.getCarrier();
        if (carrier.length() > 0) {
            events.add("p1");
            events.add(carrier);
        }
        events.add("p2");
        events.add(provider);
        if ("interstitial-loaded".equals(event2) || "interstitial-load-failed".equals(event2) || "interstitial-clicked".equals(event2) || "interstitial-closed".equals(event2)) {
            events.add("p3");
            events.add("" + duration);
        }
        events.add("p4");
        events.add("" + index);
        if ("interstitial-load-failed".equals(event2)) {
            events.add("p5");
            switch (this.failedType) {
                case 1:
                    events.add("no-fill");
                    break;
                case 2:
                    events.add(be.a.eD);
                    break;
                case 3:
                    events.add("error");
                    break;
                default:
                    events.add("error");
                    break;
            }
        }
        this.adManagerCallback.getAdManager().logEvent(event2, CampaignUnit.JSON_KEY_ADS, (String[]) events.toArray(new String[0]));
        if ("interstitial-shown".equals(event2)) {
            this.adManagerCallback.getAdManager().logEvent(event2, "ads-show", true, (String[]) events.toArray(new String[0]));
        }
        Logger.debug("==880==", "event = %s", (Object) event2);
        Logger.debug("==880==", "provider = %s", (Object) provider);
        Logger.debug("==880==", "index = %s", (Object) Integer.valueOf(index));
        Logger.debug("==880==", "duration = %s", (Object) Long.valueOf(duration));
        Logger.debug("==880==", "scene = %s", (Object) scene);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logSimpleEvent(String event, String provider, int index, String jsonData) {
        List<String> events = new ArrayList<>();
        events.add("p1");
        events.add(event);
        events.add("p2");
        events.add(provider);
        events.add("p3");
        events.add("" + index);
        if (jsonData != null) {
            events.add("data");
            events.add(jsonData);
        }
        this.adManagerCallback.getAdManager().logEvent("interstitial-custom-event", CampaignUnit.JSON_KEY_ADS, (String[]) events.toArray(new String[0]));
        Logger.debug("==880==", "event = %s", (Object) event);
        Logger.debug("==880==", "provider = %s", (Object) provider);
        Logger.debug("==880==", "index = %s", (Object) Integer.valueOf(index));
        Logger.debug("==880==", "jsonData = %s", (Object) jsonData);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public abstract class BaseAd<T extends BaseAdManager.GridParams> implements Ads {
        protected int adShown;
        private boolean disabled;
        private AdProviderBase.FingerprintPayload fpPayload;
        private String gridName;
        private T gridParams;
        private int index;
        private long loadStartMillis;
        private boolean mIsCurrentAdProviderFetchInProgress;
        private String scene;
        protected boolean wasAdLoaded;
        private Lock loadLock = new ReentrantLock();
        private Condition loadCond = this.loadLock.newCondition();
        private long timeout = AdManager.INTERSTITIAL_AD_REFRESH_TIMEOUT;

        protected abstract T newGridParams();

        public BaseAd() {
        }

        long getTimeout() {
            return this.timeout;
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public boolean canFetchNewAd() {
            return true;
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public String getName() {
            return getClass().getSimpleName();
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public String getStatsName() {
            return "interstitial:" + getName() + ":" + this.index;
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void loadAd(int index) {
            this.index = index;
            this.loadLock.lock();
            try {
                this.mIsCurrentAdProviderFetchInProgress = true;
                BaseInterstitial.this.adManagerCallback.getActivity();
                logWithScene("requested", this.scene);
                this.loadStartMillis = System.currentTimeMillis();
                BaseInterstitial.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BaseAd.this.fetchAd();
                    }
                });
                try {
                    Logger.debug("==loadCond==", "loadAd awaiting signal: %s", (Object) this.loadCond);
                    if (!this.loadCond.await(getTimeout(), TimeUnit.MILLISECONDS)) {
                        Logger.debug("==loadCond==", "loadAd failed: %s", (Object) this.loadCond);
                        adFailed(2);
                    } else {
                        Logger.debug("==loadCond==", "loadAd condition signaled: %s", (Object) this.loadCond);
                    }
                } catch (InterruptedException e) {
                }
            } finally {
                this.mIsCurrentAdProviderFetchInProgress = false;
                this.loadLock.unlock();
            }
        }

        protected boolean isCurrentAdProviderFetchInProgress() {
            return this.mIsCurrentAdProviderFetchInProgress;
        }

        public void adLoaded() {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==010==", "adLoaded, provider = %s", (Object) getName());
            }
            synchronized (this) {
                if (this.loadStartMillis != 0) {
                    long tm = System.currentTimeMillis();
                    long dt = tm - this.loadStartMillis;
                    this.loadStartMillis = 0L;
                    BaseInterstitial.this.adManagerCallback.getAdManager().updateStats(getStatsName(), 0, dt < getTimeout() ? dt : getTimeout());
                    logWithDuration(Constants.ParametersKeys.LOADED, dt);
                }
            }
            BaseInterstitial.this.adLock.lock();
            try {
                if (BaseInterstitial.this.currAdProvider == null) {
                    BaseInterstitial.this.currAdProvider = this;
                    if (!BaseInterstitial.this.adManagerCallback.isInDebugMode()) {
                        BaseInterstitial.this.showMsg("Loaded interstitial " + getName());
                    }
                    BaseInterstitial.this.adManagerCallback.interstitialLoaded();
                    this.wasAdLoaded = true;
                }
                BaseInterstitial.this.adLock.unlock();
                this.loadLock.lock();
                try {
                    Logger.debug("==loadCond==", "loadAd signal success <<< :%s", (Object) this.loadCond);
                    this.loadCond.signal();
                } finally {
                    this.loadLock.unlock();
                }
            } catch (Throwable th) {
                BaseInterstitial.this.adLock.unlock();
                throw th;
            }
        }

        public void adFailed(int reason) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==010==", "adFailed, provider = %s", (Object) getName());
            }
            synchronized (this) {
                if (this.loadStartMillis != 0) {
                    long tm = System.currentTimeMillis();
                    long dt = tm - this.loadStartMillis;
                    this.loadStartMillis = 0L;
                    BaseInterstitial.this.adManagerCallback.getAdManager().updateStats(getStatsName(), reason, dt < getTimeout() ? dt : getTimeout());
                    BaseInterstitial.this.failedType = reason;
                    logWithDuration("load-failed", dt);
                }
            }
            if (!BaseInterstitial.this.adManagerCallback.isInDebugMode()) {
                BaseInterstitial.this.showMsg("Failed interstitial " + getName());
            }
            this.loadLock.lock();
            try {
                Logger.debug("==loadCond==", "loadAd signal fail: %s", (Object) this.loadCond);
                this.loadCond.signal();
            } finally {
                this.loadLock.unlock();
            }
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void hideAd() {
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public boolean disabled() {
            return this.disabled;
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void disable() {
            if (Logger.isWarningEnabled()) {
                Logger.warning(BaseInterstitial.TAG, "Disabling %s", (Object) getName());
            }
            this.disabled = true;
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void invalidate() {
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void logShownEvent(String scene) {
            BaseInterstitial.this.shownTime = System.currentTimeMillis();
            logWithScene("shown", scene);
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void logClickedEvent() {
            logWithDuration("clicked", System.currentTimeMillis() - BaseInterstitial.this.shownTime);
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void logClosedEvent() {
            logWithDuration("closed", System.currentTimeMillis() - BaseInterstitial.this.shownTime);
            AdInterfaces.UnityAdManagerCallback unityAdManagerCallback = getAdManager().getUnityAdManagerCallback();
            if (unityAdManagerCallback != null) {
                unityAdManagerCallback.interstitialWasClosed();
            }
        }

        private void log(String event) {
            logWithDuration(event, 0L);
        }

        private void logWithScene(String event, String scene) {
            logWithDurationAndScene(event, 0L, scene);
        }

        private void logWithDuration(String event, long duration) {
            logWithDurationAndScene(event, duration, null);
        }

        private void logWithDurationAndScene(String event, long duration, String scene) {
            BaseInterstitial.this.logWithDurationAndScene(event, getGridName(), this.index, duration, scene);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void logEvent(String event) {
            logEvent(event, null);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void logEvent(String event, String jsonData) {
            BaseInterstitial.this.logSimpleEvent(event, getGridName(), this.index, jsonData);
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void setScene(String scene) {
            this.scene = scene;
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void expire() {
            Logger.debug(BaseInterstitial.TAG, "Ad expired");
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void onResume() {
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void onPause() {
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void init() {
        }

        public Activity getActivity() {
            return BaseInterstitial.this.getAdManagerCallback().getActivity();
        }

        public boolean isInTestMode() {
            return BaseInterstitial.this.getAdManagerCallback().getAdManager().runAdsInTestMode();
        }

        public int getPayload() {
            return this.fpPayload.payload;
        }

        public long getTimestamp() {
            return this.fpPayload.timestamp;
        }

        public void setTimestampAndPayload() {
            this.fpPayload = new AdProviderBase.FingerprintPayload();
        }

        public AdManager getAdManager() {
            return BaseInterstitial.this.adManagerCallback.getAdManager();
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void setGridName(String name) {
            this.gridName = name;
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public String getGridName() {
            return this.gridName == null ? getName() : this.gridName;
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void finish() {
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void setGridParams(String str) {
            Logger.debug("==234==", "json = %s", (Object) str);
            this.gridParams = (T) newGridParams();
            Logger.debug("==234==", "new gridParams  = %s", (Object) this.gridParams);
            String name = this.gridParams.getClass().getName();
            if ((name != null && name.contains("S2SInterstitial")) || name.contains("S2SClipInterstitial")) {
                Logger.debug("==234==", "Skipping S2S class from setting grid params with name: %s", (Object) name);
                return;
            }
            try {
                this.gridParams = (T) Util.JSONStringToObj(str, this.gridParams.getClass());
                Logger.debug("==234==", "grid gridParams = %s", (Object) this.gridParams);
            } catch (Exception e) {
                Logger.debug("==234==", "", (Throwable) e);
            }
        }

        protected T getGridParams() {
            return this.gridParams == null ? (T) newGridParams() : this.gridParams;
        }

        protected BaseAd copyGridParams(BaseAd ad) {
            this.gridParams = ad.gridParams;
            if (this.gridParams != null && this.gridParams.cfg != null && this.gridParams.cfg.timeout > 0) {
                this.timeout = ad.gridParams.cfg.timeout;
            }
            return this;
        }
    }

    public Ads getCurrAdProvider() {
        return this.currAdProvider;
    }

    private void resetCurrAdProvider() {
        this.adLock.lock();
        try {
            this.currAdProvider = null;
        } finally {
            this.adLock.unlock();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class NoInterstitialAds extends BaseAd {
        private NoInterstitialAds() {
            super();
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public void fetchAd() {
            adLoaded();
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public boolean showAd() {
            getAdManager().checkIfInterstitialWillBeShown(getName());
            return true;
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public Ads newInstance() {
            return BaseInterstitial.this.new NoInterstitialAds();
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
        public boolean haveAd() {
            return false;
        }

        @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
        protected BaseAdManager.GridParams newGridParams() {
            return new BaseAdManager.GridParams() { // from class: com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.NoInterstitialAds.1
            };
        }
    }

    private static class JSONResponse implements NonObfuscatable {
        public Ad ad;
        public long adFullScreenTimespan;
        public boolean dontShowFullPageAdsOnSlowConnection;
        public List<String> fullPageAdProviders;

        /* JADX INFO: loaded from: classes3.dex */
        public static class Ad implements NonObfuscatable {
            public long maxInterstitialCachingTimeSeconds = 120;
        }

        private JSONResponse() {
            this.adFullScreenTimespan = 300L;
            this.dontShowFullPageAdsOnSlowConnection = true;
            this.ad = new Ad();
        }
    }

    public long getAdFullScreenTimespan() {
        Activity main = this.adManagerCallback.getActivity();
        JSONResponse jsonResponse = null;
        try {
            jsonResponse = (JSONResponse) Util.JSONToObj(main, GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
        } catch (IOException e) {
        }
        return jsonResponse.adFullScreenTimespan;
    }

    public static boolean shouldUseO7Interstitials(Activity main) {
        if (!haveInterstitials) {
            return false;
        }
        JSONResponse jsonResponse = null;
        try {
            jsonResponse = (JSONResponse) Util.JSONToObj(main, GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
        } catch (IOException e) {
        }
        if (jsonResponse != null && jsonResponse.fullPageAdProviders != null) {
            return jsonResponse.fullPageAdProviders.contains(AppleConstantsExtended.kEventSmsOpenedO7Interstitial);
        }
        return false;
    }

    public void resetShownFlag() {
        Logger.debug(TAG, "resetShownFlag(): current nShown: %s, now setting nShown to 1", (Object) Integer.valueOf(this.nShown));
        this.nShown = 1;
    }

    private BaseAd newS2SInterstitial(String adProvider, String version, String params) {
        return adProvider.endsWith("_clip") ? new S2SClipInterstitial((Interstitial) this, adProvider.substring(0, adProvider.length() - "_clip".length()), version, params) : new S2SInterstitial((Interstitial) this, adProvider, version, params);
    }

    private void setupS2S(List<String> ads) {
        if (ads != null) {
            for (String adProviderName : ads) {
                BaseAdManager.DynamicAdParams nameParts = AdManager.dynamicSdkSetup(adProviderName);
                if (nameParts.isS2S) {
                    Ads ap = adProviders.get("s2s:" + nameParts.name);
                    if (ap != null) {
                        ap.finish();
                    }
                    adProviders.put("s2s:" + nameParts.name, newS2SInterstitial(nameParts.name, nameParts.s2sVersion, nameParts.params));
                }
            }
        }
    }

    public boolean shouldIgnoreOnePerSessionRule() {
        return this.ignoreOnePerSessionRule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void fetchInterstitial(int nStopFetching, boolean ignoreOnePerSessionRule, String scene) {
        try {
            JSONResponse jsonResponse = getJsonResponse();
            long now = System.currentTimeMillis();
            if (now - this.lastFetchTime > jsonResponse.ad.maxInterstitialCachingTimeSeconds * 1000) {
                if (this.currAdProvider != null) {
                    this.currAdProvider.expire();
                }
                resetShownFlag();
            }
            long last = getLastAdShown();
            if (now - last >= 1000) {
                if (this.nShown == 0) {
                    Logger.debug(TAG, "nShown = 0, not fetching new ad");
                } else {
                    Logger.debug("==888==", "Fetching interstitial");
                    resetCurrAdProvider();
                    try {
                        lastAdProviders = (Set) Util.JSONToObj(this.adManagerCallback.getActivity(), "interstitial.lastAdProviders", HashSet.class);
                    } catch (IOException e) {
                    }
                    if (lastAdProviders == null) {
                        lastAdProviders = new HashSet();
                    }
                    if (!jsonResponse.dontShowFullPageAdsOnSlowConnection || Connectivity.isConnectedFast(this.adManagerCallback.getActivity()) || this.adManagerCallback.isInDebugMode()) {
                        this.ignoreOnePerSessionRule = ignoreOnePerSessionRule;
                        if ((this.adManagerCallback.canShowInterstitial() || this.adManagerCallback.isInDebugMode()) && this.adManagerCallback.getAdManager().canShowFullPageAd()) {
                            if (this.adManagerCallback.isInDebugMode()) {
                                if (jsonResponse.fullPageAdProviders == null) {
                                    jsonResponse.fullPageAdProviders = new ArrayList();
                                }
                                AdManager.addOrReplaceProviders(_s2sProviders, jsonResponse.fullPageAdProviders);
                            }
                            setupS2S(jsonResponse.fullPageAdProviders);
                            String selectedProvider = getManuallySelectedProvider();
                            setFullPageAdProviders(jsonResponse, selectedProvider);
                            init();
                            if (jsonResponse.fullPageAdProviders != null && jsonResponse.fullPageAdProviders.size() != 0 && jsonResponse.adFullScreenTimespan >= 0) {
                                try {
                                    this.fetchInProgress = true;
                                    int nWaterfallCycleCount = 0;
                                    loop0: while (true) {
                                        int i = 0;
                                        int nWaterfallCycleCount2 = nWaterfallCycleCount;
                                        while (true) {
                                            if (i >= jsonResponse.fullPageAdProviders.size() || !Util.isOnline(this.adManagerCallback.getActivity())) {
                                                nWaterfallCycleCount = nWaterfallCycleCount2;
                                                break;
                                            }
                                            if (!this.isResumed) {
                                                Logger.debug(TAG, "Fetch interstitial: App is not resumed. Returning");
                                                break loop0;
                                            }
                                            if (this.nStopFetching > nStopFetching) {
                                                Logger.debug(TAG, "Fetch interstitial: Will stop fetching now");
                                                break loop0;
                                            }
                                            nWaterfallCycleCount = nWaterfallCycleCount2 + 1;
                                            if (nWaterfallCycleCount2 == 0) {
                                                Logger.debug("==877==", "start interstitial waterfall");
                                                this.adManagerCallback.getAdManager().logEvent("interstitial-waterfall-started", CampaignUnit.JSON_KEY_ADS, new String[0]);
                                            }
                                            BaseAdManager.DynamicAdParams params = AdManager.dynamicSdkSetup(jsonResponse.fullPageAdProviders.get(i));
                                            Logger.debug("==234==", "params = %s", (Object) params);
                                            Ads adProvider = adProviders.get((params.isS2S ? "s2s:" : "") + params.name.toLowerCase(Locale.US));
                                            if (adProvider == null) {
                                                Logger.error(TAG, "The adprovider by the name: %s, was not found. Returning", params.name, new Exception());
                                            } else if (adProvider.disabled()) {
                                                if (Logger.isErrorEnabled()) {
                                                    Logger.error("==720==", "Disabled interstitital: %s", (Object) params.name.toLowerCase(Locale.US));
                                                }
                                            } else if (!BaseAdManager.ALL_AVAILABLE.equalsIgnoreCase(selectedProvider) || !lastAdProviders.contains(adProvider.getClass().getName())) {
                                                if (!adProvider.canFetchNewAd()) {
                                                    break;
                                                }
                                                Ads adProvider2 = adProvider.newInstance();
                                                adProvider2.setGridName((params.isS2S ? "s2s:" : "") + params.name);
                                                if (adProvider2.disabled()) {
                                                    Logger.debug("==720==", "Disabled: %s", (Object) adProvider2);
                                                } else {
                                                    if (Logger.isDebugEnabled()) {
                                                        Logger.debug("==010==", "Trying adProvider %s", (Object) adProvider2.getName());
                                                    }
                                                    lastAdProviders.add(adProvider2.getClass().getName());
                                                    try {
                                                        Util.ObjToJSON(this.adManagerCallback.getActivity(), "interstitial.lastAdProviders", lastAdProviders);
                                                    } catch (IOException e2) {
                                                    }
                                                    if (!this.adManagerCallback.isInDebugMode()) {
                                                        showMsg("Try interstitial " + adProvider2.getName());
                                                    }
                                                    long tm = System.currentTimeMillis();
                                                    adProvider2.setScene(scene);
                                                    Logger.debug(TAG, "fetchInterstitial(): current nShown: %s", (Object) Integer.valueOf(this.nShown));
                                                    adProvider2.loadAd(i);
                                                    if (this.currAdProvider != null) {
                                                        Logger.debug(TAG, "fetchInterstitial(): nShown is now being set to 0");
                                                        this.nShown = 0;
                                                        this.lastFetchTime = tm;
                                                        break loop0;
                                                    }
                                                }
                                            }
                                            i++;
                                            nWaterfallCycleCount2 = nWaterfallCycleCount;
                                        }
                                        lastAdProviders = new HashSet();
                                        try {
                                            Thread.sleep(10000L);
                                        } catch (InterruptedException e3) {
                                        }
                                    }
                                    this.fetchInProgress = false;
                                    if (Logger.isDebugEnabled()) {
                                        Logger.debug("==010==", "currAdProvider = %s", (Object) (this.currAdProvider == null ? null : this.currAdProvider.getName()));
                                    }
                                } catch (Throwable th) {
                                    this.fetchInProgress = false;
                                    throw th;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean fetchInterstitialAutomaticTest() {
        JSONResponse jsonResponse = getJsonResponse();
        resetCurrAdProvider();
        if (this.adManagerCallback.isInDebugMode()) {
            if (jsonResponse.fullPageAdProviders == null) {
                jsonResponse.fullPageAdProviders = new ArrayList();
            }
            AdManager.addOrReplaceProviders(_s2sProviders, jsonResponse.fullPageAdProviders);
        }
        setupS2S(jsonResponse.fullPageAdProviders);
        String selectedProvider = getManuallySelectedProvider();
        setFullPageAdProviders(jsonResponse, selectedProvider);
        BaseAdManager.DynamicAdParams params = AdManager.dynamicSdkSetup(jsonResponse.fullPageAdProviders.get(0));
        Ads adProvider = adProviders.get(params.name.toLowerCase(Locale.US));
        if (adProvider == null) {
            Logger.warning(InterstitialAdsTesting.TAG, "The provider %s, does not exist", (Object) params.name);
            return false;
        }
        final Ads adProvider2 = adProvider.newInstance();
        adProvider2.setGridName(params.name);
        showMsg("Try interstitial " + adProvider2.getName());
        handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.2
            @Override // java.lang.Runnable
            public void run() {
                adProvider2.init();
                adProvider2.fetchAd();
            }
        });
        return true;
    }

    private void setFullPageAdProviders(JSONResponse jsonResponse, String selectedProvider) {
        if (!"Grid defined".equalsIgnoreCase(selectedProvider)) {
            if (BaseAdManager.ALL_AVAILABLE.equalsIgnoreCase(selectedProvider)) {
                jsonResponse.fullPageAdProviders = new ArrayList(adProviders.keySet());
            } else {
                jsonResponse.fullPageAdProviders = new ArrayList();
                jsonResponse.fullPageAdProviders.add(AdManager.getHardcodedProviderInfo(selectedProvider, _s2sProviders));
            }
        }
    }

    @NonNull
    private String getManuallySelectedProvider() {
        SharedPreferences settings = this.adManagerCallback.getPreferences();
        String preferenceName = settings.getString("interstitialProvidersManualList", "Grid defined");
        String name = getAdManagerCallback().getAdManager().matchDebugAdproviderNameWithGridName(getJsonResponse().fullPageAdProviders, preferenceName);
        return name;
    }

    public void setManuallySelectedProvider(String name) {
        this.adManagerCallback.getPreferences().edit().putString("interstitialProvidersManualList", name).apply();
    }

    @NonNull
    private JSONResponse getJsonResponse() {
        JSONResponse jsonResponse = null;
        try {
            jsonResponse = (JSONResponse) Util.JSONToObj(this.adManagerCallback.getActivity(), GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
        } catch (IOException e) {
        }
        if (jsonResponse == null) {
            jsonResponse = new JSONResponse();
        }
        JSONResponse periodicAdResponse = (JSONResponse) AdManager.usePeriodicAdsOverGridAds(this.adManagerCallback.getActivity(), JSONResponse.class);
        if (periodicAdResponse != null) {
            Logger.debug("==1010==", "using periodicAdResponse");
            jsonResponse.fullPageAdProviders = periodicAdResponse.fullPageAdProviders;
        }
        return jsonResponse;
    }

    public void showMsg(final String msg) {
        if (this.adManagerCallback.isInDebugMode()) {
            this.adManagerCallback.getActivity();
            handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.3
                @Override // java.lang.Runnable
                public void run() {
                    if (BaseInterstitial.this.toast == null) {
                        BaseInterstitial.this.toast = Toast.makeText(BaseInterstitial.this.adManagerCallback.getActivity().getApplicationContext(), "", 0);
                        BaseInterstitial.this.toast.setGravity(81, 0, 0);
                    }
                    BaseInterstitial.this.toast.setText(msg);
                    BaseInterstitial.this.toast.show();
                }
            });
        }
    }

    private boolean showInterstitial(String scene) {
        this.adLock.lock();
        try {
            if (this.adManagerCallback.isRecording()) {
                return false;
            }
            if (!Util.isOnline(this.adManagerCallback.getActivity())) {
                return false;
            }
            if (!this.adManagerCallback.canShowInterstitial() && !this.adManagerCallback.isInDebugMode()) {
                return false;
            }
            if (!this.adManagerCallback.getAdManager().canShowFullPageAd()) {
                return false;
            }
            if (this.currAdProvider == null) {
                if (this.fetchInProgress) {
                    logWithScene(Constants.ParametersKeys.FAILED, scene);
                }
                return false;
            }
            boolean rc = this.currAdProvider.showAd();
            if (!rc) {
                return false;
            }
            this.currAdProvider.logShownEvent(scene);
            Logger.debug(TAG, "showInterstitial(): current nShown: %s, now setting nShown to %s", Integer.valueOf(this.nShown), Integer.valueOf(this.nShown + 1));
            this.nShown++;
            setLastAdShown();
            if (!this.adManagerCallback.isInDebugMode()) {
                resetCurrAdProvider();
            }
            return true;
        } finally {
            this.adLock.unlock();
        }
    }

    private void setLastAdShown() {
        Activity main = this.adManagerCallback.getActivity();
        SharedPreferences settings = main.getSharedPreferences("prefs", 0);
        SharedPreferences.Editor editor = settings.edit();
        editor.putLong("Interstital.lastInterstitialShown", System.currentTimeMillis());
        editor.apply();
        this.adManagerCallback.interstitialShown();
    }

    public long getLastAdShown() {
        return getLastAdShown(this.adManagerCallback.getActivity());
    }

    public static long getLastAdShown(Context context) {
        SharedPreferences settings = context.getSharedPreferences("prefs", 0);
        return settings.getLong("Interstital.lastInterstitialShown", 0L);
    }

    public void fetchAd() {
        fetchAd(true);
    }

    public void fetchAdWithScene(String scene) {
        fetchAd(false, scene);
    }

    public void fetchAd(boolean ignoreOnePerSessionRule) {
        fetchAd(ignoreOnePerSessionRule, null);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial$4] */
    public void fetchAd(final boolean ignoreOnePerSessionRule, final String scene) {
        if (haveInterstitials) {
            new Thread() { // from class: com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.4
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    BaseInterstitial.this.fetchInterstitial(BaseInterstitial.this.nStopFetching, ignoreOnePerSessionRule, scene);
                }
            }.start();
        }
    }

    public void stopFetching() {
        this.nStopFetching++;
    }

    public boolean showAd() {
        return showAdWithScene(null);
    }

    public boolean showAdWithScene(String scene) {
        if (haveInterstitials) {
            return showInterstitial(scene);
        }
        return false;
    }

    public boolean hasReturned(Intent data) {
        return false;
    }

    public void hideAd() {
        if (haveInterstitials && this.currAdProvider != null) {
            this.currAdProvider.hideAd();
        }
    }

    public boolean haveAd() {
        if (haveInterstitials && this.currAdProvider != null) {
            return this.currAdProvider.haveAd();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial$5] */
    public void ageGateForceLoadNewAd() {
        new Thread() { // from class: com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.5
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                BaseInterstitial.this.adLock.lock();
                try {
                    if (BaseInterstitial.this.currAdProvider != null) {
                        BaseInterstitial.this.currAdProvider.invalidate();
                        BaseInterstitial.this.fetchAd();
                    }
                } finally {
                    BaseInterstitial.this.adLock.unlock();
                }
            }
        }.start();
    }

    public boolean isTestMode() {
        return this.adManagerCallback.getAdManager().runAdsInTestMode();
    }

    public static int getFingerPrint(String name) {
        return AdManager.getFingerPrint(name, fullPageFingerPrints);
    }
}
