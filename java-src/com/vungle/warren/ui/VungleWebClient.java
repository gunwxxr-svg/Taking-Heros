package com.vungle.warren.ui;

import android.net.Uri;
import android.os.Build;
import android.support.annotation.Nullable;
import android.util.Log;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.gson.JsonObject;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.VungleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.vungle.warren.DirectDownloadAdapter;
import com.vungle.warren.SDKDownloadClient;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import java.util.Locale;
import mf.org.apache.xerces.impl.Constants;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import o7.org.nexage.sourcekit.mraid.MRAIDNativeFeature;

/* JADX INFO: loaded from: classes.dex */
public class VungleWebClient extends WebViewClient {
    private MRAIDDelegate MRAIDDelegate;
    private Advertisement advertisement;
    private boolean collectConsent;
    private DirectDownloadAdapter directDownloadAdapter;
    private String gdprAccept;
    private String gdprBody;
    private String gdprDeny;
    private String gdprTitle;
    private Boolean isViewable;
    private WebView loadedWebView;
    private Placement placement;
    private boolean ready = false;

    /* JADX INFO: loaded from: classes4.dex */
    public interface MRAIDDelegate {
        boolean processCommand(String str, JsonObject jsonObject);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded(b.b, view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String url) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleWebClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        VungleNetworkBridge.webViewOnPageFinished(webView, url);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleWebClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        safedk_VungleWebClient_onPageFinished_6fce71e508348a15ed788ff4671859bc(webView, url);
        startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleWebClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse(b.b, url, super.shouldInterceptRequest(view, url));
    }

    public VungleWebClient(Advertisement advertisement, Placement placement, DirectDownloadAdapter directDownloadAdapter) {
        this.advertisement = advertisement;
        this.placement = placement;
        this.directDownloadAdapter = directDownloadAdapter;
    }

    public VungleWebClient(Advertisement advertisement, Placement placement) {
        this.advertisement = advertisement;
        this.placement = placement;
    }

    public void setConsentStatus(boolean collectedConsent, @Nullable String title, @Nullable String message, @Nullable String accept, @Nullable String deny) {
        this.collectConsent = collectedConsent;
        this.gdprTitle = title;
        this.gdprBody = message;
        this.gdprAccept = accept;
        this.gdprDeny = deny;
    }

