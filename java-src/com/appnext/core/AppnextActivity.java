package com.appnext.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AppnextActivity extends Activity {
    protected String banner;
    protected String guid;
    protected Handler handler;
    protected String kS;
    private RelativeLayout kT;
    protected RelativeLayout kU;
    protected String placementID;
    protected s userAction;

    /* JADX WARN: Illegal instructions before constructor call */
    public AppnextActivity() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AppnextActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/core/AppnextActivity;-><init>()V");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.appnext");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    protected abstract AbstractC0332r getConfig();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AppnextActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/AppnextActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_AppnextActivity_onCreate_e79eb885e62ad421cdeeae22d5dba0e6(bundle);
            startTimeStats.stopMeasure("Lcom/appnext/core/AppnextActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AppnextActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/AppnextActivity;->onDestroy()V");
        safedk_AppnextActivity_onDestroy_11a43bafaa9c78337ba4f177c6ea5c0f();
        startTimeStats.stopMeasure("Lcom/appnext/core/AppnextActivity;->onDestroy()V");
    }

    protected abstract void onError(String str);

    private AppnextActivity(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AppnextActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/core/AppnextActivity;-><init>()V")) {
            this.kS = "";
            this.guid = "";
            this.banner = "";
        }
    }

    protected void safedk_AppnextActivity_onCreate_e79eb885e62ad421cdeeae22d5dba0e6(Bundle p0) {
        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.core.AppnextActivity.1
            @Override // java.lang.Runnable
            public void run() {
                if (!g.B(AppnextActivity.this)) {
                    AppnextActivity.this.finish();
                    AppnextActivity.this.runOnUiThread(new Runnable() { // from class: com.appnext.core.AppnextActivity.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AppnextActivity.this.onError(AppnextError.CONNECTION_ERROR);
                        }
                    });
                }
            }
        }));
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(128);
        super.onCreate(p0);
        this.handler = new Handler();
    }

    @SuppressLint({"NewApi"})
    protected void cT() {
        int systemUiVisibility = getWindow().getDecorView().getSystemUiVisibility() ^ 2;
        if (Build.VERSION.SDK_INT >= 16) {
            systemUiVisibility ^= 4;
        }
        if (Build.VERSION.SDK_INT >= 18) {
            systemUiVisibility ^= 4096;
        }
        getWindow().getDecorView().setSystemUiVisibility(systemUiVisibility);
    }

    @SuppressLint({"NewApi"})
    protected void cU() {
        int systemUiVisibility = getWindow().getDecorView().getSystemUiVisibility() | 2;
        if (Build.VERSION.SDK_INT >= 16) {
            systemUiVisibility |= 4;
        }
        if (Build.VERSION.SDK_INT >= 18) {
            systemUiVisibility |= 4096;
        }
        getWindow().getDecorView().setSystemUiVisibility(systemUiVisibility);
    }

    protected void a(AppnextAd appnextAd, e.a aVar) {
        if (this.userAction != null && appnextAd != null) {
            this.userAction.a(appnextAd, appnextAd.getAppURL(), aVar);
        }
    }

    protected void b(AppnextAd appnextAd, e.a aVar) {
        if (this.userAction != null && appnextAd != null) {
            this.userAction.a(appnextAd, appnextAd.getAppURL(), this.placementID, aVar);
        }
    }

    protected void a(ViewGroup viewGroup, Drawable drawable) {
        if (this.kT != null) {
            cV();
        }
        this.kT = new RelativeLayout(this);
        this.kT.setBackgroundColor(Color.parseColor("#77ffffff"));
        RelativeLayout relativeLayout = this.kT;
        if (relativeLayout != null) {
            viewGroup.addView(relativeLayout);
        }
        this.kT.getLayoutParams().height = -1;
        this.kT.getLayoutParams().width = -1;
        ProgressBar progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyle);
        progressBar.setIndeterminateDrawable(drawable);
        progressBar.setIndeterminate(true);
        RelativeLayout relativeLayout2 = this.kT;
        if (progressBar != null) {
            relativeLayout2.addView(progressBar);
        }
        RotateAnimation rotateAnimation = new RotateAnimation(360.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        progressBar.setAnimation(rotateAnimation);
        ((RelativeLayout.LayoutParams) progressBar.getLayoutParams()).addRule(13, -1);
        this.kT.setOnClickListener(new View.OnClickListener() { // from class: com.appnext.core.AppnextActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.handler.postDelayed(new Runnable() { // from class: com.appnext.core.AppnextActivity.3
            @Override // java.lang.Runnable
            public void run() {
                AppnextActivity.this.cV();
            }
        }, 8000L);
    }

    protected void cV() {
        if (this.kT != null) {
            this.kT.removeAllViews();
            this.kT.removeAllViewsInLayout();
            if (this.kT.getParent() != null) {
                ((RelativeLayout) this.kT.getParent()).removeView(this.kT);
            }
        }
        if (this.handler != null) {
            this.handler.removeCallbacks(null);
        }
        this.kT = null;
    }

    protected void safedk_AppnextActivity_onDestroy_11a43bafaa9c78337ba4f177c6ea5c0f() {
        super.onDestroy();
        try {
            this.handler.removeCallbacks(null);
            this.handler = null;
        } catch (Throwable th) {
        }
    }
}
