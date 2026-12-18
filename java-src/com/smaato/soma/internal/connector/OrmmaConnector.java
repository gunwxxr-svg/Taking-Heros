package com.smaato.soma.internal.connector;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.interstitial.InterstitialBannerView;

/* JADX INFO: loaded from: classes4.dex */
public class OrmmaConnector {
    public static final String TAG = "OrmmaConnector";
    private final DisplayMetrics mDisplayMetrics;
    private View mBannerView = null;
    private WebView mWebView = null;

    public static OrmmaConnector create(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return new OrmmaConnector(displayMetrics);
    }

    public OrmmaConnector(DisplayMetrics displayMetrics) {
        this.mDisplayMetrics = displayMetrics;
    }

    public void setBannerView(View bannerView) {
        this.mBannerView = bannerView;
    }

    public void setWebView(WebView webView) {
        this.mWebView = webView;
    }

    private void injectJavaScript(String javaScript) {
        Debugger.showLog(new LogMessage(TAG, "Injecting " + javaScript, 1, DebugCategory.DEBUG));
        SmaatoSOMASDKNetworkBridge.webviewLoadUrl(this.mWebView, "javascript:" + javaScript);
    }

    public void notifySizeChanged(String state) {
        injectJavaScript("window.ormmaview.fireChangeEvent(" + getBannerSizeJson(state) + ");");
    }

    public void bannerHasBeenLoaded() {
        if (this.mBannerView instanceof InterstitialBannerView) {
            injectJavaScript("window.ormma.setPlacementType('interstitial');");
        }
        injectJavaScript("window.ormmaview.fireChangeEvent(" + getBannerCompleteJson() + ");");
    }

    String getBannerSizeJson(String state) {
        Point webViewSize = getWebViewSize();
        return "{ state: '" + state + "', size: { width:" + webViewSize.x + ", height:" + webViewSize.y + "}}";
    }

    String getBannerCompleteJson() {
        Point webViewSize = getWebViewSize();
        Point bannerPos = getBannerPosition();
        Point screenSize = getScreenSize();
        return "{ state: 'default', size: { width: " + webViewSize.x + ", height: " + webViewSize.y + "}, maxSize: { width: " + screenSize.x + ", height: " + screenSize.y + "}, screenSize: { width: " + screenSize.x + ", height: " + screenSize.y + "}, defaultPosition: { x:" + bannerPos.x + ", y: " + bannerPos.y + ", width: " + webViewSize.x + ", height: " + webViewSize.y + " }, supports: [ 'level-1','screen','sms','phone','email','calendar','tel','inlineVideo','storePicture'] }";
    }

    private Point getBannerPosition() {
        return new Point((int) (this.mBannerView.getLeft() / this.mDisplayMetrics.density), (int) (this.mBannerView.getTop() / this.mDisplayMetrics.density));
    }

    private Point getWebViewSize() {
        return new Point((int) (this.mWebView.getWidth() / this.mDisplayMetrics.density), (int) (this.mWebView.getHeight() / this.mDisplayMetrics.density));
    }

    private Point getScreenSize() {
        return new Point((int) (this.mDisplayMetrics.widthPixels / this.mDisplayMetrics.density), (int) (this.mDisplayMetrics.heightPixels / this.mDisplayMetrics.density));
    }
}
