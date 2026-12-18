package com.smaato.soma.interstitial;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.BannerStateListener;
import com.smaato.soma.BaseView;
import com.smaato.soma.CrashReportTemplate;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class InterstitialActivity extends BaseActivity implements BannerStateListener {
    private boolean shouldCallOnClose;

    /* JADX WARN: Illegal instructions before constructor call */
    public InterstitialActivity() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialActivity;-><init>()V");
    }

    @Override // com.smaato.soma.interstitial.BaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.smaato");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.smaato.soma.interstitial.BaseActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_InterstitialActivity_onCreate_baf8fe53f1300f2c8db082d6ac52f742(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/InterstitialActivity;->onDestroy()V");
        safedk_InterstitialActivity_onDestroy_55cda0b9ac820af40fca6aec75153766();
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/InterstitialActivity;->onDestroy()V");
    }

    private InterstitialActivity(StartTimeStats p1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/InterstitialActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/interstitial/InterstitialActivity;-><init>()V")) {
            this.shouldCallOnClose = true;
        }
    }

    protected void safedk_InterstitialActivity_onCreate_baf8fe53f1300f2c8db082d6ac52f742(Bundle p0) {
        super.onCreate(p0);
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.InterstitialActivity.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                WeakReference<InterstitialActivity> activityWeakRef = new WeakReference<>(InterstitialActivity.this);
                Interstitial.getBanner().setContext(activityWeakRef.get());
                Interstitial.getBanner().setBannerStateListener(InterstitialActivity.this);
                try {
                    RelativeLayout layout = InterstitialActivity.this.getLayout();
                    InterstitialBannerView banner = Interstitial.getBanner();
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    if (banner != null) {
                        layout.addView(banner, layoutParams);
                    }
                } catch (Throwable th) {
                    RelativeLayout layout2 = InterstitialActivity.this.getLayout();
                    InterstitialBannerView banner2 = Interstitial.getBanner();
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                    if (banner2 != null) {
                        layout2.addView(banner2, layoutParams2);
                    }
                }
                InterstitialActivity.this.addSkipButtonButton();
                return null;
            }
        }.execute();
    }

    @Override // com.smaato.soma.BannerStateListener
    public void onWillOpenLandingPage(BaseView sender) {
        Interstitial.getInterstitialAdDispatcher().dispatchOnWillOpenLandingPage();
    }

    @Override // com.smaato.soma.BannerStateListener
    public void onWillCloseLandingPage(BaseView sender) {
        if (this.shouldCallOnClose) {
            Interstitial.getInterstitialAdDispatcher().dispatchOnWillClose();
            this.shouldCallOnClose = false;
        }
        finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.shouldCallOnClose) {
            Interstitial.getInterstitialAdDispatcher().dispatchOnWillClose();
            this.shouldCallOnClose = false;
        }
        super.onBackPressed();
    }

    protected void safedk_InterstitialActivity_onDestroy_55cda0b9ac820af40fca6aec75153766() {
        if (this.shouldCallOnClose) {
            Interstitial.getInterstitialAdDispatcher().dispatchOnWillClose();
            this.shouldCallOnClose = false;
        }
        super.onDestroy();
    }

    protected void setShouldCallOnClose(boolean shouldCallOnClose) {
        this.shouldCallOnClose = shouldCallOnClose;
    }

    @Override // android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Interstitial.getInterstitialAdDispatcher().dispatchOnWillClose();
        this.shouldCallOnClose = false;
    }
}
