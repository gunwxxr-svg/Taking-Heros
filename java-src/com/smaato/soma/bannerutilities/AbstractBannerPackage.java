package com.smaato.soma.bannerutilities;

import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.moat.analytics.mobile.sma.MoatFactory;
import com.moat.analytics.mobile.sma.WebAdTracker;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.c;
import com.safedk.android.internal.partials.SmaatoSOMASDKCameraBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.AdDimension;
import com.smaato.soma.BannerView;
import com.smaato.soma.BaseView;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.ExpandedBannerActivity;
import com.smaato.soma.FullScreenBanner;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.SOMA;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.DefaultFactory;
import com.smaato.soma.internal.applink.AppLink;
import com.smaato.soma.internal.connector.OrmmaBridge;
import com.smaato.soma.internal.connector.OrmmaConnector;
import com.smaato.soma.internal.extensions.Extension;
import com.smaato.soma.internal.requests.settings.DeviceDataCollector;
import com.smaato.soma.internal.statemachine.BannerState;
import com.smaato.soma.internal.statemachine.LoadingState;
import com.smaato.soma.internal.utilities.Converter;
import com.smaato.soma.interstitial.InterstitialBannerView;
import com.tonyodev.fetch.FetchService;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBannerPackage {
    private static final String TAG = "Banner_Package";
    protected static final String px = "px;";
    private WebAdTracker webAdTracker;
    private final Handler autoCloseOnLandingPageErrorHandler = new Handler();
    public boolean pageLoadFailed = false;
    private VideoChrome.VideoSubView mVideoSubView = null;
    private WebView view = null;
    private ReceivedBannerInterface banner = null;
    private OrmmaBridge ormmaBridge = null;
    private OrmmaConnector ormmaConnector = null;
    private boolean isOrmmaBanner = false;
    private boolean isVPAID = false;
    private boolean isOrmmaCloseMsgSent = false;
    private Context mContext = null;
    private Context browserContext = null;
    private VideoChrome.VideoChromeClient mWebChromeClient = null;
    protected BaseView mBannerView = null;
    private boolean hasBeenRedirected = false;

    public static WebAdTracker safedk_MoatFactory_createWebAdTracker_67a2824d348087accf6195291143a3d0(MoatFactory p0, WebView p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/sma/WebAdTracker;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/sma/WebAdTracker;");
        WebAdTracker webAdTrackerCreateWebAdTracker = p0.createWebAdTracker(p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/MoatFactory;->createWebAdTracker(Landroid/webkit/WebView;)Lcom/moat/analytics/mobile/sma/WebAdTracker;");
        return webAdTrackerCreateWebAdTracker;
    }

    public static MoatFactory safedk_MoatFactory_create_dd2d7e6cd959cd3c9a9a6ebef8dc6898() {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/MoatFactory;->create()Lcom/moat/analytics/mobile/sma/MoatFactory;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/MoatFactory;->create()Lcom/moat/analytics/mobile/sma/MoatFactory;");
        MoatFactory moatFactoryCreate = MoatFactory.create();
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/MoatFactory;->create()Lcom/moat/analytics/mobile/sma/MoatFactory;");
        return moatFactoryCreate;
    }

    protected abstract String createPage(ReceivedBannerInterface receivedBannerInterface, int i, int i2, boolean z);

    public Handler getAutoCloseOnLandingPageErrorHandler() {
        return this.autoCloseOnLandingPageErrorHandler;
    }

    public boolean isOrmmaCloseMsgSent() {
        return this.isOrmmaCloseMsgSent;
    }

    public void setIsOrmmaCloseMsgSent(boolean isOrmmaCloseMsgSent) {
        this.isOrmmaCloseMsgSent = isOrmmaCloseMsgSent;
    }

    public Context getBrowserContext() {
        return this.browserContext;
    }

    public void setBrowserContext(WeakReference<Context> browserContext) {
        if (browserContext != null) {
            this.browserContext = browserContext.get();
        }
    }

    public final void clear() {
        this.autoCloseOnLandingPageErrorHandler.removeCallbacksAndMessages(null);
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.1
        });
        if (getWebChromeClient() != null) {
            getWebChromeClient().closeVideo();
            final WebView tempViewToClear = getView();
            if (tempViewToClear != null) {
                synchronized (tempViewToClear) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.2
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            SmaatoSOMASDKNetworkBridge.webviewLoadUrl(tempViewToClear, "about:blank");
                            tempViewToClear.removeAllViews();
                            tempViewToClear.clearHistory();
                            return null;
                        }
                    }.execute();
                }
            }
            setBanner(null);
            setOrmmaBridge(null);
        }
    }

    public final void close() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.3
        });
        getWebChromeClient().closeVideo();
    }

    public final void createBannerPage(Context context, BaseView tempBannerView, LoadingState mLoadingStateMachine, Handler handler) {
        createBannerPage(context, tempBannerView, mLoadingStateMachine, handler, getOptimalHeight(context, tempBannerView.getHeight()), -1);
    }

    public void createBannerPage(Context context, BaseView adView, LoadingState loadingStateMachine, Handler handler, int height, int width) {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.4
        });
        setBannerView(adView);
        setContext(new WeakReference<>(context));
        if (getBanner() != null) {
            WebView baseView = createBaseView();
            if (SOMA.isInitialized()) {
                this.webAdTracker = safedk_MoatFactory_createWebAdTracker_67a2824d348087accf6195291143a3d0(safedk_MoatFactory_create_dd2d7e6cd959cd3c9a9a6ebef8dc6898(), baseView);
            }
            setView(baseView);
            String htmlPage = initView(adView, height, width, loadingStateMachine);
            initWebChromeClient();
            getView().setWebChromeClient(getWebChromeClient());
            setOrmmaBridge(new OrmmaBridge(handler, getContext(), this));
            getOrmmaBridge().setWebView(getView());
            getView().addJavascriptInterface(getOrmmaBridge(), "smaato_bridge");
            getView().addJavascriptInterface(new HtmlGetterJSInterface(), "HTMLOUT");
            SmaatoSOMASDKNetworkBridge.webviewLoadDataWithBaseURL(getView(), null, htmlPage, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
        }
    }

    private void initOrmmaConnector(BaseView bannerView) {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.5
        });
        setOrmmaConnector(OrmmaConnector.create(getContext()));
        getOrmmaConnector().setBannerView(bannerView);
        getOrmmaConnector().setWebView(getView());
    }

    private String initView(BaseView bannerView, int bannerHeight, int width, LoadingState mLoadingState) {
        String htmlPage;
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.6
        });
        if (width > 0) {
            htmlPage = createPage(getBanner(), width, bannerHeight, true);
        } else if (bannerView instanceof FullScreenBanner.FullScreenView) {
            htmlPage = createPage(getBanner(), (DeviceDataCollector.getInstance().getScreenWidth() * 70) / 100, DeviceDataCollector.getInstance().getScreenHeight(), false);
        } else if (bannerView.getAdSettings().getAdDimension() == AdDimension.INTERSTITIAL_PORTRAIT) {
            htmlPage = createPage(getBanner(), DeviceDataCollector.getInstance().getScreenWidth(), DeviceDataCollector.getInstance().getScreenHeight(), true);
        } else if (bannerView.getAdSettings().getAdDimension() == AdDimension.INTERSTITIAL_LANDSCAPE) {
            htmlPage = createPage(getBanner(), DeviceDataCollector.getInstance().getScreenHeight(), DeviceDataCollector.getInstance().getScreenWidth(), true);
        } else {
            htmlPage = createPage(getBanner(), bannerView.getWidth(), bannerHeight, false);
        }
        WebViewClient webViewClient = new InternalWebViewClient(mLoadingState);
        getView().setWebViewClient(webViewClient);
        initOrmmaConnector(bannerView);
        return htmlPage;
    }

    private int getOptimalHeight(Context context, int currentHeight) {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.7
        });
        int minimalHeight = Converter.getInstance().getMinimalHeight(context);
        if (currentHeight >= minimalHeight) {
            return currentHeight;
        }
        return minimalHeight;
    }

    private WebView createBaseView() {
        RelativeLayout.LayoutParams webViewParams;
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.8
        });
        Debugger.showLog(new LogMessage("SOMA", "SDK_INT = " + Build.VERSION.SDK_INT, 1, DebugCategory.DEBUG));
        WebView baseView = DefaultFactory.getDefaultFactory().createWebView(getContext(), getBanner(), getBannerView());
        baseView.clearCache(true);
        baseView.setFocusable(true);
        try {
            baseView.getSettings().setRenderPriority(WebSettings.RenderPriority.HIGH);
        } catch (Exception e) {
        }
        baseView.getSettings().setCacheMode(-1);
        if (getBannerView() != null) {
            baseView.setBackgroundColor(getBannerView().getBackgroundColor());
        }
        WebSettings settings = baseView.getSettings();
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT >= 17) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        settings.setLoadWithOverviewMode(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setUseWideViewPort(false);
        if (getBannerView().getAdSettings().getAdDimension() == AdDimension.MEDIUMRECTANGLE && (getBannerView() instanceof FullScreenBanner.FullScreenView)) {
            webViewParams = new RelativeLayout.LayoutParams(Converter.getInstance().dpToPixels(c.a), Converter.getInstance().dpToPixels(250));
        } else if (getBannerView().getAdSettings().getAdDimension() == AdDimension.INTERSTITIAL_PORTRAIT && (getBannerView() instanceof FullScreenBanner.FullScreenView)) {
            webViewParams = new RelativeLayout.LayoutParams(Converter.getInstance().dpToPixels(FetchService.ACTION_LOGGING), Converter.getInstance().dpToPixels(480));
        } else if (getBannerView().getAdSettings().getAdDimension() == AdDimension.INTERSTITIAL_LANDSCAPE && (getBannerView() instanceof FullScreenBanner.FullScreenView)) {
            webViewParams = new RelativeLayout.LayoutParams(Converter.getInstance().dpToPixels(480), Converter.getInstance().dpToPixels(FetchService.ACTION_LOGGING));
        } else {
            webViewParams = new RelativeLayout.LayoutParams(-2, -1);
        }
        baseView.setLayoutParams(webViewParams);
        baseView.setVerticalScrollBarEnabled(false);
        baseView.setHorizontalScrollBarEnabled(false);
        return baseView;
    }

    public final WebView getView() {
        return this.view;
    }

    public final void setView(WebView webView) {
        this.view = webView;
    }

    public final ReceivedBannerInterface getBanner() {
        return this.banner;
    }

    public final void setBanner(ReceivedBannerInterface receivedBanner) {
        this.banner = receivedBanner;
    }

    public final boolean isOrmma() {
        return this.isOrmmaBanner;
    }

    public final void setOrmma(boolean isOrmma) {
        this.isOrmmaBanner = isOrmma;
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final void setContext(WeakReference<Context> contextWeakReference) {
        if (contextWeakReference != null) {
            this.mContext = contextWeakReference.get();
        }
        if (getOrmmaBridge() != null) {
            getOrmmaBridge().setContext(contextWeakReference.get());
        }
    }

    public final OrmmaBridge getOrmmaBridge() {
        return this.ormmaBridge;
    }

    protected void setOrmmaBridge(OrmmaBridge ormmaBridge) {
        this.ormmaBridge = ormmaBridge;
    }

    public BaseView getBannerView() {
        return this.mBannerView;
    }

    public final OrmmaConnector getOrmmaConnector() {
        return this.ormmaConnector;
    }

    public boolean isVPAID() {
        return this.isVPAID;
    }

    public void setIsVPAID(boolean isVPAID) {
        this.isVPAID = isVPAID;
    }

    protected void setOrmmaConnector(OrmmaConnector ormmaConnector) {
        this.ormmaConnector = ormmaConnector;
    }

    public VideoChrome.VideoChromeClient getWebChromeClient() {
        return this.mWebChromeClient;
    }

    public void setChromeClientDelegate(VideoChromeDelegate chromeClientDelegate) {
        if (this.mWebChromeClient != null) {
            this.mWebChromeClient.setDelegate(chromeClientDelegate);
        }
    }

    private void setWebChromeClient(VideoChrome.VideoChromeClient mWebChromeClient) {
        this.mWebChromeClient = mWebChromeClient;
    }

    public void initWebChromeClient() {
        setWebChromeClient(new VideoChrome(this).getWebChromeClient());
    }

    private void setBannerView(BaseView mBannerView) {
        this.mBannerView = mBannerView;
    }

    public VideoChrome.VideoSubView getVideoSubView() {
        return this.mVideoSubView;
    }

    public void setVideoSubView(VideoChrome.VideoSubView mVideoSubView) {
        this.mVideoSubView = mVideoSubView;
    }

    public void notifyRedirect() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.9
        });
        if (getBannerView() != null) {
            Handler handler = getBannerView().getBannerAnimatorHandler();
            Message msg = handler.obtainMessage(107);
            handler.dispatchMessage(msg);
        }
    }

    public void showPageFailed() {
        this.pageLoadFailed = true;
        Debugger.showLog(new LogMessage(TAG, "Page FAILED TO LOAD... at showPageFailed ", 1, DebugCategory.DEBUG));
        SmaatoSOMASDKNetworkBridge.webviewLoadDataWithBaseURL(this.view, null, Values.LANDING_PAGE_ERROR_HTML, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
        this.mBannerView.getBannerState().transitionDisplayBanner();
        try {
            this.autoCloseOnLandingPageErrorHandler.postDelayed(new Runnable() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.10
                @Override // java.lang.Runnable
                public void run() {
                    if (AbstractBannerPackage.this.view.getRootView().getContext() instanceof ExpandedBannerActivity) {
                        ((ExpandedBannerActivity) AbstractBannerPackage.this.view.getRootView().getContext()).finish();
                    }
                    Message msg = AbstractBannerPackage.this.mBannerView.getBannerAnimatorHandler().obtainMessage(102);
                    AbstractBannerPackage.this.mBannerView.getBannerAnimatorHandler().sendMessage(msg);
                }
            }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
        } catch (ActivityNotFoundException e) {
            Debugger.showLog(new LogMessage(TAG, "Please declare com.smaato.soma.ExpandedBannerActivity in your AndroidManifest.xml. ActivityNotFoundException", 0, DebugCategory.ERROR));
        } catch (Exception e2) {
            Debugger.showLog(new LogMessage(TAG, "Exception inside Internal Browser", 0, DebugCategory.ERROR));
        }
    }

    protected static String getExtensionScriptsString(ReceivedBannerInterface banner) {
        StringBuilder extensionScripts = new StringBuilder();
        List<Extension> extensions = banner.getExtensions();
        if (extensions != null) {
            for (Extension extension : extensions) {
                String script = extension.getScript();
                if (script != null) {
                    extensionScripts.append(script);
                }
            }
        }
        return extensionScripts.toString();
    }

    protected float getScale() {
        return getContext().getResources().getDisplayMetrics().density;
    }

    public WebAdTracker getMoatTracker() {
        return this.webAdTracker;
    }

    public void removeMoatTracker() {
        this.webAdTracker = null;
    }

    public boolean hasBeenRedirected() {
        return this.hasBeenRedirected;
    }

    public void setHasBeenRedirected(boolean hasBeenRedirected) {
        this.hasBeenRedirected = hasBeenRedirected;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class InternalWebViewClient extends RedirectingWebViewClient {
        final LoadingState mLoadingStateMachine;
        private boolean pageFinished;

        @Override // com.smaato.soma.bannerutilities.RedirectingWebViewClient, android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.smaato", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView viewFinished, String url) {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/bannerutilities/AbstractBannerPackage$InternalWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            SmaatoSOMASDKNetworkBridge.webViewOnPageFinished(viewFinished, url);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/bannerutilities/AbstractBannerPackage$InternalWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_AbstractBannerPackage$InternalWebViewClient_onPageFinished_136bb248e164500c13250c19c47d9304(viewFinished, url);
            startTimeStats.stopMeasure("Lcom/smaato/soma/bannerutilities/AbstractBannerPackage$InternalWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // com.smaato.soma.bannerutilities.RedirectingWebViewClient, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.smaato", url, super.shouldInterceptRequest(view, url));
        }

        private InternalWebViewClient(LoadingState loadingStateMachine) {
            super(AbstractBannerPackage.this.getContext(), AbstractBannerPackage.this);
            this.pageFinished = false;
            this.mLoadingStateMachine = loadingStateMachine;
        }

        @Override // com.smaato.soma.bannerutilities.RedirectingWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            AbstractBannerPackage.this.pageLoadFailed = true;
            Debugger.showLog(new LogMessage(AbstractBannerPackage.TAG, "Page FAILED TO LOAD in AbstractBannerPackage... " + this.mLoadingStateMachine.getCurrentState(), 1, DebugCategory.DEBUG));
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            Debugger.showLog(new LogMessage(AbstractBannerPackage.TAG, "Page started Loading... " + this.mLoadingStateMachine.getCurrentState(), 1, DebugCategory.DEBUG));
            this.pageFinished = false;
        }

        public void safedk_AbstractBannerPackage$InternalWebViewClient_onPageFinished_136bb248e164500c13250c19c47d9304(final WebView p0, String p1) {
            if (!this.pageFinished) {
                this.pageFinished = true;
                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.InternalWebViewClient.1
                    @Override // com.smaato.soma.CrashReportTemplate
                    public Void process() throws Exception {
                        Debugger.showLog(new LogMessage(AbstractBannerPackage.TAG, "Page Finished Loading... " + InternalWebViewClient.this.mLoadingStateMachine.getCurrentState(), 1, DebugCategory.DEBUG));
                        if (AbstractBannerPackage.this.mBannerView instanceof BannerView) {
                            AbstractBannerPackage.this.mBannerView.getBannerState().transitionDisplayBanner();
                        }
                        if ((InternalWebViewClient.this.mLoadingStateMachine.getCurrentState() == LoadingState.State.STATE_BANNERLOADING && (AbstractBannerPackage.this.mBannerView instanceof InterstitialBannerView)) || !(AbstractBannerPackage.this.mBannerView instanceof InterstitialBannerView)) {
                            InternalWebViewClient.this.mLoadingStateMachine.transitionFinishLoading();
                        }
                        if (p0 != null) {
                            try {
                                SmaatoSOMASDKNetworkBridge.webviewLoadUrl(p0, "javascript:(function() {  var metaTags = document.getElementsByTagName('meta');  var results = [];  for (var i = 0; i < metaTags.length; i++) {    var property = metaTags[i].getAttribute('property');    if (property && property.substring(0, 'al:'.length) === 'al:') {      var tag = { \"property\": metaTags[i].getAttribute('property') };      if (metaTags[i].hasAttribute('content')) {        tag['content'] = metaTags[i].getAttribute('content');      }      results.push(tag);    }  }  window.HTMLOUT.processJSON(JSON.stringify(results));})()");
                                return null;
                            } catch (Exception e) {
                                return null;
                            }
                        }
                        return null;
                    }
                }.execute();
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class HtmlGetterJSInterface {
        private static final String AL_ANDROID_APP_NAME = "al:android:app_name";
        private static final String AL_ANDROID_CLASS = "al:android:class";
        private static final String AL_ANDROID_PACKAGE = "al:android:package";
        private static final String AL_ANDROID_URL = "al:android:url";
        private static final String CONTENT = "content";
        private static final String PROPERTY = "property";

        private HtmlGetterJSInterface() {
        }

        /* JADX INFO: renamed from: com.smaato.soma.bannerutilities.AbstractBannerPackage$HtmlGetterJSInterface$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes4.dex */
        class AnonymousClass1 extends CrashReportTemplate<Void> {
            final /* synthetic */ String val$json;

            AnonymousClass1(String str) {
                this.val$json = str;
            }

            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (this.val$json != null && this.val$json.length() >= 1 && AbstractBannerPackage.this.getBannerView().getBannerState().getCurrentState() == BannerState.State.STATE_BANNEREXPANDED) {
                    final AppLink appLink = new AppLink();
                    try {
                        JSONArray links = new JSONArray(this.val$json);
                        for (int index = 0; index < links.length(); index++) {
                            JSONObject jsonObject = links.getJSONObject(index);
                            if (jsonObject.getString(HtmlGetterJSInterface.PROPERTY).equalsIgnoreCase(HtmlGetterJSInterface.AL_ANDROID_PACKAGE)) {
                                appLink.setAppPackage(jsonObject.getString("content").toString());
                            } else if (jsonObject.getString(HtmlGetterJSInterface.PROPERTY).equalsIgnoreCase(HtmlGetterJSInterface.AL_ANDROID_URL)) {
                                appLink.setAppUrl(jsonObject.getString("content").toString());
                            } else if (jsonObject.getString(HtmlGetterJSInterface.PROPERTY).equalsIgnoreCase(HtmlGetterJSInterface.AL_ANDROID_CLASS)) {
                                appLink.setAppClass(jsonObject.getString("content").toString());
                            } else if (jsonObject.getString(HtmlGetterJSInterface.PROPERTY).equalsIgnoreCase(HtmlGetterJSInterface.AL_ANDROID_APP_NAME)) {
                                appLink.setAppName(jsonObject.getString("content").toString());
                            }
                            Debugger.showLog(new LogMessage(AbstractBannerPackage.TAG, appLink.toString(), 1, DebugCategory.DEBUG));
                        }
                        if (appLink.canStart(AbstractBannerPackage.this.getContext())) {
                            final AlertDialog alert = new AlertDialog.Builder(AbstractBannerPackage.this.getContext()).setTitle("Redirecting ...").setMessage("Opening " + appLink.getAppName()).show();
                            Handler h = new Handler();
                            h.postDelayed(new Runnable() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.HtmlGetterJSInterface.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.bannerutilities.AbstractBannerPackage.HtmlGetterJSInterface.1.1.1
                                        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                                            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                                            if (p1 == null) {
                                                return;
                                            }
                                            BrandSafetyUtils.detectAdClick(p1, "com.smaato");
                                            SmaatoSOMASDKCameraBridge.activityStartActivity(p0, p1);
                                        }

                                        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                                            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                                        }

                                        @Override // com.smaato.soma.CrashReportTemplate
                                        public Void process() throws Exception {
                                            alert.dismiss();
                                            Intent intent = null;
                                            if (appLink.getAppPackage() != null) {
                                                intent = AbstractBannerPackage.this.getContext().getPackageManager().getLaunchIntentForPackage(appLink.getAppPackage());
                                            } else if (appLink.getAppUrl() != null) {
                                                intent = Intent.parseUri(appLink.getAppUrl(), 1);
                                            }
                                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(AbstractBannerPackage.this.getContext().getApplicationContext(), intent);
                                            return null;
                                        }
                                    }.execute();
                                }
                            }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
                        }
                    } catch (JSONException e) {
                        Debugger.showLog(new LogMessage(AbstractBannerPackage.TAG, "JSON parsing exception", 1, DebugCategory.ERROR));
                    }
                }
                return null;
            }
        }

        @JavascriptInterface
        public void processJSON(String json) {
            new AnonymousClass1(json).execute();
        }
    }
}
