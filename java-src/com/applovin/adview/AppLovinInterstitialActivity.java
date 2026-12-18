package com.applovin.adview;

import android.view.MotionEvent;
import com.applovin.impl.adview.cm;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class AppLovinInterstitialActivity extends cm {
    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinInterstitialActivity() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialActivity;-><init>()V");
    }

    private AppLovinInterstitialActivity(StartTimeStats p1) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinInterstitialActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinInterstitialActivity;-><init>()V")) {
        }
    }

    @Override // com.applovin.impl.adview.cm, com.applovin.impl.adview.az, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.g);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }
}
