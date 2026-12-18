package com.outfit7.talkingfriends.ad;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.widget.LinearLayout;
import com.outfit7.ads.barcode.AdBarcodePainter;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial;
import com.tonyodev.fetch.FetchService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import o7.org.nexage.sourcekit.mraid.MRAIDInterstitial;
import o7.org.nexage.sourcekit.mraid.MRAIDInterstitialListener;
import o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDHtmlProcessor;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDLog;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDNativeFeatureManager;
import o7.org.nexage.sourcekit.mraid.nativefeature.MRAIDNativeFeatureProvider;

/* JADX INFO: loaded from: classes.dex */
public class S2SInterstitial extends BaseInterstitial.BaseAd implements MRAIDInterstitialListener, MRAIDNativeFeatureListener, S2SProtocol.JSCallback {
    private static final String TAG = Logger.createTag(S2SInterstitial.class);
    private static Handler handler = new Handler(Looper.getMainLooper());
    private boolean adLoadedIntoWebView;
    protected String adProvider;
    private String baseUrl;
    private String beacon;
    BaseAdManager.OnBackPressedListener bpl;
    private String[] clickTrackers;
    private Condition cond;
    private String content;
    private int fingerPrint;
    private int hidden;
    private String[] impressionTrackers;
    protected Interstitial interstitial;
    private boolean loadCancelled;
    private int loaded;
    private Lock lock;
    private MRAIDInterstitial mraidView;
    private MRAIDNativeFeatureProvider nativeFeatureProvider;
    protected String params;
    private int requestedHeightDp;
    private int requestedWidthDp;
    private int shown;
    private S2STemplate template;
    private boolean useCustomLoadedSignal;
    private String userAgent;
    protected String version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S2SInterstitial(Interstitial interstitial, String adProvider, String version, String params) {
        super();
        interstitial.getClass();
        this.lock = new ReentrantLock();
        this.cond = this.lock.newCondition();
        this.bpl = new BaseAdManager.OnBackPressedListener() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.9
            @Override // com.outfit7.talkingfriends.ad.AdInterfaces.OnBackPressedListener
            public boolean onBackPressed() {
                Logger.debug("==800==", "S2S onBackPressed true");
                S2SInterstitial.this.mraidView.hide();
                return true;
            }
        };
        this.interstitial = interstitial;
        this.adProvider = adProvider;
        this.params = params;
        this.version = version;
        try {
            this.template = S2STemplate.makeS2STemplate("interstitial", adProvider, version);
        } catch (IOException e) {
            disable();
            Logger.error(TAG, "", (Throwable) e);
        }
        MRAIDNativeFeatureManager nativeFeatureManager = new MRAIDNativeFeatureManager(interstitial.adManagerCallback.getActivity(), new ArrayList(Arrays.asList(S2SAdProvider.SUPPORTED_NATIVE_FEATURES)));
        this.nativeFeatureProvider = new MRAIDNativeFeatureProvider(interstitial.adManagerCallback.getActivity(), nativeFeatureManager) { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.1
            public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
                com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            {
                this.adType = 1;
            }

            @Override // o7.org.nexage.sourcekit.mraid.nativefeature.MRAIDNativeFeatureProvider
            public void openBrowser(String url) {
                if (S2SAdProvider.useBuiltInBrowser()) {
                    this.fingerPrint = S2SInterstitial.this.getFingerPrint();
                    this.timestamp = S2SInterstitial.this.getTimestamp();
                    this.payload = S2SInterstitial.this.getPayload();
                    this.useExtendedBarcode = S2SInterstitial.this.interstitial.adManagerCallback.getAdManager().getUseExtendedBarcode();
                    this.isInDebugMode = S2SInterstitial.this.getAdManager().isInDebugMode();
                    super.openBrowser(url);
                    return;
                }
                try {
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(S2SInterstitial.this.interstitial.adManagerCallback.getActivity(), new Intent("android.intent.action.VIEW", Uri.parse(url)));
                } catch (Throwable th) {
                }
            }
        };
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public S2SInterstitial newInstance() {
        return new S2SInterstitial(this.interstitial, this.adProvider, this.version, this.params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getParams() {
        return this.params;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
    public void adLoaded() {
        if (this.loaded != 0) {
            handler.postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.2
                @Override // java.lang.Runnable
                public void run() {
                    if (S2SInterstitial.this.mraidView.canShow()) {
                        S2SInterstitial.this.mraidView.show();
                    }
                }
            }, 0L);
        } else {
            this.loaded++;
            super.adLoaded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContent(String content) {
        this.content = content;
        adLoaded();
        Logger.debug("==800==", "setContent = %s", (Object) content);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingfriends.ad.S2SInterstitial$3] */
    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void fetchAd() {
        new Thread() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                S2SInterstitial.this.fetchAd010();
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchAd010() {
        Logger.debug("==800==", "fetchAd");
        setTimestampAndPayload();
        String setup = S2SVideoManager.getTemplateContent(AdManager.INTERSTITIAL_AD_REFRESH_TIMEOUT, this.template);
        if (setup == null) {
            adFailed(3);
        } else {
            this.beacon = null;
            S2SProtocol.execJS(this.interstitial.adManagerCallback.getActivity(), setup, new AnonymousClass4(this));
        }
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.S2SInterstitial$4, reason: invalid class name */
    class AnonymousClass4 extends S2SProtocol.JSInterface {
        AnonymousClass4(S2SProtocol.JSCallback adProvider) {
            super(adProvider);
            S2SProtocol.pinJSInterface(this);
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void loadAd(final String content) {
            this.qhandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.4.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!S2SInterstitial.this.loadActualAd(content)) {
                        AnonymousClass4.this.fail();
                    }
                }
            });
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void storeAd(final String content) {
            this.qhandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.4.2
                @Override // java.lang.Runnable
                public void run() {
                    S2SInterstitial.this.setContent(content);
                }
            });
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public String getTimestampAndPayload() {
            return S2SInterstitial.this.getTimestamp() + "_" + S2SInterstitial.this.getPayload();
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void fail() {
            S2SInterstitial.this.adFailed(3);
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public String getParams() {
            return S2SInterstitial.this.getParams();
        }

        @JavascriptInterface
        public void setBeacon(String beacon) {
            S2SInterstitial.this.beacon = beacon;
            S2SInterstitial.this.userAgent = this.userAgent;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void setClickTrackers(String[] trackers) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "setClickTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
            }
            S2SInterstitial.this.userAgent = this.userAgent;
            S2SInterstitial.this.clickTrackers = trackers;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void setImpressionTrackers(String[] trackers) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "setImpressionTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
            }
            S2SInterstitial.this.userAgent = this.userAgent;
            S2SInterstitial.this.impressionTrackers = trackers;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        protected void destroy() {
            super.destroy();
            S2SProtocol.unpinJSInterface(this);
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void setFingerPrint(int fingerPrint) {
            Logger.debug("==800==", "setFingerPrint = %s", (Object) Integer.valueOf(fingerPrint));
            S2SInterstitial.this.fingerPrint = fingerPrint;
        }

        @JavascriptInterface
        public void useCustomLoadedSignal() {
            S2SInterstitial.this.useCustomLoadedSignal = true;
        }

        @JavascriptInterface
        public void setWidth(int w) {
            S2SInterstitial.this.requestedWidthDp = w;
        }

        @JavascriptInterface
        public void setHeight(int h) {
            S2SInterstitial.this.requestedHeightDp = h;
        }

        @JavascriptInterface
        public String getName() {
            return S2SInterstitial.this.adProvider;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        public void setBaseUrl(String url) {
            S2SInterstitial.this.baseUrl = url;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void logEvent(String event) {
            S2SInterstitial.this.logEvent(event);
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void logEventData(String event, String jsonData) {
            S2SInterstitial.this.logEvent(event, jsonData);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean showAd() {
        Logger.debug("==800==", "showAd");
        if (this.loaded == 0) {
            return false;
        }
        if (this.content != null && this.mraidView != null && !this.adLoadedIntoWebView) {
            return false;
        }
        if (displayAd()) {
            return true;
        }
        this.interstitial.resetShownFlag();
        return false;
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public boolean haveAd() {
        return this.loaded > 0;
    }

    private String getUserID() {
        return Util.getUniqueUserID(this.interstitial.adManagerCallback.getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean loadActualAd(final String content) {
        if (MRAIDHtmlProcessor.processRawHtml(content) == null) {
            return false;
        }
        handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.5
            @Override // java.lang.Runnable
            public void run() {
                int w;
                int h;
                if (S2SInterstitial.this.interstitial.adManagerCallback.isInDebugMode()) {
                    MRAIDLog.setLoggingLevel(MRAIDLog.LOG_LEVEL.verbose);
                } else {
                    MRAIDLog.setLoggingLevel(MRAIDLog.LOG_LEVEL.error);
                }
                S2SInterstitial.this.mraidView = new MRAIDInterstitial(S2SInterstitial.this.interstitial.adManagerCallback.getActivity(), S2SInterstitial.this.baseUrl, content, S2SAdProvider.SUPPORTED_NATIVE_FEATURES, S2SInterstitial.this, S2SInterstitial.this, S2SInterstitial.this, S2SInterstitial.this.interstitial.adManagerCallback.isInDebugMode());
                LinearLayout barCodeLayout = S2SInterstitial.this.interstitial.adManagerCallback.getAdManager().getUseExtendedBarcode() ? AdBarcodePainter.setupExtendedBarCode(S2SInterstitial.this.interstitial.adManagerCallback.getActivity(), S2SInterstitial.this.getFingerPrint(), 1, S2SInterstitial.this.getPayload(), S2SInterstitial.this.getTimestamp()) : AdBarcodePainter.setupShortBarCode(S2SInterstitial.this.interstitial.adManagerCallback.getActivity(), S2SInterstitial.this.fingerPrint);
                S2SInterstitial.this.mraidView.setBarCodeLayout(barCodeLayout);
                if (S2SInterstitial.this.requestedWidthDp > 0 && S2SInterstitial.this.requestedHeightDp > 0) {
                    w = S2SInterstitial.this.requestedWidthDp;
                    h = S2SInterstitial.this.requestedHeightDp;
                } else {
                    w = S2SInterstitial.this.getScreenWidth() >= 768 ? 768 : FetchService.ACTION_LOGGING;
                    h = w == 768 ? 1024 : 480;
                }
                S2SInterstitial.this.mraidView.setWidth((int) (w * S2SInterstitial.this.getDPI()));
                S2SInterstitial.this.mraidView.setHeight((int) (h * S2SInterstitial.this.getDPI()));
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireBeacons() {
        if (this.beacon != null) {
            S2SAdProvider.fireURL(this.beacon, this.userAgent);
        }
        S2SAdProvider.fireImpressionTrackers(this.impressionTrackers, this.userAgent);
    }

    private boolean displayAd() {
        if (this.loadCancelled) {
            return false;
        }
        if (this.mraidView != null) {
            handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.6
                @Override // java.lang.Runnable
                public void run() {
                    S2SInterstitial.this.mraidView.setupDlg();
                    S2SInterstitial.this.mraidView.show();
                    S2SInterstitial.this.fireBeacons();
                }
            });
            return true;
        }
        startProgressBarTimer();
        if (!loadActualAd(this.content)) {
            return false;
        }
        handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.7
            @Override // java.lang.Runnable
            public void run() {
                S2SInterstitial.this.mraidView.setupDlg();
                S2SInterstitial.this.mraidInterstitialShow(S2SInterstitial.this.mraidView);
                S2SInterstitial.this.fireBeacons();
            }
        });
        return true;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class S2SParams implements NonObfuscatable {
        public Ad ad;

        /* JADX INFO: loaded from: classes4.dex */
        public static class Ad implements NonObfuscatable {
            public long s2sWebViewLoadWaitTimeSeconds = 5;
        }

        private S2SParams() {
            this.ad = new Ad();
        }
    }

    private long getLoadWaitTime() {
        Activity main = this.interstitial.adManagerCallback.getActivity();
        S2SParams jsonResponse = new S2SParams();
        try {
            jsonResponse = (S2SParams) Util.JSONToObj(main, GridManager.FILE_JSON_RESPONSE, S2SParams.class);
        } catch (IOException e) {
        }
        return jsonResponse.ad.s2sWebViewLoadWaitTimeSeconds * 1000;
    }

    private void startProgressBarTimer() {
        long waitTime = getLoadWaitTime();
        handler.postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.8
            @Override // java.lang.Runnable
            public void run() {
                if (S2SInterstitial.this.mraidView != null) {
                    S2SInterstitial.this.mraidView.cancelLoad();
                }
            }
        }, waitTime);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public String getName() {
        return super.getName() + "-" + this.adProvider;
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDInterstitialListener
    public void mraidInterstitialLoaded(MRAIDInterstitial mraidInterstitial, String url) {
        Logger.debug("==800==", "mraidInterstitialLoaded = %s", (Object) url);
        if (!this.useCustomLoadedSignal) {
            adLoaded();
            this.adLoadedIntoWebView = true;
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDInterstitialListener
    public void mraidInterstitialShow(MRAIDInterstitial mraidInterstitial) {
        Logger.debug("==800==", "mraidInterstitialShow");
        int i = this.shown;
        this.shown = i + 1;
        if (i <= 0) {
            BaseAdManager.AdManagerCallback main = this.interstitial.adManagerCallback;
            main.incMenuDisabled();
            main.softPause();
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDInterstitialListener
    public void mraidInterstitialHide(MRAIDInterstitial mraidInterstitial) {
        Logger.debug("==800==", "mraidInterstitialHide");
        int i = this.hidden;
        this.hidden = i + 1;
        if (i <= 0) {
            this.loaded = 0;
            BaseAdManager.AdManagerCallback main = this.interstitial.adManagerCallback;
            main.decMenuDisabled();
            main.softResume();
            logClosedEvent();
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDInterstitialListener
    public void loadCancelled() {
        Logger.debug("==800==", "loadCancelled");
        this.loadCancelled = true;
        this.interstitial.resetShownFlag();
        mraidInterstitialHide(this.mraidView);
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeatureCallTel(String url) {
        Logger.debug("==800==", "mraidNativeFeatureCallTel %s", (Object) url);
        this.nativeFeatureProvider.callTel(url);
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeatureCreateCalendarEvent(String eventJSON) {
        Logger.debug("==800==", "mraidNativeFeatureCreateCalendarEvent %s", (Object) eventJSON);
        this.nativeFeatureProvider.createCalendarEvent(eventJSON);
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeaturePlayVideo(String url) {
        Logger.debug("==800==", "mraidNativeFeaturePlayVideo %s", (Object) url);
        this.nativeFeatureProvider.playVideo(url);
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeatureOpenBrowser(String url) {
        Logger.debug("==800==", "mraidNativeFeatureOpenBrowser %s", (Object) url);
        this.nativeFeatureProvider.openBrowser(url);
        S2SAdProvider.fireClickTrackers(this.clickTrackers, this.userAgent);
        this.mraidView.hide();
        logClickedEvent();
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeatureStorePicture(String url) {
        Logger.debug("==800==", "mraidNativeFeatureStorePicture %s", (Object) url);
        this.nativeFeatureProvider.storePicture(url);
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener
    public void mraidNativeFeatureSendSms(String url) {
        Logger.debug("==800==", "mraidNativeFeatureSendSms %s", (Object) url);
        this.nativeFeatureProvider.sendSms(url);
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getAdWidth() {
        throw new RuntimeException("Not applicable to interstitials.");
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getAdHeight() {
        throw new RuntimeException("Not applicable to interstitials.");
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getScreenWidth() {
        return this.interstitial.adManagerCallback.getAdManager().getScreenWidthLP();
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getScreenHeight() {
        return this.interstitial.adManagerCallback.getAdManager().getScreenHeightLP();
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public float getDPI() {
        return this.interstitial.adManagerCallback.getAdManager().getDPI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getFingerPrint() {
        if (this.fingerPrint != 0) {
            return this.fingerPrint;
        }
        Interstitial interstitial = this.interstitial;
        return Interstitial.getFingerPrint("s2s:" + this.adProvider);
    }

    @JavascriptInterface
    public void o7AdLoaded() {
        Logger.debug("==1170==", "o7AdLoaded");
        adLoaded();
        this.adLoadedIntoWebView = true;
    }

    @JavascriptInterface
    public void o7AdFailed() {
        Logger.debug("==1170==", "o7AdFailed");
        adFailed(3);
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd, com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.Ads
    public void expire() {
        super.expire();
        handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.10
            @Override // java.lang.Runnable
            public void run() {
                if (S2SInterstitial.this.mraidView != null) {
                    S2SInterstitial.this.mraidView.expire();
                }
            }
        });
    }

    @Override // com.outfit7.talkingfriends.ad.interstitials.BaseInterstitial.BaseAd
    protected BaseAdManager.GridParams newGridParams() {
        return new BaseAdManager.GridParams() { // from class: com.outfit7.talkingfriends.ad.S2SInterstitial.11
        };
    }
}
