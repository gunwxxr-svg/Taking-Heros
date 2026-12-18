package com.outfit7.talkingfriends.ad;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.my.target.ah;
import com.outfit7.ads.barcode.AdBarcodePainter;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import o7.org.nexage.sourcekit.mraid.MRAIDBrowser;
import o7.org.nexage.sourcekit.mraid.MRAIDNativeFeatureListener;
import o7.org.nexage.sourcekit.mraid.MRAIDView;
import o7.org.nexage.sourcekit.mraid.MRAIDViewListener;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDHtmlProcessor;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDLog;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDNativeFeatureManager;
import o7.org.nexage.sourcekit.mraid.nativefeature.MRAIDNativeFeatureProvider;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes3.dex */
public class S2SAdProvider extends AdProviderBase implements MRAIDViewListener, MRAIDNativeFeatureListener, S2SProtocol.JSCallback {
    private String adProvider;
    private Condition adReceivedCond;
    private ReentrantLock adReceivedLock;
    private String baseUrl;
    private String[] clickTrackers;
    private CurrentViews currentViews;
    private boolean enabled;
    private int fingerPrint;
    private boolean finished;
    private long lastAdDelivered;
    private long lastAdReceived;
    private MRAIDNativeFeatureProvider nativeFeatureProvider;
    private String params;
    private S2STemplate template;
    private String userAgent;
    private static final String TAG = Logger.createTag(S2SAdProvider.class);
    static boolean useBuiltInBrowser = true;
    static boolean disableDownloadManager = false;
    public static final String[] SUPPORTED_NATIVE_FEATURES = new String[0];

    public static boolean useBuiltInBrowser() {
        return useBuiltInBrowser;
    }

    public static void setDownloadManagerDisabled(boolean disableDownloadManager2) {
        disableDownloadManager = disableDownloadManager2;
        MRAIDBrowser.useDownloadManager = !disableDownloadManager2;
    }

