package com.hyprmx.android.sdk.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.hyprmx.android.sdk.ApiHelper;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.hyprmx.android.sdk.CacheManager;
import com.hyprmx.android.sdk.api.data.Offer;
import com.hyprmx.android.sdk.api.data.OfferCacheEntity;
import com.hyprmx.android.sdk.api.data.Trampoline;
import com.hyprmx.android.sdk.api.data.VastVideoTracking;
import com.hyprmx.android.sdk.graphics.HyprMXLearnMoreController;
import com.hyprmx.android.sdk.graphics.HyprMXSkipController;
import com.hyprmx.android.sdk.graphics.HyprMXVideoController;
import com.hyprmx.android.sdk.utility.BaseThreadPoolExecutor;
import com.hyprmx.android.sdk.utility.CTASharingRequest;
import com.hyprmx.android.sdk.utility.DetachableClickListener;
import com.hyprmx.android.sdk.utility.DurationTrackingRequest;
import com.hyprmx.android.sdk.utility.HttpRequest;
import com.hyprmx.android.sdk.utility.HyprMXConstants;
import com.hyprmx.android.sdk.utility.HyprMXErrorType;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.OfferJSInterface;
import com.hyprmx.android.sdk.utility.OnJSEventListener;
import com.hyprmx.android.sdk.utility.PlayerRequestTask;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.internal.partials.HyprMXThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.Callback;
import okhttp3.hyprmx.Response;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HyprMXVastViewController extends HyprMXBaseViewController {
    public static final int HYPRMX_PRIMARY_WEBVIEW = 350;
    private static final ExecutorService p = null;
    private DurationTrackingRequest A;
    private OfferCacheEntity B;
    private HyprMXWebChromeClient C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private float J;
    private int K;
    private int L;
    private int M;
    private int N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    VastVideoTracking g;
    VideoView h;
    HyprMXSkipController i;
    HyprMXLearnMoreController j;
    HyprMXVideoController k;
    AlertDialog l;
    AlertDialog m;
    WebView n;
    String o;
    private final CacheManager q;
    private final Offer r;
    private final ApiHelper s;
    private final Handler t;
    private Runnable u;
    private Runnable v;
    private Bundle w;
    private Random x;
    private AudioManager y;
    private AudioManager.OnAudioFocusChangeListener z;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXVastViewController;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXVastViewController;-><clinit>()V");
            safedk_HyprMXVastViewController_clinit_37a90ee59a258daf2127eb2d40cfdc81();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXVastViewController;-><clinit>()V");
        }
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    static /* synthetic */ boolean f(HyprMXVastViewController hyprMXVastViewController) {
        hyprMXVastViewController.P = true;
        return true;
    }

    static /* synthetic */ boolean k(HyprMXVastViewController hyprMXVastViewController) {
        hyprMXVastViewController.O = true;
        return true;
    }

    static /* synthetic */ boolean s(HyprMXVastViewController hyprMXVastViewController) {
        hyprMXVastViewController.R = true;
        return true;
    }

    static /* synthetic */ boolean u(HyprMXVastViewController hyprMXVastViewController) {
        hyprMXVastViewController.S = true;
        return true;
    }

    static /* synthetic */ boolean w(HyprMXVastViewController hyprMXVastViewController) {
        hyprMXVastViewController.T = true;
        return true;
    }

    static /* synthetic */ boolean y(HyprMXVastViewController hyprMXVastViewController) {
        hyprMXVastViewController.U = true;
        return true;
    }

    static void safedk_HyprMXVastViewController_clinit_37a90ee59a258daf2127eb2d40cfdc81() {
        p = BaseThreadPoolExecutor.newFixedThreadPool("player_request_thread", 1);
    }

    public HyprMXVastViewController(Activity activity, Bundle savedInstanceState, Offer offer, ApiHelper apiHelper, CacheManager cacheManager, Handler handler, HyprMXBaseViewController.a hyprMXBaseViewControllerListener) {
        super(activity, hyprMXBaseViewControllerListener);
        this.W = true;
        Utils.assertRunningOnMainThread();
        this.w = savedInstanceState;
        this.r = offer;
        this.s = apiHelper;
        this.q = cacheManager;
        this.t = handler;
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void a() {
        super.a();
        Utils.assertRunningOnMainThread();
        this.n = new WebView(this.a);
        this.n.setTag(WebView.class.getSimpleName());
        this.n.setId(350);
        this.n.getSettings().setJavaScriptEnabled(true);
        this.n.getSettings().setDomStorageEnabled(true);
        this.n.getSettings().setPluginState(WebSettings.PluginState.OFF);
        this.n.getSettings().setSupportMultipleWindows(true);
        this.n.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.n.setBackgroundColor(-16777216);
        this.C = new HyprMXWebChromeClient(null, null, null, this.t, null, this);
        this.n.setWebChromeClient(this.C);
        this.n.setWebViewClient(new WebViewClient() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.18
            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded("com.hyprmx", view, url);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse("com.hyprmx", url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                HyprMXLog.d("ERROR: " + errorCode + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + description);
                HyprMXLog.d("ERROR: " + failingUrl);
                HyprMXVastViewController.this.n.setVisibility(8);
                HyprMXVastViewController.this.i();
            }
        });
        Utils.assertRunningOnMainThread();
        OfferJSInterface offerJSInterface = new OfferJSInterface();
        offerJSInterface.setOnJSEventListener(new OnJSEventListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.2
            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void payoutComplete() {
                Utils.assertRunningOnBackgroundThread();
                HyprMXLog.d("Payout completed notification.");
                HyprMXVastViewController.this.a.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXVastViewController.this.f = true;
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void closeOfferViewer() {
                Utils.assertRunningOnBackgroundThread();
                HyprMXLog.d("closeOfferViewer()");
                HyprMXVastViewController.this.a.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXVastViewController.this.onBackPressed();
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void setRecoveryUrl(final String recoveryUrl) {
                Utils.assertRunningOnBackgroundThread();
                HyprMXVastViewController.this.a.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.2.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXVastViewController.d(HyprMXVastViewController.this, recoveryUrl);
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void onError() {
                HyprMXVastViewController.this.a.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.2.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXLog.e("app.js onError is called for vast offer");
                        HyprMXVastViewController.this.i();
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void offerDidComplete() {
                HyprMXVastViewController.this.a.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.2.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXVastViewController.k(HyprMXVastViewController.this);
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void pageReady() {
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void throwBoomerang(String webTrafficObjectString) {
            }

            @Override // com.hyprmx.android.sdk.utility.OnJSEventListener
            public final void notifyVideoEnd() {
            }
        });
        this.n.addJavascriptInterface(offerJSInterface, OfferJSInterface.JS_INTERFACE);
        Utils.assertRunningOnMainThread();
        RelativeLayout relativeLayout = this.b;
        WebView webView = this.n;
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams = this.c;
        if (webView != null) {
            relativeLayout.addView(webView, layoutParams);
        }
        this.n.setVisibility(8);
        if (this.w != null) {
            this.f = this.w.getBoolean("payout_complete");
            this.o = this.w.getString("thank_you_url");
            this.H = this.w.getString(ApiHelperImpl.PARAM_VIEWING_ID);
            this.G = this.w.getString("recovery_url");
            if (this.f) {
                this.n.setVisibility(0);
                if (this.G != null) {
                    HyprMXNetworkBridge.webviewLoadUrl(this.n, this.G);
                    return;
                } else if (this.o != null) {
                    HyprMXNetworkBridge.webviewLoadUrl(this.n, this.o);
                    return;
                } else {
                    HyprMXLog.e("thank_you_url cannot be null, when payout is complete.");
                    this.s.sendClientError(HyprMXErrorType.HYPRErrorTypeSDKInternalError, "thank_you_url cannot be null, when payout is complete.", 4);
                }
            }
            c();
            return;
        }
        if (this.r != null) {
            this.W = this.r.showCloseButton;
            this.E = this.r.id;
            this.y = (AudioManager) this.a.getApplicationContext().getSystemService("audio");
            Utils.assertRunningOnMainThread();
            this.z = new AudioManager.OnAudioFocusChangeListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.7
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int focusChange) {
                    Utils.assertRunningOnMainThread();
                    switch (focusChange) {
                        case -3:
                        case -2:
                        case -1:
                            if (HyprMXVastViewController.this.h != null && HyprMXVastViewController.this.h.isPlaying()) {
                                HyprMXVastViewController.this.j();
                                break;
                            }
                            break;
                        case 1:
                        case 2:
                        case 3:
                            if (HyprMXVastViewController.this.h != null && !HyprMXVastViewController.this.h.isPlaying()) {
                                HyprMXVastViewController.this.t.postDelayed(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.7.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        HyprMXVastViewController.this.k();
                                    }
                                }, 500L);
                                break;
                            }
                            break;
                    }
                }
            };
            this.B = this.q.getOfferCacheMap().get(this.r.id);
            if (this.B != null) {
                this.g = this.B.vastVideoTracking;
                this.K = this.B.skipOffset;
                this.L = this.B.videoDuration;
                this.D = this.B.clickThroughUrl;
                if (this.o == null) {
                    final Offer offer = this.r;
                    Utils.assertRunningOnMainThread();
                    JSONObject playerRequestBody = this.s.getPlayerRequestBody(offer.id, offer.getTransactionId(), offer.getRewardToken());
                    if (playerRequestBody != null) {
                        HyprMXThreadBridge.asyncTaskExecuteOnExecutor(new PlayerRequestTask(new PlayerRequestTask.PlayerRequestTaskListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.17
                            @Override // com.hyprmx.android.sdk.utility.PlayerRequestTask.PlayerRequestTaskListener
                            public final void onComplete(boolean success, String thankYouUrl, Trampoline trampoline) {
                                Utils.assertRunningOnMainThread();
                                if (success && thankYouUrl != null) {
                                    HyprMXVastViewController.this.o = thankYouUrl;
                                    HyprMXVastViewController.this.H = trampoline.viewingId;
                                    HyprMXVastViewController.this.J = trampoline.probabilityOfDurationUpdate;
                                    HyprMXVastViewController.this.I = trampoline.token;
                                    return;
                                }
                                HyprMXVastViewController.this.i();
                                HyprMXLog.e("Error with call to catalog frame for vast with offer id: " + offer.id);
                            }
                        }, offer.catalogFrameUrl), p, playerRequestBody);
                    }
                }
                this.x = new Random();
                this.Q = false;
                this.N = -1;
                this.M = -1;
                this.q.pauseAndRetrieveAssetFilePath(this.B.assetKey, new CacheManager.RetrieveAssetFileListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.1
                    @Override // com.hyprmx.android.sdk.CacheManager.RetrieveAssetFileListener
                    public final void onResult(String filePath) {
                        Utils.assertRunningOnMainThread();
                        if (filePath != null) {
                            HyprMXVastViewController.this.F = filePath;
                            HyprMXVastViewController.this.h.setVideoPath(HyprMXVastViewController.this.F);
                            return;
                        }
                        HyprMXLog.e("Video does not exist, even though assetCacheEntity  is stating it is completed.");
                        HyprMXVastViewController.this.q.setAssetIncomplete(HyprMXVastViewController.this.B.assetKey);
                        HyprMXVastViewController.this.q.removeAssetFromDisk(HyprMXVastViewController.this.B.assetKey);
                        HyprMXVastViewController.this.s.sendClientError(HyprMXErrorType.HYPRErrorTypeVastPlayerError, "Video does not exist, even though assetCacheEntity  is stating it is completed.", 4);
                        HyprMXVastViewController.this.c();
                    }
                }, this.a);
                Utils.assertRunningOnMainThread();
                Utils.assertRunningOnMainThread();
                VideoView videoView = new VideoView(this.a.getApplicationContext());
                videoView.setTag(VideoView.class.getSimpleName());
                videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.3
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mp) {
                        Utils.assertRunningOnMainThread();
                        HyprMXVastViewController.this.b(true);
                        HyprMXVastViewController.this.k();
                    }
                });
                videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.4
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mp) {
                        if (!HyprMXVastViewController.this.P) {
                            HyprMXVastViewController.f(HyprMXVastViewController.this);
                            HyprMXVastViewController.this.a(true);
                        }
                    }
                });
                Utils.assertRunningOnMainThread();
                this.b.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View v) {
                        if (!HyprMXVastViewController.this.P) {
                            HyprMXVastViewController.n(HyprMXVastViewController.this);
                        }
                    }
                });
                videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.6
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer, int what, int extra) {
                        HyprMXVastViewController.this.a.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.6.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                HyprMXLog.e("There was an error trying to play the video.");
                                HyprMXVastViewController.this.q.setAssetIncomplete(HyprMXVastViewController.this.B.assetKey);
                                HyprMXVastViewController.this.q.removeAssetFromDisk(HyprMXVastViewController.this.B.assetKey);
                                HyprMXVastViewController.this.s.sendClientError(HyprMXErrorType.HYPRErrorTypeVastPlayerError, "There was an error trying to play the video for offer id: " + HyprMXVastViewController.this.E, 3);
                                HyprMXVastViewController.this.p();
                                HyprMXVastViewController.this.c();
                            }
                        });
                        return true;
                    }
                });
                this.h = videoView;
                this.h.requestFocus();
                Utils.assertRunningOnMainThread();
                this.k = new HyprMXVideoController(this.a.getApplicationContext(), this.W);
                if (this.W) {
                    this.k.setCloseButtonOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.12
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            HyprMXVastViewController.this.n();
                        }
                    });
                }
                this.k.setVisibility(4);
                Utils.assertRunningOnMainThread();
                RelativeLayout relativeLayout2 = this.b;
                HyprMXVideoController hyprMXVideoController = this.k;
                RelativeLayout.LayoutParams videoControllerLayout = HyprMXVideoController.getVideoControllerLayout(this.a);
                if (hyprMXVideoController != null) {
                    relativeLayout2.addView(hyprMXVideoController, videoControllerLayout);
                }
                this.i = new HyprMXSkipController(this.a, this.K);
                if (this.K != 0 && this.K < this.L) {
                    this.i.setOnSkipOffsetReachedListener(new HyprMXSkipController.Listener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.13
                        @Override // com.hyprmx.android.sdk.graphics.HyprMXSkipController.Listener
                        public final void onSkipOffsetReached() {
                            HyprMXVastViewController.this.k.showCloseButton(false);
                        }
                    });
                    this.i.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.14
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View v) {
                            HyprMXVastViewController.this.a(HyprMXVastViewController.this.g.skips);
                            HyprMXVastViewController.f(HyprMXVastViewController.this);
                            HyprMXVastViewController.this.a(false);
                        }
                    });
                    Utils.assertRunningOnMainThread();
                    RelativeLayout relativeLayout3 = this.b;
                    HyprMXSkipController hyprMXSkipController = this.i;
                    RelativeLayout.LayoutParams layoutParamsL = l();
                    if (hyprMXSkipController != null) {
                        relativeLayout3.addView(hyprMXSkipController, layoutParamsL);
                    }
                }
                this.j = new HyprMXLearnMoreController(this.a);
                if (this.D != null) {
                    this.j.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.15
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View v) {
                            if (!HyprMXVastViewController.this.P) {
                                HyprMXVastViewController.this.j.setVisibility(4);
                                HyprMXVastViewController.this.k.setVisibility(4);
                                HyprMXVastViewController.this.i.forceVisibility(4);
                                HyprMXVastViewController.this.j();
                                String scheme = Uri.parse(HyprMXVastViewController.this.D).getScheme();
                                if (!Utils.openUrlInNewActivity(HyprMXVastViewController.this.a, HyprMXVastViewController.this.D, HyprMXVastViewController.this) && Utils.isSupportedUriForBrowserActivity(scheme)) {
                                    HyprMXVastViewController.this.addNewClosableWebView();
                                    HyprMXVastViewController.this.e.loadUrl(HyprMXVastViewController.this.D);
                                }
                                if (HyprMXVastViewController.this.H == null) {
                                    HyprMXLog.e("The Viewing ID was never received before the user tapped the Learn More button");
                                }
                                new CTASharingRequest(HyprMXVastViewController.this.H).enqueue(new Callback() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.15.1
                                    @Override // okhttp3.hyprmx.Callback
                                    public final void onFailure(Call call, IOException e) {
                                        HyprMXLog.e(e);
                                    }

                                    @Override // okhttp3.hyprmx.Callback
                                    public final void onResponse(Call call, Response response) throws IOException {
                                    }
                                });
                                HyprMXVastViewController.this.a(HyprMXVastViewController.this.g.clicks);
                            }
                        }
                    });
                    Utils.assertRunningOnMainThread();
                    RelativeLayout relativeLayout4 = this.b;
                    HyprMXLearnMoreController hyprMXLearnMoreController = this.j;
                    RelativeLayout.LayoutParams layoutParamsM = m();
                    if (hyprMXLearnMoreController != null) {
                        relativeLayout4.addView(hyprMXLearnMoreController, layoutParamsM);
                    }
                    this.j.setVisibility(0);
                }
                this.h.bringToFront();
                this.k.bringToFront();
                this.i.bringToFront();
                this.j.bringToFront();
                if (!this.V) {
                    this.V = true;
                    a(this.g.creativeViews);
                    a(this.g.impressionTracker);
                }
                Utils.assertRunningOnMainThread();
                this.u = new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.9
                    @Override // java.lang.Runnable
                    public final void run() {
                        Utils.assertRunningOnMainThread();
                        float duration = HyprMXVastViewController.this.h.getDuration();
                        float currentPosition = HyprMXVastViewController.this.h.getCurrentPosition();
                        int i = (int) (currentPosition / 1000.0f);
                        if (duration > 0.0f) {
                            float f = currentPosition / duration;
                            if (!HyprMXVastViewController.this.R && currentPosition >= 1000.0f) {
                                HyprMXVastViewController.s(HyprMXVastViewController.this);
                                HyprMXVastViewController.this.a(HyprMXVastViewController.this.g.starts);
                            }
                            if (!HyprMXVastViewController.this.S && f > 0.25f) {
                                HyprMXVastViewController.u(HyprMXVastViewController.this);
                                HyprMXVastViewController.this.a(HyprMXVastViewController.this.g.firstQuartiles);
                            }
                            if (!HyprMXVastViewController.this.T && f > 0.5f) {
                                HyprMXVastViewController.w(HyprMXVastViewController.this);
                                HyprMXVastViewController.this.a(HyprMXVastViewController.this.g.midPoints);
                            }
                            if (!HyprMXVastViewController.this.U && f > 0.75f) {
                                HyprMXVastViewController.y(HyprMXVastViewController.this);
                                HyprMXVastViewController.this.a(HyprMXVastViewController.this.g.thirdQuartiles);
                            }
                            if (i != HyprMXVastViewController.this.M && HyprMXVastViewController.this.M > 0 && HyprMXVastViewController.this.I != null && HyprMXVastViewController.this.H != null && HyprMXVastViewController.B(HyprMXVastViewController.this)) {
                                HyprMXVastViewController.a(HyprMXVastViewController.this, i, HyprMXVastViewController.this.I, HyprMXVastViewController.this.H);
                            }
                            HyprMXVastViewController.this.M = i;
                        }
                        Iterator<VastVideoTracking.Progress> it = HyprMXVastViewController.this.g.progresses.iterator();
                        while (it.hasNext()) {
                            VastVideoTracking.Progress next = it.next();
                            if (next.offset < currentPosition) {
                                HyprMXVastViewController.this.a(next.URL);
                                it.remove();
                            }
                        }
                        if (HyprMXVastViewController.this.Q) {
                            HyprMXVastViewController.this.t.postDelayed(HyprMXVastViewController.this.u, 500L);
                        }
                    }
                };
                Utils.assertRunningOnMainThread();
                this.v = new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.10
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXVastViewController.this.k.updateDurationWidget(HyprMXVastViewController.this.h.getDuration() - HyprMXVastViewController.this.h.getCurrentPosition());
                        if (HyprMXVastViewController.this.i.getParent() != null) {
                            HyprMXVastViewController.this.i.updateDurationWidget(HyprMXVastViewController.this.h.getCurrentPosition(), HyprMXVastViewController.this.h.getDuration() - HyprMXVastViewController.this.h.getCurrentPosition());
                        }
                        if (HyprMXVastViewController.this.Q) {
                            HyprMXVastViewController.this.t.postDelayed(HyprMXVastViewController.this.v, 200L);
                        }
                    }
                };
                Utils.assertRunningOnMainThread();
                RelativeLayout relativeLayout5 = this.b;
                VideoView videoView2 = this.h;
                Utils.assertRunningOnMainThread();
                RelativeLayout.LayoutParams layoutParams2 = this.c;
                if (videoView2 == null) {
                    return;
                }
                relativeLayout5.addView(videoView2, 0, layoutParams2);
                return;
            }
            HyprMXLog.e("Offer state is not valid. The operation could not be completed.");
            this.s.sendClientError(HyprMXErrorType.HYPRErrorTypeVastPlayerError, "Offer state is not valid. The operation could not be completed.", 4);
            c();
            return;
        }
        HyprMXLog.e("Offer is null. The operation could not be completed. VAST Asset Removed before Offer presented.");
        this.s.sendClientError(HyprMXErrorType.HYPRErrorTypeSDKInternalError, "Offer is null. The operation could not be completed. VAST Asset Removed before Offer presented.", 4);
        c();
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void a(Bundle bundle) {
        bundle.putBoolean("payout_complete", this.f);
        bundle.putString("thank_you_url", this.o);
        bundle.putString("recovery_url", this.G);
        bundle.putString(ApiHelperImpl.PARAM_VIEWING_ID, this.H);
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    protected final void b() {
        super.b();
        if (this.n != null) {
            this.n.onResume();
        }
        if (this.m != null && (this.m.isShowing() || this.Y)) {
            o();
            this.Y = false;
        }
        if (this.e == null) {
            k();
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void d() {
        j();
        if (this.n != null) {
            this.n.onPause();
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void e() {
        if (this.m != null && this.m.isShowing()) {
            this.Y = true;
            this.m.dismiss();
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void g() {
        if (this.q != null) {
            this.q.resumeDiskIOExecutor();
        }
        b(false);
        if (this.h != null) {
            this.h.stopPlayback();
            this.h = null;
        }
        if (this.n != null) {
            if (this.n.getParent() != null) {
                Utils.assertRunningOnMainThread();
                this.b.removeView(this.n);
            }
            this.n.destroy();
            this.n = null;
        }
        if (this.l != null && this.l.isShowing()) {
            this.l.dismiss();
        }
        if (this.m != null && this.m.isShowing()) {
            this.m.dismiss();
        }
        super.g();
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    void onBackPressed() {
        if (!this.C.onHandleBackPressed()) {
            if (this.e != null && this.e.getVisibility() == 0) {
                this.e.popWebViewFromBackStack(this);
                return;
            }
            if (this.f || this.O) {
                c();
                return;
            }
            if (this.W) {
                if (this.l != null && this.l.isShowing()) {
                    this.l.dismiss();
                } else {
                    n();
                }
            }
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    public void removeNewClosableWebViewAndResumeOffer(boolean returnToOffer) {
        HyprMXLog.d("Removing WebView with closable nav bar.");
        super.removeNewClosableWebViewAndResumeOffer(returnToOffer);
        if (returnToOffer) {
            k();
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void h() {
        if (!this.f) {
            this.j.setLayoutParams(m());
            this.i.setLayoutParams(l());
            this.k.setLayoutParams(HyprMXVideoController.getVideoControllerLayout(this.a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        Utils.assertRunningOnMainThread();
        p();
        b(false);
        if (!this.P && this.h != null && this.h.isPlaying()) {
            this.N = this.h.getCurrentPosition();
            this.h.pause();
            this.h.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        Utils.assertRunningOnMainThread();
        if (this.m == null && !this.P && this.h != null && !this.h.isPlaying()) {
            if (this.D != null) {
                this.j.setVisibility(0);
            }
            Utils.assertRunningOnMainThread();
            if (!this.Q) {
                this.Q = true;
                this.u.run();
                this.v.run();
            }
            b(true);
            this.h.setVisibility(0);
            this.h.seekTo(this.N);
            this.h.start();
            this.k.setVisibility(4);
            this.i.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        Utils.assertRunningOnMainThread();
        if (this.r.cancellationDialog == null || this.r.cancellationDialog.messageText == null || this.r.cancellationDialog.exitText == null || this.r.cancellationDialog.continueText == null) {
            this.n.getSettings().setJavaScriptEnabled(false);
            c();
            return;
        }
        DetachableClickListener detachableClickListenerWrap = DetachableClickListener.wrap(new DialogInterface.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.16
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int which) {
                if (HyprMXVastViewController.this.l != null && HyprMXVastViewController.this.l.isShowing()) {
                    dialog.dismiss();
                }
                HyprMXVastViewController.this.n.getSettings().setJavaScriptEnabled(false);
                HyprMXVastViewController.this.c();
            }
        });
        this.l = new AlertDialog.Builder(this.a).setMessage(this.r.cancellationDialog.messageText).setNegativeButton(this.r.cancellationDialog.exitText, detachableClickListenerWrap).setPositiveButton(this.r.cancellationDialog.continueText, (DialogInterface.OnClickListener) null).setCancelable(true).create();
        this.l.setCanceledOnTouchOutside(true);
        if (!this.a.isFinishing()) {
            this.l.show();
        }
        detachableClickListenerWrap.clearOnDetach(this.l);
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    protected final void c() {
        Utils.assertRunningOnMainThread();
        if (!this.X) {
            if (this.q != null) {
                this.q.resumeDiskIOExecutor();
            }
            this.X = true;
            if (this.n != null) {
                HyprMXNetworkBridge.webviewLoadUrl(this.n, "about:blank");
            }
            if (this.g != null) {
                a(this.g.closes);
            }
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(this.a.getIntent(), HyprMXConstants.VIEWING_ID_KEY, this.H);
            super.c();
        }
    }

    protected final void i() {
        Utils.assertRunningOnMainThread();
        if (!this.a.isFinishing()) {
            if (this.n != null) {
                HyprMXNetworkBridge.webviewLoadUrl(this.n, "about:blank");
            }
            if (this.h != null && this.h.isPlaying()) {
                this.h.stopPlayback();
            }
            o();
        }
    }

    private void o() {
        Utils.assertRunningOnMainThread();
        String activityNetworkErrorMsg = Utils.getActivityNetworkErrorMsg(this.a);
        DetachableClickListener detachableClickListenerWrap = DetachableClickListener.wrap(new DialogInterface.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.19
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int which) {
                if (HyprMXVastViewController.this.m != null && HyprMXVastViewController.this.m.isShowing()) {
                    dialog.dismiss();
                }
                HyprMXVastViewController.this.c();
            }
        });
        this.m = new AlertDialog.Builder(this.a).setMessage(activityNetworkErrorMsg).setNegativeButton("Ok", detachableClickListenerWrap).setCancelable(false).create();
        this.m.setCanceledOnTouchOutside(false);
        if (!this.a.isFinishing()) {
            this.m.show();
        }
        detachableClickListenerWrap.clearOnDetach(this.m);
    }

    final void a(boolean z) {
        Utils.assertRunningOnMainThread();
        this.q.resumeDiskIOExecutor();
        this.k.setVisibility(8);
        this.i.setVisibility(8);
        this.j.setVisibility(8);
        removeNewClosableWebViewAndResumeOffer(false);
        b(false);
        p();
        if (z) {
            a(this.g.completes);
        }
        Utils.assertRunningOnMainThread();
        if (this.o != null) {
            this.n.setVisibility(0);
            HyprMXNetworkBridge.webviewLoadUrl(this.n, this.o);
            this.t.postDelayed(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.8
                @Override // java.lang.Runnable
                public final void run() {
                    if (HyprMXVastViewController.this.n != null && HyprMXVastViewController.this.n.getProgress() != 100) {
                        HyprMXVastViewController.this.i();
                    }
                }
            }, 8000L);
        } else if (!this.a.isFinishing()) {
            HyprMXViewUtilities.showProblemToast(this.a, "There was a problem with the network call.");
            HyprMXLog.d("Error with call to catalog frame for vast");
            c();
        }
        if (this.l != null && this.l.isShowing()) {
            this.l.dismiss();
        }
        if (this.h != null && this.h.getVisibility() == 0) {
            this.h.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        Utils.assertRunningOnMainThread();
        if (this.y != null) {
            if (z) {
                this.y.requestAudioFocus(this.z, 3, 1);
            } else {
                this.y.abandonAudioFocus(this.z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<String> list) {
        Utils.assertRunningOnMainThread();
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }
    }

    final void a(final String str) {
        if (Utils.isValidUrl(str)) {
            try {
                HttpRequest.createGet(str).enqueue(new Callback() { // from class: com.hyprmx.android.sdk.activity.HyprMXVastViewController.11
                    @Override // okhttp3.hyprmx.Callback
                    public final void onFailure(Call call, IOException e) {
                        HyprMXLog.d("Failed to hit tracking endpoint: " + str);
                    }

                    @Override // okhttp3.hyprmx.Callback
                    public final void onResponse(Call call, Response response) throws IOException {
                    }
                });
            } catch (IllegalStateException e) {
                HyprMXLog.e("Error sending vast tracking for url " + str + " with error msg - " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        Utils.assertRunningOnMainThread();
        if (this.Q) {
            this.Q = false;
            this.t.removeCallbacks(this.u);
            this.t.removeCallbacks(this.v);
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final ViewGroup f() {
        Utils.assertRunningOnMainThread();
        return this.b;
    }

    private RelativeLayout.LayoutParams l() {
        int i;
        int currentScreenOrientation = Utils.getCurrentScreenOrientation(this.a);
        if (currentScreenOrientation == 1 || currentScreenOrientation == 9) {
            i = 7;
        } else {
            i = 20;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(2, this.k.getId());
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, HyprMXViewUtilities.convertDpToPixel(i, this.a), HyprMXViewUtilities.convertDpToPixel(25, this.a));
        return layoutParams;
    }

    private RelativeLayout.LayoutParams m() {
        int i;
        int currentScreenOrientation = Utils.getCurrentScreenOrientation(this.a);
        if (currentScreenOrientation == 1 || currentScreenOrientation == 9) {
            i = 7;
        } else {
            i = 20;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(2, this.k.getId());
        layoutParams.addRule(9);
        layoutParams.setMargins(HyprMXViewUtilities.convertDpToPixel(i, this.a), 0, 0, HyprMXViewUtilities.convertDpToPixel(25, this.a));
        return layoutParams;
    }

    static /* synthetic */ void d(HyprMXVastViewController hyprMXVastViewController, String str) {
        Utils.assertRunningOnMainThread();
        hyprMXVastViewController.G = str;
    }

    static /* synthetic */ void n(HyprMXVastViewController hyprMXVastViewController) {
        Utils.assertRunningOnMainThread();
        if (hyprMXVastViewController.k.getVisibility() == 4) {
            hyprMXVastViewController.k.setVisibility(0);
            hyprMXVastViewController.i.setVisibility(0);
        } else {
            hyprMXVastViewController.k.setVisibility(4);
            hyprMXVastViewController.i.setVisibility(4);
        }
    }

    static /* synthetic */ boolean B(HyprMXVastViewController hyprMXVastViewController) {
        Utils.assertRunningOnMainThread();
        if (Utils.getTrackingProbability() >= 0.0f) {
            return hyprMXVastViewController.x.nextFloat() < Utils.getTrackingProbability();
        }
        if (hyprMXVastViewController.J != -1.0f) {
            return hyprMXVastViewController.x.nextFloat() < hyprMXVastViewController.J;
        }
        return hyprMXVastViewController.x.nextFloat() <= 0.2f;
    }

    static /* synthetic */ void a(HyprMXVastViewController hyprMXVastViewController, int i, String str, String str2) {
        Utils.assertRunningOnMainThread();
        if (hyprMXVastViewController.A == null) {
            hyprMXVastViewController.A = new DurationTrackingRequest(str, str2);
        }
        hyprMXVastViewController.A.enqueue(Integer.toString(i));
    }
}