    public void setMRAIDDelegate(MRAIDDelegate MRAIDDelegate2) {
        this.MRAIDDelegate = MRAIDDelegate2;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(final WebView view, String url) {
        Log.d("Vungle", "MRAID Command " + url);
        Uri uri = Uri.parse(url);
        if (uri.getScheme().equals("mraid")) {
            String command = uri.getHost();
            if (command.equals("propertiesChangeCompleted") && !this.ready) {
                final JsonObject mraidArgs = this.advertisement.getMRAIDArgs();
                if (this.directDownloadAdapter != null) {
                    this.directDownloadAdapter.getSdkDownloadClient().setInstallStatusCheck(new SDKDownloadClient.InstallStatusCheck() { // from class: com.vungle.warren.ui.VungleWebClient.1
                        @Override // com.vungle.warren.SDKDownloadClient.InstallStatusCheck
                        public void isAppInstalled(boolean isInstalled, boolean isInAppPurchase) {
                            mraidArgs.addProperty("isDirectDownload", (Boolean) true);
                            mraidArgs.addProperty("isDisplayIAP", Boolean.valueOf(isInAppPurchase));
                            mraidArgs.addProperty("isInstalled", Boolean.valueOf(isInstalled));
                            mraidArgs.addProperty(Constants.LOCALE_PROPERTY, Locale.getDefault().toString());
                            mraidArgs.addProperty(SchemaSymbols.ATTVAL_LANGUAGE, Locale.getDefault().getLanguage());
                            VungleNetworkBridge.webviewLoadUrl(view, "javascript:window.vungle.mraidBridge.notifyReadyEvent(" + mraidArgs + ")");
                        }
                    });
                    this.directDownloadAdapter.getSdkDownloadClient().installStatusRequest();
                } else {
                    VungleNetworkBridge.webviewLoadUrl(view, "javascript:window.vungle.mraidBridge.notifyReadyEvent(" + mraidArgs + ")");
                }
                this.ready = true;
                return true;
            }
            if (this.MRAIDDelegate == null) {
                return true;
            }
            JsonObject args = new JsonObject();
            for (String param : uri.getQueryParameterNames()) {
                args.addProperty(param, uri.getQueryParameter(param));
            }
            if (!this.MRAIDDelegate.processCommand(command, args)) {
                return true;
            }
            VungleNetworkBridge.webviewLoadUrl(view, "javascript:window.vungle.mraidBridge.notifyCommandComplete()");
            return true;
        }
        return false;
    }

    public void safedk_VungleWebClient_onPageFinished_6fce71e508348a15ed788ff4671859bc(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        switch (this.advertisement.getAdType()) {
            case 0:
                VungleNetworkBridge.webviewLoadUrl(p0, "javascript:vungleInit({\"privacyPolicyEnabled\": \"true\"})");
                VungleNetworkBridge.webviewLoadUrl(p0, "javascript:function actionClicked(action){Android.performAction(action);};");
                return;
            case 1:
                this.loadedWebView = p0;
                this.loadedWebView.setVisibility(0);
                notifyPropertiesChange(true);
                return;
            default:
                throw new IllegalArgumentException("Unknown Client Type!");
        }
    }

    public void setReady(boolean ready) {
        this.ready = ready;
    }

    public void notifyPropertiesChange(boolean skipCmdQueue) {
        if (this.loadedWebView != null) {
            JsonObject screenJson = new JsonObject();
            JsonObject size = new JsonObject();
            size.addProperty("width", Integer.valueOf(this.loadedWebView.getWidth()));
            size.addProperty("height", Integer.valueOf(this.loadedWebView.getHeight()));
            JsonObject position = new JsonObject();
            position.addProperty("x", (Number) 0);
            position.addProperty("y", (Number) 0);
            position.addProperty("width", Integer.valueOf(this.loadedWebView.getWidth()));
            position.addProperty("height", Integer.valueOf(this.loadedWebView.getHeight()));
            JsonObject supports = new JsonObject();
            supports.addProperty(MRAIDNativeFeature.SMS, (Boolean) false);
            supports.addProperty(MRAIDNativeFeature.TEL, (Boolean) false);
            supports.addProperty(MRAIDNativeFeature.CALENDAR, (Boolean) false);
            supports.addProperty("storePicture", (Boolean) false);
            supports.addProperty(MRAIDNativeFeature.INLINE_VIDEO, (Boolean) false);
            screenJson.add("maxSize", size);
            screenJson.add("screenSize", size);
            screenJson.add("defaultPosition", position);
            screenJson.add("currentPosition", position);
            screenJson.add("supports", supports);
            screenJson.addProperty("placementType", this.advertisement.getTemplateType());
            if (this.isViewable != null) {
                screenJson.addProperty(com.ironsource.sdk.constants.Constants.ParametersKeys.IS_VIEWABLE, this.isViewable);
            }
            screenJson.addProperty("os", "android");
            screenJson.addProperty("osVersion", Integer.toString(Build.VERSION.SDK_INT));
            screenJson.addProperty("incentivized", Boolean.valueOf(this.placement.isIncentivized()));
            screenJson.addProperty("enableBackImmediately", Boolean.valueOf(this.advertisement.getShowCloseDelay(this.placement.isIncentivized()) == 0));
            screenJson.addProperty("version", "1.0");
            if (this.collectConsent) {
                screenJson.addProperty("consentRequired", (Boolean) true);
                screenJson.addProperty("consentTitleText", this.gdprTitle);
                screenJson.addProperty("consentBodyText", this.gdprBody);
                screenJson.addProperty("consentAcceptButtonText", this.gdprAccept);
                screenJson.addProperty("consentDenyButtonText", this.gdprDeny);
            } else {
                screenJson.addProperty("consentRequired", (Boolean) false);
            }
            Log.d("VungleWebClient", "loadJsjavascript:window.vungle.mraidBridge.notifyPropertiesChange(" + screenJson + "," + skipCmdQueue + ")");
            VungleNetworkBridge.webviewLoadUrl(this.loadedWebView, "javascript:window.vungle.mraidBridge.notifyPropertiesChange(" + screenJson + "," + skipCmdQueue + ")");
        }
    }

    public void setAdVisibility(boolean isViewable) {
        if (this.loadedWebView != null) {
            this.isViewable = Boolean.valueOf(isViewable);
            notifyPropertiesChange(false);
        }
    }
}