    public S2SAdProvider(final BaseAdManager adManager, int width, String adProvider, String version, String params) {
        super(adManager, width);
        this.currentViews = new CurrentViews();
        this.adReceivedLock = new ReentrantLock();
        this.adReceivedCond = this.adReceivedLock.newCondition();
        this.adProvider = adProvider;
        this.params = params;
        this.alwaysHide = true;
        this.name = "s2s:" + adProvider;
        try {
            this.template = S2STemplate.makeS2STemplate(ah.a.cH, adProvider, version);
            this.enabled = true;
        } catch (IOException e) {
            Logger.error(TAG, "", (Throwable) e);
        }
        MRAIDNativeFeatureManager nativeFeatureManager = new MRAIDNativeFeatureManager(adManager.getActivity(), new ArrayList(Arrays.asList(SUPPORTED_NATIVE_FEATURES)));
        this.nativeFeatureProvider = new MRAIDNativeFeatureProvider(adManager.getActivity(), nativeFeatureManager) { // from class: com.outfit7.talkingfriends.ad.S2SAdProvider.1
            public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
                com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            @Override // o7.org.nexage.sourcekit.mraid.nativefeature.MRAIDNativeFeatureProvider
            public void openBrowser(String url) {
                if (S2SAdProvider.useBuiltInBrowser()) {
                    this.fingerPrint = S2SAdProvider.this.getFingerPrint();
                    this.timestamp = S2SAdProvider.this.getTimestamp();
                    this.useExtendedBarcode = adManager.getUseExtendedBarcode();
                    this.payload = S2SAdProvider.this.getPayload();
                    this.isInDebugMode = adManager.isInDebugMode();
                    super.openBrowser(url);
                    return;
                }
                try {
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(adManager.getActivity(), new Intent("android.intent.action.VIEW", Uri.parse(url)));
                } catch (Throwable th) {
                }
            }
        };
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public void setup() {
    }

    private class O7MRAIDView extends MRAIDView {
        private String[] clickTrackers;
        private String[] impressionTrackers;

        public O7MRAIDView(Context context, String baseUrl, String data, String[] supportedNativeFeatures, MRAIDViewListener listener, MRAIDNativeFeatureListener nativeFeatureListener) {
            super(context, baseUrl, data, supportedNativeFeatures, listener, nativeFeatureListener, S2SAdProvider.this.adManager.isInDebugMode());
            if (S2SAdProvider.this.adManager.isInDebugMode()) {
                MRAIDLog.setLoggingLevel(MRAIDLog.LOG_LEVEL.verbose);
            } else {
                MRAIDLog.setLoggingLevel(MRAIDLog.LOG_LEVEL.error);
            }
        }

        @Override // o7.org.nexage.sourcekit.mraid.MRAIDView
        public void destroy() {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SAdProvider.O7MRAIDView.1
                @Override // java.lang.Runnable
                public void run() {
                    Logger.debug("==800==", "Destroying MRAID WebView");
                    O7MRAIDView.super.destroy();
                }
            }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
        }

        @Override // o7.org.nexage.sourcekit.mraid.MRAIDView
        protected Class getRelevantClass() {
            return getClass().getSuperclass();
        }

        @Override // o7.org.nexage.sourcekit.mraid.MRAIDView
        protected void open(String url) {
            S2SAdProvider.this.clickTrackers = this.clickTrackers;
            super.open(url);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class CurrentViews {
        O7MRAIDView activeView;
        O7MRAIDView pendingView;

        private CurrentViews() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanUp(final O7MRAIDView mraidView) {
        if (mraidView != null) {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SAdProvider.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        View v = (View) mraidView.getParent();
                        if (v != null) {
                            ViewGroup p = (ViewGroup) v.getParent();
                            if (p != null) {
                                p.removeView(v);
                            }
                        }
                    } finally {
                        mraidView.destroy();
                    }
                }
            });
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected void switchedToIdle() {
        super.switchedToIdle();
        synchronized (this.currentViews) {
            Logger.debug("==800==", "switchedToIdle = %s", (Object) this.currentViews.activeView);
            cleanUp(this.currentViews.activeView);
            this.currentViews.activeView = null;
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected void switchToActive() {
        super.switchToActive();
        synchronized (this.currentViews) {
            this.currentViews.activeView = this.currentViews.pendingView;
            this.currentViews.pendingView = null;
            Logger.debug("==800==", "switchToActive = %s", (Object) this.currentViews.activeView);
            fireImpressionTrackers(this.currentViews.activeView.impressionTrackers, this.userAgent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean loadActualAd(final String content, final String[] clickTrackers, final String[] impressionTrackers) {
        if (MRAIDHtmlProcessor.processRawHtml(content) == null) {
            return false;
        }
        final Lock lock = new ReentrantLock();
        final Condition cond = lock.newCondition();
        lock.lock();
        try {
            this.adManager.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SAdProvider.3
                @Override // java.lang.Runnable
                public void run() {
                    LinearLayout barCodeLayout;
                    synchronized (S2SAdProvider.this.currentViews) {
                        S2SAdProvider.this.cleanUp(S2SAdProvider.this.currentViews.pendingView);
                        S2SAdProvider.this.currentViews.pendingView = S2SAdProvider.this.new O7MRAIDView(S2SAdProvider.this.adManager.getActivity(), S2SAdProvider.this.baseUrl, content, S2SAdProvider.SUPPORTED_NATIVE_FEATURES, S2SAdProvider.this, S2SAdProvider.this);
                        if (S2SAdProvider.this.adManager.getUseExtendedBarcode()) {
                            barCodeLayout = AdBarcodePainter.setupExtendedBarCode(S2SAdProvider.this.adManager.getActivity(), S2SAdProvider.this.getFingerPrint(), 0, S2SAdProvider.this.getPayload(), S2SAdProvider.this.getTimestamp());
                        } else {
                            barCodeLayout = AdBarcodePainter.setupShortBarCode(S2SAdProvider.this.adManager.getActivity(), S2SAdProvider.this.getFingerPrint());
                        }
                        S2SAdProvider.this.currentViews.pendingView.setBarCodeLayout(barCodeLayout);
                        RelativeLayout topLevel = S2SAdProvider.this.createTopLevel(S2SAdProvider.this.currentViews.pendingView);
                        O7MRAIDView o7MRAIDView = S2SAdProvider.this.currentViews.pendingView;
                        if (o7MRAIDView != null) {
                            topLevel.addView(o7MRAIDView);
                        }
                        S2SAdProvider.this.currentViews.pendingView.clickTrackers = clickTrackers;
                        S2SAdProvider.this.currentViews.pendingView.impressionTrackers = impressionTrackers;
                        if (Logger.isDebugEnabled()) {
                            Logger.debug("==800==", "setClickTrackers locally      = %s", clickTrackers == null ? "null" : Arrays.asList(clickTrackers));
                            Logger.debug("==800==", "setImpressionTrackers locally = %s", impressionTrackers == null ? "null" : Arrays.asList(impressionTrackers));
                        }
                        S2SAdProvider.this.setupLayout(topLevel);
                        lock.lock();
                        try {
                            cond.signal();
                            lock.unlock();
                        } catch (Throwable th) {
                            lock.unlock();
                            throw th;
                        }
                    }
                }
            });
            cond.await();
        } catch (InterruptedException e) {
        } finally {
            lock.unlock();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getParams() {
        return this.params;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingfriends.ad.S2SAdProvider$4] */
    public void fail() {
        new Thread() { // from class: com.outfit7.talkingfriends.ad.S2SAdProvider.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                S2SAdProvider.this.adReceivedLock.lock();
                try {
                    S2SAdProvider.this.lastAdReceived = S2SAdProvider.this.lastAdDelivered = -1L;
                    S2SAdProvider.this.adReceivedCond.signal();
                } finally {
                    S2SAdProvider.this.adReceivedLock.unlock();
                }
            }
        }.start();
    }

    private void setupURL() {
        String setup = S2SVideoManager.getTemplateContent(AdManager.AD_REFRESH_TIMEOUT, this.template);
        if (setup == null) {
            fail();
        } else {
            S2SProtocol.execJS(this.adManager.getActivity(), setup, new AnonymousClass5(this));
        }
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.S2SAdProvider$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    class AnonymousClass5 extends S2SProtocol.JSInterface {
        private String[] clickTrackers;
        private String[] impressionTrackers;

        AnonymousClass5(S2SProtocol.JSCallback adProvider) {
            super(adProvider);
            S2SProtocol.pinJSInterface(this);
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void loadAd(final String content) {
            this.qhandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SAdProvider.5.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!S2SAdProvider.this.loadActualAd(content, AnonymousClass5.this.clickTrackers, AnonymousClass5.this.impressionTrackers)) {
                        AnonymousClass5.this.fail();
                    }
                }
            });
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void fail() {
            S2SAdProvider.this.fail();
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public String getParams() {
            return S2SAdProvider.this.getParams();
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void setClickTrackers(String[] trackers) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "setClickTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
            }
            S2SAdProvider.this.userAgent = this.userAgent;
            this.clickTrackers = trackers;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void setImpressionTrackers(String[] trackers) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "setImpressionTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
            }
            S2SAdProvider.this.userAgent = this.userAgent;
            this.impressionTrackers = trackers;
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
            S2SAdProvider.this.fingerPrint = fingerPrint;
        }

        @JavascriptInterface
        public String getName() {
            return S2SAdProvider.this.adProvider;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public String getTimestampAndPayload() {
            return S2SAdProvider.this.getTimestamp() + "_" + S2SAdProvider.this.getPayload();
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        public void setBaseUrl(String url) {
            S2SAdProvider.this.baseUrl = url;
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void logEvent(String event) {
            S2SAdProvider.this.logSimpleEvent(event, null);
        }

        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
        @JavascriptInterface
        public void logEventData(String event, String jsonData) {
            S2SAdProvider.this.logSimpleEvent(event, jsonData);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean requestFreshAd() {
        if (this.lastAdDelivered != this.lastAdReceived && isValid()) {
            this.lastAdDelivered = this.lastAdReceived;
            return true;
        }
        if (this.lastAdReceived == -1) {
            if (this.lastAdDelivered == -1) {
                this.lastAdDelivered = 0L;
            }
            this.lastAdReceived = 0L;
        }
        this.adReceivedLock.lock();
        try {
            setupURL();
            if (!this.adReceivedCond.await(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS)) {
                this.failReason = "fail-timeout";
            } else {
                if (this.lastAdDelivered != this.lastAdReceived) {
                    return requestFreshAd();
                }
                this.failReason = "fail-other";
            }
        } catch (InterruptedException e) {
        } finally {
            this.adReceivedLock.unlock();
        }
        synchronized (this.currentViews) {
            cleanUp(this.currentViews.pendingView);
        }
        return false;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected View getAdView() {
        View view;
        synchronized (this.currentViews) {
            view = this.currentViews.activeView == null ? null : (View) this.currentViews.activeView.getParent();
        }
        return view;
    }

    private boolean isValid() {
        boolean z;
        synchronized (this.currentViews) {
            z = this.currentViews.pendingView != null;
        }
        return z;
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void mraidViewLoaded(MRAIDView mraidView, String url) {
        Logger.debug("==800==", "mraidViewLoaded = %s", (Object) url);
        WebView wv = mraidView.getCurrentWebView();
        new C1R(mraidView, wv);
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.S2SAdProvider$1R, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class C1R implements Runnable {
        static final int CONTENT_HEIGHT_CHECK_MILLIS = 250;
        final /* synthetic */ MRAIDView val$mraidView;
        final /* synthetic */ WebView val$wv;

        C1R(MRAIDView mRAIDView, WebView webView) {
            this.val$mraidView = mRAIDView;
            this.val$wv = webView;
            new Handler(Looper.getMainLooper()).postDelayed(this, 250L);
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (S2SAdProvider.this.currentViews) {
                if (this.val$mraidView == S2SAdProvider.this.currentViews.pendingView) {
                    int contentHeight = this.val$wv.getContentHeight();
                    Logger.debug("==800==", "getContentHeight = %s", (Object) Integer.valueOf(contentHeight));
                    if (contentHeight != 0 || !S2SAdProvider.this.adManager.adsVisible() || S2SAdProvider.this.finished) {
                        S2SAdProvider.this.adReceivedLock.lock();
                        try {
                            if (S2SAdProvider.this.lastAdReceived != -1 && contentHeight > 0) {
                                S2SAdProvider.this.lastAdReceived = System.currentTimeMillis();
                            }
                            S2SAdProvider.this.adReceivedCond.signal();
                            return;
                        } finally {
                            S2SAdProvider.this.adReceivedLock.unlock();
                        }
                    }
                    S2SAdProvider.this.new C1R(this.val$mraidView, this.val$wv);
                }
            }
        }
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void mraidViewExpand(MRAIDView mraidView) {
        Logger.debug("==800==", "mraidViewExpand");
        BaseAdManager baseAdManager = this.adManager;
        BaseAdManager.AdManagerCallback main = BaseAdManager.getAdManagerCallback();
        main.incMenuDisabled();
        main.softPause();
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void mraidViewClose(MRAIDView mraidView) {
        Logger.debug("==800==", "mraidViewClose");
        BaseAdManager baseAdManager = this.adManager;
        BaseAdManager.AdManagerCallback main = BaseAdManager.getAdManagerCallback();
        main.decMenuDisabled();
        main.softResume();
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public boolean mraidViewResize(MRAIDView mraidView, int width, int height, int offsetX, int offsetY) {
        Logger.debug("==800==", "mraidViewResize [%s,%s] (%sx%s)", Integer.valueOf(offsetX), Integer.valueOf(offsetY), Integer.valueOf(width), Integer.valueOf(height));
        return false;
    }

    @Override // o7.org.nexage.sourcekit.mraid.MRAIDViewListener
    public void loadCancelled() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingfriends.ad.S2SAdProvider$6] */
    public static void fireURL(final String url, final String userAgent) {
        if (url == null) {
            Logger.debug("==800==", "fireURL, not firing, url == null");
        } else {
            new Thread() { // from class: com.outfit7.talkingfriends.ad.S2SAdProvider.6
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Logger.debug("==800==", "fireURL, url = %s", (Object) url);
                    HttpClient httpClient = new DefaultHttpClient();
                    try {
                        HttpParams params = httpClient.getParams();
                        params.setParameter("http.useragent", userAgent);
                        Logger.debug("==800==", "fireURL, ua = %s", (Object) userAgent);
                        HttpConnectionParams.setConnectionTimeout(params, AdManager.getAdManagerCallback().getAdManager().getConnectionEstablishedTimeout());
                        HttpConnectionParams.setSoTimeout(params, AdManager.getAdManagerCallback().getAdManager().getSocketTimeout());
                        HttpUriRequest request = new HttpGet(url);
                        HttpResponse response = httpClient.execute(request);
                        StatusLine statusLine = response.getStatusLine();
                        Logger.debug("==800==", "statusLine = %s", (Object) statusLine);
                        if (statusLine.getStatusCode() != 200) {
                            return;
                        }
                        HttpEntity entity = response.getEntity();
                        if (entity == null) {
                            return;
                        }
                        entity.consumeContent();
                        return;
                    } catch (Exception e) {
                        Logger.debug("==800==", "", (Throwable) e);
                        return;
                    } finally {
                        httpClient.getConnectionManager().shutdown();
                    }
                    httpClient.getConnectionManager().shutdown();
                }
            }.start();
        }
    }

    public static void fireImpressionTrackers(String[] impressionTrackers, String userAgent) {
        if (impressionTrackers != null) {
            for (String url : impressionTrackers) {
                fireURL(url, userAgent);
            }
        }
    }

    public static void fireClickTrackers(String[] clickTrackers, String userAgent) {
        if (clickTrackers != null) {
            for (String url : clickTrackers) {
                fireURL(url, userAgent);
            }
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected void adClicked() {
        super.adClicked();
        fireClickTrackers(this.clickTrackers, this.userAgent);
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
        adClicked();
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

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public String getName() {
        return super.getName() + "-" + this.adProvider;
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getAdWidth() {
        return getWidth();
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getAdHeight() {
        return getHeight();
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getScreenWidth() {
        return this.adManager.getScreenWidth();
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getScreenHeight() {
        return this.adManager.getScreenHeight();
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public float getDPI() {
        return this.adManager.getDPI();
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public boolean invalidateOnPause() {
        return Build.VERSION.SDK_INT < 11;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    public String toString() {
        return "adProvider = s2s:" + this.adProvider;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public int getFingerPrint() {
        return this.fingerPrint != 0 ? this.fingerPrint : super.getFingerPrint();
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public void finish() {
        Logger.debug("==800==", "Finished %s", (Object) this);
        this.finished = true;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected BaseAdManager.GridParams newGridParams() {
        return new BaseAdManager.GridParams() { // from class: com.outfit7.talkingfriends.ad.S2SAdProvider.7
        };
    }
}
