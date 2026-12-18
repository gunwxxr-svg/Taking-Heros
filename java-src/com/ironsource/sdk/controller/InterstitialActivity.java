package com.ironsource.sdk.controller;

import android.os.Bundle;
import android.view.MotionEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes.dex */
public class InterstitialActivity extends ControllerActivity {
    private static final String TAG = null;

    static {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/InterstitialActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/InterstitialActivity;-><clinit>()V");
            safedk_InterstitialActivity_clinit_d45301ccb334d0aa69dfa764ae4aafb9();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/InterstitialActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InterstitialActivity() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/InterstitialActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/InterstitialActivity;-><init>()V");
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.e);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/InterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(b.e)) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/InterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_InterstitialActivity_onCreate_eede4a7637d0335a06af2b18064b5f8c(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/InterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private InterstitialActivity(StartTimeStats p1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/InterstitialActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.supersonicads|Lcom/ironsource/sdk/controller/InterstitialActivity;-><init>()V")) {
        }
    }

    static void safedk_InterstitialActivity_clinit_d45301ccb334d0aa69dfa764ae4aafb9() {
        TAG = ControllerActivity.class.getSimpleName();
    }

    protected void safedk_InterstitialActivity_onCreate_eede4a7637d0335a06af2b18064b5f8c(Bundle p0) {
        super.onCreate(p0);
        com.ironsource.sdk.utils.Logger.i(TAG, "onCreate");
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        com.ironsource.sdk.utils.Logger.i(TAG, "onResume");
    }

    @Override // com.ironsource.sdk.controller.ControllerActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        com.ironsource.sdk.utils.Logger.i(TAG, "onPause");
    }
}
