package com.applovin.impl.adview;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import android.widget.RelativeLayout;
import com.applovin.adview.AdViewController;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinInterstitialActivity;
import com.applovin.adview.ClickTrackingOverlayView;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinSdkImpl;
import com.applovin.impl.sdk.ei;
import com.applovin.impl.sdk.gh;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class AdViewControllerImpl implements AdViewController {
    private volatile AppLovinAdDisplayListener A;
    private volatile AppLovinAdViewEventListener B;
    private volatile AppLovinAdClickListener C;
    private volatile boolean D;
    private Context a;
    private ViewGroup b;
    private AppLovinSdk c;
    private AppLovinAdServiceImpl d;
    private AppLovinLogger e;
    private AppLovinAdSize f;
    private String g;
    private String h;
    private com.applovin.impl.sdk.f i;
    private ah j;
    private k k;
    private n l;
    private AppLovinAd m;
    private Runnable n;
    private Runnable o;
    private volatile AppLovinAd p = null;
    private volatile AppLovinAd q = null;
    private ClickTrackingOverlayView r = null;
    private ar s = null;
    private ar t = null;
    private final AtomicReference<AppLovinAd> u = new AtomicReference<>();
    private volatile boolean v = false;
    private volatile boolean w = true;
    private volatile boolean x = false;
    private volatile boolean y = false;
    private volatile AppLovinAdLoadListener z;

    private void a(AppLovinAdView appLovinAdView, AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, String str, Context context) {
        a aVar = null;
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (appLovinAdSize == null) {
            throw new IllegalArgumentException("No ad size specified");
        }
        this.c = appLovinSdk;
        this.d = (AppLovinAdServiceImpl) appLovinSdk.getAdService();
        this.e = appLovinSdk.getLogger();
        this.f = appLovinAdSize;
        this.g = str;
        this.a = context;
        this.b = appLovinAdView;
        this.m = new com.applovin.impl.sdk.av();
        this.j = new ah(this, appLovinSdk);
        this.o = new h(this, aVar);
        this.n = new j(this, aVar);
        this.k = new k(this, appLovinSdk);
        if (a(context)) {
            a(appLovinAdSize);
        } else {
            this.e.userError("AppLovinAdView", "Web view database is corrupt, AdView not loaded");
        }
    }

    private void a(com.applovin.impl.sdk.ar arVar, AppLovinAdView appLovinAdView, Uri uri) {
        if (this.r != null) {
            this.e.d("AppLovinAdView", "Skipping click overlay rendering because it already exists");
            return;
        }
        if (appLovinAdView == null) {
            this.e.e("AppLovinAdView", "Skipping click overlay rendering because AppLovinAdView has been destroyed");
            return;
        }
        this.e.d("AppLovinAdView", "Creating and rendering click overlay");
        this.r = new ClickTrackingOverlayView(appLovinAdView.getContext(), this.c);
        this.r.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        ClickTrackingOverlayView clickTrackingOverlayView = this.r;
        if (clickTrackingOverlayView != null) {
            appLovinAdView.addView(clickTrackingOverlayView);
        }
        appLovinAdView.bringChildToFront(this.r);
        this.d.trackAndLaunchForegroundClick(arVar, this.h, appLovinAdView, this, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppLovinAdSize appLovinAdSize) {
        try {
            this.l = new n(this.j, this.c, this.a);
            this.l.setBackgroundColor(0);
            this.l.setWillNotCacheDrawing(false);
            if (new ei(this.c).v() && Build.VERSION.SDK_INT >= 19) {
                this.l.setLayerType(2, null);
            }
            this.b.setBackgroundColor(0);
            ViewGroup viewGroup = this.b;
            n nVar = this.l;
            if (nVar != null) {
                viewGroup.addView(nVar);
            }
            b(this.l, appLovinAdSize);
            if (((AppLovinSdkImpl) this.c).isFireOS()) {
                ei eiVar = new ei(this.c);
                if (!this.v && eiVar.D()) {
                    a(this.o);
                }
                if (eiVar.E()) {
                    a(new i(this, null));
                }
            } else {
                if (!this.v) {
                    a(this.o);
                }
                a(new i(this, null));
            }
            this.v = true;
        } catch (Throwable th) {
            this.e.userError("AppLovinAdView", "Failed to create AdView: " + th.getMessage());
        }
    }

    private void a(Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(runnable);
    }

    private static boolean a(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 11) {
                return true;
            }
            WebViewDatabase webViewDatabase = WebViewDatabase.getInstance(context);
            Method declaredMethod = WebViewDatabase.class.getDeclaredMethod("getCacheTotalSize", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(webViewDatabase, new Object[0]);
            return true;
        } catch (IllegalAccessException e) {
            Log.e("AppLovinAdView", "Error invoking getCacheTotalSize()", e);
            return true;
        } catch (IllegalArgumentException e2) {
            Log.e("AppLovinAdView", "Error invoking getCacheTotalSize()", e2);
            return true;
        } catch (NoSuchMethodException e3) {
            Log.e("AppLovinAdView", "Error invoking getCacheTotalSize()", e3);
            return true;
        } catch (InvocationTargetException e4) {
            Log.e("AppLovinAdView", "getCacheTotalSize() reported exception", e4);
            return false;
        } catch (Throwable th) {
            Log.e("AppLovinAdView", "Unexpected error while checking DB state", th);
            return false;
        }
    }

    private void b() {
        this.e.d("AppLovinAdView", "Destroying...");
        if (this.d != null) {
            this.d.removeAdUpdateListener(this.k, getSize());
        }
        if (this.l != null) {
            try {
                ViewParent parent = this.l.getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(this.l);
                }
                this.l.removeAllViews();
                if (new ei(this.c).ak()) {
                    try {
                        AppLovinNetworkBridge.webviewLoadUrl(this.l, "about:blank");
                        this.l.onPause();
                        this.l.destroyDrawingCache();
                    } catch (Throwable th) {
                        this.e.e("AppLovinAdView", "Encountered error while cleaning up WebView", th);
                    }
                }
                this.l.destroy();
                this.l = null;
            } catch (Throwable th2) {
                this.e.w("AppLovinAdView", "Unable to destroy ad view", th2);
            }
        }
        this.x = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(View view, AppLovinAdSize appLovinAdSize) {
        int iApplyDimension;
        int iApplyDimension2;
        if (view == null) {
            return;
        }
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        if (appLovinAdSize.getLabel().equals(AppLovinAdSize.INTERSTITIAL.getLabel())) {
            iApplyDimension = -1;
        } else {
            iApplyDimension = appLovinAdSize.getWidth() == -1 ? displayMetrics.widthPixels : (int) TypedValue.applyDimension(1, appLovinAdSize.getWidth(), displayMetrics);
        }
        if (appLovinAdSize.getLabel().equals(AppLovinAdSize.INTERSTITIAL.getLabel())) {
            iApplyDimension2 = -1;
        } else {
            iApplyDimension2 = appLovinAdSize.getHeight() == -1 ? displayMetrics.heightPixels : (int) TypedValue.applyDimension(1, appLovinAdSize.getHeight(), displayMetrics);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        layoutParams.width = iApplyDimension;
        layoutParams.height = iApplyDimension2;
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        }
        view.setLayoutParams(layoutParams);
    }

    private void c() {
        a(new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        a(new g(this));
    }

    private void e() {
        if (this.i != null) {
            this.i.c();
            this.i = null;
        }
    }

    void a() {
        if (this.s != null || this.t != null) {
            if (new ei(this.c).ao()) {
                contractAd();
            }
        } else {
            this.e.d("AppLovinAdView", "Ad: " + this.p + " with placement = \"" + this.h + "\" closed.");
            a(this.o);
            com.applovin.impl.sdk.bz.b(this.A, this.p, this.c);
            this.p = null;
            this.h = null;
        }
    }

    void a(int i) {
        if (!this.x) {
            this.d.addAdUpdateListener(this.k, this.f);
            a(this.o);
        }
        a(new f(this, i));
    }

    void a(AppLovinAd appLovinAd) {
        if (appLovinAd == null) {
            this.e.e("AppLovinAdView", "No provided when to the view controller");
            a(-1);
            return;
        }
        this.y = true;
        if (this.x) {
            this.u.set(appLovinAd);
            this.e.d("AppLovinAdView", "Ad view has paused when an ad was received, ad saved for later");
        } else {
            this.d.addAdUpdateListener(this.k, this.f);
            renderAd(appLovinAd);
        }
        a(new e(this, appLovinAd));
    }

    void a(AppLovinAd appLovinAd, String str, AppLovinAdView appLovinAdView, Uri uri) {
        com.applovin.impl.sdk.bz.a(this.C, appLovinAd, this.c);
        if (appLovinAdView == null) {
            this.e.e("AppLovinAdView", "Unable to process ad click - AppLovinAdView destroyed prematurely");
            return;
        }
        ei eiVar = new ei(this.c);
        if (eiVar.aq() && !(appLovinAd instanceof com.applovin.impl.sdk.ar)) {
            this.e.e("AppLovinAdView", "Unable to process ad click - EmptyAd is not supported.");
            return;
        }
        com.applovin.impl.sdk.ar arVar = (com.applovin.impl.sdk.ar) appLovinAd;
        if (!eiVar.z() || uri == null) {
            this.d.trackAndLaunchClick(arVar, str, appLovinAdView, this, uri);
        } else {
            a(arVar, appLovinAdView, uri);
        }
    }

    @Override // com.applovin.adview.AdViewController
    public void contractAd() {
        a(new d(this));
    }

    @Override // com.applovin.adview.AdViewController
    public void destroy() {
        if (this.l != null && this.s != null) {
            contractAd();
        }
        b();
    }

    public void dismissInterstitialIfRequired() {
        if ((this.a instanceof AppLovinInterstitialActivity) && (this.p instanceof com.applovin.impl.sdk.ar)) {
            boolean z = ((com.applovin.impl.sdk.ar) this.p).O() == com.applovin.impl.sdk.as.b;
            AppLovinInterstitialActivity appLovinInterstitialActivity = (AppLovinInterstitialActivity) this.a;
            if (z && appLovinInterstitialActivity.getPoststitialWasDisplayed()) {
                appLovinInterstitialActivity.dismiss();
            }
        }
    }

    @Override // com.applovin.adview.AdViewController
    public void expandAd() {
        a(new b(this));
    }

    public AppLovinAdViewEventListener getAdViewEventListener() {
        return this.B;
    }

    public n getAdWebView() {
        return this.l;
    }

    public AppLovinAd getCurrentAd() {
        return this.p;
    }

    public AppLovinAdView getParentView() {
        return (AppLovinAdView) this.b;
    }

    public AppLovinSdk getSdk() {
        return this.c;
    }

    @Override // com.applovin.adview.AdViewController
    public AppLovinAdSize getSize() {
        return this.f;
    }

    @Override // com.applovin.adview.AdViewController
    public String getZoneId() {
        return this.g;
    }

    @Override // com.applovin.adview.AdViewController
    public void initializeAdView(AppLovinAdView appLovinAdView, Context context, AppLovinAdSize appLovinAdSize, String str, AppLovinSdk appLovinSdk, AttributeSet attributeSet) {
        AppLovinAdSize appLovinAdSizeA;
        if (appLovinAdView == null) {
            throw new IllegalArgumentException("No parent view specified");
        }
        if (context == null) {
            Log.e(AppLovinLogger.SDK_TAG, "Unable to build AppLovinAdView: no context provided. Please use a different constructor for this view.");
            return;
        }
        if (appLovinAdSize == null) {
            appLovinAdSizeA = l.a(attributeSet);
            if (appLovinAdSizeA == null) {
                appLovinAdSizeA = AppLovinAdSize.BANNER;
            }
        } else {
            appLovinAdSizeA = appLovinAdSize;
        }
        AppLovinSdk appLovinSdk2 = appLovinSdk == null ? AppLovinSdk.getInstance(context) : appLovinSdk;
        if (appLovinSdk2 == null || appLovinSdk2.hasCriticalErrors()) {
            return;
        }
        a(appLovinAdView, appLovinSdk2, appLovinAdSizeA, str, context);
        if (l.b(attributeSet)) {
            loadNextAd();
        }
    }

    @Override // com.applovin.adview.AdViewController
    public boolean isAdReadyToDisplay() {
        return !TextUtils.isEmpty(this.g) ? this.d.hasPreloadedAdForZoneId(this.g) : this.d.hasPreloadedAd(this.f);
    }

    @Override // com.applovin.adview.AdViewController
    public boolean isAutoDestroy() {
        return this.w;
    }

    public boolean isForegroundClickInvalidated() {
        return this.D;
    }

    @Override // com.applovin.adview.AdViewController
    public void loadNextAd() {
        if (this.c == null || this.k == null || this.a == null || !this.v) {
            Log.i(AppLovinLogger.SDK_TAG, "Unable to load next ad: AppLovinAdView is not initialized.");
        } else if (TextUtils.isEmpty(this.g)) {
            this.d.loadNextAd(this.f, this.k);
        } else {
            this.d.loadNextAdForZoneId(this.g, this.k);
        }
    }

    public void onAdHtmlLoaded(WebView webView) {
        if (this.p instanceof com.applovin.impl.sdk.ar) {
            webView.setVisibility(0);
            try {
                if (this.p == this.q || this.A == null) {
                    return;
                }
                this.q = this.p;
                com.applovin.impl.sdk.bz.a(this.A, this.p, this.c);
            } catch (Throwable th) {
                this.e.userError("AppLovinAdView", "Exception while notifying ad display listener", th);
            }
        }
    }

    @Override // com.applovin.adview.AdViewController
    public void onDetachedFromWindow() {
        if (this.v) {
            if (this.p != this.m) {
                com.applovin.impl.sdk.bz.b(this.A, this.p, this.c);
            }
            if (this.l == null || this.s == null) {
                this.e.d("AppLovinAdView", "onDetachedFromWindowCalled without an expanded ad present");
            } else {
                this.e.d("AppLovinAdView", "onDetachedFromWindowCalled with expanded ad present");
                if (new ei(this.c).am()) {
                    contractAd();
                } else {
                    c();
                }
            }
            if (this.w) {
                b();
            }
        }
    }

    @Override // com.applovin.adview.AdViewController
    public void onVisibilityChanged(int i) {
        if (this.v && this.w) {
            if (i == 8 || i == 4) {
                pause();
            } else if (i == 0) {
                resume();
            }
        }
    }

    @Override // com.applovin.adview.AdViewController
    public void pause() {
        if (this.v) {
            if (new ei(this.c).an()) {
                this.d.removeAdUpdateListener(this.k, getSize());
            }
            AppLovinAd appLovinAd = this.p;
            renderAd(this.m, this.h);
            if (appLovinAd != null) {
                this.u.set(appLovinAd);
            }
            this.x = true;
        }
    }

    public void removeClickTrackingOverlay() {
        if (this.r == null) {
            this.e.d("AppLovinAdView", "Asked to remove an overlay when none existed. Skipping...");
            return;
        }
        ViewParent parent = this.r.getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) parent).removeView(this.r);
        this.r = null;
    }

    @Override // com.applovin.adview.AdViewController
    public void renderAd(AppLovinAd appLovinAd) {
        renderAd(appLovinAd, null);
    }

    @Override // com.applovin.adview.AdViewController
    public void renderAd(AppLovinAd appLovinAd, String str) {
        if (appLovinAd == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (!this.v) {
            Log.i(AppLovinLogger.SDK_TAG, "Unable to render ad: AppLovinAdView is not initialized.");
            return;
        }
        AppLovinAd appLovinAdA = gh.a(appLovinAd, this.c);
        if (appLovinAdA == null || appLovinAdA == this.p) {
            if (appLovinAdA == null) {
                this.e.w("AppLovinAdView", "Unable to render ad: " + appLovinAdA + ". Internal inconsistency error.");
                return;
            } else {
                this.e.w("AppLovinAdView", "Ad #" + appLovinAdA.getAdIdNumber() + " is already showing, ignoring");
                return;
            }
        }
        this.e.d("AppLovinAdView", "Rendering ad #" + appLovinAdA.getAdIdNumber() + " (" + appLovinAdA.getSize() + ") over placement: " + str);
        if (!(this.p instanceof com.applovin.impl.sdk.av)) {
            com.applovin.impl.sdk.bz.b(this.A, this.p, this.c);
            if (!(appLovinAdA instanceof com.applovin.impl.sdk.av) && appLovinAdA.getSize() != AppLovinAdSize.INTERSTITIAL) {
                e();
            }
        }
        this.u.set(null);
        this.q = null;
        this.p = appLovinAdA;
        this.h = str;
        if (appLovinAdA.getSize() == this.f) {
            if (!(appLovinAdA instanceof com.applovin.impl.sdk.av) && this.s != null) {
                if (new ei(this.c).al()) {
                    d();
                    this.e.d("AppLovinAdView", "Fade out the old ad scheduled");
                } else {
                    c();
                }
            }
            if (!(appLovinAdA instanceof com.applovin.impl.sdk.av) || (this.s == null && this.t == null)) {
                a(this.n);
            } else {
                this.e.d("AppLovinAdView", "ignoring empty ad render with expanded ad");
            }
        }
    }

    @Override // com.applovin.adview.AdViewController
    public void resume() {
        if (this.v) {
            if (this.y && new ei(this.c).an()) {
                this.d.addAdUpdateListener(this.k, this.f);
            }
            AppLovinAd andSet = this.u.getAndSet(null);
            if (andSet != null) {
                renderAd(andSet, this.h);
            }
            this.x = false;
        }
    }

    @Override // com.applovin.adview.AdViewController
    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        this.C = appLovinAdClickListener;
    }

    @Override // com.applovin.adview.AdViewController
    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.A = appLovinAdDisplayListener;
    }

    @Override // com.applovin.adview.AdViewController
    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.z = appLovinAdLoadListener;
    }

    @Override // com.applovin.adview.AdViewController
    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
    }

    @Override // com.applovin.adview.AdViewController
    public void setAdViewEventListener(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        this.B = appLovinAdViewEventListener;
    }

    @Override // com.applovin.adview.AdViewController
    public void setAutoDestroy(boolean z) {
        this.w = z;
    }

    public void setIsForegroundClickInvalidated(boolean z) {
        this.D = z;
    }

    public void setStatsManagerHelper(com.applovin.impl.sdk.f fVar) {
        this.l.a(fVar);
    }
}
