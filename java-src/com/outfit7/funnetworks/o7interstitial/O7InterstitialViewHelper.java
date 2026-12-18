package com.outfit7.funnetworks.o7interstitial;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.ui.AbstractSoftViewHelper;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.ActionUtils;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.QueueDispatcher;
import com.outfit7.funnetworks.util.RESTClient;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O7InterstitialViewHelper extends AbstractSoftViewHelper {
    public static final int ANDROID_BUILD_GINGERBREAD = 9;
    private static final String KEY_O7INTERSTITIAL_LASTSHOWN = "Interstital.lastO7InterstitialShown";
    public static final int SCREEN_ORIENTATION_SENSOR_LANDSCAPE = 6;
    private static final String TAG = O7InterstitialViewHelper.class.getName();
    private O7InterstitialLoadedCallback callback;
    private String closeUrl;
    private long creativeLoadedTs;
    private final int includeID;
    private final Activity main;
    private long requestTs;
    private WebView webView;
    private volatile boolean preloaded = false;
    private boolean jsInitCalled = false;
    private boolean rotated = false;

    protected abstract void hideImpl();

    public O7InterstitialViewHelper(Activity main, int includeID) {
        this.main = main;
        this.includeID = includeID;
    }

    public boolean preload(O7InterstitialData data, O7InterstitialLoadedCallback callback) {
        this.callback = callback;
        if (isShown()) {
            return false;
        }
        this.preloaded = false;
        this.closeUrl = null;
        if (data == null) {
            Logger.debug(TAG, "O7InterstitialData was null");
            return false;
        }
        if (data.fullScreenNewsHtmlUrl == null) {
            return false;
        }
        Logger.debug(TAG, "Preloading");
        if (this.webView == null) {
            this.webView = new WebView(this.main) { // from class: com.outfit7.funnetworks.o7interstitial.O7InterstitialViewHelper.1
                @Override // android.widget.AbsoluteLayout, android.view.ViewGroup, android.view.View
                protected void onLayout(boolean changed, int l, int t, int r, int b) {
                    super.onLayout(changed, l, t, r, b);
                    if (changed || !O7InterstitialViewHelper.this.jsInitCalled) {
                        O7InterstitialViewHelper.this.jsInitCalled = true;
                        post(new Runnable() { // from class: com.outfit7.funnetworks.o7interstitial.O7InterstitialViewHelper.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Logger.debug(O7InterstitialViewHelper.TAG, "Reloading from cache to rescale content");
                                try {
                                    loadUrl("javascript:Init();");
                                } catch (Exception e) {
                                }
                            }
                        });
                    }
                }
            };
            this.webView.setWebViewClient(new O7WebViewClient(data));
            if (Build.VERSION.SDK_INT >= 11) {
                this.webView.setLayerType(1, null);
            }
            this.webView.getSettings().setJavaScriptEnabled(true);
        }
        this.requestTs = System.currentTimeMillis();
        this.webView.loadUrl(data.fullScreenNewsHtmlUrl + "&requestTs=" + this.requestTs);
        return true;
    }

    /* JADX INFO: loaded from: classes5.dex */
    private class O7WebViewClient extends WebViewClient {
        private O7InterstitialData data;

        public O7WebViewClient(O7InterstitialData data) {
            this.data = data;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (url.startsWith("o7urlhttp://")) {
                url = url.replace("o7urlhttp://", "http://");
            }
            O7InterstitialViewHelper.this.hideImpl();
            O7InterstitialViewHelper.this.markAsShown();
            ActionUtils.openByUri(O7InterstitialViewHelper.this.main, Uri.parse(url));
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            if (!O7InterstitialViewHelper.this.preloaded) {
                Logger.debug(O7InterstitialViewHelper.TAG, "Is preloaded");
                O7InterstitialViewHelper.this.preloaded = true;
                O7InterstitialViewHelper.this.closeUrl = this.data.closeUrl;
                O7InterstitialViewHelper.this.creativeLoadedTs = System.currentTimeMillis();
                if (O7InterstitialViewHelper.this.callback != null) {
                    O7InterstitialViewHelper.this.callback.onInterstitialLoaded(this.data);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void markAsShown() {
        this.webView.destroy();
        this.webView = null;
        this.preloaded = false;
        this.closeUrl = null;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void showInternal() {
        if (!this.preloaded) {
            reportWontShow();
            return;
        }
        final ViewGroup container = getDialog() == null ? (ViewGroup) this.main.findViewById(this.includeID) : (ViewGroup) getDialog().findViewById(this.includeID);
        if (container.getChildCount() > 0) {
            reportWontShow();
            return;
        }
        if (this.main.getResources().getConfiguration().orientation == 2 && this.main.getString(R.string.scaleFactor).equals("1.0")) {
            this.rotated = true;
            this.main.setRequestedOrientation(1);
        }
        if (getDialog() == null) {
            this.main.getLayoutInflater().inflate(R.layout.news_html_fullscreen, container);
        } else {
            getDialog().getLayoutInflater().inflate(R.layout.news_html_fullscreen, container);
        }
        final long creativeDisplayedTs = System.currentTimeMillis();
        container.findViewById(R.id.closeNewsHtml).setVisibility(8);
        container.findViewById(R.id.closeNewsHtml).setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.funnetworks.o7interstitial.O7InterstitialViewHelper.2
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                O7InterstitialViewHelper.this.hideImpl();
                if (O7InterstitialViewHelper.this.closeUrl != null) {
                    String url = O7InterstitialViewHelper.this.closeUrl + "&dtClose=" + (System.currentTimeMillis() - creativeDisplayedTs);
                    final String url2 = (url + "&dtWait=" + (creativeDisplayedTs - O7InterstitialViewHelper.this.creativeLoadedTs)) + "&dtLoad=" + (O7InterstitialViewHelper.this.creativeLoadedTs - O7InterstitialViewHelper.this.requestTs);
                    QueueDispatcher.getInstance().post(new Runnable() { // from class: com.outfit7.funnetworks.o7interstitial.O7InterstitialViewHelper.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MyHttpResponse response = null;
                            try {
                                response = RESTClient.getResponse(url2);
                                Logger.info(O7InterstitialViewHelper.TAG, "Close button callback success: %s", (Object) url2);
                            } catch (Exception e) {
                                e.printStackTrace();
                                Logger.error(O7InterstitialViewHelper.TAG, "Close button callback failed!");
                            } finally {
                                if (response != null) {
                                    response.closeConnection();
                                }
                            }
                        }
                    });
                }
                O7InterstitialViewHelper.this.markAsShown();
            }
        });
        container.postDelayed(new Runnable() { // from class: com.outfit7.funnetworks.o7interstitial.O7InterstitialViewHelper.3
            @Override // java.lang.Runnable
            public void run() {
                if (O7InterstitialViewHelper.this.isShown() && container != null && container.findViewById(R.id.closeNewsHtml) != null) {
                    container.findViewById(R.id.closeNewsHtml).setVisibility(0);
                }
            }
        }, 1000L);
        this.jsInitCalled = false;
        ViewGroup newsWebViewPlaceholder = (ViewGroup) container.findViewById(R.id.newsWebViewPlaceholder);
        if (newsWebViewPlaceholder == null) {
            reportWontShow();
            return;
        }
        if (this.main.getResources().getConfiguration().orientation == 2 && !this.main.getString(R.string.scaleFactor).equals("1.0")) {
            RelativeLayout.LayoutParams lp = (RelativeLayout.LayoutParams) newsWebViewPlaceholder.getLayoutParams();
            DisplayMetrics metrics = new DisplayMetrics();
            this.main.getWindowManager().getDefaultDisplay().getMetrics(metrics);
            lp.width = Math.round(metrics.heightPixels * 0.6666667f);
            newsWebViewPlaceholder.setLayoutParams(lp);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (this.webView == null) {
            reportWontShow();
            return;
        }
        View view = this.webView;
        if (view != null) {
            newsWebViewPlaceholder.addView(view, layoutParams);
        }
        container.setVisibility(0);
        setLastAdShown();
        notifyO7InterstitialShown();
    }

    public void reportWontShow() {
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void hideInternal() {
        if (this.rotated) {
            this.rotated = false;
            if (Build.VERSION.SDK_INT >= 9) {
                this.main.setRequestedOrientation(6);
            } else {
                this.main.setRequestedOrientation(0);
            }
        }
        ViewGroup container = getDialog() == null ? (ViewGroup) this.main.findViewById(this.includeID) : (ViewGroup) getDialog().findViewById(this.includeID);
        ViewGroup newsWebViewPlaceholder = (ViewGroup) container.findViewById(R.id.newsWebViewPlaceholder);
        if (newsWebViewPlaceholder != null) {
            newsWebViewPlaceholder.removeView(this.webView);
        }
        container.setVisibility(8);
        if (container.getChildCount() > 0) {
            container.removeAllViews();
        }
        notifyO7InterstitialHidden();
    }

    protected boolean isPreloaded() {
        return this.preloaded;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean canShowInternal() {
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void cancelInternal() {
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean onBackPressedInternal() {
        hideImpl();
        return true;
    }

    private void setLastAdShown() {
        Logger.debug(TAG, "setLastAdShown");
        this.main.getSharedPreferences("prefs", 0).edit().putLong(KEY_O7INTERSTITIAL_LASTSHOWN, System.currentTimeMillis()).apply();
    }

    public static long getLastAdShown(Context c) {
        Logger.debug(TAG, "getLastAdShown");
        SharedPreferences settings = c.getSharedPreferences("prefs", 0);
        return settings.getLong(KEY_O7INTERSTITIAL_LASTSHOWN, 0L);
    }

    protected void notifyO7InterstitialShown() {
    }

    protected void notifyO7InterstitialHidden() {
    }

    public boolean isRotated() {
        return this.rotated;
    }
}
