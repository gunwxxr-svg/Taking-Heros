package com.unity3d.ads.adunit;

import android.view.MotionEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class AdUnitTransparentSoftwareActivity extends AdUnitTransparentActivity {
    /* JADX WARN: Illegal instructions before constructor call */
    public AdUnitTransparentSoftwareActivity() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitTransparentSoftwareActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitTransparentSoftwareActivity;-><init>()V");
    }

    @Override // com.unity3d.ads.adunit.AdUnitTransparentActivity, com.unity3d.ads.adunit.AdUnitActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.unity3d.ads");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    private AdUnitTransparentSoftwareActivity(StartTimeStats p1) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitTransparentSoftwareActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/adunit/AdUnitTransparentSoftwareActivity;-><init>()V")) {
        }
    }
}
