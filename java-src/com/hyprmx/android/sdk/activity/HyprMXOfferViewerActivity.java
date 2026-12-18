package com.hyprmx.android.sdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import com.hyprmx.android.sdk.api.data.Offer;
import com.hyprmx.android.sdk.utility.HyprMXConstants;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class HyprMXOfferViewerActivity extends Activity implements HyprMXBaseViewController.a {
    public static final int PERMISSIONS_REQUEST_EXTERNAL_STORAGE_CAMERA = 2;
    public static final int PERMISSIONS_REQUEST_EXTERNAL_STORAGE_MRAID_STORE_PICTURE = 1;
    HyprMXBaseViewController a;

    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXOfferViewerActivity() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXOfferViewerActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXOfferViewerActivity;-><init>()V");
    }

    public static Serializable safedk_Intent_getSerializableExtra_3e67601d4fb9fa07541e7aac144ad4d5(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
        return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.hyprmx");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXOfferViewerActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXOfferViewerActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_HyprMXOfferViewerActivity_onCreate_92abfb5734c116e14fb1402db48858c8(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXOfferViewerActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXOfferViewerActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXOfferViewerActivity;->onDestroy()V");
        safedk_HyprMXOfferViewerActivity_onDestroy_967d9b268c6ed3fe2118e9efadf8383c();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXOfferViewerActivity;->onDestroy()V");
    }

    private HyprMXOfferViewerActivity(StartTimeStats p1) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXOfferViewerActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/activity/HyprMXOfferViewerActivity;-><init>()V")) {
        }
    }

    protected void safedk_HyprMXOfferViewerActivity_onCreate_92abfb5734c116e14fb1402db48858c8(Bundle p0) {
        HyprMXBaseViewController hyprMXOfferWebViewController;
        super.onCreate(p0);
        HyprMXLog.d("onCreate");
        getWindow().getDecorView().setSystemUiVisibility(5380);
        Offer offer = (Offer) safedk_Intent_getSerializableExtra_3e67601d4fb9fa07541e7aac144ad4d5(getIntent(), HyprMXConstants.OFFER_KEY);
        if (this.a == null) {
            try {
                if (offer.type == null) {
                    throw new IllegalStateException("Offer type null");
                }
                if (offer.type.equals("web_traffic")) {
                    hyprMXOfferWebViewController = new HyprMXWebTrafficViewController(this, p0, offer, this, DependencyHolder.getInstance().a, DependencyHolder.getInstance().getWebView(this), DependencyHolder.getInstance().getHandler(), DependencyHolder.getInstance().getOfferJSInterface(), DependencyHolder.getInstance().a());
                } else if (offer.type.equals("vast_video")) {
                    hyprMXOfferWebViewController = new HyprMXVastViewController(this, p0, offer, DependencyHolder.getInstance().a, DependencyHolder.getInstance().b, DependencyHolder.getInstance().getHandler(), this);
                } else if (offer.type.equals("mraid")) {
                    if (DependencyHolder.getInstance().getMraidPreloadManager() == null) {
                        throw new IllegalStateException();
                    }
                    if (DependencyHolder.getInstance().getMraidPreloadManager().getWebView() != null) {
                        HyprMXLog.d("Displaying preloaded mraid offer in WebView.");
                        HyprMXMraidViewController.mraidDisplayType = HyprMXMraidViewController.MraidDisplayType.PRELOADED_DISPLAYED;
                    } else {
                        HyprMXLog.d("Displaying NON preloaded mraid offer in WebView.");
                        HyprMXMraidViewController.mraidDisplayType = HyprMXMraidViewController.MraidDisplayType.NON_PRELOADED_DISPLAYED;
                    }
                    hyprMXOfferWebViewController = new HyprMXMraidViewController(this, p0, offer, this, DependencyHolder.getInstance().a, DependencyHolder.getInstance().getWebView(this), DependencyHolder.getInstance().getHandler(), DependencyHolder.getInstance().getOfferJSInterface(), DependencyHolder.getInstance().getMraidJSInterface(), DependencyHolder.getInstance().a(), HyprMXMraidViewController.mraidDisplayType);
                } else {
                    hyprMXOfferWebViewController = new HyprMXOfferWebViewController(this, p0, offer, this, DependencyHolder.getInstance().a, DependencyHolder.getInstance().getWebView(this), DependencyHolder.getInstance().getHandler(), DependencyHolder.getInstance().getOfferJSInterface(), DependencyHolder.getInstance().a());
                }
                this.a = hyprMXOfferWebViewController;
            } catch (IllegalStateException e) {
                setResult(2, getIntent());
                finish();
                return;
            }
        }
        this.a.a();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        if (this.a != null) {
            this.a.a(outState);
        }
        super.onSaveInstanceState(outState);
    }

    @Override // android.app.Activity
    protected void onResume() {
        HyprMXLog.d("onResume");
        super.onResume();
        if (this.a != null) {
            this.a.b();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        HyprMXLog.d("onPause");
        if (this.a != null) {
            this.a.d();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onStop() {
        if (this.a != null) {
            this.a.e();
        }
        super.onStop();
    }

    protected void safedk_HyprMXOfferViewerActivity_onDestroy_967d9b268c6ed3fe2118e9efadf8383c() {
        HyprMXLog.d("onDestroy");
        if (this.a != null) {
            this.a.g();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.a != null) {
            this.a.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            getWindow().getDecorView().setSystemUiVisibility(5380);
            if (this.a != null) {
                this.a.h();
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (this.a != null) {
            this.a.h();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (grantResults.length > 0 && grantResults[0] == 0) {
            this.a.a(requestCode);
        } else {
            this.a.b(requestCode);
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController.a
    public void onSetRequestedOrientation(int requestedOrientation) {
        setRequestedOrientation(requestedOrientation);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (this.a != null) {
            this.a.a(requestCode, resultCode, data);
        }
    }
}
