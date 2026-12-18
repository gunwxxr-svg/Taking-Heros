package com.hyprmx.android.sdk.activity;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.Utils;

/* JADX INFO: loaded from: classes4.dex */
public class HyprMXWebChromeClient extends WebChromeClient {
    a a;
    private ViewGroup b;
    private RelativeLayout c;
    private View d;
    private FrameLayout e;
    private boolean f = false;
    private WebChromeClient.CustomViewCallback g;
    private Handler h;
    private HyprMXBaseWebViewController.a i;
    private HyprMXBaseViewController j;

    /* JADX INFO: loaded from: classes2.dex */
    interface a {
        boolean a(ValueCallback<Uri[]> valueCallback);
    }

    public HyprMXWebChromeClient(ViewGroup videoView, RelativeLayout nonVideoView, View loadingView, Handler handler, HyprMXBaseWebViewController.a hyprMXWebTrafficListener, HyprMXBaseViewController baseViewController) {
        Utils.assertRunningOnMainThread();
        this.b = videoView;
        this.c = nonVideoView;
        this.d = loadingView;
        this.h = handler;
        this.i = hyprMXWebTrafficListener;
        this.j = baseViewController;
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        Utils.assertRunningOnMainThread();
        if (view != null) {
            this.f = true;
            this.e = (FrameLayout) view;
            this.g = callback;
            this.c.setVisibility(4);
            ViewGroup viewGroup = this.b;
            FrameLayout frameLayout = this.e;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (frameLayout != null) {
                viewGroup.addView(frameLayout, layoutParams);
            }
            this.h.postDelayed(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebChromeClient.1
                @Override // java.lang.Runnable
                public final void run() {
                    HyprMXWebChromeClient.this.b.setVisibility(0);
                }
            }, 300L);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        Utils.assertRunningOnMainThread();
        if (this.f) {
            this.b.setVisibility(4);
            this.b.removeView(this.e);
            this.h.postDelayed(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebChromeClient.2
                @Override // java.lang.Runnable
                public final void run() {
                    HyprMXWebChromeClient.this.c.setVisibility(0);
                }
            }, 300L);
            if (this.g != null && !this.g.getClass().getName().contains(".chromium.")) {
                this.g.onCustomViewHidden();
            }
            this.g = null;
            this.f = false;
        }
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        Utils.assertRunningOnMainThread();
        if (this.d == null) {
            return super.getVideoLoadingProgressView();
        }
        this.d.setVisibility(0);
        return this.d;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView view, int newProgress) {
        if (this.i != null) {
            this.i.handleOnProgressChanged(view, newProgress);
        }
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
        if (defaultVideoPoster == null) {
            return Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
        }
        return defaultVideoPoster;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
        HyprMXLog.d("onCreateWindow called from HyprMXWebChromeClient");
        this.j.addNewClosableWebView();
        this.j.e.notifyTransportOfWebView(resultMsg);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return this.a != null && this.a.a(filePathCallback);
    }

    public boolean onHandleBackPressed() {
        Utils.assertRunningOnMainThread();
        HyprMXLog.d("HyprMXWebChromeClient - onHandleBackPressed");
        if (!this.f) {
            return false;
        }
        onHideCustomView();
        return true;
    }
}
