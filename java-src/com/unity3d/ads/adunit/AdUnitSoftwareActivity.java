package com.unity3d.ads.adunit;

import android.view.MotionEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AdUnitSoftwareActivity extends AdUnitActivity {
    /* JADX WARN: Illegal instructions before constructor call */
    public AdUnitSoftwareActivity() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitSoftwareActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitSoftwareActivity;-><init>()V");
    }

    @Override // com.unity3d.ads.adunit.AdUnitActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.unity3d.ads");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    private AdUnitSoftwareActivity(StartTimeStats p1) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitSoftwareActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/adunit/AdUnitSoftwareActivity;-><init>()V")) {
        }
    }
}
