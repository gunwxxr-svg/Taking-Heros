package com.outfit7.talkingfriends.gui.view.infowebview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ViewFlipper;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.gui.view.recordermenu.OnBannerChangeListener;
import com.outfit7.talkingfriends.ui.state.UiStateManager;

/* JADX INFO: loaded from: classes3.dex */
public class InfoWebView extends ViewFlipper implements OnBannerChangeListener {
    private View buttonClose;
    private InfoWebMainView mainView;
    private UiStateManager uiStateManager;
    private InfoWebWebView webView;
    private ViewStub webViewStub;

    public InfoWebView(Context context) {
        super(context);
    }

    public InfoWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mainView = (InfoWebMainView) findViewById(R.id.infoWebMainView);
        this.webViewStub = (ViewStub) findViewById(R.id.infoWebWebViewStub);
        this.buttonClose = findViewById(R.id.infoWebButtonClose);
        int bannerHeightInPx = ((MainProxy) getContext()).mO7adsManager.getBannerHeightInPx(getContext());
        this.mainView.setPadding(0, bannerHeightInPx, 0, 0);
        this.buttonClose.setPadding(0, bannerHeightInPx, 0, 0);
        ((MainProxy) getContext()).mO7adsManager.addOnBannerChangeListener(this);
        if (isInEditMode()) {
            this.mainView.init(null, null, false);
        }
    }

    public void init(UiStateManager uiStateManager, String preferencesName, boolean fullscreen) {
        this.uiStateManager = uiStateManager;
        this.mainView.init(uiStateManager, preferencesName, fullscreen);
        this.buttonClose.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.infowebview.InfoWebView.1
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (v.isEnabled()) {
                    InfoWebView.this.uiStateManager.fireAction(InfoWebActions.CLOSE);
                }
            }
        });
        setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.infowebview.InfoWebView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
    }

    public void destroyView() {
        if (this.mainView != null) {
            this.mainView.destroyView();
            this.mainView = null;
        }
        if (this.webView != null) {
            this.webView.destroyView();
            this.webView = null;
        }
        this.webViewStub = null;
        this.uiStateManager = null;
        ((MainProxy) getContext()).mO7adsManager.removeOnBannerChangeListener(this);
    }

    public void switchToWebView(boolean fullscreen, boolean openLinksInExternalBrowser, boolean disableHardwareAcceleration) {
        this.mainView.onDeactivate();
        this.webView = (InfoWebWebView) this.webViewStub.inflate();
        this.webViewStub = null;
        this.webView.init(this.uiStateManager, fullscreen, openLinksInExternalBrowser, disableHardwareAcceleration);
        showNext();
    }

    public void loadUrlWithTitle(String title, String url) {
        this.webView.setHeaderTitle(title);
        this.webView.loadUrl(url);
    }

    public InfoWebMainView getMainView() {
        return this.mainView;
    }

    public InfoWebWebView getWebView() {
        return this.webView;
    }

    public void showLoadingProgressBar(boolean showLoadingProgressBar) {
        if (this.webView != null) {
            this.webView.showLoadingProgressBar(showLoadingProgressBar);
        }
    }

    @Override // com.outfit7.talkingfriends.gui.view.recordermenu.OnBannerChangeListener
    public void onBannerChange(int bannerHeightInPx) {
        this.mainView.setPadding(0, bannerHeightInPx, 0, 0);
        this.buttonClose.setPadding(0, bannerHeightInPx, 0, 0);
    }
}
