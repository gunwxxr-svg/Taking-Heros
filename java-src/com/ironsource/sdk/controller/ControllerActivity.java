package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.environment.DeviceStatus;
import com.ironsource.sdk.agent.IronSourceAdsPublisherAgent;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.data.AdUnitsState;
import com.ironsource.sdk.data.SSAEnums;
import com.ironsource.sdk.handlers.BackButtonHandler;
import com.ironsource.sdk.listeners.OnWebViewChangeListener;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes5.dex */
public class ControllerActivity extends Activity implements OnWebViewChangeListener, VideoEventsListener {
    private static final String TAG = null;
    private static final int WEB_VIEW_VIEW_ID = 1;
    final RelativeLayout.LayoutParams MATCH_PARENT_LAYOUT_PARAMS;
    private boolean calledFromOnCreate;
    public int currentRequestedRotation;
    private final Runnable decorViewSettings;
    private RelativeLayout mContainer;
    private boolean mIsImmersive;
    private String mProductType;
    private AdUnitsState mState;
    private Handler mUiThreadHandler;
    private IronSourceWebView mWebViewController;
    private FrameLayout mWebViewFrameContainer;

    static {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerActivity;-><clinit>()V");
            safedk_ControllerActivity_clinit_7791336bc414018c3573f4def0b23755();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ControllerActivity() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerActivity;-><init>()V");
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.e);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(b.e)) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_ControllerActivity_onCreate_469413ac461e1898bf4288dcea1903af(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(b.e)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/ControllerActivity;->onDestroy()V");
        safedk_ControllerActivity_onDestroy_3a848dde35b860261200a861110ac4df();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/ControllerActivity;->onDestroy()V");
    }

    private ControllerActivity(StartTimeStats p1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/ControllerActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.supersonicads|Lcom/ironsource/sdk/controller/ControllerActivity;-><init>()V")) {
            this.currentRequestedRotation = -1;
            this.mIsImmersive = false;
            this.mUiThreadHandler = new Handler();
            this.decorViewSettings = new Runnable() { // from class: com.ironsource.sdk.controller.ControllerActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    ControllerActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(ControllerActivity.this.mIsImmersive));
                }
            };
            this.MATCH_PARENT_LAYOUT_PARAMS = new RelativeLayout.LayoutParams(-1, -1);
            this.calledFromOnCreate = false;
        }
    }

    static void safedk_ControllerActivity_clinit_7791336bc414018c3573f4def0b23755() {
        TAG = ControllerActivity.class.getSimpleName();
    }

    protected void safedk_ControllerActivity_onCreate_469413ac461e1898bf4288dcea1903af(Bundle p0) {
        super.onCreate(p0);
        try {
            com.ironsource.sdk.utils.Logger.i(TAG, "onCreate");
            hideActivityTitle();
            hideActivtiyStatusBar();
            IronSourceAdsPublisherAgent ssaPubAgt = IronSourceAdsPublisherAgent.getInstance(this);
            this.mWebViewController = ssaPubAgt.getWebViewController();
            this.mWebViewController.setId(1);
            this.mWebViewController.setOnWebViewControllerChangeListener(this);
            this.mWebViewController.setVideoEventsListener(this);
            Intent intent = getIntent();
            this.mProductType = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, Constants.ParametersKeys.PRODUCT_TYPE);
            this.mIsImmersive = safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(intent, Constants.ParametersKeys.IMMERSIVE, false);
            if (this.mIsImmersive) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.ironsource.sdk.controller.ControllerActivity.2
                    @Override // android.view.View.OnSystemUiVisibilityChangeListener
                    public void onSystemUiVisibilityChange(int visibility) {
                        if ((visibility & 4098) == 0) {
                            ControllerActivity.this.mUiThreadHandler.removeCallbacks(ControllerActivity.this.decorViewSettings);
                            ControllerActivity.this.mUiThreadHandler.postDelayed(ControllerActivity.this.decorViewSettings, 500L);
                        }
                    }
                });
                runOnUiThread(this.decorViewSettings);
            }
            if (!TextUtils.isEmpty(this.mProductType) && SSAEnums.ProductType.OfferWall.toString().equalsIgnoreCase(this.mProductType)) {
                if (p0 != null) {
                    AdUnitsState state = (AdUnitsState) p0.getParcelable("state");
                    if (state != null) {
                        this.mState = state;
                        this.mWebViewController.restoreState(state);
                    }
                    finish();
                } else {
                    this.mState = this.mWebViewController.getSavedState();
                }
            }
            this.mContainer = new RelativeLayout(this);
            setContentView(this.mContainer, this.MATCH_PARENT_LAYOUT_PARAMS);
            this.mWebViewFrameContainer = this.mWebViewController.getLayout();
            View view = this.mContainer.findViewById(1);
            if (view == null && this.mWebViewFrameContainer.getParent() != null) {
                this.calledFromOnCreate = true;
                finish();
            }
            initOrientationState();
        } catch (Exception e) {
            e.printStackTrace();
            finish();
        }
    }

    private void initOrientationState() {
        Intent intent = getIntent();
        String orientation = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, Constants.ParametersKeys.ORIENTATION_SET_FLAG);
        int rotation = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, Constants.ParametersKeys.ROTATION_SET_FLAG, 0);
        handleOrientationState(orientation, rotation);
    }

    private void handleOrientationState(String orientation, int rotation) {
        if (orientation != null) {
            if ("landscape".equalsIgnoreCase(orientation)) {
                setInitiateLandscapeOrientation();
                return;
            }
            if ("portrait".equalsIgnoreCase(orientation)) {
                setInitiatePortraitOrientation();
                return;
            }
            if ("device".equalsIgnoreCase(orientation)) {
                if (DeviceStatus.isDeviceOrientationLocked(this)) {
                    setRequestedOrientation(1);
                }
            } else if (getRequestedOrientation() == -1) {
                setRequestedOrientation(4);
            }
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (!TextUtils.isEmpty(this.mProductType) && SSAEnums.ProductType.OfferWall.toString().equalsIgnoreCase(this.mProductType)) {
            this.mState.setShouldRestore(true);
            outState.putParcelable("state", this.mState);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        com.ironsource.sdk.utils.Logger.i(TAG, "onResume");
        RelativeLayout relativeLayout = this.mContainer;
        FrameLayout frameLayout = this.mWebViewFrameContainer;
        RelativeLayout.LayoutParams layoutParams = this.MATCH_PARENT_LAYOUT_PARAMS;
        if (frameLayout != null) {
            relativeLayout.addView(frameLayout, layoutParams);
        }
        if (this.mWebViewController != null) {
            this.mWebViewController.registerConnectionReceiver(this);
            this.mWebViewController.resume();
            this.mWebViewController.viewableChange(true, Constants.ParametersKeys.MAIN);
        }
        ((AudioManager) getSystemService("audio")).requestAudioFocus(null, 3, 2);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        com.ironsource.sdk.utils.Logger.i(TAG, "onPause");
        ((AudioManager) getSystemService("audio")).abandonAudioFocus(null);
        if (this.mWebViewController != null) {
            this.mWebViewController.unregisterConnectionReceiver(this);
            this.mWebViewController.pause();
            this.mWebViewController.viewableChange(false, Constants.ParametersKeys.MAIN);
        }
        removeWebViewContainerView();
    }

    protected void safedk_ControllerActivity_onDestroy_3a848dde35b860261200a861110ac4df() {
        super.onDestroy();
        com.ironsource.sdk.utils.Logger.i(TAG, "onDestroy");
        if (this.calledFromOnCreate) {
            removeWebViewContainerView();
        }
        if (this.mWebViewController != null) {
            this.mWebViewController.setState(IronSourceWebView.State.Gone);
            this.mWebViewController.removeVideoEventsListener();
            this.mWebViewController.notifyLifeCycle(this.mProductType, "onDestroy");
        }
    }

    private void removeWebViewContainerView() {
        if (this.mContainer != null) {
            ViewGroup parent = (ViewGroup) this.mWebViewFrameContainer.getParent();
            View view = parent.findViewById(1);
            if (view != null) {
                parent.removeView(this.mWebViewFrameContainer);
            }
        }
    }

    @Override // com.ironsource.sdk.listeners.OnWebViewChangeListener
    public void onCloseRequested() {
        finish();
    }

    @Override // com.ironsource.sdk.listeners.OnWebViewChangeListener
    public void onOrientationChanged(String orientation, int rotation) {
        handleOrientationState(orientation, rotation);
    }

    @Override // com.ironsource.sdk.listeners.OnWebViewChangeListener
    public boolean onBackButtonPressed() {
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.ironsource.sdk.utils.Logger.i(TAG, "onBackPressed");
        boolean isHandled = BackButtonHandler.getInstance().handleBackButton(this);
        if (!isHandled) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        com.ironsource.sdk.utils.Logger.i(TAG, "onUserLeaveHint");
    }

    private void hideActivityTitle() {
        requestWindowFeature(1);
    }

    private void hideActivtiyStatusBar() {
        getWindow().setFlags(1024, 1024);
    }

    private void keepScreenOn() {
        runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.ControllerActivity.3
            @Override // java.lang.Runnable
            public void run() {
                ControllerActivity.this.getWindow().addFlags(128);
            }
        });
    }

    private void cancelScreenOn() {
        runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.ControllerActivity.4
            @Override // java.lang.Runnable
            public void run() {
                ControllerActivity.this.getWindow().clearFlags(128);
            }
        });
    }

    private void setInitiateLandscapeOrientation() {
        int rotation = DeviceStatus.getApplicationRotation(this);
        com.ironsource.sdk.utils.Logger.i(TAG, "setInitiateLandscapeOrientation");
        if (rotation == 0) {
            com.ironsource.sdk.utils.Logger.i(TAG, "ROTATION_0");
            setRequestedOrientation(0);
            return;
        }
        if (rotation == 2) {
            com.ironsource.sdk.utils.Logger.i(TAG, "ROTATION_180");
            setRequestedOrientation(8);
        } else if (rotation == 3) {
            com.ironsource.sdk.utils.Logger.i(TAG, "ROTATION_270 Right Landscape");
            setRequestedOrientation(8);
        } else if (rotation == 1) {
            com.ironsource.sdk.utils.Logger.i(TAG, "ROTATION_90 Left Landscape");
            setRequestedOrientation(0);
        } else {
            com.ironsource.sdk.utils.Logger.i(TAG, "No Rotation");
        }
    }

    private void setInitiatePortraitOrientation() {
        int rotation = DeviceStatus.getApplicationRotation(this);
        com.ironsource.sdk.utils.Logger.i(TAG, "setInitiatePortraitOrientation");
        if (rotation == 0) {
            com.ironsource.sdk.utils.Logger.i(TAG, "ROTATION_0");
            setRequestedOrientation(1);
            return;
        }
        if (rotation == 2) {
            com.ironsource.sdk.utils.Logger.i(TAG, "ROTATION_180");
            setRequestedOrientation(9);
        } else if (rotation == 1) {
            com.ironsource.sdk.utils.Logger.i(TAG, "ROTATION_270 Right Landscape");
            setRequestedOrientation(1);
        } else if (rotation == 3) {
            com.ironsource.sdk.utils.Logger.i(TAG, "ROTATION_90 Left Landscape");
            setRequestedOrientation(1);
        } else {
            com.ironsource.sdk.utils.Logger.i(TAG, "No Rotation");
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4 && this.mWebViewController.inCustomView()) {
            this.mWebViewController.hideCustomView();
            return true;
        }
        if (this.mIsImmersive && (keyCode == 25 || keyCode == 24)) {
            this.mUiThreadHandler.removeCallbacks(this.decorViewSettings);
            this.mUiThreadHandler.postDelayed(this.decorViewSettings, 500L);
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int requestedOrientation) {
        if (this.currentRequestedRotation != requestedOrientation) {
            com.ironsource.sdk.utils.Logger.i(TAG, "Rotation: Req = " + requestedOrientation + " Curr = " + this.currentRequestedRotation);
            this.currentRequestedRotation = requestedOrientation;
            super.setRequestedOrientation(requestedOrientation);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (this.mIsImmersive && hasFocus) {
            runOnUiThread(this.decorViewSettings);
        }
    }

    @Override // com.ironsource.sdk.controller.VideoEventsListener
    public void onVideoStarted() {
        toggleKeepScreen(true);
    }

    @Override // com.ironsource.sdk.controller.VideoEventsListener
    public void onVideoPaused() {
        toggleKeepScreen(false);
    }

    @Override // com.ironsource.sdk.controller.VideoEventsListener
    public void onVideoResumed() {
        toggleKeepScreen(true);
    }

    @Override // com.ironsource.sdk.controller.VideoEventsListener
    public void onVideoEnded() {
        toggleKeepScreen(false);
    }

    @Override // com.ironsource.sdk.controller.VideoEventsListener
    public void onVideoStopped() {
        toggleKeepScreen(false);
    }

    public void toggleKeepScreen(boolean screenOn) {
        if (screenOn) {
            keepScreenOn();
        } else {
            cancelScreenOn();
        }
    }
}
