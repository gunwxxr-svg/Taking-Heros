package o7.org.nexage.sourcekit.mraid;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.facebook.ads.AudienceNetworkActivity;
import com.ironsource.sdk.constants.Constants;
import com.mopub.mobileads.resource.DrawableConstants;
import com.my.target.aa;
import com.my.target.ab;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.tapjoy.TJAdUnitConstants;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDHtmlProcessor;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDLog;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDNativeFeatureManager;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDParser;
import o7.org.nexage.sourcekit.mraid.properties.MRAIDOrientationProperties;
import o7.org.nexage.sourcekit.mraid.properties.MRAIDResizeProperties;
import org.codehaus.jackson.annotate.JsonProperty;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public class MRAIDView extends RelativeLayout {
    private static final int CLOSE_REGION_SIZE = 50;
    private static final int MAX_REDIRECTS = 10;
    private static final int REWARDED_INTERSTITIAL_CLOSE_BUTTON_DEFAULT_SECONDS = 30;
    public static final int STATE_DEFAULT = 1;
    public static final int STATE_EXPANDED = 2;
    public static final int STATE_HIDDEN = 4;
    public static final int STATE_LOADING = 0;
    public static final int STATE_RESIZED = 3;
    private static final String TAG = Logger.createTag(MRAIDView.class);
    public static final String VERSION = "1.1.1";
    private LinearLayout barCodeLayout;
    private String baseUrl;
    private boolean closeButtonEnabled;
    private ImageButton closeRegion;
    private int contentViewTop;
    private Context context;
    private Rect currentPosition;
    private WebView currentWebView;
    private Rect defaultPosition;
    private boolean delayClosing;
    private Runnable delayedClosingRoutine;
    private DisplayMetrics displayMetrics;
    private MraidDialog dlgFrame;
    private RelativeLayout expandedView;
    private GestureDetector gestureDetector;
    private int h;
    private Handler handler;
    private boolean isActionBarShowing;
    private boolean isClosing;
    private boolean isExpandingFromDefault;
    private boolean isExpandingPart2;
    private boolean isForceNotFullScreen;
    private boolean isForcingFullScreen;
    private boolean isFullScreen;
    private boolean isInDebugMode;
    private final boolean isInterstitial;
    private boolean isLaidOut;
    private boolean isPageFinished;
    private boolean isRewardedInterstitial;
    private boolean isViewable;
    private Object jsInterface;
    private JSONResponse jsonResponse;
    private MRAIDViewListener listener;
    private Size maxSize;
    private String mraidJs;
    private MRAIDWebChromeClient mraidWebChromeClient;
    private MRAIDWebViewClient mraidWebViewClient;
    private MRAIDNativeFeatureListener nativeFeatureListener;
    private MRAIDNativeFeatureManager nativeFeatureManager;
    private MRAIDOrientationProperties orientationProperties;
    private int origTitleBarVisibility;
    private final int originalRequestedOrientation;
    private Queue<Runnable> pageFinishedHooks;
    private MRAIDResizeProperties resizeProperties;
    private RelativeLayout resizedView;
    private int rootColour;
    private Size screenSize;
    private int showCloseDelayed;
    private int state;
    private View titleBar;
    private boolean useCustomClose;
    private String userAgent;
    private int w;
    private boolean wasCancelled;
    private WebView webView;
    private Map<WebView, WebViewData> webViewData;
    private WebView webViewPart2;

    /* JADX INFO: loaded from: classes3.dex */
    public static class JSONResponse implements NonObfuscatable {
        public Ad ad = new Ad();

        /* JADX INFO: loaded from: classes.dex */
        public static class Ad implements NonObfuscatable {
            public boolean useBannerFingerPrinting = false;
            public boolean allowS2SOrientationChange = false;
            public boolean fixS2SBackButton43 = true;

            @JsonProperty("s2SC")
            public S2SConfig s2sConfig = new S2SConfig();
        }

        /* JADX INFO: loaded from: classes.dex */
        public static class S2SConfig implements NonObfuscatable {

            @JsonProperty("sUUD")
            public boolean s2sUseUrlDecode = false;
        }
    }

    public int getState() {
        return this.state;
    }

    private final class Size {
        public int height;
        public int width;

        private Size() {
        }
    }

    public MRAIDView(Context context, String baseUrl, String data, String[] supportedNativeFeatures, MRAIDViewListener listener, MRAIDNativeFeatureListener nativeFeatureListener, boolean isInDebugMode) {
        this(context, baseUrl, data, supportedNativeFeatures, listener, nativeFeatureListener, false, isInDebugMode);
    }

    public MRAIDView(Context context, String baseUrl, String data, String[] supportedNativeFeatures, MRAIDViewListener listener, MRAIDNativeFeatureListener nativeFeatureListener, boolean isInterstitial, boolean isInDebugMode) {
        this(context, baseUrl, data, supportedNativeFeatures, listener, nativeFeatureListener, isInterstitial, null, 0, false, isInDebugMode);
    }

    public MRAIDView(Context context, String baseUrl, String data, String[] supportedNativeFeatures, MRAIDViewListener listener, MRAIDNativeFeatureListener nativeFeatureListener, boolean isInterstitial, Object jsInterface, int showCloseDelayed, boolean isRewardedInterstitial, boolean isInDebugMode) {
        super(context);
        this.webViewData = new HashMap();
        this.rootColour = 0;
        this.pageFinishedHooks = new LinkedList();
        this.jsInterface = jsInterface;
        this.context = context;
        this.baseUrl = baseUrl;
        this.isInterstitial = isInterstitial;
        this.isRewardedInterstitial = isRewardedInterstitial;
        this.showCloseDelayed = showCloseDelayed;
        this.isInDebugMode = isInDebugMode;
        if (showCloseDelayed == 0 && isRewardedInterstitial) {
            this.showCloseDelayed = 30;
        }
        setup();
        this.state = 0;
        this.isViewable = false;
        this.useCustomClose = false;
        this.orientationProperties = new MRAIDOrientationProperties();
        this.resizeProperties = new MRAIDResizeProperties();
        this.nativeFeatureManager = new MRAIDNativeFeatureManager(context, new ArrayList(Arrays.asList(supportedNativeFeatures)));
        this.listener = listener;
        this.nativeFeatureListener = nativeFeatureListener;
        this.displayMetrics = new DisplayMetrics();
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(this.displayMetrics);
        this.currentPosition = new Rect();
        this.defaultPosition = new Rect();
        this.maxSize = new Size();
        this.screenSize = new Size();
        if (context instanceof Activity) {
            this.originalRequestedOrientation = ((Activity) context).getRequestedOrientation();
        } else {
            this.originalRequestedOrientation = -1;
        }
        MRAIDLog.d(TAG, "originalRequestedOrientation " + getOrientationString(this.originalRequestedOrientation));
        this.gestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
                return true;
            }
        });
        this.handler = new Handler(Looper.getMainLooper());
        this.mraidWebChromeClient = new MRAIDWebChromeClient();
        this.mraidWebViewClient = new MRAIDWebViewClient();
        this.webView = createWebView();
        this.currentWebView = this.webView;
        WebView webView = this.webView;
        if (webView != null) {
            addView(webView);
        }
        this.webView.loadDataWithBaseURL(baseUrl, injectMraidJs(data), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
        MRAIDLog.d("log level = " + MRAIDLog.getLoggingLevel());
        if (MRAIDLog.getLoggingLevel() == MRAIDLog.LOG_LEVEL.verbose) {
            injectJavaScript(this.webView, "mraid.logLevel = mraid.LogLevelEnum.DEBUG;");
            return;
        }
        if (MRAIDLog.getLoggingLevel() == MRAIDLog.LOG_LEVEL.debug) {
            injectJavaScript(this.webView, "mraid.logLevel = mraid.LogLevelEnum.DEBUG;");
            return;
        }
        if (MRAIDLog.getLoggingLevel() == MRAIDLog.LOG_LEVEL.info) {
            injectJavaScript(this.webView, "mraid.logLevel = mraid.LogLevelEnum.INFO;");
            return;
        }
        if (MRAIDLog.getLoggingLevel() == MRAIDLog.LOG_LEVEL.warning) {
            injectJavaScript(this.webView, "mraid.logLevel = mraid.LogLevelEnum.WARNING;");
        } else if (MRAIDLog.getLoggingLevel() == MRAIDLog.LOG_LEVEL.error) {
            injectJavaScript(this.webView, "mraid.logLevel = mraid.LogLevelEnum.ERROR;");
        } else if (MRAIDLog.getLoggingLevel() == MRAIDLog.LOG_LEVEL.none) {
            injectJavaScript(this.webView, "mraid.logLevel = mraid.LogLevelEnum.NONE;");
        }
    }

    private static class WebViewData {
        Queue<Runnable> jsEvalQ;
        boolean mraidLoaded;

        private WebViewData() {
            this.jsEvalQ = new LinkedList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String injectMraidJs(String data) {
        String data2 = MRAIDHtmlProcessor.processRawHtml(data);
        if (TextUtils.isEmpty(this.mraidJs)) {
            byte[] mraidjsBytes = Base64.decode(Assets.mraidJS, 0);
            this.mraidJs = new String(mraidjsBytes).replaceAll("(?m)^\\s+", "").replaceAll("(?m)^//.*?$", "");
            if (this.isInDebugMode) {
                this.mraidJs += "mraid.logLevel = mraid.LogLevelEnum.DEBUG;";
            }
        }
        return data2.replace("<head>", "<head><script>" + this.mraidJs + "</script>");
    }

    String getUserAgent() {
        return this.userAgent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetJavaScriptEnabled"})
    public WebView createWebView() {
        WebView wv = new WebView(this.context) { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.2
            private final String TAG;
            private int currState;
            private boolean hasFocus;
            private boolean isActivityResumed;
            private boolean isAttachedToWindow;
            private boolean isVisible;
            private boolean isWindowVisible;
            private Application.ActivityLifecycleCallbacks lcCallback;
            private Activity main;

            {
                if (MRAIDView.this.context instanceof Activity) {
                    this.main = (Activity) MRAIDView.this.context;
                }
                this.lcCallback = new Application.ActivityLifecycleCallbacks() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.2.1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                        if (activity == AnonymousClass2.this.main && AnonymousClass2.this.isActivityResumed) {
                            Logger.debug("==878==", "onActivityPaused = %s", (Object) activity);
                            AnonymousClass2.this.isActivityResumed = false;
                            updateState();
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                        if (activity == AnonymousClass2.this.main && !AnonymousClass2.this.isActivityResumed) {
                            Logger.debug("==878==", "onActivityResumed = %s", (Object) activity);
                            AnonymousClass2.this.isActivityResumed = true;
                            updateState();
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                    }
                };
                if (this.main != null) {
                    Application app = this.main.getApplication();
                    Logger.debug("==984==", "+ listener = %s", (Object) this.lcCallback);
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.lcCallback;
                    if (activityLifecycleCallbacks != null) {
                        app.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                    }
                }
                this.TAG = Logger.createTag(MRAIDView.class, "MRAIDView-WebView");
                this.isActivityResumed = true;
            }

            @Override // android.webkit.WebView
            public void loadUrl(String url) {
                Logger.debug("==800==", "loadUrl = %s", (Object) url);
                super.loadUrl(url);
            }

            @Override // android.webkit.WebView
            public void loadDataWithBaseURL(String baseUrl, String content, String mime, String encoding, String histUrl) {
                Logger.debug("==800==", "loadDataWithBaseURL, baseUrl = %s, content = %s", baseUrl, content);
                super.loadDataWithBaseURL(baseUrl, content, mime, encoding, histUrl);
            }

            @Override // android.webkit.WebView
            public void destroy() {
                super.destroy();
                if (this.main != null) {
                    Application app = this.main.getApplication();
                    Logger.debug("==984==", "- listener = %s", (Object) this.lcCallback);
                    app.unregisterActivityLifecycleCallbacks(this.lcCallback);
                }
            }

            @Override // android.widget.AbsoluteLayout, android.view.ViewGroup, android.view.View
            protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
                super.onLayout(changed, left, top, right, bottom);
                MRAIDView.this.onLayoutWebView(this, changed, left, top, right, bottom);
            }

            @Override // android.webkit.WebView, android.view.View
            public void onConfigurationChanged(Configuration newConfig) {
                super.onConfigurationChanged(newConfig);
                MRAIDLog.d(this.TAG, "onConfigurationChanged " + (newConfig.orientation == 1 ? "portrait" : "landscape"));
                ((Activity) MRAIDView.this.context).getWindowManager().getDefaultDisplay().getMetrics(MRAIDView.this.displayMetrics);
            }

            @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                Logger.debug("==878==", "onAttachedToWindow, v = %s", (Object) this);
                this.hasFocus = hasWindowFocus();
                this.isAttachedToWindow = true;
                this.isVisible = getVisibility() == 0;
                this.isWindowVisible = getWindowVisibility() == 0;
                updateState();
            }

            @Override // android.view.ViewGroup, android.view.View
            protected void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                Logger.debug("==878==", "onDetachedFromWindow, v = %s", (Object) this);
                this.isAttachedToWindow = false;
                updateState();
            }

            @Override // android.webkit.WebView, android.view.View
            protected void onVisibilityChanged(View changedView, int visibility) {
                super.onVisibilityChanged(changedView, visibility);
                Logger.debug("==878==", "onVisibilityChanged, visibility = %s, v = %s", Integer.valueOf(visibility), this);
                this.isVisible = visibility == 0;
                updateState();
            }

            @Override // android.webkit.WebView, android.view.View
            protected void onWindowVisibilityChanged(int visibility) {
                super.onWindowVisibilityChanged(visibility);
                Logger.debug("==878==", "onWindowVisibilityChanged, visibility = %s, v = %s", Integer.valueOf(visibility), this);
                this.isWindowVisible = visibility == 0;
                updateState();
            }

            @Override // android.webkit.WebView, android.view.View
            public void onWindowFocusChanged(boolean hasFocus) {
                super.onWindowFocusChanged(hasFocus);
                Logger.debug("==878==", "onWindowFocusChanged, hasFocus = %s, v = %s", Boolean.valueOf(hasFocus), this);
                this.hasFocus = hasFocus;
                updateState();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void updateState() {
                int state = this.hasFocus ? 0 + 1 : 0;
                if (this.isAttachedToWindow) {
                    state++;
                }
                if (this.isVisible) {
                    state++;
                }
                if (this.isWindowVisible) {
                    state++;
                }
                if (this.isActivityResumed) {
                    state++;
                }
                if (state != this.currState) {
                    if (state >= 5 || this.currState >= 5) {
                        if (state == 5) {
                            Logger.debug("==879==", "enabling v = %s", (Object) this);
                            MRAIDView.this.resumeWebView(this);
                            MRAIDView.this.isViewable = true;
                        } else {
                            Logger.debug("==879==", "disabling v = %s", (Object) this);
                            MRAIDView.this.pauseWebView(this);
                            MRAIDView.this.isViewable = false;
                        }
                        MRAIDView.this.fireViewableChangeEvent(this);
                        this.currState = state;
                    }
                }
            }
        };
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        wv.setLayoutParams(params);
        wv.setScrollContainer(false);
        wv.setVerticalScrollBarEnabled(false);
        wv.setHorizontalScrollBarEnabled(false);
        wv.setScrollBarStyle(33554432);
        wv.setFocusableInTouchMode(false);
        wv.setOnTouchListener(new View.OnTouchListener() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.3
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case 0:
                    case 1:
                        if (!v.hasFocus()) {
                            v.requestFocus();
                        }
                        break;
                }
                return false;
            }
        });
        wv.getSettings().setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT >= 21) {
            wv.getSettings().setMixedContentMode(0);
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptThirdPartyCookies(wv, true);
        }
        if (this.userAgent == null) {
            this.userAgent = wv.getSettings().getUserAgentString();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            wv.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        wv.setWebChromeClient(this.mraidWebChromeClient);
        wv.setWebViewClient(this.mraidWebViewClient);
        if (this.jsInterface != null) {
            wv.addJavascriptInterface(this.jsInterface, "o7mraid");
        }
        this.webViewData.put(wv, new WebViewData());
        return wv;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        if (this.gestureDetector.onTouchEvent(event)) {
            event.setAction(3);
        }
        return super.onTouchEvent(event);
    }

    public void clearView() {
        if (this.webView != null) {
            this.webView.setWebChromeClient(null);
            this.webView.setWebViewClient(null);
            this.webView.loadUrl("about:blank");
        }
    }

    public void destroy() {
        if (this.webView != null) {
            this.webView.setWebChromeClient(null);
            this.webView.setWebViewClient(null);
            this.webView.destroy();
            if (this.webViewData.get(this.webView) != null) {
                this.webViewData.remove(this.webView);
            }
            this.webView = null;
            this.currentWebView = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseCommandUrl(String commandUrl) {
        String key;
        MRAIDLog.d(TAG, "parseCommandUrl " + commandUrl);
        MRAIDParser parser = new MRAIDParser();
        Map<String, String> commandMap = parser.parseCommandUrl(commandUrl);
        String command = commandMap.get(TJAdUnitConstants.String.COMMAND);
        String[] commandsWithNoParam = {"close", ab.br};
        String[] commandsWithString = {ab.bx, "expand", "open", ab.bv, "storePicture", ab.bp};
        String[] commandsWithMap = {ab.bu, ab.bs};
        try {
            if (Arrays.asList(commandsWithNoParam).contains(command)) {
                Method method = getRelevantClass().getDeclaredMethod(command, new Class[0]);
                method.invoke(this, new Object[0]);
                return;
            }
            if (Arrays.asList(commandsWithString).contains(command)) {
                Method method2 = getRelevantClass().getDeclaredMethod(command, String.class);
                if (command.equals(ab.bx)) {
                    key = "eventJSON";
                } else if (command.equals(ab.bp)) {
                    key = ab.bp;
                } else {
                    key = "url";
                }
                String val = commandMap.get(key);
                method2.invoke(this, val);
                return;
            }
            if (Arrays.asList(commandsWithMap).contains(command)) {
                Method method3 = getRelevantClass().getDeclaredMethod(command, Map.class);
                method3.invoke(this, commandMap);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected Class getRelevantClass() {
        return getClass();
    }

    public void close() {
        MRAIDLog.d(TAG + "-JS callback", "close");
        this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.4
            @Override // java.lang.Runnable
            public void run() {
                if (MRAIDView.this.state != 0) {
                    if ((MRAIDView.this.state != 1 || MRAIDView.this.isInterstitial) && MRAIDView.this.state != 4) {
                        if (MRAIDView.this.state == 1 || MRAIDView.this.state == 2) {
                            MRAIDView.this.closeFromExpanded();
                        } else if (MRAIDView.this.state == 3) {
                            MRAIDView.this.closeFromResized();
                        }
                    }
                }
            }
        });
    }

    protected void createCalendarEvent(String eventJSON) {
        MRAIDLog.d(TAG + "-JS callback", "createCalendarEvent " + eventJSON);
        if (this.nativeFeatureListener != null) {
            this.nativeFeatureListener.mraidNativeFeatureCreateCalendarEvent(eventJSON);
        }
    }

    @TargetApi(11)
    protected void expand(String url) {
        String url2;
        MRAIDLog.d(TAG + "-JS callback", "expand " + (url != null ? url : "(1-part)"));
        if (!this.wasCancelled) {
            if (!this.isInterstitial || this.state == 0) {
                if ((this.isInterstitial || this.state == 1 || this.state == 3) && this.webView != null) {
                    if (TextUtils.isEmpty(url)) {
                        if (this.isInterstitial || this.state == 1) {
                            if (this.webView.getParent() != null) {
                                ((ViewGroup) this.webView.getParent()).removeView(this.webView);
                            } else {
                                removeView(this.webView);
                            }
                        } else if (this.state == 3) {
                            removeResizeView();
                        }
                        expandHelper(this.webView);
                        return;
                    }
                    if (useUrlDecode()) {
                        try {
                            url2 = URLDecoder.decode(url, "UTF-8");
                        } catch (UnsupportedEncodingException e) {
                            return;
                        }
                    } else {
                        url2 = decodeUrlMaybe(url);
                    }
                    if (!url2.startsWith("http://") && !url2.startsWith("https://")) {
                        url2 = this.baseUrl + url2;
                    }
                    final String finalUrl = url2;
                    new Thread(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.5
                        @Override // java.lang.Runnable
                        public void run() {
                            final String content = MRAIDView.this.getStringFromUrl(finalUrl);
                            if (!TextUtils.isEmpty(content) && MRAIDHtmlProcessor.processRawHtml(content) != null) {
                                ((Activity) MRAIDView.this.context).runOnUiThread(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.5.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (MRAIDView.this.state == 3) {
                                            MRAIDView.this.removeResizeView();
                                            MRAIDView mRAIDView = MRAIDView.this;
                                            WebView webView = MRAIDView.this.webView;
                                            if (webView != null) {
                                                mRAIDView.addView(webView);
                                            }
                                        }
                                        MRAIDView.this.webView.setWebChromeClient(null);
                                        MRAIDView.this.webView.setWebViewClient(null);
                                        MRAIDView.this.webViewPart2 = MRAIDView.this.createWebView();
                                        String content1 = MRAIDView.this.injectMraidJs(content);
                                        MRAIDView.this.webViewPart2.loadDataWithBaseURL(MRAIDView.this.baseUrl, content1, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
                                        MRAIDView.this.currentWebView = MRAIDView.this.webViewPart2;
                                        MRAIDView.this.isExpandingPart2 = true;
                                        MRAIDView.this.expandHelper(MRAIDView.this.currentWebView);
                                    }
                                });
                            } else {
                                MRAIDLog.e("Could not load part 2 expanded content for URL: " + finalUrl);
                            }
                        }
                    }, "2-part-content").start();
                }
            }
        }
    }

    private static String decodeUrlMaybe(String url) {
        try {
            new URI(url).toURL().toString();
            return url;
        } catch (Exception e) {
            Logger.debug("==1211==", "", (Throwable) e);
            try {
                Logger.debug("==1211==", "Original URL = %s", (Object) url);
                url = URLDecoder.decode(url, "UTF-8");
                Logger.debug("==1211==", "Decoded URL  = %s", (Object) url);
                return url;
            } catch (Exception e2) {
                return url;
            }
        }
    }

    protected void open(String url) {
        String url2;
        try {
            if (useUrlDecode()) {
                url2 = URLDecoder.decode(url, "UTF-8");
            } else {
                url2 = decodeUrlMaybe(url);
            }
            MRAIDLog.d(TAG + "-JS callback", "open " + url2);
            if (this.nativeFeatureListener != null) {
                if (url2.startsWith(MRAIDNativeFeature.SMS)) {
                    this.nativeFeatureListener.mraidNativeFeatureSendSms(url2);
                } else if (url2.startsWith(MRAIDNativeFeature.TEL)) {
                    this.nativeFeatureListener.mraidNativeFeatureCallTel(url2);
                } else {
                    this.nativeFeatureListener.mraidNativeFeatureOpenBrowser(url2);
                }
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    protected void playVideo(String url) {
        String url2;
        try {
            if (useUrlDecode()) {
                url2 = URLDecoder.decode(url, "UTF-8");
            } else {
                url2 = decodeUrlMaybe(url);
            }
            MRAIDLog.d(TAG + "-JS callback", "playVideo " + url2);
            if (this.nativeFeatureListener != null) {
                this.nativeFeatureListener.mraidNativeFeaturePlayVideo(url2);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    protected void resize() {
        MRAIDLog.d(TAG + "-JS callback", ab.br);
        if (this.listener != null) {
            boolean isResizeOK = this.listener.mraidViewResize(this, this.resizeProperties.width, this.resizeProperties.height, this.resizeProperties.offsetX, this.resizeProperties.offsetY);
            if (isResizeOK) {
                this.state = 3;
                if (this.resizedView == null) {
                    this.resizedView = new RelativeLayout(this.context);
                    removeAllViews();
                    RelativeLayout relativeLayout = this.resizedView;
                    WebView webView = this.webView;
                    if (webView != null) {
                        relativeLayout.addView(webView);
                    }
                    addCloseRegion(this.resizedView);
                    FrameLayout rootView = (FrameLayout) getRootView().findViewById(R.id.content);
                    RelativeLayout relativeLayout2 = this.resizedView;
                    if (relativeLayout2 != null) {
                        rootView.addView(relativeLayout2);
                    }
                }
                setCloseRegionPosition(this.resizedView);
                setResizedViewSize();
                setResizedViewPosition();
                this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.6
                    @Override // java.lang.Runnable
                    public void run() {
                        MRAIDView.this.fireStateChangeEvent();
                    }
                });
            }
        }
    }

    protected void setOrientationProperties(Map<String, String> properties) {
        boolean allowOrientationChange = Boolean.parseBoolean(properties.get(aa.c.bc));
        String forceOrientation = properties.get(aa.c.bd);
        MRAIDLog.d(TAG + "-JS callback", "setOrientationProperties " + allowOrientationChange + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + forceOrientation);
        if (this.orientationProperties.allowOrientationChange != allowOrientationChange || this.orientationProperties.forceOrientation != MRAIDOrientationProperties.forceOrientationFromString(forceOrientation)) {
            this.orientationProperties.allowOrientationChange = allowOrientationChange;
            this.orientationProperties.forceOrientation = MRAIDOrientationProperties.forceOrientationFromString(forceOrientation);
            if (this.isInterstitial || this.state == 2) {
                applyOrientationProperties();
            }
        }
    }

    protected void setResizeProperties(Map<String, String> properties) {
        int width = Integer.parseInt(properties.get("width"));
        int height = Integer.parseInt(properties.get("height"));
        int offsetX = Integer.parseInt(properties.get("offsetX"));
        int offsetY = Integer.parseInt(properties.get("offsetY"));
        String customClosePosition = properties.get("customClosePosition");
        boolean allowOffscreen = Boolean.parseBoolean(properties.get("allowOffscreen"));
        MRAIDLog.d(TAG + "-JS callback", "setResizeProperties " + width + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + height + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + offsetX + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + offsetY + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + customClosePosition + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + allowOffscreen);
        this.resizeProperties.width = width;
        this.resizeProperties.height = height;
        this.resizeProperties.offsetX = offsetX;
        this.resizeProperties.offsetY = offsetY;
        this.resizeProperties.customClosePosition = MRAIDResizeProperties.customClosePositionFromString(customClosePosition);
        this.resizeProperties.allowOffscreen = allowOffscreen;
    }

    protected void storePicture(String url) {
        String url2;
        try {
            if (useUrlDecode()) {
                url2 = URLDecoder.decode(url, "UTF-8");
            } else {
                url2 = decodeUrlMaybe(url);
            }
            MRAIDLog.d(TAG + "-JS callback", "storePicture " + url2);
            if (this.nativeFeatureListener != null) {
                this.nativeFeatureListener.mraidNativeFeatureStorePicture(url2);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    protected void useCustomClose(String useCustomCloseString) {
        MRAIDLog.d(TAG + "-JS callback", "useCustomClose " + useCustomCloseString);
        boolean useCustomClose = Boolean.parseBoolean(useCustomCloseString);
        if (this.useCustomClose != useCustomClose) {
            this.useCustomClose = useCustomClose;
            if (useCustomClose) {
                removeDefaultCloseButton();
            } else {
                showDefaultCloseButton();
            }
        }
    }

    private String unzipContent(InputStream inputStream) throws IOException {
        Logger.debug(TAG, "Unzipping content");
        GZIPInputStream gis = new GZIPInputStream(inputStream);
        try {
            return getStringFromInputStream(gis);
        } finally {
            gis.close();
        }
    }

    private String getStringFromInputStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            byte[] buffer = new byte[1024];
            while (true) {
                int len = inputStream.read(buffer);
                if (len > 0) {
                    baos.write(buffer, 0, len);
                } else {
                    return new String(baos.toByteArray(), "UTF-8");
                }
            }
        } finally {
            baos.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getStringFromUrl(String url) {
        return getStringFromUrl(url, 0, new HashSet());
    }

    private String getStringFromUrl(String url, int nRedirect, Set<String> urlsVisited) {
        String locationUrl;
        if (nRedirect > 10 || url == null || !urlsVisited.add(url)) {
            return null;
        }
        String url2 = url.replaceAll("\\{", "%7B").replaceAll("\\}", "%7D");
        if (url2.startsWith("file:///")) {
            return getStringFromFileUrl(url2);
        }
        String content = null;
        MyHttpResponse httpResponse = null;
        try {
            try {
                Logger.debug("==800==", "fetch url = %s", (Object) url2);
                Logger.debug("==800==", "fetch nRedirect = %s", (Object) Integer.valueOf(nRedirect));
                httpResponse = RESTClient.getResponse(url2, null, RESTClient.RequestType.GET, this.userAgent, new StringBuilder(), null, null);
                int responseCode = httpResponse.getResponseCode();
                Logger.debug("==800==", "responseCode = %s", (Object) Integer.valueOf(responseCode));
                if (responseCode >= 300 && responseCode < 400 && (locationUrl = httpResponse.getHeaderLocation()) != null) {
                    content = getStringFromUrl(locationUrl, nRedirect + 1, urlsVisited);
                    if (httpResponse != null) {
                        httpResponse.closeConnection();
                    }
                } else if (responseCode != 200) {
                    Logger.debug("==800==", "Response code != 200, returning");
                    content = null;
                    if (httpResponse != null) {
                        httpResponse.closeConnection();
                    }
                } else {
                    InputStream responseContentStream = httpResponse.getResponse();
                    if (responseContentStream == null) {
                        Logger.debug("==800==", "Response is null, returning");
                        content = null;
                        if (httpResponse != null) {
                            httpResponse.closeConnection();
                        }
                    } else {
                        try {
                            String contentEncoding = httpResponse.getHeaderContentEncoding();
                            content = (contentEncoding == null || !contentEncoding.equalsIgnoreCase(RESTClient.GZIP)) ? getStringFromInputStream(responseContentStream) : unzipContent(responseContentStream);
                            Logger.debug("==800==", "content = %s", (Object) content);
                            if (httpResponse != null) {
                                httpResponse.closeConnection();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            content = null;
                            if (httpResponse != null) {
                                httpResponse.closeConnection();
                            }
                        }
                    }
                }
                return content;
            } catch (Exception e2) {
                Logger.debug("==800==", "", (Throwable) e2);
                if (httpResponse == null) {
                    return content;
                }
                httpResponse.closeConnection();
                return content;
            }
        } catch (Throwable th) {
            if (httpResponse != null) {
                httpResponse.closeConnection();
            }
            throw th;
        }
    }

    private String getStringFromFileUrl(String fileURL) {
        StringBuffer mLine = new StringBuffer("");
        String[] urlElements = fileURL.split("/");
        if (urlElements[3].equals("android_asset")) {
            try {
                BufferedReader reader = new BufferedReader(new InputStreamReader(this.context.getAssets().open(urlElements[4])));
                String line = reader.readLine();
                mLine.append(line);
                while (line != null) {
                    line = reader.readLine();
                    mLine.append(line);
                }
                reader.close();
            } catch (IOException e) {
                MRAIDLog.e("Error fetching file: " + e.getMessage());
            }
            return mLine.toString();
        }
        MRAIDLog.e("Unknown location to fetch file content");
        return "";
    }

    public void showAsInterstitial() {
        expand(null);
    }

    private class MraidDialog extends Dialog {
        private FrameLayout fl;
        private boolean isAttached;
        private View pendingView;

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            this.isAttached = true;
            getWindow().setFlags(16777216, 16777216);
            setup();
            if (this.pendingView != null) {
                showView(this.pendingView);
            }
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            this.isAttached = false;
        }

        @Override // android.app.Dialog
        public void show() {
            getWindow().setFlags(8, 8);
            getWindow().getDecorView().setSystemUiVisibility(((Activity) MRAIDView.this.context).getWindow().getDecorView().getSystemUiVisibility());
            super.show();
            getWindow().clearFlags(8);
        }

        MraidDialog() {
            super(MRAIDView.this.context, R.style.Theme.Translucent.NoTitleBar.Fullscreen);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0093  */
        void setup() {
            if (this.fl == null) {
                RelativeLayout relativeLayout = new RelativeLayout(MRAIDView.this.context);
                relativeLayout.setBackgroundColor(MRAIDView.this.rootColour);
                this.fl = new FrameLayout(MRAIDView.this.context);
                this.fl.setBackgroundColor(DrawableConstants.TRANSPARENT_GRAY);
                RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(MRAIDView.this.w == 0 ? -1 : MRAIDView.this.w, MRAIDView.this.h == 0 ? -1 : MRAIDView.this.h);
                lp.addRule(13);
                this.fl.setLayoutParams(lp);
                FrameLayout frameLayout = this.fl;
                if (frameLayout != null) {
                    relativeLayout.addView(frameLayout);
                }
                if (MRAIDView.this.jsonResponse.ad.useBannerFingerPrinting) {
                    RelativeLayout barCodeContainer = new RelativeLayout(MRAIDView.this.context);
                    RelativeLayout.LayoutParams lp2 = new RelativeLayout.LayoutParams(-1, 2);
                    lp2.addRule(10);
                    barCodeContainer.setLayoutParams(lp2);
                    barCodeContainer.setBackgroundColor(-16777216);
                    View view = MRAIDView.this.barCodeLayout;
                    if (view != null) {
                        barCodeContainer.addView(view);
                        if (barCodeContainer != null) {
                            relativeLayout.addView(barCodeContainer);
                        }
                    } else {
                        relativeLayout.addView(barCodeContainer);
                    }
                }
                RelativeLayout relativeLayout2 = new RelativeLayout(MRAIDView.this.context);
                relativeLayout2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                ProgressBar pb = new ProgressBar(MRAIDView.this.context);
                RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
                params.addRule(13);
                pb.setLayoutParams(params);
                ImageButton cb = new ImageButton(MRAIDView.this.context);
                cb.setBackgroundColor(0);
                cb.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.MraidDialog.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        MRAIDView.this.cancelLoad();
                    }
                });
                int size = (int) TypedValue.applyDimension(1, 50.0f, MRAIDView.this.displayMetrics);
                RelativeLayout.LayoutParams params2 = new RelativeLayout.LayoutParams(size, size);
                params2.addRule(10);
                params2.addRule(11);
                cb.setLayoutParams(params2);
                Drawable closeButtonNormalDrawable = Assets.getDrawableFromBase64(MRAIDView.this.getResources(), Assets.new_close);
                Drawable closeButtonPressedDrawable = Assets.getDrawableFromBase64(MRAIDView.this.getResources(), Assets.new_close_pressed);
                StateListDrawable states = new StateListDrawable();
                states.addState(new int[]{-16842919}, closeButtonNormalDrawable);
                states.addState(new int[]{R.attr.state_pressed}, closeButtonPressedDrawable);
                cb.setImageDrawable(states);
                cb.setScaleType(ImageView.ScaleType.CENTER_CROP);
                if (pb != null) {
                    relativeLayout2.addView(pb);
                }
                if (!MRAIDView.this.isRewardedInterstitial && cb != null) {
                    relativeLayout2.addView(cb);
                }
                FrameLayout frameLayout2 = this.fl;
                if (relativeLayout2 != null) {
                    frameLayout2.addView(relativeLayout2);
                }
                setContentView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
                setCancelable(false);
                setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.MraidDialog.2
                    @Override // android.content.DialogInterface.OnKeyListener
                    public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                        return keyCode == 84 && event.getRepeatCount() == 0;
                    }
                });
            }
        }

        void showView(View v) {
            if (this.isAttached) {
                this.pendingView = null;
                this.fl.removeView(this.fl.getChildAt(0));
                FrameLayout frameLayout = this.fl;
                if (v != null) {
                    frameLayout.addView(v);
                    return;
                }
                return;
            }
            this.pendingView = v;
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            if (MRAIDView.this.expandedView != null) {
                if (MRAIDView.this.closeButtonEnabled) {
                    MRAIDView.this.close();
                    return;
                }
                return;
            }
            MRAIDView.this.cancelLoad();
        }
    }

    public void setWidth(int w) {
        this.w = w;
    }

    public void setHeight(int h) {
        this.h = h;
    }

    public void setRootColour(int rootColour) {
        this.rootColour = rootColour;
    }

    public void cancelLoad() {
        if (this.expandedView == null && this.dlgFrame != null) {
            try {
                this.wasCancelled = true;
                clearView();
                this.dlgFrame.dismiss();
                if (this.listener != null) {
                    this.listener.loadCancelled();
                }
            } catch (Exception e) {
            }
            this.dlgFrame = null;
        }
    }

    public boolean canShow() {
        return this.dlgFrame != null;
    }

    public void setupDlg() {
        this.dlgFrame = new MraidDialog();
        try {
            this.dlgFrame.show();
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void expandHelper(WebView webView) {
        if (!this.isInterstitial) {
            this.state = 2;
        }
        applyOrientationProperties();
        this.expandedView = new RelativeLayout(this.context);
        RelativeLayout relativeLayout = this.expandedView;
        if (webView != null) {
            relativeLayout.addView(webView);
        }
        addCloseRegion(this.expandedView);
        setCloseRegionPosition(this.expandedView);
        if (this.dlgFrame == null) {
            this.dlgFrame = new MraidDialog();
            try {
                this.dlgFrame.show();
            } catch (Exception e) {
            }
        }
        this.dlgFrame.showView(this.expandedView);
        this.isExpandingFromDefault = true;
        if (this.isInterstitial) {
            this.isLaidOut = true;
            this.state = 1;
            fireStateChangeEvent();
        }
    }

    private void setResizedViewSize() {
        MRAIDLog.d(TAG, "setResizedViewSize");
        int widthInDip = this.resizeProperties.width;
        int heightInDip = this.resizeProperties.height;
        Logger.debug(TAG, "setResizedViewSize %sx%s", Integer.valueOf(widthInDip), Integer.valueOf(heightInDip));
        int width = (int) TypedValue.applyDimension(1, widthInDip, this.displayMetrics);
        int height = (int) TypedValue.applyDimension(1, heightInDip, this.displayMetrics);
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(width, height);
        this.resizedView.setLayoutParams(params);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResizedViewPosition() {
        MRAIDLog.d(TAG, "setResizedViewPosition");
        if (this.resizedView != null) {
            int widthInDip = this.resizeProperties.width;
            int heightInDip = this.resizeProperties.height;
            int offsetXInDip = this.resizeProperties.offsetX;
            int offsetYInDip = this.resizeProperties.offsetY;
            int width = (int) TypedValue.applyDimension(1, widthInDip, this.displayMetrics);
            int height = (int) TypedValue.applyDimension(1, heightInDip, this.displayMetrics);
            int offsetX = (int) TypedValue.applyDimension(1, offsetXInDip, this.displayMetrics);
            int offsetY = (int) TypedValue.applyDimension(1, offsetYInDip, this.displayMetrics);
            int x = this.defaultPosition.left + offsetX;
            int y = this.defaultPosition.top + offsetY;
            FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) this.resizedView.getLayoutParams();
            params.leftMargin = x;
            params.topMargin = y;
            this.resizedView.setLayoutParams(params);
            if (x != this.currentPosition.left || y != this.currentPosition.top || width != this.currentPosition.width() || height != this.currentPosition.height()) {
                this.currentPosition.left = x;
                this.currentPosition.top = y;
                this.currentPosition.right = x + width;
                this.currentPosition.bottom = y + height;
                setCurrentPosition();
            }
        }
    }

    public void enableDelayedClosing() {
        this.delayClosing = true;
    }

    public boolean delayedClosingEnabled() {
        return this.delayClosing;
    }

    public void runDelayedClosingRoutine() {
        this.handler.post(this.delayedClosingRoutine);
    }

    /* JADX INFO: renamed from: o7.org.nexage.sourcekit.mraid.MRAIDView$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class C1C {
        boolean closeEventAlreadyRan = false;

        C1C() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeFromExpanded() {
        final C1C c = new C1C();
        if (this.state == 1 && this.isInterstitial) {
            this.state = 4;
            clearView();
            this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.7
                @Override // java.lang.Runnable
                public void run() {
                    c.closeEventAlreadyRan = true;
                    MRAIDView.this.fireStateChangeEvent();
                    if (MRAIDView.this.listener != null) {
                        MRAIDView.this.listener.mraidViewClose(MRAIDView.this);
                    }
                }
            });
        } else if (this.state == 2 || this.state == 3) {
            this.state = 1;
        }
        this.isClosing = true;
        this.delayedClosingRoutine = new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.8
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug("==1610==", "Running delayedClosingRoutine");
                MRAIDView.this.expandedView.removeAllViews();
                if (MRAIDView.this.dlgFrame == null) {
                    FrameLayout rootView = (FrameLayout) ((Activity) MRAIDView.this.context).findViewById(R.id.content);
                    rootView.removeView(MRAIDView.this.expandedView);
                }
                MRAIDView.this.expandedView = null;
                MRAIDView.this.closeRegion = null;
                if (MRAIDView.this.dlgFrame != null) {
                    try {
                        MRAIDView.this.dlgFrame.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    MRAIDView.this.dlgFrame = null;
                }
                MRAIDView.this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MRAIDView.this.restoreOriginalOrientation();
                        MRAIDView.this.restoreOriginalScreenState();
                    }
                });
                if (MRAIDView.this.webViewPart2 == null) {
                    if (MRAIDView.this.webView != null) {
                        MRAIDView mRAIDView = MRAIDView.this;
                        WebView webView = MRAIDView.this.webView;
                        if (webView != null) {
                            mRAIDView.addView(webView);
                        }
                    }
                } else {
                    MRAIDView.this.webViewPart2.setWebChromeClient(null);
                    MRAIDView.this.webViewPart2.setWebViewClient(null);
                    MRAIDView.this.webViewPart2.destroy();
                    if (MRAIDView.this.webViewData.get(MRAIDView.this.webViewPart2) != null) {
                        MRAIDView.this.webViewData.remove(MRAIDView.this.webViewPart2);
                    }
                    MRAIDView.this.webViewPart2 = null;
                    MRAIDView.this.webView.setWebChromeClient(MRAIDView.this.mraidWebChromeClient);
                    MRAIDView.this.webView.setWebViewClient(MRAIDView.this.mraidWebViewClient);
                    MRAIDView.this.currentWebView = MRAIDView.this.webView;
                }
                MRAIDView.this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.8.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!c.closeEventAlreadyRan) {
                            MRAIDView.this.fireStateChangeEvent();
                            if (MRAIDView.this.listener != null) {
                                MRAIDView.this.listener.mraidViewClose(MRAIDView.this);
                            }
                        }
                    }
                });
            }
        };
        if (!this.delayClosing) {
            this.delayedClosingRoutine.run();
            this.delayedClosingRoutine = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeFromResized() {
        this.state = 1;
        this.isClosing = true;
        removeResizeView();
        WebView webView = this.webView;
        if (webView != null) {
            addView(webView);
        }
        this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.9
            @Override // java.lang.Runnable
            public void run() {
                MRAIDView.this.fireStateChangeEvent();
                if (MRAIDView.this.listener != null) {
                    MRAIDView.this.listener.mraidViewClose(MRAIDView.this);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeResizeView() {
        this.resizedView.removeAllViews();
        FrameLayout rootView = (FrameLayout) ((Activity) this.context).findViewById(R.id.content);
        rootView.removeView(this.resizedView);
        this.resizedView = null;
        this.closeRegion = null;
    }

    @TargetApi(11)
    private void forceFullScreen() {
        ActionBar actionBar;
        MRAIDLog.d(TAG, "forceFullScreen");
        Activity activity = (Activity) this.context;
        int flags = activity.getWindow().getAttributes().flags;
        this.isFullScreen = (flags & 1024) != 0;
        this.isForceNotFullScreen = (flags & 2048) != 0;
        this.origTitleBarVisibility = -9;
        boolean hasActionBar = false;
        if (Build.VERSION.SDK_INT >= 11 && (actionBar = activity.getActionBar()) != null) {
            hasActionBar = true;
            this.isActionBarShowing = actionBar.isShowing();
            actionBar.hide();
        }
        if (!hasActionBar) {
            this.titleBar = null;
            try {
                this.titleBar = (View) activity.findViewById(R.id.title).getParent();
            } catch (NullPointerException e) {
            }
            if (this.titleBar != null) {
                this.origTitleBarVisibility = this.titleBar.getVisibility();
                this.titleBar.setVisibility(8);
            }
        }
        MRAIDLog.d(TAG, "isFullScreen " + this.isFullScreen);
        MRAIDLog.d(TAG, "isForceNotFullScreen " + this.isForceNotFullScreen);
        MRAIDLog.d(TAG, "isActionBarShowing " + this.isActionBarShowing);
        MRAIDLog.d(TAG, "origTitleBarVisibility " + getVisibilityString(this.origTitleBarVisibility));
        ((Activity) this.context).getWindow().addFlags(1024);
        ((Activity) this.context).getWindow().clearFlags(2048);
        this.isForcingFullScreen = this.isFullScreen ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(11)
    public void restoreOriginalScreenState() {
        Activity activity = (Activity) this.context;
        if (!this.isFullScreen) {
            activity.getWindow().clearFlags(1024);
        }
        if (this.isForceNotFullScreen) {
            activity.getWindow().addFlags(2048);
        }
        if (Build.VERSION.SDK_INT >= 11 && this.isActionBarShowing) {
            ActionBar actionBar = activity.getActionBar();
            actionBar.show();
        } else if (this.titleBar != null) {
            this.titleBar.setVisibility(this.origTitleBarVisibility);
        }
    }

    private static String getVisibilityString(int visibility) {
        switch (visibility) {
            case 0:
                return "VISIBLE";
            case 4:
                return "INVISIBLE";
            case 8:
                return "GONE";
            default:
                return "UNKNOWN";
        }
    }

    private void addCloseRegion(View view) {
        this.closeRegion = new ImageButton(this.context);
        this.closeRegion.setBackgroundColor(0);
        this.closeRegion.setOnClickListener(new View.OnClickListener() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                MRAIDView.this.close();
            }
        });
        if (view == this.expandedView && !this.useCustomClose) {
            if (this.isRewardedInterstitial) {
                Logger.debug("==800==", "showCloseDelayed time = %s", (Object) Integer.valueOf(this.showCloseDelayed));
                removeDefaultCloseButton();
                this.handler.postDelayed(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.11
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MRAIDView.this.closeRegion != null) {
                            Logger.debug("==800==", "showDefaultCloseButton();");
                            MRAIDView.this.showDefaultCloseButton();
                        }
                    }
                }, this.showCloseDelayed * 1000);
            } else {
                showDefaultCloseButton();
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        ImageButton imageButton = this.closeRegion;
        if (imageButton != null) {
            viewGroup.addView(imageButton);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDefaultCloseButton() {
        this.closeButtonEnabled = true;
        if (this.closeRegion != null) {
            this.closeRegion.setVisibility(0);
            Drawable closeButtonNormalDrawable = Assets.getDrawableFromBase64(getResources(), Assets.new_close);
            Drawable closeButtonPressedDrawable = Assets.getDrawableFromBase64(getResources(), Assets.new_close_pressed);
            StateListDrawable states = new StateListDrawable();
            states.addState(new int[]{-16842919}, closeButtonNormalDrawable);
            states.addState(new int[]{R.attr.state_pressed}, closeButtonPressedDrawable);
            this.closeRegion.setImageDrawable(states);
            this.closeRegion.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }

    private void removeDefaultCloseButton() {
        this.closeButtonEnabled = false;
        if (this.closeRegion != null) {
            this.closeRegion.setVisibility(8);
        }
    }

    private void setCloseRegionPosition(View view) {
        int size = (int) TypedValue.applyDimension(1, 50.0f, this.displayMetrics);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(size, size);
        if (view == this.expandedView) {
            params.addRule(10);
            params.addRule(11);
        } else if (view == this.resizedView) {
            switch (this.resizeProperties.customClosePosition) {
                case 0:
                case 4:
                    params.addRule(9);
                    break;
                case 1:
                case 3:
                case 5:
                    params.addRule(14);
                    break;
                case 2:
                case 6:
                    params.addRule(11);
                    break;
            }
            switch (this.resizeProperties.customClosePosition) {
                case 0:
                case 1:
                case 2:
                    params.addRule(10);
                    break;
                case 3:
                    params.addRule(15);
                    break;
                case 4:
                case 5:
                case 6:
                    params.addRule(12);
                    break;
            }
        }
        this.closeRegion.setLayoutParams(params);
    }

    private void evalJS(final Runnable r, final WebView wv) {
        this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.12
            @Override // java.lang.Runnable
            public void run() {
                if (MRAIDView.this.webViewData.get(wv) != null) {
                    if (!((WebViewData) MRAIDView.this.webViewData.get(wv)).mraidLoaded) {
                        ((WebViewData) MRAIDView.this.webViewData.get(wv)).jsEvalQ.offer(r);
                    } else {
                        r.run();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mraidLoaded(final WebView wv) {
        this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.13
            @Override // java.lang.Runnable
            public void run() {
                if (MRAIDView.this.webViewData.get(wv) != null) {
                    ((WebViewData) MRAIDView.this.webViewData.get(wv)).mraidLoaded = true;
                    while (!((WebViewData) MRAIDView.this.webViewData.get(wv)).jsEvalQ.isEmpty()) {
                        ((WebViewData) MRAIDView.this.webViewData.get(wv)).jsEvalQ.poll().run();
                    }
                }
            }
        });
    }

    private void registerPageFinishedHook(Runnable r) {
        synchronized (this.pageFinishedHooks) {
            this.pageFinishedHooks.offer(r);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runPageFinishedHook() {
        synchronized (this.pageFinishedHooks) {
            if (!this.pageFinishedHooks.isEmpty()) {
                this.pageFinishedHooks.poll().run();
            }
        }
    }

    private void injectMraidJs(WebView wv) {
        if (TextUtils.isEmpty(this.mraidJs)) {
            byte[] mraidjsBytes = Base64.decode(Assets.mraidJS, 0);
            this.mraidJs = new String(mraidjsBytes).replaceAll("(?m)^\\s+", "").replaceAll("(?m)^//.*?$", "");
        }
        MRAIDLog.d(TAG, "injectMraidJs ok " + this.mraidJs.length());
        wv.loadUrl("javascript:" + this.mraidJs);
    }

    @SuppressLint({"NewApi"})
    void injectJavaScript(String js) {
        injectJavaScript(this.currentWebView, js);
    }

    @SuppressLint({"NewApi"})
    private void injectJavaScript(final WebView webView, final String js) {
        if (!TextUtils.isEmpty(js)) {
            evalJS(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.14
                @Override // java.lang.Runnable
                public void run() {
                    webView.loadUrl("javascript:" + js);
                }
            }, webView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireReadyEvent() {
        MRAIDLog.d(TAG, "fireReadyEvent");
        injectJavaScript("mraid.fireReadyEvent();");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"DefaultLocale"})
    public void fireStateChangeEvent() {
        MRAIDLog.d(TAG, "fireStateChangeEvent");
        String[] stateArray = {aa.e.bi, "default", "expanded", "resized", aa.e.bk};
        injectJavaScript("mraid.fireStateChangeEvent('" + stateArray[this.state] + "');");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireViewableChangeEvent() {
        MRAIDLog.d(TAG, "fireViewableChangeEvent");
        injectJavaScript("mraid.fireViewableChangeEvent(" + this.isViewable + ");");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireViewableChangeEvent(WebView wv) {
        MRAIDLog.d(TAG, "fireViewableChangeEvent");
        injectJavaScript(wv, "mraid.fireViewableChangeEvent(" + this.isViewable + ");");
    }

    private int px2dip(int pixels) {
        return (pixels * GridNativeAdView.MIN_CELL_SIZE_IN_DP) / this.displayMetrics.densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentPosition() {
        int x = this.currentPosition.left;
        int y = this.currentPosition.top;
        int width = this.currentPosition.width();
        int height = this.currentPosition.height();
        MRAIDLog.d(TAG, "setCurrentPosition [" + x + "," + y + "] (" + width + "x" + height + ")");
        injectJavaScript("mraid.setCurrentPosition(" + px2dip(x) + "," + px2dip(y) + "," + px2dip(width) + "," + px2dip(height) + ");");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultPosition() {
        int x = this.defaultPosition.left;
        int y = this.defaultPosition.top;
        int width = this.defaultPosition.width();
        int height = this.defaultPosition.height();
        MRAIDLog.d(TAG, "setDefaultPosition [" + x + "," + y + "] (" + width + "x" + height + ")");
        injectJavaScript("mraid.setDefaultPosition(" + px2dip(x) + "," + px2dip(y) + "," + px2dip(width) + "," + px2dip(height) + ");");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaxSize() {
        MRAIDLog.d(TAG, "setMaxSize");
        int width = this.maxSize.width;
        int height = this.maxSize.height;
        MRAIDLog.d(TAG, "setMaxSize " + width + "x" + height);
        injectJavaScript("mraid.setMaxSize(" + px2dip(width) + "," + px2dip(height) + ");");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenSize() {
        MRAIDLog.d(TAG, "setScreenSize");
        int width = this.screenSize.width;
        int height = this.screenSize.height;
        MRAIDLog.d(TAG, "setScreenSize " + width + "x" + height);
        injectJavaScript("mraid.setScreenSize(" + px2dip(width) + "," + px2dip(height) + ");");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSupportedServices() {
        MRAIDLog.d(TAG, "setSupportedServices");
        injectJavaScript("mraid.setSupports(mraid.SUPPORTED_FEATURES.CALENDAR, " + this.nativeFeatureManager.isCalendarSupported() + ");");
        injectJavaScript("mraid.setSupports(mraid.SUPPORTED_FEATURES.INLINEVIDEO, " + this.nativeFeatureManager.isInlineVideoSupported() + ");");
        injectJavaScript("mraid.setSupports(mraid.SUPPORTED_FEATURES.SMS, " + this.nativeFeatureManager.isSmsSupported() + ");");
        injectJavaScript("mraid.setSupports(mraid.SUPPORTED_FEATURES.STOREPICTURE, " + this.nativeFeatureManager.isStorePictureSupported() + ");");
        injectJavaScript("mraid.setSupports(mraid.SUPPORTED_FEATURES.TEL, " + this.nativeFeatureManager.isTelSupported() + ");");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(11)
    public void pauseWebView(WebView webView) {
        MRAIDLog.d(TAG, "pauseWebView " + webView.toString());
        if (Build.VERSION.SDK_INT >= 11) {
            webView.onPause();
        } else {
            webView.loadUrl("about:blank");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(11)
    public void resumeWebView(WebView webView) {
        MRAIDLog.d(TAG, "resumeWebView " + webView.toString());
        if (Build.VERSION.SDK_INT >= 11) {
            webView.onResume();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class MRAIDWebChromeClient extends WebChromeClient {
        private MRAIDWebChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage cm) {
            if (cm == null || cm.message() == null) {
                return false;
            }
            if (cm.message().contains("Uncaught ReferenceError")) {
            }
            MRAIDLog.i("JS console", cm.message() + (cm.sourceId() == null ? "" : " at " + cm.sourceId()) + ":" + cm.lineNumber());
            MRAIDLog.i("instance = " + MRAIDView.this);
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView view, String url, String message, JsResult result) {
            MRAIDLog.d("JS confirm", message);
            return handlePopups(result);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, JsPromptResult result) {
            MRAIDLog.d("JS prompt", message);
            return handlePopups(result);
        }

        private boolean handlePopups(JsResult result) {
            result.cancel();
            return true;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class MRAIDWebViewClient extends WebViewClient {
        private MRAIDWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap bmp) {
            Logger.debug("==800==", "onPageStarted = %s", (Object) url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            MRAIDLog.d(MRAIDView.TAG, "onPageFinished: " + url);
            super.onPageFinished(view, url);
            MRAIDView.this.runPageFinishedHook();
            MRAIDView.this.mraidLoaded(view);
            if (!MRAIDView.this.wasCancelled) {
                if (MRAIDView.this.state == 0) {
                    MRAIDView.this.isPageFinished = true;
                    MRAIDView.this.injectJavaScript("mraid.setPlacementType('" + (MRAIDView.this.isInterstitial ? "interstitial" : "inline") + "');");
                    MRAIDView.this.setSupportedServices();
                    if (MRAIDView.this.isLaidOut) {
                        MRAIDView.this.setScreenSize();
                        MRAIDView.this.setMaxSize();
                        MRAIDView.this.setCurrentPosition();
                        MRAIDView.this.setDefaultPosition();
                        if (!MRAIDView.this.isInterstitial) {
                            MRAIDView.this.state = 1;
                            MRAIDView.this.fireStateChangeEvent();
                            MRAIDView.this.fireReadyEvent();
                            if (MRAIDView.this.isViewable) {
                                MRAIDView.this.fireViewableChangeEvent();
                            }
                        } else {
                            MRAIDView.this.showAsInterstitial();
                        }
                    }
                    if (MRAIDView.this.listener != null) {
                        MRAIDView.this.listener.mraidViewLoaded(MRAIDView.this, url);
                    }
                }
                if (MRAIDView.this.isExpandingPart2) {
                    MRAIDView.this.isExpandingPart2 = false;
                    MRAIDView.this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.MRAIDWebViewClient.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MRAIDView.this.injectJavaScript("mraid.setPlacementType('" + (MRAIDView.this.isInterstitial ? "interstitial" : "inline") + "');");
                            MRAIDView.this.setSupportedServices();
                            MRAIDView.this.setScreenSize();
                            MRAIDView.this.setDefaultPosition();
                            MRAIDLog.d(MRAIDView.TAG, "calling fireStateChangeEvent 2");
                            MRAIDView.this.fireStateChangeEvent();
                            MRAIDView.this.fireReadyEvent();
                            if (MRAIDView.this.isViewable) {
                                MRAIDView.this.fireViewableChangeEvent();
                            }
                        }
                    });
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            MRAIDLog.d(MRAIDView.TAG, "onReceivedError: " + description);
            super.onReceivedError(view, errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            MRAIDLog.d(MRAIDView.TAG, "shouldOverrideUrlLoading: " + url);
            if (url.startsWith("mraid://")) {
                MRAIDView.this.parseCommandUrl(url);
            } else {
                MRAIDView.this.open(url);
            }
            return true;
        }

        private boolean fixBackButton() {
            return Build.VERSION.SDK_INT < 19 && MRAIDView.this.jsonResponse.ad.fixS2SBackButton43;
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            MRAIDLog.d(MRAIDView.TAG, "onLoadResource: " + url);
            if (fixBackButton() && url.startsWith("mraid://")) {
                MRAIDView.this.parseCommandUrl(url);
            }
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        MRAIDLog.d(TAG, "onConfigurationChanged " + (newConfig.orientation == 1 ? "portrait" : "landscape"));
        ((Activity) this.context).getWindowManager().getDefaultDisplay().getMetrics(this.displayMetrics);
    }

    private void setViewable(int visibility) {
        boolean isCurrentlyViewable = visibility == 0;
        if (isCurrentlyViewable != this.isViewable) {
            this.isViewable = isCurrentlyViewable;
            if (this.isPageFinished && this.isLaidOut) {
                fireViewableChangeEvent();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        MRAIDLog.w(TAG, "onLayout (" + this.state + ") " + changed + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + left + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + top + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + right + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + bottom);
        if (this.isForcingFullScreen) {
            MRAIDLog.d(TAG, "onLayout ignored");
            return;
        }
        if (this.state == 2 || this.state == 3) {
            calculateScreenSize();
            calculateMaxSize();
        }
        if (this.isClosing) {
            this.isClosing = false;
            this.currentPosition = new Rect(this.defaultPosition);
            setCurrentPosition();
        } else {
            calculatePosition(false);
        }
        if (this.state == 3 && changed) {
            this.handler.post(new Runnable() { // from class: o7.org.nexage.sourcekit.mraid.MRAIDView.15
                @Override // java.lang.Runnable
                public void run() {
                    MRAIDView.this.setResizedViewPosition();
                }
            });
        }
        this.isLaidOut = true;
        if (this.state == 0 && this.isPageFinished && !this.isInterstitial) {
            this.state = 1;
            fireStateChangeEvent();
            fireReadyEvent();
            if (this.isViewable) {
                fireViewableChangeEvent();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLayoutWebView(WebView wv, boolean changed, int left, int top, int right, int bottom) {
        boolean isCurrent = wv == this.currentWebView;
        MRAIDLog.w(TAG, "onLayoutWebView " + (wv == this.webView ? "1 " : "2 ") + isCurrent + " (" + this.state + ") " + changed + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + left + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + top + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + right + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + bottom);
        if (!isCurrent) {
            MRAIDLog.d(TAG, "onLayoutWebView ignored, not current");
            return;
        }
        if (this.isForcingFullScreen) {
            MRAIDLog.d(TAG, "onLayoutWebView ignored, isForcingFullScreen");
            this.isForcingFullScreen = false;
            return;
        }
        if (this.state == 0 || this.state == 1) {
            calculateScreenSize();
            calculateMaxSize();
        }
        if (!this.isClosing) {
            calculatePosition(true);
            if (this.isInterstitial && !this.defaultPosition.equals(this.currentPosition)) {
                this.defaultPosition = new Rect(this.currentPosition);
                setDefaultPosition();
            }
        }
        if (this.isExpandingFromDefault) {
            this.isExpandingFromDefault = false;
            if (this.isInterstitial) {
                this.state = 1;
                this.isLaidOut = true;
            }
            if (!this.isExpandingPart2) {
                MRAIDLog.d(TAG, "calling fireStateChangeEvent 1");
                fireStateChangeEvent();
            }
            if (this.isInterstitial) {
                fireReadyEvent();
                if (this.isViewable) {
                    fireViewableChangeEvent();
                }
            }
            if (this.listener != null) {
                this.listener.mraidViewExpand(this);
            }
        }
    }

    private void calculateScreenSize() {
        int orientation = getResources().getConfiguration().orientation;
        boolean isPortrait = orientation == 1;
        MRAIDLog.d(TAG, "calculateScreenSize orientation " + (isPortrait ? "portrait" : "landscape"));
        int width = this.displayMetrics.widthPixels;
        int height = this.displayMetrics.heightPixels;
        MRAIDLog.d(TAG, "calculateScreenSize screen size " + width + "x" + height);
        if (width != this.screenSize.width || height != this.screenSize.height) {
            this.screenSize.width = width;
            this.screenSize.height = height;
            if (this.isPageFinished) {
                setScreenSize();
            }
        }
    }

    private void calculateMaxSize() {
        Rect frame = new Rect();
        Window window = ((Activity) this.context).getWindow();
        window.getDecorView().getWindowVisibleDisplayFrame(frame);
        MRAIDLog.d(TAG, "calculateMaxSize frame [" + frame.left + "," + frame.top + "][" + frame.right + "," + frame.bottom + "] (" + frame.width() + "x" + frame.height() + ")");
        int statusHeight = frame.top;
        this.contentViewTop = window.findViewById(R.id.content).getTop();
        int titleHeight = this.contentViewTop - statusHeight;
        MRAIDLog.d(TAG, "calculateMaxSize statusHeight " + statusHeight);
        MRAIDLog.d(TAG, "calculateMaxSize titleHeight " + titleHeight);
        MRAIDLog.d(TAG, "calculateMaxSize contentViewTop " + this.contentViewTop);
        int width = frame.width();
        int height = this.screenSize.height - this.contentViewTop;
        MRAIDLog.d(TAG, "calculateMaxSize max size " + width + "x" + height);
        if (width != this.maxSize.width || height != this.maxSize.height) {
            this.maxSize.width = width;
            this.maxSize.height = height;
            if (this.isPageFinished) {
                setMaxSize();
            }
        }
    }

    private void calculatePosition(boolean isCurrentWebView) {
        int[] location = new int[2];
        View view = isCurrentWebView ? this.currentWebView : this;
        String name = isCurrentWebView ? "current" : "default";
        view.getLocationOnScreen(location);
        int x = location[0];
        int y = location[1];
        MRAIDLog.d(TAG, "calculatePosition " + name + " locationOnScreen [" + x + "," + y + Constants.RequestParameters.RIGHT_BRACKETS);
        MRAIDLog.d(TAG, "calculatePosition " + name + " contentViewTop " + this.contentViewTop);
        int y2 = y - this.contentViewTop;
        int width = view.getWidth();
        int height = view.getHeight();
        MRAIDLog.d(TAG, "calculatePosition " + name + " position [" + x + "," + y2 + "] (" + width + "x" + height + ")");
        Rect position = isCurrentWebView ? this.currentPosition : this.defaultPosition;
        if (x != position.left || y2 != position.top || width != position.width() || height != position.height()) {
            if (isCurrentWebView) {
                this.currentPosition = new Rect(x, y2, x + width, y2 + height);
            } else {
                this.defaultPosition = new Rect(x, y2, x + width, y2 + height);
            }
            if (this.isPageFinished) {
                if (isCurrentWebView) {
                    setCurrentPosition();
                } else {
                    setDefaultPosition();
                }
            }
        }
    }

    private static String getOrientationString(int orientation) {
        switch (orientation) {
            case -1:
                return "UNSPECIFIED";
            case 0:
                return "LANDSCAPE";
            case 1:
                return "PORTRAIT";
            default:
                return "UNKNOWN";
        }
    }

    private void applyOrientationProperties() {
        int orientation;
        MRAIDLog.d(TAG, "applyOrientationProperties " + this.orientationProperties.allowOrientationChange + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.orientationProperties.forceOrientationString());
        Activity activity = (Activity) this.context;
        int currentOrientation = getResources().getConfiguration().orientation;
        boolean isCurrentPortrait = currentOrientation == 1;
        MRAIDLog.d(TAG, "currentOrientation " + (isCurrentPortrait ? "portrait" : "landscape"));
        int i = this.originalRequestedOrientation;
        if (this.orientationProperties.forceOrientation == 0) {
            orientation = 1;
        } else if (this.orientationProperties.forceOrientation == 1) {
            orientation = 0;
        } else if (this.orientationProperties.allowOrientationChange) {
            orientation = -1;
        } else {
            orientation = isCurrentPortrait ? 1 : 0;
        }
        if (this.jsonResponse.ad.allowS2SOrientationChange) {
            activity.setRequestedOrientation(orientation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreOriginalOrientation() {
        MRAIDLog.d(TAG, "restoreOriginalOrientation");
        Activity activity = (Activity) this.context;
        int currentRequestedOrientation = activity.getRequestedOrientation();
        if (currentRequestedOrientation != this.originalRequestedOrientation && this.jsonResponse.ad.allowS2SOrientationChange) {
            activity.setRequestedOrientation(this.originalRequestedOrientation);
        }
    }

    public WebView getCurrentWebView() {
        return this.currentWebView;
    }

    private void setup() {
        try {
            this.jsonResponse = (JSONResponse) Util.JSONToObj(this.context, GridManager.FILE_JSON_RESPONSE, JSONResponse.class);
            if (this.isInDebugMode) {
                this.jsonResponse.ad.useBannerFingerPrinting = true;
            }
        } catch (Exception e) {
            this.jsonResponse = new JSONResponse();
        }
    }

    public void setBarCodeLayout(LinearLayout barCodeLayout) {
        this.barCodeLayout = barCodeLayout;
    }

    public void setInDebugMode(boolean inDebugMode) {
        this.isInDebugMode = inDebugMode;
    }

    private boolean useUrlDecode() {
        return this.jsonResponse.ad.s2sConfig.s2sUseUrlDecode;
    }
}
