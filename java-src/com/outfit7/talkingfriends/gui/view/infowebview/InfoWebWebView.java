package com.outfit7.talkingfriends.gui.view.infowebview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.ui.event.ActivateListener;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.gui.view.recordermenu.OnBannerChangeListener;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import com.outfit7.util.Util;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class InfoWebWebView extends LinearLayout implements ActivateListener, OnBannerChangeListener {
    private static final String HTTPS_PREFIX = "https://";
    private static final String HTTP_PREFIX = "http://";
    private static final String TAG = InfoWebWebView.class.getSimpleName();
    private View buttonClose;
    private View buttonSettings;
    private TextView headerTitle;
    private View loadingProgressBar;
    private UiStateManager uiStateManager;
    private WebView webView;

    public InfoWebWebView(Context context) {
        super(context);
    }

    public InfoWebWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.buttonClose = findViewById(R.id.infoWebButtonClose);
        this.headerTitle = (TextView) findViewById(R.id.infoWebHeaderTitle);
        this.loadingProgressBar = findViewById(R.id.infoWebWebViewLoadingProgresBar);
        this.webView = (WebView) findViewById(R.id.infoWebWebView);
        this.buttonSettings = findViewById(R.id.infoWebButtonMoreSettingsWebState);
        Typeface extraBoldTypeface = Util.getFont(getContext().getString(R.string.info_web_screen_extra_bold_typeface), getContext().getAssets());
        if (extraBoldTypeface != null) {
            this.headerTitle.setText(this.headerTitle.getText().toString().toUpperCase());
            this.headerTitle.setTypeface(extraBoldTypeface);
        }
        getChildAt(0).setPadding(0, ((MainProxy) getContext()).mO7adsManager.getBannerHeightInPx(getContext()), 0, 0);
        ((MainProxy) getContext()).mO7adsManager.addOnBannerChangeListener(this);
    }

    public void init(UiStateManager stateManager, boolean fullscreen, final boolean openLinksInExternalBrowser, boolean disableHardwareAcceleration) {
        this.uiStateManager = stateManager;
        if (!fullscreen) {
            getLayoutParams().width = (int) ((540.0f * getResources().getDisplayMetrics().density) + 0.5f);
            getLayoutParams().height = (int) ((810.0f * getResources().getDisplayMetrics().density) + 0.5f);
        }
        this.buttonClose.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.infowebview.InfoWebWebView.1
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (v.isEnabled()) {
                    InfoWebWebView.this.uiStateManager.fireAction(InfoWebActions.CLOSE);
                }
            }
        });
        this.webView.setBackgroundColor(0);
        if (disableHardwareAcceleration && Build.VERSION.SDK_INT >= 11) {
            this.webView.setLayerType(1, null);
        }
        this.webView.setLongClickable(true);
        this.webView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.outfit7.talkingfriends.gui.view.infowebview.InfoWebWebView.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View v) {
                return true;
            }
        });
        this.webView.setWebChromeClient(new WebChromeClient() { // from class: com.outfit7.talkingfriends.gui.view.infowebview.InfoWebWebView.3
        });
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.outfit7.talkingfriends.gui.view.infowebview.InfoWebWebView.4
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                if (InfoWebWebView.this.loadingProgressBar != null) {
                    InfoWebWebView.this.loadingProgressBar.setVisibility(0);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                if (InfoWebWebView.this.loadingProgressBar != null) {
                    InfoWebWebView.this.loadingProgressBar.setVisibility(8);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                if (InfoWebWebView.this.loadingProgressBar != null) {
                    InfoWebWebView.this.loadingProgressBar.setVisibility(8);
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if ((!url.startsWith(InfoWebWebView.HTTP_PREFIX) && !url.startsWith(InfoWebWebView.HTTPS_PREFIX)) || openLinksInExternalBrowser || url.contains(InfoWebViewHelper.WEB_PARAM_O7_BROWSER_TRUE)) {
                    if (!Util.isOnline(InfoWebWebView.this.getContext())) {
                        TalkingFriendsApplication.getMainActivity().checkAndOpenDialog(-9);
                    } else {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(url));
                        try {
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(InfoWebWebView.this.getContext(), intent);
                        } catch (Exception e) {
                            com.outfit7.funnetworks.util.Logger.error(InfoWebWebView.TAG, url, (Throwable) e);
                            view.loadUrl(url);
                        }
                    }
                } else {
                    view.loadUrl(url);
                }
                return true;
            }
        });
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.getSettings().setPluginState(WebSettings.PluginState.ON);
        this.buttonSettings.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.infowebview.InfoWebWebView.5
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (v.isEnabled()) {
                    InfoWebWebView.this.uiStateManager.fireAction(InfoWebActions.BUTTON_MORE_SETTINGS);
                }
            }
        });
        onActivate();
    }

    public void destroyView() {
        onDeactivate();
        this.buttonClose = null;
        this.buttonSettings = null;
        this.headerTitle = null;
        this.loadingProgressBar = null;
        this.webView.stopLoading();
        this.webView.destroy();
        this.webView = null;
        ((MainProxy) getContext()).mO7adsManager.removeOnBannerChangeListener(this);
    }

    public void loadUrl(String url) {
        this.webView.loadUrl(url);
    }

    public void setHeaderTitle(String text) {
        this.headerTitle.setText(text);
    }

    public void setHeaderTitle(int textRID) {
        this.headerTitle.setText(textRID);
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onActivate() {
        this.buttonClose.setEnabled(true);
        this.buttonSettings.setEnabled(true);
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onDeactivate() {
        this.buttonClose.setEnabled(false);
        this.buttonSettings.setEnabled(false);
    }

    public void showLoadingProgressBar(boolean show) {
        if (this.loadingProgressBar != null) {
            if (show) {
                this.loadingProgressBar.setVisibility(0);
            } else {
                this.loadingProgressBar.setVisibility(8);
            }
        }
    }

    @Override // com.outfit7.talkingfriends.gui.view.recordermenu.OnBannerChangeListener
    public void onBannerChange(int bannerHeightInPx) {
        getChildAt(0).setPadding(0, bannerHeightInPx, 0, 0);
    }
}
