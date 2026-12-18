package com.chartboost.sdk;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.impl.s;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"Registered"})
public class CBImpressionActivity extends Activity {
    final com.chartboost.sdk.Tracking.a a;
    final Handler b;
    final c c;
    private Activity d;

    /* JADX WARN: Illegal instructions before constructor call */
    public CBImpressionActivity() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/CBImpressionActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/CBImpressionActivity;-><init>()V");
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent event) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/CBImpressionActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.dispatchTouchEvent(event);
            return false;
        }
        DetectTouchUtils.activityOnTouch(event);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/CBImpressionActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_CBImpressionActivity_dispatchTouchEvent_85a0ee0837c5163adda25afcf3dbb99b = safedk_CBImpressionActivity_dispatchTouchEvent_85a0ee0837c5163adda25afcf3dbb99b(event);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/CBImpressionActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_CBImpressionActivity_dispatchTouchEvent_85a0ee0837c5163adda25afcf3dbb99b;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/CBImpressionActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/CBImpressionActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_CBImpressionActivity_onCreate_7243fb19c178e91eb4b2031e2aeea896(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/CBImpressionActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/CBImpressionActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/CBImpressionActivity;->onDestroy()V");
        safedk_CBImpressionActivity_onDestroy_9e2bd6e2b3fe40e306dd9e97ac22d81c();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/CBImpressionActivity;->onDestroy()V");
    }

    private CBImpressionActivity(StartTimeStats p1) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/CBImpressionActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/CBImpressionActivity;-><init>()V")) {
            this.a = h.a() != null ? h.a().o : null;
            this.b = h.a() != null ? h.a().p : null;
            this.c = h.a() != null ? h.a().q : null;
            this.d = null;
        }
    }

    public boolean safedk_CBImpressionActivity_dispatchTouchEvent_85a0ee0837c5163adda25afcf3dbb99b(MotionEvent p0) {
        return this.d != null ? this.d.dispatchTouchEvent(p0) : super.dispatchTouchEvent(p0);
    }

    public void forwardTouchEvents(Activity host) {
        this.d = host;
    }

    protected void safedk_CBImpressionActivity_onCreate_7243fb19c178e91eb4b2031e2aeea896(Bundle p0) {
        super.onCreate(p0);
        if ((getIntent() != null && !safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(getIntent(), "isChartboost", false)) || this.a == null || this.b == null || this.c == null) {
            CBLogging.b("CBImpressionActivity", "This activity cannot be called from outside chartboost SDK");
            finish();
            return;
        }
        a();
        requestWindowFeature(1);
        getWindow().setWindowAnimations(0);
        this.c.a(this);
        setContentView(new RelativeLayout(this));
        b();
        CBLogging.a("CBImpressionActivity", "Impression Activity onCreate() called");
    }

    @TargetApi(11)
    private void a() {
        if (s.a().a(11)) {
            getWindow().setFlags(16777216, 16777216);
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        try {
            super.onStart();
            if (this.c != null && !i.s) {
                this.c.e(this);
            }
        } catch (Exception e) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "onStart", e);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        try {
            super.onResume();
            if (this.c != null && !i.s) {
                this.c.a((Activity) this);
                this.c.h();
            }
        } catch (Exception e) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "onResume", e);
        }
        Chartboost.setActivityAttrs(this);
    }

    @Override // android.app.Activity
    protected void onPause() {
        try {
            super.onPause();
            if (this.c != null && !i.s) {
                this.c.a((Activity) this);
                this.c.i();
            }
        } catch (Exception e) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "onPause", e);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        try {
            super.onStop();
            if (this.c != null && !i.s) {
                this.c.i(this);
            }
        } catch (Exception e) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "onStop", e);
        }
    }

    protected void safedk_CBImpressionActivity_onDestroy_9e2bd6e2b3fe40e306dd9e97ac22d81c() {
        try {
            try {
                if (this.c != null && !i.s) {
                    this.c.k(this);
                }
            } finally {
                super.onDestroy();
            }
        } catch (Exception e) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "onDestroy", e);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        try {
            if (this.c == null || !this.c.k()) {
                super.onBackPressed();
            }
        } catch (Exception e) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "onBackPressed", e);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            if (s.a().a(14) && getWindow() != null && getWindow().getDecorView() != null && !getWindow().getDecorView().isHardwareAccelerated() && this.c != null) {
                CBLogging.b("CBImpressionActivity", "The activity passed down is not hardware accelerated, so Chartboost cannot show ads");
                com.chartboost.sdk.Model.c cVarD = this.c.d();
                if (cVarD != null) {
                    cVarD.a(CBError.CBImpressionError.HARDWARE_ACCELERATION_DISABLED);
                }
                finish();
            }
        } catch (Exception e) {
            com.chartboost.sdk.Tracking.a.a(getClass(), "onAttachedToWindow", e);
        }
    }

    private void b() {
        if (!s.a().a(14)) {
            this.b.post(new Runnable() { // from class: com.chartboost.sdk.CBImpressionActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        CBLogging.e("VideoInit", "preparing activity for video surface");
                        CBImpressionActivity.this.addContentView(new SurfaceView(CBImpressionActivity.this), new ViewGroup.LayoutParams(0, 0));
                    } catch (Exception e) {
                        com.chartboost.sdk.Tracking.a.a(CBImpressionActivity.class, "postCreateSurfaceView Runnable.run", e);
                    }
                }
            });
        }
    }
}
