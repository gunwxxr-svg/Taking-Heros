package com.mopub.mraid;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mopub.common.AdReport;
import com.mopub.common.CloseableLayout;
import com.mopub.common.Constants;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.mopub.mobileads.BaseWebView;
import com.mopub.mobileads.ViewGestureDetector;
import com.mopub.network.Networking;
import com.my.target.aa;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.UserDataEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubCameraBridge;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import com.safedk.android.utils.Logger;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MraidBridge {
    private final AdReport mAdReport;
    private boolean mHasLoaded;
    private boolean mIsClicked;

    @Nullable
    private MraidBridgeListener mMraidBridgeListener;

    @NonNull
    private final MraidNativeCommandHandler mMraidNativeCommandHandler;

    @Nullable
    private MraidWebView mMraidWebView;
    private final WebViewClient mMraidWebViewClient;

    @NonNull
    private final PlacementType mPlacementType;

    public interface MraidBridgeListener {
        void onClose();

        boolean onConsoleMessage(@NonNull ConsoleMessage consoleMessage);

        void onExpand(URI uri, boolean z) throws MraidCommandException;

        boolean onJsAlert(@NonNull String str, @NonNull JsResult jsResult);

        void onOpen(URI uri);

        void onPageFailedToLoad();

        void onPageLoaded();

        void onPlayVideo(URI uri);

        void onResize(int i, int i2, int i3, int i4, @NonNull CloseableLayout.ClosePosition closePosition, boolean z) throws MraidCommandException;

        void onSetOrientationProperties(boolean z, MraidOrientation mraidOrientation) throws MraidCommandException;

        void onUseCustomClose(boolean z);

        void onVisibilityChanged(boolean z);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.mopub");
        MoPubCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    MraidBridge(@Nullable AdReport adReport, @NonNull PlacementType placementType) {
        this(adReport, placementType, new MraidNativeCommandHandler());
    }

    @VisibleForTesting
    MraidBridge(@Nullable AdReport adReport, @NonNull PlacementType placementType, @NonNull MraidNativeCommandHandler mraidNativeCommandHandler) {
        this.mMraidWebViewClient = new MraidWebViewClient() { // from class: com.mopub.mraid.MraidBridge.5
            @Override // com.mopub.mraid.MraidWebViewClient, android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded("com.mopub", view, url);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(@NonNull WebView view, @NonNull String url) {
                Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidBridge$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                MoPubNetworkBridge.webViewOnPageFinished(view, url);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidBridge$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_MraidBridge$5_onPageFinished_9fd91100b099a4989381cee89b1d4a0e(view, url);
                startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidBridge$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // com.mopub.mraid.MraidWebViewClient, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse("com.mopub", url, super.shouldInterceptRequest(view, url));
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(@NonNull WebView view, @NonNull String url) {
                return MraidBridge.this.handleShouldOverrideUrl(url);
            }

            public void safedk_MraidBridge$5_onPageFinished_9fd91100b099a4989381cee89b1d4a0e(WebView p0, String p1) {
                MraidBridge.this.handlePageFinished();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(@NonNull WebView view, int errorCode, @NonNull String description, @NonNull String failingUrl) {
                MoPubLog.d("Error: " + description);
                super.onReceivedError(view, errorCode, description, failingUrl);
            }
        };
        this.mAdReport = adReport;
        this.mPlacementType = placementType;
        this.mMraidNativeCommandHandler = mraidNativeCommandHandler;
    }

    void setMraidBridgeListener(@Nullable MraidBridgeListener listener) {
        this.mMraidBridgeListener = listener;
    }

    void attachView(@NonNull MraidWebView mraidWebView) {
        this.mMraidWebView = mraidWebView;
        this.mMraidWebView.getSettings().setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT >= 17 && this.mPlacementType == PlacementType.INTERSTITIAL) {
            mraidWebView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        this.mMraidWebView.setScrollContainer(false);
        this.mMraidWebView.setVerticalScrollBarEnabled(false);
        this.mMraidWebView.setHorizontalScrollBarEnabled(false);
        this.mMraidWebView.setBackgroundColor(-16777216);
        this.mMraidWebView.setWebViewClient(this.mMraidWebViewClient);
        this.mMraidWebView.setWebChromeClient(new WebChromeClient() { // from class: com.mopub.mraid.MraidBridge.1
            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                return MraidBridge.this.mMraidBridgeListener != null ? MraidBridge.this.mMraidBridgeListener.onJsAlert(message, result) : super.onJsAlert(view, url, message, result);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(@NonNull ConsoleMessage consoleMessage) {
                return MraidBridge.this.mMraidBridgeListener != null ? MraidBridge.this.mMraidBridgeListener.onConsoleMessage(consoleMessage) : super.onConsoleMessage(consoleMessage);
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
                super.onShowCustomView(view, callback);
            }
        });
        final ViewGestureDetector gestureDetector = new ViewGestureDetector(this.mMraidWebView.getContext(), this.mMraidWebView, this.mAdReport);
        gestureDetector.setUserClickListener(new ViewGestureDetector.UserClickListener() { // from class: com.mopub.mraid.MraidBridge.2
            @Override // com.mopub.mobileads.ViewGestureDetector.UserClickListener
            public void onUserClick() {
                MraidBridge.this.mIsClicked = true;
            }

            @Override // com.mopub.mobileads.ViewGestureDetector.UserClickListener
            public void onResetUserClick() {
                MraidBridge.this.mIsClicked = false;
            }

            @Override // com.mopub.mobileads.ViewGestureDetector.UserClickListener
            public boolean wasClicked() {
                return MraidBridge.this.mIsClicked;
            }
        });
        this.mMraidWebView.setOnTouchListener(new View.OnTouchListener() { // from class: com.mopub.mraid.MraidBridge.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                gestureDetector.sendTouchEvent(event);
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
        this.mMraidWebView.setVisibilityChangedListener(new MraidWebView.OnVisibilityChangedListener() { // from class: com.mopub.mraid.MraidBridge.4
            @Override // com.mopub.mraid.MraidBridge.MraidWebView.OnVisibilityChangedListener
            public void onVisibilityChanged(boolean isVisible) {
                if (MraidBridge.this.mMraidBridgeListener != null) {
                    MraidBridge.this.mMraidBridgeListener.onVisibilityChanged(isVisible);
                }
            }
        });
    }

    void detach() {
        this.mMraidWebView = null;
    }

    public void setContentHtml(@NonNull String htmlData) {
        if (this.mMraidWebView == null) {
            MoPubLog.d("MRAID bridge called setContentHtml before WebView was attached");
        } else {
            this.mHasLoaded = false;
            MoPubNetworkBridge.webviewLoadDataWithBaseURL(this.mMraidWebView, Networking.getBaseUrlScheme() + "://" + Constants.HOST + "/", htmlData, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
        }
    }

    public void setContentUrl(String url) {
        if (this.mMraidWebView == null) {
            MoPubLog.d("MRAID bridge called setContentHtml while WebView was not attached");
        } else {
            this.mHasLoaded = false;
            MoPubNetworkBridge.webviewLoadUrl(this.mMraidWebView, url);
        }
    }

    void injectJavaScript(@NonNull String javascript) {
        if (this.mMraidWebView == null) {
            MoPubLog.d("Attempted to inject Javascript into MRAID WebView while was not attached:\n\t" + javascript);
        } else {
            MoPubLog.v("Injecting Javascript into MRAID WebView:\n\t" + javascript);
            MoPubNetworkBridge.webviewLoadUrl(this.mMraidWebView, "javascript:" + javascript);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireErrorEvent(@NonNull MraidJavascriptCommand command, @NonNull String message) {
        injectJavaScript("window.mraidbridge.notifyErrorEvent(" + JSONObject.quote(command.toJavascriptString()) + ", " + JSONObject.quote(message) + ")");
    }

    private void fireNativeCommandCompleteEvent(@NonNull MraidJavascriptCommand command) {
        injectJavaScript("window.mraidbridge.nativeCallComplete(" + JSONObject.quote(command.toJavascriptString()) + ")");
    }

    public static class MraidWebView extends BaseWebView {
        private boolean mIsVisible;

        @Nullable
        private OnVisibilityChangedListener mOnVisibilityChangedListener;

        public interface OnVisibilityChangedListener {
            void onVisibilityChanged(boolean z);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MraidWebView(Context context) {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidBridge$MraidWebView;-><init>(Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidBridge$MraidWebView;-><init>(Landroid/content/Context;)V");
        }

        @Override // com.mopub.mobileads.BaseWebView, android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent me) {
            DexBridge.isSDKEnabled("com.mopub");
            DetectTouchUtils.webViewOnTouch(this, me);
            return super.dispatchTouchEvent(me);
        }

        public boolean isVisible() {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidBridge$MraidWebView;->isVisible()Z");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidBridge$MraidWebView;->isVisible()Z");
            boolean zSafedk_MraidBridge$MraidWebView_isVisible_3b0748d4f296a2b14d5e30848365d99a = safedk_MraidBridge$MraidWebView_isVisible_3b0748d4f296a2b14d5e30848365d99a();
            startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidBridge$MraidWebView;->isVisible()Z");
            return zSafedk_MraidBridge$MraidWebView_isVisible_3b0748d4f296a2b14d5e30848365d99a;
        }

        @Override // com.mopub.mobileads.BaseWebView, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled("com.mopub")) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        @Override // android.webkit.WebView, android.view.View
        protected void onVisibilityChanged(@NonNull View changedView, int visibility) {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidBridge$MraidWebView;->onVisibilityChanged(Landroid/view/View;I)V");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                super.onVisibilityChanged(changedView, visibility);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidBridge$MraidWebView;->onVisibilityChanged(Landroid/view/View;I)V");
            safedk_MraidBridge$MraidWebView_onVisibilityChanged_5329861f4a362571407fcd868fbd0080(changedView, visibility);
            startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidBridge$MraidWebView;->onVisibilityChanged(Landroid/view/View;I)V");
        }

        void setVisibilityChangedListener(@Nullable OnVisibilityChangedListener listener) {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidBridge$MraidWebView;->setVisibilityChangedListener(Lcom/mopub/mraid/MraidBridge$MraidWebView$OnVisibilityChangedListener;)V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidBridge$MraidWebView;->setVisibilityChangedListener(Lcom/mopub/mraid/MraidBridge$MraidWebView$OnVisibilityChangedListener;)V");
                safedk_MraidBridge$MraidWebView_setVisibilityChangedListener_6ecf8f60691c7f7ae3f44b34fa477ce6(listener);
                startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidBridge$MraidWebView;->setVisibilityChangedListener(Lcom/mopub/mraid/MraidBridge$MraidWebView$OnVisibilityChangedListener;)V");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private MraidWebView(Context p1, StartTimeStats p2) {
            super(p1);
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidBridge$MraidWebView;-><init>(Landroid/content/Context;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mraid/MraidBridge$MraidWebView;-><init>(Landroid/content/Context;)V")) {
            } else {
                super(p1);
                this.mIsVisible = getVisibility() == 0;
            }
        }

        void safedk_MraidBridge$MraidWebView_setVisibilityChangedListener_6ecf8f60691c7f7ae3f44b34fa477ce6(OnVisibilityChangedListener p0) {
            this.mOnVisibilityChangedListener = p0;
        }

        protected void safedk_MraidBridge$MraidWebView_onVisibilityChanged_5329861f4a362571407fcd868fbd0080(View p0, int p1) {
            super.onVisibilityChanged(p0, p1);
            boolean newIsVisible = p1 == 0;
            if (newIsVisible != this.mIsVisible) {
                this.mIsVisible = newIsVisible;
                if (this.mOnVisibilityChangedListener != null) {
                    this.mOnVisibilityChangedListener.onVisibilityChanged(this.mIsVisible);
                }
            }
        }

        public boolean safedk_MraidBridge$MraidWebView_isVisible_3b0748d4f296a2b14d5e30848365d99a() {
            return this.mIsVisible;
        }
    }

    @VisibleForTesting
    boolean handleShouldOverrideUrl(@NonNull String url) {
        try {
            URI uri = new URI(url);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if ("mopub".equals(scheme)) {
                if (!"failLoad".equals(host) || this.mPlacementType != PlacementType.INLINE || this.mMraidBridgeListener == null) {
                    return true;
                }
                this.mMraidBridgeListener.onPageFailedToLoad();
                return true;
            }
            if ("mraid".equals(scheme)) {
                Map<String, String> params = new HashMap<>();
                for (NameValuePair pair : URLEncodedUtils.parse(uri, "UTF-8")) {
                    params.put(pair.getName(), pair.getValue());
                }
                MraidJavascriptCommand command = MraidJavascriptCommand.fromJavascriptString(host);
                try {
                    runCommand(command, params);
                } catch (MraidCommandException exception) {
                    fireErrorEvent(command, exception.getMessage());
                }
                fireNativeCommandCompleteEvent(command);
                return true;
            }
            if (!this.mIsClicked) {
                return false;
            }
            Intent intent = new Intent();
            safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, "android.intent.action.VIEW");
            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(url));
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            try {
                if (this.mMraidWebView == null) {
                    MoPubLog.d("WebView was detached. Unable to load a URL");
                } else {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.mMraidWebView.getContext(), intent);
                }
                return true;
            } catch (ActivityNotFoundException e) {
                MoPubLog.d("No activity found to handle this URL " + url);
                return false;
            }
        } catch (URISyntaxException e2) {
            MoPubLog.w("Invalid MRAID URL: " + url);
            fireErrorEvent(MraidJavascriptCommand.UNSPECIFIED, "Mraid command sent an invalid URL");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @VisibleForTesting
    public void handlePageFinished() {
        if (!this.mHasLoaded) {
            this.mHasLoaded = true;
            if (this.mMraidBridgeListener != null) {
                this.mMraidBridgeListener.onPageLoaded();
            }
        }
    }

    @VisibleForTesting
    void runCommand(@NonNull final MraidJavascriptCommand command, @NonNull Map<String, String> params) throws MraidCommandException {
        if (command.requiresClick(this.mPlacementType) && !this.mIsClicked) {
            throw new MraidCommandException("Cannot execute this command unless the user clicks");
        }
        if (this.mMraidBridgeListener == null) {
            throw new MraidCommandException("Invalid state to execute this command");
        }
        if (this.mMraidWebView == null) {
            throw new MraidCommandException("The current WebView is being destroyed");
        }
        switch (AnonymousClass7.$SwitchMap$com$mopub$mraid$MraidJavascriptCommand[command.ordinal()]) {
            case 1:
                this.mMraidBridgeListener.onClose();
                return;
            case 2:
                int width = checkRange(parseSize(params.get("width")), 0, DefaultOggSeeker.MATCH_BYTE_RANGE);
                int height = checkRange(parseSize(params.get("height")), 0, DefaultOggSeeker.MATCH_BYTE_RANGE);
                int offsetX = checkRange(parseSize(params.get("offsetX")), -100000, DefaultOggSeeker.MATCH_BYTE_RANGE);
                int offsetY = checkRange(parseSize(params.get("offsetY")), -100000, DefaultOggSeeker.MATCH_BYTE_RANGE);
                CloseableLayout.ClosePosition closePosition = parseClosePosition(params.get("customClosePosition"), CloseableLayout.ClosePosition.TOP_RIGHT);
                boolean allowOffscreen = parseBoolean(params.get("allowOffscreen"), true);
                this.mMraidBridgeListener.onResize(width, height, offsetX, offsetY, closePosition, allowOffscreen);
                return;
            case 3:
                URI uri = parseURI(params.get("url"), null);
                boolean shouldUseCustomClose = parseBoolean(params.get("shouldUseCustomClose"), false);
                this.mMraidBridgeListener.onExpand(uri, shouldUseCustomClose);
                return;
            case 4:
                boolean shouldUseCustomClose2 = parseBoolean(params.get("shouldUseCustomClose"), false);
                this.mMraidBridgeListener.onUseCustomClose(shouldUseCustomClose2);
                return;
            case 5:
                URI uri2 = parseURI(params.get("url"));
                this.mMraidBridgeListener.onOpen(uri2);
                return;
            case 6:
                boolean allowOrientationChange = parseBoolean(params.get(aa.c.bc));
                MraidOrientation forceOrientation = parseOrientation(params.get(aa.c.bd));
                this.mMraidBridgeListener.onSetOrientationProperties(allowOrientationChange, forceOrientation);
                return;
            case 7:
                URI uri3 = parseURI(params.get(UserDataEvent.a));
                this.mMraidBridgeListener.onPlayVideo(uri3);
                return;
            case 8:
                URI uri4 = parseURI(params.get(UserDataEvent.a));
                this.mMraidNativeCommandHandler.storePicture(this.mMraidWebView.getContext(), uri4.toString(), new MraidNativeCommandHandler.MraidCommandFailureListener() { // from class: com.mopub.mraid.MraidBridge.6
                    @Override // com.mopub.mraid.MraidNativeCommandHandler.MraidCommandFailureListener
                    public void onFailure(MraidCommandException exception) {
                        MraidBridge.this.fireErrorEvent(command, exception.getMessage());
                    }
                });
                return;
            case 9:
                this.mMraidNativeCommandHandler.createCalendarEvent(this.mMraidWebView.getContext(), params);
                return;
            case 10:
                throw new MraidCommandException("Unspecified MRAID Javascript command");
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: com.mopub.mraid.MraidBridge$7, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$mraid$MraidJavascriptCommand = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mraid/MraidBridge$7;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/MraidBridge$7;-><clinit>()V");
                safedk_MraidBridge$7_clinit_445da515aa71bc1d9dced25a5f66a7d6();
                startTimeStats.stopMeasure("Lcom/mopub/mraid/MraidBridge$7;-><clinit>()V");
            }
        }

        static void safedk_MraidBridge$7_clinit_445da515aa71bc1d9dced25a5f66a7d6() {
            $SwitchMap$com$mopub$mraid$MraidJavascriptCommand = new int[MraidJavascriptCommand.values().length];
            try {
                $SwitchMap$com$mopub$mraid$MraidJavascriptCommand[MraidJavascriptCommand.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$mopub$mraid$MraidJavascriptCommand[MraidJavascriptCommand.RESIZE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$mopub$mraid$MraidJavascriptCommand[MraidJavascriptCommand.EXPAND.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$mopub$mraid$MraidJavascriptCommand[MraidJavascriptCommand.USE_CUSTOM_CLOSE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$mopub$mraid$MraidJavascriptCommand[MraidJavascriptCommand.OPEN.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$mopub$mraid$MraidJavascriptCommand[MraidJavascriptCommand.SET_ORIENTATION_PROPERTIES.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$mopub$mraid$MraidJavascriptCommand[MraidJavascriptCommand.PLAY_VIDEO.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$mopub$mraid$MraidJavascriptCommand[MraidJavascriptCommand.STORE_PICTURE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$mopub$mraid$MraidJavascriptCommand[MraidJavascriptCommand.CREATE_CALENDAR_EVENT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$mopub$mraid$MraidJavascriptCommand[MraidJavascriptCommand.UNSPECIFIED.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
        }
    }

    private CloseableLayout.ClosePosition parseClosePosition(@NonNull String text, @NonNull CloseableLayout.ClosePosition defaultValue) throws MraidCommandException {
        if (!TextUtils.isEmpty(text)) {
            if (text.equals(com.ironsource.sdk.constants.Constants.ForceClosePosition.TOP_LEFT)) {
                CloseableLayout.ClosePosition defaultValue2 = CloseableLayout.ClosePosition.TOP_LEFT;
                return defaultValue2;
            }
            if (text.equals(com.ironsource.sdk.constants.Constants.ForceClosePosition.TOP_RIGHT)) {
                CloseableLayout.ClosePosition defaultValue3 = CloseableLayout.ClosePosition.TOP_RIGHT;
                return defaultValue3;
            }
            if (text.equals(TtmlNode.CENTER)) {
                CloseableLayout.ClosePosition defaultValue4 = CloseableLayout.ClosePosition.CENTER;
                return defaultValue4;
            }
            if (text.equals(com.ironsource.sdk.constants.Constants.ForceClosePosition.BOTTOM_LEFT)) {
                CloseableLayout.ClosePosition defaultValue5 = CloseableLayout.ClosePosition.BOTTOM_LEFT;
                return defaultValue5;
            }
            if (text.equals(com.ironsource.sdk.constants.Constants.ForceClosePosition.BOTTOM_RIGHT)) {
                CloseableLayout.ClosePosition defaultValue6 = CloseableLayout.ClosePosition.BOTTOM_RIGHT;
                return defaultValue6;
            }
            if (text.equals("top-center")) {
                CloseableLayout.ClosePosition defaultValue7 = CloseableLayout.ClosePosition.TOP_CENTER;
                return defaultValue7;
            }
            if (text.equals("bottom-center")) {
                CloseableLayout.ClosePosition defaultValue8 = CloseableLayout.ClosePosition.BOTTOM_CENTER;
                return defaultValue8;
            }
            throw new MraidCommandException("Invalid close position: " + text);
        }
        return defaultValue;
    }

    private int parseSize(@NonNull String text) throws MraidCommandException {
        try {
            int result = Integer.parseInt(text, 10);
            return result;
        } catch (NumberFormatException e) {
            throw new MraidCommandException("Invalid numeric parameter: " + text);
        }
    }

    private MraidOrientation parseOrientation(String text) throws MraidCommandException {
        if ("portrait".equals(text)) {
            return MraidOrientation.PORTRAIT;
        }
        if ("landscape".equals(text)) {
            return MraidOrientation.LANDSCAPE;
        }
        if ("none".equals(text)) {
            return MraidOrientation.NONE;
        }
        throw new MraidCommandException("Invalid orientation: " + text);
    }

    private int checkRange(int value, int min, int max) throws MraidCommandException {
        if (value < min || value > max) {
            throw new MraidCommandException("Integer parameter out of range: " + value);
        }
        return value;
    }

    private boolean parseBoolean(@Nullable String text, boolean defaultValue) throws MraidCommandException {
        if (text == null) {
            return defaultValue;
        }
        boolean defaultValue2 = parseBoolean(text);
        return defaultValue2;
    }

    private boolean parseBoolean(String text) throws MraidCommandException {
        if ("true".equals(text)) {
            return true;
        }
        if ("false".equals(text)) {
            return false;
        }
        throw new MraidCommandException("Invalid boolean parameter: " + text);
    }

    @NonNull
    private URI parseURI(@Nullable String encodedText, URI defaultValue) throws MraidCommandException {
        if (encodedText == null) {
            return defaultValue;
        }
        URI defaultValue2 = parseURI(encodedText);
        return defaultValue2;
    }

    @NonNull
    private URI parseURI(@Nullable String encodedText) throws MraidCommandException {
        if (encodedText == null) {
            throw new MraidCommandException("Parameter cannot be null");
        }
        try {
            return new URI(encodedText);
        } catch (URISyntaxException e) {
            throw new MraidCommandException("Invalid URL parameter: " + encodedText);
        }
    }

    void notifyViewability(boolean isViewable) {
        injectJavaScript("mraidbridge.setIsViewable(" + isViewable + ")");
    }

    void notifyPlacementType(PlacementType placementType) {
        injectJavaScript("mraidbridge.setPlacementType(" + JSONObject.quote(placementType.toJavascriptString()) + ")");
    }

    void notifyViewState(ViewState state) {
        injectJavaScript("mraidbridge.setState(" + JSONObject.quote(state.toJavascriptString()) + ")");
    }

    void notifySupports(boolean sms, boolean telephone, boolean calendar, boolean storePicture, boolean inlineVideo) {
        injectJavaScript("mraidbridge.setSupports(" + sms + "," + telephone + "," + calendar + "," + storePicture + "," + inlineVideo + ")");
    }

    @NonNull
    private String stringifyRect(Rect rect) {
        return rect.left + "," + rect.top + "," + rect.width() + "," + rect.height();
    }

    @NonNull
    private String stringifySize(Rect rect) {
        return rect.width() + "," + rect.height();
    }

    public void notifyScreenMetrics(@NonNull MraidScreenMetrics screenMetrics) {
        injectJavaScript("mraidbridge.setScreenSize(" + stringifySize(screenMetrics.getScreenRectDips()) + ");mraidbridge.setMaxSize(" + stringifySize(screenMetrics.getRootViewRectDips()) + ");mraidbridge.setCurrentPosition(" + stringifyRect(screenMetrics.getCurrentAdRectDips()) + ");mraidbridge.setDefaultPosition(" + stringifyRect(screenMetrics.getDefaultAdRectDips()) + ")");
        injectJavaScript("mraidbridge.notifySizeChangeEvent(" + stringifySize(screenMetrics.getCurrentAdRectDips()) + ")");
    }

    void notifyReady() {
        injectJavaScript("mraidbridge.notifyReadyEvent();");
    }

    boolean isClicked() {
        return this.mIsClicked;
    }

    boolean isVisible() {
        return this.mMraidWebView != null && this.mMraidWebView.isVisible();
    }

    boolean isAttached() {
        return this.mMraidWebView != null;
    }

    boolean isLoaded() {
        return this.mHasLoaded;
    }

    @VisibleForTesting
    MraidWebView getMraidWebView() {
        return this.mMraidWebView;
    }

    @VisibleForTesting
    void setClicked(boolean clicked) {
        this.mIsClicked = clicked;
    }
}
