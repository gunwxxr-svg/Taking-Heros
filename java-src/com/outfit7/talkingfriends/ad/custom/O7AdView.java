package com.outfit7.talkingfriends.ad.custom;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.ActionOpenType;
import com.outfit7.funnetworks.util.ActionUtils;
import com.outfit7.funnetworks.util.IntentCallback;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.UserIdConverter;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.O7AdInfo;
import com.safedk.android.internal.DexBridge;
import com.tonyodev.fetch.FetchService;
import java.io.IOException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class O7AdView extends RelativeLayout implements View.OnTouchListener {
    private static final int BACKGROUND_COLOR = 0;
    private static final String DID_HASH_PREFIX = "fu$hEr%t784;:v4z8968v8";
    private static final String TAG = Logger.createTag(O7AdView.class);
    private int AD_HEIGHT;
    private int AD_WIDTH;
    private Activity activity;
    private Ad ad;
    private volatile boolean adRedirectionInProgress;
    private String adServerUrl;
    private volatile boolean downloadingAd;
    private O7AdListener listener;
    private boolean loadingWebView1;
    private volatile boolean processingAdClick;
    private boolean provideAdditionalParameters;
    private WebView webView1;
    private WebView webView2;
    private View webViewCover;

    public O7AdView(Activity activity, O7AdListener listener, int adWidth) {
        super(activity);
        this.adRedirectionInProgress = false;
        this.processingAdClick = false;
        this.activity = activity;
        this.listener = listener;
        if (adWidth >= 728) {
            this.AD_WIDTH = 728;
            this.AD_HEIGHT = 90;
        } else if (adWidth >= 468) {
            this.AD_WIDTH = 468;
            this.AD_HEIGHT = 60;
        } else {
            this.AD_WIDTH = FetchService.ACTION_LOGGING;
            this.AD_HEIGHT = 50;
        }
        this.webView1 = createWebView();
        this.webView2 = createWebView();
        if (Build.VERSION.SDK_INT >= 11) {
            this.webView1.setLayerType(1, null);
            this.webView2.setLayerType(1, null);
        }
        WebView webView = this.webView1;
        if (webView != null) {
            addView(webView);
        }
        this.webView1.setVisibility(8);
        WebView webView2 = this.webView2;
        if (webView2 != null) {
            addView(webView2);
        }
        this.webViewCover = new View(activity);
        this.webViewCover.setBackgroundColor(0);
        this.webViewCover.setOnTouchListener(this);
        View view = this.webViewCover;
        if (view != null) {
            addView(view);
        }
    }

    public void setURL(String adServerUrl, boolean provideAdditionalParameters) {
        this.adServerUrl = adServerUrl;
        this.provideAdditionalParameters = provideAdditionalParameters;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.outfit7.talkingfriends.ad.custom.O7AdView$1] */
    public void nextAd() {
        if (this.downloadingAd) {
            Logger.verbose(TAG, "Cannot request new ad. Some ad loading is already in progress.");
            this.listener.onFailed(this, "Cannot request new ad. Some ad loading is already in progress.", null);
        } else if (this.processingAdClick) {
            Logger.verbose(TAG, "Cannot request new ad. Ad click processing is in progress.");
            this.listener.onFailed(this, "Cannot request new ad. Ad click processing is in progress.", null);
        } else {
            this.downloadingAd = true;
            new Thread() { // from class: com.outfit7.talkingfriends.ad.custom.O7AdView.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    FutureTask<Ad> adFuture = new FutureTask<>(new Callable<Ad>() { // from class: com.outfit7.talkingfriends.ad.custom.O7AdView.1.1
                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // java.util.concurrent.Callable
                        public Ad call() throws Exception {
                            Ad ad = O7AdView.this.getAdFromAdServer();
                            if (ad != null) {
                                O7AdView.this.displayAdInWebView(ad);
                            }
                            return ad;
                        }
                    });
                    try {
                        adFuture.run();
                        O7AdView.this.ad = adFuture.get(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS);
                        if (O7AdView.this.ad == null) {
                            O7AdView.this.listener.onFailed(O7AdView.this, null, null);
                        } else {
                            O7AdView.this.listener.onOk(O7AdView.this);
                        }
                    } catch (Exception e) {
                        O7AdView.this.listener.onFailed(O7AdView.this, "An exception occured while loading ad.", e);
                        Logger.error(O7AdView.TAG, "An exception occured while loading ad.", (Throwable) e);
                    } finally {
                        O7AdView.this.downloadingAd = false;
                    }
                }
            }.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Ad getAdFromAdServer() throws Throwable {
        String userAgent = AdManager.getAdManagerCallback().getUserAgent();
        String gridData = null;
        try {
            gridData = Util.retrieveData(AdManager.getAdManagerCallback().getActivity(), "gridData");
        } catch (IOException e) {
        }
        String postBody = "ia=" + Util.getIas(this.activity, gridData);
        String url = assembleAdRequestUrl();
        Logger.verbose(TAG, "Outfit7 ad server URL: %s, postBody: %s", url, postBody);
        String jsonS = null;
        try {
            jsonS = RESTClient.getString(FunNetworks.replaceApps2Maybe(url, FunNetworks.getBaseUrl(this.activity), this.activity), postBody, RESTClient.RequestType.POST, userAgent);
            JSONObject json = new JSONObject(jsonS);
            try {
                if ("no ad".equals(json.getString("code"))) {
                    return null;
                }
            } catch (Exception e2) {
            }
            JSONObject adJson = json.getJSONObject(AppleConstantsExtended.kEventSmsOpenedAd);
            String actionUrl = FunNetworks.replaceApps2Maybe(adJson.getString("actionURL"), FunNetworks.getBaseUrl(this.activity), this.activity);
            String imageUrl = FunNetworks.replaceApps2Maybe(adJson.getString("imageURL"), FunNetworks.getBaseUrl(this.activity), this.activity);
            return new ImageAd(imageUrl, actionUrl);
        } catch (Exception e3) {
            String msg = "Exception occured while obtaining ad data from: " + url;
            if (jsonS != null) {
                msg = msg + "\nJSON: " + jsonS;
            }
            Logger.verbose(TAG, msg, (Throwable) e3);
            return null;
        }
    }

    private String assembleAdRequestUrl() {
        StringBuilder url = new StringBuilder();
        url.append(this.adServerUrl).append(this.adServerUrl.indexOf("?") == -1 ? "?" : Constants.RequestParameters.AMPERSAND);
        if (this.provideAdditionalParameters) {
            String params = FunNetworks.parameterString(0L, 0L, this.activity, false, false, false);
            url.append(params.replace("/?appname=", "appid=").replace("&w=", "&width=").replace("&h=", "&height="));
            url.append("&platform=Android" + AdManager.getAdManagerCallback().getAdManager().getMarketSpecificGridString());
            url.append("&cid=" + sha1(DID_HASH_PREFIX + Util.getUDID(this.activity, false)));
            url.append(Constants.RequestParameters.AMPERSAND);
        }
        url.append("w=" + Integer.toString(this.AD_WIDTH));
        url.append("&h=" + Integer.toString(this.AD_HEIGHT));
        String reportingId = Util.getReportingID(this.activity);
        if (reportingId != null) {
            url.append("&rId=" + URLEncoder.encode(reportingId));
        }
        O7AdInfo adInfo = AdManager.getAdInfo(this.activity);
        if (adInfo.canUse && adInfo.ID != null) {
            url.append("&aid=").append(URLEncoder.encode(UserIdConverter.udidToUid(adInfo.ID, this.activity)));
        } else {
            url.append(FunNetworks.getAndroidIdParam(this.activity));
        }
        Logger.debug("==766==", "url = %s", (Object) url);
        return url.toString();
    }

    private static String sha1(String s) {
        try {
            MessageDigest algorithm = MessageDigest.getInstance("SHA-1");
            algorithm.reset();
            algorithm.update(s.getBytes("UTF-8"));
            byte[] messageDigest = algorithm.digest();
            String ss = new BigInteger(1, messageDigest).toString(16);
            int d = (messageDigest.length * 2) - ss.length();
            for (int i = 0; i < d; i++) {
                ss = "0" + ss;
            }
            return ss;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void displayAdInWebView(Ad ad) {
        ImageAd ia = (ImageAd) ad;
        String adS = "<a href=\"" + ia.getActionUrl() + "\"><img src=\"" + ia.getImageUrl() + "\" border=\"0\" height=\"" + this.AD_HEIGHT + "\" width=\"" + this.AD_WIDTH + "\"/></a>";
        Logger.verbose(TAG, "HTML Ad string: %s", (Object) adS);
        final StringBuilder htmlSb = new StringBuilder();
        htmlSb.append("<html><meta http-equiv=\"Content-Type\" content=\"text/html charset=UTF-8\">");
        htmlSb.append("<body style=\"margin: 0;\">").append(adS);
        htmlSb.append("</body></html>");
        final WebView webView = this.loadingWebView1 ? this.webView1 : this.webView2;
        this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.custom.O7AdView.2
            @Override // java.lang.Runnable
            public void run() {
                webView.loadData(htmlSb.toString(), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null);
            }
        });
        final C1C c = new C1C();
        while (c.progress < 100) {
            synchronized (c) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.custom.O7AdView.3
                    @Override // java.lang.Runnable
                    public void run() {
                        c.progress = webView.getProgress();
                        synchronized (c) {
                            c.notify();
                        }
                    }
                });
                try {
                    c.wait();
                } catch (InterruptedException e) {
                }
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e2) {
                Logger.error(TAG, (String) null, (Throwable) e2);
            }
        }
        this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.custom.O7AdView.4
            @Override // java.lang.Runnable
            public void run() {
                if (webView.getProgress() >= 100) {
                    DisplayMetrics metrics = new DisplayMetrics();
                    O7AdView.this.activity.getWindowManager().getDefaultDisplay().getMetrics(metrics);
                    int width = (int) (metrics.density * O7AdView.this.AD_WIDTH);
                    int height = (int) (metrics.density * O7AdView.this.AD_HEIGHT);
                    ViewGroup.LayoutParams layoutParams = O7AdView.this.getLayoutParams();
                    layoutParams.width = width;
                    layoutParams.height = height;
                    O7AdView.this.setLayoutParams(layoutParams);
                    if (O7AdView.this.getVisibility() == 0) {
                        O7AdView.this.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.custom.O7AdView.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                O7AdView.this.setVisibility(8);
                            }
                        });
                        O7AdView.this.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.custom.O7AdView.4.2
                            @Override // java.lang.Runnable
                            public void run() {
                                O7AdView.this.setVisibility(0);
                            }
                        });
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.custom.O7AdView$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class C1C {
        int progress;

        C1C() {
        }
    }

    private WebView createWebView() {
        WebView webview = new WebView(this.activity);
        webview.setBackgroundColor(0);
        webview.setHorizontalScrollBarEnabled(false);
        webview.setVerticalScrollBarEnabled(false);
        webview.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        webview.getSettings().setJavaScriptEnabled(true);
        webview.setOnTouchListener(this);
        webview.setWebViewClient(new WebViewClient() { // from class: com.outfit7.talkingfriends.ad.custom.O7AdView.5
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (url.startsWith("o7urlhttp://")) {
                    url = url.replace("o7urlhttp://", "http://");
                }
                if (O7AdView.this.downloadingAd) {
                    return true;
                }
                view.stopLoading();
                String adUrl = url;
                O7AdView.this.processAdClick(adUrl);
                return false;
            }
        });
        return webview;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (v.equals(this.webView1) || v.equals(this.webView2)) {
            v.requestFocusFromTouch();
            return false;
        }
        if (event.getAction() == 1) {
            unshadeAdArea();
            processAdClick(this.ad == null ? null : this.ad.getActionUrl());
            return true;
        }
        if (event.getAction() == 0) {
            if (this.downloadingAd || this.processingAdClick || this.adRedirectionInProgress) {
                unshadeAdArea();
                return false;
            }
            shadeAdArea();
            return true;
        }
        if (event.getAction() != 3 && event.getAction() != 4) {
            return false;
        }
        unshadeAdArea();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processAdClick(String urlS) {
        if (!this.adRedirectionInProgress) {
            this.adRedirectionInProgress = true;
            if (this.processingAdClick || urlS == null) {
                unshadeAdArea();
                return;
            }
            this.listener.onClick();
            this.processingAdClick = true;
            try {
                ActionOpenType type = ActionUtils.openByUri(this.activity, Uri.parse(urlS), new IntentCallback() { // from class: com.outfit7.talkingfriends.ad.custom.O7AdView.6
                    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                    }

                    @Override // com.outfit7.funnetworks.util.IntentCallback
                    public void setProperties(Intent intent) {
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                    }
                }, null, -1);
                if (type == ActionOpenType.O7MSG) {
                    AdManager.getAdManagerCallback().logEvent(AppleConstantsExtended.kEventSmsOpened, "source", AppleConstantsExtended.kEventSmsOpenedAd);
                }
            } catch (Exception exception) {
                Logger.error(TAG, "Exception occured while processing ad click", (Throwable) exception);
                this.processingAdClick = false;
                this.adRedirectionInProgress = false;
            } finally {
                this.processingAdClick = false;
                this.adRedirectionInProgress = false;
            }
        }
    }

    public void switchViews() {
        this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.custom.O7AdView.7
            @Override // java.lang.Runnable
            public void run() {
                if (O7AdView.this.loadingWebView1) {
                    O7AdView.this.webView2.setVisibility(8);
                    O7AdView.this.webView1.setVisibility(0);
                } else {
                    O7AdView.this.webView1.setVisibility(8);
                    O7AdView.this.webView2.setVisibility(0);
                }
                O7AdView.this.loadingWebView1 = O7AdView.this.loadingWebView1 ? false : true;
                O7AdView.this.unshadeAdArea();
            }
        });
    }

    private void shadeAdArea() {
        int color = Color.argb(100, 0, 0, 0);
        this.webViewCover.setBackgroundColor(color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unshadeAdArea() {
        this.webViewCover.setBackgroundColor(0);
    }
}
