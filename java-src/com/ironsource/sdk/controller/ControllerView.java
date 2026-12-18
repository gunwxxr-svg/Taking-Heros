package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ironsource.environment.DeviceStatus;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.handlers.BackButtonHandler;
import com.ironsource.sdk.listeners.OnWebViewChangeListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes3.dex */
public class ControllerView extends FrameLayout implements OnWebViewChangeListener {
    private Context mContext;
    private IronSourceWebView mWebViewController;

    /* JADX WARN: Illegal instructions before constructor call */
    public ControllerView(Context context) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ ViewGroup access$000(ControllerView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->access$000(Lcom/ironsource/sdk/controller/ControllerView;)Landroid/view/ViewGroup;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (ViewGroup) DexBridge.generateEmptyObject("Landroid/view/ViewGroup;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->access$000(Lcom/ironsource/sdk/controller/ControllerView;)Landroid/view/ViewGroup;");
        ViewGroup windowDecorViewGroup = x0.getWindowDecorViewGroup();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->access$000(Lcom/ironsource/sdk/controller/ControllerView;)Landroid/view/ViewGroup;");
        return windowDecorViewGroup;
    }

    private void addViewToWindow() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->addViewToWindow()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->addViewToWindow()V");
            safedk_ControllerView_addViewToWindow_deafb6962e8c5dfdae02cc91eb559de0();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->addViewToWindow()V");
        }
    }

    private int getNavigationBarPadding() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->getNavigationBarPadding()I");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->getNavigationBarPadding()I");
        int iSafedk_ControllerView_getNavigationBarPadding_b5b0d58b374d2fb1223d123f18863cf6 = safedk_ControllerView_getNavigationBarPadding_b5b0d58b374d2fb1223d123f18863cf6();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->getNavigationBarPadding()I");
        return iSafedk_ControllerView_getNavigationBarPadding_b5b0d58b374d2fb1223d123f18863cf6;
    }

    private int getStatusBarHeight() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->getStatusBarHeight()I");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->getStatusBarHeight()I");
        int iSafedk_ControllerView_getStatusBarHeight_778570617562abe35d9eb44f9adafd99 = safedk_ControllerView_getStatusBarHeight_778570617562abe35d9eb44f9adafd99();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->getStatusBarHeight()I");
        return iSafedk_ControllerView_getStatusBarHeight_778570617562abe35d9eb44f9adafd99;
    }

    private int getStatusBarPadding() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->getStatusBarPadding()I");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->getStatusBarPadding()I");
        int iSafedk_ControllerView_getStatusBarPadding_6123fdc3a3d2f67a94ba307f9e235d36 = safedk_ControllerView_getStatusBarPadding_6123fdc3a3d2f67a94ba307f9e235d36();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->getStatusBarPadding()I");
        return iSafedk_ControllerView_getStatusBarPadding_6123fdc3a3d2f67a94ba307f9e235d36;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getWindowDecorViewGroup() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->getWindowDecorViewGroup()Landroid/view/ViewGroup;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (ViewGroup) DexBridge.generateEmptyObject("Landroid/view/ViewGroup;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->getWindowDecorViewGroup()Landroid/view/ViewGroup;");
        ViewGroup viewGroupSafedk_ControllerView_getWindowDecorViewGroup_b9a12a2edce0b4a565a24b072de43996 = safedk_ControllerView_getWindowDecorViewGroup_b9a12a2edce0b4a565a24b072de43996();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->getWindowDecorViewGroup()Landroid/view/ViewGroup;");
        return viewGroupSafedk_ControllerView_getWindowDecorViewGroup_b9a12a2edce0b4a565a24b072de43996;
    }

    private void removeViewFromWindow() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->removeViewFromWindow()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->removeViewFromWindow()V");
            safedk_ControllerView_removeViewFromWindow_67853bb5fc05a528aa75c00f1841d239();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->removeViewFromWindow()V");
        }
    }

    private void setPaddingByOrientation(int statusBarHeight, int navigationBarSize) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->setPaddingByOrientation(II)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->setPaddingByOrientation(II)V");
            safedk_ControllerView_setPaddingByOrientation_1aa86db924f6319f0900cd694ad32486(statusBarHeight, navigationBarSize);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->setPaddingByOrientation(II)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled(b.e)) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->onAttachedToWindow()V");
        safedk_ControllerView_onAttachedToWindow_c450d4183ea6d1ea5cabbdaefbaa05a8();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->onAttachedToWindow()V");
    }

    @Override // com.ironsource.sdk.listeners.OnWebViewChangeListener
    public boolean onBackButtonPressed() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->onBackButtonPressed()Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->onBackButtonPressed()Z");
        boolean zSafedk_ControllerView_onBackButtonPressed_1783db0b5bd251a4ec99415137aecefe = safedk_ControllerView_onBackButtonPressed_1783db0b5bd251a4ec99415137aecefe();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->onBackButtonPressed()Z");
        return zSafedk_ControllerView_onBackButtonPressed_1783db0b5bd251a4ec99415137aecefe;
    }

    @Override // com.ironsource.sdk.listeners.OnWebViewChangeListener
    public void onCloseRequested() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->onCloseRequested()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->onCloseRequested()V");
            safedk_ControllerView_onCloseRequested_dd3b5fcc7101682b5c6924eedfaac315();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->onCloseRequested()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled(b.e)) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->onDetachedFromWindow()V");
        safedk_ControllerView_onDetachedFromWindow_855ee36f72d49374bc0689dd532765f1();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->onDetachedFromWindow()V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.e)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.ironsource.sdk.listeners.OnWebViewChangeListener
    public void onOrientationChanged(String orientation, int rotation) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->onOrientationChanged(Ljava/lang/String;I)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->onOrientationChanged(Ljava/lang/String;I)V");
            safedk_ControllerView_onOrientationChanged_550cbb6a0c72f1050421166a0a9f3861(orientation, rotation);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->onOrientationChanged(Ljava/lang/String;I)V");
        }
    }

    public void showInterstitial(IronSourceWebView webView) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;->showInterstitial(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerView;->showInterstitial(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
            safedk_ControllerView_showInterstitial_295439756520a7181bf47c3be6c6b576(webView);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerView;->showInterstitial(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ControllerView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.supersonicads|Lcom/ironsource/sdk/controller/ControllerView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.mContext = p1;
        setClickable(true);
    }

    public void safedk_ControllerView_showInterstitial_295439756520a7181bf47c3be6c6b576(IronSourceWebView p0) {
        this.mWebViewController = p0;
        this.mWebViewController.setOnWebViewControllerChangeListener(this);
        this.mWebViewController.requestFocus();
        this.mContext = this.mWebViewController.getCurrentActivityContext();
        setPaddingByOrientation(getStatusBarPadding(), getNavigationBarPadding());
        addViewToWindow();
    }

    protected void safedk_ControllerView_onAttachedToWindow_c450d4183ea6d1ea5cabbdaefbaa05a8() {
        super.onAttachedToWindow();
        this.mWebViewController.resume();
        this.mWebViewController.viewableChange(true, Constants.ParametersKeys.MAIN);
    }

    protected void safedk_ControllerView_onDetachedFromWindow_855ee36f72d49374bc0689dd532765f1() {
        super.onDetachedFromWindow();
        this.mWebViewController.pause();
        this.mWebViewController.viewableChange(false, Constants.ParametersKeys.MAIN);
        if (this.mWebViewController != null) {
            this.mWebViewController.setState(IronSourceWebView.State.Gone);
            this.mWebViewController.removeVideoEventsListener();
        }
        removeAllViews();
    }

    private void safedk_ControllerView_addViewToWindow_deafb6962e8c5dfdae02cc91eb559de0() {
        Activity activity = (Activity) this.mContext;
        activity.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.ControllerView.1
            @Override // java.lang.Runnable
            public void run() {
                ControllerView controllerView;
                ViewGroup decorView = ControllerView.access$000(ControllerView.this);
                if (decorView == null || (controllerView = ControllerView.this) == null) {
                    return;
                }
                decorView.addView(controllerView);
            }
        });
    }

    private void safedk_ControllerView_removeViewFromWindow_67853bb5fc05a528aa75c00f1841d239() {
        Activity activity = (Activity) this.mContext;
        activity.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.ControllerView.2
            @Override // java.lang.Runnable
            public void run() {
                ViewGroup decorView = ControllerView.access$000(ControllerView.this);
                if (decorView != null) {
                    decorView.removeView(ControllerView.this);
                }
            }
        });
    }

    private ViewGroup safedk_ControllerView_getWindowDecorViewGroup_b9a12a2edce0b4a565a24b072de43996() {
        Activity activity = (Activity) this.mContext;
        if (activity != null) {
            return (ViewGroup) activity.getWindow().getDecorView();
        }
        return null;
    }

    private void safedk_ControllerView_setPaddingByOrientation_1aa86db924f6319f0900cd694ad32486(int p0, int p1) {
        try {
            if (this.mContext != null) {
                int orientation = DeviceStatus.getDeviceOrientation(this.mContext);
                if (orientation == 1) {
                    setPadding(0, p0, 0, p1);
                } else if (orientation == 2) {
                    setPadding(0, p0, p1, 0);
                }
            }
        } catch (Exception e) {
        }
    }

    private int safedk_ControllerView_getStatusBarPadding_6123fdc3a3d2f67a94ba307f9e235d36() {
        Activity activity = (Activity) this.mContext;
        boolean isFullScreen = (activity.getWindow().getAttributes().flags & 1024) != 0;
        if (isFullScreen) {
            return 0;
        }
        int top = getStatusBarHeight();
        if (top <= 0) {
            top = 0;
        }
        return top;
    }

    private int safedk_ControllerView_getStatusBarHeight_778570617562abe35d9eb44f9adafd99() {
        int resourceId;
        try {
            if (this.mContext == null || (resourceId = this.mContext.getResources().getIdentifier("status_bar_height", "dimen", "android")) <= 0) {
                return 0;
            }
            int result = this.mContext.getResources().getDimensionPixelSize(resourceId);
            return result;
        } catch (Exception e) {
            return 0;
        }
    }

    private int safedk_ControllerView_getNavigationBarPadding_b5b0d58b374d2fb1223d123f18863cf6() {
        int i = 0;
        Activity activity = (Activity) this.mContext;
        try {
            if (Build.VERSION.SDK_INT > 9) {
                Rect screenRect = new Rect();
                activity.getWindow().getDecorView().getDrawingRect(screenRect);
                Rect visibleFrame = new Rect();
                activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(visibleFrame);
                int orientation = DeviceStatus.getDeviceOrientation(activity);
                if (orientation == 1) {
                    if (screenRect.bottom - visibleFrame.bottom > 0) {
                        i = screenRect.bottom - visibleFrame.bottom;
                    }
                } else if (screenRect.right - visibleFrame.right > 0) {
                    i = screenRect.right - visibleFrame.right;
                }
            }
        } catch (Exception e) {
        }
        return i;
    }

    public void safedk_ControllerView_onCloseRequested_dd3b5fcc7101682b5c6924eedfaac315() {
        removeViewFromWindow();
    }

    public void safedk_ControllerView_onOrientationChanged_550cbb6a0c72f1050421166a0a9f3861(String p0, int p1) {
    }

    public boolean safedk_ControllerView_onBackButtonPressed_1783db0b5bd251a4ec99415137aecefe() {
        return BackButtonHandler.getInstance().handleBackButton((Activity) this.mContext);
    }
}
