package com.smaato.soma.video;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.moat.analytics.mobile.sma.MoatFactory;
import com.moat.analytics.mobile.sma.WebAdTracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKCameraBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.BannerStateListener;
import com.smaato.soma.BaseView;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.ExpandedBannerActivity;
import com.smaato.soma.SOMA;
import com.smaato.soma.bannerutilities.AbstractBannerPackage;
import com.smaato.soma.bannerutilities.RedirectingWebViewClient;
import com.smaato.soma.bannerutilities.constant.BannerHtmlUtils;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.extensions.Extension;
import com.smaato.soma.internal.requests.BeaconRequest;
import com.smaato.soma.internal.utilities.Converter;
import com.smaato.soma.internal.utilities.GetRequestTask;
import com.smaato.soma.internal.vast.CompanionAd;
import com.smaato.soma.internal.vast.SkipAdButtonView;
import com.smaato.soma.interstitial.BaseActivity;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public class VASTAdActivity extends BaseActivity implements BannerStateListener, VASTView.OnVideoFinishedPlaying {
    public static String TAG;
    Handler autoCloseHandler;
    Handler h;
    RelativeLayout mContainer;
    private SkipAdButtonView mSkipButton;
    VASTView mVastVideoView;
    private WebAdTracker webAdTracker;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTAdActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTAdActivity;-><clinit>()V");
            safedk_VASTAdActivity_clinit_0ed92bee80d1df1269618c3e8fcdacb9();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTAdActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VASTAdActivity() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTAdActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTAdActivity;-><init>()V");
    }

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

    public static void safedk_WebAdTracker_startTracking_748c5fcbfa180875ade1d412b245d45d(WebAdTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/WebAdTracker;->startTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/WebAdTracker;->startTracking()V");
            p0.startTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/WebAdTracker;->startTracking()V");
        }
    }

    @Override // com.smaato.soma.interstitial.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.smaato");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.smaato.soma.interstitial.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTAdActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTAdActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_VASTAdActivity_onCreate_b1ef4f585ad20218e2020e9062946723(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTAdActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTAdActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTAdActivity;->onDestroy()V");
        safedk_VASTAdActivity_onDestroy_11c856c38108e27fb167de6cfcf8dded();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTAdActivity;->onDestroy()V");
    }

    private VASTAdActivity(StartTimeStats p1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/VASTAdActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/video/VASTAdActivity;-><init>()V")) {
            this.h = new Handler();
            this.autoCloseHandler = new Handler();
        }
    }

    static void safedk_VASTAdActivity_clinit_0ed92bee80d1df1269618c3e8fcdacb9() {
        TAG = "VASTAdActivity";
    }

    /* JADX INFO: renamed from: com.smaato.soma.video.VASTAdActivity$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass1 extends CrashReportTemplate<Void> {
        AnonymousClass1() {
        }

        @Override // com.smaato.soma.CrashReportTemplate
        public Void process() throws Exception {
            VASTAdActivity.this.mContainer = new RelativeLayout(VASTAdActivity.this);
            VASTAdActivity.this.setContentView(VASTAdActivity.this.mContainer);
            VASTAdActivity.this.mVastVideoView = Video.getBanner();
            try {
                VASTAdActivity.this.getWindow().getDecorView().setBackgroundColor(-16777216);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(13, -1);
                VASTAdActivity.this.mVastVideoView.setLayoutParams(layoutParams);
                VASTAdActivity.this.mVastVideoView.setOnVideoFinishedPlaying(VASTAdActivity.this);
                VASTAdActivity.this.mVastVideoView.start();
                RelativeLayout relativeLayout = VASTAdActivity.this.mContainer;
                VASTView vASTView = VASTAdActivity.this.mVastVideoView;
                if (vASTView != null) {
                    relativeLayout.addView(vASTView, layoutParams);
                }
            } catch (Throwable th) {
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams2.addRule(13, -1);
                VASTAdActivity.this.mVastVideoView.setLayoutParams(layoutParams2);
                RelativeLayout relativeLayout2 = VASTAdActivity.this.mContainer;
                VASTView vASTView2 = VASTAdActivity.this.mVastVideoView;
                if (vASTView2 != null) {
                    relativeLayout2.addView(vASTView2, layoutParams2);
                }
            }
            try {
                if (VASTAdActivity.this.mVastVideoView != null && !VASTAdActivity.this.mVastVideoView.isRewardedVideo() && VASTAdActivity.this.mVastVideoView.getVastAd().getDurationInSeconds() > VASTAdActivity.this.mVastVideoView.getVideoSkipInterval()) {
                    VASTAdActivity.this.h.postDelayed(new RunnableC02121(), VASTAdActivity.this.mVastVideoView.getVideoSkipInterval() * 1000);
                    return null;
                }
                return null;
            } catch (Exception e) {
                return null;
            }
        }

        /* JADX INFO: renamed from: com.smaato.soma.video.VASTAdActivity$1$1, reason: invalid class name and collision with other inner class name */
        class RunnableC02121 implements Runnable {
            RunnableC02121() {
            }

            @Override // java.lang.Runnable
            public void run() {
                VASTAdActivity.this.runOnUiThread(new Runnable() { // from class: com.smaato.soma.video.VASTAdActivity.1.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTAdActivity.1.1.1.1
                            @Override // com.smaato.soma.CrashReportTemplate
                            public Void process() throws Exception {
                                VASTAdActivity.this.addSkipButtonButton();
                                return null;
                            }
                        }.execute();
                    }
                });
            }
        }
    }

    protected void safedk_VASTAdActivity_onCreate_b1ef4f585ad20218e2020e9062946723(Bundle p0) {
        super.onCreate(p0);
        new AnonymousClass1().execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCompanionAdAvailable() {
        CompanionAd companionAd = this.mVastVideoView.getVastAd().getCompanionAd();
        if (companionAd == null) {
            return false;
        }
        return (companionAd.getStaticResource() == null && companionAd.getHTMLResource() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String createCompanionAdHtml(CompanionAd ad, Collection<Extension> extensions) {
        String adHtml = null;
        if (ad.getStaticResource() != null) {
            adHtml = "    <img style='display: inline; height: auto; max-width: 100%;' src='" + ad.getStaticResource() + "' />";
        } else if (ad.getHTMLResource() != null) {
            adHtml = ad.getHTMLResource();
        }
        return "<!DOCTYPE html><html lang='en' style='height:100%;'>  <head>    <meta name='viewport' content='width=device-width,height=device-height,initial-scale=1.0'/>  </head>  <body style='margin: 0; padding: 0; background:black; min-height:100%; " + BannerHtmlUtils.getCenterContentCSS() + "' onClick='smaato_bridge.legacyExpand();' >    <div id='smaato-ad-container'>" + adHtml + getExtensionScriptsString(extensions) + "    </div>  </body></html>";
    }

    private static String getExtensionScriptsString(Collection<Extension> extensions) {
        StringBuilder extensionScripts = new StringBuilder();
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

    protected void addCompanionAd() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTAdActivity.2
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                AbstractBannerPackage abstractBannerPackage = null;
                final CompanionAd companionAd = VASTAdActivity.this.mVastVideoView.getVastAd().getCompanionAd();
                if (companionAd != null) {
                    WebView mCompanionAd = new WebView(VASTAdActivity.this);
                    mCompanionAd.setVerticalScrollBarEnabled(false);
                    mCompanionAd.setHorizontalScrollBarEnabled(false);
                    mCompanionAd.getSettings().setJavaScriptEnabled(true);
                    SmaatoSOMASDKNetworkBridge.webviewLoadDataWithBaseURL(mCompanionAd, null, VASTAdActivity.this.createCompanionAdHtml(companionAd, VASTAdActivity.this.mVastVideoView.getVastAd().getExtensions()), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
                    mCompanionAd.setWebViewClient(new RedirectingWebViewClient(VASTAdActivity.this, abstractBannerPackage) { // from class: com.smaato.soma.video.VASTAdActivity.2.1
                        public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                        }

                        public static void safedk_VASTAdActivity_startActivity_27c99c968e3e1f0251c21b9d5e008412(Context p0, Intent p1) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Lcom/smaato/soma/video/VASTAdActivity;->startActivity(Landroid/content/Intent;)V");
                            if (p1 == null) {
                                return;
                            }
                            BrandSafetyUtils.detectAdClick(p1, "com.smaato");
                            SmaatoSOMASDKCameraBridge.activityStartActivity(p0, p1);
                        }

                        @Override // com.smaato.soma.bannerutilities.RedirectingWebViewClient, android.webkit.WebViewClient
                        public void onLoadResource(WebView view, String url) {
                            super.onLoadResource(view, url);
                            CreativeInfoManager.onResourceLoaded("com.smaato", view, url);
                        }

                        @Override // com.smaato.soma.bannerutilities.RedirectingWebViewClient, android.webkit.WebViewClient
                        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                            return CreativeInfoManager.onWebViewResponse("com.smaato", url, super.shouldInterceptRequest(view, url));
                        }

                        @Override // com.smaato.soma.bannerutilities.RedirectingWebViewClient, android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView view, String url) {
                            if (!super.shouldOverrideUrlLoading(view, url)) {
                                Intent browserIntent = new Intent(VASTAdActivity.this, (Class<?>) ExpandedBannerActivity.class);
                                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(browserIntent, ExpandedBannerActivity.EXTRA_URL, url);
                                safedk_VASTAdActivity_startActivity_27c99c968e3e1f0251c21b9d5e008412(VASTAdActivity.this, browserIntent);
                                SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), VASTAdActivity.this.mVastVideoView.getVastAd().getVideoClickTracking());
                                VASTAdActivity.this.callVideoOnClickListener();
                            }
                            return true;
                        }
                    });
                    mCompanionAd.setOnTouchListener(new View.OnTouchListener() { // from class: com.smaato.soma.video.VASTAdActivity.2.2
                        public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                        }

                        public static void safedk_VASTAdActivity_startActivity_27c99c968e3e1f0251c21b9d5e008412(Context p0, Intent p1) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Lcom/smaato/soma/video/VASTAdActivity;->startActivity(Landroid/content/Intent;)V");
                            if (p1 == null) {
                                return;
                            }
                            BrandSafetyUtils.detectAdClick(p1, "com.smaato");
                            SmaatoSOMASDKCameraBridge.activityStartActivity(p0, p1);
                        }

                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            boolean touchHandled = false;
                            if (motionEvent.getAction() != 0) {
                                return false;
                            }
                            String urlToOpen = null;
                            try {
                                if (companionAd.getCompanionClickThrough() != null) {
                                    urlToOpen = companionAd.getCompanionClickThrough();
                                } else if (companionAd.getStaticResource() != null && VASTAdActivity.this.mVastVideoView.getVastAd().getVideoClickThrough() != null) {
                                    urlToOpen = VASTAdActivity.this.mVastVideoView.getVastAd().getVideoClickThrough();
                                }
                                if (urlToOpen == null) {
                                    return false;
                                }
                                Intent browserIntent = new Intent(VASTAdActivity.this, (Class<?>) ExpandedBannerActivity.class);
                                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(browserIntent, ExpandedBannerActivity.EXTRA_URL, urlToOpen);
                                safedk_VASTAdActivity_startActivity_27c99c968e3e1f0251c21b9d5e008412(VASTAdActivity.this, browserIntent);
                                SmaatoSOMASDKThreadBridge.asyncTaskExecute(new GetRequestTask(), VASTAdActivity.this.mVastVideoView.getVastAd().getVideoClickTracking());
                                VASTAdActivity.this.callVideoOnClickListener();
                                touchHandled = true;
                                return true;
                            } catch (Exception e) {
                                return touchHandled;
                            }
                        }
                    });
                    RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(Converter.getInstance().dpToPixels(companionAd.getWidth()), Converter.getInstance().dpToPixels(companionAd.getHeight()));
                    params.addRule(13, -1);
                    VASTAdActivity.this.registerCompanionAdImpression(mCompanionAd, companionAd);
                    RelativeLayout relativeLayout = VASTAdActivity.this.mContainer;
                    if (mCompanionAd != null) {
                        relativeLayout.addView(mCompanionAd, params);
                    }
                }
                return null;
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerCompanionAdImpression(WebView companionAdView, CompanionAd companionAd) {
        String[] urls = new String[companionAd.getEvents().size()];
        SmaatoSOMASDKThreadBridge.asyncTaskExecute(new BeaconRequest(), (String[]) companionAd.getEvents().toArray(urls));
        if (SOMA.isInitialized()) {
            this.webAdTracker = safedk_MoatFactory_createWebAdTracker_67a2824d348087accf6195291143a3d0(safedk_MoatFactory_create_dd2d7e6cd959cd3c9a9a6ebef8dc6898(), companionAdView);
            safedk_WebAdTracker_startTracking_748c5fcbfa180875ade1d412b245d45d(this.webAdTracker);
        }
    }

    @Override // com.smaato.soma.BannerStateListener
    public void onWillOpenLandingPage(BaseView sender) {
    }

    @Override // com.smaato.soma.BannerStateListener
    public void onWillCloseLandingPage(BaseView sender) {
    }

    @Override // com.smaato.soma.video.VASTView.OnVideoFinishedPlaying
    public void onVideoFinishedPlaying() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTAdActivity.3
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                boolean companionAdAvailable = VASTAdActivity.this.isCompanionAdAvailable();
                if (companionAdAvailable) {
                    VASTAdActivity.this.addCompanionAd();
                    if (VASTAdActivity.this.mVastVideoView != null) {
                        VASTAdActivity.this.mVastVideoView.setVisibility(4);
                    }
                }
                if (VASTAdActivity.this.mSkipButton != null) {
                    VASTAdActivity.this.mSkipButton.setVisibility(8);
                }
                VASTAdActivity.this.addCloseButton();
                if (VASTAdActivity.this.mVastVideoView == null || VASTAdActivity.this.autoCloseHandler == null || (!VASTAdActivity.this.mVastVideoView.isAutoCloseDisabled() && VASTAdActivity.this.mVastVideoView.getAutoCloseDuration() <= 0)) {
                    VASTAdActivity.this.finish();
                } else if (!VASTAdActivity.this.mVastVideoView.isAutoCloseDisabled() && !VASTAdActivity.this.mVastVideoView.isRewardedVideo()) {
                    VASTAdActivity.this.autoCloseHandler.postDelayed(new Runnable() { // from class: com.smaato.soma.video.VASTAdActivity.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Debugger.showLog(new LogMessage(VASTAdActivity.TAG, VASTAdActivity.TAG + "timed out to fill Ad.", 1, DebugCategory.DEBUG));
                            VASTAdActivity.this.finish();
                        }
                    }, VASTAdActivity.this.mVastVideoView.getAutoCloseDuration() * 1000);
                }
                return null;
            }
        }.execute();
    }

    protected void addCloseButton() {
        if (this.mVastVideoView != null) {
            this.mSkipButton = new SkipAdButtonView(getBaseContext(), true);
            this.mSkipButton.setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.video.VASTAdActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTAdActivity.4.1
                        @Override // com.smaato.soma.CrashReportTemplate
                        public Void process() throws Exception {
                            VASTAdActivity.this.finish();
                            return null;
                        }
                    }.execute();
                }
            });
            RelativeLayout relativeLayout = this.mContainer;
            SkipAdButtonView skipAdButtonView = this.mSkipButton;
            ViewGroup.LayoutParams layoutParams = this.mSkipButton.getLayoutParams();
            if (skipAdButtonView != null) {
                relativeLayout.addView(skipAdButtonView, layoutParams);
            }
        }
    }

    @Override // com.smaato.soma.interstitial.BaseActivity
    protected void addSkipButtonButton() {
        this.mSkipButton = new SkipAdButtonView(getBaseContext(), false);
        this.mSkipButton.setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.video.VASTAdActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTAdActivity.5.1
                    @Override // com.smaato.soma.CrashReportTemplate
                    public Void process() throws Exception {
                        VASTAdActivity.this.finish();
                        return null;
                    }
                }.execute();
            }
        });
        RelativeLayout relativeLayout = this.mContainer;
        SkipAdButtonView skipAdButtonView = this.mSkipButton;
        ViewGroup.LayoutParams layoutParams = this.mSkipButton.getLayoutParams();
        if (skipAdButtonView != null) {
            relativeLayout.addView(skipAdButtonView, layoutParams);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTAdActivity.6
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                VASTAdActivity.this.handleBackPressed();
                return null;
            }
        }.execute();
    }

    public void handleBackPressed() {
        if (this.mVastVideoView != null && !this.mVastVideoView.isRewardedVideo()) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTAdActivity.7
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                VASTAdActivity.this.mVastVideoView.resume();
                return null;
            }
        }.execute();
        super.onResume();
    }

    @Override // android.app.Activity
    protected void onPause() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTAdActivity.8
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() {
                try {
                    VASTAdActivity.this.mVastVideoView.getVideoAdDispatcher().dispatchOnWillClose();
                    VASTAdActivity.this.mVastVideoView.pause();
                    VASTAdActivity.this.h.removeCallbacksAndMessages(null);
                    VASTAdActivity.this.autoCloseHandler.removeCallbacksAndMessages(null);
                    VASTAdActivity.this.mVastVideoView.setIsRewardedVideo(false);
                    VASTAdActivity.this.mVastVideoView.destroyDrawingCache();
                    VASTAdActivity.this.mVastVideoView.finish();
                    VASTAdActivity.this.mSkipButton = null;
                    VASTAdActivity.this.finish();
                } catch (Exception e) {
                }
                return null;
            }
        }.execute();
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callVideoOnClickListener() {
        this.mVastVideoView.getVideoAdDispatcher().dispatchOnWillOpenLandingPage();
    }

    protected void safedk_VASTAdActivity_onDestroy_11c856c38108e27fb167de6cfcf8dded() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.video.VASTAdActivity.9
            public static void safedk_WebAdTracker_stopTracking_d5577b2b128020b930688a7692c9ff5b(WebAdTracker p0) {
                Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/sma/WebAdTracker;->stopTracking()V");
                if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/WebAdTracker;->stopTracking()V");
                    p0.stopTracking();
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/WebAdTracker;->stopTracking()V");
                }
            }

            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() {
                try {
                    if (VASTAdActivity.this.webAdTracker != null) {
                        safedk_WebAdTracker_stopTracking_d5577b2b128020b930688a7692c9ff5b(VASTAdActivity.this.webAdTracker);
                    }
                    VASTAdActivity.this.h.removeCallbacksAndMessages(null);
                    VASTAdActivity.this.autoCloseHandler.removeCallbacksAndMessages(null);
                    VASTAdActivity.this.mVastVideoView.setIsRewardedVideo(false);
                    VASTAdActivity.this.mVastVideoView.finish();
                    VASTAdActivity.this.mVastVideoView.setOnVideoFinishedPlaying(null);
                    VASTAdActivity.this.mVastVideoView.destroyDrawingCache();
                    VASTAdActivity.this.mSkipButton = null;
                    VASTAdActivity.this.mContainer.removeAllViews();
                    VASTAdActivity.this.mContainer.destroyDrawingCache();
                    VASTAdActivity.this.mContainer = null;
                    Runtime.getRuntime().gc();
                } catch (Exception e) {
                }
                return null;
            }
        }.execute();
        super.onDestroy();
    }
}
