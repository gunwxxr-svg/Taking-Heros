package com.hyprmx.android.sdk.activity;

import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class HyprMXWebView extends WebView {

    @Nullable
    OnVisibilityChangedListener a;
    private boolean b;

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnVisibilityChangedListener {
        void onVisibilityChanged(boolean z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXWebView(Context context) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXWebView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXWebView;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.hyprmx");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public void initializeWebViewSettings(Context context) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXWebView;->initializeWebViewSettings(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXWebView;->initializeWebViewSettings(Landroid/content/Context;)V");
            safedk_HyprMXWebView_initializeWebViewSettings_c1b287a1554994e740b4b9369d6661f4(context);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXWebView;->initializeWebViewSettings(Landroid/content/Context;)V");
        }
    }

    public boolean isVisible() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXWebView;->isVisible()Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXWebView;->isVisible()Z");
        boolean zSafedk_HyprMXWebView_isVisible_a965df3a9f32f184e826db650ef8881a = safedk_HyprMXWebView_isVisible_a965df3a9f32f184e826db650ef8881a();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXWebView;->isVisible()Z");
        return zSafedk_HyprMXWebView_isVisible_a965df3a9f32f184e826db650ef8881a;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onVisibilityChanged(@NonNull View changedView, int visibility) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXWebView;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onVisibilityChanged(changedView, visibility);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXWebView;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_HyprMXWebView_onVisibilityChanged_c24d77a0f993fd33fda6b30552788f4a(changedView, visibility);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXWebView;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private HyprMXWebView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXWebView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/activity/HyprMXWebView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.b = getVisibility() == 0;
        }
    }

    protected void safedk_HyprMXWebView_onVisibilityChanged_c24d77a0f993fd33fda6b30552788f4a(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        boolean z = p1 == 0;
        if (z != this.b) {
            this.b = z;
            if (this.a != null) {
                this.a.onVisibilityChanged(this.b);
            }
        }
    }

    public boolean safedk_HyprMXWebView_isVisible_a965df3a9f32f184e826db650ef8881a() {
        return this.b;
    }

    public void safedk_HyprMXWebView_initializeWebViewSettings_c1b287a1554994e740b4b9369d6661f4(Context p0) {
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setLoadWithOverviewMode(true);
        getSettings().setUseWideViewPort(true);
        getSettings().setDisplayZoomControls(false);
        getSettings().setBuiltInZoomControls(true);
        getSettings().setSupportMultipleWindows(true);
        getSettings().setAppCacheEnabled(true);
        getSettings().setAppCachePath(p0.getCacheDir().getAbsolutePath());
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        if (Build.VERSION.SDK_INT >= 21) {
            getSettings().setMixedContentMode(2);
        }
    }
}
