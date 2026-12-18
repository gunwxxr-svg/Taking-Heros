package com.tapjoy;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.ep;
import com.tapjoy.internal.et;
import com.tapjoy.internal.fp;
import com.tapjoy.internal.gb;
import com.tapjoy.mraid.view.BasicWebView;
import com.tapjoy.mraid.view.MraidView;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class TJAdUnitActivity extends Activity implements View.OnClickListener {
    private static TJAdUnitActivity b;
    private final Handler a;
    private TJAdUnit c;
    private TJPlacementData d;
    private TJAdUnitSaveStateData e;
    private RelativeLayout f;
    private TJCloseButton g;
    private ProgressBar h;
    private boolean i;

    /* JADX WARN: Illegal instructions before constructor call */
    public TJAdUnitActivity() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJAdUnitActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJAdUnitActivity;-><init>()V");
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Serializable safedk_Intent_getSerializableExtra_e7c2878d5e0265a228ab66147416a05c(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
        return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
    }

    public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
        if (p0 == null) {
            return false;
        }
        return p0.hasExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.m);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJAdUnitActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(b.m)) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJAdUnitActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_TJAdUnitActivity_onCreate_29d528554e6ca18a8a5aca16c99b3c44(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJAdUnitActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJAdUnitActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(b.m)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJAdUnitActivity;->onDestroy()V");
        safedk_TJAdUnitActivity_onDestroy_1f139f7460126bca9018d9ca24f74529();
        startTimeStats.stopMeasure("Lcom/tapjoy/TJAdUnitActivity;->onDestroy()V");
    }

    private TJAdUnitActivity(StartTimeStats p1) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJAdUnitActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/TJAdUnitActivity;-><init>()V")) {
            this.a = new Handler(Looper.getMainLooper());
            this.e = new TJAdUnitSaveStateData();
            this.f = null;
            this.i = false;
        }
    }

    protected void safedk_TJAdUnitActivity_onCreate_29d528554e6ca18a8a5aca16c99b3c44(Bundle p0) {
        TapjoyLog.d("TJAdUnitActivity", "TJAdUnitActivity onCreate: " + p0);
        super.onCreate(p0);
        b = this;
        if (p0 != null) {
            this.e = (TJAdUnitSaveStateData) p0.getSerializable("ad_unit_bundle");
            if (this.e != null && this.e.isVideoComplete) {
                TapjoyLog.d("TJAdUnitActivity", "finishing TJAdUnitActivity");
                finish();
                return;
            }
        }
        Bundle bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
        if (bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f != null && bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.getSerializable(TJAdUnitConstants.EXTRA_TJ_PLACEMENT_DATA) != null) {
            this.d = (TJPlacementData) bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.getSerializable(TJAdUnitConstants.EXTRA_TJ_PLACEMENT_DATA);
            if (this.d.getContentViewId() != null) {
                TapjoyConnectCore.viewWillOpen(this.d.getContentViewId(), 1);
            }
            if (TJPlacementManager.a(this.d.getKey()) != null) {
                this.c = TJPlacementManager.a(this.d.getKey()).getAdUnit();
            } else {
                this.c = new TJAdUnit();
                this.c.setAdContentTracker(new ep(this.d.getPlacementName(), this.d.getPlacementType()));
            }
            if (!this.c.hasCalledLoad()) {
                TapjoyLog.d("TJAdUnitActivity", "No content loaded for ad unit -- loading now");
                this.c.load(this.d, false, this);
            }
            this.c.setAdUnitActivity(this);
            if (Build.VERSION.SDK_INT < 11) {
                setTheme(R.style.Theme);
            } else {
                requestWindowFeature(1);
                getWindow().setFlags(1024, 1024);
                getWindow().setFlags(16777216, 16777216);
            }
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            this.f = new RelativeLayout(this);
            this.f.setLayoutParams(layoutParams);
            this.f.setBackgroundColor(0);
            BasicWebView backgroundWebView = this.c.getBackgroundWebView();
            backgroundWebView.setLayoutParams(layoutParams);
            if (backgroundWebView.getParent() != null) {
                ((ViewGroup) backgroundWebView.getParent()).removeView(backgroundWebView);
            }
            MraidView webView = this.c.getWebView();
            webView.setLayoutParams(layoutParams);
            if (webView.getParent() != null) {
                ((ViewGroup) webView.getParent()).removeView(webView);
            }
            VideoView videoView = this.c.getVideoView();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(13);
            videoView.setLayoutParams(layoutParams2);
            if (videoView.getParent() != null) {
                ((ViewGroup) videoView.getParent()).removeView(videoView);
            }
            RelativeLayout relativeLayout = this.f;
            if (backgroundWebView != null) {
                relativeLayout.addView(backgroundWebView);
            }
            RelativeLayout relativeLayout2 = this.f;
            if (videoView != null) {
                relativeLayout2.addView(videoView);
            }
            RelativeLayout relativeLayout3 = this.f;
            if (webView != null) {
                relativeLayout3.addView(webView);
            }
            this.h = new ProgressBar(this, null, R.attr.progressBarStyleLarge);
            if (this.d.hasProgressSpinner()) {
                setProgressSpinnerVisibility(true);
            } else {
                setProgressSpinnerVisibility(false);
            }
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(13);
            this.h.setLayoutParams(layoutParams3);
            RelativeLayout relativeLayout4 = this.f;
            ProgressBar progressBar = this.h;
            if (progressBar != null) {
                relativeLayout4.addView(progressBar);
            }
            if (!this.c.getWebView().isMraid()) {
                this.g = new TJCloseButton(this);
                this.g.setOnClickListener(this);
                RelativeLayout relativeLayout5 = this.f;
                TJCloseButton tJCloseButton = this.g;
                if (tJCloseButton != null) {
                    relativeLayout5.addView(tJCloseButton);
                }
            }
            setContentView(this.f);
            this.c.setVisible(true);
            TJCorePlacement tJCorePlacementA = TJPlacementManager.a(this.d.getKey());
            if (tJCorePlacementA == null) {
                return;
            }
            TapjoyLog.i(TJCorePlacement.a, "Content shown for placement " + tJCorePlacementA.c.getPlacementName());
            tJCorePlacementA.f.a();
            TJPlacement tJPlacementA = tJCorePlacementA.a("SHOW");
            if (tJPlacementA == null || tJPlacementA.getListener() == null) {
                return;
            }
            tJPlacementA.getListener().onContentShow(tJPlacementA);
            return;
        }
        TapjoyLog.e("TJAdUnitActivity", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Failed to launch AdUnit Activity"));
        finish();
    }

    public void setCloseButtonVisibility(boolean visibility) {
        if (visibility) {
            this.g.setVisibility(0);
        } else {
            this.g.setVisibility(4);
        }
    }

    public void setCloseButtonClickable(boolean clickable) {
        this.g.setClickableRequested(clickable);
    }

    public void setProgressSpinnerVisibility(boolean visibility) {
        if (visibility) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(4);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        handleClose();
    }

    public void handleClose() {
        handleClose(false);
    }

    public void handleClose(boolean shouldForceClose) {
        if (!this.c.getCloseRequested()) {
            TapjoyLog.d("TJAdUnitActivity", TJAdUnitConstants.String.CLOSE_REQUESTED);
            this.c.closeRequested(shouldForceClose);
            this.a.postDelayed(new Runnable() { // from class: com.tapjoy.TJAdUnitActivity.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (TJAdUnitActivity.this.c.getCloseRequested()) {
                        TapjoyLog.d("TJAdUnitActivity", "Did not receive callback from content. Closing ad.");
                        TJAdUnitActivity.this.finish();
                    }
                }
            }, 1000L);
        }
    }

    protected void safedk_TJAdUnitActivity_onDestroy_1f139f7460126bca9018d9ca24f74529() {
        TJPlacement tJPlacementA;
        super.onDestroy();
        b = null;
        TapjoyLog.d("TJAdUnitActivity", "onDestroy");
        if (this.c != null) {
            this.c.destroy();
        }
        if (this.d != null && this.d.isBaseActivity()) {
            if (this.d.getContentViewId() != null) {
                TapjoyConnectCore.viewDidClose(this.d.getContentViewId());
            }
            TJCorePlacement tJCorePlacementA = TJPlacementManager.a(this.d.getKey());
            if (tJCorePlacementA == null || (tJPlacementA = tJCorePlacementA.a("SHOW")) == null || tJPlacementA.getListener() == null) {
                return;
            }
            TapjoyLog.i(TJCorePlacement.a, "Content dismissed for placement " + tJCorePlacementA.c.getPlacementName());
            et etVar = tJCorePlacementA.f.a;
            if (etVar != null) {
                etVar.b.clear();
            }
            if (tJPlacementA == null || tJPlacementA.a == null) {
                return;
            }
            tJPlacementA.a.onContentDismiss(tJPlacementA);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        TapjoyLog.d("TJAdUnitActivity", "onResume");
        super.onResume();
        if (this.c.isLockedOrientation()) {
            setRequestedOrientation(this.c.getOrientation());
        }
        this.c.resume(this.e);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        TapjoyLog.d("TJAdUnitActivity", "onStart");
        if (gb.a().n) {
            this.i = true;
            fp.a(this);
        }
        if (!this.d.isBaseActivity()) {
            setResult(-1, getIntent());
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        TapjoyLog.d("TJAdUnitActivity", "onPause");
        this.c.pause();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        TapjoyLog.d("TJAdUnitActivity", "onSaveInstanceState");
        this.e.seekTime = this.c.getVideoSeekTime();
        this.e.isVideoComplete = this.c.isVideoComplete();
        this.e.isVideoMuted = this.c.isMuted();
        outState.putSerializable("ad_unit_bundle", this.e);
    }

    @Override // android.app.Activity
    protected void onStop() {
        if (this.i) {
            this.i = false;
            fp.b(this);
        }
        super.onStop();
        TapjoyLog.d("TJAdUnitActivity", "onStop");
    }

    public void showErrorDialog() {
        if (!isFinishing()) {
            new AlertDialog.Builder(this).setMessage("An error occured. Please try again later.").setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.tapjoy.TJAdUnitActivity.2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialog, int which) {
                    TJAdUnitActivity.this.handleClose();
                    dialog.cancel();
                }
            }).create().show();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        handleClose();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 327 && data != null && safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(data, TJAdUnitConstants.EXTRA_TJ_PLACEMENT_DATA) && this.c != null) {
            this.c.invokeBridgeCallback(((TJPlacementData) safedk_Intent_getSerializableExtra_e7c2878d5e0265a228ab66147416a05c(data, TJAdUnitConstants.EXTRA_TJ_PLACEMENT_DATA)).getCallbackID(), Boolean.TRUE);
        }
    }

    static void a() {
        TJAdUnitActivity tJAdUnitActivity = b;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.handleClose(true);
        }
    }
}
