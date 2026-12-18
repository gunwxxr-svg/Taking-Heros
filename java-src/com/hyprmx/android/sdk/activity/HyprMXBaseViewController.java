package com.hyprmx.android.sdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.hyprmx.android.sdk.graphics.HyprMXWebViewWithClosableNavBar;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.Utils;
import com.hyprmx.android.sdk.utility.ViewId;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;

/* JADX INFO: loaded from: classes3.dex */
public abstract class HyprMXBaseViewController {
    final Activity a;
    RelativeLayout b;
    RelativeLayout.LayoutParams c;
    final a d;
    HyprMXWebViewWithClosableNavBar e;
    boolean f;

    /* JADX INFO: loaded from: classes2.dex */
    interface a {
        void onSetRequestedOrientation(int i);
    }

    abstract void a(Bundle bundle);

    abstract void d();

    abstract void e();

    abstract ViewGroup f();

    abstract void onBackPressed();

    HyprMXBaseViewController(Activity activity, a hyprMXBaseViewControllerListener) {
        Utils.assertRunningOnMainThread();
        this.a = activity;
        this.d = hyprMXBaseViewControllerListener;
    }

    void a() {
        Utils.assertRunningOnMainThread();
        this.b = new RelativeLayout(this.a);
        this.b.setBackgroundColor(-16777216);
        this.c = new RelativeLayout.LayoutParams(-1, -1);
        this.c.addRule(13);
        this.a.setContentView(this.b, this.c);
    }

    void b() {
        if (this.e != null && this.e.getVisibility() == 0) {
            if (this.e.getWebView().getUrl() == null || "about:blank".equals(this.e.getWebView().getUrl())) {
                removeNewClosableWebViewAndResumeOffer(true);
            }
        }
    }

    protected void c() {
        Utils.assertRunningOnMainThread();
        if (this.f) {
            this.a.setResult(1, this.a.getIntent());
        } else {
            this.a.setResult(2, this.a.getIntent());
        }
        this.a.finish();
    }

    void g() {
        DependencyHolder.getInstance().getHandler().removeCallbacksAndMessages(null);
        DependencyHolder.getInstance().resetInstanceFields();
        removeNewClosableWebViewAndResumeOffer(false);
    }

    void a(int i, int i2, Intent intent) {
    }

    void h() {
    }

    void a(int i) {
    }

    void b(int i) {
    }

    public void addNewClosableWebView() {
        if (this.e != null) {
            HyprMXLog.d("webViewWithClosableNavBar is not null for addNewClosableWebView");
            return;
        }
        HyprMXLog.d("addNewClosableWebView");
        DependencyHolder dependencyHolder = DependencyHolder.getInstance();
        Activity activity = this.a;
        WebView webView = new WebView(this.a);
        if (dependencyHolder.c == null) {
            HyprMXLog.d("creating new instance of HyprMXWebViewWithClosableNavBar");
            dependencyHolder.c = new HyprMXWebViewWithClosableNavBar(activity, this, webView);
        } else {
            HyprMXLog.d("hyprMXWebViewWithClosableNavBar already exists");
        }
        this.e = dependencyHolder.c;
        this.e.setId(ViewId.HYPRMX_WEBVIEW_WITH_NAVBAR);
        ViewGroup viewGroupF = f();
        HyprMXWebViewWithClosableNavBar hyprMXWebViewWithClosableNavBar = this.e;
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams = this.c;
        if (hyprMXWebViewWithClosableNavBar != null) {
            viewGroupF.addView(hyprMXWebViewWithClosableNavBar, layoutParams);
        }
    }

    public void removeNewClosableWebViewAndResumeOffer(boolean returnToOffer) {
        if (this.e != null) {
            HyprMXLog.d("removeNewClosableWebViewAndResumeOffer");
            this.e.setVisibility(8);
            f().removeView(this.e);
            this.e.removeWebView();
            this.e = null;
            DependencyHolder.getInstance().c = null;
            return;
        }
        HyprMXLog.d("webViewWithClosableNavBar null for removeNewClosableWebViewAndResumeOffer");
    }

    public boolean startNewActivityIfApplicable(WebView view, String url, boolean clearView) {
        if (!Utils.openUrlInNewActivity(this.a, url, this)) {
            return false;
        }
        if (clearView) {
            HyprMXNetworkBridge.webviewLoadUrl(view, "about:blank");
        }
        return true;
    }
}
