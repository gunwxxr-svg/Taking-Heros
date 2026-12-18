package com.facebook.ads;

import android.view.MotionEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class InterstitialAdActivity extends AudienceNetworkActivity {
    /* JADX WARN: Illegal instructions before constructor call */
    public InterstitialAdActivity() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InterstitialAdActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InterstitialAdActivity;-><init>()V");
    }

    private InterstitialAdActivity(StartTimeStats p1) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InterstitialAdActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/InterstitialAdActivity;-><init>()V")) {
        }
    }

    @Override // com.facebook.ads.AudienceNetworkActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.facebook.ads");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }
}
